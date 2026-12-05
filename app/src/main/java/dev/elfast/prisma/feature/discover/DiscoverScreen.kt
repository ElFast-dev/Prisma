package dev.elfast.prisma.feature.discover

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import dev.elfast.prisma.domain.model.CatalogMedia
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType
import dev.elfast.prisma.ui.components.SearchHeader
import dev.elfast.prisma.ui.theme.PrismaColors

@Composable
fun DiscoverScreen(
    onFiltersClick: () -> Unit,
    onSettingsClick: () -> Unit,
    discoverViewModel: DiscoverViewModel = viewModel(),
) {
    val state by discoverViewModel.uiState.collectAsStateWithLifecycle()
    var selectedMedia by remember { mutableStateOf<CatalogMedia?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        SearchHeader(
            query = state.query,
            onQueryChange = discoverViewModel::setQuery,
            onFiltersClick = onFiltersClick,
            onSettingsClick = onSettingsClick,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = state.mediaType == MediaType.MOVIE,
                onClick = { discoverViewModel.setMediaType(MediaType.MOVIE) },
                label = { Text("Películas") },
            )
            FilterChip(
                selected = state.mediaType == MediaType.SERIES,
                onClick = { discoverViewModel.setMediaType(MediaType.SERIES) },
                label = { Text("Series") },
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = if (state.query.isBlank()) {
                    if (state.mediaType == MediaType.MOVIE) "Películas populares" else "Series populares"
                } else {
                    if (state.mediaType == MediaType.MOVIE) "Resultados de películas" else "Resultados de series"
                },
                modifier = Modifier.weight(1f),
                color = PrismaColors.primaryText,
                fontSize = 21.sp,
                fontWeight = FontWeight.SemiBold,
            )
            IconButton(onClick = discoverViewModel::refresh) {
                Icon(
                    imageVector = Icons.Outlined.Refresh,
                    contentDescription = "Actualizar catálogo",
                    tint = PrismaColors.secondaryText,
                )
            }
        }

        state.message?.let { message ->
            Text(
                text = message,
                color = PrismaColors.accentLight,
                fontSize = 12.sp,
                lineHeight = 18.sp,
            )
        }

        if (state.isRefreshing && state.items.isNotEmpty()) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                color = PrismaColors.accent,
            )
        }

        if (state.items.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                if (state.isRefreshing) {
                    CircularProgressIndicator(color = PrismaColors.accent)
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = if (state.query.isBlank()) {
                                "Todavía no hay títulos en caché."
                            } else {
                                "No hay resultados guardados para esta búsqueda."
                            },
                            color = PrismaColors.primaryText,
                            fontWeight = FontWeight.Medium,
                        )
                        Text(
                            text = "Configura tu credencial de TMDB en Ajustes y vuelve a intentarlo.",
                            color = PrismaColors.secondaryText,
                            fontSize = 13.sp,
                        )
                        TextButton(onClick = discoverViewModel::refresh) {
                            Text("Reintentar")
                        }
                    }
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(
                    items = state.items,
                    key = { it.tmdbId ?: it.title.hashCode().toLong() },
                ) { media ->
                    PosterTile(
                        media = media,
                        imageUrl = media.posterPath?.let {
                            state.imageConfiguration?.posterUrl(it)
                        },
                        onClick = { selectedMedia = media },
                    )
                }
            }
        }
    }

    selectedMedia?.let { media ->
        AlertDialog(
            onDismissRequest = { selectedMedia = null },
            title = { Text(media.title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = buildString {
                            append(if (media.mediaType == MediaType.MOVIE) "Película" else "Serie")
                            media.releaseDate?.take(4)?.let {
                                append(" · ")
                                append(it)
                            }
                        },
                        color = PrismaColors.secondaryText,
                        fontSize = 12.sp,
                    )
                    media.tmdbVoteAverage?.let {
                        Text(
                            text = "Valoración TMDB: " + String.format("%.1f", it) + "/10",
                            color = PrismaColors.accentLight,
                            fontSize = 12.sp,
                        )
                    }
                    Text(
                        text = media.overview?.takeIf(String::isNotBlank)
                            ?: "TMDB no ofrece una sinopsis para este título.",
                        color = PrismaColors.primaryText,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        discoverViewModel.addToLibrary(media, LibraryStatus.PLANNED)
                        selectedMedia = null
                    },
                ) {
                    Text("Añadir a pendientes")
                }
            },
            dismissButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    TextButton(
                        onClick = {
                            discoverViewModel.addToLibrary(media, LibraryStatus.WATCHED)
                            selectedMedia = null
                        },
                    ) {
                        Text("Marcar vista")
                    }
                    TextButton(onClick = { selectedMedia = null }) {
                        Text("Cerrar")
                    }
                }
            },
        )
    }
}

@Composable
private fun PosterTile(
    media: CatalogMedia,
    imageUrl: String?,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(2f / 3f)
            .clip(RoundedCornerShape(11.dp))
            .background(PrismaColors.surface)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (imageUrl != null) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Carátula de " + media.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        } else {
            androidx.compose.material3.Icon(
                imageVector = Icons.Outlined.Movie,
                contentDescription = "Sin carátula disponible",
                tint = PrismaColors.mutedText,
            )
        }
    }
}