package com.jcw.prisma.data.remote.tmdb

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.jcw.prisma.data.security.TmdbAccessTokenProvider
import java.io.IOException
import java.time.Clock
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.HttpUrl.Companion.toHttpUrl

/** Errores seguros de la integración TMDB; los mensajes nunca incluyen la credencial. */
sealed class TmdbSearchException(message: String, cause: Throwable? = null) : Exception(message, cause)

class TmdbCredentialsMissingException :
    TmdbSearchException("Configura tu API Read Access Token en Ajustes → TMDB.")

class TmdbUnauthorizedException :
    TmdbSearchException("TMDB rechazó el token guardado. Comprueba o reemplaza la credencial.")

class TmdbAccessDeniedException :
    TmdbSearchException("TMDB denegó el acceso a esta consulta.")

class TmdbRateLimitException(val retryAfterSeconds: Long?) :
    TmdbSearchException("TMDB recibió demasiadas consultas. Inténtalo de nuevo más tarde.")

class TmdbServiceUnavailableException :
    TmdbSearchException("TMDB no está disponible temporalmente.")

class TmdbHttpException(val statusCode: Int) :
    TmdbSearchException("TMDB respondió con un error HTTP ($statusCode).")

class TmdbNetworkException(cause: IOException) :
    TmdbSearchException("No se pudo conectar con TMDB. Comprueba tu conexión.", cause)

class TmdbMalformedResponseException(cause: Exception? = null) :
    TmdbSearchException("TMDB devolvió una respuesta que Prisma no pudo interpretar.", cause)

/**
 * Cliente de búsqueda de TMDB v3.
 *
 * Utiliza siempre el token cifrado del usuario mediante Authorization: Bearer.
 * No usa query parameters para credenciales y no instala interceptores de logging.
 */
internal class TmdbSearchApi(
    private val tokenProvider: TmdbAccessTokenProvider,
    private val httpClient: OkHttpClient = defaultHttpClient,
    private val baseUrl: HttpUrl = DEFAULT_BASE_URL,
    private val clock: Clock = Clock.systemDefaultZone()
) {
    private val responseAdapter = moshi.adapter(TmdbMultiSearchResponse::class.java)

    suspend fun searchMulti(
        query: String,
        page: Int = 1,
        language: String? = null
    ): TmdbSearchPage = withContext(Dispatchers.IO) {
        val normalizedQuery = query.trim()
        require(normalizedQuery.isNotEmpty()) { "La búsqueda no puede estar vacía." }
        require(page in 1..500) { "La página TMDB debe estar entre 1 y 500." }

        val token = tokenProvider.readAccessToken()
            ?.trim()
            ?.takeIf(String::isNotEmpty)
            ?: throw TmdbCredentialsMissingException()

        val urlBuilder = baseUrl.newBuilder()
            .addPathSegments("3/search/multi")
            .addQueryParameter("query", normalizedQuery)
            .addQueryParameter("include_adult", "false")
            .addQueryParameter("page", page.toString())

        language?.trim()?.takeIf(String::isNotEmpty)?.let {
            urlBuilder.addQueryParameter("language", it)
        }

        val request = Request.Builder()
            .url(urlBuilder.build())
            .header("Authorization", "Bearer $token")
            .header("Accept", "application/json")
            .get()
            .build()

        val response = try {
            httpClient.newCall(request).execute()
        } catch (failure: IOException) {
            throw TmdbNetworkException(failure)
        }

        response.use { httpResponse ->
            val responseBody = try {
                httpResponse.body?.string().orEmpty()
            } catch (failure: IOException) {
                throw TmdbNetworkException(failure)
            }

            if (!httpResponse.isSuccessful) {
                throw httpError(httpResponse)
            }

            val decoded = try {
                responseAdapter.fromJson(responseBody)
            } catch (failure: Exception) {
                throw TmdbMalformedResponseException(failure)
            } ?: throw TmdbMalformedResponseException()

            decoded.toDomain(clock)
        }
    }

    private fun httpError(response: Response): TmdbSearchException =
        when (response.code) {
            401 -> TmdbUnauthorizedException()
            403 -> TmdbAccessDeniedException()
            429 -> TmdbRateLimitException(
                retryAfterSeconds = response.header("Retry-After")?.toLongOrNull()
            )
            in 500..599 -> TmdbServiceUnavailableException()
            else -> TmdbHttpException(response.code)
        }

    private companion object {
        val moshi: Moshi = Moshi.Builder().build()

        val defaultHttpClient: OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .callTimeout(30, TimeUnit.SECONDS)
            .build()

        val DEFAULT_BASE_URL: HttpUrl = "https://api.themoviedb.org/".toHttpUrl()
    }
}
