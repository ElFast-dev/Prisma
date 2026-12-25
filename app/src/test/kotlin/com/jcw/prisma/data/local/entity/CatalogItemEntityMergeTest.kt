package com.jcw.prisma.data.local.entity

import com.jcw.prisma.data.model.CatalogMediaType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CatalogItemEntityMergeTest {
    @Test
    fun partialResponsePreservesDetailsAndDownloadedImage() {
        val existing = CatalogItemEntity(
            catalogItemId = "movie:603",
            mediaType = CatalogMediaType.MOVIE,
            tmdbId = 603,
            title = "The Matrix",
            originalTitle = "The Matrix",
            overview = "Full overview",
            posterPath = "/poster.jpg",
            backdropPath = "/backdrop.jpg",
            posterLocalPath = "images/poster.jpg",
            backdropLocalPath = "images/backdrop.jpg",
            metadataFetchedAtEpochMillis = 100
        )
        val partial = CatalogItemEntity(
            catalogItemId = "movie:603",
            mediaType = CatalogMediaType.MOVIE,
            tmdbId = 603,
            title = "Matrix",
            metadataFetchedAtEpochMillis = 200
        )

        val merged = partial.mergeWith(existing)

        assertEquals("Matrix", merged.title)
        assertEquals("Full overview", merged.overview)
        assertEquals("/poster.jpg", merged.posterPath)
        assertEquals("images/poster.jpg", merged.posterLocalPath)
        assertEquals("images/backdrop.jpg", merged.backdropLocalPath)
        assertEquals(200L, merged.metadataFetchedAtEpochMillis)
    }

    @Test
    fun changedRemoteImagePathInvalidatesOldLocalFileReference() {
        val existing = CatalogItemEntity(
            catalogItemId = "movie:603",
            mediaType = CatalogMediaType.MOVIE,
            tmdbId = 603,
            title = "The Matrix",
            posterPath = "/old.jpg",
            posterLocalPath = "images/old.jpg",
            metadataFetchedAtEpochMillis = 100
        )
        val refreshed = existing.copy(
            posterPath = "/new.jpg",
            posterLocalPath = null,
            metadataFetchedAtEpochMillis = 200
        )

        val merged = refreshed.mergeWith(existing)

        assertEquals("/new.jpg", merged.posterPath)
        assertNull(merged.posterLocalPath)
    }
}
