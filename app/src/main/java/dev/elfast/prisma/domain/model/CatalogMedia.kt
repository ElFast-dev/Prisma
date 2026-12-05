package dev.elfast.prisma.domain.model

data class CatalogMedia(
    val tmdbId: Long?,
    val mediaType: MediaType,
    val title: String,
    val originalTitle: String? = null,
    val overview: String? = null,
    val posterPath: String? = null,
    val backdropPath: String? = null,
    val releaseDate: String? = null,
    val tmdbVoteAverage: Double? = null,
)
