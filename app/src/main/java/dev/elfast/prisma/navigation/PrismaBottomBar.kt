package dev.elfast.prisma.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import dev.elfast.prisma.ui.theme.PrismaColors

@Composable
fun PrismaBottomBar(navController: NavHostController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(bottom = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            color = PrismaColors.navigationPill,
            shape = RoundedCornerShape(32.dp),
            shadowElevation = 10.dp,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                NavigationPillItem(
                    destination = PrismaDestination.PERSONAL,
                    selected = currentRoute == PrismaDestination.PERSONAL.route ||
                        currentRoute == PrismaDestination.LIBRARY.route,
                    onClick = { navigateTo(navController, PrismaDestination.PERSONAL) },
                )

                HomeNavigationButton(
                    selected = currentRoute == PrismaDestination.HOME.route,
                    onClick = { navigateTo(navController, PrismaDestination.HOME) },
                )

                NavigationPillItem(
                    destination = PrismaDestination.DISCOVER,
                    selected = currentRoute == PrismaDestination.DISCOVER.route,
                    onClick = { navigateTo(navController, PrismaDestination.DISCOVER) },
                )
            }
        }
    }
}

@Composable
private fun NavigationPillItem(
    destination: PrismaDestination,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .semantics { contentDescription = destination.label }
            .padding(horizontal = 9.dp, vertical = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Icon(
            imageVector = destination.icon,
            contentDescription = null,
            tint = if (selected) PrismaColors.accent else PrismaColors.mutedText,
            modifier = Modifier.size(21.dp),
        )
        Text(
            text = destination.label,
            color = if (selected) PrismaColors.primaryText else PrismaColors.mutedText,
            fontSize = 10.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        )
    }
}

@Composable
private fun HomeNavigationButton(
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .semantics { contentDescription = PrismaDestination.HOME.label },
        shape = CircleShape,
        color = if (selected) PrismaColors.accent else Color(0xFF343B46),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = PrismaDestination.HOME.icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(23.dp),
            )
        }
    }
}

private fun navigateTo(
    navController: NavHostController,
    destination: PrismaDestination,
) {
    navController.navigate(destination.route) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
