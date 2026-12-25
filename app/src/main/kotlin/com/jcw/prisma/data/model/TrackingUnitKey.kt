package com.jcw.prisma.data.model

/** Granularidad del seguimiento personal de una película o serie. */
enum class TrackingLevel(val databaseValue: String) {
    TITLE("title"),
    SEASON("season"),
    EPISODE("episode");

    companion object {
        fun fromDatabaseValue(value: String): TrackingLevel =
            entries.firstOrNull { it.databaseValue == value }
                ?: error("Nivel de seguimiento desconocido en la base de datos: $value")
    }
}

/**
 * Identificador determinista de una unidad de seguimiento.
 *
 * Una serie puede tener unidades independientes para la serie completa,
 * cada temporada y cada episodio. Una película solo admite TITLE.
 */
data class TrackingUnitKey private constructor(
    val value: String,
    val catalogItemId: String,
    val level: TrackingLevel,
    val seasonNumber: Int?,
    val episodeNumber: Int?
) {
    companion object {
        fun create(
            mediaType: CatalogMediaType,
            catalogItemId: String,
            level: TrackingLevel,
            seasonNumber: Int? = null,
            episodeNumber: Int? = null
        ): TrackingUnitKey {
            require(catalogItemId.startsWith("${mediaType.databaseValue}:")) {
                "El identificador de catálogo no coincide con el tipo de contenido."
            }

            when (level) {
                TrackingLevel.TITLE -> {
                    require(seasonNumber == null && episodeNumber == null) {
                        "La unidad TITLE no admite temporada ni episodio."
                    }
                }
                TrackingLevel.SEASON -> {
                    require(mediaType == CatalogMediaType.SERIES) {
                        "Las películas no tienen temporadas."
                    }
                    require(seasonNumber != null && seasonNumber >= 0 && episodeNumber == null) {
                        "SEASON requiere un número de temporada no negativo y ningún episodio."
                    }
                }
                TrackingLevel.EPISODE -> {
                    require(mediaType == CatalogMediaType.SERIES) {
                        "Las películas no tienen episodios."
                    }
                    require(seasonNumber != null && seasonNumber >= 0) {
                        "EPISODE requiere un número de temporada no negativo."
                    }
                    require(episodeNumber != null && episodeNumber >= 1) {
                        "EPISODE requiere un número de episodio positivo."
                    }
                }
            }

            val suffix = when (level) {
                TrackingLevel.TITLE -> "title"
                TrackingLevel.SEASON -> "season:$seasonNumber"
                TrackingLevel.EPISODE -> "season:$seasonNumber:episode:$episodeNumber"
            }

            return TrackingUnitKey(
                value = "$catalogItemId|$suffix",
                catalogItemId = catalogItemId,
                level = level,
                seasonNumber = seasonNumber,
                episodeNumber = episodeNumber
            )
        }
    }
}

/** Puntuación personal validada dentro de la escala aprobada de 1 a 10. */
@JvmInline
value class RatingScore private constructor(val value: Int) {
    companion object {
        fun of(value: Int): RatingScore {
            require(value in 1..10) { "La clasificación debe estar entre 1 y 10." }
            return RatingScore(value)
        }
    }
}
