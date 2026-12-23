package com.jcw.prisma

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
    SEARCH(R.string.navigation_search)
}

/**
 * Contenedor de la navegación principal y de sus pantallas secundarias.
 *
 * Ajustes se abre desde Buscar y Biblioteca desde Personal. Las pantallas
 * secundarias ocultan la píldora principal y conservan el destino de origen.
 */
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
                        onOpenAppearance = {
                            settingsPage = SettingsPage.APPEARANCE
                        },
                        onBack = { showingSettings = false }
                    )

                    SettingsPage.APPEARANCE -> AppearanceSettingsScreen(
                        selectedMode = appearanceMode,
                        onModeSelected = { mode ->
                            coroutineScope.launch {
                                context.saveAppearanceMode(mode)
                            }
                        },
                        onBack = { settingsPage = SettingsPage.HOME }
                    )
                }

                showingLibrary -> LibraryScreen(
                    selectedMediaType = LibraryMediaType.valueOf(selectedLibraryMedia),
                    selectedStatus = LibraryStatus.valueOf(selectedLibraryStatus),
                    onMediaTypeSelected = { selectedLibraryMedia = it.name },
                    onStatusSelected = { selectedLibraryStatus = it.name },
                    onBack = { showingLibrary = false }
                )

                else -> MainContent(
                    selectedSection = selectedSection,
                    onSectionSelected = { selectedSection = it },
                    onOpenSettings = {
                        settingsPage = SettingsPage.HOME
                        showingSettings = true
                    },
                    onOpenLibrary = {
                        showingLibrary = true
                    }
                )
            }
        }
    }
}

@Composable
private fun MainContent(
    selectedSection: MainSection,
    onSectionSelected: (MainSection) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenLibrary: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        if (selectedSection == MainSection.PERSONAL) {
            PersonalHomeScreen(onOpenLibrary = onOpenLibrary)
        } else {
            Text(
                text = stringResource(selectedSection.labelResource),
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.headlineMedium
            )
        }

        if (selectedSection == MainSection.SEARCH) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .align(Alignment.TopCenter)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onOpenSettings) {
                    Icon(
                        painter = painterResource(R.drawable.ic_settings),
                        contentDescription = stringResource(R.string.open_settings)
                    )
                }
            }
        }

        MainNavigationPill(
            selectedSection = selectedSection,
            onSectionSelected = onSectionSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
private fun MainNavigationPill(
    selectedSection: MainSection,
    onSectionSelected: (MainSection) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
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
                val isSelected = section == selectedSection
                val backgroundColor = if (isSelected) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    Color.Transparent
                }
                val contentColor = if (isSelected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                }

                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(backgroundColor)
                        .selectable(
                            selected = isSelected,
                            onClick = { onSectionSelected(section) },
                            role = Role.Tab
                        )
                        .heightIn(min = 48.dp)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(section.labelResource),
                        color = contentColor,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
