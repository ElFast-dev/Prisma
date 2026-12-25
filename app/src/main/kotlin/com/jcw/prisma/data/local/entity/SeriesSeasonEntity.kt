package com.jcw.prisma.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.time.LocalDate

/** Metadatos cacheados de una temporada; la clave es serie + número. */
@Entity(
    tableName = "series_seasons",
    primaryKeys = ["series_catalog_item_id", "season_number"],
    foreignKeys = [
        ForeignKey(
            entity = CatalogItemEntity::class,
            parentColumns = ["catalog_item_id"],
            childColumns = ["series_catalog_item_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class SeriesSeasonEntity(
    @ColumnInfo(name = "series_catalog_item_id")
    val seriesCatalogItemId: String,

    @ColumnInfo(name = "season_number")
    val seasonNumber: Int,

    @ColumnInfo(name = "tmdb_season_id")
    val tmdbSeasonId: Long?,

    val title: String,

    val overview: String? = null,

    @ColumnInfo(name = "air_date")
    val airDate: LocalDate? = null,

    @ColumnInfo(name = "poster_path")
    val posterPath: String? = null,

    @ColumnInfo(name = "poster_local_path")
    val posterLocalPath: String? = null,

    @ColumnInfo(name = "metadata_fetched_at_epoch_ms")
    val metadataFetchedAtEpochMillis: Long
) {
    init {
        require(seasonNumber >= 0)
        require(title.isNotBlank())
    }
}

internal fun SeriesSeasonEntity.mergeWith(existing: SeriesSeasonEntity?): SeriesSeasonEntity {
    if (existing == null) return this
    require(seriesCatalogItemId == existing.seriesCatalogItemId)
    require(seasonNumber == existing.seasonNumber)

    val mergedPosterPath = posterPath ?: existing.posterPath
    return copy(
        tmdbSeasonId = tmdbSeasonId ?: existing.tmdbSeasonId,
        overview = overview ?: existing.overview,
        airDate = airDate ?: existing.airDate,
        posterPath = mergedPosterPath,
        posterLocalPath = posterLocalPath ?: if (mergedPosterPath == existing.posterPath) {
            existing.posterLocalPath
        } else {
            null
        }
    )
}
