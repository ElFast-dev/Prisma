package dev.elfast.prisma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.ui.PrismaMotion
import dev.elfast.prisma.ui.components.PosterArtwork
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaSurface
import dev.elfast.prisma.ui.theme.PrismaSurfaceVariant
import dev.elfast.prisma.ui.theme.PrismaText

@Composable
fun HomeFeed(items: List<MediaItem>, onOpen: (MediaItem) -> Unit) {
    if (items.isEmpty()) {
        Box(Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "Tu Inicio está listo",
                    color = PrismaText,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "Cuando conectes el catálogo, aquí aparecerán películas y series para descubrir.",
                    color = PrismaMuted,
                    fontSize = 13.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
        return
    }
    val rails = remember(items) {
        Triple(items.drop(1).take(6), items.reversed().take(5), items.take(4))
    }
    val hero = items.firstOrNull()
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 112.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (hero != null) item { HomeHero(hero) { onOpen(hero) } }
        item { Text("En sintonía contigo", color = PrismaText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
        item { PosterRail(rails.first, onOpen) }
        item { Text("Una mirada diferente", color = PrismaText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
        item { PosterRail(rails.second, onOpen) }
        item { Text("Selección editorial", color = PrismaText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
        item { PosterRail(rails.third, onOpen) }
    }
}

@Composable
private fun HomeHero(item: MediaItem, onClick: () -> Unit) {
    Box(Modifier.fillMaxWidth().height(286.dp).clip(RoundedCornerShape(20.dp)).background(Brush.linearGradient(item.palette.map { Color(it) })).clickable(onClick = onClick)) {
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.18f)))))
    }
}

@Composable
private fun PosterRail(items: List<MediaItem>, onOpen: (MediaItem) -> Unit) {
    LazyRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(items, key = { it.id }) { item ->
            Column(
                Modifier.width(116.dp)
                    .animateItem(
                        fadeInSpec = androidx.compose.animation.core.tween(PrismaMotion.ItemFadeMillis),
                        fadeOutSpec = androidx.compose.animation.core.tween(PrismaMotion.ItemFadeMillis),
                        placementSpec = androidx.compose.animation.core.spring(
                            dampingRatio = androidx.compose.animation.core.Spring.DampingRatioNoBouncy,
                            stiffness = androidx.compose.animation.core.Spring.StiffnessMediumLow
                        )
                    )
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onOpen(item) }
            ) {
                PosterArtwork(item, Modifier.fillMaxWidth().aspectRatio(0.68f), showTitle = false)
            }
        }
    }
}

@Composable
fun DiscoverGrid(items: List<MediaItem>, onOpen: (MediaItem) -> Unit) {
    if (items.isEmpty()) {
        Box(Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
            Text(
                "El catálogo todavía no está conectado. Cuando esté disponible, aquí podrás descubrir películas y series.",
                color = PrismaMuted,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 104.dp),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 116.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            items(items, key = { it.id }) { item ->
                PosterArtwork(
                    item,
                    Modifier.fillMaxWidth()
                        .aspectRatio(0.68f)
                        .animateItem(
                            fadeInSpec = androidx.compose.animation.core.tween(PrismaMotion.ItemFadeMillis),
                            fadeOutSpec = androidx.compose.animation.core.tween(PrismaMotion.ItemFadeMillis),
                            placementSpec = androidx.compose.animation.core.spring(
                                dampingRatio = androidx.compose.animation.core.Spring.DampingRatioNoBouncy,
                                stiffness = androidx.compose.animation.core.Spring.StiffnessMediumLow
                            )
                        )
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onOpen(item) },
                    showTitle = false
                )
            }
        }
    }
}

@Composable
fun PersonalDashboard(onOpenLibrary: () -> Unit, onOpenCalendar: () -> Unit, onOpenLists: () -> Unit, onOpenProfile: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 16.dp, bottom = 112.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PersonalDestinationCard("Biblioteca", "Películas y series vistas o pendientes", { Icon(Icons.Filled.LibraryBooks, null, tint = PrismaBlue) }, onOpenLibrary) }
        item { PersonalDestinationCard("Calendario", "Visionados, estrenos y planes", { Icon(Icons.Filled.CalendarMonth, null, tint = PrismaBlue) }, onOpenCalendar) }
        item { PersonalDestinationCard("Listas", "Tus colecciones personalizadas", { Icon(Icons.Filled.BookmarkBorder, null, tint = PrismaBlue) }, onOpenLists) }
        item { PersonalDestinationCard("Perfil", "Tu recorrido y tus tendencias", { Icon(Icons.Filled.Person, null, tint = PrismaBlue) }, onOpenProfile) }
    }
}

