package dev.elfast.prisma.data.local

import androidx.room.testing.MigrationTestHelper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomSchemaTest {
    @Test
    fun exportedVersionOneSchemaCreatesAllExpectedTables() {
        val helper = MigrationTestHelper(
            InstrumentationRegistry.getInstrumentation(),
            PrismaDatabase::class.java,
        )
        val database = helper.createDatabase("prisma-room-schema-v1-test", 1)

        try {
            val expectedTables = setOf(
                "catalog_media",
                "library_entries",
                "watch_events",
            )
            val actualTables = mutableSetOf<String>()

            database.query(
                "SELECT name FROM sqlite_master WHERE type = 'table' " +
                    "AND name IN ('catalog_media', 'library_entries', 'watch_events')",
            ).use { cursor ->
                while (cursor.moveToNext()) {
                    actualTables += cursor.getString(0)
                }
            }

            assertEquals(expectedTables, actualTables)
        } finally {
            database.close()
        }
    }
}
