package dev.elfast.prisma.feature.personal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.elfast.prisma.domain.model.LibraryFilter
import dev.elfast.prisma.domain.model.LibraryItem
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType
import dev.elfast.prisma.ui.theme.PrismaColors
import kotlin.math.roundToInt

@Composable
fun LibraryScreen(
    onBack: () -> Unit,
    libraryViewModel: LibraryViewModel = viewModel(),
) {
    val state by libraryViewModel.uiState.collectAsStateWithLifecycle()
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    var itemToRate by remember { mutableStateOf<LibraryItem?>(null) }
    var itemToRemove by remember { mutableStateOf<LibraryItem?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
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
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Biblioteca",
                    color = PrismaColors.primaryText,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = "${state.items.size} títulos en esta vista",
                    color = PrismaColors.secondaryText,
                    fontSize = 12.sp,
                )
            }
            Button(onClick = { showAddDialog = true }) {
                Text("Añadir")
            }
        }

        state.message?.let { message ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = message,
                    modifier = Modifier.weight(1f),
                    color = PrismaColors.accentLight,
                    fontSize = 13.sp,
                )
                TextButton(onClick = libraryViewModel::clearMessage) {
                    Text("Cerrar")
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = state.filter == LibraryFilter.ALL,
                onClick = { libraryViewModel.setFilter(LibraryFilter.ALL) },
                label = { Text("Todo") },
            )
            FilterChip(
                selected = state.filter == LibraryFilter.WATCHED,
                onClick = { libraryViewModel.setFilter(LibraryFilter.WATCHED) },
                label = { Text("Vistas") },
            )
            FilterChip(
                selected = state.filter == LibraryFilter.PLANNED,
                onClick = { libraryViewModel.setFilter(LibraryFilter.PLANNED) },
                label = { Text("Pendientes") },
            )
        }

        if (state.isLoading) {
            Column(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                CircularProgressIndicator(color = PrismaColors.accent)
            }
        } else if (state.items.isEmpty()) {
            Column(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Movie,
                    contentDescription = null,
                    tint = PrismaColors.mutedText,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (state.filter) {
                        LibraryFilter.ALL -> "Tu biblioteca empieza aquí"
                        LibraryFilter.WATCHED -> "Todavía no has añadido títulos vistos"
                        LibraryFilter.PLANNED -> "No tienes títulos pendientes"
                    },
                    color = PrismaColors.primaryText,
                    fontWeight = FontWeight.Medium,
                )
                Text(
                    text = "Añade películas o series. Permanecerán disponibles sin conexión.",
                    color = PrismaColors.secondaryText,
                    fontSize = 13.sp,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { showAddDialog = true }) {
                    Text("Añadir primer título")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(state.items, key = { it.id }) { item ->
                    LibraryItemCard(
                        item = item,
                        onRate = { itemToRate = item },
                        onToggleStatus = {
                            val target = if (item.status == LibraryStatus.PLANNED) {
                                LibraryStatus.WATCHED
                            } else {
                                LibraryStatus.PLANNED
                            }
                            libraryViewModel.setStatus(item.id, target)
                        },
                        onRegisterWatch = { libraryViewModel.registerWatch(item.id) },
                        onRemove = { itemToRemove = item },
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AddMediaDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { title, mediaType, status, rating ->
                libraryViewModel.addMedia(title, mediaType, status, rating)
                showAddDialog = false
            },
        )
    }

    itemToRate?.let { item ->
        RatingDialog(
            title = item.media.title,
            initialRating = item.rating ?: 7,
            onDismiss = { itemToRate = null },
            onConfirm = { rating ->
                libraryViewModel.setRating(item.id, rating)
                itemToRate = null
            },
        )
    }

    itemToRemove?.let { item ->
        AlertDialog(
            onDismissRequest = { itemToRemove = null },
            title = { Text("Eliminar de la biblioteca") },
            text = {
                Text("¿Quieres quitar «${item.media.title}»? Su historial de visionados asociado también se eliminará.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        libraryViewModel.remove(item.id)
                        itemToRemove = null
                    },
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { itemToRemove = null }) {
                    Text("Cancelar")
                }
            },
        )
    }
}

