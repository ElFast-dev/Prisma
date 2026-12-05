package dev.elfast.prisma.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "watch_events",
    foreignKeys = [
        ForeignKey(
            entity = LibraryEntryEntity::class,
            parentColumns = ["id"],
            childColumns = ["libraryEntryId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index(value = ["libraryEntryId", "watchedAt"]),
    ],
)
data class WatchEventEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val libraryEntryId: Long,
    val watchedAt: Long,
    val rating: Int?,
    val notes: String?,
)
