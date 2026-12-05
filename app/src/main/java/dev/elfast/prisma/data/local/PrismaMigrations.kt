package dev.elfast.prisma.data.local

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object PrismaMigrations {
    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL(
                """
                CREATE TABLE IF NOT EXISTS \`catalog_query_results\` (
                    \`mediaId\` INTEGER NOT NULL,
                    \`mediaType\` TEXT NOT NULL,
                    \`queryKey\` TEXT NOT NULL,
                    \`position\` INTEGER NOT NULL,
                    \`fetchedAt\` INTEGER NOT NULL,
                    PRIMARY KEY(\`mediaId\`, \`mediaType\`, \`queryKey\`),
                    FOREIGN KEY(\`mediaId\`) REFERENCES \`catalog_media\`(\`id\`)
                        ON UPDATE NO ACTION ON DELETE CASCADE
                )
                """.trimIndent(),
            )
            database.execSQL(
                """
                CREATE INDEX IF NOT EXISTS
                \`index_catalog_query_results_mediaId\`
                ON \`catalog_query_results\` (\`mediaId\`)
                """.trimIndent(),
            )
            database.execSQL(
                """
                CREATE INDEX IF NOT EXISTS
                \`index_catalog_query_results_mediaType_queryKey_position\`
                ON \`catalog_query_results\` (\`mediaType\`, \`queryKey\`, \`position\`)
                """.trimIndent(),
            )
        }
    }
}