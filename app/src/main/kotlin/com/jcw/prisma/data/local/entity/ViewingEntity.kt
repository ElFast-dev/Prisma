package com.jcw.prisma.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate

/** Un registro inmutable por cada acción explícita de registrar una vista. */
@Entity(
    tableName = "viewings",
    foreignKeys = [
        ForeignKey(
            entity = TrackingUnitEntity::class,
            parentColumns = ["tracking_unit_id"],
            childColumns = ["tracking_unit_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["tracking_unit_id", "watched_on", "created_at_epoch_ms"]),
        Index(value = ["viewing_id", "tracking_unit_id"], unique = true)
    ]
)
data class ViewingEntity(
    @PrimaryKey
    @ColumnInfo(name = "viewing_id")
    val viewingId: String,

    @ColumnInfo(name = "tracking_unit_id")
    val trackingUnitId: String,

    /** Día calendario local; no se almacena como instante UTC. */
    @ColumnInfo(name = "watched_on")
    val watchedOn: LocalDate,

    /** Instante técnico usado para ordenar acciones del mismo día. */
    @ColumnInfo(name = "created_at_epoch_ms")
    val createdAtEpochMillis: Long
) {
    init {
        require(viewingId.isNotBlank())
        require(trackingUnitId.isNotBlank())
    }
}
