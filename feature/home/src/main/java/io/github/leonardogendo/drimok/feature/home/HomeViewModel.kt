package io.github.leonardogendo.drimok.feature.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        HomeUiState(
            greeting = "Good morning",
            dateLabel = "Monday, November 9",
            completedActivities = 1,
            missedActivities = 1,
            plannedActivities = 2,
            nextActivity = NextActivityUiModel(
                time = "10:30 AM",
                title = "Draft chapter 3",
                description = "Work on the literature review",
                status = ActivityStatus.PLANNED,
            ),
            activeGoals = listOf(
                ActiveGoalUiModel(
                    id = "goal-1",
                    title = "Complete thesis",
                    plannedActivities = 12,
                    targetDate = "Dec 15",
                ),
                ActiveGoalUiModel(
                    id = "goal-2",
                    title = "Learn Kotlin",
                    plannedActivities = 8,
                    targetDate = "Jan 20",
                ),
            ),
        ),
    )

    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun onActivityDone() {
        _uiState.update { currentState ->
            val activity = currentState.nextActivity
                ?: return@update currentState

            currentState.copy(
                completedActivities = currentState.completedActivities + 1,
                plannedActivities = (currentState.plannedActivities - 1)
                    .coerceAtLeast(0),
                nextActivity = activity.copy(
                    status = ActivityStatus.COMPLETED,
                ),
            )
        }
    }

    fun onActivityMissed() {
        _uiState.update { currentState ->
            val activity = currentState.nextActivity
                ?: return@update currentState

            currentState.copy(
                missedActivities = currentState.missedActivities + 1,
                plannedActivities = (currentState.plannedActivities - 1)
                    .coerceAtLeast(0),
                nextActivity = activity.copy(
                    status = ActivityStatus.MISSED,
                ),
            )
        }
    }

    fun onActivityReschedule() {
        // Rescheduling workflow will be implemented later.
    }

    fun onSeeAllGoals() {
        // App-level navigation will be connected later.
    }
}
