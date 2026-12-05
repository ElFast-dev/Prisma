package dev.elfast.prisma.data

import dev.elfast.prisma.data.local.LibraryDao
import dev.elfast.prisma.data.local.entity.MediaEntity
import dev.elfast.prisma.domain.LibraryRules
import dev.elfast.prisma.domain.model.CatalogMedia
import dev.elfast.prisma.domain.model.LibraryFilter
import dev.elfast.prisma.domain.model.LibraryItem
import dev.elfast.prisma.domain.model.LibraryStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LibraryRepositoryImpl(
    private val dao: LibraryDao,
) : LibraryRepository {
    override fun observeLibrary(filter: LibraryFilter): Flow<List<LibraryItem>> {
        val status = when (filter) {
            LibraryFilter.ALL -> null
            LibraryFilter.WATCHED -> LibraryStatus.WATCHED
            LibraryFilter.PLANNED -> LibraryStatus.PLANNED
        }

        return dao.observeLibrary(status).map { records ->
            records.map { record ->
                LibraryItem(
                    id = record.entry.id,
                    media = CatalogMedia(
                        tmdbId = record.media.tmdbId,
                        mediaType = record.media.mediaType,
                        title = record.media.title,
                        originalTitle = record.media.originalTitle,
                        overview = record.media.overview,
                        posterPath = record.media.posterPath,
                        backdropPath = record.media.backdropPath,
                        releaseDate = record.media.releaseDate,
                        tmdbVoteAverage = record.media.tmdbVoteAverage,
                    ),
                    status = record.entry.status,
                    rating = record.entry.personalRating,
                    addedAt = record.entry.addedAt,
                    updatedAt = record.entry.updatedAt,
                    lastWatchedAt = record.entry.lastWatchedAt,
                    watchCount = record.watchEvents.size,
                )
            }
        }
    }

    override suspend fun add(
        media: CatalogMedia,
        status: LibraryStatus,
        rating: Int?,
    ): Long {
        LibraryRules.requireValidTitle(media.title)
        LibraryRules.requireValidRating(rating)
        require(media.tmdbId == null || media.tmdbId > 0) {
            "El identificador de TMDB debe ser positivo."
        }

        val now = System.currentTimeMillis()
        return dao.addToLibrary(
            media = MediaEntity(
                tmdbId = media.tmdbId,
                mediaType = media.mediaType,
                title = media.title.trim(),
                originalTitle = media.originalTitle,
                overview = media.overview,
                posterPath = media.posterPath,
                backdropPath = media.backdropPath,
                releaseDate = media.releaseDate,
                tmdbVoteAverage = media.tmdbVoteAverage,
                updatedAt = now,
            ),
            status = status,
            rating = rating,
            now = now,
        )
    }

    override suspend fun setStatus(entryId: Long, status: LibraryStatus) {
        dao.setStatus(entryId, status, System.currentTimeMillis())
    }

    override suspend fun setRating(entryId: Long, rating: Int?) {
        LibraryRules.requireValidRating(rating)
        val current = dao.findEntryById(entryId) ?: return
        dao.updateEntry(
            current.copy(
                personalRating = rating,
                updatedAt = System.currentTimeMillis(),
            ),
        )
    }

    override suspend fun registerWatch(
        entryId: Long,
        watchedAt: Long,
        rating: Int?,
        notes: String?,
    ) {
        LibraryRules.requireValidRating(rating)
        dao.registerWatch(entryId, watchedAt, rating, notes)
    }

    override suspend fun remove(entryId: Long) {
        dao.deleteEntry(entryId)
    }
}
