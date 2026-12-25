package com.jcw.prisma.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Clasificación independiente o vinculada a un visionado concreto.
 *
 * viewingId es null para una clasificación que no requiere visionado.
 * La FK compuesta garantiza que una clasificación vinculada pertenezca al
 * mismo trackingUnitId que el visionado.
 */
@Entity(
    tableName = "ratings",
    foreignKeys = [
        ForeignKey(
            entity = TrackingUnitEntity::class,
            parentColumns = ["tracking_unit_id"],
            childColumns = ["tracking_unit_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ViewingEntity::class,
            parentColumns = ["viewing_id", "tracking_unit_id"],
            childColumns = ["viewing_id", "tracking_unit_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["tracking_unit_id", "created_at_epoch_ms"]),
        Index(value = ["viewing_id", "tracking_unit_id"])
    ]
)
data class RatingEntity(
    @PrimaryKey
    @ColumnInfo(name = "rating_id")
    val ratingId: String,

    @ColumnInfo(name = "tracking_unit_id")
    val trackingUnitId: String,

    @ColumnInfo(name = "viewing_id")
    val viewingId: String? = null,

    /** La capa de dominio valida el rango inclusivo 1..10. */
    @ColumnInfo(name = "score")
    val score: Int,

    @ColumnInfo(name = "created_at_epoch_ms")
    val createdAtEpochMillis: Long
) {
    init {
        require(score in 1..10) { "La clasificación debe estar entre 1 y 10." }
        require(ratingId.isNotBlank())
    }
}
