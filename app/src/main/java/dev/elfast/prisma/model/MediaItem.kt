package dev.elfast.prisma.model

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

enum class MediaType(val label: String) { MOVIE("Películas"), TV("Series") }
data class MediaItem(
    val id: String,
    val type: MediaType,
    val title: String,
    val originalTitle: String,
    val releaseDate: String,
    val countryCode: String,
    val runtime: String,
    val genres: List<String>,
    val status: String,
    val overview: String,
    val palette: List<Long>,
    val collection: String? = null,
    val people: List<PersonCredit> = emptyList(),
    val recommendationIds: List<String> = emptyList()
)
data class PersonCredit(val name: String, val role: String, val initials: String)
enum class RootDestination { PERSONAL, HOME, DISCOVER }
enum class LibraryTab { ALL, WATCHED, PENDING }

fun filterCatalog(items: List<MediaItem>, mediaType: MediaType, query: String, genres: Set<String>): List<MediaItem> {
    val normalized = query.trim().lowercase()
    return items.filter { item ->
        item.type == mediaType &&
            (normalized.isBlank() || item.title.lowercase().contains(normalized) || item.originalTitle.lowercase().contains(normalized)) &&
            (genres.isEmpty() || item.genres.any(genres::contains))
    }
}

/**
 * One real viewing of a movie or series. The optional rating belongs only
 * to this occurrence and is independent of the title's global rating.
 */
data class WatchEvent(
    val id: String,
    val watchedOn: String,
    val ratingScore: Int? = null
)


private val watchEventDateFormatters = listOf(
    DateTimeFormatter.ISO_LOCAL_DATE,
    DateTimeFormatter.ofPattern("d MMM uuuu", Locale("es", "PA")),
    DateTimeFormatter.ofPattern("d MMM uuuu", Locale.ENGLISH)
)

private fun parseWatchEventDate(value: String): LocalDate? =
    watchEventDateFormatters.firstNotNullOfOrNull { formatter ->
        runCatching { LocalDate.parse(value.trim(), formatter) }.getOrNull()
    }

/**
 * Sorts viewing history by the actual viewing date (newest first).
 * When dates match or cannot be parsed, later-added events stay first.
 */
fun sortWatchEventsByWatchedDate(events: List<WatchEvent>): List<WatchEvent> =
    events.withIndex()
        .sortedWith(
            compareByDescending<IndexedValue<WatchEvent>> {
                parseWatchEventDate(it.value.watchedOn) ?: LocalDate.MIN
            }.thenByDescending { it.index }
        )
        .map { it.value }
