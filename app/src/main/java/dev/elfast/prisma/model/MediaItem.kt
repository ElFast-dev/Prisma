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
    val recommendationIds: List<String> = emptyList(),
    // Remote catalogue fields are optional so local/test-only content remains valid.
    val tmdbId: Long? = null,
    val posterPath: String? = null,
    val backdropPath: String? = null,
    val originalLanguage: String? = null,
    val voteAverage: Double? = null,
    val voteCount: Long? = null
)
data class PersonCredit(val name: String, val role: String, val initials: String)
enum class RootDestination { PERSONAL, HOME, DISCOVER }
enum class LibraryTab { ALL, WATCHED, PENDING }

fun filterCatalog(items: List<MediaItem>, mediaType: MediaType, query: String, genres: Set<String>): List<MediaItem> {
    val normalized = query.trim().lowercase(Locale.ROOT)
    return items.filter { item ->
        item.type == mediaType &&
            (normalized.isBlank() || item.title.lowercase(Locale.ROOT).contains(normalized) || item.originalTitle.lowercase(Locale.ROOT).contains(normalized)) &&
            (genres.isEmpty() || item.genres.any(genres::contains))
    }
}

/** Returns only genres actually present for the selected content type. */
fun availableGenres(items: List<MediaItem>, mediaType: MediaType): List<String> =
    items.asSequence()
        .filter { it.type == mediaType }
        .flatMap { it.genres.asSequence() }
        .distinct()
        .sortedBy { it.lowercase(Locale.ROOT) }
        .toList()

/** Stable comparison key for custom-list names; preserves the owner's display name elsewhere. */
fun normalizeListName(value: String): String =
    value.trim().replace(Regex("""\s+"""), " ").lowercase(Locale.ROOT)

/**
 * One real viewing of a movie or series. The optional rating belongs only
 * to this occurrence and is independent of the title's global rating.
 */
data class WatchEvent(
    val id: String,
    val watchedOn: String,
    val ratingScore: Int? = null
)


private val watchEventMonthNumbers = mapOf(
    "ene" to 1, "enero" to 1, "jan" to 1, "january" to 1,
    "feb" to 2, "febrero" to 2, "february" to 2,
    "mar" to 3, "marzo" to 3, "march" to 3,
    "abr" to 4, "abril" to 4, "apr" to 4, "april" to 4,
    "may" to 5, "mayo" to 5,
    "jun" to 6, "junio" to 6, "june" to 6,
    "jul" to 7, "julio" to 7, "july" to 7,
    "ago" to 8, "agosto" to 8, "aug" to 8, "august" to 8,
    "sep" to 9, "set" to 9, "sept" to 9, "septiembre" to 9, "september" to 9,
    "oct" to 10, "octubre" to 10, "october" to 10,
    "nov" to 11, "noviembre" to 11, "november" to 11,
    "dic" to 12, "diciembre" to 12, "dec" to 12, "december" to 12
)

private val watchEventDisplayDatePattern =
    Regex("""^(\d{1,2})\s+([\p{L}.]+)\s+(\d{4})$""")

fun parseCalendarDate(value: String): LocalDate? {
    val normalized = value.trim()
    runCatching { LocalDate.parse(normalized) }.getOrNull()?.let { return it }

    val match = watchEventDisplayDatePattern.matchEntire(normalized) ?: return null
    val day = match.groupValues[1].toIntOrNull() ?: return null
    val monthToken = match.groupValues[2].lowercase(Locale.ROOT).removeSuffix(".")
    val month = watchEventMonthNumbers[monthToken] ?: return null
    val year = match.groupValues[3].toIntOrNull() ?: return null

    return runCatching { LocalDate.of(year, month, day) }.getOrNull()
}

/**
 * Formats a calendar date for display. New WatchEvent values are stored as ISO yyyy-MM-dd;
 * the parser also accepts legacy localized values so older in-memory samples remain readable.
 */
fun formatCalendarDate(value: String): String =
    parseCalendarDate(value)?.format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale("es", "PA"))) ?: value

/**
 * Sorts viewing history by the actual viewing date (newest first).
 * When dates match or cannot be parsed, later-added events stay first.
 */
fun sortWatchEventsByWatchedDate(events: List<WatchEvent>): List<WatchEvent> =
    events.withIndex()
        .sortedWith(
            compareByDescending<IndexedValue<WatchEvent>> {
                parseCalendarDate(it.value.watchedOn) ?: LocalDate.MIN
            }.thenByDescending { it.index }
        )
        .map { it.value }
