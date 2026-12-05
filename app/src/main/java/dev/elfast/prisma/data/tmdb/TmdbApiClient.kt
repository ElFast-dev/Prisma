package dev.elfast.prisma.data.tmdb

import dev.elfast.prisma.data.secure.TmdbCredentialProvider
import dev.elfast.prisma.data.secure.TmdbCredentialType
import dev.elfast.prisma.domain.model.MediaType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

class TmdbApiClient(
    private val credentialProvider: TmdbCredentialProvider,
    private val httpClient: OkHttpClient = defaultHttpClient(),
    private val apiBaseUrl: HttpUrl = DEFAULT_API_BASE_URL,
    private val language: String = DEFAULT_LANGUAGE,
    private val region: String = DEFAULT_REGION,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
) {
    suspend fun searchMovies(query: String, page: Int = 1): TmdbPage {
        val normalizedQuery = normalizeQuery(query)
        requireValidPage(page)
        return requestPage(
            endpoint = "search/movie",
            mediaType = MediaType.MOVIE,
            parameters = mapOf(
                "query" to normalizedQuery,
                "include_adult" to "false",
                "language" to language,
                "page" to page.toString(),
                "region" to region,
            ),
        )
    }

    suspend fun searchSeries(query: String, page: Int = 1): TmdbPage {
        val normalizedQuery = normalizeQuery(query)
        requireValidPage(page)
        return requestPage(
            endpoint = "search/tv",
            mediaType = MediaType.SERIES,
            parameters = mapOf(
                "query" to normalizedQuery,
                "include_adult" to "false",
                "language" to language,
                "page" to page.toString(),
            ),
        )
    }

    suspend fun popularMovies(page: Int = 1): TmdbPage {
        requireValidPage(page)
        return requestPage(
            endpoint = "movie/popular",
            mediaType = MediaType.MOVIE,
            parameters = mapOf(
                "language" to language,
                "page" to page.toString(),
                "region" to region,
            ),
        )
    }

    suspend fun popularSeries(page: Int = 1): TmdbPage {
        requireValidPage(page)
        return requestPage(
            endpoint = "tv/popular",
            mediaType = MediaType.SERIES,
            parameters = mapOf(
                "language" to language,
                "page" to page.toString(),
            ),
        )
    }

    suspend fun imageConfiguration(): TmdbImageConfiguration {
        val json = getJson("configuration", emptyMap())
        val images = json.optJSONObject("images")
            ?: throw TmdbApiException.InvalidResponse()
        val secureBaseUrl = images.optNonBlankString("secure_base_url")
            ?.takeIf { it.startsWith("https://", ignoreCase = true) }
            ?: throw TmdbApiException.InvalidResponse()

        return TmdbImageConfiguration(
            secureBaseUrl = secureBaseUrl,
            posterSizes = images.optStringList("poster_sizes"),
            backdropSizes = images.optStringList("backdrop_sizes"),
        )
    }

    private suspend fun requestPage(
        endpoint: String,
        mediaType: MediaType,
        parameters: Map<String, String>,
    ): TmdbPage {
        val json = getJson(endpoint, parameters)
        val results = json.optJSONArray("results") ?: JSONArray()
        val mapped = buildList {
            for (index in 0 until results.length()) {
                val item = results.optJSONObject(index) ?: continue
                mapSummary(item, mediaType)?.let(::add)
            }
        }

        return TmdbPage(
            page = json.optInt("page", 1).coerceAtLeast(1),
            totalPages = json.optInt("total_pages", 1).coerceAtLeast(1),
            totalResults = json.optInt("total_results", mapped.size).coerceAtLeast(0),
            results = mapped,
        )
    }

    private suspend fun getJson(
        endpoint: String,
        parameters: Map<String, String>,
    ): JSONObject = withContext(ioDispatcher) {
        val credential = try {
            credentialProvider.load()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            throw TmdbApiException.CredentialStorageUnavailable()
        } ?: throw TmdbApiException.MissingCredential()

        val resolvedUrl = apiBaseUrl.resolve(endpoint)
            ?: throw TmdbApiException.InvalidResponse()
        val urlBuilder = resolvedUrl.newBuilder()
        parameters.forEach { (name, value) -> urlBuilder.addQueryParameter(name, value) }
        if (credential.type == TmdbCredentialType.API_KEY_V3) {
            urlBuilder.addQueryParameter("api_key", credential.value)
        }

        val requestBuilder = Request.Builder()
            .url(urlBuilder.build())
            .get()
            .header("Accept", "application/json")

        if (credential.type == TmdbCredentialType.READ_ACCESS_TOKEN) {
            requestBuilder.header("Authorization", "Bearer ${credential.value}")
        }

        try {
            httpClient.newCall(requestBuilder.build()).execute().use { response ->
                when {
                    response.code == 401 || response.code == 403 ->
                        throw TmdbApiException.InvalidCredential()
                    response.code == 429 -> {
                        val retryAfter = response.header("Retry-After")
                            ?.toLongOrNull()
                            ?.coerceAtLeast(0)
                        throw TmdbApiException.RateLimited(retryAfter)
                    }
                    response.code == 408 || response.code in 500..599 ->
                        throw TmdbApiException.ServiceUnavailable(response.code)
                    !response.isSuccessful ->
                        throw TmdbApiException.HttpFailure(response.code)
                }

                val body = response.body?.string()
                    ?: throw TmdbApiException.InvalidResponse()
                try {
                    JSONObject(body)
                } catch (error: JSONException) {
                    throw TmdbApiException.InvalidResponse()
                }
            }
        } catch (error: TmdbApiException) {
            throw error
        } catch (error: IOException) {
            // Do not retain the IOException: it can contain a URL with an API Key v3.
            throw TmdbApiException.NetworkUnavailable()
        }
    }

    private fun mapSummary(item: JSONObject, mediaType: MediaType): TmdbMediaSummary? {
        val id = item.optLong("id", 0L)
        if (id <= 0L) return null

        val titleKey = if (mediaType == MediaType.MOVIE) "title" else "name"
        val originalTitleKey = if (mediaType == MediaType.MOVIE) "original_title" else "original_name"
        val dateKey = if (mediaType == MediaType.MOVIE) "release_date" else "first_air_date"
        val title = item.optNonBlankString(titleKey) ?: return null

        return TmdbMediaSummary(
            id = id,
            mediaType = mediaType,
            title = title,
            originalTitle = item.optNonBlankString(originalTitleKey),
            overview = item.optNonBlankString("overview"),
            posterPath = item.optNonBlankString("poster_path"),
            backdropPath = item.optNonBlankString("backdrop_path"),
            releaseDate = item.optNonBlankString(dateKey),
            originalLanguage = item.optNonBlankString("original_language"),
            tmdbVoteAverage = item.optNullableDouble("vote_average"),
            voteCount = item.optNullableInt("vote_count"),
            popularity = item.optNullableDouble("popularity"),
            genreIds = item.optIntList("genre_ids"),
        )
    }

    private fun normalizeQuery(query: String): String {
        val normalized = query.trim()
        require(normalized.isNotEmpty()) { "Escribe algo para buscar." }
        require(normalized.length <= MAX_QUERY_LENGTH) { "La búsqueda es demasiado larga." }
        return normalized
    }

    private fun requireValidPage(page: Int) {
        require(page in 1..MAX_PAGE) { "El número de página no es válido." }
    }

    private fun JSONObject.optNonBlankString(name: String): String? {
        if (isNull(name)) return null
        return optString(name).trim().takeIf { it.isNotEmpty() && it != "null" }
    }

    private fun JSONObject.optNullableDouble(name: String): Double? {
        if (isNull(name) || !has(name)) return null
        return optDouble(name, Double.NaN).takeIf { it.isFinite() }
    }

    private fun JSONObject.optNullableInt(name: String): Int? {
        if (isNull(name) || !has(name)) return null
        return optInt(name).takeIf { it >= 0 }
    }

    private fun JSONObject.optIntList(name: String): List<Int> {
        val array = optJSONArray(name) ?: return emptyList()
        return buildList {
            for (index in 0 until array.length()) {
                val value = array.optInt(index, -1)
                if (value >= 0) add(value)
            }
        }
    }

    private fun JSONObject.optStringList(name: String): List<String> {
        val array = optJSONArray(name) ?: return emptyList()
        return buildList {
            for (index in 0 until array.length()) {
                val value = array.optString(index).trim()
                if (value.isNotEmpty() && value != "null") add(value)
            }
        }
    }

    private companion object {
        const val DEFAULT_LANGUAGE = "es-ES"
        const val DEFAULT_REGION = "PA"
        const val MAX_QUERY_LENGTH = 200
        const val MAX_PAGE = 500
        val DEFAULT_API_BASE_URL = "https://api.themoviedb.org/3/".toHttpUrl()

        fun defaultHttpClient(): OkHttpClient =
            OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .callTimeout(30, TimeUnit.SECONDS)
                .followRedirects(false)
                .followSslRedirects(false)
                .build()
    }
}
