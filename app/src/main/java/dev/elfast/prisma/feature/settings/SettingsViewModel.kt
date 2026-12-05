package dev.elfast.prisma.feature.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.elfast.prisma.data.secure.EncryptedTmdbCredentialStore
import dev.elfast.prisma.data.secure.TmdbCredentialType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class SettingsUiState(
    val isLoading: Boolean = true,
    val savedCredentialType: TmdbCredentialType? = null,
    val isSaving: Boolean = false,
    val isClearing: Boolean = false,
    val message: String? = null,
    val saveSucceeded: Boolean = false,
)

class SettingsViewModel(
    application: Application,
) : AndroidViewModel(application) {
    private val credentialStore = EncryptedTmdbCredentialStore(application)

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            try {
                val credential = withContext(Dispatchers.IO) {
                    credentialStore.load()
                }
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    savedCredentialType = credential?.type,
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "No se pudo leer la credencial guardada. Puedes intentar guardarla de nuevo.",
                )
            }
        }
    }

    fun saveCredential(type: TmdbCredentialType, value: String) {
        if (value.isBlank()) {
            _uiState.value = _uiState.value.copy(
                message = "Introduce tu credencial de TMDB.",
                saveSucceeded = false,
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isSaving = true,
                isClearing = false,
                message = null,
                saveSucceeded = false,
            )
            try {
                withContext(Dispatchers.IO) {
                    credentialStore.save(type, value)
                }
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    savedCredentialType = type,
                    message = "Credencial guardada y cifrada en este dispositivo.",
                    saveSucceeded = true,
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: IllegalArgumentException) {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    message = error.message ?: "La credencial no es válida.",
                )
            } catch (error: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    message = "No se pudo guardar la credencial. No se ha cambiado la configuración anterior.",
                )
            }
        }
    }

    fun clearCredential() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isClearing = true,
                isSaving = false,
                message = null,
                saveSucceeded = false,
            )
            try {
                withContext(Dispatchers.IO) {
                    credentialStore.clear()
                }
                _uiState.value = _uiState.value.copy(
                    isClearing = false,
                    savedCredentialType = null,
                    message = "Credencial eliminada de este dispositivo.",
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                _uiState.value = _uiState.value.copy(
                    isClearing = false,
                    message = "No se pudo eliminar la credencial protegida.",
                )
            }
        }
    }

    fun dismissMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }
}
