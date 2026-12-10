package io.github.leonardogendo.drimok.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokGreen
import io.github.leonardogendo.drimok.navigation.component.AppBottomBar
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier

@Composable
fun AppShell(
    onAddActivity: () -> Unit,
) {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentRoute = currentRoute,
                onDestinationSelected = { destination ->

                    navController.navigate(destination.route) {
                        popUpTo(
                            navController.graph.findStartDestination().id,
                        ) {
                            saveState = true
                        }

                        launchSingleTop = true
                        restoreState = true
                    }
                },
            )
        },

        floatingActionButton = {
            if (currentRoute == AppDestination.HOME.route) {
                ExtendedFloatingActionButton(
                    onClick = onAddActivity,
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
        },
    ) { innerPadding ->

        AppNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding),
        )
    }
}
