package dev.elfast.prisma.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.ExperimentalComposeApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.BuildConfig
import dev.elfast.prisma.data.AppPreferences
import dev.elfast.prisma.data.DemoCatalog
import dev.elfast.prisma.data.PrismaRepository
import dev.elfast.prisma.data.UserDataSnapshot
import dev.elfast.prisma.model.LibraryTab
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.model.availableGenres
import dev.elfast.prisma.model.normalizeListName
import dev.elfast.prisma.model.PersonCredit
import dev.elfast.prisma.model.RootDestination
import dev.elfast.prisma.model.WatchEvent
import dev.elfast.prisma.model.filterCatalog
import dev.elfast.prisma.ui.PrismaMotion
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
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

@Composable
fun PrismaApp(repository: PrismaRepository) {
    val scope = rememberCoroutineScope()
    val persistedUserData by repository.userData.collectAsState(initial = UserDataSnapshot())
    val persistedPreferences by repository.preferences.collectAsState(initial = AppPreferences())
    val tmdbConfigured by repository.tmdbConfigured.collectAsState(initial = false)
    var tmdbBusy by remember { mutableStateOf(false) }
    var tmdbStatus by remember { mutableStateOf<String?>(null) }
    var tmdbSearchBusy by remember { mutableStateOf(false) }
    var tmdbSearchError by remember { mutableStateOf<String?>(null) }
    val saveableStateHolder = rememberSaveableStateHolder()
    var root by remember { mutableStateOf(RootDestination.HOME) }
    // Each destination remembers its own media type.
    val homeType = persistedPreferences.homeMediaType
    val discoverType = persistedPreferences.discoverMediaType
    val libraryType = persistedPreferences.libraryMediaType
    val calendarType = persistedPreferences.calendarMediaType
    val profileType = persistedPreferences.profileMediaType

    var nestedRoute by remember { mutableStateOf<String?>(null) }
    var selectedMediaId by remember { mutableStateOf<String?>(null) }
    var previousDetailContext by remember { mutableStateOf<String?>(null) }
    var restoreSearchOnReturn by remember { mutableStateOf(false) }
    val mediaBackStack = remember { mutableStateListOf<String>() }
    val collectionParentMediaIds = remember { mutableStateListOf<String>() }
    val collectionNames = remember { mutableStateListOf<String>() }
    val collectionPreviousDetailContexts = remember { mutableStateListOf<String?>() }
    val collectionRestoreSearchFlags = remember { mutableStateListOf<Boolean>() }
    var personToShow by remember { mutableStateOf<PersonCredit?>(null) }
    var creditsCategory by remember { mutableStateOf<String?>(null) }
    var collectionName by remember { mutableStateOf<String?>(null) }

    var searchQuery by remember { mutableStateOf("") }
    var isSearchActive by remember { mutableStateOf(false) }
    val homeGenres = persistedPreferences.homeGenres
    val discoverGenres = persistedPreferences.discoverGenres
    var showFilters by remember { mutableStateOf(false) }
    var showChrome by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableStateOf(LibraryTab.ALL) }
    val libraryPresentation = if (persistedPreferences.libraryPresentation == "COMPACT_LIST") LibraryPresentation.COMPACT_LIST else LibraryPresentation.GRID
    var selectedListName by remember { mutableStateOf<String?>(null) }
    var developerModeEnabled by remember { mutableStateOf(false) }
    var demoCatalogLoaded by remember { mutableStateOf(false) }
    var catalogRevision by remember { mutableIntStateOf(0) }
    val developerItemIds = remember { mutableStateListOf<String>() }

    // Test data stays in-memory and isolated; normal data comes only from Room.
    val testWatchedIds = remember { mutableStateListOf<String>() }
    val testPendingIds = remember { mutableStateListOf<String>() }
    val testWatchEventsByMediaId = remember { mutableStateMapOf<String, List<WatchEvent>>() }
    val testRatingById = remember { mutableStateMapOf<String, Int>() }
    val testListNames = remember { mutableStateListOf<String>() }
    val testListItems = remember { mutableStateMapOf<String, MutableList<String>>() }
    val testRecentSearches = remember { mutableStateListOf<String>() }

    // First launch has no catalogue. Fictitious entries live only in the explicit debug sandbox.
    val testCatalog = remember { mutableStateListOf<MediaItem>() }
    val testEnvironmentAvailable = BuildConfig.PRISMA_DEV_TOOLS && developerModeEnabled
    val catalog: List<MediaItem> = if (testEnvironmentAvailable) testCatalog.toList() else persistedUserData.catalog
    val activeRecentSearches: List<String> = if (testEnvironmentAvailable) testRecentSearches.toList() else persistedUserData.recentSearches
    val activeWatchedIds: Set<String> = if (testEnvironmentAvailable) testWatchedIds.toSet() else persistedUserData.watchedIds
    val activePendingIds: Set<String> = if (testEnvironmentAvailable) testPendingIds.toSet() else persistedUserData.pendingIds
    val activeWatchEventsByMediaId = if (testEnvironmentAvailable) testWatchEventsByMediaId.toMap() else persistedUserData.watchEventsByMediaId
    val activeRatingById = if (testEnvironmentAvailable) testRatingById.toMap() else persistedUserData.ratingById
    val activeListNames: List<String> = if (testEnvironmentAvailable) testListNames.toList() else persistedUserData.listNames
    val activeListItems: Map<String, List<String>> = if (testEnvironmentAvailable) testListItems.mapValues { it.value.toList() } else persistedUserData.listItems
    val homeCatalog = remember(catalog, homeType, homeGenres) { filterCatalog(catalog, homeType, "", homeGenres) }
    val discoverCatalog = remember(catalog, discoverType, discoverGenres) { filterCatalog(catalog, discoverType, "", discoverGenres) }
    val mediaById = remember(catalog) { catalog.associateBy { it.id } }
    val selectedItem = mediaById[selectedMediaId]
    val selectedRecommendations = remember(selectedMediaId, catalog) {
        val current = mediaById[selectedMediaId]
        current?.recommendationIds?.mapNotNull { recommendationId -> mediaById[recommendationId] }
            ?.filter { it.type == current.type }.orEmpty()
    }
    val isNested = nestedRoute != null || selectedMediaId != null || personToShow != null || creditsCategory != null

    fun addRecentSearch(query: String) {
        val clean = query.trim()
        if (clean.isEmpty()) return
        if (testEnvironmentAvailable) {
            testRecentSearches.remove(clean)
            testRecentSearches.add(0, clean)
            while (testRecentSearches.size > 8) testRecentSearches.removeAt(testRecentSearches.lastIndex)
        } else scope.launch { repository.addRecentSearch(clean) }
    }
    fun removeRecentSearch(query: String) {
        if (testEnvironmentAvailable) testRecentSearches.remove(query)
        else scope.launch { repository.removeRecentSearch(query) }
    }
    fun clearRecentSearches() {
        if (testEnvironmentAvailable) testRecentSearches.clear()
        else scope.launch { repository.clearRecentSearches() }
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
        catalogRevision++
    }

    fun loadDemoCatalog() {
        var addedAny = false
        DemoCatalog.items.forEach { sample ->
            if (testCatalog.none { it.id == sample.id }) {
                testCatalog.add(sample)
                developerItemIds.add(sample.id)
                addedAny = true
            }
        }
        if (addedAny) catalogRevision++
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
            if (item.id !in testWatchedIds) {
                testWatchedIds.add(item.id)
                val date = today.minusDays((index + 1L) * 19L).toString()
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
                            watchedOn = today.minusDays(2).toString(),
                            ratingScore = 9
                        )
                    )
                }
                testWatchEventsByMediaId[item.id] = events
                testRatingById[item.id] = 7 + index % 3
            }
        }

        val pendingSamples = testCatalog.filter { it.type == MediaType.MOVIE }.drop(2).take(2) +
            testCatalog.filter { it.type == MediaType.TV }.drop(2).take(2)
        pendingSamples.forEach { item ->
            if (item.id !in testWatchedIds && item.id !in testPendingIds) testPendingIds.add(item.id)
        }

        val testListName = "Prisma · pruebas"
        if (testListName !in testListNames) testListNames.add(testListName)
        testListItems[testListName] = (watchedSamples + pendingSamples).map { it.id }.distinct().toMutableList()
        listOf("Noche sin paz", "Dune", "Dark").forEach(::addRecentSearch)
    }

    fun resetDeveloperData() {
        testCatalog.clear()
        catalogRevision++
        demoCatalogLoaded = false
        developerItemIds.clear()
        testWatchedIds.clear()
        testPendingIds.clear()
        testWatchEventsByMediaId.clear()
        testRatingById.clear()
        testListNames.clear()
        testListItems.clear()
        testRecentSearches.clear()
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

    LaunchedEffect(tmdbConfigured, testEnvironmentAvailable) {
        if (tmdbConfigured && !testEnvironmentAvailable) {
            runCatching { repository.loadTmdbTrending() }
        }
    }

    LaunchedEffect(tmdbConfigured, root, discoverType, discoverGenres, testEnvironmentAvailable) {
        if (tmdbConfigured && root == RootDestination.DISCOVER && !testEnvironmentAvailable) {
            runCatching { repository.loadTmdbDiscover(discoverType, discoverGenres) }
        }
    }

    LaunchedEffect(isSearchActive, searchQuery, tmdbConfigured, testEnvironmentAvailable) {
        val query = searchQuery.trim()
        tmdbSearchError = null
        if (!isSearchActive || !tmdbConfigured || testEnvironmentAvailable || query.length < 2) {
            tmdbSearchBusy = false
            return@LaunchedEffect
        }
        delay(400)
        tmdbSearchBusy = true
        try {
            repository.searchTmdb(query)
        } catch (error: kotlinx.coroutines.CancellationException) {
            throw error
        } catch (error: Exception) {
            tmdbSearchError = error.message ?: "No se pudo consultar TMDB."
        } finally {
            tmdbSearchBusy = false
        }
    }

    LaunchedEffect(root, nestedRoute, selectedMediaId, isSearchActive) { showChrome = true }

    fun openMedia(item: dev.elfast.prisma.model.MediaItem) {
        if (selectedMediaId != null) {
            mediaBackStack.add(selectedMediaId!!)
        } else {
            previousDetailContext = nestedRoute
            restoreSearchOnReturn = isSearchActive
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
                selectedMediaId = if (collectionParentMediaIds.isNotEmpty()) {
                    collectionParentMediaIds.removeAt(collectionParentMediaIds.lastIndex)
                } else null
                if (collectionNames.isNotEmpty()) collectionNames.removeAt(collectionNames.lastIndex)
                collectionName = collectionNames.lastOrNull()
                previousDetailContext = if (collectionPreviousDetailContexts.isNotEmpty()) {
                    collectionPreviousDetailContexts.removeAt(collectionPreviousDetailContexts.lastIndex)
                } else null
                restoreSearchOnReturn = if (collectionRestoreSearchFlags.isNotEmpty()) {
                    collectionRestoreSearchFlags.removeAt(collectionRestoreSearchFlags.lastIndex)
                } else false
            }
            nestedRoute == "LIST_DETAIL" -> {
                nestedRoute = "LISTS"
            }
            nestedRoute == "DEV_TOOLS" -> nestedRoute = "SETTINGS"
            nestedRoute == "PLAN" -> nestedRoute = "CALENDAR"
            selectedMediaId != null && mediaBackStack.isNotEmpty() -> {
                selectedMediaId = mediaBackStack.removeAt(mediaBackStack.lastIndex)
            }
            selectedMediaId != null -> {
                selectedMediaId = null
                nestedRoute = previousDetailContext
                previousDetailContext = null
                isSearchActive = restoreSearchOnReturn
                restoreSearchOnReturn = false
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
                    saveableStateHolder.SaveableStateProvider(
                        key = "nested-COLLECTION-${collectionParentMediaIds.lastOrNull()}-${collectionName}"
                    ) {
                    Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                        ScreenHeader(collectionName ?: "Colección") { goBack() }
                        val collectionItems = catalog.filter { it.collection == collectionName && it.type == MediaType.MOVIE }
                        CollectionScreen(collectionName.orEmpty(), collectionItems) { openMedia(it) }
                    }
                    }
                }
                selectedItem != null -> {
                    saveableStateHolder.SaveableStateProvider(key = "detail-${selectedItem.id}") {
                    DetailScreen(
                        item = selectedItem,
                        recommendations = selectedRecommendations,
                        lists = activeListNames.toList(),
                        listsContainingItem = activeListNames.filterTo(linkedSetOf()) { listName ->
                            selectedItem.id in activeListItems[listName].orEmpty()
                        },
                        watchEvents = activeWatchEventsByMediaId[selectedItem.id].orEmpty(),
                        pending = selectedItem.id in activePendingIds,
                        rating = activeRatingById[selectedItem.id],
                        onBack = { goBack() },
                        onAddWatched = { date ->
                            val event = WatchEvent(java.util.UUID.randomUUID().toString(), date)
                            if (testEnvironmentAvailable) {
                                testWatchEventsByMediaId[selectedItem.id] =
                                    testWatchEventsByMediaId[selectedItem.id].orEmpty() + event
                                if (selectedItem.id !in testWatchedIds) testWatchedIds.add(selectedItem.id)
                                testPendingIds.remove(selectedItem.id)
                            } else scope.launch { repository.addWatchEvent(selectedItem, event) }
                        },
                        onDeleteWatchEvent = { eventId ->
                            if (testEnvironmentAvailable) {
                                val remaining = testWatchEventsByMediaId[selectedItem.id].orEmpty().filterNot { it.id == eventId }
                                if (remaining.isEmpty()) {
                                    testWatchEventsByMediaId.remove(selectedItem.id)
                                    testWatchedIds.remove(selectedItem.id)
                                } else testWatchEventsByMediaId[selectedItem.id] = remaining
                            } else scope.launch { repository.deleteWatchEvent(selectedItem.id, eventId) }
                        },
                        onRateWatchEvent = { eventId, score ->
                            if (testEnvironmentAvailable) {
                                testWatchEventsByMediaId[selectedItem.id] =
                                    testWatchEventsByMediaId[selectedItem.id].orEmpty().map { event ->
                                        if (event.id == eventId) event.copy(ratingScore = score) else event
                                    }
                            } else scope.launch { repository.setWatchEventRating(selectedItem.id, eventId, score) }
                        },
                        onTogglePending = {
                            if (testEnvironmentAvailable) {
                                if (selectedItem.id in testPendingIds) testPendingIds.remove(selectedItem.id)
                                else if (testWatchEventsByMediaId[selectedItem.id].orEmpty().isEmpty()) testPendingIds.add(selectedItem.id)
                            } else {
                                if (selectedItem.id in activePendingIds) scope.launch { repository.removePendingEntry(selectedItem.id) }
                                else if (activeWatchEventsByMediaId[selectedItem.id].orEmpty().isEmpty()) {
                                    scope.launch { repository.addPendingEntry(selectedItem) }
                                }
                            }
                        },
                        onSaveRating = { score ->
                            if (testEnvironmentAvailable) testRatingById[selectedItem.id] = score
                            else scope.launch { repository.setMediaRating(selectedItem, score) }
                        },
                        onClearRating = {
                            if (testEnvironmentAvailable) testRatingById.remove(selectedItem.id)
                            else scope.launch { repository.clearMediaRating(selectedItem.id) }
                        },
                        onAddToList = { name ->
                            // List membership never changes viewing or rating data.
                            if (testEnvironmentAvailable) {
                                val current = testListItems[name] ?: mutableListOf()
                                if (selectedItem.id !in current) current.add(selectedItem.id)
                                testListItems[name] = current
                            } else scope.launch { repository.addToList(selectedItem, name) }
                        },
                        onOpenCollection = { name ->
                            collectionName = name
                            collectionNames.add(name)
                            collectionPreviousDetailContexts.add(previousDetailContext)
                            collectionRestoreSearchFlags.add(restoreSearchOnReturn)
                            selectedMediaId?.let(collectionParentMediaIds::add)
                            selectedMediaId = null
                            nestedRoute = "COLLECTION"
                        },
                        onOpenPerson = { personToShow = it },
                        onOpenCredits = { creditsCategory = it },
                        onOpenRecommendation = { openMedia(it) }
                    )
                    }
                }
                nestedRoute != null -> Box(Modifier.fillMaxSize().background(PrismaBackground))
                else -> {
                    AnimatedContent(
                        targetState = root,
                        transitionSpec = {
                            val direction = if (targetState.motionOrder() >= initialState.motionOrder()) 1 else -1
                            (fadeIn(animationSpec = tween(PrismaMotion.RouteEnterMillis, easing = FastOutSlowInEasing)) +
                                slideInHorizontally(
                                    animationSpec = tween(PrismaMotion.RouteEnterMillis, easing = FastOutSlowInEasing)
                                ) { direction * it / 24 }) togetherWith
                                (fadeOut(animationSpec = tween(PrismaMotion.RouteExitMillis)) +
                                    slideOutHorizontally(
                                        animationSpec = tween(PrismaMotion.RouteExitMillis)
                                    ) { -direction * it / 32 })
                        },
                        label = "Prisma root destination"
                    ) { destination ->
                        saveableStateHolder.SaveableStateProvider(key = "root-${destination.name}") {
                        when (destination) {
                            RootDestination.HOME, RootDestination.DISCOVER -> {
                                Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                                    AnimatedVisibility(
                                        visible = showChrome,
                                        enter = fadeIn(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) +
                                            slideInVertically(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) { -it / 2 },
                                        exit = fadeOut(animationSpec = tween(PrismaMotion.ControlMillis)) +
                                            slideOutVertically(animationSpec = tween(PrismaMotion.ControlMillis)) { -it / 3 }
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
                                            hasActiveFilters = if (destination == RootDestination.HOME) homeGenres.isNotEmpty() else discoverGenres.isNotEmpty()
                                        )
                                    }
                                    if (isSearchActive) {
                                        SearchContent(
                                            items = catalog,
                                            catalogRevision = catalogRevision + catalog.hashCode(),
                                            query = searchQuery,
                                            recentSearches = activeRecentSearches.toList(),
                                            loading = tmdbSearchBusy,
                                            errorMessage = tmdbSearchError,
                                            onRecentSearchClick = { searchQuery = it; addRecentSearch(it) },
                                            onRemoveRecentSearch = { removeRecentSearch(it) },
                                            onClearRecentSearches = { clearRecentSearches() },
                                            onResultClick = { item -> addRecentSearch(searchQuery); openMedia(item) }
                                        )
                                    } else if (destination == RootDestination.HOME) {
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
                }
            }

            if (nestedRoute != null && nestedRoute != "COLLECTION" && personToShow == null && creditsCategory == null) {
                val nestedStateKey = if (nestedRoute == "LIST_DETAIL") {
                    "nested-LIST_DETAIL-${selectedListName.orEmpty()}"
                } else {
                    "nested-${nestedRoute}"
                }
                saveableStateHolder.SaveableStateProvider(key = nestedStateKey) {
                Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
                    when (nestedRoute) {
                        "LIBRARY" -> {
                            ScreenHeader("Biblioteca") { nestedRoute = null }
                            LibraryScreen(
                                items = catalog,
                                activeType = libraryType,
                                tab = selectedTab,
                                catalogRevision = catalogRevision,
                                onTabChange = { selectedTab = it },
                                watchedIds = activeWatchedIds.toSet(),
                                pendingIds = activePendingIds.toSet(),
                                presentation = libraryPresentation,
                                onPresentationChange = { presentation -> scope.launch { repository.setLibraryPresentation(presentation.name) } },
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
                                listNames = activeListNames.toList(),
                                listItemsByName = activeListItems.mapValues { entry -> entry.value.toList() },
                                onOpenList = { name ->
                                    selectedListName = name
                                    nestedRoute = "LIST_DETAIL"
                                },
                                onCreateList = { name ->
                                    val cleanName = name.trim().replace(Regex("\\s+"), " ")
                                    val normalizedName = normalizeListName(cleanName)
                                    if (normalizedName.isNotEmpty() && activeListNames.none {
                                            normalizeListName(it) == normalizedName
                                        }
                                    ) {
                                        if (testEnvironmentAvailable) {
                                            testListNames.add(cleanName)
                                            testListItems[cleanName] = mutableListOf()
                                        } else scope.launch { repository.createList(cleanName) }
                                    }
                                }
                            )
                        }
                        "LIST_DETAIL" -> {
                            val listName = selectedListName.orEmpty()
                            ScreenHeader(listName) { nestedRoute = "LISTS" }
                            val listMediaItems = activeListItems[listName].orEmpty().distinct().mapNotNull(mediaById::get)
                            ListDetailScreen(listMediaItems) { openMedia(it) }
                        }
                        "PROFILE" -> {
                            ScreenHeader("Perfil") { nestedRoute = null }
                            ProfileScreen(
                                activeWatchedIds.count { id -> mediaById[id]?.type == profileType },
                                activePendingIds.count { id -> mediaById[id]?.type == profileType }
                            )
                        }
                        "SETTINGS" -> {
                            ScreenHeader("Ajustes") { nestedRoute = null }
                            SettingsScreen(
                                showDeveloperTools = BuildConfig.PRISMA_DEV_TOOLS,
                                developerModeEnabled = developerModeEnabled,
                                tmdbConfigured = tmdbConfigured,
                                tmdbBusy = tmdbBusy,
                                tmdbStatus = tmdbStatus,
                                onConfigureTmdb = { token ->
                                    scope.launch {
                                        tmdbBusy = true
                                        tmdbStatus = "Comprobando el token con TMDB…"
                                        try {
                                            repository.configureTmdbToken(token)
                                            tmdbStatus = "Conexión verificada. El token se guardó cifrado."
                                        } catch (error: Exception) {
                                            tmdbStatus = error.message ?: "No se pudo guardar el token."
                                        } finally {
                                            tmdbBusy = false
                                        }
                                    }
                                },
                                onRemoveTmdb = {
                                    scope.launch {
                                        repository.removeTmdbToken()
                                        tmdbStatus = "Token eliminado del almacenamiento local."
                                    }
                                },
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
                                    watchedCount = testWatchedIds.size,
                                    pendingCount = testPendingIds.size,
                                    listCount = testListNames.size,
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
            }

            if (nestedRoute == null && selectedItem == null && personToShow == null && creditsCategory == null && !isSearchActive) {
                AnimatedVisibility(
                    visible = showChrome,
                    modifier = Modifier.align(Alignment.BottomCenter),
                    enter = fadeIn(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) +
                        slideInVertically(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) { it / 2 },
                    exit = fadeOut(animationSpec = tween(PrismaMotion.ControlMillis)) +
                        slideOutVertically(animationSpec = tween(PrismaMotion.ControlMillis)) { it / 3 }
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
                        enter = fadeIn(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) +
                        slideInVertically(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) { it / 2 },
                    exit = fadeOut(animationSpec = tween(PrismaMotion.ControlMillis)) +
                        slideOutVertically(animationSpec = tween(PrismaMotion.ControlMillis)) { it / 3 }
                    ) {
                        Box(Modifier.windowInsetsPadding(WindowInsets.navigationBars).padding(bottom = 9.dp)) {
                            ContentTypePill(libraryType, onSelect = { type -> scope.launch { repository.setLibraryMediaType(type) } })
                        }
                    }
                }
                "CALENDAR" -> {
                    AnimatedVisibility(
                        visible = showChrome,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = fadeIn(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) +
                        slideInVertically(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) { it / 2 },
                    exit = fadeOut(animationSpec = tween(PrismaMotion.ControlMillis)) +
                        slideOutVertically(animationSpec = tween(PrismaMotion.ControlMillis)) { it / 3 }
                    ) {
                        Box(Modifier.windowInsetsPadding(WindowInsets.navigationBars).padding(bottom = 9.dp)) {
                            ContentTypePill(calendarType, onSelect = { type -> scope.launch { repository.setCalendarMediaType(type) } })
                        }
                    }
                }
                "PROFILE" -> {
                    AnimatedVisibility(
                        visible = showChrome,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = fadeIn(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) +
                        slideInVertically(animationSpec = tween(PrismaMotion.ControlMillis, easing = FastOutSlowInEasing)) { it / 2 },
                    exit = fadeOut(animationSpec = tween(PrismaMotion.ControlMillis)) +
                        slideOutVertically(animationSpec = tween(PrismaMotion.ControlMillis)) { it / 3 }
                    ) {
                        Box(Modifier.windowInsetsPadding(WindowInsets.navigationBars).padding(bottom = 9.dp)) {
                            ContentTypePill(profileType, onSelect = { type -> scope.launch { repository.setProfileMediaType(type) } })
                        }
                    }
                }
            }

            if (showFilters && nestedRoute == null && selectedMediaId == null && personToShow == null && creditsCategory == null && !isSearchActive) {
                val filterType = if (root == RootDestination.HOME) homeType else discoverType
                val filterGenres = if (root == RootDestination.HOME) homeGenres else discoverGenres
                FiltersSheet(
                    catalog = catalog,
                    activeType = filterType,
                    appliedGenres = filterGenres,
                    onDismiss = { showFilters = false },
                    onApply = { type, genres ->
                        if (root == RootDestination.HOME) scope.launch { repository.setHomeFilter(type, genres) }
                        else scope.launch { repository.setDiscoverFilter(type, genres) }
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
    catalog: List<MediaItem>,
    activeType: MediaType,
    appliedGenres: Set<String>,
    onDismiss: () -> Unit,
    onApply: (MediaType, Set<String>) -> Unit
) {
    var draftType by remember(activeType) { mutableStateOf(activeType) }
    var draftGenres by remember(appliedGenres) { mutableStateOf(appliedGenres) }
    val genres = remember(catalog, draftType) { availableGenres(catalog, draftType) }
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = PrismaSurface) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 18.dp).padding(bottom = 20.dp)) {
            Text("Filtros", color = PrismaText, style = MaterialTheme.typography.titleLarge)
            Text("Tipo de contenido", color = PrismaMuted, modifier = Modifier.padding(top = 18.dp, bottom = 8.dp))
            TypeSelector(draftType) {
                draftType = it
                draftGenres = emptySet()
            }
            Text("Géneros", color = PrismaMuted, modifier = Modifier.padding(top = 14.dp, bottom = 7.dp))
            if (genres.isEmpty()) {
                Text(
                    "Los géneros aparecerán cuando haya títulos disponibles de este tipo.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
            } else {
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


private fun RootDestination.motionOrder(): Int = when (this) {
    RootDestination.PERSONAL -> 0
    RootDestination.HOME -> 1
    RootDestination.DISCOVER -> 2
}
