package io.github.leonardogendo.drimok.navigation.component

import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokGreen
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokTextSecondary
import io.github.leonardogendo.drimok.navigation.AgendaDestination
import io.github.leonardogendo.drimok.navigation.AppDestination
import io.github.leonardogendo.drimok.navigation.GoalsDestination
import io.github.leonardogendo.drimok.navigation.HistoryDestination
import io.github.leonardogendo.drimok.navigation.HomeDestination

private val SelectedIndicator = Color(0xFFDDEFE9)

@Composable
fun AppBottomBar(
    currentDestination: NavDestination?,
    onDestinationSelected: (AppDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(
        modifier = modifier.height(88.dp),
        containerColor = Color.White,
        contentColor = DrimokTextSecondary,
        tonalElevation = 0.dp,
    ) {
        AppDestination.entries.forEach { destination ->

            val selected = when (destination) {
                AppDestination.HOME ->
                    currentDestination?.hasRoute<HomeDestination>() == true

                AppDestination.AGENDA ->
                    currentDestination?.hasRoute<AgendaDestination>() == true

                AppDestination.GOALS ->
                    currentDestination?.hasRoute<GoalsDestination>() == true

                AppDestination.HISTORY ->
                    currentDestination?.hasRoute<HistoryDestination>() == true
            }

            NavigationBarItem(
                selected = selected,
                onClick = {
                    onDestinationSelected(destination)
                },
                icon = {
                    Icon(
                        imageVector = destination.icon,
                        contentDescription = destination.label,
                    )
                },
                label = {
                    Text(destination.label)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = DrimokGreen,
                    selectedTextColor = Color(0xFF192320),
                    indicatorColor = SelectedIndicator,
                    unselectedIconColor = DrimokTextSecondary,
                    unselectedTextColor = DrimokTextSecondary,
                ),
            )
        }
    }
}
