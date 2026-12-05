package dev.elfast.prisma.feature.personal

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.elfast.prisma.data.LibraryRepository
import dev.elfast.prisma.data.LibraryRepositoryImpl
import dev.elfast.prisma.data.local.PrismaDatabase
import dev.elfast.prisma.domain.model.CatalogMedia
import dev.elfast.prisma.domain.model.LibraryFilter
import dev.elfast.prisma.domain.model.LibraryItem
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LibraryUiState(
    val filter: LibraryFilter = LibraryFilter.ALL,
    val items: List<LibraryItem> = emptyList(),
    val isLoading: Boolean = false,
    val message: String? = null,
)

class LibraryViewModel(
    application: Application,
) : AndroidViewModel(application) {
    private val repository: LibraryRepository = LibraryRepositoryImpl(
        PrismaDatabase.getInstance(application).libraryDao(),
    )

    private val filter = MutableStateFlow(LibraryFilter.ALL)
    private val message = MutableStateFlow<String?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<LibraryUiState> = combine(
        filter,
        filter.flatMapLatest(repository::observeLibrary),
        message,
    ) { selectedFilter, items, currentMessage ->
        LibraryUiState(
            filter = selectedFilter,
            items = items,
            isLoading = false,
            message = currentMessage,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = LibraryUiState(isLoading = true),
    )

    fun setFilter(value: LibraryFilter) {
        filter.value = value
    }

    fun addMedia(
        title: String,
        mediaType: MediaType,
        status: LibraryStatus,
        rating: Int?,
    ) {
        performOperation("Añadido a tu biblioteca.") {
            repository.add(
                media = CatalogMedia(
                    tmdbId = null,
                    mediaType = mediaType,
                    title = title,
                ),
                status = status,
                rating = rating,
            )
        }
    }

    fun setStatus(entryId: Long, status: LibraryStatus) {
        performOperation("Estado actualizado.") {
            repository.setStatus(entryId, status)
        }
    }

    fun setRating(entryId: Long, rating: Int?) {
        performOperation("Valoración guardada.") {
            repository.setRating(entryId, rating)
        }
    }

    fun registerWatch(entryId: Long) {
        performOperation("Nuevo visionado registrado.") {
            repository.registerWatch(
                entryId = entryId,
                watchedAt = System.currentTimeMillis(),
                rating = null,
                notes = null,
            )
        }
    }

    fun remove(entryId: Long) {
        performOperation("Título eliminado de tu biblioteca.") {
            repository.remove(entryId)
        }
    }

    fun clearMessage() {
        message.value = null
    }

    private fun performOperation(
        successMessage: String,
        operation: suspend () -> Unit,
    ) {
        viewModelScope.launch {
            try {
                operation()
                message.value = successMessage
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: IllegalArgumentException) {
                message.value = error.message ?: "Revisa los datos introducidos."
            } catch (error: Exception) {
                message.value = "No se pudo guardar el cambio. La biblioteca local permanece sin cambios."
            }
        }
    }
}
