package com.jcw.prisma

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch

private enum class SettingsPage {
    HOME,
    APPEARANCE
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
                SettingsPage.APPEARANCE -> settingsPage = SettingsPage.HOME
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
                        onBack = { showingSettings = false }
                    )
                    SettingsPage.APPEARANCE -> AppearanceSettingsScreen(
                        selectedMode = appearanceMode,
                        onModeSelected = { mode ->
                            coroutineScope.launch { context.saveAppearanceMode(mode) }
                        },
                        onBack = { settingsPage = SettingsPage.HOME }
                    )
                }

                showingLibrary -> LibraryScreen(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    selectedMediaType = LibraryMediaType.valueOf(selectedLibraryMedia),
                    selectedStatus = LibraryStatus.valueOf(selectedLibraryStatus),
                    onMediaTypeSelected = { selectedLibraryMedia = it.name },
                    onStatusSelected = { selectedLibraryStatus = it.name },
                    onOpenSettings = {
                        settingsPage = SettingsPage.HOME
                        showingSettings = true
                    },
                    onBack = { showingLibrary = false }
                )

                else -> MainContent(
                    selectedSection = selectedSection,
                    onSectionSelected = { selectedSection = it },
                    searchQuery = searchQuery,
                    onSearchQueryChange = { searchQuery = it },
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
                    MainSection.HOME -> MainSectionPlaceholder(R.string.navigation_home)
                    MainSection.DISCOVER -> MainSectionPlaceholder(R.string.navigation_search)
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
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainer,
        shadowElevation = 6.dp,
        tonalElevation = 3.dp
    ) {
        Row(
            modifier = Modifier
                .selectableGroup()
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MainSection.entries.forEach { section ->
                val selected = section == selectedSection
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .selectable(
                            selected = selected,
                            onClick = { onSectionSelected(section) },
                            role = Role.Tab
                        )
                        .heightIn(min = 48.dp)
                        .background(
                            if (selected) MaterialTheme.colorScheme.primaryContainer
                            else Color.Transparent,
                            CircleShape
                        )
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(section.labelResource),
                        color = if (selected) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        },
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
