package com.jcw.prisma.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.jcw.prisma.data.model.TrackingLevel

/** Unidad a la que pertenecen un visionado o una clasificación. */
@Entity(
    tableName = "tracking_units",
    foreignKeys = [
        ForeignKey(
            entity = CatalogItemEntity::class,
            parentColumns = ["catalog_item_id"],
            childColumns = ["catalog_item_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["catalog_item_id", "level"])
    ]
)
data class TrackingUnitEntity(
    @PrimaryKey
    @ColumnInfo(name = "tracking_unit_id")
    val trackingUnitId: String,

    @ColumnInfo(name = "catalog_item_id")
    val catalogItemId: String,

    val level: TrackingLevel,

    @ColumnInfo(name = "season_number")
    val seasonNumber: Int? = null,

    @ColumnInfo(name = "episode_number")
    val episodeNumber: Int? = null
) {
    init {
        require(trackingUnitId.startsWith("$catalogItemId|"))
        when (level) {
            TrackingLevel.TITLE -> require(seasonNumber == null && episodeNumber == null)
            TrackingLevel.SEASON -> require(seasonNumber != null && seasonNumber >= 0 && episodeNumber == null)
            TrackingLevel.EPISODE -> require(seasonNumber != null && seasonNumber >= 0 && episodeNumber != null && episodeNumber >= 1)
        }
    }
}
