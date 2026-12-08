package dev.elfast.prisma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.ViewList
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.ui.PrismaMotion
import dev.elfast.prisma.model.LibraryTab
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.model.PersonCredit
import dev.elfast.prisma.ui.components.PosterArtwork
import dev.elfast.prisma.ui.components.ScreenHeader
import dev.elfast.prisma.ui.components.SectionTitle
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaBlueBright
import dev.elfast.prisma.ui.theme.PrismaGold
import dev.elfast.prisma.ui.theme.PrismaGreen
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaSurface
import dev.elfast.prisma.ui.theme.PrismaSurfaceVariant
import dev.elfast.prisma.ui.theme.PrismaText
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

enum class LibraryPresentation { GRID, COMPACT_LIST }

@Composable
fun LibraryScreen(
    items: List<MediaItem>,
    catalogRevision: Int,
    activeType: MediaType,
    tab: LibraryTab,
    onTabChange: (LibraryTab) -> Unit,
    watchedIds: Set<String>,
    pendingIds: Set<String>,
    presentation: LibraryPresentation,
    onPresentationChange: (LibraryPresentation) -> Unit,
    onOpen: (MediaItem) -> Unit
) {
    val filtered = remember(catalogRevision, items, activeType, tab, watchedIds, pendingIds) {
        items.filter { item ->
            item.type == activeType && when (tab) {
                LibraryTab.ALL -> item.id in watchedIds || item.id in pendingIds
                LibraryTab.WATCHED -> item.id in watchedIds
                LibraryTab.PENDING -> item.id in pendingIds
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f).horizontalScroll(androidx.compose.foundation.rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LibraryTab.values().forEach { current ->
                    val label = when (current) {
                        LibraryTab.ALL -> "Todo"
                        LibraryTab.WATCHED -> "Vistas"
                        LibraryTab.PENDING -> "Pendientes"
                    }
                    FilterChip(
                        selected = current == tab,
                        onClick = { onTabChange(current) },
                        label = { Text(label) }
                    )
                }
            }
            IconButton(
                onClick = { onPresentationChange(LibraryPresentation.COMPACT_LIST) },
                modifier = Modifier.size(48.dp).clip(androidx.compose.foundation.shape.CircleShape)
            ) {
                Icon(
                    Icons.Filled.ViewList,
                    contentDescription = "Vista de lista compacta",
                    tint = if (presentation == LibraryPresentation.COMPACT_LIST) PrismaBlueBright else PrismaMuted
                )
            }
            IconButton(
                onClick = { onPresentationChange(LibraryPresentation.GRID) },
                modifier = Modifier.size(48.dp).clip(androidx.compose.foundation.shape.CircleShape)
            ) {
                Icon(
                    Icons.Filled.GridView,
                    contentDescription = "Vista de cuadrícula",
                    tint = if (presentation == LibraryPresentation.GRID) PrismaBlueBright else PrismaMuted
                )
            }
        }

        if (filtered.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(28.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        if (tab == LibraryTab.WATCHED) Icons.Filled.CheckCircle else Icons.Filled.Movie,
                        contentDescription = null,
                        tint = PrismaBlueBright,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        when (tab) {
                            LibraryTab.ALL -> "Tu biblioteca está lista para crecer."
                            LibraryTab.WATCHED -> "Todavía no hay títulos vistos."
                            LibraryTab.PENDING -> "No tienes títulos pendientes."
                        },
                        color = PrismaText,
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "Cuando el catálogo esté conectado, podrás añadir títulos desde sus fichas.",
                        color = PrismaMuted,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else if (presentation == LibraryPresentation.GRID) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 102.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 112.dp),
                horizontalArrangement = Arrangement.spacedBy(9.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered, key = { it.id }) { item ->
                    PosterArtwork(
                        item,
                        modifier = Modifier
                            .fillMaxWidth()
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
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 112.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(filtered, key = { it.id }) { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateItem(
                                fadeInSpec = androidx.compose.animation.core.tween(PrismaMotion.ItemFadeMillis),
                                fadeOutSpec = androidx.compose.animation.core.tween(PrismaMotion.ItemFadeMillis),
                                placementSpec = androidx.compose.animation.core.spring(
                                    dampingRatio = androidx.compose.animation.core.Spring.DampingRatioNoBouncy,
                                    stiffness = androidx.compose.animation.core.Spring.StiffnessMediumLow
                                )
                            )
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onOpen(item) }
                            .padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PosterArtwork(
                            item,
                            modifier = Modifier.size(width = 52.dp, height = 76.dp),
                            showTitle = false
                        )
                        Text(
                            item.title,
                            color = PrismaText,
                            fontSize = 14.sp,
                            maxLines = 2,
                            modifier = Modifier.padding(horizontal = 12.dp).weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TypeSelector(
    activeType: MediaType,
    onTypeChange: (MediaType) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(androidx.compose.foundation.shape.CircleShape)
            .background(PrismaSurfaceVariant)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        MediaType.values().forEach { type ->
            val selected = activeType == type
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .clickable { onTypeChange(type) },
                color = if (selected) PrismaBlue else Color.Transparent,
                shape = androidx.compose.foundation.shape.CircleShape
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        if (type == MediaType.MOVIE) Icons.Filled.Movie else Icons.Filled.Tv,
                        contentDescription = null,
                        tint = if (selected) Color.White else PrismaMuted,
                        modifier = Modifier.size(17.dp)
                    )
                    Text(
                        type.label,
                        color = if (selected) Color.White else PrismaMuted,
                        fontSize = 13.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen() {
    val today = LocalDate.now()
    var selectedDate by remember { mutableStateOf(today) }
    var showMonthPicker by remember { mutableStateOf(false) }
    var pickerMonth by remember { mutableStateOf(YearMonth.from(today)) }

    val monthLabel = selectedDate.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale("es", "PA")))
        .replaceFirstChar { it.uppercase() }
    val weekStart = selectedDate.minusDays((selectedDate.dayOfWeek.value - 1).toLong())
    val weekDays = (0..6).map { weekStart.plusDays(it.toLong()) }
    val selectedLabel = selectedDate.format(
        DateTimeFormatter.ofPattern("EEEE d 'de' MMMM", Locale("es", "PA"))
    ).replaceFirstChar { it.uppercase() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .padding(bottom = 104.dp)
            .verticalScroll(androidx.compose.foundation.rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(48.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(monthLabel, color = PrismaText, style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { selectedDate = today }) {
                    Text("Hoy", color = PrismaBlueBright)
                }
                IconButton(
                    onClick = {
                        pickerMonth = YearMonth.from(selectedDate)
                        showMonthPicker = true
                    },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.Filled.CalendarMonth, contentDescription = "Elegir fecha", tint = PrismaText)
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            weekDays.forEach { date ->
                val selected = date == selectedDate
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (selected) PrismaBlue else PrismaSurfaceVariant.copy(alpha = 0.48f))
                        .clickable { selectedDate = date },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        date.format(DateTimeFormatter.ofPattern("EE", Locale("es", "PA")))
                            .replaceFirstChar { it.uppercase() },
                        color = if (selected) Color.White.copy(alpha = 0.82f) else PrismaMuted,
                        fontSize = 10.sp
                    )
                    Text(
                        date.dayOfMonth.toString(),
                        color = if (selected) Color.White else PrismaText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        SectionTitle("Acontecimientos")
        Text(
            selectedLabel,
            color = PrismaText,
            fontWeight = FontWeight.Medium,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
        )
        Surface(
            color = PrismaSurface,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text(
                "No hay acontecimientos registrados para esta fecha.",
                color = PrismaMuted,
                fontSize = 13.sp,
                modifier = Modifier.padding(16.dp)
            )
        }
    }

    if (showMonthPicker) {
        val firstDayOffset = pickerMonth.atDay(1).dayOfWeek.value - 1
        val dayCount = pickerMonth.lengthOfMonth()
        val cellCount = ((firstDayOffset + dayCount + 6) / 7) * 7
        val dayNumbers = (0 until cellCount).map { index ->
            val day = index - firstDayOffset + 1
            if (day in 1..dayCount) day else null
        }
        ModalBottomSheet(
            onDismissRequest = { showMonthPicker = false },
            containerColor = PrismaSurface
        ) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { pickerMonth = pickerMonth.minusMonths(1) }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Mes anterior", tint = PrismaText)
                    }
                    Text(
                        pickerMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale("es", "PA")))
                            .replaceFirstChar { it.uppercase() },
                        color = PrismaText,
                        style = MaterialTheme.typography.titleMedium
                    )
                    IconButton(onClick = { pickerMonth = pickerMonth.plusMonths(1) }) {
                        Icon(Icons.Filled.ChevronRight, contentDescription = "Mes siguiente", tint = PrismaText)
                    }
                }
                Row(Modifier.fillMaxWidth()) {
                    listOf("L", "M", "X", "J", "V", "S", "D").forEach { day ->
                        Text(day, color = PrismaMuted, fontSize = 12.sp, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
                    }
                }
                LazyVerticalGrid(
                    columns = GridCells.Fixed(7),
                    modifier = Modifier.height((minOf(6, dayNumbers.size / 7) * 50).dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    items(dayNumbers.size) { index ->
                        val day = dayNumbers[index]
                        if (day == null) {
                            Spacer(Modifier.fillMaxWidth().height(48.dp))
                        } else {
                            val date = pickerMonth.atDay(day)
                            val selected = date == selectedDate
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .clip(CircleShape)
                                    .background(if (selected) PrismaBlue else Color.Transparent)
                                    .clickable {
                                        selectedDate = date
                                        showMonthPicker = false
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    day.toString(),
                                    color = if (selected) Color.White else PrismaText,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ListsScreen(
    listNames: List<String>,
    listItemsByName: Map<String, List<String>>,
    onOpenList: (String) -> Unit,
    onCreateList: (String) -> Unit
) {
    var showCreate by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        Button(
            onClick = { showCreate = true },
            colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Filled.Add, null)
            Text("Crear lista", modifier = Modifier.padding(start = 7.dp))
        }
        if (listNames.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("Tus listas aparecerán aquí.", color = PrismaMuted)
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f).padding(top = 13.dp),
                contentPadding = PaddingValues(bottom = 112.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(listNames, key = { it }) { title ->
                    val itemCount = listItemsByName[title].orEmpty().toSet().size
                    Surface(
                        color = PrismaSurface,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onOpenList(title) }
                    ) {
                        Row(
                            Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.BookmarkAdd, null, tint = PrismaBlueBright)
                            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                                Text(title, color = PrismaText, fontWeight = FontWeight.Medium)
                                Text(
                                    if (itemCount == 1) "1 título" else "$itemCount títulos",
                                    color = PrismaMuted,
                                    fontSize = 11.sp
                                )
                            }
                            Text("›", color = PrismaMuted, fontSize = 24.sp)
                        }
                    }
                }
            }
        }
    }

    if (showCreate) {
        AlertDialog(
            onDismissRequest = { showCreate = false },
            title = { Text("Nueva lista") },
            text = {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    singleLine = true,
                    label = { Text("Nombre") }
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    if (name.isNotBlank()) onCreateList(name.trim())
                    name = ""
                    showCreate = false
                }) { Text("Crear") }
            },
            dismissButton = {
                TextButton(onClick = { showCreate = false }) { Text("Cancelar") }
            },
            containerColor = PrismaSurface
        )
    }
}

@Composable
fun ListDetailScreen(
    items: List<MediaItem>,
    onOpen: (MediaItem) -> Unit
) {
    if (items.isEmpty()) {
        Box(Modifier.fillMaxSize().padding(28.dp), contentAlignment = Alignment.Center) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Esta lista todavía está vacía.", color = PrismaMuted)
                Text(
                    "Añade películas o series desde el menú de sus fichas.",
                    color = PrismaMuted,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    } else {
        Column(Modifier.fillMaxSize()) {
            Text(
                if (items.size == 1) "1 título" else "${items.size} títulos",
                color = PrismaMuted,
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 102.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 112.dp),
                horizontalArrangement = Arrangement.spacedBy(9.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items.distinctBy { it.id }, key = { it.id }) { item ->
                    PosterArtwork(
                        item,
                        modifier = Modifier.fillMaxWidth().aspectRatio(0.68f)
                            .clip(RoundedCornerShape(8.dp)).clickable { onOpen(item) },
                        showTitle = false
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(
    watchedCount: Int,
    pendingCount: Int
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, bottom = 112.dp)
    ) {
        item {
            SectionTitle("Tu recorrido")
            Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                MetricCard("Títulos vistos", watchedCount.toString(), Modifier.weight(1f))
                MetricCard("Pendientes", pendingCount.toString(), Modifier.weight(1f))
            }
        }
        item {
            SectionTitle("Tus tendencias")
            Surface(
                color = PrismaSurface,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Cuando haya suficientes visionados y clasificaciones, aquí aparecerán patrones reales de tus gustos.",
                    color = PrismaMuted,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        item {
            SectionTitle("Explorar otros caminos")
            Surface(
                color = PrismaSurface,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Las áreas que todavía no has explorado podrán descubrirse aquí, sin tratar la falta de datos como algo negativo.",
                    color = PrismaMuted,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        item {
            SectionTitle("Tus logros")
            Surface(
                color = PrismaSurface,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Aquí aparecerán los logros que hayas conseguido realmente.",
                    color = PrismaMuted,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        item {
            Text(
                "Tu actividad personal se guarda localmente. El modo de demostración es temporal y no se conserva al cerrar la aplicación.",
                color = PrismaMuted,
                fontSize = 11.sp,
                modifier = Modifier.padding(top = 14.dp)
            )
        }
    }
}

@Composable
private fun MetricCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(color = PrismaSurface, shape = RoundedCornerShape(14.dp), modifier = modifier) {
        Column(Modifier.padding(14.dp)) {
            Text(value, color = PrismaText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(title, color = PrismaMuted, fontSize = 12.sp)
        }
    }
}

@Composable
fun SettingsScreen(
    showDeveloperTools: Boolean = false,
    developerModeEnabled: Boolean = false,
    onDeveloperModeChange: (Boolean) -> Unit = {},
    onOpenDeveloperTools: () -> Unit = {},
    tmdbConfigured: Boolean = false,
    tmdbBusy: Boolean = false,
    tmdbStatus: String? = null,
    onConfigureTmdb: (String) -> Unit = {},
    onRemoveTmdb: () -> Unit = {}
) {
    var tokenDraft by remember { mutableStateOf("") }
    val uriHandler = LocalUriHandler.current
    androidx.compose.runtime.LaunchedEffect(tmdbConfigured) {
        if (tmdbConfigured) tokenDraft = ""
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(androidx.compose.foundation.rememberScrollState())
            .padding(horizontal = 18.dp)
            .navigationBarsPadding()
    ) {
        Surface(
            color = PrismaSurface,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("TMDB", color = PrismaText, style = MaterialTheme.typography.titleLarge)
                Text(
                    "Introduce tu API Read Access Token de TMDB. Prisma lo comprueba antes de guardarlo cifrado en este teléfono.",
                    color = PrismaMuted,
                    fontSize = 13.sp
                )
                OutlinedTextField(
                    value = tokenDraft,
                    onValueChange = { tokenDraft = it },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !tmdbBusy && !tmdbConfigured,
                    singleLine = true,
                    label = { Text("API Read Access Token") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    placeholder = { Text("Pega aquí tu token") }
                )
                Button(
                    onClick = { onConfigureTmdb(tokenDraft) },
                    enabled = !tmdbBusy && tokenDraft.isNotBlank(),
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) {
                    Text(if (tmdbBusy) "Comprobando conexión…" else "Comprobar y guardar")
                }
                if (tmdbConfigured) {
                    Text("Token configurado y guardado de forma cifrada.", color = PrismaGreen, fontSize = 13.sp)
                    TextButton(
                        onClick = onRemoveTmdb,
                        enabled = !tmdbBusy
                    ) { Text("Eliminar token", color = PrismaMuted) }
                }
                tmdbStatus?.let {
                    Text(it, color = PrismaMuted, fontSize = 12.sp)
                }
            }
        }
        Surface(
            color = PrismaSurface,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
        ) {
            Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Fuentes y créditos", color = PrismaText, fontWeight = FontWeight.SemiBold)
                AsyncImage(
                    model = "https://www.themoviedb.org/assets/2/v4/logos/v2/blue_square_2-d537fb228cf3ded904ef09b136fe3fec72548ebc1fea3fbbd1ad9e36364db38b.svg",
                    contentDescription = "Logotipo oficial de TMDB",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.width(112.dp).height(54.dp)
                        .clickable { uriHandler.openUri("https://www.themoviedb.org") }
                )
                Text(
                    "This product uses the TMDB API but is not endorsed or certified by TMDB.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
                Text(
                    "Los datos y las imágenes del catálogo se obtienen de The Movie Database (TMDB).",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
            }
        }
        Surface(
            color = PrismaSurface,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
        ) {
            Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Idioma de Prisma", color = PrismaText, fontWeight = FontWeight.SemiBold)
                Text("Español latinoamericano", color = PrismaMuted, fontSize = 13.sp)
            }
        }
        if (showDeveloperTools) {
            DeveloperModeSettingsSection(
                enabled = developerModeEnabled,
                onEnabledChange = onDeveloperModeChange,
                onOpenTools = onOpenDeveloperTools,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
        Text(
            "Prisma 0.1.0 · Tu actividad personal y tu token cifrado se guardan en este teléfono. El modo de demostración es temporal.",
            color = PrismaMuted,
            fontSize = 11.sp,
            modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
        )
    }
}

@Composable
fun PersonDetailScreen(person: PersonCredit) {
    Column(Modifier.fillMaxSize().navigationBarsPadding().padding(20.dp)) {
        Box(
            Modifier
                .size(112.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(PrismaSurfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Text(person.initials, color = PrismaText, fontSize = 35.sp, fontWeight = FontWeight.Bold)
        }
        Text(person.name, color = PrismaText, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(top = 16.dp))
        Text(person.role, color = PrismaMuted, fontSize = 14.sp)
        Text("La ficha completa de profesionales se conectará a los datos de TMDB.", color = PrismaMuted, fontSize = 13.sp, modifier = Modifier.padding(top = 18.dp))
    }
}

@Composable
fun CreditsScreen(category: String) {
    Column(Modifier.fillMaxSize().navigationBarsPadding().padding(18.dp)) {
        listOf(
            "$category principal",
            "Equipo acreditado",
            "Créditos adicionales"
        ).forEach { credit ->
            Text(credit, color = PrismaText, modifier = Modifier.padding(vertical = 13.dp))
        }
        Text("La lista completa se cargará desde los créditos de TMDB.", color = PrismaMuted, fontSize = 12.sp)
    }
}

@Composable
fun CollectionScreen(
    name: String,
    items: List<MediaItem>,
    onOpen: (MediaItem) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 104.dp),
        modifier = Modifier.fillMaxSize().navigationBarsPadding(),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(9.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items, key = { it.id }) { item ->
            Column(Modifier.clip(RoundedCornerShape(8.dp)).clickable { onOpen(item) }) {
                PosterArtwork(item, Modifier.fillMaxWidth().aspectRatio(0.68f))
                Text(item.title, color = PrismaText, fontSize = 12.sp)
            }
        }
    }
}
