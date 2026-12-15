package io.github.leonardogendo.drimok.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Adjust
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

/**
 * Application navigation route contract.
 */
sealed interface AppRoute

// Primary destinations

@Serializable
data object HomeDestination : AppRoute

@Serializable
data object AgendaDestination : AppRoute

@Serializable
data object GoalsDestination : AppRoute

@Serializable
data object HistoryDestination : AppRoute

// Feature destinations

@Serializable
data object AddActivityDestination : AppRoute

@Serializable
data object AddGoalDestination : AppRoute


/**
 * Bottom navigation presentation metadata.
 */
enum class AppDestination(
    val route: AppRoute,
    val label: String,
    val icon: ImageVector,
) {
    HOME(
        route = HomeDestination,
        label = "Home",
        icon = Icons.Outlined.Home,
    ),

    AGENDA(
        route = AgendaDestination,
        label = "Agenda",
        icon = Icons.Outlined.CalendarMonth,
    ),

    GOALS(
        route = GoalsDestination,
        label = "Goals",
        icon = Icons.Outlined.Adjust,
    ),

    HISTORY(
        route = HistoryDestination,
        label = "History",
        icon = Icons.Outlined.History,
    ),
}