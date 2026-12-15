package io.github.leonardogendo.drimok.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import io.github.leonardogendo.drimok.feature.agenda.AgendaScreen
import io.github.leonardogendo.drimok.feature.goals.GoalsRoute
import io.github.leonardogendo.drimok.feature.history.HistoryScreen
import io.github.leonardogendo.drimok.feature.home.HomeRoute

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination,
        modifier = modifier,
    ) {
        // Primary destinations

        composable<HomeDestination> {
            HomeRoute()
        }

        composable<AgendaDestination> {
            AgendaScreen()
        }

        composable<GoalsDestination> {
            GoalsRoute()
        }

        composable<HistoryDestination> {
            HistoryScreen()
        }

        // Feature destinations

        composable<AddActivityDestination> {
            Text("Add activity")
        }

        composable<AddGoalDestination> {
            Text("New goal")
        }
    }
}
