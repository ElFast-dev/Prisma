package dev.elfast.prisma.data.tmdb

import dev.elfast.prisma.data.secure.TmdbCredential
import dev.elfast.prisma.data.secure.TmdbCredentialProvider
import dev.elfast.prisma.data.secure.TmdbCredentialType
import dev.elfast.prisma.domain.model.MediaType
import kotlinx.coroutines.runBlocking
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import okhttp3.OkHttpClient
import okhttp3.tls.HandshakeCertificates
import okhttp3.tls.HeldCertificate
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class TmdbApiClientTest {
    private lateinit var server: MockWebServer
    private lateinit var client: OkHttpClient

    @Before
    fun setUp() {
        val serverCertificate = HeldCertificate.Builder()
            .addSubjectAlternativeName("localhost")
            .build()
        val serverCertificates = HandshakeCertificates.Builder()
            .heldCertificate(serverCertificate)
            .build()
        val clientCertificates = HandshakeCertificates.Builder()
            .addTrustedCertificate(serverCertificate.certificate)
            .build()

        server = MockWebServer()
        server.useHttps(serverCertificates.sslSocketFactory())
        server.start()
        client = OkHttpClient.Builder()
            .sslSocketFactory(
                clientCertificates.sslSocketFactory(),
                clientCertificates.trustManager,
            )
            .build()
    }

    @After
    fun tearDown() {
        server.close()
        client.connectionPool.evictAll()
    }

    @Test
    fun searchMoviesUsesBearerTokenAndPanamaRegion() = runBlocking {
        server.enqueue(MockResponse.Builder().code(200).body(moviePageJson).build())
        val api = api(TmdbCredentialType.READ_ACCESS_TOKEN, "test-bearer-secret")

        val result = api.searchMovies("  The Matrix  ", page = 2)
        val request = server.takeRequest()

        assertEquals("GET", request.method)
        assertEquals("/3/search/movie", request.url.encodedPath)
        assertEquals("The Matrix", request.url.queryParameter("query"))
        assertEquals("es-ES", request.url.queryParameter("language"))
        assertEquals("PA", request.url.queryParameter("region"))
        assertEquals("false", request.url.queryParameter("include_adult"))
        assertEquals("2", request.url.queryParameter("page"))
        assertEquals("Bearer test-bearer-secret", request.headers["Authorization"])
        assertNull(request.url.queryParameter("api_key"))
        assertEquals("Matrix", result.results.single().title)
        assertEquals(MediaType.MOVIE, result.results.single().mediaType)
        assertEquals("/matrix-poster.jpg", result.results.single().posterPath)
    }

    @Test
    fun searchSeriesUsesApiKeyV3OnlyInQueryString() = runBlocking {
        server.enqueue(MockResponse.Builder().code(200).body(seriesPageJson).build())
        val api = api(TmdbCredentialType.API_KEY_V3, "test-api-key-secret")

        val result = api.searchSeries("Example series")
        val request = server.takeRequest()

        assertEquals("/3/search/tv", request.url.encodedPath)
        assertEquals("test-api-key-secret", request.url.queryParameter("api_key"))
        assertNull(request.headers["Authorization"])
        assertEquals("Example series", request.url.queryParameter("query"))
        assertEquals(MediaType.SERIES, result.results.single().mediaType)
        assertEquals("Example series", result.results.single().title)
    }

    @Test
    fun returnsInvalidCredentialForUnauthorizedResponseWithoutLeakingUrl() {
        server.enqueue(
            MockResponse.Builder()
                .code(401)
                .body("""{"status_message":"Invalid API key: secret"}""")
                .build(),
        )
        val api = api(TmdbCredentialType.API_KEY_V3, "do-not-leak-this-key")

        val error = assertThrows(TmdbApiException.InvalidCredential::class.java) {
            runBlocking { api.popularMovies() }
        }

        assertFalse(error.message.orEmpty().contains("do-not-leak-this-key"))
    }

    @Test
    fun mapsRateLimitAndRetryAfter() {
        server.enqueue(
            MockResponse.Builder()
                .code(429)
                .addHeader("Retry-After", "12")
                .build(),
        )
        val api = api(TmdbCredentialType.READ_ACCESS_TOKEN, "test-token")

        val error = assertThrows(TmdbApiException.RateLimited::class.java) {
            runBlocking { api.popularMovies() }
        }

        assertEquals(12L, error.retryAfterSeconds)
    }

    @Test
    fun returnsServiceUnavailableForServerErrors() {
        server.enqueue(MockResponse.Builder().code(503).build())
        val api = api(TmdbCredentialType.READ_ACCESS_TOKEN, "test-token")

        val error = assertThrows(TmdbApiException.ServiceUnavailable::class.java) {
            runBlocking { api.popularMovies() }
        }

        assertEquals(503, error.statusCode)
    }

    @Test
    fun rejectsBlankSearchBeforeMakingNetworkCall() {
        val api = api(TmdbCredentialType.READ_ACCESS_TOKEN, "test-token")

        assertThrows(IllegalArgumentException::class.java) {
            runBlocking { api.searchMovies("   ") }
        }
        assertEquals(0, server.requestCount)
    }

    @Test
    fun requiresCredentialBeforeMakingNetworkCall() {
        val api = TmdbApiClient(
            credentialProvider = object : TmdbCredentialProvider {
                override fun load(): TmdbCredential? = null
            },
            httpClient = client,
            apiBaseUrl = server.url("/3/"),
        )

        val error = assertThrows(TmdbApiException.MissingCredential::class.java) {
            runBlocking { api.popularMovies() }
        }

        assertTrue(error.message!!.contains("Ajustes"))
        assertEquals(0, server.requestCount)
    }

    private fun api(
        type: TmdbCredentialType,
        credential: String,
    ) = TmdbApiClient(
        credentialProvider = object : TmdbCredentialProvider {
            override fun load() = TmdbCredential(type, credential)
        },
        httpClient = client,
        apiBaseUrl = server.url("/3/"),
    )

    private companion object {
        val moviePageJson = """
            {
              "page": 1,
              "total_pages": 1,
              "total_results": 1,
              "results": [{
                "id": 603,
                "title": "Matrix",
                "original_title": "The Matrix",
                "overview": "A programmer discovers the nature of his reality.",
                "poster_path": "/matrix-poster.jpg",
                "backdrop_path": "/matrix-backdrop.jpg",
                "release_date": "1999-03-31",
                "original_language": "en",
                "vote_average": 8.2,
                "vote_count": 20000,
                "popularity": 90.5,
                "genre_ids": [28, 878]
              }]
            }
        """.trimIndent()

        val seriesPageJson = """
            {
              "page": 1,
              "total_pages": 1,
              "total_results": 1,
              "results": [{
                "id": 100,
                "name": "Example series",
                "original_name": "Example series",
                "overview": "A test series.",
                "poster_path": null,
                "backdrop_path": null,
                "first_air_date": "2020-01-01",
                "original_language": "en",
                "vote_average": 7.5,
                "vote_count": 100,
                "popularity": 12.5,
                "genre_ids": [18]
              }]
            }
        """.trimIndent()
    }
}
