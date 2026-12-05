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
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LibraryDaoTest {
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
    fun addingWatchedTitleCreatesOneLibraryEntryAndOneWatchEvent() = runBlocking {
        val entryId = dao.addToLibrary(
            media = media(tmdbId = 101, type = MediaType.MOVIE),
            status = LibraryStatus.WATCHED,
            rating = 9,
            now = 1_000L,
        )

        val record = dao.observeLibrary(null).first().single()

        assertEquals(entryId, record.entry.id)
        assertEquals(LibraryStatus.WATCHED, record.entry.status)
        assertEquals(9, record.entry.personalRating)
        assertEquals(1_000L, record.entry.lastWatchedAt)
        assertEquals(1, record.watchEvents.size)
        assertEquals(1_000L, record.watchEvents.single().watchedAt)
    }

    @Test
    fun addingSameTmdbTitleTwiceDoesNotDuplicateEntryOrFirstWatch() = runBlocking {
        val firstId = dao.addToLibrary(
            media = media(tmdbId = 202, type = MediaType.MOVIE),
            status = LibraryStatus.WATCHED,
            rating = 7,
            now = 1_000L,
        )
        val secondId = dao.addToLibrary(
            media = media(tmdbId = 202, type = MediaType.MOVIE).copy(title = "Updated title"),
            status = LibraryStatus.WATCHED,
            rating = 8,
            now = 2_000L,
        )

        val records = dao.observeLibrary(null).first()

        assertEquals(firstId, secondId)
        assertEquals(1, records.size)
        assertEquals("Updated title", records.single().media.title)
        assertEquals(8, records.single().entry.personalRating)
        assertEquals(1, records.single().watchEvents.size)
    }

    @Test
    fun sameTmdbIdForMovieAndSeriesCreatesDistinctCatalogItems() = runBlocking {
        val movieId = dao.addToLibrary(
            media = media(tmdbId = 303, type = MediaType.MOVIE),
            status = LibraryStatus.PLANNED,
            rating = null,
            now = 1_000L,
        )
        val seriesId = dao.addToLibrary(
            media = media(tmdbId = 303, type = MediaType.SERIES),
            status = LibraryStatus.PLANNED,
            rating = null,
            now = 2_000L,
        )

        assertNotEquals(movieId, seriesId)
        assertEquals(2, dao.observeLibrary(null).first().size)
    }

    @Test
    fun movingWatchedTitleToPlannedPreservesHistoryAndWatchingAgainAddsEvent() = runBlocking {
        val entryId = dao.addToLibrary(
            media = media(tmdbId = 404, type = MediaType.MOVIE),
            status = LibraryStatus.WATCHED,
            rating = 10,
            now = 1_000L,
        )

        dao.setStatus(entryId, LibraryStatus.PLANNED, 2_000L)
        val planned = dao.observeLibrary(LibraryStatus.PLANNED).first().single()

        assertEquals(1, planned.watchEvents.size)
        assertEquals(1_000L, planned.entry.lastWatchedAt)

        dao.setStatus(entryId, LibraryStatus.WATCHED, 3_000L)
        val watched = dao.observeLibrary(LibraryStatus.WATCHED).first().single()

        assertEquals(2, watched.watchEvents.size)
        assertEquals(3_000L, watched.entry.lastWatchedAt)
    }

    @Test
    fun registeringRepeatWatchUpdatesEntryAndCreatesAnotherEvent() = runBlocking {
        val entryId = dao.addToLibrary(
            media = media(tmdbId = 505, type = MediaType.SERIES),
            status = LibraryStatus.PLANNED,
            rating = null,
            now = 1_000L,
        )

        dao.registerWatch(
            entryId = entryId,
            watchedAt = 5_000L,
            rating = 8,
            notes = "Repetición",
        )

        val watched = dao.observeLibrary(LibraryStatus.WATCHED).first().single()

        assertEquals(1, watched.watchEvents.size)
        assertEquals(8, watched.entry.personalRating)
        assertEquals(5_000L, watched.entry.lastWatchedAt)
        assertEquals("Repetición", watched.watchEvents.single().notes)
    }

    @Test
    fun deletingLibraryEntryCascadesItsWatchEvents() = runBlocking {
        val entryId = dao.addToLibrary(
            media = media(tmdbId = 606, type = MediaType.MOVIE),
            status = LibraryStatus.WATCHED,
            rating = 6,
            now = 1_000L,
        )

        dao.deleteEntry(entryId)

        assertTrue(dao.observeLibrary(null).first().isEmpty())
        assertNull(dao.findEntryById(entryId))
        assertEquals(0, dao.countWatchEvents(entryId))
    }

    private fun media(tmdbId: Long, type: MediaType) = MediaEntity(
        tmdbId = tmdbId,
        mediaType = type,
        title = "Test $tmdbId $type",
        originalTitle = null,
        overview = null,
        posterPath = null,
        backdropPath = null,
        releaseDate = null,
        tmdbVoteAverage = null,
        updatedAt = 1_000L,
    )
}
