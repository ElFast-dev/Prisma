package com.jcw.prisma

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jcw.prisma.data.local.PrismaDatabaseProvider
import com.jcw.prisma.data.local.entity.CatalogItemEntity
import com.jcw.prisma.data.model.CatalogMediaType
import com.jcw.prisma.data.remote.tmdb.TmdbCatalogSearchRepository
import com.jcw.prisma.data.remote.tmdb.TmdbSearchApi
import com.jcw.prisma.data.model.LibrarySection
import com.jcw.prisma.data.repository.RoomLibraryRepository
import com.jcw.prisma.data.security.TmdbTokenStore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

private enum class SettingsPage {
    HOME,
    APPEARANCE,
    TMDB
}

private enum class MainSection(val labelResource: Int) {
    PERSONAL(R.string.navigation_personal),
    HOME(R.string.navigation_home),
    DISCOVER(R.string.navigation_search)
}

@Composable
internal fun PrismaApp(initialAppearanceMode: AppearanceMode) {
    val context = LocalContext.current
    val appearanceModeFlow = remember(context) {
        context.observeAppearanceMode()
    }
    val appearanceMode by appearanceModeFlow.collectAsStateWithLifecycle(
        initialValue = initialAppearanceMode
    )
    val coroutineScope = rememberCoroutineScope()

    var selectedSection by rememberSaveable {
        mutableStateOf(MainSection.HOME)
    }
    var showingSettings by rememberSaveable {
        mutableStateOf(false)
    }
    var showingLibrary by rememberSaveable {
        mutableStateOf(false)
    }
    var settingsPage by rememberSaveable {
        mutableStateOf(SettingsPage.HOME)
    }
    var selectedLibraryMedia by rememberSaveable {
        mutableStateOf(LibraryMediaType.MOVIES.name)
    }
    var selectedLibraryStatus by rememberSaveable {
        mutableStateOf(LibraryStatus.SEEN.name)
    }
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    // Room es la fuente de verdad de la Biblioteca; los cambios se reflejan
    // automáticamente al añadir o retirar visionados y marcas Pendientes.
    val libraryRepository = remember(context) {
        RoomLibraryRepository(PrismaDatabaseProvider.get(context))
    }
    val tmdbTokenStore = remember(context) {
        TmdbTokenStore(context)
    }
    val tmdbSearchRepository = remember(libraryRepository, tmdbTokenStore) {
        TmdbCatalogSearchRepository(
            searchApi = TmdbSearchApi(tokenProvider = tmdbTokenStore),
            libraryRepository = libraryRepository
        )
    }
    var activeSearchJob by remember { mutableStateOf<Job?>(null) }
    var activeSearchRequestId by remember { mutableStateOf(0) }
    var submittedSearchQuery by remember { mutableStateOf<String?>(null) }
    var isSearching by remember { mutableStateOf(false) }
    var searchResults by remember { mutableStateOf<List<CatalogItemEntity>>(emptyList()) }
    var searchErrorMessage by remember { mutableStateOf<String?>(null) }

    // Cambiar el texto no consulta TMDB: invalida los resultados anteriores.
    val onSearchQueryChange: (String) -> Unit = { newQuery ->
        searchQuery = newQuery
        if (submittedSearchQuery != null && newQuery.trim() != submittedSearchQuery) {
            activeSearchRequestId += 1
            activeSearchJob?.cancel()
            activeSearchJob = null
            submittedSearchQuery = null
            isSearching = false
            searchResults = emptyList()
            searchErrorMessage = null
        }
    }

    // Buscar/Enter es el único disparador de la consulta.
    val onSearchSubmit: (String) -> Unit = { rawQuery ->
        val normalizedQuery = rawQuery.trim()
        activeSearchRequestId += 1
        val requestId = activeSearchRequestId
        activeSearchJob?.cancel()
        activeSearchJob = null
        searchResults = emptyList()
        searchErrorMessage = null

        if (normalizedQuery.isEmpty()) {
            submittedSearchQuery = null
            isSearching = false
        } else {
            submittedSearchQuery = normalizedQuery
            isSearching = true
            activeSearchJob = coroutineScope.launch {
                try {
                    val page = tmdbSearchRepository.search(normalizedQuery)
                    if (activeSearchRequestId == requestId) {
                        searchResults = page.items
                        isSearching = false
                        activeSearchJob = null
                    }
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (failure: Exception) {
                    if (activeSearchRequestId == requestId) {
                        searchErrorMessage = failure.message
                            ?: context.getString(R.string.search_error_fallback)
                        isSearching = false
                        activeSearchJob = null
                    }
                }
            }
        }
    }
    val libraryItemsFlow = remember(
        libraryRepository,
        selectedLibraryMedia,
        selectedLibraryStatus
    ) {
        val mediaType = when (LibraryMediaType.valueOf(selectedLibraryMedia)) {
            LibraryMediaType.MOVIES -> CatalogMediaType.MOVIE
            LibraryMediaType.SERIES -> CatalogMediaType.SERIES
        }
        val section = when (LibraryStatus.valueOf(selectedLibraryStatus)) {
            LibraryStatus.SEEN -> LibrarySection.VIEWED
            LibraryStatus.PENDING -> LibrarySection.PENDING
        }
        libraryRepository.observeLibrary(mediaType, section)
    }
    val libraryItems by libraryItemsFlow.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    val navigationPillVisible = rememberSaveable {
        mutableStateOf(true)
    }
    val scrollThresholdPx = with(LocalDensity.current) { 6.dp.toPx() }
    val navigationScrollConnection = remember(scrollThresholdPx) {
        object : NestedScrollConnection {
            override fun onPreScroll(
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                if (source == NestedScrollSource.UserInput) {
                    when {
                        available.y < -scrollThresholdPx -> navigationPillVisible.value = false
                        available.y > scrollThresholdPx -> navigationPillVisible.value = true
                    }
                }
                return Offset.Zero
            }
        }
    }

    BackHandler(enabled = showingSettings || showingLibrary) {
        when {
            showingSettings -> when (settingsPage) {
                SettingsPage.HOME -> showingSettings = false
                SettingsPage.APPEARANCE, SettingsPage.TMDB -> settingsPage = SettingsPage.HOME
            }
            showingLibrary -> showingLibrary = false
        }
    }

    PrismaTheme(appearanceMode = appearanceMode) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when {
                showingSettings -> when (settingsPage) {
                    SettingsPage.HOME -> SettingsHomeScreen(
                        onOpenAppearance = { settingsPage = SettingsPage.APPEARANCE },
                        onOpenTmdb = { settingsPage = SettingsPage.TMDB },
                        onBack = { showingSettings = false }
                    )
                    SettingsPage.APPEARANCE -> AppearanceSettingsScreen(
                        selectedMode = appearanceMode,
                        onModeSelected = { mode ->
                            coroutineScope.launch { context.saveAppearanceMode(mode) }
                        },
                        onBack = { settingsPage = SettingsPage.HOME }
                    )
                    SettingsPage.TMDB -> TmdbSettingsScreen(
                        tokenStore = tmdbTokenStore,
                        onBack = { settingsPage = SettingsPage.HOME }
                    )
                }

                showingLibrary -> LibraryScreen(
                    query = searchQuery,
                    onQueryChange = onSearchQueryChange,
                    onSearchSubmit = onSearchSubmit,
                    submittedSearchQuery = submittedSearchQuery,
                    searchResults = searchResults,
                    isSearching = isSearching,
                    searchErrorMessage = searchErrorMessage,
                    selectedMediaType = LibraryMediaType.valueOf(selectedLibraryMedia),
                    selectedStatus = LibraryStatus.valueOf(selectedLibraryStatus),
                    items = libraryItems,
                    onMediaTypeSelected = { selectedLibraryMedia = it.name },
                    onStatusSelected = { selectedLibraryStatus = it.name },
                    onOpenSettings = {
                        settingsPage = SettingsPage.HOME
                        showingSettings = true
                    }
                )

                else -> MainContent(
                    selectedSection = selectedSection,
                    onSectionSelected = { selectedSection = it },
                    searchQuery = searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    onSearchSubmit = onSearchSubmit,
                    submittedSearchQuery = submittedSearchQuery,
                    searchResults = searchResults,
                    isSearching = isSearching,
                    searchErrorMessage = searchErrorMessage,
                    navigationPillVisible = navigationPillVisible.value,
                    navigationScrollConnection = navigationScrollConnection,
                    onOpenSettings = {
                        settingsPage = SettingsPage.HOME
                        showingSettings = true
                    },
                    onOpenLibrary = { showingLibrary = true }
                )
            }
        }
    }
}

