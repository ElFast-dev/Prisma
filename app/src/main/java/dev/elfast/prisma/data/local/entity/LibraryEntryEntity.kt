package dev.elfast.prisma.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import dev.elfast.prisma.domain.model.LibraryStatus

@Entity(
    tableName = "library_entries",
    foreignKeys = [
        ForeignKey(
            entity = MediaEntity::class,
            parentColumns = ["id"],
            childColumns = ["mediaId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index(value = ["mediaId"], unique = true),
        Index(value = ["status", "updatedAt"]),
    ],
)
data class LibraryEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val mediaId: Long,
    val status: LibraryStatus,
    val personalRating: Int?,
    val notes: String?,
    val addedAt: Long,
    val updatedAt: Long,
    val lastWatchedAt: Long?,
)
