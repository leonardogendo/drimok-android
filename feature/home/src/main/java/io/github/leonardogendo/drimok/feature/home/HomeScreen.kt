package io.github.leonardogendo.drimok.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokBackground
import io.github.leonardogendo.drimok.feature.home.component.ActiveGoalsSection
import io.github.leonardogendo.drimok.feature.home.component.DailyOverview
import io.github.leonardogendo.drimok.feature.home.component.NextActivityCard

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onActivityDone: () -> Unit,
    onActivityMissed: () -> Unit,
    onActivityReschedule: () -> Unit,
    onSeeAllGoals: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DrimokBackground)
            .verticalScroll(rememberScrollState()),
    ) {
        // Daily overview header.
        DailyOverview(
            uiState = uiState,
        )

        // Main Home content.
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Spacer(modifier = Modifier.height(0.dp))

            // Next scheduled activity.
            uiState.nextActivity?.let { activity ->
                NextActivityCard(
                    activity = activity,
                    onDone = onActivityDone,
                    onMissed = onActivityMissed,
                    onReschedule = onActivityReschedule,
                )
            }

            // Preview of active goals.
            if (uiState.activeGoals.isNotEmpty()) {
                ActiveGoalsSection(
                    goals = uiState.activeGoals,
                    onSeeAll = onSeeAllGoals,
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
