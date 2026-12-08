package dev.elfast.prisma.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.ExperimentalComposeApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.elfast.prisma.BuildConfig
import dev.elfast.prisma.data.DemoCatalog
import dev.elfast.prisma.model.LibraryTab
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.model.PersonCredit
import dev.elfast.prisma.model.RootDestination
import dev.elfast.prisma.model.WatchEvent
import dev.elfast.prisma.model.filterCatalog
import dev.elfast.prisma.ui.components.IntegratedSearchBar
import dev.elfast.prisma.ui.components.ContentTypePill
import dev.elfast.prisma.ui.components.RootNavigationPill
import dev.elfast.prisma.ui.components.ScreenHeader
import dev.elfast.prisma.ui.screens.CalendarScreen
import dev.elfast.prisma.ui.screens.CollectionScreen
import dev.elfast.prisma.ui.screens.CreditsScreen
import dev.elfast.prisma.ui.screens.DetailScreen
import dev.elfast.prisma.ui.screens.DeveloperToolsScreen
import dev.elfast.prisma.ui.screens.DiscoverGrid
import dev.elfast.prisma.ui.screens.HomeFeed
import dev.elfast.prisma.ui.screens.LibraryPresentation
import dev.elfast.prisma.ui.screens.LibraryScreen
import dev.elfast.prisma.ui.screens.ListDetailScreen
import dev.elfast.prisma.ui.screens.ListsScreen
import dev.elfast.prisma.ui.screens.PersonDetailScreen
import dev.elfast.prisma.ui.screens.PersonalDashboard
import dev.elfast.prisma.ui.screens.ProfileScreen
import dev.elfast.prisma.ui.screens.SettingsScreen
import dev.elfast.prisma.ui.screens.SearchContent
import dev.elfast.prisma.ui.screens.TypeSelector
import dev.elfast.prisma.ui.theme.PrismaBackground
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaText
import dev.elfast.prisma.ui.theme.PrismaSurface

