package io.github.leonardogendo.drimok.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokTheme

/**
 * Sample data used exclusively for Home screen previews.
 */
private object HomePreviewData {

    val default = HomeUiState(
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
    )

    val empty = HomeUiState(
        greeting = "Good morning",
        dateLabel = "Monday, November 9",
    )

    val completed = default.copy(
        completedActivities = 4,
        missedActivities = 0,
        plannedActivities = 0,
        nextActivity = default.nextActivity?.copy(
            status = ActivityStatus.COMPLETED,
        ),
    )
}

/**
 * Default Home screen preview.
 */
@Preview(
    name = "Home - Default",
    showBackground = true,
    widthDp = 393,
    heightDp = 852,
)
@Composable
private fun HomeScreenDefaultPreview() {

    DrimokTheme {
        HomeScreen(
            uiState = HomePreviewData.default,
            onActivityDone = {},
            onActivityMissed = {},
            onActivityReschedule = {},
            onSeeAllGoals = {},
        )
    }
}

/**
 * Empty Home screen preview.
 */
@Preview(
    name = "Home - Empty",
    showBackground = true,
    widthDp = 393,
    heightDp = 852,
)
@Composable
private fun HomeScreenEmptyPreview() {

    DrimokTheme {
        HomeScreen(
            uiState = HomePreviewData.empty,
            onActivityDone = {},
            onActivityMissed = {},
            onActivityReschedule = {},
            onSeeAllGoals = {},
        )
    }
}

/**
 * Completed activity state preview.
 */
@Preview(
    name = "Home - Completed",
    showBackground = true,
    widthDp = 393,
    heightDp = 852,
)
@Composable
private fun HomeScreenCompletedPreview() {

    DrimokTheme {
        HomeScreen(
            uiState = HomePreviewData.completed,
            onActivityDone = {},
            onActivityMissed = {},
            onActivityReschedule = {},
            onSeeAllGoals = {},
        )
    }
}