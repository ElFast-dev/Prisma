package dev.elfast.prisma.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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

@Composable
fun HomeScreen(
    onFiltersClick: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    var query by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(PaddingValues(horizontal = 20.dp, vertical = 18.dp)),
        verticalArrangement = Arrangement.spacedBy(22.dp),
    ) {
        SearchHeader(
            query = query,
            onQueryChange = { query = it },
            onFiltersClick = onFiltersClick,
            onSettingsClick = onSettingsClick,
        )

        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(
                text = "Tu universo cinematográfico",
                color = PrismaColors.primaryText,
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Todo lo que has visto, lo que quieres ver y lo que todavía te espera.",
                color = PrismaColors.secondaryText,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            )
        }

        HomeSection(
            title = "Espectro para ti",
            description = "Cuando conozca tus valoraciones, Espectro empezará a descubrir patrones y sugerirte títulos afines.",
        )

        HomeSection(
            title = "Tu próxima película",
            description = "Aquí aparecerán sugerencias de tu lista Pendiente, priorizadas según tus preferencias.",
        )

        HomeSection(
            title = "Tu actividad reciente",
            description = "Tus últimos visionados, valoraciones y cambios en la biblioteca aparecerán aquí.",
        )

        HomeSection(
            title = "Tu perfil cinematográfico",
            description = "Un resumen evolutivo de tus géneros, temas, creadores y estilos favoritos.",
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun HomeSection(
    title: String,
    description: String,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = title,
            color = PrismaColors.primaryText,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = PrismaColors.surface),
        ) {
            Text(
                text = description,
                modifier = Modifier.padding(18.dp),
                color = PrismaColors.secondaryText,
                fontSize = 14.sp,
                lineHeight = 21.sp,
            )
        }
    }
}
