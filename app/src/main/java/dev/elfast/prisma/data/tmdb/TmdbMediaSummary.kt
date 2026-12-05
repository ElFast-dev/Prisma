package dev.elfast.prisma.data.tmdb

import dev.elfast.prisma.domain.model.MediaType

data class TmdbMediaSummary(
    val id: Long,
    val mediaType: MediaType,
    val title: String,
    val originalTitle: String?,
    val overview: String?,
    val posterPath: String?,
    val backdropPath: String?,
    val releaseDate: String?,
    val originalLanguage: String?,
    val tmdbVoteAverage: Double?,
    val voteCount: Int?,
    val popularity: Double?,
    val genreIds: List<Int>,
)

data class TmdbPage(
    val page: Int,
    val totalPages: Int,
    val totalResults: Int,
    val results: List<TmdbMediaSummary>,
)

data class TmdbImageConfiguration(
    val secureBaseUrl: String,
    val posterSizes: List<String>,
    val backdropSizes: List<String>,
) {
    fun posterUrl(path: String, preferredSize: String = "w500"): String? =
        buildImageUrl(path, posterSizes, preferredSize)

    fun backdropUrl(path: String, preferredSize: String = "w1280"): String? =
        buildImageUrl(path, backdropSizes, preferredSize)

    private fun buildImageUrl(
        path: String,
        supportedSizes: List<String>,
        preferredSize: String,
    ): String? {
        val relativePath = path.removePrefix("/")
        val validPath = path.startsWith("/") &&
            relativePath.isNotBlank() &&
            !path.contains("//") &&
            relativePath.split('/').none { it.isBlank() || it == "." || it == ".." } &&
            path.all { it.isLetterOrDigit() || it in "/._-" }
        if (!validPath) return null
        val size = when {
            preferredSize in supportedSizes -> preferredSize
            "original" in supportedSizes -> "original"
            else -> supportedSizes.lastOrNull() ?: return null
        }
        return secureBaseUrl.trimEnd('/') + "/" + size + path
    }
}
