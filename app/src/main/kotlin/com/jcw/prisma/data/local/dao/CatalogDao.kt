package com.jcw.prisma.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.jcw.prisma.data.local.entity.CatalogItemEntity
import com.jcw.prisma.data.model.CatalogMediaType
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogDao {
    @Upsert
    suspend fun upsert(item: CatalogItemEntity)

    @Query("SELECT * FROM catalog_items WHERE catalog_item_id = :catalogItemId LIMIT 1")
    suspend fun getById(catalogItemId: String): CatalogItemEntity?

    @Query(
        """
        SELECT catalog_items.*
        FROM catalog_items
        WHERE media_type = :mediaType
          AND EXISTS (
              SELECT 1
              FROM tracking_units
              INNER JOIN viewings
                  ON viewings.tracking_unit_id = tracking_units.tracking_unit_id
              WHERE tracking_units.catalog_item_id = catalog_items.catalog_item_id
          )
        ORDER BY title COLLATE NOCASE ASC, catalog_item_id ASC
        """
    )
    fun observeViewedItems(mediaType: CatalogMediaType): Flow<List<CatalogItemEntity>>

    @Query(
        """
        SELECT catalog_items.*
        FROM catalog_items
        INNER JOIN pending_items
            ON pending_items.catalog_item_id = catalog_items.catalog_item_id
        WHERE catalog_items.media_type = :mediaType
        ORDER BY catalog_items.title COLLATE NOCASE ASC, catalog_items.catalog_item_id ASC
        """
    )
    fun observePendingItems(mediaType: CatalogMediaType): Flow<List<CatalogItemEntity>>
}
