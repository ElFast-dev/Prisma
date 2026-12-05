package dev.elfast.prisma.domain.model

enum class MediaType {
    MOVIE,
    SERIES,
}

enum class LibraryStatus {
    WATCHED,
    PLANNED,
}

enum class LibraryFilter {
    ALL,
    WATCHED,
    PLANNED,
}
