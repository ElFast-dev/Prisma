package dev.elfast.prisma.model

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
