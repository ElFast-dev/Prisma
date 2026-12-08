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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.ui.components.PosterArtwork
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaSurface
import dev.elfast.prisma.ui.theme.PrismaSurfaceVariant
import dev.elfast.prisma.ui.theme.PrismaText

@Composable
fun HomeFeed(items: List<MediaItem>, onOpen: (MediaItem) -> Unit) {
    val hero = items.firstOrNull()
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 112.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (hero != null) item { HomeHero(hero) { onOpen(hero) } }
        item { Text("En sintonía contigo", color = PrismaText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
        item { PosterRail(items.drop(1).take(6), onOpen) }
        item { Text("Una mirada diferente", color = PrismaText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
        item { PosterRail(items.reversed().take(5), onOpen) }
        item { Text("Selección editorial", color = PrismaText, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
        item { PosterRail(items.take(4), onOpen) }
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
    Row(Modifier.fillMaxWidth().horizontalScroll(androidx.compose.foundation.rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items.forEach { item ->
            Column(Modifier.width(116.dp).clip(RoundedCornerShape(8.dp)).clickable { onOpen(item) }) {
                PosterArtwork(item, Modifier.fillMaxWidth().aspectRatio(0.68f), showTitle = false)
            }
        }
    }
}

@Composable
fun DiscoverGrid(items: List<MediaItem>, onOpen: (MediaItem) -> Unit) {
    if (items.isEmpty()) {
        Box(Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
            Text("No hay carátulas que coincidan con la búsqueda o los filtros.", color = PrismaMuted)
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
                PosterArtwork(item, Modifier.fillMaxWidth().aspectRatio(0.68f).clip(RoundedCornerShape(8.dp)).clickable { onOpen(item) }, showTitle = false)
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
