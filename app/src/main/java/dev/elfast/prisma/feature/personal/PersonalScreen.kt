package dev.elfast.prisma.feature.personal

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.ui.theme.PrismaColors

private data class PersonalArea(
    val title: String,
    val description: String,
    val icon: ImageVector,
)

private val personalAreas = listOf(
    PersonalArea("Biblioteca", "Gestiona tus películas y series sin conexión", Icons.Outlined.Movie),
    PersonalArea("Calendario", "Tu historial de visionados por fecha", Icons.Outlined.CalendarMonth),
    PersonalArea("Listas", "Colecciones y selecciones personales", Icons.Outlined.List),
    PersonalArea("Perfil cinematográfico", "Los patrones que definen tus gustos", Icons.Outlined.Person),
    PersonalArea("Estadísticas", "Tu actividad y evolución", Icons.Outlined.Insights),
    PersonalArea("Colecciones", "Tus agrupaciones cinematográficas", Icons.Outlined.Bookmarks),
)

@Composable
fun PersonalScreen(
    onAreaClick: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(
                text = "Personal",
                color = PrismaColors.primaryText,
                fontSize = 27.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Tu espacio, tu historial y tu identidad cinematográfica.",
                color = PrismaColors.secondaryText,
                fontSize = 14.sp,
            )
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(personalAreas, key = { it.title }) { area ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onAreaClick(area.title) },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = PrismaColors.surface),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 17.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Icon(
                            imageVector = area.icon,
                            contentDescription = null,
                            tint = PrismaColors.accent,
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            Text(
                                text = area.title,
                                color = PrismaColors.primaryText,
                                fontWeight = FontWeight.Medium,
                                fontSize = 15.sp,
                            )
                            Text(
                                text = area.description,
                                color = PrismaColors.secondaryText,
                                fontSize = 12.sp,
                                lineHeight = 17.sp,
                            )
                        }
                        Icon(
                            imageVector = Icons.Outlined.ChevronRight,
                            contentDescription = null,
                            tint = PrismaColors.mutedText,
                        )
                    }
                }
            }
        }
    }
}
