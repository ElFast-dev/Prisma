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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

internal enum class LibraryMediaType(val labelResource: Int) {
    MOVIES(R.string.library_movies),
    SERIES(R.string.library_series)
}

internal enum class LibraryStatus(val labelResource: Int) {
    SEEN(R.string.library_seen),
    PENDING(R.string.library_pending)
}

private data class LibraryOption(
    val value: String,
    val labelResource: Int
)

@Composable
internal fun PersonalHomeScreen(onOpenLibrary: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = stringResource(R.string.navigation_personal),
            modifier = Modifier.padding(
                start = 24.dp,
                top = 28.dp,
                end = 24.dp,
                bottom = 20.dp
            ),
            style = MaterialTheme.typography.headlineMedium
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .clickable(
                    onClick = onOpenLibrary,
                    role = Role.Button
                )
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
                modifier = Modifier
                    .padding(start = 12.dp)
                    .rotate(180f),
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
internal fun LibraryScreen(
    selectedMediaType: LibraryMediaType,
    selectedStatus: LibraryStatus,
    onMediaTypeSelected: (LibraryMediaType) -> Unit,
    onStatusSelected: (LibraryStatus) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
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
                text = stringResource(R.string.library_title),
                style = MaterialTheme.typography.titleLarge
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LibrarySegmentedSelector(
                options = LibraryMediaType.entries.map {
                    LibraryOption(it.name, it.labelResource)
                },
                selectedValue = selectedMediaType.name,
                onSelected = { value ->
                    onMediaTypeSelected(LibraryMediaType.valueOf(value))
                }
            )

            LibrarySegmentedSelector(
                options = LibraryStatus.entries.map {
                    LibraryOption(it.name, it.labelResource)
                },
                selectedValue = selectedStatus.name,
                onSelected = { value ->
                    onStatusSelected(LibraryStatus.valueOf(value))
                }
            )
        }

        LibraryEmptyGrid(
            emptyMessageResource = emptyMessageFor(
                mediaType = selectedMediaType,
                status = selectedStatus
            )
        )
    }
}

@Composable
private fun LibrarySegmentedSelector(
    options: List<LibraryOption>,
    selectedValue: String,
    onSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .selectableGroup()
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        options.forEach { option ->
            val selected = option.value == selectedValue
            val backgroundColor = if (selected) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                androidx.compose.ui.graphics.Color.Transparent
            }
            val contentColor = if (selected) {
                MaterialTheme.colorScheme.onPrimaryContainer
            } else {
                MaterialTheme.colorScheme.onSurface
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .background(backgroundColor)
                    .selectable(
                        selected = selected,
                        onClick = { onSelected(option.value) },
                        role = Role.Tab
                    )
                    .heightIn(min = 48.dp)
                    .padding(horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(option.labelResource),
                    color = contentColor,
                    style = MaterialTheme.typography.labelLarge,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun LibraryEmptyGrid(emptyMessageResource: Int) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 112.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 8.dp),
        contentPadding = PaddingValues(
            start = 20.dp,
            top = 16.dp,
            end = 20.dp,
            bottom = 24.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item(
            span = { GridItemSpan(maxLineSpan) }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 240.dp),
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
