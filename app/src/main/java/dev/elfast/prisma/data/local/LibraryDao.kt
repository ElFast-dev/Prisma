package dev.elfast.prisma.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import dev.elfast.prisma.data.local.entity.CatalogQueryResultEntity
import dev.elfast.prisma.data.local.entity.LibraryEntryEntity
import dev.elfast.prisma.data.local.entity.MediaEntity
import dev.elfast.prisma.data.local.entity.WatchEventEntity
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType
import kotlinx.coroutines.flow.Flow

@Dao
interface LibraryDao {
    @Transaction
    @Query(
        """
        SELECT * FROM library_entries
        WHERE (:status IS NULL OR status = :status)
        ORDER BY updatedAt DESC, id DESC
        """,
    )
    fun observeLibrary(status: LibraryStatus?): Flow<List<LibraryRecord>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertMedia(media: MediaEntity): Long

    @Update
    suspend fun updateMedia(media: MediaEntity)

    @Query(
        """
        SELECT * FROM catalog_media
        WHERE tmdbId = :tmdbId AND mediaType = :mediaType
        LIMIT 1
        """,
    )
    suspend fun findMediaByTmdbId(tmdbId: Long, mediaType: MediaType): MediaEntity?

    @Query("SELECT * FROM library_entries WHERE mediaId = :mediaId LIMIT 1")
    suspend fun findEntryByMediaId(mediaId: Long): LibraryEntryEntity?

    @Query("SELECT * FROM library_entries WHERE id = :entryId LIMIT 1")
    suspend fun findEntryById(entryId: Long): LibraryEntryEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertEntry(entry: LibraryEntryEntity): Long

