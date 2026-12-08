package dev.elfast.prisma.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ExperimentalComposeApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.elfast.prisma.data.DemoCatalog
import dev.elfast.prisma.model.LibraryTab
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.model.PersonCredit
import dev.elfast.prisma.model.RootDestination
import dev.elfast.prisma.model.filterCatalog
import dev.elfast.prisma.ui.components.IntegratedSearchBar
import dev.elfast.prisma.ui.components.RootNavigationPill
import dev.elfast.prisma.ui.components.ScreenHeader
import dev.elfast.prisma.ui.screens.CalendarScreen
import dev.elfast.prisma.ui.screens.CollectionScreen
import dev.elfast.prisma.ui.screens.CreditsScreen
import dev.elfast.prisma.ui.screens.DetailScreen
import dev.elfast.prisma.ui.screens.DiscoverGrid
import dev.elfast.prisma.ui.screens.HomeFeed
import dev.elfast.prisma.ui.screens.LibraryScreen
import dev.elfast.prisma.ui.screens.ListsScreen
import dev.elfast.prisma.ui.screens.PersonDetailScreen
import dev.elfast.prisma.ui.screens.PersonalDashboard
import dev.elfast.prisma.ui.screens.ProfileScreen
import dev.elfast.prisma.ui.screens.SettingsScreen
import dev.elfast.prisma.ui.screens.TypeSelector
import dev.elfast.prisma.ui.theme.PrismaBackground
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaText
import dev.elfast.prisma.ui.theme.PrismaSurface