@Composable
private fun LibraryItemCard(
    item: LibraryItem,
    onRate: () -> Unit,
    onToggleStatus: () -> Unit,
    onRegisterWatch: () -> Unit,
    onRemove: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = PrismaColors.surface),
    ) {
        Column(
            modifier = Modifier.padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.media.title,
                        color = PrismaColors.primaryText,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                    )
                    Text(
                        text = buildString {
                            append(if (item.media.mediaType == MediaType.MOVIE) "Película" else "Serie")
                            append(" · ")
                            append(if (item.status == LibraryStatus.WATCHED) "Vista" else "Pendiente")
                        },
                        color = PrismaColors.secondaryText,
                        fontSize = 12.sp,
                    )
                }
                IconButton(onClick = onRemove) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = "Eliminar ${item.media.title}",
                        tint = PrismaColors.mutedText,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = item.rating?.let { "Tu nota: $it/10" } ?: "Sin valorar",
                    modifier = Modifier.weight(1f),
                    color = if (item.rating == null) PrismaColors.mutedText else PrismaColors.accentLight,
                    fontSize = 13.sp,
                )
                TextButton(onClick = onRate) {
                    Text("Valorar")
                }
            }

            if (item.watchCount > 0) {
                Text(
                    text = "Visionada ${item.watchCount} ${if (item.watchCount == 1) "vez" else "veces"}",
                    color = PrismaColors.mutedText,
                    fontSize = 11.sp,
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                TextButton(onClick = onToggleStatus) {
                    Text(
                        if (item.status == LibraryStatus.PLANNED) {
                            "Marcar como vista"
                        } else {
                            "Mover a pendientes"
                        },
                    )
                }
                if (item.status == LibraryStatus.WATCHED) {
                    TextButton(onClick = onRegisterWatch) {
                        Text("Registrar repetición")
                    }
                }
            }
        }
    }
}

@Composable
private fun AddMediaDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, MediaType, LibraryStatus, Int?) -> Unit,
) {
    var title by rememberSaveable { mutableStateOf("") }
    var mediaType by rememberSaveable { mutableStateOf(MediaType.MOVIE) }
    var status by rememberSaveable { mutableStateOf(LibraryStatus.PLANNED) }
    var ratingText by rememberSaveable { mutableStateOf("") }
    val parsedRating = ratingText.toIntOrNull()
    val ratingInvalid = ratingText.isNotBlank() &&
        (parsedRating == null || parsedRating !in 1..10)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Añadir título") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Título") },
                    singleLine = true,
                )
                Text("Tipo", fontWeight = FontWeight.Medium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = mediaType == MediaType.MOVIE,
                        onClick = { mediaType = MediaType.MOVIE },
                        label = { Text("Película") },
                    )
                    FilterChip(
                        selected = mediaType == MediaType.SERIES,
                        onClick = { mediaType = MediaType.SERIES },
                        label = { Text("Serie") },
                    )
                }
                Text("Estado", fontWeight = FontWeight.Medium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = status == LibraryStatus.PLANNED,
                        onClick = { status = LibraryStatus.PLANNED },
                        label = { Text("Pendiente") },
                    )
                    FilterChip(
                        selected = status == LibraryStatus.WATCHED,
                        onClick = { status = LibraryStatus.WATCHED },
                        label = { Text("Vista") },
                    )
                }
                OutlinedTextField(
                    value = ratingText,
                    onValueChange = { ratingText = it.filter(Char::isDigit).take(2) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Valoración de 1 a 10 (opcional)") },
                    supportingText = {
                        Text(
                            if (ratingInvalid) {
                                "Introduce un número entre 1 y 10."
                            } else {
                                "Puedes valorarlo más tarde."
                            },
                        )
                    },
                    isError = ratingInvalid,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(title.trim(), mediaType, status, parsedRating)
                },
                enabled = title.isNotBlank() && !ratingInvalid,
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        },
    )
}

@Composable
private fun RatingDialog(
    title: String,
    initialRating: Int,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit,
) {
    var rating by rememberSaveable(title) { mutableStateOf(initialRating.toFloat()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Valorar") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(title, color = PrismaColors.secondaryText)
                Text(
                    text = "${rating.roundToInt()}/10",
                    color = PrismaColors.accentLight,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Slider(
                    value = rating,
                    onValueChange = { rating = it },
                    valueRange = 1f..10f,
                    steps = 8,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(rating.roundToInt()) }) {
                Text("Guardar valoración")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        },
    )
}
