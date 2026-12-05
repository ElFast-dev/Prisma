package dev.elfast.prisma.feature.discover

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.elfast.prisma.data.local.PrismaDatabase
import dev.elfast.prisma.data.secure.EncryptedTmdbCredentialStore
import dev.elfast.prisma.data.tmdb.TmdbApiClient
import dev.elfast.prisma.data.tmdb.TmdbApiException
import dev.elfast.prisma.data.tmdb.TmdbCatalogRepository
import dev.elfast.prisma.data.tmdb.TmdbCatalogRepositoryImpl
import dev.elfast.prisma.data.tmdb.TmdbImageConfiguration
import dev.elfast.prisma.domain.model.CatalogMedia
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DiscoverUiState(
    val mediaType: MediaType = MediaType.MOVIE,
    val query: String = "",
    val items: List<CatalogMedia> = emptyList(),
    val isRefreshing: Boolean = false,
    val message: String? = null,
    val imageConfiguration: TmdbImageConfiguration? = null,
)

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class DiscoverViewModel(
    application: Application,
) : AndroidViewModel(application) {
    private val mediaType = MutableStateFlow(MediaType.MOVIE)
    private val query = MutableStateFlow("")
    private val refreshTrigger = MutableStateFlow(0)
    private val isRefreshing = MutableStateFlow(true)
    private val message = MutableStateFlow<String?>(null)

    private val credentialStore = EncryptedTmdbCredentialStore(application)
    private val repository: TmdbCatalogRepository = TmdbCatalogRepositoryImpl(
        dao = PrismaDatabase.getInstance(application).libraryDao(),
        apiClient = TmdbApiClient(credentialProvider = credentialStore),
        context = application,
    )

    private val catalogItems = combine(mediaType, query) { type, search ->
        type to search
    }.flatMapLatest { (type, search) ->
        repository.observeCatalog(type, search)
    }

    private val baseUiState = combine(
        mediaType,
        query,
        catalogItems,
        isRefreshing,
        message,
    ) { type, search, items, refreshing, currentMessage ->
        DiscoverUiState(
            mediaType = type,
            query = search,
            items = items,
            isRefreshing = refreshing,
            message = currentMessage,
        )
    }

    val uiState: StateFlow<DiscoverUiState> = combine(
        baseUiState,
        repository.imageConfiguration,
    ) { state, imageConfiguration ->
        state.copy(imageConfiguration = imageConfiguration)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DiscoverUiState(isRefreshing = true),
    )

    init {
        viewModelScope.launch {
            combine(
                mediaType,
                query.debounce(350).distinctUntilChanged(),
                refreshTrigger,
            ) { type, search, _ ->
                type to search
            }.collectLatest { (type, search) ->
                isRefreshing.value = true
                message.value = null
                try {
                    repository.refreshCatalog(type, search)
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (error: Exception) {
                    message.value = userFacingMessage(error)
                } finally {
                    isRefreshing.value = false
                }
            }
        }
    }

    fun setMediaType(value: MediaType) {
        if (mediaType.value != value) {
            mediaType.value = value
            isRefreshing.value = true
            message.value = null
        }
    }

    fun setQuery(value: String) {
        val normalized = value.take(MAX_QUERY_LENGTH)
        if (query.value != normalized) {
            query.value = normalized
            isRefreshing.value = true
            message.value = null
        }
    }

    fun refresh() {
        refreshTrigger.value += 1
    }

    fun addToLibrary(media: CatalogMedia, status: LibraryStatus) {
        viewModelScope.launch {
            try {
                val added = repository.addToLibrary(media, status)
                message.value = if (added) {
                    if (status == LibraryStatus.WATCHED) {
                        "Añadido a tu biblioteca como visto."
                    } else {
                        "Añadido a tus pendientes."
                    }
                } else {
                    "Este título ya estaba en tu biblioteca. Se conservaron tu estado, valoración e historial."
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                message.value = "No se pudo añadir el título. Tu biblioteca no se ha modificado."
            }
        }
    }

    fun clearMessage() {
        message.value = null
    }

    private fun userFacingMessage(error: Exception): String = when (error) {
        is TmdbApiException.MissingCredential ->
            "Configura tu credencial personal de TMDB en Ajustes para explorar el catálogo."
        is TmdbApiException.CredentialStorageUnavailable ->
            "No se pudo leer la credencial protegida. Revisa Ajustes."
        is TmdbApiException.InvalidCredential ->
            "TMDB rechazó la credencial. Comprueba su tipo y valor en Ajustes."
        is TmdbApiException.RateLimited ->
            "TMDB ha limitado temporalmente las solicitudes. Inténtalo de nuevo más tarde."
        is TmdbApiException.NetworkUnavailable,
        is TmdbApiException.ServiceUnavailable ->
            "No se pudo conectar con TMDB. Se mantienen los resultados guardados y tu biblioteca local."
        else ->
            "No se pudo actualizar el catálogo. Tus datos personales permanecen intactos."
    }

    private companion object {
        const val MAX_QUERY_LENGTH = 200
    }
}