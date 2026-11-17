package io.github.leonardogendo.drimok.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import io.github.leonardogendo.drimok.feature.agenda.AgendaScreen
import io.github.leonardogendo.drimok.feature.goals.GoalsScreen
import io.github.leonardogendo.drimok.feature.history.HistoryScreen
import io.github.leonardogendo.drimok.feature.home.HomeRoute

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = AppDestination.HOME.route,
        modifier = modifier,
    ) {
        composable(AppDestination.HOME.route) {
            HomeRoute()
        }

        composable(AppDestination.AGENDA.route) {
            AgendaScreen()
        }

        composable(AppDestination.GOALS.route) {
            GoalsScreen()
        }

        composable(AppDestination.HISTORY.route) {
            HistoryScreen()
        }
    }
}