@Composable
fun PrismaApp() {
    var root by remember { mutableStateOf(RootDestination.HOME) }
    // Each destination remembers its own media type.
    var homeType by remember { mutableStateOf(MediaType.MOVIE) }
    var discoverType by remember { mutableStateOf(MediaType.MOVIE) }
    var libraryType by remember { mutableStateOf(MediaType.MOVIE) }
    var calendarType by remember { mutableStateOf(MediaType.MOVIE) }
    var profileType by remember { mutableStateOf(MediaType.MOVIE) }

    var nestedRoute by remember { mutableStateOf<String?>(null) }
    var selectedMediaId by remember { mutableStateOf<String?>(null) }
    var previousDetailContext by remember { mutableStateOf<String?>(null) }
    val mediaBackStack = remember { mutableStateListOf<String>() }
    var collectionParentMediaId by remember { mutableStateOf<String?>(null) }
    var personToShow by remember { mutableStateOf<PersonCredit?>(null) }
    var creditsCategory by remember { mutableStateOf<String?>(null) }
    var collectionName by remember { mutableStateOf<String?>(null) }

    var searchQuery by remember { mutableStateOf("") }
    var isSearchActive by remember { mutableStateOf(false) }
    val recentSearches = remember { mutableStateListOf<String>() }
    var homeGenres by remember { mutableStateOf(emptySet<String>()) }
    var discoverGenres by remember { mutableStateOf(emptySet<String>()) }
    var showFilters by remember { mutableStateOf(false) }
    var showChrome by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableStateOf(LibraryTab.ALL) }
    var libraryPresentation by rememberSaveable { mutableStateOf(LibraryPresentation.GRID) }
    var selectedListName by remember { mutableStateOf<String?>(null) }
    var developerModeEnabled by remember { mutableStateOf(false) }
    var demoCatalogLoaded by remember { mutableStateOf(false) }
    val developerItemIds = remember { mutableStateListOf<String>() }

    val watchedIds = remember { mutableStateListOf<String>() }
    val pendingIds = remember { mutableStateListOf<String>() }
    val watchEventsByMediaId = remember { mutableStateMapOf<String, List<WatchEvent>>() }
    val ratingById = remember { mutableStateMapOf<String, Int>() }
    val listNames = remember { mutableStateListOf<String>() }
    val listItems = remember { mutableStateMapOf<String, MutableList<String>>() }

    // First launch has no catalogue. Fictitious entries live only in the explicit debug sandbox.
    val testCatalog = remember { mutableStateListOf<MediaItem>() }
    val testEnvironmentAvailable = BuildConfig.PRISMA_DEV_TOOLS && developerModeEnabled
    val catalog: List<MediaItem> = if (testEnvironmentAvailable) testCatalog else emptyList()
    val homeCatalog = filterCatalog(catalog, homeType, "", homeGenres)
    val discoverCatalog = filterCatalog(catalog, discoverType, "", discoverGenres)
    val selectedItem = catalog.firstOrNull { it.id == selectedMediaId }
    val isNested = nestedRoute != null || selectedMediaId != null || personToShow != null || creditsCategory != null

    fun addRecentSearch(query: String) {
        val clean = query.trim()
        if (clean.isEmpty()) return
        recentSearches.remove(clean)
        recentSearches.add(0, clean)
        while (recentSearches.size > 8) recentSearches.removeAt(recentSearches.lastIndex)
    }

    fun addTestMedia(title: String, type: MediaType) {
        val cleanTitle = title.trim().ifBlank { "Ficha de prueba ${developerItemIds.size + 1}" }
        val id = "prisma-test-${java.util.UUID.randomUUID()}"
        val palette = if (type == MediaType.MOVIE) {
            listOf(0xFF355B70, 0xFF203746, 0xFF101820)
        } else {
            listOf(0xFF53634F, 0xFF293A32, 0xFF101713)
        }
        val item = MediaItem(
            id = id,
            type = type,
            title = cleanTitle,
            originalTitle = cleanTitle,
            releaseDate = "${java.time.LocalDate.now().year}-06-01",
            countryCode = "PA",
            runtime = if (type == MediaType.MOVIE) "1h 45m" else "45m por episodio",
            genres = listOf("Drama", "Misterio"),
            status = if (type == MediaType.MOVIE) "Estrenada" else "En emisión",
            overview = "Ficha de demostración creada desde el modo de pruebas de Prisma. Sirve para comprobar búsqueda, carátulas, filtros, fichas y biblioteca.",
            palette = palette
        )
        testCatalog.add(0, item)
        developerItemIds.add(id)
    }

    fun loadDemoCatalog() {
        DemoCatalog.items.forEach { sample ->
            if (testCatalog.none { it.id == sample.id }) {
                testCatalog.add(sample)
                developerItemIds.add(sample.id)
            }
        }
        demoCatalogLoaded = true
    }

    fun addTestBatch() {
        val currentCustomCount = testCatalog.count { it.id.startsWith("prisma-test-") }
        repeat(5) { index ->
            addTestMedia("Película de prueba ${currentCustomCount + index + 1}", MediaType.MOVIE)
            addTestMedia("Serie de prueba ${currentCustomCount + index + 1}", MediaType.TV)
        }
    }

    fun prepareTestLibrary() {
        val watchedSamples = testCatalog.filter { it.type == MediaType.MOVIE }.take(2) +
            testCatalog.filter { it.type == MediaType.TV }.take(2)
        val today = java.time.LocalDate.now()
        watchedSamples.forEachIndexed { index, item ->
            if (item.id !in watchedIds) {
                watchedIds.add(item.id)
                val date = today.minusDays((index + 1L) * 19L)
                    .format(java.time.format.DateTimeFormatter.ofPattern("d MMM yyyy", java.util.Locale("es", "PA")))
                val events = mutableListOf(
                    WatchEvent(
                        id = java.util.UUID.randomUUID().toString(),
                        watchedOn = date,
                        ratingScore = 7 + index % 3
                    )
                )
                if (index == 0) {
                    events.add(
                        WatchEvent(
                            id = java.util.UUID.randomUUID().toString(),
                            watchedOn = today.minusDays(2).format(
                                java.time.format.DateTimeFormatter.ofPattern("d MMM yyyy", java.util.Locale("es", "PA"))
                            ),
                            ratingScore = 9
                        )
                    )
                }
                watchEventsByMediaId[item.id] = events
                ratingById[item.id] = 7 + index % 3
            }
        }

        val pendingSamples = catalog.filter { it.type == MediaType.MOVIE }.drop(2).take(2) +
            catalog.filter { it.type == MediaType.TV }.drop(2).take(2)
        pendingSamples.forEach { item ->
            if (item.id !in watchedIds && item.id !in pendingIds) pendingIds.add(item.id)
        }

        val testListName = "Prisma · pruebas"
        if (testListName !in listNames) listNames.add(testListName)
        listItems[testListName] = (watchedSamples + pendingSamples).map { it.id }.distinct().toMutableList()
    }

    fun resetDeveloperData() {
        testCatalog.clear()
        demoCatalogLoaded = false
        developerItemIds.clear()
        watchedIds.clear()
        pendingIds.clear()
        watchEventsByMediaId.clear()
        ratingById.clear()
        listNames.clear()
        listItems.clear()
        recentSearches.clear()
        searchQuery = ""
        isSearchActive = false
        showChrome = true
    }

    val chromeScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                // Detect the user's gesture before the child consumes scroll.
                // This restores controls even when a list has reached its boundary.
                if (!isSearchActive && kotlin.math.abs(available.y) > 2f) {
                    showChrome = available.y > 0f
                }
                return Offset.Zero
            }

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                if (!isSearchActive) {
                    val delta = if (kotlin.math.abs(consumed.y) > 2f) consumed.y else available.y
                    if (kotlin.math.abs(delta) > 2f) showChrome = delta > 0f
                }
                return Offset.Zero
            }
        }
    }

    LaunchedEffect(root, nestedRoute, selectedMediaId, isSearchActive) { showChrome = true }

    fun openMedia(item: dev.elfast.prisma.model.MediaItem) {
        if (selectedMediaId != null) {
            mediaBackStack.add(selectedMediaId!!)
        } else {
            previousDetailContext = nestedRoute
        }
        selectedMediaId = item.id
        nestedRoute = null
        isSearchActive = false
    }

    fun goBack() {
        when {
            personToShow != null -> personToShow = null
            creditsCategory != null -> creditsCategory = null
            nestedRoute == "COLLECTION" -> {
                nestedRoute = null
                selectedMediaId = collectionParentMediaId
                collectionParentMediaId = null
            }
            nestedRoute == "LIST_DETAIL" -> {
                nestedRoute = "LISTS"
            }
            selectedMediaId != null && mediaBackStack.isNotEmpty() -> {
                selectedMediaId = mediaBackStack.removeAt(mediaBackStack.lastIndex)
            }
            selectedMediaId != null -> {
                selectedMediaId = null
                nestedRoute = previousDetailContext
                previousDetailContext = null
            }
            nestedRoute != null -> nestedRoute = null
            else -> root = RootDestination.HOME
        }
    }

    BackHandler(enabled = isSearchActive) {
        isSearchActive = false
        searchQuery = ""
    }
    BackHandler(enabled = isNested && !isSearchActive) { goBack() }

    Surface(Modifier.fillMaxSize(), color = PrismaBackground) {
        Box(Modifier.fillMaxSize().nestedScroll(chromeScrollConnection)) {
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
                        recommendations = selectedItem.recommendationIds
                            .mapNotNull { recommendationId -> catalog.firstOrNull { it.id == recommendationId } }
                            .filter { it.type == selectedItem.type },
                        lists = if (testEnvironmentAvailable) listNames.toList() else emptyList(),
                        watchEvents = if (testEnvironmentAvailable) watchEventsByMediaId[selectedItem.id].orEmpty() else emptyList(),
                        pending = testEnvironmentAvailable && selectedItem.id in pendingIds,
                        rating = if (testEnvironmentAvailable) ratingById[selectedItem.id] else null,
                        onBack = { goBack() },
                        onAddWatched = { date ->
                            val events = watchEventsByMediaId[selectedItem.id].orEmpty()
                            watchEventsByMediaId[selectedItem.id] = events + WatchEvent(
                                id = java.util.UUID.randomUUID().toString(),
                                watchedOn = date
                            )
                            if (selectedItem.id !in watchedIds) watchedIds.add(selectedItem.id)
                            pendingIds.remove(selectedItem.id)
                        },
                        onDeleteWatchEvent = { eventId ->
                            val remaining = watchEventsByMediaId[selectedItem.id].orEmpty().filterNot { it.id == eventId }
                            if (remaining.isEmpty()) {
                                watchEventsByMediaId.remove(selectedItem.id)
                                watchedIds.remove(selectedItem.id)
                            } else {
                                watchEventsByMediaId[selectedItem.id] = remaining
                            }
                        },
                        onRateWatchEvent = { eventId, score ->
                            watchEventsByMediaId[selectedItem.id] = watchEventsByMediaId[selectedItem.id].orEmpty().map { event ->
                                if (event.id == eventId) event.copy(ratingScore = score) else event
                            }
                        },
                        onTogglePending = {
                            if (selectedItem.id in pendingIds) pendingIds.remove(selectedItem.id)
                            else if (watchEventsByMediaId[selectedItem.id].orEmpty().isEmpty()) pendingIds.add(selectedItem.id)
                        },
                        onSaveRating = { ratingById[selectedItem.id] = it },
                        onClearRating = { ratingById.remove(selectedItem.id) },
                        onAddToList = { name ->
                            // Adding a title to a list never creates or edits a viewing.
                            val current = listItems[name] ?: mutableListOf()
                            if (selectedItem.id !in current) current.add(selectedItem.id)
                            listItems[name] = current
                        },
                        onOpenCollection = { name ->
                            collectionName = name
                            collectionParentMediaId = selectedMediaId
                            selectedMediaId = null
                            nestedRoute = "COLLECTION"
                        },
                        onOpenPerson = { personToShow = it },
                        onOpenCredits = { creditsCategory = it },
                        onOpenRecommendation = { openMedia(it) }
                    )
                }
                nestedRoute != null -> Box(Modifier.fillMaxSize().background(PrismaBackground))
                else -> {
                    when (root) {
                        RootDestination.HOME, RootDestination.DISCOVER -> {
                            Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                                AnimatedVisibility(
                                    visible = showChrome,
                                    enter = fadeIn() + slideInVertically { -it },
                                    exit = fadeOut() + slideOutVertically { -it }
                                ) {
                                    IntegratedSearchBar(
                                        value = searchQuery,
                                        onValueChange = { searchQuery = it },
                                        active = isSearchActive,
                                        onActivate = { isSearchActive = true; showChrome = true },
                                        onClose = { isSearchActive = false; searchQuery = "" },
                                        onSubmit = { addRecentSearch(searchQuery) },
                                        onFiltersClick = { showFilters = true },
                                        onSettingsClick = { nestedRoute = "SETTINGS" },
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        hasActiveFilters = if (root == RootDestination.HOME) homeGenres.isNotEmpty() else discoverGenres.isNotEmpty()
                                    )
                                }
                                if (isSearchActive) {
                                    SearchContent(
                                        items = catalog,
                                        query = searchQuery,
                                        recentSearches = recentSearches.toList(),
                                        onRecentSearchClick = { searchQuery = it; addRecentSearch(it) },
                                        onRemoveRecentSearch = { recentSearches.remove(it) },
                                        onClearRecentSearches = { recentSearches.clear() },
                                        onResultClick = { item -> addRecentSearch(searchQuery); openMedia(item) }
                                    )
                                } else if (root == RootDestination.HOME) {
                                    HomeFeed(homeCatalog) { openMedia(it) }
                                } else {
                                    DiscoverGrid(discoverCatalog) { openMedia(it) }
                                }
                            }
                        }
                        RootDestination.PERSONAL -> {
                            Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                                PersonalDashboard(
                                    onOpenLibrary = { nestedRoute = "LIBRARY" },
                                    onOpenCalendar = { nestedRoute = "CALENDAR" },
                                    onOpenLists = { nestedRoute = "LISTS" },
                                    onOpenProfile = { nestedRoute = "PROFILE" }
                                )
                            }
                        }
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
                                activeType = libraryType,
                                tab = selectedTab,
                                onTabChange = { selectedTab = it },
                                watchedIds = if (testEnvironmentAvailable) watchedIds.toSet() else emptySet(),
                                pendingIds = if (testEnvironmentAvailable) pendingIds.toSet() else emptySet(),
                                presentation = libraryPresentation,
                                onPresentationChange = { libraryPresentation = it },
                                onOpen = { openMedia(it) }
                            )
                        }
                        "CALENDAR" -> {
                            ScreenHeader("Calendario") { nestedRoute = null }
                            CalendarScreen()
                        }
                        "LISTS" -> {
                            ScreenHeader("Listas") { nestedRoute = null }
                            ListsScreen(
                                listNames = if (testEnvironmentAvailable) listNames.toList() else emptyList(),
                                listItemsByName = if (testEnvironmentAvailable) listItems.mapValues { entry -> entry.value.toList() } else emptyMap(),
                                onOpenList = { name ->
                                    selectedListName = name
                                    nestedRoute = "LIST_DETAIL"
                                },
                                onCreateList = { name ->
                                    if (name !in listNames) {
                                        listNames.add(name)
                                        listItems[name] = mutableListOf()
                                    }
                                }
                            )
                        }
                        "LIST_DETAIL" -> {
                            val listName = selectedListName.orEmpty()
                            ScreenHeader(listName) { nestedRoute = "LISTS" }
                            val listMediaItems = if (testEnvironmentAvailable) {
                                listItems[listName].orEmpty().distinct().mapNotNull { id ->
                                    testCatalog.firstOrNull { it.id == id }
                                }
                            } else emptyList()
                            ListDetailScreen(listMediaItems) { openMedia(it) }
                        }
                        "PROFILE" -> {
                            ScreenHeader("Perfil") { nestedRoute = null }
                            ProfileScreen(
                                watchedIds.count { id -> catalog.firstOrNull { item -> item.id == id }?.type == profileType },
                                pendingIds.count { id -> catalog.firstOrNull { item -> item.id == id }?.type == profileType }
                            )
                        }
                        "SETTINGS" -> {
                            ScreenHeader("Ajustes") { nestedRoute = null }
                            SettingsScreen(
                                showDeveloperTools = BuildConfig.PRISMA_DEV_TOOLS,
                                developerModeEnabled = developerModeEnabled,
                                onDeveloperModeChange = { enabled ->
                                    developerModeEnabled = enabled
                                    if (!enabled && nestedRoute == "DEV_TOOLS") nestedRoute = "SETTINGS"
                                },
                                onOpenDeveloperTools = {
                                    if (developerModeEnabled && BuildConfig.PRISMA_DEV_TOOLS) nestedRoute = "DEV_TOOLS"
                                }
                            )
                        }
                        "DEV_TOOLS" -> {
                            if (BuildConfig.PRISMA_DEV_TOOLS && developerModeEnabled) {
                                ScreenHeader("Modo de pruebas") { nestedRoute = "SETTINGS" }
                                DeveloperToolsScreen(
                                    catalogueCount = testCatalog.size,
                                    demoCatalogLoaded = demoCatalogLoaded,
                                    watchedCount = watchedIds.size,
                                    pendingCount = pendingIds.size,
                                    listCount = listNames.size,
                                    onLoadDemoCatalog = { loadDemoCatalog() },
                                    onAddCustom = { title, type -> addTestMedia(title, type) },
                                    onAddBatch = { addTestBatch() },
                                    onPrepareLibrary = { prepareTestLibrary() },
                                    onReset = { resetDeveloperData() }
                                )
                            } else {
                                nestedRoute = "SETTINGS"
                            }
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

            if (nestedRoute == null && selectedItem == null && personToShow == null && creditsCategory == null && !isSearchActive) {
                AnimatedVisibility(
                    visible = showChrome,
                    modifier = Modifier.align(Alignment.BottomCenter),
                    enter = fadeIn() + slideInVertically { it },
                    exit = fadeOut() + slideOutVertically { it }
                ) {
                    Box(Modifier.windowInsetsPadding(WindowInsets.navigationBars).padding(bottom = 9.dp)) {
                        RootNavigationPill(selected = root, onSelect = { root = it })
                    }
                }
            }

            when (nestedRoute) {
                "LIBRARY" -> {
                    AnimatedVisibility(
                        visible = showChrome,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = fadeIn() + slideInVertically { it },
                        exit = fadeOut() + slideOutVertically { it }
                    ) {
                        Box(Modifier.windowInsetsPadding(WindowInsets.navigationBars).padding(bottom = 9.dp)) {
                            ContentTypePill(libraryType, onSelect = { libraryType = it })
                        }
                    }
                }
                "CALENDAR" -> {
                    AnimatedVisibility(
                        visible = showChrome,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = fadeIn() + slideInVertically { it },
                        exit = fadeOut() + slideOutVertically { it }
                    ) {
                        Box(Modifier.windowInsetsPadding(WindowInsets.navigationBars).padding(bottom = 9.dp)) {
                            ContentTypePill(calendarType, onSelect = { calendarType = it })
                        }
                    }
                }
                "PROFILE" -> {
                    AnimatedVisibility(
                        visible = showChrome,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = fadeIn() + slideInVertically { it },
                        exit = fadeOut() + slideOutVertically { it }
                    ) {
                        Box(Modifier.windowInsetsPadding(WindowInsets.navigationBars).padding(bottom = 9.dp)) {
                            ContentTypePill(profileType, onSelect = { profileType = it })
                        }
                    }
                }
            }

            if (showFilters && nestedRoute == null && selectedMediaId == null && personToShow == null && creditsCategory == null && !isSearchActive) {
                val filterType = if (root == RootDestination.HOME) homeType else discoverType
                val filterGenres = if (root == RootDestination.HOME) homeGenres else discoverGenres
                FiltersSheet(
                    activeType = filterType,
                    appliedGenres = filterGenres,
                    onDismiss = { showFilters = false },
                    onApply = { type, genres ->
                        if (root == RootDestination.HOME) {
                            homeType = type
                            homeGenres = genres
                        } else {
                            discoverType = type
                            discoverGenres = genres
                        }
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
