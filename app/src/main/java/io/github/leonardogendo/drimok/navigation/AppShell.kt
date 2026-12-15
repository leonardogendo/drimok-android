package io.github.leonardogendo.drimok.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokGreen
import io.github.leonardogendo.drimok.navigation.component.AppBottomBar

@Composable
fun AppShell() {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentDestination = currentDestination,
                onDestinationSelected = { destination ->

                    when (destination) {
                        AppDestination.HOME -> {
                            navController.navigate(HomeDestination) {
                                popUpTo(
                                    navController.graph.findStartDestination().id,
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        }

                        AppDestination.AGENDA -> {
                            navController.navigate(AgendaDestination) {
                                popUpTo(
                                    navController.graph.findStartDestination().id,
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        }

                        AppDestination.GOALS -> {
                            navController.navigate(GoalsDestination) {
                                popUpTo(
                                    navController.graph.findStartDestination().id,
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        }

                        AppDestination.HISTORY -> {
                            navController.navigate(HistoryDestination) {
                                popUpTo(
                                    navController.graph.findStartDestination().id,
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                },
            )
        },

        floatingActionButton = {
            when {
                currentDestination?.hasRoute<HomeDestination>() == true ||
                        currentDestination?.hasRoute<AgendaDestination>() == true -> {

                    ExtendedFloatingActionButton(
                        onClick = {
                            navController.navigate(AddActivityDestination)
                        },
                        containerColor = DrimokGreen,
                        contentColor = Color.White,
                        elevation = FloatingActionButtonDefaults.elevation(
                            defaultElevation = 6.dp,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Add,
                            contentDescription = null,
                        )

                        Text("Add activity")
                    }
                }

                currentDestination?.hasRoute<GoalsDestination>() == true -> {

                    ExtendedFloatingActionButton(
                        onClick = {
                            navController.navigate(AddGoalDestination)
                        },
                        containerColor = DrimokGreen,
                        contentColor = Color.White,
                        elevation = FloatingActionButtonDefaults.elevation(
                            defaultElevation = 6.dp,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Add,
                            contentDescription = null,
                        )

                        Text("New goal")
                    }
                }

                else -> Unit
            }
        },
    ) { innerPadding ->

        AppNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding),
        )
    }
}
