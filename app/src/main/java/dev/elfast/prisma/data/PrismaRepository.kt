package dev.elfast.prisma.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.withTransaction
import dev.elfast.prisma.data.local.MediaRatingEntity
import dev.elfast.prisma.data.local.PendingEntryEntity
import dev.elfast.prisma.data.local.PersonalListEntity
import dev.elfast.prisma.data.local.PersonalListItemEntity
import dev.elfast.prisma.data.local.PrismaDatabase
import dev.elfast.prisma.data.local.RecentSearchEntity
import dev.elfast.prisma.data.local.WatchEventEntity
import dev.elfast.prisma.data.local.toDomain
import dev.elfast.prisma.data.local.toEntity
import dev.elfast.prisma.data.tmdb.TmdbApi
import dev.elfast.prisma.data.tmdb.TmdbApiException
import dev.elfast.prisma.data.tmdb.TmdbTokenStore
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.model.WatchEvent
import dev.elfast.prisma.model.normalizeListName
import dev.elfast.prisma.model.sortWatchEventsByWatchedDate
import java.util.Locale
import java.util.UUID
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.prismaPreferences by preferencesDataStore(name = "prisma_preferences")

data class AppPreferences(
    val homeMediaType: MediaType = MediaType.MOVIE,
    val discoverMediaType: MediaType = MediaType.MOVIE,
    val libraryMediaType: MediaType = MediaType.MOVIE,
    val calendarMediaType: MediaType = MediaType.MOVIE,
    val profileMediaType: MediaType = MediaType.MOVIE,
    val homeGenres: Set<String> = emptySet(),
    val discoverGenres: Set<String> = emptySet(),
    val libraryPresentation: String = "GRID"
)

data class UserDataSnapshot(
    val catalog: List<MediaItem> = emptyList(),
    val watchedIds: Set<String> = emptySet(),
    val pendingIds: Set<String> = emptySet(),
    val watchEventsByMediaId: Map<String, List<WatchEvent>> = emptyMap(),
    val ratingById: Map<String, Int> = emptyMap(),
    val listNames: List<String> = emptyList(),
    val listItems: Map<String, List<String>> = emptyMap(),
    val recentSearches: List<String> = emptyList()
)

private data class PrimarySnapshot(
    val catalog: List<MediaItem>,
    val pendingIds: Set<String>,
    val watchEventsByMediaId: Map<String, List<WatchEvent>>,
    val watchedIds: Set<String>
)

private data class SecondarySnapshot(
    val ratingById: Map<String, Int>,
    val listNames: List<String>,
    val listItems: Map<String, List<String>>,
    val recentSearches: List<String>
)

class PrismaRepository(context: Context) {
    private val database = PrismaDatabase.getInstance(context)
    private val dao = database.prismaDao()
    private val preferencesStore = context.applicationContext.prismaPreferences
    private val tmdbTokenStore = TmdbTokenStore(context.applicationContext)
    private val tmdbApi = TmdbApi()

    val tmdbConfigured: Flow<Boolean> = tmdbTokenStore.isConfigured

    private object Keys {
        val HOME_TYPE = stringPreferencesKey("home_media_type")
        val DISCOVER_TYPE = stringPreferencesKey("discover_media_type")
        val LIBRARY_TYPE = stringPreferencesKey("library_media_type")
        val CALENDAR_TYPE = stringPreferencesKey("calendar_media_type")
        val PROFILE_TYPE = stringPreferencesKey("profile_media_type")
        val HOME_GENRES = stringSetPreferencesKey("home_genres")
        val DISCOVER_GENRES = stringSetPreferencesKey("discover_genres")
        val LIBRARY_PRESENTATION = stringPreferencesKey("library_presentation")
    }

    val preferences: Flow<AppPreferences> = preferencesStore.data
        .catch { emit(emptyPreferences()) }
        .map { values ->
            AppPreferences(
                homeMediaType = values.mediaType(Keys.HOME_TYPE),
                discoverMediaType = values.mediaType(Keys.DISCOVER_TYPE),
                libraryMediaType = values.mediaType(Keys.LIBRARY_TYPE),
                calendarMediaType = values.mediaType(Keys.CALENDAR_TYPE),
                profileMediaType = values.mediaType(Keys.PROFILE_TYPE),
                homeGenres = values[Keys.HOME_GENRES].orEmpty(),
                discoverGenres = values[Keys.DISCOVER_GENRES].orEmpty(),
                libraryPresentation = values[Keys.LIBRARY_PRESENTATION] ?: "GRID"
            )
        }

