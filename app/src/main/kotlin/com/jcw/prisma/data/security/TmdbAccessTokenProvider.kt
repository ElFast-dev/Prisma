package com.jcw.prisma.data.security

/** Proveedor interno del token de lectura ya descifrado; no debe registrarse en logs. */
internal fun interface TmdbAccessTokenProvider {
    suspend fun readAccessToken(): String?
}
