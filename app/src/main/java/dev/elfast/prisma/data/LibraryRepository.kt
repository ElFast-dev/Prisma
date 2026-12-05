package dev.elfast.prisma.data

import dev.elfast.prisma.domain.model.CatalogMedia
import dev.elfast.prisma.domain.model.LibraryFilter
import dev.elfast.prisma.domain.model.LibraryItem
import dev.elfast.prisma.domain.model.LibraryStatus
import kotlinx.coroutines.flow.Flow

interface LibraryRepository {
    fun observeLibrary(filter: LibraryFilter): Flow<List<LibraryItem>>

    suspend fun add(
        media: CatalogMedia,
        status: LibraryStatus,
        rating: Int?,
    ): Long

    suspend fun setStatus(entryId: Long, status: LibraryStatus)

    suspend fun setRating(entryId: Long, rating: Int?)

    suspend fun registerWatch(
        entryId: Long,
        watchedAt: Long,
        rating: Int?,
        notes: String?,
    )

    suspend fun remove(entryId: Long)
}
