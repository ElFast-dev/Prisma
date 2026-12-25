package com.jcw.prisma.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.jcw.prisma.data.local.dao.CatalogDao
import com.jcw.prisma.data.local.dao.LibraryDao
import com.jcw.prisma.data.local.dao.SeriesMetadataDao
import com.jcw.prisma.data.local.entity.CatalogItemEntity
import com.jcw.prisma.data.local.entity.PendingEntity
import com.jcw.prisma.data.local.entity.RatingEntity
import com.jcw.prisma.data.local.entity.SeriesEpisodeEntity
import com.jcw.prisma.data.local.entity.SeriesSeasonEntity
import com.jcw.prisma.data.local.entity.TrackingUnitEntity
import com.jcw.prisma.data.local.entity.ViewingEntity

@Database(
    entities = [
        CatalogItemEntity::class,
        SeriesSeasonEntity::class,
        SeriesEpisodeEntity::class,
        TrackingUnitEntity::class,
        ViewingEntity::class,
        RatingEntity::class,
        PendingEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(PrismaRoomConverters::class)
abstract class PrismaDatabase : RoomDatabase() {
    abstract fun catalogDao(): CatalogDao
    abstract fun libraryDao(): LibraryDao
    abstract fun seriesMetadataDao(): SeriesMetadataDao

    companion object {
        const val DATABASE_NAME = "prisma_local.db"
    }
}
