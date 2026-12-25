package com.jcw.prisma.data.remote.tmdb

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.jcw.prisma.data.local.entity.CatalogItemEntity
import com.jcw.prisma.data.model.CatalogItemKey
import com.jcw.prisma.data.model.CatalogMediaType
import java.time.Clock

/** Respuesta paginada de GET /3/search/multi. */
@JsonClass(generateAdapter = true)
internal data class TmdbMultiSearchResponse(
    val page: Int = 1,
    @Json(name = "total_pages") val totalPages: Int = 0,
    @Json(name = "total_results") val totalResults: Int = 0,
    val results: List<TmdbMultiSearchResult> = emptyList()
) {
    fun toDomain(clock: Clock): TmdbSearchPage = TmdbSearchPage(
        page = page,
        totalPages = totalPages,
        totalResults = totalResults,
        items = results.mapNotNull { it.toCatalogItem(clock) }
    )
}

/** Campos compartidos por los resultados movie y tv de la búsqueda multi. */
@JsonClass(generateAdapter = true)
internal data class TmdbMultiSearchResult(
    val id: Long = 0,
    @Json(name = "media_type") val mediaType: String? = null,
    @Json(name = "title") val movieTitle: String? = null,
    @Json(name = "name") val seriesName: String? = null,
    @Json(name = "original_title") val movieOriginalTitle: String? = null,
    @Json(name = "original_name") val seriesOriginalName: String? = null,
    val overview: String? = null,
    @Json(name = "poster_path") val posterPath: String? = null,
    @Json(name = "backdrop_path") val backdropPath: String? = null
) {
    fun toCatalogItem(clock: Clock): CatalogItemEntity? {
        val type = when (mediaType) {
            "movie" -> CatalogMediaType.MOVIE
            "tv" -> CatalogMediaType.SERIES
            else -> return null // Los resultados person no forman parte de FLU-001.
        }
        if (id <= 0) return null

        val title = when (type) {
            CatalogMediaType.MOVIE -> movieTitle
            CatalogMediaType.SERIES -> seriesName
        }?.trim()?.takeIf(String::isNotEmpty) ?: return null

        val originalTitle = when (type) {
            CatalogMediaType.MOVIE -> movieOriginalTitle
            CatalogMediaType.SERIES -> seriesOriginalName
        }?.trim()?.takeIf(String::isNotEmpty)

        val key = CatalogItemKey.create(type, id)
        return CatalogItemEntity(
            catalogItemId = key.value,
            mediaType = type,
            tmdbId = id,
            title = title,
            originalTitle = originalTitle,
            overview = overview?.takeIf(String::isNotBlank),
            posterPath = posterPath?.takeIf(String::isNotBlank),
            backdropPath = backdropPath?.takeIf(String::isNotBlank),
            metadataFetchedAtEpochMillis = clock.millis()
        )
    }
}

/** Resultados ya filtrados para Prisma; las personas de TMDB no se conservan. */
internal data class TmdbSearchPage(
    val page: Int,
    val totalPages: Int,
    val totalResults: Int,
    val items: List<CatalogItemEntity>
)
