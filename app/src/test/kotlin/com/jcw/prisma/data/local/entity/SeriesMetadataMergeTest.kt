package com.jcw.prisma.data.local.entity

import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SeriesMetadataMergeTest {
    @Test
    fun partialSeasonRefreshKeepsOverviewAndCachedPoster() {
        val existing = SeriesSeasonEntity(
            seriesCatalogItemId = "tv:1399",
            seasonNumber = 1,
            tmdbSeasonId = 101,
            title = "Season 1",
            overview = "Season overview",
            airDate = LocalDate.of(2011, 4, 17),
            posterPath = "/season.jpg",
            posterLocalPath = "images/season.jpg",
            metadataFetchedAtEpochMillis = 100
        )
        val partial = existing.copy(
            overview = null,
            posterPath = null,
            posterLocalPath = null,
            metadataFetchedAtEpochMillis = 200
        )

        val merged = partial.mergeWith(existing)

        assertEquals("Season overview", merged.overview)
        assertEquals("images/season.jpg", merged.posterLocalPath)
        assertEquals(200L, merged.metadataFetchedAtEpochMillis)
    }

    @Test
    fun changedEpisodeStillInvalidatesLocalImageReference() {
        val existing = SeriesEpisodeEntity(
            tmdbEpisodeId = 5001,
            seriesCatalogItemId = "tv:1399",
            seasonNumber = 1,
            episodeNumber = 1,
            title = "Episode 1",
            stillPath = "/old.jpg",
            stillLocalPath = "images/old.jpg",
            runtimeMinutes = 45,
            metadataFetchedAtEpochMillis = 100
        )
        val refreshed = existing.copy(
            stillPath = "/new.jpg",
            stillLocalPath = null,
            runtimeMinutes = null,
            metadataFetchedAtEpochMillis = 200
        )

        val merged = refreshed.mergeWith(existing)

        assertEquals("/new.jpg", merged.stillPath)
        assertNull(merged.stillLocalPath)
        assertEquals(45, merged.runtimeMinutes ?: -1)
    }
}
