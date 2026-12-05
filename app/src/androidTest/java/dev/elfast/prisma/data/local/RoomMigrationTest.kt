package dev.elfast.prisma.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomMigrationTest {
    @Test
    fun migrationFromV1PreservesPersonalRatingStatusAndWatchHistory() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val databaseName = "prisma-v1-to-v2-migration-test.db"
        context.deleteDatabase(databaseName)
        createVersionOneDatabase(context, databaseName)

        val migrated = Room.databaseBuilder(
            context,
            PrismaDatabase::class.java,
            databaseName,
        ).addMigrations(PrismaMigrations.MIGRATION_1_2).build()

        try {
            val database = migrated.openHelper.writableDatabase

            database.query("PRAGMA user_version").use { cursor ->
                cursor.moveToFirst()
                assertEquals(2, cursor.getInt(0))
            }
            database.query(
                "SELECT status, personalRating, notes FROM library_entries WHERE id = 5",
            ).use { cursor ->
                cursor.moveToFirst()
                assertEquals("WATCHED", cursor.getString(0))
                assertEquals(9, cursor.getInt(1))
                assertEquals("My note", cursor.getString(2))
            }
            database.query(
                "SELECT title, posterPath FROM catalog_media WHERE id = 1",
            ).use { cursor ->
                cursor.moveToFirst()
                assertEquals("The Matrix", cursor.getString(0))
                assertEquals("/matrix.jpg", cursor.getString(1))
            }
            database.query(
                "SELECT COUNT(*) FROM watch_events WHERE libraryEntryId = 5",
            ).use { cursor ->
                cursor.moveToFirst()
                assertEquals(1, cursor.getInt(0))
            }
            database.query(
                "SELECT COUNT(*) FROM catalog_query_results",
            ).use { cursor ->
                cursor.moveToFirst()
                assertEquals(0, cursor.getInt(0))
            }
        } finally {
            migrated.close()
            context.deleteDatabase(databaseName)
        }
    }

    private fun createVersionOneDatabase(context: Context, databaseName: String) {
        val schemaText = InstrumentationRegistry.getInstrumentation()
            .context.assets
            .open("dev.elfast.prisma.data.local.PrismaDatabase/1.json")
            .bufferedReader()
            .use { it.readText() }
        val bundle = JSONObject(schemaText).getJSONObject("database")
        val file = context.getDatabasePath(databaseName)
        file.parentFile?.mkdirs()
        val database = SQLiteDatabase.openOrCreateDatabase(file, null)

        try {
            database.setForeignKeyConstraintsEnabled(true)
            val entities = bundle.getJSONArray("entities")
            for (index in 0 until entities.length()) {
                val entity = entities.getJSONObject(index)
                val tableName = entity.getString("tableName")
                database.execSQL(
                    entity.getString("createSql").replace("\${TABLE_NAME}", tableName),
                )
                val indices = entity.optJSONArray("indices")
                if (indices != null) {
                    for (indexPosition in 0 until indices.length()) {
                        val indexBundle = indices.getJSONObject(indexPosition)
                        val createSql = indexBundle.optString("createSql")
                        if (createSql.isNotBlank()) {
                            database.execSQL(createSql.replace("\${TABLE_NAME}", tableName))
                        }
                    }
                }
            }
            database.execSQL(
                "INSERT INTO catalog_media " +
                    "(id, tmdbId, mediaType, title, originalTitle, overview, posterPath, " +
                    "backdropPath, releaseDate, tmdbVoteAverage, updatedAt) " +
                    "VALUES (1, 603, 'MOVIE', 'The Matrix', 'The Matrix', 'A user library item', " +
                    "'/matrix.jpg', NULL, '1999-03-31', 8.7, 1000)",
            )
            database.execSQL(
                "INSERT INTO library_entries " +
                    "(id, mediaId, status, personalRating, notes, addedAt, updatedAt, lastWatchedAt) " +
                    "VALUES (5, 1, 'WATCHED', 9, 'My note', 1000, 2000, 2000)",
            )
            database.execSQL(
                "INSERT INTO watch_events (id, libraryEntryId, watchedAt, rating, notes) " +
                    "VALUES (7, 5, 2000, 9, 'First watch')",
            )
            val setupQueries = bundle.optJSONArray("setupQueries")
            if (setupQueries != null) {
                for (index in 0 until setupQueries.length()) {
                    database.execSQL(setupQueries.getString(index))
                }
            }
            database.version = 1
        } finally {
            database.close()
        }
    }
}