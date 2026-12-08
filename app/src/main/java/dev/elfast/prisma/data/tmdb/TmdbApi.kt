package dev.elfast.prisma.data.tmdb

import android.net.Uri
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import java.net.HttpURLConnection
import java.net.URL
import java.time.LocalDate
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import org.json.JSONArray
import org.json.JSONObject

class TmdbApiException(message: String, val httpCode: Int? = null) : Exception(message)

/** Small TMDB v3 client; all blocking network operations run on Dispatchers.IO. */
class TmdbApi {
    private val genreCache = ConcurrentHashMap<MediaType, Map<Int, String>>()

    suspend fun validateToken(token: String) {
        request("configuration", token)
    }

    suspend fun searchAcrossTypes(token: String, query: String): List<MediaItem> {
        val clean = query.trim()
        if (clean.length < 2) return emptyList()

        return coroutineScope {
            val movieGenres = async { genres(token, MediaType.MOVIE) }
            val tvGenres = async { genres(token, MediaType.TV) }
            val movies = async {
                request("search/movie", token, mapOf("query" to clean, "include_adult" to "false"))
                    .results()
                    .mapNotNull { parseItem(it, MediaType.MOVIE, movieGenres.await()) }
            }
            val shows = async {
                request("search/tv", token, mapOf("query" to clean, "include_adult" to "false"))
                    .results()
                    .mapNotNull { parseItem(it, MediaType.TV, tvGenres.await()) }
            }
            (movies.await() + shows.await())
                .sortedByDescending { it.voteAverage ?: 0.0 }
                .distinctBy { it.id }
        }
    }

    suspend fun trending(token: String): List<MediaItem> {
        val payload = request("trending/all/week", token)
        val movieGenres = genres(token, MediaType.MOVIE)
        val tvGenres = genres(token, MediaType.TV)
        return payload.results().mapNotNull { json ->
            when (json.optString("media_type")) {
                "movie" -> parseItem(json, MediaType.MOVIE, movieGenres)
                "tv" -> parseItem(json, MediaType.TV, tvGenres)
                else -> null
            }
        }
    }

    suspend fun discover(
        token: String,
        mediaType: MediaType,
        selectedGenres: Set<String>
    ): List<MediaItem> {
        val genreMap = genres(token, mediaType)
        val selectedIds = genreMap.filterValues { it in selectedGenres }.keys
        val params = buildMap {
            put("sort_by", "popularity.desc")
            put("include_adult", "false")
            put("page", "1")
            if (selectedIds.isNotEmpty()) put("with_genres", selectedIds.joinToString(","))
        }
        val endpoint = if (mediaType == MediaType.MOVIE) "discover/movie" else "discover/tv"
        return request(endpoint, token, params).results()
            .mapNotNull { parseItem(it, mediaType, genreMap) }
    }

    suspend fun genres(token: String, mediaType: MediaType): Map<Int, String> {
        genreCache[mediaType]?.let { return it }
        val endpoint = if (mediaType == MediaType.MOVIE) "genre/movie/list" else "genre/tv/list"
        val rows = request(endpoint, token).optJSONArray("genres") ?: JSONArray()
        val mapped = buildMap {
            for (index in 0 until rows.length()) {
                val genre = rows.optJSONObject(index) ?: continue
                val id = genre.optInt("id", -1)
                val name = genre.optString("name").trim()
                if (id >= 0 && name.isNotEmpty()) put(id, name)
            }
        }
        genreCache[mediaType] = mapped
        return mapped
    }

