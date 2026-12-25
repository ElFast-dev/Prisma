package com.jcw.prisma

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.jcw.prisma.data.local.entity.CatalogItemEntity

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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 28.dp)
    ) {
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
    onSearchSubmit: (String) -> Unit,
    submittedSearchQuery: String?,
    searchResults: List<CatalogItemEntity>,
    isSearching: Boolean,
    searchErrorMessage: String?,
    selectedMediaType: LibraryMediaType,
    selectedStatus: LibraryStatus,
    items: List<CatalogItemEntity>,
    onMediaTypeSelected: (LibraryMediaType) -> Unit,
    onStatusSelected: (LibraryStatus) -> Unit,
    onOpenSettings: () -> Unit
) {
    Box(Modifier.fillMaxSize().safeDrawingPadding()) {
        Column(Modifier.fillMaxSize()) {
            PrismaSearchToolbar(
                query = query,
                onQueryChange = onQueryChange,
                onSearchSubmit = onSearchSubmit,
                showFilters = true,
                onOpenSettings = onOpenSettings
            )

            if (submittedSearchQuery != null) {
                SearchResultsContent(
                    results = searchResults,
                    isLoading = isSearching,
                    errorMessage = searchErrorMessage,
                    bottomContentPadding = 24.dp,
                    modifier = Modifier.weight(1f)
                )
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    LibraryStatusSelector(
                        selected = selectedStatus,
                        onSelected = onStatusSelected
                    )
                }

                LibraryItemsGrid(
                    items = items,
                    emptyMessageResource = emptyMessageFor(selectedMediaType, selectedStatus),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        if (submittedSearchQuery == null) {
            LibraryMediaTypePill(
                selected = selectedMediaType,
                onSelected = onMediaTypeSelected,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
            )
        }
    }
}

@Composable
private fun LibraryMediaTypePill(
    selected: LibraryMediaType,
    onSelected: (LibraryMediaType) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        PrismaSelectionPill(
            options = LibraryMediaType.entries.map { mediaType ->
                PrismaSelectionPillOption(
                    key = mediaType.name,
                    labelResource = mediaType.labelResource
                )
            },
            selectedKey = selected.name,
            onOptionSelected = { key ->
                onSelected(LibraryMediaType.valueOf(key))
            }
        )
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
private fun LibraryItemsGrid(
    items: List<CatalogItemEntity>,
    emptyMessageResource: Int,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 112.dp),
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 20.dp, top = 16.dp, end = 20.dp, bottom = 96.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (items.isEmpty()) {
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
        } else {
            items(items = items, key = { it.catalogItemId }) { item ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.72f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = item.title,
                                modifier = Modifier.padding(8.dp),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                                maxLines = 4
                            )
                        }
                        Text(
                            text = item.title,
                            modifier = Modifier.padding(top = 8.dp, start = 2.dp, end = 2.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2
                        )
                    }
                }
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
