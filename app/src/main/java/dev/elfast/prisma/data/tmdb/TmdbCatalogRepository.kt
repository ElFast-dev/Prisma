package dev.elfast.prisma.data.tmdb

import android.content.Context
import dev.elfast.prisma.data.local.LibraryDao
import dev.elfast.prisma.data.local.entity.MediaEntity
import dev.elfast.prisma.domain.model.CatalogMedia
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import java.util.Locale

interface TmdbCatalogRepository {
    val imageConfiguration: StateFlow<TmdbImageConfiguration?>

    fun observeCatalog(mediaType: MediaType, query: String): Flow<List<CatalogMedia>>

    suspend fun refreshCatalog(mediaType: MediaType, query: String)

    suspend fun addToLibrary(media: CatalogMedia, status: LibraryStatus): Boolean
}

class TmdbCatalogRepositoryImpl(
    private val dao: LibraryDao,
    private val apiClient: TmdbApiClient,
    context: Context,
) : TmdbCatalogRepository {
    private val imageConfigurationStore = TmdbImageConfigurationStore(context)
    private val mutableImageConfiguration = MutableStateFlow(imageConfigurationStore.load())

    override val imageConfiguration: StateFlow<TmdbImageConfiguration?> =
        mutableImageConfiguration.asStateFlow()

    override fun observeCatalog(
        mediaType: MediaType,
        query: String,
    ): Flow<List<CatalogMedia>> = dao.observeCatalog(
        mediaType = mediaType,
        queryKey = queryKey(query),
    ).map { media ->
        media.map { entity ->
            CatalogMedia(
                tmdbId = entity.tmdbId,
                mediaType = entity.mediaType,
                title = entity.title,
                originalTitle = entity.originalTitle,
                overview = entity.overview,
                posterPath = entity.posterPath,
                backdropPath = entity.backdropPath,
                releaseDate = entity.releaseDate,
                tmdbVoteAverage = entity.tmdbVoteAverage,
            )
        }
    }

    override suspend fun refreshCatalog(mediaType: MediaType, query: String) {
        val normalizedQuery = query.trim()
        val page = when {
            normalizedQuery.isNotEmpty() && mediaType == MediaType.MOVIE ->
                apiClient.searchMovies(normalizedQuery)
            normalizedQuery.isNotEmpty() && mediaType == MediaType.SERIES ->
                apiClient.searchSeries(normalizedQuery)
            mediaType == MediaType.MOVIE -> apiClient.popularMovies()
            else -> apiClient.popularSeries()
        }

        val now = System.currentTimeMillis()
        val key = queryKey(normalizedQuery)
        dao.cacheCatalogResults(
            items = page.results.mapIndexed { index, summary ->
                MediaEntity(
                    tmdbId = summary.id,
                    mediaType = summary.mediaType,
                    title = summary.title,
                    originalTitle = summary.originalTitle,
                    overview = summary.overview,
                    posterPath = summary.posterPath,
                    backdropPath = summary.backdropPath,
                    releaseDate = summary.releaseDate,
                    tmdbVoteAverage = summary.tmdbVoteAverage,
                    updatedAt = now - index,
                )
            },
            mediaType = mediaType,
            queryKey = key,
            fetchedAt = now,
        )

        if (imageConfigurationStore.shouldRefresh()) {
            try {
                val configuration = apiClient.imageConfiguration()
                imageConfigurationStore.save(configuration)
                mutableImageConfiguration.value = configuration
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                // Catalog rows have already been saved; image configuration is best-effort.
            }
        }
    }

    private fun queryKey(query: String): String =
        query.trim()
            .lowercase(Locale.ROOT)
            .replace(Regex("\\s+"), " ")

    override suspend fun addToLibrary(
        media: CatalogMedia,
        status: LibraryStatus,
    ): Boolean {
        val now = System.currentTimeMillis()
        return dao.addCatalogToLibraryIfMissing(
            media = MediaEntity(
                tmdbId = requireNotNull(media.tmdbId),
                mediaType = media.mediaType,
                title = media.title,
                originalTitle = media.originalTitle,
                overview = media.overview,
                posterPath = media.posterPath,
                backdropPath = media.backdropPath,
                releaseDate = media.releaseDate,
                tmdbVoteAverage = media.tmdbVoteAverage,
                updatedAt = now,
            ),
            status = status,
            now = now,
        )
    }
}