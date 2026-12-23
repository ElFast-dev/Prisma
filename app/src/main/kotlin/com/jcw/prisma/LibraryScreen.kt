package com.jcw.prisma

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal enum class LibraryMediaType(val labelResource: Int) {
    MOVIES(R.string.library_movies),
    SERIES(R.string.library_series)
}

internal enum class LibraryStatus(val labelResource: Int) {
    SEEN(R.string.library_seen),
    PENDING(R.string.library_pending)
}

@Composable
internal fun PersonalHomeScreen(onOpenLibrary: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.navigation_personal),
            modifier = Modifier.padding(start = 24.dp, top = 28.dp, end = 24.dp, bottom = 20.dp),
            style = MaterialTheme.typography.headlineMedium
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .clickable(onClick = onOpenLibrary, role = Role.Button)
                .heightIn(min = 68.dp)
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.personal_library),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back),
                contentDescription = null,
                modifier = Modifier.padding(start = 12.dp).rotate(180f),
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
internal fun LibraryScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    selectedMediaType: LibraryMediaType,
    selectedStatus: LibraryStatus,
    onMediaTypeSelected: (LibraryMediaType) -> Unit,
    onStatusSelected: (LibraryStatus) -> Unit,
    onOpenSettings: () -> Unit,
    onBack: () -> Unit
) {
    Column(Modifier.fillMaxSize().safeDrawingPadding()) {
        PrismaSearchToolbar(
            query = query,
            onQueryChange = onQueryChange,
            showFilters = true,
            onOpenSettings = onOpenSettings,
            onBack = onBack
        )

        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            LibraryMediaTypePill(
                selected = selectedMediaType,
                onSelected = onMediaTypeSelected
            )
            LibraryStatusSelector(
                selected = selectedStatus,
                onSelected = onStatusSelected
            )
        }

        LibraryEmptyGrid(
            emptyMessageResource = emptyMessageFor(selectedMediaType, selectedStatus),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun LibraryMediaTypePill(
    selected: LibraryMediaType,
    onSelected: (LibraryMediaType) -> Unit
) {
    Row(
        modifier = Modifier
            .widthIn(max = 300.dp)
            .fillMaxWidth()
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .selectableGroup()
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LibraryMediaType.entries.forEach { mediaType ->
            val isSelected = selected == mediaType
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primaryContainer
                        else androidx.compose.ui.graphics.Color.Transparent
                    )
                    .selectable(
                        selected = isSelected,
                        onClick = { onSelected(mediaType) },
                        role = Role.Tab
                    )
                    .height(48.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(mediaType.labelResource),
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
private fun LibraryStatusSelector(
    selected: LibraryStatus,
    onSelected: (LibraryStatus) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LibraryStatus.entries.forEach { status ->
            val isSelected = selected == status
            Box(
                modifier = Modifier
                    .height(48.dp)
                    .selectable(
                        selected = isSelected,
                        onClick = { onSelected(status) },
                        role = Role.Tab
                    ),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (isSelected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Text(
                        text = stringResource(status.labelResource),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun LibraryEmptyGrid(
    emptyMessageResource: Int,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 112.dp),
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 20.dp, top = 16.dp, end = 20.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Box(
                modifier = Modifier.fillMaxWidth().heightIn(min = 240.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(emptyMessageResource),
                    modifier = Modifier.padding(horizontal = 20.dp),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

private fun emptyMessageFor(
    mediaType: LibraryMediaType,
    status: LibraryStatus
): Int = when (mediaType) {
    LibraryMediaType.MOVIES -> when (status) {
        LibraryStatus.SEEN -> R.string.library_empty_movies_seen
        LibraryStatus.PENDING -> R.string.library_empty_movies_pending
    }
    LibraryMediaType.SERIES -> when (status) {
        LibraryStatus.SEEN -> R.string.library_empty_series_seen
        LibraryStatus.PENDING -> R.string.library_empty_series_pending
    }
}
