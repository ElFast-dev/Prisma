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
class RoomSchemaV2Test {
    @Test
    fun exportedVersionTwoSchemaContainsQueryMembershipAndCascade() {
        val schemaText = InstrumentationRegistry.getInstrumentation()
            .context.assets
            .open("dev.elfast.prisma.data.local.PrismaDatabase/2.json")
            .bufferedReader()
            .use { it.readText() }
        val bundle = JSONObject(schemaText).getJSONObject("database")

        assertEquals(2, bundle.getInt("version"))
        val database = SQLiteDatabase.create(null)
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
            val setupQueries = bundle.optJSONArray("setupQueries")
            if (setupQueries != null) {
                for (index in 0 until setupQueries.length()) {
                    database.execSQL(setupQueries.getString(index))
                }
            }

            val tables = mutableSetOf<String>()
            database.rawQuery(
                "SELECT name FROM sqlite_master WHERE type='table' AND name NOT IN ('sqlite_sequence', 'android_metadata')",
                null,
            ).use { cursor ->
                while (cursor.moveToNext()) tables += cursor.getString(0)
            }
            assertEquals(
                setOf(
                    "catalog_media",
                    "library_entries",
                    "watch_events",
                    "catalog_query_results",
                    "room_master_table",
                ),
                tables,
            )

            val columns = mutableSetOf<String>()
            database.rawQuery("PRAGMA table_info('catalog_query_results')", null).use { cursor ->
                val nameColumn = cursor.getColumnIndexOrThrow("name")
                while (cursor.moveToNext()) columns += cursor.getString(nameColumn)
            }
            assertTrue(columns.containsAll(setOf("mediaId", "mediaType", "queryKey", "position", "fetchedAt")))

            val indicesFound = mutableSetOf<String>()
            database.rawQuery("SELECT name FROM sqlite_master WHERE type='index'", null).use { cursor ->
                while (cursor.moveToNext()) indicesFound += cursor.getString(0)
            }
            assertTrue(indicesFound.contains("index_catalog_query_results_mediaId"))
            assertTrue(indicesFound.contains("index_catalog_query_results_mediaType_queryKey_position"))

            var cascades = false
            database.rawQuery("PRAGMA foreign_key_list('catalog_query_results')", null).use { cursor ->
                val tableColumn = cursor.getColumnIndexOrThrow("table")
                val actionColumn = cursor.getColumnIndexOrThrow("on_delete")
                while (cursor.moveToNext()) {
                    if (
                        cursor.getString(tableColumn) == "catalog_media" &&
                        cursor.getString(actionColumn).equals("CASCADE", ignoreCase = true)
                    ) cascades = true
                }
            }
            assertTrue("Catalog query result links must cascade with catalog rows", cascades)
        } finally {
            database.close()
        }
    }
}