    private val primarySnapshot = combine(
        dao.observeMedia(),
        dao.observePendingIds(),
        dao.observeWatchEvents()
    ) { media, pendingIds, watchEvents ->
        val eventsByMedia = watchEvents.groupBy { it.mediaId }.mapValues { (_, events) ->
            sortWatchEventsByWatchedDate(events.map(WatchEventEntity::toDomain))
        }
        PrimarySnapshot(
            catalog = media.map { it.toDomain() },
            pendingIds = pendingIds.toSet(),
            watchEventsByMediaId = eventsByMedia,
            watchedIds = eventsByMedia.keys
        )
    }

    private val secondarySnapshot = combine(
        dao.observeMediaRatings(),
        dao.observeLists(),
        dao.observeListItems(),
        dao.observeRecentSearches()
    ) { ratings, lists, listItems, searches ->
        val namesById = lists.associate { it.listId to it.name }
        val itemsByName = lists.associate { it.name to emptyList<String>() }.toMutableMap()
        listItems.forEach { item ->
            val name = namesById[item.listId] ?: return@forEach
            itemsByName[name] = itemsByName[name].orEmpty() + item.mediaId
        }
        SecondarySnapshot(
            ratingById = ratings.associate { it.mediaId to it.ratingScore },
            listNames = lists.map { it.name },
            listItems = itemsByName,
            recentSearches = searches.map { it.query }
        )
    }

    val userData: Flow<UserDataSnapshot> = combine(primarySnapshot, secondarySnapshot) { primary, secondary ->
        UserDataSnapshot(
            catalog = primary.catalog,
            watchedIds = primary.watchedIds,
            pendingIds = primary.pendingIds,
            watchEventsByMediaId = primary.watchEventsByMediaId,
            ratingById = secondary.ratingById,
            listNames = secondary.listNames,
            listItems = secondary.listItems,
            recentSearches = secondary.recentSearches
        )
    }

    suspend fun configureTmdbToken(token: String) {
        val clean = token.trim()
        require(clean.isNotBlank()) { "Introduce tu API Read Access Token." }
        tmdbApi.validateToken(clean)
        tmdbTokenStore.save(clean)
    }

    suspend fun removeTmdbToken() {
        tmdbTokenStore.clear()
    }

    suspend fun searchTmdb(query: String): List<MediaItem> {
        val token = configuredTmdbToken()
        return tmdbApi.searchAcrossTypes(token, query).also { cacheCatalog(it) }
    }

    suspend fun loadTmdbTrending(): List<MediaItem> {
        val token = configuredTmdbToken()
        return tmdbApi.trending(token).also { cacheCatalog(it) }
    }

    suspend fun loadTmdbDiscover(type: MediaType, genres: Set<String>): List<MediaItem> {
        val token = configuredTmdbToken()
        return tmdbApi.discover(token, type, genres).also { cacheCatalog(it) }
    }

    private suspend fun configuredTmdbToken(): String =
        tmdbTokenStore.read()?.takeIf { it.isNotBlank() }
            ?: throw TmdbApiException("Configura primero tu token de TMDB en Ajustes.")

    suspend fun cacheCatalog(items: List<MediaItem>) {
        if (items.isNotEmpty()) dao.upsertMedia(items.map(MediaItem::toEntity))
    }

    suspend fun addWatchEvent(item: MediaItem, event: WatchEvent) {
        database.withTransaction {
            dao.upsertMedia(item.toEntity())
            dao.insertWatchEvent(
                WatchEventEntity(
                    id = event.id,
                    mediaId = item.id,
                    watchedOn = event.watchedOn,
                    ratingScore = event.ratingScore,
                    createdAt = System.currentTimeMillis()
                )
            )
            // LIB-04: first real viewing removes the pending entry atomically.
            dao.deletePendingEntry(item.id)
        }
    }

    suspend fun deleteWatchEvent(mediaId: String, eventId: String) {
        dao.deleteWatchEvent(mediaId, eventId)
        // LIB-05 remains unresolved: deleting the final event does not create a PendingEntry.
    }

