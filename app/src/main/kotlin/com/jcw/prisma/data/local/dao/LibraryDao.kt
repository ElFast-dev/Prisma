package com.jcw.prisma.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.jcw.prisma.data.local.entity.PendingEntity
import com.jcw.prisma.data.local.entity.RatingEntity
import com.jcw.prisma.data.local.entity.TrackingUnitEntity
import com.jcw.prisma.data.local.entity.ViewingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LibraryDao {
    @Upsert
    suspend fun upsertTrackingUnit(unit: TrackingUnitEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertViewing(viewing: ViewingEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertRating(rating: RatingEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addPending(pending: PendingEntity)

    @Query("DELETE FROM pending_items WHERE catalog_item_id = :catalogItemId")
    suspend fun removePending(catalogItemId: String)

    @Query(
        """
        SELECT viewings.*
        FROM viewings
        INNER JOIN tracking_units
            ON tracking_units.tracking_unit_id = viewings.tracking_unit_id
        WHERE tracking_units.catalog_item_id = :catalogItemId
        ORDER BY viewings.watched_on DESC, viewings.created_at_epoch_ms DESC, viewings.viewing_id DESC
        """
    )
    fun observeViewings(catalogItemId: String): Flow<List<ViewingEntity>>

    @Query(
        """
        SELECT ratings.*
        FROM ratings
        INNER JOIN tracking_units
            ON tracking_units.tracking_unit_id = ratings.tracking_unit_id
        WHERE tracking_units.catalog_item_id = :catalogItemId
        ORDER BY ratings.created_at_epoch_ms DESC, ratings.rating_id DESC
        """
    )
    fun observeRatings(catalogItemId: String): Flow<List<RatingEntity>>
}
