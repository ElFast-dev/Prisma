package com.elfast.prisma.data.tmdb

import com.elfast.prisma.core.model.TmdbCredentialKind
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.util.concurrent.TimeUnit

sealed interface TmdbValidationResult {
    data object Valid : TmdbValidationResult
    data object InvalidCredentials : TmdbValidationResult
    data object RateLimited : TmdbValidationResult
    data object ServiceUnavailable : TmdbValidationResult
    data object NetworkError : TmdbValidationResult
    data object InvalidFormat : TmdbValidationResult
    data class UnexpectedStatus(val code: Int) : TmdbValidationResult
}

class TmdbCredentialValidator(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(8, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .callTimeout(12, TimeUnit.SECONDS)
        .build()
) {
    suspend fun validate(kind: TmdbCredentialKind, rawCredential: String): TmdbValidationResult =
        withContext(Dispatchers.IO) {
            val credential = rawCredential.trim()
            if (credential.isEmpty() || credential.length > 512 || credential.any(Char::isWhitespace)) {
                return@withContext TmdbValidationResult.InvalidFormat
            }

            val endpoint = "https://api.themoviedb.org/3/configuration".toHttpUrl()
            val url = when (kind) {
                TmdbCredentialKind.READ_ACCESS_TOKEN -> endpoint
                TmdbCredentialKind.API_KEY_V3 -> endpoint.newBuilder()
                    .addQueryParameter("api_key", credential)
                    .build()
            }
            val request = Request.Builder()
                .url(url)
                .header("Accept", "application/json")
                .apply {
                    if (kind == TmdbCredentialKind.READ_ACCESS_TOKEN) {
                        header("Authorization", "Bearer $credential")
                    }
                }
                .get()
                .build()

            try {
                client.newCall(request).execute().use { response ->
                    when (response.code) {
                        in 200..299 -> TmdbValidationResult.Valid
                        401, 403 -> TmdbValidationResult.InvalidCredentials
                        429 -> TmdbValidationResult.RateLimited
                        in 500..599 -> TmdbValidationResult.ServiceUnavailable
                        else -> TmdbValidationResult.UnexpectedStatus(response.code)
                    }
                }
            } catch (_: IOException) {
                TmdbValidationResult.NetworkError
            }
        }
}
