package com.jcw.prisma.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import java.time.LocalDate

/** Metadatos cacheados de un episodio perteneciente a una temporada. */
@Entity(
    tableName = "series_episodes",
    primaryKeys = ["tmdb_episode_id"],
    foreignKeys = [
        ForeignKey(
            entity = SeriesSeasonEntity::class,
            parentColumns = ["series_catalog_item_id", "season_number"],
            childColumns = ["series_catalog_item_id", "season_number"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(
            value = ["series_catalog_item_id", "season_number", "episode_number"],
            unique = true
        )
    ]
)
data class SeriesEpisodeEntity(
    @ColumnInfo(name = "tmdb_episode_id")
    val tmdbEpisodeId: Long,

    @ColumnInfo(name = "series_catalog_item_id")
    val seriesCatalogItemId: String,

    @ColumnInfo(name = "season_number")
    val seasonNumber: Int,

    @ColumnInfo(name = "episode_number")
    val episodeNumber: Int,

    val title: String,

    val overview: String? = null,

    @ColumnInfo(name = "air_date")
    val airDate: LocalDate? = null,

    @ColumnInfo(name = "still_path")
    val stillPath: String? = null,

    @ColumnInfo(name = "still_local_path")
    val stillLocalPath: String? = null,

    @ColumnInfo(name = "runtime_minutes")
    val runtimeMinutes: Int? = null,

    @ColumnInfo(name = "metadata_fetched_at_epoch_ms")
    val metadataFetchedAtEpochMillis: Long
) {
    init {
        require(tmdbEpisodeId > 0)
        require(seasonNumber >= 0)
        require(episodeNumber > 0)
        require(title.isNotBlank())
        require(runtimeMinutes == null || runtimeMinutes >= 0)
    }
}

internal fun SeriesEpisodeEntity.mergeWith(existing: SeriesEpisodeEntity?): SeriesEpisodeEntity {
    if (existing == null) return this
    require(tmdbEpisodeId == existing.tmdbEpisodeId)
    require(seriesCatalogItemId == existing.seriesCatalogItemId)
    require(seasonNumber == existing.seasonNumber)
    require(episodeNumber == existing.episodeNumber)

    val mergedStillPath = stillPath ?: existing.stillPath
    return copy(
        overview = overview ?: existing.overview,
        airDate = airDate ?: existing.airDate,
        stillPath = mergedStillPath,
        stillLocalPath = stillLocalPath ?: if (mergedStillPath == existing.stillPath) {
            existing.stillLocalPath
        } else {
            null
        },
        runtimeMinutes = runtimeMinutes ?: existing.runtimeMinutes
    )
}
