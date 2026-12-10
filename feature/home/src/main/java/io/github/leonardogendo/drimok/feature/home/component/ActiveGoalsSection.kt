package io.github.leonardogendo.drimok.feature.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokGreen
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokTextPrimary
import io.github.leonardogendo.drimok.feature.home.ActiveGoalUiModel

@Composable
fun ActiveGoalsSection(
    goals: List<ActiveGoalUiModel>,
    onSeeAll: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Active goals",
                color = DrimokTextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
            )

            TextButton(
                onClick = onSeeAll,
            ) {
                Text(
                    text = "See all",
                    color = DrimokGreen,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            goals.take(2).forEach { goal ->
                ActiveGoalCard(
                    goal = goal,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}
