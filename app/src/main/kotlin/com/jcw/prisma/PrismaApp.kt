package com.jcw.prisma

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

private enum class MainSection(val labelResource: Int, val testTag: String) {
    PERSONAL(R.string.navigation_personal, "main_navigation_personal"),
    HOME(R.string.navigation_home, "main_navigation_home"),
    SEARCH(R.string.navigation_search, "main_navigation_search")
}

/**
 * Contenedor de los tres destinos principales aprobados.
 *
 * Cada destino conserva por ahora únicamente un título vacío; no se adelantan
 * las funciones de biblioteca, catálogo o búsqueda pendientes de aprobación.
 */
@Composable
internal fun PrismaApp() {
    var selectedSection by rememberSaveable {
        mutableStateOf(MainSection.HOME)
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
            ) {
                Text(
                    text = stringResource(selectedSection.labelResource),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .testTag("main_section_title"),
                    style = MaterialTheme.typography.headlineMedium
                )

                MainNavigationPill(
                    selectedSection = selectedSection,
                    onSectionSelected = { selectedSection = it },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                )
            }
        }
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
        color = MaterialTheme.colorScheme.surface,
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
                    MaterialTheme.colorScheme.secondaryContainer
                } else {
                    Color.Transparent
                }
                val contentColor = if (isSelected) {
                    MaterialTheme.colorScheme.onSecondaryContainer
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
                        .padding(horizontal = 16.dp)
                        .testTag(section.testTag),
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
