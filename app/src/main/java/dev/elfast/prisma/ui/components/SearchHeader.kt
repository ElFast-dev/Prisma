package dev.elfast.prisma.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.elfast.prisma.ui.theme.PrismaColors

@Composable
fun SearchHeader(
    query: String,
    onQueryChange: (String) -> Unit,
    onFiltersClick: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.weight(1f),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            placeholder = { Text("Buscar películas o series", color = PrismaColors.mutedText) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = null,
                    tint = PrismaColors.mutedText,
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = PrismaColors.primaryText,
                unfocusedTextColor = PrismaColors.primaryText,
                focusedContainerColor = PrismaColors.surface,
                unfocusedContainerColor = PrismaColors.surface,
                focusedBorderColor = PrismaColors.accent,
                unfocusedBorderColor = Color.Transparent,
                cursorColor = PrismaColors.accent,
            ),
        )

        IconButton(onClick = onFiltersClick, modifier = Modifier.size(44.dp)) {
            Icon(
                imageVector = Icons.Outlined.Tune,
                contentDescription = "Filtros",
                tint = PrismaColors.secondaryText,
            )
        }

        IconButton(onClick = onSettingsClick, modifier = Modifier.size(44.dp)) {
            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = "Ajustes",
                tint = PrismaColors.secondaryText,
            )
        }
    }
}