    @Update
    suspend fun updateEntry(entry: LibraryEntryEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertWatchEvent(event: WatchEventEntity)

    @Query("DELETE FROM library_entries WHERE id = :entryId")
    suspend fun deleteEntry(entryId: Long)

    @Query("SELECT COUNT(*) FROM watch_events WHERE libraryEntryId = :entryId")
    suspend fun countWatchEvents(entryId: Long): Int


    @Query(
        """
        SELECT catalog_media.* FROM catalog_media
        INNER JOIN catalog_query_results
            ON catalog_query_results.mediaId = catalog_media.id
        WHERE catalog_media.mediaType = :mediaType
          AND catalog_query_results.queryKey = :queryKey
        ORDER BY catalog_query_results.position ASC
        """,
    )
    fun observeCatalog(mediaType: MediaType, queryKey: String): Flow<List<MediaEntity>>

    @Query(
        """
        DELETE FROM catalog_query_results
        WHERE mediaType = :mediaType AND queryKey = :queryKey
        """,
    )
    suspend fun deleteCatalogQueryResults(mediaType: MediaType, queryKey: String)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCatalogQueryResults(results: List<CatalogQueryResultEntity>)

    /**
     * Stores one exact remote result set (an empty queryKey represents popular).
     * Catalog rows are updated in place, never REPLACED: library_entries uses
     * ON DELETE CASCADE against catalog_media.
     */
    @Transaction
    suspend fun cacheCatalogResults(
        items: List<MediaEntity>,
        mediaType: MediaType,
        queryKey: String,
        fetchedAt: Long,
    ) {
        require(queryKey.isNotBlank() || queryKey.isEmpty())
        deleteCatalogQueryResults(mediaType, queryKey)

        val memberships = buildList {
            items.forEachIndexed { position, incoming ->
                require(incoming.mediaType == mediaType) {
                    "La respuesta contiene un tipo de medio inesperado."
                }
                val tmdbId = incoming.tmdbId ?: return@forEachIndexed
                require(tmdbId > 0L) { "El identificador TMDB debe ser positivo." }

                val existing = findMediaByTmdbId(tmdbId, mediaType)
                val mediaId = if (existing == null) {
                    insertMedia(incoming.copy(id = 0))
                } else {
                    updateMedia(incoming.copy(id = existing.id))
                    existing.id
                }

                add(
                    CatalogQueryResultEntity(
                        mediaId = mediaId,
                        mediaType = mediaType,
                        queryKey = queryKey,
                        position = position,
                        fetchedAt = fetchedAt,
                    ),
                )
            }
        }
        insertCatalogQueryResults(memberships.distinctBy { it.mediaId })
    }

    /**
     * Adds a catalog title only if it is not already in the personal library.
     * Existing personal status, rating, notes and watch history are untouched.
     */
    @Transaction
    suspend fun addCatalogToLibraryIfMissing(
        media: MediaEntity,
        status: LibraryStatus,
        now: Long,
    ): Boolean {
        val tmdbId = requireNotNull(media.tmdbId) {
            "El título debe tener un identificador TMDB."
        }
        require(tmdbId > 0L) { "El identificador TMDB debe ser positivo." }

        val existingMedia = findMediaByTmdbId(tmdbId, media.mediaType)
        val mediaId = if (existingMedia == null) {
            insertMedia(media.copy(id = 0, updatedAt = now))
        } else {
            updateMedia(media.copy(id = existingMedia.id, updatedAt = now))
            existingMedia.id
        }

        if (findEntryByMediaId(mediaId) != null) return false

        val entryId = insertEntry(
            LibraryEntryEntity(
                mediaId = mediaId,
                status = status,
                personalRating = null,
                notes = null,
                addedAt = now,
                updatedAt = now,
                lastWatchedAt = if (status == LibraryStatus.WATCHED) now else null,
            ),
        )

        if (status == LibraryStatus.WATCHED) {
            insertWatchEvent(
                WatchEventEntity(
                    libraryEntryId = entryId,
                    watchedAt = now,
                    rating = null,
                    notes = null,
                ),
            )
        }
        return true
    }

    @Transaction
    suspend fun addToLibrary(
        media: MediaEntity,
        status: LibraryStatus,
        rating: Int?,
        now: Long,
    ): Long {
        val existingMedia = media.tmdbId?.let {
            findMediaByTmdbId(it, media.mediaType)
        }
        val mediaId = if (existingMedia == null) {
            insertMedia(media.copy(id = 0, updatedAt = now))
        } else {
            updateMedia(media.copy(id = existingMedia.id, updatedAt = now))
            existingMedia.id
        }
        val existingEntry = findEntryByMediaId(mediaId)

        if (existingEntry != null) {
            val becameWatched = status == LibraryStatus.WATCHED &&
                existingEntry.status != LibraryStatus.WATCHED
            updateEntry(
                existingEntry.copy(
                    status = status,
                    personalRating = rating ?: existingEntry.personalRating,
                    updatedAt = now,
                    lastWatchedAt = if (becameWatched) now else existingEntry.lastWatchedAt,
                ),
            )
            if (becameWatched) {
                insertWatchEvent(
                    WatchEventEntity(
                        libraryEntryId = existingEntry.id,
                        watchedAt = now,
                        rating = rating,
                        notes = null,
                    ),
                )
            }
            return existingEntry.id
        }

        val entryId = insertEntry(
            LibraryEntryEntity(
                mediaId = mediaId,
                status = status,
                personalRating = rating,
                notes = null,
                addedAt = now,
                updatedAt = now,
                lastWatchedAt = if (status == LibraryStatus.WATCHED) now else null,
            ),
        )

        if (status == LibraryStatus.WATCHED) {
            insertWatchEvent(
                WatchEventEntity(
                    libraryEntryId = entryId,
                    watchedAt = now,
                    rating = rating,
                    notes = null,
                ),
            )
        }
        return entryId
    }

    @Transaction
    suspend fun setStatus(
        entryId: Long,
        status: LibraryStatus,
        now: Long,
    ) {
        val entry = findEntryById(entryId) ?: return
        val becameWatched = status == LibraryStatus.WATCHED &&
            entry.status != LibraryStatus.WATCHED

        updateEntry(
            entry.copy(
                status = status,
                updatedAt = now,
                lastWatchedAt = if (becameWatched) now else entry.lastWatchedAt,
            ),
        )

        if (becameWatched) {
            insertWatchEvent(
                WatchEventEntity(
                    libraryEntryId = entryId,
                    watchedAt = now,
                    rating = entry.personalRating,
                    notes = null,
                ),
            )
        }
    }

    @Transaction
    suspend fun registerWatch(
        entryId: Long,
        watchedAt: Long,
        rating: Int?,
        notes: String?,
    ) {
        val entry = findEntryById(entryId) ?: return
        insertWatchEvent(
            WatchEventEntity(
                libraryEntryId = entryId,
                watchedAt = watchedAt,
                rating = rating,
                notes = notes,
            ),
        )
        updateEntry(
            entry.copy(
                status = LibraryStatus.WATCHED,
                personalRating = rating ?: entry.personalRating,
                updatedAt = watchedAt,
                lastWatchedAt = watchedAt,
            ),
        )
    }
}
