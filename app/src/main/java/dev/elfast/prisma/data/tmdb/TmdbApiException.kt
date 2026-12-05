package dev.elfast.prisma.data.tmdb

import java.io.IOException

sealed class TmdbApiException(message: String) : IOException(message) {
    class MissingCredential : TmdbApiException(
        "Configura tu credencial personal de TMDB en Ajustes.",
    )

    class CredentialStorageUnavailable : TmdbApiException(
        "No se pudo acceder a la credencial TMDB protegida.",
    )

    class InvalidCredential : TmdbApiException(
        "TMDB rechazó la credencial. Revisa el tipo y el valor en Ajustes.",
    )

    data class RateLimited(val retryAfterSeconds: Long?) : TmdbApiException(
        "TMDB ha limitado temporalmente las solicitudes. Inténtalo de nuevo más tarde.",
    )

    data class ServiceUnavailable(val statusCode: Int) : TmdbApiException(
        "El servicio de TMDB no está disponible temporalmente.",
    )

    data class HttpFailure(val statusCode: Int) : TmdbApiException(
        "TMDB respondió con un error HTTP ($statusCode).",
    )

    class NetworkUnavailable : TmdbApiException(
        "No se pudo conectar con TMDB. Comprueba la conexión e inténtalo de nuevo.",
    )

    class InvalidResponse : TmdbApiException(
        "TMDB devolvió una respuesta que Prisma no pudo interpretar.",
    )
}
