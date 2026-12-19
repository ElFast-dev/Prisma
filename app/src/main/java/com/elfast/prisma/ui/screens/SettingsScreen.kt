package com.elfast.prisma.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.elfast.prisma.core.model.ThemeMode
import com.elfast.prisma.core.model.TmdbCredentialKind
import com.elfast.prisma.data.security.TmdbCredentialVault
import com.elfast.prisma.data.tmdb.TmdbCredentialValidator
import com.elfast.prisma.data.tmdb.TmdbValidationResult
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    credentialVault: TmdbCredentialVault,
    validator: TmdbCredentialValidator,
    themeMode: ThemeMode,
    onThemeModeChanged: (ThemeMode) -> Unit,
    onBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val configured by credentialVault.isConfigured.collectAsState(initial = false)

    var credentialKind by rememberSaveable { mutableStateOf(TmdbCredentialKind.READ_ACCESS_TOKEN) }
    // Keep the secret out of saved-instance-state bundles.
    var credential by remember { mutableStateOf("") }
    var revealCredential by rememberSaveable { mutableStateOf(false) }
    var validating by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var messageIsError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Volver")
            }
            Column {
                Text("Ajustes", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(
                    "Personaliza tu experiencia Prisma.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Apariencia", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Text("Elige cómo quieres ver Prisma.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThemeMode.entries.forEach { mode ->
                        FilterChip(
                            selected = themeMode == mode,
                            onClick = { onThemeModeChanged(mode) },
                            label = { Text(mode.displayName) }
                        )
                    }
                }
                Text(
                    "Sistema adapta Obsidiana o Cuarzo al modo claro u oscuro de Android.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Catálogo TMDB", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Text(
                    "Introduce tu propia credencial. Prisma la valida directamente con TMDB y la guarda cifrada en este dispositivo.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = credentialKind == TmdbCredentialKind.READ_ACCESS_TOKEN,
                        onClick = {
                            credentialKind = TmdbCredentialKind.READ_ACCESS_TOKEN
                            message = null
                        },
                        label = { Text("Read Access Token") }
                    )
                    FilterChip(
                        selected = credentialKind == TmdbCredentialKind.API_KEY_V3,
                        onClick = {
                            credentialKind = TmdbCredentialKind.API_KEY_V3
                            message = null
                        },
                        label = { Text("API Key v3") }
                    )
                }
                OutlinedTextField(
                    value = credential,
                    onValueChange = {
                        credential = it
                        message = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(credentialKind.displayName) },
                    placeholder = { Text("Pega tu credencial TMDB") },
                    minLines = 2,
                    maxLines = 4,
                    visualTransformation = if (revealCredential) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { revealCredential = !revealCredential }) {
                            Icon(
                                if (revealCredential) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                contentDescription = if (revealCredential) "Ocultar credencial" else "Mostrar credencial"
                            )
                        }
                    }
                )
                Button(
                    onClick = {
                        scope.launch {
                            validating = true
                            message = null
                            messageIsError = false
                            when (val result = validator.validate(credentialKind, credential)) {
                                TmdbValidationResult.Valid -> {
                                    runCatching {
                                        credentialVault.save(credentialKind, credential.trim())
                                    }.onSuccess {
                                        credential = ""
                                        message = "Credencial verificada y guardada de forma cifrada en este dispositivo."
                                    }.onFailure {
                                        messageIsError = true
                                        message = "TMDB respondió correctamente, pero no fue posible guardar la credencial de forma segura."
                                    }
                                }
                                TmdbValidationResult.InvalidCredentials -> {
                                    messageIsError = true
                                    message = "TMDB rechazó la credencial. Comprueba que sea correcta y que corresponda al tipo seleccionado."
                                }
                                TmdbValidationResult.InvalidFormat -> {
                                    messageIsError = true
                                    message = "La credencial está vacía o tiene un formato no válido."
                                }
                                TmdbValidationResult.RateLimited -> {
                                    messageIsError = true
                                    message = "TMDB está limitando temporalmente las consultas. Inténtalo más tarde."
                                }
                                TmdbValidationResult.ServiceUnavailable -> {
                                    messageIsError = true
                                    message = "TMDB no está disponible temporalmente."
                                }
                                TmdbValidationResult.NetworkError -> {
                                    messageIsError = true
                                    message = "No se pudo conectar con TMDB. Comprueba tu conexión a Internet."
                                }
                                is TmdbValidationResult.UnexpectedStatus -> {
                                    messageIsError = true
                                    message = "TMDB respondió con un estado inesperado (${result.code})."
                                }
                            }
                            validating = false
                        }
                    },
                    enabled = !validating && credential.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (validating) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.size(9.dp))
                        Text("Verificando…")
                    } else {
                        Text(if (configured) "Verificar y actualizar" else "Verificar y guardar")
                    }
                }
                if (configured) {
                    OutlinedButton(
                        onClick = {
                            scope.launch {
                                runCatching { credentialVault.clear() }
                                    .onSuccess {
                                        messageIsError = false
                                        message = "La credencial guardada se eliminó de este dispositivo."
                                    }
                                    .onFailure {
                                        messageIsError = true
                                        message = "No fue posible eliminar la credencial."
                                    }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Eliminar credencial guardada")
                    }
                    Text(
                        "Hay una credencial guardada. Por seguridad, Prisma no vuelve a mostrar su contenido.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                message?.let {
                    Text(
                        text = it,
                        color = if (messageIsError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        Text(
            "La credencial se envía a TMDB para validación. Prisma no utiliza un servidor propio para almacenarla.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(12.dp))
    }
}
