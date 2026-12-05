package dev.elfast.prisma.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.elfast.prisma.data.secure.TmdbCredentialType
import dev.elfast.prisma.ui.theme.PrismaColors

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    settingsViewModel: SettingsViewModel = viewModel(),
) {
    val state by settingsViewModel.uiState.collectAsStateWithLifecycle()
    var selectedType by remember { mutableStateOf(TmdbCredentialType.READ_ACCESS_TOKEN) }
    var credentialInput by remember { mutableStateOf("") }
    var showCredential by remember { mutableStateOf(false) }
    var showClearConfirmation by remember { mutableStateOf(false) }

    LaunchedEffect(state.savedCredentialType) {
        state.savedCredentialType?.let { selectedType = it }
    }
    LaunchedEffect(state.saveSucceeded) {
        if (state.saveSucceeded) {
            credentialInput = ""
            showCredential = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Volver",
                    tint = PrismaColors.primaryText,
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = "Ajustes",
                    color = PrismaColors.primaryText,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = "Configura tu conexión personal con TMDB.",
                    color = PrismaColors.secondaryText,
                    fontSize = 13.sp,
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Catálogo de TMDB",
                color = PrismaColors.primaryText,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Prisma utiliza tu propia credencial. No incluye una clave compartida.",
                color = PrismaColors.secondaryText,
                fontSize = 13.sp,
                lineHeight = 19.sp,
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = PrismaColors.surface),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(
                    text = "Tipo de credencial",
                    color = PrismaColors.primaryText,
                    fontWeight = FontWeight.Medium,
                )
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = selectedType == TmdbCredentialType.READ_ACCESS_TOKEN,
                        onClick = { selectedType = TmdbCredentialType.READ_ACCESS_TOKEN },
                        label = { Text("API Read Access Token (recomendado)") },
                    )
                    FilterChip(
                        selected = selectedType == TmdbCredentialType.API_KEY_V3,
                        onClick = { selectedType = TmdbCredentialType.API_KEY_V3 },
                        label = { Text("API Key v3") },
                    )
                }

                Text(
                    text = if (selectedType == TmdbCredentialType.READ_ACCESS_TOKEN) {
                        "El token Bearer se envía en el encabezado Authorization y sirve para las API v3 y v4."
                    } else {
                        "La API Key v3 se envía como parámetro de autenticación en las solicitudes v3."
                    },
                    color = PrismaColors.secondaryText,
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                )

                OutlinedTextField(
                    value = credentialInput,
                    onValueChange = { credentialInput = it.take(4_096) },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(
                            if (selectedType == TmdbCredentialType.READ_ACCESS_TOKEN) {
                                "Token de lectura"
                            } else {
                                "API Key v3"
                            },
                        )
                    },
                    placeholder = { Text("Pega aquí tu credencial") },
                    singleLine = true,
                    visualTransformation = if (showCredential) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.None,
                        autoCorrectEnabled = false,
                        keyboardType = KeyboardType.Password,
                    ),
                    trailingIcon = {
                        IconButton(onClick = { showCredential = !showCredential }) {
                            Icon(
                                imageVector = if (showCredential) {
                                    Icons.Outlined.VisibilityOff
                                } else {
                                    Icons.Outlined.Visibility
                                },
                                contentDescription = if (showCredential) {
                                    "Ocultar credencial"
                                } else {
                                    "Mostrar credencial"
                                },
                                tint = PrismaColors.mutedText,
                            )
                        }
                    },
                )

                Button(
                    onClick = {
                        settingsViewModel.saveCredential(selectedType, credentialInput)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = credentialInput.isNotBlank() && !state.isSaving && !state.isLoading,
                ) {
                    if (state.isSaving) {
                        CircularProgressIndicator()
                    } else {
                        Text("Guardar credencial")
                    }
                }

                if (state.savedCredentialType != null) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Credencial configurada",
                                color = PrismaColors.accentLight,
                                fontWeight = FontWeight.Medium,
                                fontSize = 13.sp,
                            )
                            Text(
                                text = credentialLabel(state.savedCredentialType),
                                color = PrismaColors.secondaryText,
                                fontSize = 12.sp,
                            )
                        }
                        TextButton(
                            onClick = { showClearConfirmation = true },
                            enabled = !state.isClearing,
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = PrismaColors.surface),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp),
            ) {
                Text(
                    text = "Privacidad y almacenamiento",
                    color = PrismaColors.primaryText,
                    fontWeight = FontWeight.Medium,
                )
                Text(
                    text = "La credencial se cifra con AES-GCM usando una clave protegida por Android Keystore. El secreto no se muestra de nuevo después de guardarlo y no se almacena en el repositorio.",
                    color = PrismaColors.secondaryText,
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                )
                Text(
                    text = "La biblioteca personal seguirá disponible aunque TMDB no responda o no haya conexión.",
                    color = PrismaColors.secondaryText,
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                )
            }
        }

        state.message?.let { message ->
            Text(
                text = message,
                color = if (
                    state.saveSucceeded ||
                    state.savedCredentialType == null && message.startsWith("Credencial eliminada")
                ) {
                    PrismaColors.accentLight
                } else {
                    PrismaColors.secondaryText
                },
                fontSize = 13.sp,
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }

    if (showClearConfirmation) {
        AlertDialog(
            onDismissRequest = { showClearConfirmation = false },
            title = { Text("Eliminar credencial") },
            text = {
                Text("¿Quieres eliminar la credencial TMDB guardada en este dispositivo? La biblioteca local no se verá afectada.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        settingsViewModel.clearCredential()
                        credentialInput = ""
                        showClearConfirmation = false
                    },
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearConfirmation = false }) {
                    Text("Cancelar")
                }
            },
        )
    }
}

private fun credentialLabel(type: TmdbCredentialType?): String = when (type) {
    TmdbCredentialType.API_KEY_V3 -> "API Key v3"
    TmdbCredentialType.READ_ACCESS_TOKEN -> "API Read Access Token"
    null -> "Sin configurar"
}