@Composable
fun PrismaApp() {
    var root by remember { mutableStateOf(RootDestination.HOME) }
    var activeType by remember { mutableStateOf(MediaType.MOVIE) }
    var nestedRoute by remember { mutableStateOf<String?>(null) }
    var selectedMediaId by remember { mutableStateOf<String?>(null) }
    var previousDetailContext by remember { mutableStateOf<String?>(null) }
    var personToShow by remember { mutableStateOf<PersonCredit?>(null) }
    var creditsCategory by remember { mutableStateOf<String?>(null) }
    var collectionName by remember { mutableStateOf<String?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var appliedGenres by remember { mutableStateOf(emptySet<String>()) }
    var showFilters by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(LibraryTab.ALL) }

    val watchedIds = remember { mutableStateListOf<String>() }
    val pendingIds = remember { mutableStateListOf<String>() }
    val lastWatched = remember { mutableStateMapOf<String, String>() }
    val ratingById = remember { mutableStateMapOf<String, Int>() }
    val listNames = remember { mutableStateListOf<String>() }
    val listItems = remember { mutableStateMapOf<String, MutableList<String>>() }

    val catalog = DemoCatalog.items
    val filteredCatalog = filterCatalog(catalog, activeType, searchQuery, appliedGenres)
    val selectedItem = DemoCatalog.find(selectedMediaId)
    val isNested = nestedRoute != null || selectedMediaId != null || personToShow != null || creditsCategory != null

    fun openMedia(item: dev.elfast.prisma.model.MediaItem) {
        previousDetailContext = nestedRoute
        selectedMediaId = item.id
        nestedRoute = null
    }

    fun goBack() {
        when {
            personToShow != null -> personToShow = null
            creditsCategory != null -> creditsCategory = null
            nestedRoute == "COLLECTION" -> nestedRoute = null
            selectedMediaId != null -> {
                selectedMediaId = null
                nestedRoute = previousDetailContext
                previousDetailContext = null
            }
            nestedRoute != null -> nestedRoute = null
            else -> root = RootDestination.HOME
        }
    }

    BackHandler(enabled = isNested) { goBack() }

    Surface(Modifier.fillMaxSize(), color = PrismaBackground) {
        Box(Modifier.fillMaxSize()) {
            when {
                personToShow != null -> {
                    Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                        ScreenHeader(personToShow!!.name) { personToShow = null }
                        PersonDetailScreen(personToShow!!)
                    }
                }
                creditsCategory != null -> {
                    Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                        ScreenHeader(creditsCategory!!) { creditsCategory = null }
                        CreditsScreen(creditsCategory!!)
                    }
                }
                nestedRoute == "COLLECTION" -> {
                    Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                        ScreenHeader(collectionName ?: "Colección") { nestedRoute = null }
                        val collectionItems = catalog.filter { it.collection == collectionName && it.type == MediaType.MOVIE }
                        CollectionScreen(collectionName.orEmpty(), collectionItems) { openMedia(it) }
                    }
                }
                selectedItem != null -> {
                    DetailScreen(
                        item = selectedItem,
                        recommendations = DemoCatalog.recommendations(selectedItem),
                        lists = listNames.toList(),
                        watched = selectedItem.id in watchedIds,
                        pending = selectedItem.id in pendingIds,
                        lastWatched = lastWatched[selectedItem.id],
                        rating = ratingById[selectedItem.id],
                        onBack = { goBack() },
                        onAddWatched = { date ->
                            if (selectedItem.id !in watchedIds) watchedIds.add(selectedItem.id)
                            pendingIds.remove(selectedItem.id)
                            lastWatched[selectedItem.id] = date
                        },
                        onAddPending = {
                            if (selectedItem.id !in watchedIds && selectedItem.id !in pendingIds) pendingIds.add(selectedItem.id)
                        },
                        onSaveRating = { ratingById[selectedItem.id] = it },
                        onAddToList = { name ->
                            val current = listItems[name] ?: mutableListOf()
                            if (selectedItem.id !in current) current.add(selectedItem.id)
                            listItems[name] = current
                        },
                        onOpenCollection = { name ->
                            collectionName = name
                            nestedRoute = "COLLECTION"
                        },
                        onOpenPerson = { personToShow = it },
                        onOpenCredits = { creditsCategory = it },
                        onOpenRecommendation = { openMedia(it) }
                    )
                }
                nestedRoute != null -> {
                    Box(Modifier.fillMaxSize().background(PrismaBackground))
                }
                else -> {
                    Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                        when (root) {
                            RootDestination.HOME -> {
                                IntegratedSearchBar(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    onFiltersClick = { showFilters = true },
                                    onSettingsClick = { nestedRoute = "SETTINGS" },
                                    modifier = Modifier.align(Alignment.CenterHorizontally).fillMaxWidth(0.88f).widthIn(max = 360.dp).padding(vertical = 8.dp),
                                    hasActiveFilters = appliedGenres.isNotEmpty()
                                )
                                HomeFeed(filteredCatalog) { openMedia(it) }
                            }
                            RootDestination.DISCOVER -> {
                                IntegratedSearchBar(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    onFiltersClick = { showFilters = true },
                                    onSettingsClick = { nestedRoute = "SETTINGS" },
                                    modifier = Modifier.align(Alignment.CenterHorizontally).fillMaxWidth(0.88f).widthIn(max = 360.dp).padding(vertical = 8.dp),
                                    hasActiveFilters = appliedGenres.isNotEmpty()
                                )
                                DiscoverGrid(filteredCatalog) { openMedia(it) }
                            }
                            RootDestination.PERSONAL -> {
                                PersonalDashboard(
                                    onOpenLibrary = { nestedRoute = "LIBRARY" },
                                    onOpenCalendar = { nestedRoute = "CALENDAR" },
                                    onOpenLists = { nestedRoute = "LISTS" },
                                    onOpenProfile = { nestedRoute = "PROFILE" }
                                )
                            }
                        }
                    }
                    Box(
                        Modifier.align(Alignment.BottomCenter)
                            .windowInsetsPadding(WindowInsets.navigationBars)
                            .padding(bottom = 9.dp)
                    ) {
                        RootNavigationPill(selected = root, onSelect = { root = it })
                    }
                }
            }

            if (nestedRoute != null && nestedRoute != "COLLECTION" && personToShow == null && creditsCategory == null) {
                Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                    when (nestedRoute) {
                        "LIBRARY" -> {
                            ScreenHeader("Biblioteca") { nestedRoute = null }
                            LibraryScreen(
                                items = catalog,
                                activeType = activeType,
                                onTypeChange = { activeType = it },
                                tab = selectedTab,
                                onTabChange = { selectedTab = it },
                                watchedIds = watchedIds.toSet(),
                                pendingIds = pendingIds.toSet(),
                                onOpen = { openMedia(it) }
                            )
                        }
                        "CALENDAR" -> {
                            ScreenHeader("Calendario") { nestedRoute = null }
                            CalendarScreen(activeType, { activeType = it }) { nestedRoute = "PLAN" }
                        }
                        "LISTS" -> {
                            ScreenHeader("Listas") { nestedRoute = null }
                            ListsScreen(listNames.toList()) { name ->
                                if (name !in listNames) listNames.add(name)
                            }
                        }
                        "PROFILE" -> {
                            ScreenHeader("Perfil") { nestedRoute = null }
                            ProfileScreen(
                                activeType,
                                { activeType = it },
                                watchedIds.count { id -> DemoCatalog.find(id)?.type == activeType },
                                pendingIds.count { id -> DemoCatalog.find(id)?.type == activeType }
                            )
                        }
                        "SETTINGS" -> {
                            ScreenHeader("Ajustes") { nestedRoute = null }
                            SettingsScreen()
                        }
                        "PLAN" -> {
                            ScreenHeader("Crear plan de visionado") { nestedRoute = "CALENDAR" }
                            Text(
                                "La planificación interactiva de sagas se incorporará en la siguiente iteración.",
                                color = PrismaMuted,
                                modifier = Modifier.padding(20.dp)
                            )
                        }
                    }
                }
            }

            if (showFilters && nestedRoute == null && selectedMediaId == null && personToShow == null && creditsCategory == null) {
                FiltersSheet(
                    activeType = activeType,
                    appliedGenres = appliedGenres,
                    onDismiss = { showFilters = false },
                    onApply = { type, genres ->
                        activeType = type
                        appliedGenres = genres
                        showFilters = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun FiltersSheet(
    activeType: MediaType,
    appliedGenres: Set<String>,
    onDismiss: () -> Unit,
    onApply: (MediaType, Set<String>) -> Unit
) {
    var draftType by remember(activeType) { mutableStateOf(activeType) }
    var draftGenres by remember(appliedGenres) { mutableStateOf(appliedGenres) }
    val genres = listOf(
        "Acción", "Aventura", "Animación", "Comedia", "Crimen",
        "Documental", "Drama", "Fantasía", "Misterio", "Música",
        "Romance", "Ciencia ficción", "Suspense", "Terror"
    )
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = PrismaSurface) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 18.dp).padding(bottom = 20.dp)) {
            Text("Filtros", color = PrismaText, style = MaterialTheme.typography.titleLarge)
            Text("Tipo de contenido", color = PrismaMuted, modifier = Modifier.padding(top = 18.dp, bottom = 8.dp))
            TypeSelector(draftType) {
                draftType = it
                draftGenres = emptySet()
            }
            Text("Géneros", color = PrismaMuted, modifier = Modifier.padding(top = 14.dp, bottom = 7.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(7.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                genres.forEach { genre ->
                    FilterChip(
                        selected = genre in draftGenres,
                        onClick = {
                            draftGenres = if (genre in draftGenres) draftGenres - genre else draftGenres + genre
                        },
                        label = { Text(genre) }
                    )
                }
            }
            Row(Modifier.fillMaxWidth().padding(top = 17.dp), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { draftGenres = emptySet() }) { Text("Restablecer", color = PrismaMuted) }
                Spacer(Modifier.weight(1f))
                Button(
                    onClick = { onApply(draftType, draftGenres) },
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) { Text("Ver resultados", color = Color.White) }
            }
        }
    }
}
