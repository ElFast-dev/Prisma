package com.jcw.prisma.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class TrackingUnitKeyTest {
    @Test
    fun movieOnlyAcceptsTitleLevel() {
        val key = TrackingUnitKey.create(
            mediaType = CatalogMediaType.MOVIE,
            catalogItemId = "movie:603",
            level = TrackingLevel.TITLE
        )

        assertEquals("movie:603|title", key.value)
    }

    @Test
    fun seriesLevelsHaveIndependentStableKeys() {
        val title = TrackingUnitKey.create(
            CatalogMediaType.SERIES, "tv:1399", TrackingLevel.TITLE
        )
        val season = TrackingUnitKey.create(
            CatalogMediaType.SERIES, "tv:1399", TrackingLevel.SEASON, seasonNumber = 1
        )
        val episode = TrackingUnitKey.create(
            CatalogMediaType.SERIES,
            "tv:1399",
            TrackingLevel.EPISODE,
            seasonNumber = 1,
            episodeNumber = 2
        )

        assertEquals("tv:1399|title", title.value)
        assertEquals("tv:1399|season:1", season.value)
        assertEquals("tv:1399|season:1:episode:2", episode.value)
        assertEquals(3, setOf(title.value, season.value, episode.value).size)
    }

    @Test
    fun movieCannotHaveSeasonOrEpisode() {
        assertThrows(IllegalArgumentException::class.java) {
            TrackingUnitKey.create(
                CatalogMediaType.MOVIE,
                "movie:603",
                TrackingLevel.SEASON,
                seasonNumber = 1
            )
        }
    }

    @Test
    fun episodeRequiresValidSeasonAndEpisodeNumbers() {
        assertThrows(IllegalArgumentException::class.java) {
            TrackingUnitKey.create(
                CatalogMediaType.SERIES,
                "tv:1399",
                TrackingLevel.EPISODE,
                seasonNumber = 0,
                episodeNumber = 0
            )
        }
    }
}
