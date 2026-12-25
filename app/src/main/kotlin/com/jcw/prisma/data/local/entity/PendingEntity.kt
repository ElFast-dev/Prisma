package com.jcw.prisma.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Marca activa de Pendientes: una fila por película o por serie completa.
 *
 * No apunta a una TrackingUnit, por lo que no puede existir una marca de
 * temporada o episodio. Los visionados se almacenan por separado.
 */
@Entity(
    tableName = "pending_items",
    foreignKeys = [
        ForeignKey(
            entity = CatalogItemEntity::class,
            parentColumns = ["catalog_item_id"],
            childColumns = ["catalog_item_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class PendingEntity(
    @PrimaryKey
    @ColumnInfo(name = "catalog_item_id")
    val catalogItemId: String,

    @ColumnInfo(name = "added_at_epoch_ms")
    val addedAtEpochMillis: Long
)
