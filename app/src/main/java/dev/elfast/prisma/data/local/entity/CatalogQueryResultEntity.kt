package dev.elfast.prisma.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import dev.elfast.prisma.domain.model.MediaType

@Entity(
    tableName = "catalog_query_results",
    primaryKeys = ["mediaId", "mediaType", "queryKey"],
    foreignKeys = [
        ForeignKey(
            entity = MediaEntity::class,
            parentColumns = ["id"],
            childColumns = ["mediaId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index(value = ["mediaId"]),
        Index(value = ["mediaType", "queryKey", "position"]),
    ],
)
data class CatalogQueryResultEntity(
    val mediaId: Long,
    val mediaType: MediaType,
    val queryKey: String,
    val position: Int,
    val fetchedAt: Long,
)