package dev.elfast.prisma.domain.model

data class LibraryItem(
    val id: Long,
    val media: CatalogMedia,
    val status: LibraryStatus,
    val rating: Int?,
    val addedAt: Long,
    val updatedAt: Long,
    val lastWatchedAt: Long?,
    val watchCount: Int,
)
