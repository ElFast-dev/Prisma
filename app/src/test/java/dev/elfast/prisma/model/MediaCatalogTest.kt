package dev.elfast.prisma.model

import dev.elfast.prisma.data.DemoCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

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
    fun watchHistoryUsesViewingDateRatherThanInsertionOrder() {
        val events = listOf(
            WatchEvent(id = "added-first", watchedOn = "1 dic 2020"),
            WatchEvent(id = "added-second", watchedOn = "2 Dec 2025"),
            WatchEvent(id = "added-third", watchedOn = "8 dic 2026")
        )

        val result = sortWatchEventsByWatchedDate(events)

        assertEquals(listOf("added-third", "added-second", "added-first"), result.map { it.id })
    }

    @Test
    fun sameDayViewingsKeepMostRecentlyAddedFirst() {
        val events = listOf(
            WatchEvent(id = "first", watchedOn = "8 dic 2026"),
            WatchEvent(id = "second", watchedOn = "8 dic 2026")
        )

        val result = sortWatchEventsByWatchedDate(events)

        assertEquals(listOf("second", "first"), result.map { it.id })
    }

    @Test
    fun calendarDatesAcceptIsoAndLegacyLocalizedFormats() {
        assertEquals(LocalDate.of(2026, 12, 8), parseCalendarDate("2026-12-08"))
        assertEquals(LocalDate.of(2025, 12, 2), parseCalendarDate("2 Dec 2025"))
        assertEquals(LocalDate.of(2026, 12, 8), parseCalendarDate("8 dic 2026"))
    }

    @Test
    fun movieAndSeriesGenresAreCollectedIndependently() {
        val movieGenres = availableGenres(DemoCatalog.items, MediaType.MOVIE)
        val seriesGenres = availableGenres(DemoCatalog.items, MediaType.TV)
        assertTrue("Acción" in movieGenres)
        assertTrue("Acción" !in seriesGenres)
        assertTrue("Drama" in seriesGenres)
    }

    @Test
    fun customListNamesNormalizeWhitespaceAndCase() {
        assertEquals(normalizeListName("  Favoritas   de   ciencia "), normalizeListName("favoritas de ciencia"))
    }

    @Test
    fun recommendationsNeverMixMoviesAndSeries() {
        val movie = DemoCatalog.find("dune-2")!!
        val series = DemoCatalog.find("severance")!!
        assertTrue(DemoCatalog.recommendations(movie).all { it.type == MediaType.MOVIE })
        assertTrue(DemoCatalog.recommendations(series).all { it.type == MediaType.TV })
    }
}
