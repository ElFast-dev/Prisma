package dev.elfast.prisma.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import dev.elfast.prisma.domain.model.MediaType

@Entity(
    tableName = "catalog_media",
    indices = [
        Index(value = ["tmdbId", "mediaType"], unique = true),
    ],
)
data class MediaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val tmdbId: Long?,
    val mediaType: MediaType,
    val title: String,
    val originalTitle: String?,
    val overview: String?,
    val posterPath: String?,
    val backdropPath: String?,
    val releaseDate: String?,
    val tmdbVoteAverage: Double?,
    val updatedAt: Long,
)
