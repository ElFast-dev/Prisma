package dev.elfast.prisma.data.local

import androidx.room.Embedded
import androidx.room.Relation
import dev.elfast.prisma.data.local.entity.LibraryEntryEntity
import dev.elfast.prisma.data.local.entity.MediaEntity
import dev.elfast.prisma.data.local.entity.WatchEventEntity

data class LibraryRecord(
    @Embedded
    val entry: LibraryEntryEntity,

    @Relation(
        parentColumn = "mediaId",
        entityColumn = "id",
    )
    val media: MediaEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "libraryEntryId",
    )
    val watchEvents: List<WatchEventEntity>,
)
