package com.jcw.prisma

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.jcw.prisma.data.security.TmdbTokenStore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
internal fun TmdbSettingsScreen(
    tokenStore: TmdbTokenStore,
    onBack: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    var token by remember { mutableStateOf("") }
    var isConfigured by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }
    var isBusy by remember { mutableStateOf(false) }
    var showDeleteConfirmation by remember { mutableStateOf(false) }
    var messageResource by remember { mutableStateOf<Int?>(null) }
    var messageIsError by remember { mutableStateOf(false) }

    LaunchedEffect(tokenStore) {
        try {
            isConfigured = tokenStore.hasToken()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            messageResource = R.string.tmdb_token_storage_error
            messageIsError = true
        } finally {
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        SettingsHeader(
            titleResource = R.string.settings_tmdb,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.tmdb_token_explanation),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = stringResource(
                    when {
                        isLoading -> R.string.tmdb_token_loading
                        isConfigured -> R.string.tmdb_token_status_configured
                        else -> R.string.tmdb_token_status_missing
                    }
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = if (isConfigured) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedTextField(
                value = token,
                onValueChange = {
                    token = it
                    messageResource = null
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading && !isBusy,
                singleLine = true,
                label = { Text(stringResource(R.string.tmdb_token_label)) },
                placeholder = { Text(stringResource(R.string.tmdb_token_placeholder)) },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                )
            )

            Text(
                text = stringResource(R.string.tmdb_token_not_verified_note),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            messageResource?.let { resource ->
                Text(
                    text = stringResource(resource),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (messageIsError) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.primary
                )
            }

            Button(
                onClick = {
                    coroutineScope.launch {
                        isBusy = true
                        messageResource = null
                        try {
                            tokenStore.saveToken(token)
                            token = ""
                            isConfigured = true
                            messageIsError = false
                            messageResource = R.string.tmdb_token_saved
                        } catch (cancelled: CancellationException) {
                            throw cancelled
                        } catch (_: Exception) {
                            messageIsError = true
                            messageResource = R.string.tmdb_token_storage_error
                        } finally {
                            isBusy = false
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading && !isBusy && token.isNotBlank()
            ) {
                Text(
                    stringResource(
                        if (isConfigured) R.string.tmdb_token_replace
                        else R.string.tmdb_token_save
                    )
                )
            }

            if (isConfigured) {
                OutlinedButton(
                    onClick = { showDeleteConfirmation = true },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isLoading && !isBusy
                ) {
                    Text(stringResource(R.string.tmdb_token_delete))
                }
            }
        }
    }

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirmation = false },
            title = { Text(stringResource(R.string.tmdb_token_delete_title)) },
            text = { Text(stringResource(R.string.tmdb_token_delete_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation = false
                        coroutineScope.launch {
                            isBusy = true
                            messageResource = null
                            try {
                                tokenStore.clearToken()
                                token = ""
                                isConfigured = false
                                messageIsError = false
                                messageResource = R.string.tmdb_token_deleted
                            } catch (cancelled: CancellationException) {
                                throw cancelled
                            } catch (_: Exception) {
                                messageIsError = true
                                messageResource = R.string.tmdb_token_storage_error
                            } finally {
                                isBusy = false
                            }
                        }
                    }
                ) {
                    Text(stringResource(R.string.tmdb_token_delete_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirmation = false }) {
                    Text(stringResource(R.string.tmdb_token_cancel))
                }
            }
        )
    }
}