@Composable
private fun PersonalDestinationCard(title: String, subtitle: String, icon: @Composable () -> Unit, onClick: () -> Unit) {
    Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).clickable(onClick = onClick)) {
        Row(Modifier.padding(horizontal = 17.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(PrismaSurfaceVariant), contentAlignment = Alignment.Center) { icon() }
            Column(Modifier.weight(1f).padding(start = 14.dp)) {
                Text(title, color = PrismaText, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Text(subtitle, color = PrismaMuted, fontSize = 12.sp)
            }
            Icon(Icons.Filled.ArrowForward, null, tint = PrismaMuted)
        }
    }
}

@Composable
fun SearchContent(
    items: List<MediaItem>,
    catalogRevision: Int,
    query: String,
    recentSearches: List<String>,
    loading: Boolean = false,
    errorMessage: String? = null,
    onRecentSearchClick: (String) -> Unit,
    onRemoveRecentSearch: (String) -> Unit,
    onClearRecentSearches: () -> Unit,
    onResultClick: (MediaItem) -> Unit
) {
    val normalized = query.trim()
    val results = remember(items, catalogRevision, normalized) {
        if (normalized.isBlank()) emptyList() else items.filter { item ->
            item.title.contains(normalized, ignoreCase = true) ||
                item.originalTitle.contains(normalized, ignoreCase = true) ||
                item.overview.contains(normalized, ignoreCase = true)
        }.sortedBy { item ->
            when {
                item.title.startsWith(normalized, ignoreCase = true) -> 0
                item.originalTitle.startsWith(normalized, ignoreCase = true) -> 1
                item.title.contains(normalized, ignoreCase = true) -> 2
                else -> 3
            }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (normalized.isBlank()) {
            if (recentSearches.isEmpty()) {
                item {
                    Box(
                        Modifier.fillMaxWidth().padding(top = 20.dp, bottom = 18.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "¿Qué estás buscando?",
                            color = PrismaText,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
            if (recentSearches.isNotEmpty()) {
                item {
                    Row(
                        Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Búsquedas recientes", color = PrismaText, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = onClearRecentSearches) {
                            Text("Borrar todo", color = PrismaBlue)
                        }
                    }
                }
                items(recentSearches, key = { it }) { recent ->
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                            .clickable { onRecentSearchClick(recent) }
                            .padding(start = 10.dp, end = 2.dp, top = 3.dp, bottom = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.History, contentDescription = null, tint = PrismaMuted, modifier = Modifier.size(20.dp))
                        Text(recent, color = PrismaText, fontSize = 14.sp, modifier = Modifier.weight(1f).padding(horizontal = 12.dp))
                        IconButton(onClick = { onRemoveRecentSearch(recent) }, modifier = Modifier.size(48.dp)) {
                            Icon(Icons.Filled.Close, contentDescription = "Eliminar búsqueda $recent", tint = PrismaMuted, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        } else if (results.isEmpty() && loading) {
            item {
                Column(
                    Modifier.fillMaxWidth().padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(color = PrismaBlue)
                    Text("Buscando en el catálogo…", color = PrismaMuted, fontSize = 13.sp)
                }
            }
        } else if (results.isEmpty()) {
            item {
                Text(
                    errorMessage ?: if (normalized.length < 2) {
                        "Escribe al menos dos caracteres para buscar en películas y series."
                    } else {
                        "No encontramos resultados para «$normalized»."
                    },
                    color = PrismaMuted,
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 26.dp)
                )
            }
        } else {
            item {
                Text("Resultados", color = PrismaText, fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 6.dp, bottom = 2.dp))
            }
            items(results, key = { it.id }) { item ->
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .clickable { onResultClick(item) }.padding(vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f).padding(end = 12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        val (icon, typeLabel) = when (item.type) {
                            MediaType.MOVIE -> Icons.Filled.Movie to "Película"
                            MediaType.TV -> Icons.Filled.Tv to "Serie"
                        }
                        val year = Regex("""\b(19|20)\d{2}\b""").find(item.releaseDate)?.value ?: "Año desconocido"
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(icon, contentDescription = typeLabel, tint = PrismaBlue, modifier = Modifier.size(16.dp))
                            Text("$typeLabel · $year", color = PrismaMuted, fontSize = 11.sp, modifier = Modifier.padding(start = 6.dp))
                        }
                        Text(item.title, color = PrismaText, fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                            maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Text(item.overview, color = PrismaMuted, fontSize = 12.sp, lineHeight = 16.sp,
                            maxLines = 3, overflow = TextOverflow.Ellipsis)
                    }
                    PosterArtwork(item, modifier = Modifier.size(width = 68.dp, height = 100.dp).clip(RoundedCornerShape(7.dp)), showTitle = false)
                }
            }
        }
    }
}
