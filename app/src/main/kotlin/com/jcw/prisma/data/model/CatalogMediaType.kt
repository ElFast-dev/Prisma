package com.jcw.prisma.data.model

/** Tipos de contenido que identifica la API de catálogo. */
enum class CatalogMediaType(val databaseValue: String) {
    MOVIE("movie"),
    SERIES("tv");

    companion object {
        fun fromDatabaseValue(value: String): CatalogMediaType =
            entries.firstOrNull { it.databaseValue == value }
                ?: error("Tipo de contenido desconocido en la base de datos: $value")
    }
}

/** Secciones derivadas de los registros, no estados excluyentes del título. */
enum class LibrarySection {
    VIEWED,
    PENDING
}