@Composable
private fun MainContent(
    selectedSection: MainSection,
    onSectionSelected: (MainSection) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSearchSubmit: (String) -> Unit,
    submittedSearchQuery: String?,
    searchResults: List<CatalogItemEntity>,
    isSearching: Boolean,
    searchErrorMessage: String?,
    navigationPillVisible: Boolean,
    navigationScrollConnection: NestedScrollConnection,
    onOpenSettings: () -> Unit,
    onOpenLibrary: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .nestedScroll(navigationScrollConnection)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            if (selectedSection == MainSection.HOME ||
                selectedSection == MainSection.DISCOVER
            ) {
                PrismaSearchToolbar(
                    query = searchQuery,
                    onQueryChange = onSearchQueryChange,
                    onSearchSubmit = onSearchSubmit,
                    showFilters = selectedSection == MainSection.DISCOVER,
                    onOpenSettings = onOpenSettings
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                when (selectedSection) {
                    MainSection.PERSONAL -> PersonalHomeScreen(onOpenLibrary = onOpenLibrary)
                    MainSection.HOME, MainSection.DISCOVER -> {
                        if (submittedSearchQuery != null) {
                            SearchResultsContent(
                                results = searchResults,
                                isLoading = isSearching,
                                errorMessage = searchErrorMessage,
                                bottomContentPadding = 96.dp
                            )
                        } else {
                            val title = if (selectedSection == MainSection.HOME) {
                                R.string.navigation_home
                            } else {
                                R.string.navigation_search
                            }
                            MainSectionPlaceholder(title)
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = navigationPillVisible,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
        ) {
            MainNavigationPill(
                selectedSection = selectedSection,
                onSectionSelected = onSectionSelected
            )
        }
    }
}

@Composable
private fun MainSectionPlaceholder(titleResource: Int) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = stringResource(titleResource),
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
private fun MainNavigationPill(
    selectedSection: MainSection,
    onSectionSelected: (MainSection) -> Unit
) {
    PrismaSelectionPill(
        options = MainSection.entries.map { section ->
            PrismaSelectionPillOption(
                key = section.name,
                labelResource = section.labelResource
            )
        },
        selectedKey = selectedSection.name,
        onOptionSelected = { key ->
            onSectionSelected(MainSection.valueOf(key))
        }
    )
}
