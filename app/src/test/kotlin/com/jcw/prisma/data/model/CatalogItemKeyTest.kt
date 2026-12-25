package com.jcw.prisma.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class CatalogItemKeyTest {
    @Test
    fun sameNumericIdDoesNotCollideAcrossMediaTypes() {
        val movie = CatalogItemKey.create(CatalogMediaType.MOVIE, 123)
        val series = CatalogItemKey.create(CatalogMediaType.SERIES, 123)

        assertEquals("movie:123", movie.value)
        assertEquals("tv:123", series.value)
        assertNotEquals(movie.value, series.value)
    }

    @Test
    fun rejectsNonPositiveTmdbIds() {
        assertThrows(IllegalArgumentException::class.java) {
            CatalogItemKey.create(CatalogMediaType.MOVIE, 0)
        }
    }
}