    private suspend fun request(
        endpoint: String,
        token: String,
        parameters: Map<String, String> = emptyMap()
    ): JSONObject = withContext(Dispatchers.IO) {
        val builder = Uri.parse("$BASE_URL/$endpoint").buildUpon()
            .appendQueryParameter("language", LANGUAGE)
        parameters.forEach { (key, value) -> builder.appendQueryParameter(key, value) }

        val connection = URL(builder.build().toString()).openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = CONNECT_TIMEOUT_MS
            connection.readTimeout = READ_TIMEOUT_MS
            connection.instanceFollowRedirects = true
            connection.setRequestProperty("Accept", "application/json")
            connection.setRequestProperty("Authorization", "Bearer $token")
            connection.setRequestProperty("User-Agent", "Prisma-Android-Personal/0.1")

            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val body = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()

            if (status !in 200..299) {
                val detail = runCatching { JSONObject(body).optString("status_message") }
                    .getOrNull().orEmpty()
                val message = when (status) {
                    401 -> "TMDB rechazó el token. Comprueba que sea tu API Read Access Token."
                    403 -> "TMDB no autorizó esta petición. Revisa los permisos de la API."
                    429 -> "TMDB ha limitado temporalmente las peticiones. Inténtalo más tarde."
                    in 500..599 -> "TMDB está teniendo problemas. Inténtalo más tarde."
                    else -> detail.ifBlank { "No se pudo conectar con TMDB (HTTP $status)." }
                }
                throw TmdbApiException(message, status)
            }

            JSONObject(body)
        } catch (error: TmdbApiException) {
            throw error
        } catch (error: kotlinx.coroutines.CancellationException) {
            throw error
        } catch (error: Exception) {
            throw TmdbApiException(
                when (error) {
                    is java.net.SocketTimeoutException -> "TMDB tardó demasiado en responder."
                    is java.net.UnknownHostException -> "No hay conexión a Internet disponible."
                    else -> "No se pudo conectar con TMDB. Comprueba la conexión e inténtalo de nuevo."
                }
            )
        } finally {
            connection.disconnect()
        }
    }

    private fun JSONObject.results(): List<JSONObject> {
        val array = optJSONArray("results") ?: return emptyList()
        return List(array.length()) { index -> array.optJSONObject(index) }.filterNotNull()
    }

    private fun parseItem(
        json: JSONObject,
        type: MediaType,
        genreMap: Map<Int, String>
    ): MediaItem? {
        val tmdbId = json.optLong("id", -1L).takeIf { it > 0L } ?: return null
        val title = when (type) {
            MediaType.MOVIE -> json.optString("title")
            MediaType.TV -> json.optString("name")
        }.trim()
        if (title.isBlank()) return null

        val originalTitle = when (type) {
            MediaType.MOVIE -> json.optString("original_title")
            MediaType.TV -> json.optString("original_name")
        }.ifBlank { title }

        val releaseDate = when (type) {
            MediaType.MOVIE -> json.optString("release_date")
            MediaType.TV -> json.optString("first_air_date")
        }.takeUnless { it == "null" }.orEmpty()

        val countryCode = json.optJSONArray("origin_country")
            ?.optString(0)
            ?.takeIf { !it.isNullOrBlank() && it != "null" }
            ?: "—"

        val genreIds = json.optJSONArray("genre_ids")
        val genreNames = if (genreIds == null) emptyList() else buildList {
            for (index in 0 until genreIds.length()) {
                genreMap[genreIds.optInt(index)]?.let(::add)
            }
        }

        val posterPath = json.optString("poster_path").takeUnless { it.isBlank() || it == "null" }
        val backdropPath = json.optString("backdrop_path").takeUnless { it.isBlank() || it == "null" }
        val voteAverage = json.optDouble("vote_average", Double.NaN).takeIf { it.isFinite() && it > 0.0 }
        val voteCount = json.optLong("vote_count", 0L).takeIf { it > 0L }
        val today = LocalDate.now().toString()
        val status = when {
            releaseDate.isBlank() -> "Fecha sin confirmar"
            releaseDate > today -> "Próximamente"
            type == MediaType.MOVIE -> "Estrenada"
            else -> "Serie"
        }

        return MediaItem(
            id = "tmdb:${type.name.lowercase()}:$tmdbId",
            type = type,
            title = title,
            originalTitle = originalTitle,
            releaseDate = releaseDate,
            countryCode = countryCode,
            runtime = "Duración no disponible",
            genres = genreNames,
            status = status,
            overview = json.optString("overview"),
            palette = DEFAULT_PALETTE,
            tmdbId = tmdbId,
            posterPath = posterPath,
            backdropPath = backdropPath,
            originalLanguage = json.optString("original_language").takeIf { it.isNotBlank() },
            voteAverage = voteAverage,
            voteCount = voteCount
        )
    }

    private companion object {
        const val BASE_URL = "https://api.themoviedb.org/3"
        const val LANGUAGE = "es-419"
        const val CONNECT_TIMEOUT_MS = 8_000
        const val READ_TIMEOUT_MS = 12_000
        val DEFAULT_PALETTE = listOf(0xFF344552, 0xFF202D37, 0xFF101820)
    }
}
