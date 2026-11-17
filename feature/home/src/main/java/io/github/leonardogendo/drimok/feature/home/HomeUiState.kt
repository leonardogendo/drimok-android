
package io.github.leonardogendo.drimok.feature.home

data class HomeUiState(
    val isLoading: Boolean = false,

    // Daily overview
    val greeting: String = "",
    val dateLabel: String = "",
    val completedActivities: Int = 0,
    val missedActivities: Int = 0,
    val plannedActivities: Int = 0,

    // Next scheduled activity
    val nextActivity: NextActivityUiModel? = null,

    // Goals currently displayed on Home
    val activeGoals: List<ActiveGoalUiModel> = emptyList(),
)

/**
 * Presentation model for the next scheduled activity.
 */
data class NextActivityUiModel(
    val time: String,
    val title: String,
    val description: String,
    val status: ActivityStatus = ActivityStatus.PLANNED,
)

/**
 * Presentation model for an active goal.
 */
data class ActiveGoalUiModel(
    val id: String,
    val title: String,
    val plannedActivities: Int,
    val targetDate: String,
)

/**
 * Status displayed on the next activity card.
 */
enum class ActivityStatus {
    PLANNED,
    COMPLETED,
    MISSED,
}
