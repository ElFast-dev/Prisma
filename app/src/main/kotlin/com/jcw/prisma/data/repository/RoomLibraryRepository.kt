package com.jcw.prisma.data.repository

import androidx.room.withTransaction
import com.jcw.prisma.data.local.PrismaDatabase
import com.jcw.prisma.data.local.entity.CatalogItemEntity
import com.jcw.prisma.data.local.entity.PendingEntity
import com.jcw.prisma.data.local.entity.RatingEntity
import com.jcw.prisma.data.local.entity.SeriesEpisodeEntity
import com.jcw.prisma.data.local.entity.SeriesSeasonEntity
import com.jcw.prisma.data.local.entity.TrackingUnitEntity
import com.jcw.prisma.data.local.entity.ViewingEntity
import com.jcw.prisma.data.local.entity.mergeWith
import com.jcw.prisma.data.model.CatalogMediaType
import com.jcw.prisma.data.model.LibrarySection
import com.jcw.prisma.data.model.RatingScore
import com.jcw.prisma.data.model.TrackingLevel
import com.jcw.prisma.data.model.TrackingUnitKey
import java.time.Clock
import java.time.LocalDate
import java.util.UUID
import kotlinx.coroutines.flow.Flow

/** Implementación Room de las operaciones personales Local-First. */
class RoomLibraryRepository(
    private val database: PrismaDatabase,
    private val clock: Clock = Clock.systemDefaultZone(),
    private val idGenerator: () -> String = { UUID.randomUUID().toString() }
) : LibraryRepository {
    private val catalogDao = database.catalogDao()
    private val libraryDao = database.libraryDao()
    private val seriesMetadataDao = database.seriesMetadataDao()

    override fun observeLibrary(
        mediaType: CatalogMediaType,
        section: LibrarySection
    ): Flow<List<CatalogItemEntity>> =
        when (section) {
            LibrarySection.VIEWED -> catalogDao.observeViewedItems(mediaType)
            LibrarySection.PENDING -> catalogDao.observePendingItems(mediaType)
        }

    override fun observeViewings(catalogItemId: String): Flow<List<ViewingEntity>> =
        libraryDao.observeViewings(catalogItemId)

    override fun observeRatings(catalogItemId: String): Flow<List<RatingEntity>> =
        libraryDao.observeRatings(catalogItemId)

    override suspend fun cacheCatalogItem(item: CatalogItemEntity) {
        cacheCatalogItems(listOf(item))
    }

    override suspend fun cacheCatalogItems(items: List<CatalogItemEntity>) {
        if (items.isEmpty()) return
        database.withTransaction {
            items.forEach { item ->
                upsertCatalogItemPreservingCache(item)
            }
        }
    }

    override suspend fun cacheSeason(
        series: CatalogItemEntity,
        season: SeriesSeasonEntity
    ) {
        require(series.mediaType == CatalogMediaType.SERIES) {
            "Los metadatos de temporada solo pertenecen a una serie."
        }
        require(season.seriesCatalogItemId == series.catalogItemId) {
            "La temporada debe pertenecer a la serie indicada."
        }

        database.withTransaction {
            upsertCatalogItemPreservingCache(series)
            val existing = seriesMetadataDao.getSeason(season.seriesCatalogItemId, season.seasonNumber)
            seriesMetadataDao.upsertSeason(season.mergeWith(existing))
        }
    }

    override suspend fun cacheEpisodes(
        series: CatalogItemEntity,
        seasonNumber: Int,
        episodes: List<SeriesEpisodeEntity>
    ) {
        require(series.mediaType == CatalogMediaType.SERIES) {
            "Los episodios solo pertenecen a una serie."
        }
        require(seasonNumber >= 0)
        require(episodes.all {
            it.seriesCatalogItemId == series.catalogItemId &&
                it.seasonNumber == seasonNumber
        }) {
            "Todos los episodios deben pertenecer a la serie y temporada indicadas."
        }

        database.withTransaction {
            upsertCatalogItemPreservingCache(series)
            requireNotNull(seriesMetadataDao.getSeason(series.catalogItemId, seasonNumber)) {
                "Primero deben guardarse los metadatos de la temporada."
            }
            episodes.forEach { incoming ->
                val existing = seriesMetadataDao.getEpisode(incoming.tmdbEpisodeId)
                seriesMetadataDao.upsertEpisode(incoming.mergeWith(existing))
            }
        }
    }

    override suspend fun addToPending(item: CatalogItemEntity) {
        database.withTransaction {
            upsertCatalogItemPreservingCache(item)
            libraryDao.addPending(
                PendingEntity(
                    catalogItemId = item.catalogItemId,
                    addedAtEpochMillis = clock.millis()
                )
            )
        }
    }

    override suspend fun removeFromPending(catalogItemId: String) {
        libraryDao.removePending(catalogItemId)
    }

    override suspend fun recordViewing(
        item: CatalogItemEntity,
        level: TrackingLevel,
        seasonNumber: Int?,
        episodeNumber: Int?,
        rating: RatingScore?
    ): String {
        val unitKey = TrackingUnitKey.create(
            mediaType = item.mediaType,
            catalogItemId = item.catalogItemId,
            level = level,
            seasonNumber = seasonNumber,
            episodeNumber = episodeNumber
        )
        val viewingId = idGenerator()
        val now = clock.instant()
        val watchedOn = now.atZone(clock.zone).toLocalDate()

        database.withTransaction {
            upsertCatalogItemPreservingCache(item)
            libraryDao.upsertTrackingUnit(
                TrackingUnitEntity(
                    trackingUnitId = unitKey.value,
                    catalogItemId = item.catalogItemId,
                    level = unitKey.level,
                    seasonNumber = unitKey.seasonNumber,
                    episodeNumber = unitKey.episodeNumber
                )
            )

            libraryDao.insertViewing(
                ViewingEntity(
                    viewingId = viewingId,
                    trackingUnitId = unitKey.value,
                    watchedOn = watchedOn,
                    createdAtEpochMillis = now.toEpochMilli()
                )
            )

            rating?.let { score ->
                libraryDao.insertRating(
                    RatingEntity(
                        ratingId = idGenerator(),
                        trackingUnitId = unitKey.value,
                        viewingId = viewingId,
                        score = score.value,
                        createdAtEpochMillis = now.toEpochMilli()
                    )
                )
            }

            // Para series también retira la única marca de la serie completa,
            // independientemente del nivel de visionado que se acaba de guardar.
            libraryDao.removePending(item.catalogItemId)
        }

        return viewingId
    }

    override suspend fun addIndependentRating(
        item: CatalogItemEntity,
        level: TrackingLevel,
        score: RatingScore,
        seasonNumber: Int?,
        episodeNumber: Int?
    ): String {
        val unitKey = TrackingUnitKey.create(
            mediaType = item.mediaType,
            catalogItemId = item.catalogItemId,
            level = level,
            seasonNumber = seasonNumber,
            episodeNumber = episodeNumber
        )
        val ratingId = idGenerator()

        database.withTransaction {
            upsertCatalogItemPreservingCache(item)
            libraryDao.upsertTrackingUnit(
                TrackingUnitEntity(
                    trackingUnitId = unitKey.value,
                    catalogItemId = item.catalogItemId,
                    level = unitKey.level,
                    seasonNumber = unitKey.seasonNumber,
                    episodeNumber = unitKey.episodeNumber
                )
            )
            libraryDao.insertRating(
                RatingEntity(
                    ratingId = ratingId,
                    trackingUnitId = unitKey.value,
                    viewingId = null,
                    score = score.value,
                    createdAtEpochMillis = clock.millis()
                )
            )
        }

        return ratingId
    }

    /**
     * Actualiza metadatos dentro de la transacción de la operación principal,
     * conservando campos locales o detalles omitidos por respuestas parciales.
     */
    private suspend fun upsertCatalogItemPreservingCache(item: CatalogItemEntity) {
        val existing = catalogDao.getById(item.catalogItemId)
        catalogDao.upsert(item.mergeWith(existing))
    }
}
