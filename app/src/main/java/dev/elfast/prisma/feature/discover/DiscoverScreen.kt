package dev.elfast.prisma.feature.discover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.ui.components.SearchHeader
import dev.elfast.prisma.ui.theme.PrismaColors

private enum class DiscoverMediaType {
    MOVIES,
    SERIES,
}

@Composable
fun DiscoverScreen(
    onFiltersClick: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    var query by rememberSaveable { mutableStateOf("") }
    var mediaType by rememberSaveable { mutableStateOf(DiscoverMediaType.MOVIES) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(PaddingValues(horizontal = 18.dp, vertical = 18.dp)),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        SearchHeader(
            query = query,
            onQueryChange = { query = it },
            onFiltersClick = onFiltersClick,
            onSettingsClick = onSettingsClick,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = mediaType == DiscoverMediaType.MOVIES,
                onClick = { mediaType = DiscoverMediaType.MOVIES },
                label = { Text("Películas") },
            )
            FilterChip(
                selected = mediaType == DiscoverMediaType.SERIES,
                onClick = { mediaType = DiscoverMediaType.SERIES },
                label = { Text("Series") },
            )
        }

        Text(
            text = if (mediaType == DiscoverMediaType.MOVIES) "Descubre películas" else "Descubre series",
            color = PrismaColors.primaryText,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
        )

        Text(
            text = "El catálogo visual de Prisma aparecerá aquí. La cuadrícula dará prioridad absoluta a las carátulas, sin títulos ni descripciones debajo.",
            color = PrismaColors.secondaryText,
            fontSize = 14.sp,
            lineHeight = 21.sp,
        )

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "La exploración se activará al integrar TMDB y configurar tu credencial personal en Ajustes.",
            color = PrismaColors.mutedText,
            fontSize = 13.sp,
            lineHeight = 19.sp,
        )
    }
}
