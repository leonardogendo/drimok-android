package io.github.leonardogendo.drimok.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Adjust
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    HOME(
        route = "home",
        label = "Home",
        icon = Icons.Outlined.Home,
    ),

    AGENDA(
        route = "agenda",
        label = "Agenda",
        icon = Icons.Outlined.CalendarMonth,
    ),

    GOALS(
        route = "goals",
        label = "Goals",
        icon = Icons.Outlined.Adjust,
    ),

    HISTORY(
        route = "history",
        label = "History",
        icon = Icons.Outlined.History,
    ),
}
