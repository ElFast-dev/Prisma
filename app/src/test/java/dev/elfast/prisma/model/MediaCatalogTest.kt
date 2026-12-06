package dev.elfast.prisma.model

import dev.elfast.prisma.data.DemoCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MediaCatalogTest {
    @Test
    fun movieFilterNeverReturnsSeries() {
        val result = filterCatalog(DemoCatalog.items, MediaType.MOVIE, "", emptySet())
        assertTrue(result.isNotEmpty())
        assertTrue(result.all { it.type == MediaType.MOVIE })
    }

    @Test
    fun seriesFilterNeverReturnsMovies() {
        val result = filterCatalog(DemoCatalog.items, MediaType.TV, "", emptySet())
        assertTrue(result.isNotEmpty())
        assertTrue(result.all { it.type == MediaType.TV })
    }

    @Test
    fun genreFilterUsesSelectedGenre() {
        val result = filterCatalog(DemoCatalog.items, MediaType.MOVIE, "", setOf("Misterio"))
        assertTrue(result.isNotEmpty())
        assertTrue(result.all { "Misterio" in it.genres })
    }

    @Test
    fun searchMatchesLocalizedAndOriginalTitle() {
        val localized = filterCatalog(DemoCatalog.items, MediaType.MOVIE, "llegada", emptySet())
        val original = filterCatalog(DemoCatalog.items, MediaType.MOVIE, "arrival", emptySet())
        assertEquals("arrival", localized.single().id)
        assertEquals("arrival", original.single().id)
    }

    @Test
    fun recommendationsNeverMixMoviesAndSeries() {
        val movie = DemoCatalog.find("dune-2")!!
        val series = DemoCatalog.find("severance")!!
        assertTrue(DemoCatalog.recommendations(movie).all { it.type == MediaType.MOVIE })
        assertTrue(DemoCatalog.recommendations(series).all { it.type == MediaType.TV })
    }
}
