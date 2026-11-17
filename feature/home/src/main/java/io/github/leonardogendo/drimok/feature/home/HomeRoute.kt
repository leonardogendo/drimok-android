package io.github.leonardogendo.drimok.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeRoute(
    viewModel: HomeViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onActivityDone = viewModel::onActivityDone,
        onActivityMissed = viewModel::onActivityMissed,
        onActivityReschedule = viewModel::onActivityReschedule,
        onSeeAllGoals = viewModel::onSeeAllGoals,
    )
}