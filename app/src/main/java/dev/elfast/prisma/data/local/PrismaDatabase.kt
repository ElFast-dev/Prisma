package dev.elfast.prisma.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import dev.elfast.prisma.data.local.entity.CatalogQueryResultEntity
import dev.elfast.prisma.data.local.entity.LibraryEntryEntity
import dev.elfast.prisma.data.local.entity.MediaEntity
import dev.elfast.prisma.data.local.entity.WatchEventEntity

@Database(
    entities = [
        MediaEntity::class,
        LibraryEntryEntity::class,
        WatchEventEntity::class,
        CatalogQueryResultEntity::class,
    ],
    version = 2,
    exportSchema = true,
)
@TypeConverters(PrismaConverters::class)
abstract class PrismaDatabase : RoomDatabase() {
    abstract fun libraryDao(): LibraryDao

    companion object {
        private const val DATABASE_NAME = "prisma.db"

        @Volatile
        private var instance: PrismaDatabase? = null

        fun getInstance(context: Context): PrismaDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    PrismaDatabase::class.java,
                    DATABASE_NAME,
                )
                    .addMigrations(PrismaMigrations.MIGRATION_1_2)
                    .build()
                    .also { instance = it }
            }
    }
}
