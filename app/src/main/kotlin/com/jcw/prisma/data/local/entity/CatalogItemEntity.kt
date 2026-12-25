package com.jcw.prisma.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.jcw.prisma.data.model.CatalogItemKey
import com.jcw.prisma.data.model.CatalogMediaType

/**
 * Copia local de los metadatos mínimos de un título de catálogo.
 *
 * Las rutas de TMDB son referencias remotas; las rutas *LocalPath apuntan a
 * archivos privados descargados. Los binarios no se almacenan en SQLite.
 */
@Entity(
    tableName = "catalog_items",
    indices = [
        Index(value = ["media_type", "tmdb_id"], unique = true),
        Index(value = ["media_type", "title"])
    ]
)
data class CatalogItemEntity(
    @PrimaryKey
    @ColumnInfo(name = "catalog_item_id")
    val catalogItemId: String,

    @ColumnInfo(name = "media_type")
    val mediaType: CatalogMediaType,

    @ColumnInfo(name = "tmdb_id")
    val tmdbId: Long,

    val title: String,

    @ColumnInfo(name = "original_title")
    val originalTitle: String? = null,

    val overview: String? = null,

    @ColumnInfo(name = "poster_path")
    val posterPath: String? = null,

    @ColumnInfo(name = "backdrop_path")
    val backdropPath: String? = null,

    @ColumnInfo(name = "poster_local_path")
    val posterLocalPath: String? = null,

    @ColumnInfo(name = "backdrop_local_path")
    val backdropLocalPath: String? = null,

    @ColumnInfo(name = "metadata_fetched_at_epoch_ms")
    val metadataFetchedAtEpochMillis: Long
) {
    init {
        require(tmdbId > 0)
        require(catalogItemId == CatalogItemKey.create(mediaType, tmdbId).value)
        require(title.isNotBlank())
    }
}

/**
 * Combina una respuesta de catálogo con el registro existente sin perder
 * campos omitidos por respuestas parciales ni rutas locales de imágenes.
 */
internal fun CatalogItemEntity.mergeWith(existing: CatalogItemEntity?): CatalogItemEntity {
    if (existing == null) return this

    require(catalogItemId == existing.catalogItemId)
    require(mediaType == existing.mediaType && tmdbId == existing.tmdbId)

    val mergedPosterPath = posterPath ?: existing.posterPath
    val mergedBackdropPath = backdropPath ?: existing.backdropPath

    return copy(
        originalTitle = originalTitle ?: existing.originalTitle,
        overview = overview ?: existing.overview,
        posterPath = mergedPosterPath,
        backdropPath = mergedBackdropPath,
        posterLocalPath = posterLocalPath ?: if (mergedPosterPath == existing.posterPath) {
            existing.posterLocalPath
        } else {
            null
        },
        backdropLocalPath = backdropLocalPath ?: if (mergedBackdropPath == existing.backdropPath) {
            existing.backdropLocalPath
        } else {
            null
        }
    )
}
