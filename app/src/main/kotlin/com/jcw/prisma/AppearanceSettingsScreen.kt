package com.jcw.prisma

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
internal fun SettingsHomeScreen(
    onOpenAppearance: () -> Unit,
    onOpenTmdb: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        SettingsHeader(
            titleResource = R.string.settings_title,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            SettingsNavigationRow(
                titleResource = R.string.settings_appearance,
                onClick = onOpenAppearance
            )
            SettingsNavigationRow(
                titleResource = R.string.settings_tmdb,
                descriptionResource = R.string.settings_tmdb_description,
                onClick = onOpenTmdb
            )
        }
    }
}

@Composable
private fun SettingsNavigationRow(
    titleResource: Int,
    descriptionResource: Int? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .clickable(onClick = onClick, role = Role.Button)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = stringResource(titleResource),
                style = MaterialTheme.typography.titleMedium
            )
            if (descriptionResource != null) {
                Text(
                    text = stringResource(descriptionResource),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Icon(
            painter = painterResource(R.drawable.ic_arrow_back),
            contentDescription = null,
            modifier = Modifier.rotate(180f)
        )
    }
}

@Composable
internal fun AppearanceSettingsScreen(
    selectedMode: AppearanceMode,
    onModeSelected: (AppearanceMode) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        SettingsHeader(
            titleResource = R.string.settings_appearance,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Column(
                modifier = Modifier.selectableGroup(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                AppearanceOption(
                    mode = AppearanceMode.AUTOMATIC,
                    selectedMode = selectedMode,
                    labelResource = R.string.appearance_automatic,
                    descriptionResource = R.string.appearance_automatic_description,
                    onModeSelected = onModeSelected
                )
                AppearanceOption(
                    mode = AppearanceMode.OBSIDIAN,
                    selectedMode = selectedMode,
                    labelResource = R.string.appearance_obsidian,
                    descriptionResource = R.string.appearance_obsidian_description,
                    onModeSelected = onModeSelected
                )
                AppearanceOption(
                    mode = AppearanceMode.QUARTZ,
                    selectedMode = selectedMode,
                    labelResource = R.string.appearance_quartz,
                    descriptionResource = R.string.appearance_quartz_description,
                    onModeSelected = onModeSelected
                )
            }
        }
    }
}

@Composable
internal fun SettingsHeader(
    titleResource: Int,
    onBack: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back),
                contentDescription = stringResource(R.string.settings_back)
            )
        }
        Text(
            text = stringResource(titleResource),
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Composable
private fun AppearanceOption(
    mode: AppearanceMode,
    selectedMode: AppearanceMode,
    labelResource: Int,
    descriptionResource: Int,
    onModeSelected: (AppearanceMode) -> Unit
) {
    val selected = mode == selectedMode

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .selectable(
                selected = selected,
                onClick = { onModeSelected(mode) },
                role = Role.RadioButton
            )
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = stringResource(labelResource),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = stringResource(descriptionResource),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        RadioButton(
            selected = selected,
            onClick = null
        )
    }
}
