
package io.github.leonardogendo.drimok.feature.home.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EventRepeat
import androidx.compose.material3.Icon

import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokGreen
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokTextPrimary
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokTextSecondary
import io.github.leonardogendo.drimok.feature.home.ActivityStatus
import io.github.leonardogendo.drimok.feature.home.NextActivityUiModel

@Composable
fun NextActivityCard(
    activity: NextActivityUiModel,
    onDone: () -> Unit,
    onMissed: () -> Unit,
    onReschedule: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        border = BorderStroke(1.dp, DrimokGreen),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "NEXT UP · ${activity.time}",
                    color = DrimokTextSecondary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                )

                ActivityStatusBadge(status = activity.status)
            }

            Text(
                text = activity.title,
                color = DrimokTextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )

            Text(
                text = activity.description,
                color = DrimokTextSecondary,
                fontSize = 14.sp,
            )

            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = onDone,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DrimokGreen,
                        contentColor = Color.White,
                    ),
                    contentPadding = PaddingValues(horizontal = 4.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )

                        Text(
                            text = "Done",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                        )
                    }
                }

                OutlinedButton(
                    onClick = onMissed,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Color(0xFFDCE1DC)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = DrimokTextPrimary,
                    ),
                    contentPadding = PaddingValues(horizontal = 4.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )

                        Text(
                            text = "Missed",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                        )
                    }
                }

                OutlinedButton(
                    onClick = onReschedule,
                    modifier = Modifier
                        .weight(1.3f)
                        .height(44.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Color(0xFFDCE1DC)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = DrimokTextPrimary,
                    ),
                    contentPadding = PaddingValues(horizontal = 4.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.EventRepeat,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )

                        Text(
                            text = "Reschedule",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ActivityStatusBadge(
    status: ActivityStatus,
    modifier: Modifier = Modifier,
) {
    val (label, backgroundColor, contentColor) = when (status) {
        ActivityStatus.PLANNED -> Triple(
            "Planned",
            Color(0xFFE5ECF9),
            Color(0xFF2860B5),
        )

        ActivityStatus.COMPLETED -> Triple(
            "Completed",
            Color(0xFFE4F3E9),
            Color(0xFF267344),
        )

        ActivityStatus.MISSED -> Triple(
            "Missed",
            Color(0xFFFCE8E6),
            Color(0xFFB3261E),
        )
    }

    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = backgroundColor,
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = 10.dp,
                vertical = 6.dp,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        color = contentColor,
                        shape = CircleShape,
                    ),
            )

            Text(
                text = label,
                color = contentColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}
