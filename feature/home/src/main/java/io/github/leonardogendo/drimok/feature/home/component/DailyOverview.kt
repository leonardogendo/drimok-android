package io.github.leonardogendo.drimok.feature.home.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokGreen
import io.github.leonardogendo.drimok.feature.home.HomeUiState

@Composable
fun DailyOverview(
    uiState: HomeUiState,
    modifier: Modifier = Modifier,
) {
    val totalActivities =
        uiState.completedActivities +
                uiState.missedActivities +
                uiState.plannedActivities

    val progress = if (totalActivities > 0) {
        (
                uiState.completedActivities.toFloat() /
                        totalActivities
                ).coerceIn(0f, 1f)
    } else {
        0f
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    bottomStart = 28.dp,
                    bottomEnd = 28.dp,
                ),
            )
            .background(DrimokGreen)
            .padding(
                horizontal = 20.dp,
                vertical = 36.dp,
            ),
    ) {
        Text(
            text = "DRIMOK",
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
        )

        Spacer(modifier = Modifier.size(24.dp))

        Text(
            text = uiState.greeting,
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.size(4.dp))

        Text(
            text = uiState.dateLabel,
            color = Color.White.copy(alpha = 0.85f),
            fontSize = 16.sp,
        )

        Spacer(modifier = Modifier.size(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
        ) {
            DailyProgressIndicator(
                completed = uiState.completedActivities,
                total = totalActivities,
                progress = progress,
            )

            Spacer(modifier = Modifier.width(22.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = "Today's plan",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                )

                Text(
                    text = "${uiState.completedActivities} completed · " +
                            "${uiState.missedActivities} missed",
                    color = Color.White,
                    fontSize = 15.sp,
                )

                Text(
                    text = "${uiState.plannedActivities} still planned",
                    color = Color.White,
                    fontSize = 15.sp,
                )
            }
        }
    }
}

@Composable
private fun DailyProgressIndicator(
    completed: Int,
    total: Int,
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.size(96.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(
            modifier = Modifier.size(96.dp),
        ) {
            val strokeWidth = 10.dp.toPx()
            val arcSize = Size(
                width = size.width - strokeWidth,
                height = size.height - strokeWidth,
            )
            val arcTopLeft = Offset(
                x = strokeWidth / 2,
                y = strokeWidth / 2,
            )

            // Background track.
            drawArc(
                color = Color.White.copy(alpha = 0.30f),
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = arcTopLeft,
                size = arcSize,
                style = Stroke(
                    width = strokeWidth,
                    cap = StrokeCap.Round,
                ),
            )

            // Completed portion.
            if (progress > 0f) {
                drawArc(
                    color = Color.White,
                    startAngle = -90f,
                    sweepAngle = progress * 360f,
                    useCenter = false,
                    topLeft = arcTopLeft,
                    size = arcSize,
                    style = Stroke(
                        width = strokeWidth,
                        cap = StrokeCap.Round,
                    ),
                )
            }
        }

        Text(
            text = "$completed/$total",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}
