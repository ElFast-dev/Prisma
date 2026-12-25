package com.jcw.prisma.data.model

/**
 * Clave natural estable para elementos de TMDB.
 *
 * El prefijo evita colisiones cuando una película y una serie comparten
 * accidentalmente el mismo identificador numérico.
 */
data class CatalogItemKey private constructor(
    val value: String,
    val mediaType: CatalogMediaType,
    val tmdbId: Long
) {
    companion object {
        fun create(mediaType: CatalogMediaType, tmdbId: Long): CatalogItemKey {
            require(tmdbId > 0) { "El identificador TMDB debe ser positivo." }
            return CatalogItemKey(
                value = "${mediaType.databaseValue}:$tmdbId",
                mediaType = mediaType,
                tmdbId = tmdbId
            )
        }
    }
}
