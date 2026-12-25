package com.jcw.prisma.data.remote.tmdb

import com.jcw.prisma.data.model.CatalogMediaType
import com.jcw.prisma.data.security.TmdbAccessTokenProvider
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.runBlocking
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import okhttp3.OkHttpClient
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class TmdbSearchApiTest {
    private val server = MockWebServer()
    private val fixedClock = Clock.fixed(
        Instant.parse("2026-12-25T12:00:00Z"),
        ZoneOffset.UTC
    )

    @Before
    fun startServer() {
        server.start()
    }

    @After
    fun stopServer() {
        server.close()
    }

    @Test
    fun sendsBearerTokenAndMapsOnlyMoviesAndSeries() = runBlocking {
        server.enqueue(
            MockResponse(
                body = """
                    {
                      "page": 2,
                      "total_pages": 4,
                      "total_results": 42,
                      "results": [
                        {
                          "id": 11,
                          "media_type": "movie",
                          "title": "Película de prueba",
                          "original_title": "Test Movie",
                          "overview": "Sinopsis",
                          "poster_path": "/poster.jpg",
                          "backdrop_path": "/backdrop.jpg"
                        },
                        {
                          "id": 22,
                          "media_type": "tv",
                          "name": "Serie de prueba",
                          "original_name": "Test Show",
                          "overview": "Sinopsis de serie"
                        },
                        {
                          "id": 33,
                          "media_type": "person",
                          "name": "Persona excluida"
                        }
                      ]
                    }
                """.trimIndent()
            )
        )

        val api = createApi(token = "private-user-token")
        val result = api.searchMulti(
            query = "  película & serie  ",
            page = 2,
            language = "es-419"
        )

        val request = server.takeRequest()
        assertEquals("GET", request.method)
        assertEquals("/3/search/multi", request.url?.encodedPath)
        assertEquals("película & serie", request.url?.queryParameter("query"))
        assertEquals("false", request.url?.queryParameter("include_adult"))
        assertEquals("2", request.url?.queryParameter("page"))
        assertEquals("es-419", request.url?.queryParameter("language"))
        assertEquals("Bearer private-user-token", request.headers["Authorization"])
        assertEquals("application/json", request.headers["Accept"])

        assertEquals(2, result.page)
        assertEquals(4, result.totalPages)
        assertEquals(42, result.totalResults)
        assertEquals(2, result.items.size)

        val movie = result.items[0]
        assertEquals("movie:11", movie.catalogItemId)
        assertEquals(CatalogMediaType.MOVIE, movie.mediaType)
        assertEquals("Película de prueba", movie.title)
        assertEquals("Test Movie", movie.originalTitle)
        assertEquals("/poster.jpg", movie.posterPath)
        assertEquals("/backdrop.jpg", movie.backdropPath)
        assertEquals(fixedClock.millis(), movie.metadataFetchedAtEpochMillis)

        val series = result.items[1]
        assertEquals("tv:22", series.catalogItemId)
        assertEquals(CatalogMediaType.SERIES, series.mediaType)
        assertEquals("Serie de prueba", series.title)
        assertEquals("Test Show", series.originalTitle)
    }

    @Test
    fun omitsLanguageUntilTheProductLocaleRuleIsDefined() = runBlocking {
        server.enqueue(
            MockResponse(
                body = """{"page":1,"total_pages":1,"total_results":0,"results":[]}"""
            )
        )

        createApi(token = "private-user-token").searchMulti("Dune")

        val request = server.takeRequest()
        assertNull(request.url?.queryParameter("language"))
    }

    @Test
    fun missingTokenFailsBeforeAnyNetworkRequest() {
        assertThrows(TmdbCredentialsMissingException::class.java) {
            runBlocking {
                createApi(token = null).searchMulti("Dune")
            }
        }
        assertNull(server.takeRequest(100, TimeUnit.MILLISECONDS))
    }

    @Test
    fun unauthorizedResponsesBecomeSafeCredentialErrors() {
        server.enqueue(
            MockResponse.Builder()
                .code(401)
                .body("""{"status_code":7,"status_message":"Invalid API key"}""")
                .build()
        )

        val failure = assertThrows(TmdbUnauthorizedException::class.java) {
            runBlocking {
                createApi(token = "private-user-token").searchMulti("Dune")
            }
        }
        assertFalse(failure.message.orEmpty().contains("private-user-token"))
    }

    @Test
    fun rateLimitPreservesRetryAfterWithoutExposingTheToken() {
        server.enqueue(
            MockResponse.Builder()
                .code(429)
                .addHeader("Retry-After", "60")
                .body("""{"status_code":25,"status_message":"Rate limit exceeded"}""")
                .build()
        )

        val failure = assertThrows(TmdbRateLimitException::class.java) {
            runBlocking {
                createApi(token = "private-user-token").searchMulti("Dune")
            }
        }
        assertEquals(60L, failure.retryAfterSeconds)
        assertTrue(failure.message.orEmpty().contains("más tarde"))
        assertFalse(failure.message.orEmpty().contains("private-user-token"))
    }

    private fun createApi(token: String?): TmdbSearchApi {
        val provider = TmdbAccessTokenProvider { token }
        return TmdbSearchApi(
            tokenProvider = provider,
            httpClient = OkHttpClient(),
            baseUrl = server.url("/"),
            clock = fixedClock
        )
    }
}
