package com.jcw.prisma

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.jcw.prisma.data.local.entity.CatalogItemEntity
import com.jcw.prisma.data.model.CatalogMediaType

/**
 * Lista vertical de resultados de catálogo.
 *
 * Muestra únicamente título y tipo de medio, los datos mínimos disponibles
 * y aprobados para identificar cada resultado. El orden de TMDB se conserva.
 */
@Composable
internal fun SearchResultsContent(
    results: List<CatalogItemEntity>,
    isLoading: Boolean,
    errorMessage: String?,
    bottomContentPadding: Dp,
    modifier: Modifier = Modifier
) {
    when {
        isLoading -> SearchStatusMessage(
            message = stringResource(R.string.search_loading),
            modifier = modifier
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }

        errorMessage != null -> SearchStatusMessage(
            message = errorMessage,
            modifier = modifier,
            color = MaterialTheme.colorScheme.error
        )

        results.isEmpty() -> SearchStatusMessage(
            message = stringResource(R.string.search_results_empty),
            modifier = modifier
        )

        else -> LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp,
                top = 8.dp,
                end = 20.dp,
                bottom = bottomContentPadding
            ),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            items(
                items = results,
                key = { it.catalogItemId },
                contentType = { it.mediaType.name }
            ) { item ->
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 2.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Medium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = stringResource(
                                    if (item.mediaType == CatalogMediaType.MOVIE) {
                                        R.string.search_result_movie
                                    } else {
                                        R.string.search_result_series
                                    }
                                ),
                                modifier = Modifier.padding(top = 4.dp),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            }
        }
    }
}

@Composable
private fun SearchStatusMessage(
    message: String,
    modifier: Modifier = Modifier,
    color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurfaceVariant,
    content: (@Composable () -> Unit)? = null
) {
    Box(
        modifier = modifier.fillMaxSize().padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            content?.invoke()
            Text(
                text = message,
                modifier = Modifier.padding(top = if (content == null) 0.dp else 16.dp),
                style = MaterialTheme.typography.bodyLarge,
                color = color
            )
        }
    }
}
