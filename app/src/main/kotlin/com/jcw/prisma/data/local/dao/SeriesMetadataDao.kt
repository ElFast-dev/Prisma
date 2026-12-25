package com.jcw.prisma.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.jcw.prisma.data.local.entity.SeriesEpisodeEntity
import com.jcw.prisma.data.local.entity.SeriesSeasonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SeriesMetadataDao {
    @Upsert
    suspend fun upsertSeason(season: SeriesSeasonEntity)

    @Query(
        """
        SELECT * FROM series_seasons
        WHERE series_catalog_item_id = :seriesCatalogItemId
          AND season_number = :seasonNumber
        LIMIT 1
        """
    )
    suspend fun getSeason(
        seriesCatalogItemId: String,
        seasonNumber: Int
    ): SeriesSeasonEntity?

    @Upsert
    suspend fun upsertEpisode(episode: SeriesEpisodeEntity)

    @Query("SELECT * FROM series_episodes WHERE tmdb_episode_id = :tmdbEpisodeId LIMIT 1")
    suspend fun getEpisode(tmdbEpisodeId: Long): SeriesEpisodeEntity?

    @Query(
        """
        SELECT * FROM series_seasons
        WHERE series_catalog_item_id = :seriesCatalogItemId
        ORDER BY season_number ASC
        """
    )
    fun observeSeasons(seriesCatalogItemId: String): Flow<List<SeriesSeasonEntity>>

    @Query(
        """
        SELECT * FROM series_episodes
        WHERE series_catalog_item_id = :seriesCatalogItemId
          AND season_number = :seasonNumber
        ORDER BY episode_number ASC
        """
    )
    fun observeEpisodes(
        seriesCatalogItemId: String,
        seasonNumber: Int
    ): Flow<List<SeriesEpisodeEntity>>
}