    suspend fun setWatchEventRating(mediaId: String, eventId: String, score: Int?) {
        require(score == null || score in 1..10) { "La clasificación debe estar entre 1 y 10." }
        dao.updateWatchEventRating(mediaId, eventId, score)
    }

    suspend fun addPendingEntry(item: MediaItem) {
        database.withTransaction {
            dao.upsertMedia(item.toEntity())
            if (dao.countWatchEvents(item.id) == 0) {
                dao.insertPendingEntry(PendingEntryEntity(item.id, System.currentTimeMillis()))
            }
        }
    }

    suspend fun removePendingEntry(mediaId: String) {
        dao.deletePendingEntry(mediaId)
    }

    suspend fun setMediaRating(item: MediaItem, score: Int) {
        require(score in 1..10) { "La clasificación debe estar entre 1 y 10." }
        database.withTransaction {
            dao.upsertMedia(item.toEntity())
            dao.upsertMediaRating(MediaRatingEntity(item.id, score, System.currentTimeMillis()))
        }
    }

    suspend fun clearMediaRating(mediaId: String) {
        dao.deleteMediaRating(mediaId)
    }

    suspend fun createList(name: String): Boolean {
        val cleanName = name.trim().replace(Regex("\\s+"), " ")
        val normalizedName = normalizeListName(cleanName)
        if (normalizedName.isBlank()) return false
        val inserted = dao.insertList(
            PersonalListEntity(
                listId = UUID.randomUUID().toString(),
                name = cleanName,
                normalizedName = normalizedName,
                createdAt = System.currentTimeMillis()
            )
        )
        return inserted != -1L
    }

    suspend fun addToList(item: MediaItem, listName: String) {
        database.withTransaction {
            dao.upsertMedia(item.toEntity())
            val list = dao.findListByNormalizedName(normalizeListName(listName)) ?: return@withTransaction
            dao.insertListItem(
                PersonalListItemEntity(
                    listId = list.listId,
                    mediaId = item.id,
                    position = dao.nextListPosition(list.listId),
                    addedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun removeFromList(mediaId: String, listName: String) {
        val list = dao.findListByNormalizedName(normalizeListName(listName)) ?: return
        dao.deleteListItem(list.listId, mediaId)
    }

    suspend fun addRecentSearch(query: String) {
        val clean = query.trim()
        if (clean.isBlank()) return
        dao.upsertRecentSearch(
            RecentSearchEntity(
                searchKey = clean.lowercase(Locale.ROOT),
                query = clean,
                usedAt = System.currentTimeMillis()
            )
        )
        dao.pruneRecentSearches()
    }

    suspend fun removeRecentSearch(query: String) {
        dao.deleteRecentSearch(query.trim().lowercase(Locale.ROOT))
    }

    suspend fun clearRecentSearches() {
        dao.clearRecentSearches()
    }

    suspend fun setHomeFilter(type: MediaType, genres: Set<String>) {
        preferencesStore.edit { values ->
            values[Keys.HOME_TYPE] = type.name
            values[Keys.HOME_GENRES] = genres
        }
    }

    suspend fun setDiscoverFilter(type: MediaType, genres: Set<String>) {
        preferencesStore.edit { values ->
            values[Keys.DISCOVER_TYPE] = type.name
            values[Keys.DISCOVER_GENRES] = genres
        }
    }

    suspend fun setLibraryMediaType(type: MediaType) {
        preferencesStore.edit { it[Keys.LIBRARY_TYPE] = type.name }
    }

    suspend fun setCalendarMediaType(type: MediaType) {
        preferencesStore.edit { it[Keys.CALENDAR_TYPE] = type.name }
    }

    suspend fun setProfileMediaType(type: MediaType) {
        preferencesStore.edit { it[Keys.PROFILE_TYPE] = type.name }
    }

    suspend fun setLibraryPresentation(value: String) {
        val safeValue = value.takeIf { it == "GRID" || it == "COMPACT_LIST" } ?: "GRID"
        preferencesStore.edit { it[Keys.LIBRARY_PRESENTATION] = safeValue }
    }

    private fun Preferences.mediaType(key: Preferences.Key<String>): MediaType =
        runCatching { MediaType.valueOf(this[key].orEmpty()) }.getOrDefault(MediaType.MOVIE)
}
