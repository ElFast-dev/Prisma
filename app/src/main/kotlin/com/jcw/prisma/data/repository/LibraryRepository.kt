package com.jcw.prisma.data.repository

import com.jcw.prisma.data.local.entity.CatalogItemEntity
import com.jcw.prisma.data.local.entity.RatingEntity
import com.jcw.prisma.data.local.entity.SeriesEpisodeEntity
import com.jcw.prisma.data.local.entity.SeriesSeasonEntity
import com.jcw.prisma.data.local.entity.ViewingEntity
import com.jcw.prisma.data.model.CatalogMediaType
import com.jcw.prisma.data.model.LibrarySection
import com.jcw.prisma.data.model.RatingScore
import com.jcw.prisma.data.model.TrackingLevel
import kotlinx.coroutines.flow.Flow

/**
 * Operaciones locales del primer flujo de biblioteca.
 *
 * Este contrato no realiza peticiones de red: el repositorio recibe datos de
 * catálogo ya obtenidos y los conserva para lectura local/offline.
 */
interface LibraryRepository {
    fun observeLibrary(
        mediaType: CatalogMediaType,
        section: LibrarySection
    ): Flow<List<CatalogItemEntity>>

    fun observeViewings(catalogItemId: String): Flow<List<ViewingEntity>>

    fun observeRatings(catalogItemId: String): Flow<List<RatingEntity>>

    suspend fun cacheCatalogItem(item: CatalogItemEntity)

    /** Guarda una página de metadatos de búsqueda en una única transacción local. */
    suspend fun cacheCatalogItems(items: List<CatalogItemEntity>)

    suspend fun cacheSeason(series: CatalogItemEntity, season: SeriesSeasonEntity)

    suspend fun cacheEpisodes(
        series: CatalogItemEntity,
        seasonNumber: Int,
        episodes: List<SeriesEpisodeEntity>
    )

    suspend fun addToPending(item: CatalogItemEntity)

    suspend fun removeFromPending(catalogItemId: String)

    /** Crea siempre un visionado nuevo con la fecha local actual. */
    suspend fun recordViewing(
        item: CatalogItemEntity,
        level: TrackingLevel,
        seasonNumber: Int? = null,
        episodeNumber: Int? = null,
        rating: RatingScore? = null
    ): String

    /** Crea una clasificación independiente del historial de visionados. */
    suspend fun addIndependentRating(
        item: CatalogItemEntity,
        level: TrackingLevel,
        score: RatingScore,
        seasonNumber: Int? = null,
        episodeNumber: Int? = null
    ): String
}
