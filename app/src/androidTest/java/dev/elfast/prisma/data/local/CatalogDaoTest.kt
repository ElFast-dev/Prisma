package dev.elfast.prisma.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import dev.elfast.prisma.data.local.entity.MediaEntity
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CatalogDaoTest {
    private lateinit var database: PrismaDatabase
    private lateinit var dao: LibraryDao

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(
            context,
            PrismaDatabase::class.java,
        ).allowMainThreadQueries().build()
        dao = database.libraryDao()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun refreshingCatalogMetadataPreservesLibraryIdentityRatingAndWatchHistory() = runBlocking {
        val entryId = dao.addToLibrary(
            media = media(603, MediaType.MOVIE, "The Matrix"),
            status = LibraryStatus.WATCHED,
            rating = 9,
            now = 1_000L,
        )
        val originalMedia = requireNotNull(dao.findMediaByTmdbId(603, MediaType.MOVIE))

        dao.cacheCatalogResults(
            items = listOf(
                originalMedia.copy(
                    title = "The Matrix (updated metadata)",
                    overview = "A refreshed synopsis",
                    posterPath = "/updated-poster.jpg",
                    updatedAt = 2_000L,
                ),
            ),
            mediaType = MediaType.MOVIE,
            queryKey = "matrix",
            fetchedAt = 2_000L,
        )

        val updatedMedia = requireNotNull(dao.findMediaByTmdbId(603, MediaType.MOVIE))
        val personalRecord = dao.observeLibrary(null).first().single()

        assertEquals(originalMedia.id, updatedMedia.id)
        assertEquals(entryId, personalRecord.entry.id)
        assertEquals("The Matrix (updated metadata)", personalRecord.media.title)
        assertEquals(9, personalRecord.entry.personalRating)
        assertEquals(LibraryStatus.WATCHED, personalRecord.entry.status)
        assertEquals(1, personalRecord.watchEvents.size)
    }

    @Test
    fun addingAlreadySavedCatalogTitleDoesNotChangePersonalState() = runBlocking {
        val entryId = dao.addToLibrary(
            media = media(604, MediaType.MOVIE, "Already saved"),
            status = LibraryStatus.WATCHED,
            rating = 10,
            now = 1_000L,
        )

        val inserted = dao.addCatalogToLibraryIfMissing(
            media = media(604, MediaType.MOVIE, "Updated catalog title"),
            status = LibraryStatus.PLANNED,
            now = 2_000L,
        )

        val record = dao.observeLibrary(null).first().single()

        assertFalse(inserted)
        assertEquals(entryId, record.entry.id)
        assertEquals("Updated catalog title", record.media.title)
        assertEquals(LibraryStatus.WATCHED, record.entry.status)
        assertEquals(10, record.entry.personalRating)
        assertEquals(1, record.watchEvents.size)
    }

    @Test
    fun catalogCacheSeparatesMovieAndSeriesWithSameTmdbId() = runBlocking {
        dao.cacheCatalogResults(
            items = listOf(media(700, MediaType.MOVIE, "Same identifier movie")),
            mediaType = MediaType.MOVIE,
            queryKey = "",
            fetchedAt = 1_000L,
        )
        dao.cacheCatalogResults(
            items = listOf(media(700, MediaType.SERIES, "Same identifier series")),
            mediaType = MediaType.SERIES,
            queryKey = "",
            fetchedAt = 2_000L,
        )

        val movie = dao.findMediaByTmdbId(700, MediaType.MOVIE)
        val series = dao.findMediaByTmdbId(700, MediaType.SERIES)

        assertTrue(movie != null)
        assertTrue(series != null)
        assertNotEquals(movie!!.id, series!!.id)
    }

    @Test
    fun searchMembershipIsDistinctFromPopularMembershipAndKeepsRemoteRanking() = runBlocking {
        val popular = media(801, MediaType.MOVIE, "A popular film")
        val searchHit = media(802, MediaType.MOVIE, "Localised title")

        dao.cacheCatalogResults(
            items = listOf(popular),
            mediaType = MediaType.MOVIE,
            queryKey = "",
            fetchedAt = 1_000L,
        )
        dao.cacheCatalogResults(
            items = listOf(searchHit),
            mediaType = MediaType.MOVIE,
            queryKey = "original-language title",
            fetchedAt = 2_000L,
        )

        val popularResults = dao.observeCatalog(MediaType.MOVIE, "").first()
        val searchResults = dao.observeCatalog(MediaType.MOVIE, "original-language title").first()

        assertEquals(listOf("A popular film"), popularResults.map { it.title })
        assertEquals(listOf("Localised title"), searchResults.map { it.title })
    }

    private fun media(
        tmdbId: Long,
        type: MediaType,
        title: String,
    ) = MediaEntity(
        tmdbId = tmdbId,
        mediaType = type,
        title = title,
        originalTitle = null,
        overview = null,
        posterPath = null,
        backdropPath = null,
        releaseDate = null,
        tmdbVoteAverage = null,
        updatedAt = 1_000L,
    )
}