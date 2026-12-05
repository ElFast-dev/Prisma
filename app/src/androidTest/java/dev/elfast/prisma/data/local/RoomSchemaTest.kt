package dev.elfast.prisma.data.local

import android.database.sqlite.SQLiteDatabase
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomSchemaTest {
    @Test
    fun exportedVersionOneSchemaCanCreateExpectedSqliteStructure() {
        val schemaText = InstrumentationRegistry.getInstrumentation()
            .context.assets
            .open("dev.elfast.prisma.data.local.PrismaDatabase/1.json")
            .bufferedReader()
            .use { it.readText() }
        val databaseBundle = JSONObject(schemaText).getJSONObject("database")

        assertEquals(1, databaseBundle.getInt("version"))

        val database = SQLiteDatabase.create(null)
        try {
            database.setForeignKeyConstraintsEnabled(true)
            val entities = databaseBundle.getJSONArray("entities")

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

            val setupQueries = databaseBundle.optJSONArray("setupQueries")
            if (setupQueries != null) {
                for (index in 0 until setupQueries.length()) {
                    database.execSQL(setupQueries.getString(index))
                }
            }

            assertEquals(
                setOf("catalog_media", "library_entries", "watch_events", "room_master_table"),
                readRoomTableNames(database),
            )
            assertHasColumns(
                database,
                "catalog_media",
                setOf("tmdbId", "mediaType", "title", "posterPath", "backdropPath"),
            )
            assertHasColumns(
                database,
                "library_entries",
                setOf("mediaId", "status", "personalRating", "addedAt", "lastWatchedAt"),
            )
            assertHasColumns(
                database,
                "watch_events",
                setOf("libraryEntryId", "watchedAt", "rating", "notes"),
            )
            assertHasIndices(
                database,
                setOf(
                    "index_catalog_media_tmdbId_mediaType",
                    "index_library_entries_mediaId",
                    "index_library_entries_status_updatedAt",
                    "index_watch_events_libraryEntryId_watchedAt",
                ),
            )
            assertCascadeForeignKey(database, "library_entries", "catalog_media")
            assertCascadeForeignKey(database, "watch_events", "library_entries")
        } finally {
            database.close()
        }
    }

    private fun readRoomTableNames(database: SQLiteDatabase): Set<String> {
        val names = mutableSetOf<String>()
        database.rawQuery(
            "SELECT name FROM sqlite_master " +
                "WHERE type = 'table' " +
                "AND name NOT IN ('sqlite_sequence', 'android_metadata')",
            null,
        ).use { cursor ->
            while (cursor.moveToNext()) {
                names += cursor.getString(0)
            }
        }
        return names
    }

    private fun assertHasColumns(
        database: SQLiteDatabase,
        tableName: String,
        expectedColumns: Set<String>,
    ) {
        val actualColumns = mutableSetOf<String>()
        database.rawQuery("PRAGMA table_info('$tableName')", null).use { cursor ->
            val nameColumn = cursor.getColumnIndexOrThrow("name")
            while (cursor.moveToNext()) {
                actualColumns += cursor.getString(nameColumn)
            }
        }
        assertTrue(
            "$tableName is missing columns: ${expectedColumns - actualColumns}",
            actualColumns.containsAll(expectedColumns),
        )
    }

    private fun assertHasIndices(
        database: SQLiteDatabase,
        expectedIndices: Set<String>,
    ) {
        val actualIndices = mutableSetOf<String>()
        database.rawQuery(
            "SELECT name FROM sqlite_master WHERE type = 'index'",
            null,
        ).use { cursor ->
            while (cursor.moveToNext()) {
                actualIndices += cursor.getString(0)
            }
        }
        assertTrue(
            "SQLite snapshot is missing indices: ${expectedIndices - actualIndices}",
            actualIndices.containsAll(expectedIndices),
        )
    }

    private fun assertCascadeForeignKey(
        database: SQLiteDatabase,
        childTable: String,
        parentTable: String,
    ) {
        var foundCascade = false
        database.rawQuery("PRAGMA foreign_key_list('$childTable')", null).use { cursor ->
            val tableColumn = cursor.getColumnIndexOrThrow("table")
            val onDeleteColumn = cursor.getColumnIndexOrThrow("on_delete")
            while (cursor.moveToNext()) {
                if (
                    cursor.getString(tableColumn) == parentTable &&
                    cursor.getString(onDeleteColumn).equals("CASCADE", ignoreCase = true)
                ) {
                    foundCascade = true
                }
            }
        }
        assertTrue(
            "Expected $childTable to cascade deletes from $parentTable",
            foundCascade,
        )
    }
}
