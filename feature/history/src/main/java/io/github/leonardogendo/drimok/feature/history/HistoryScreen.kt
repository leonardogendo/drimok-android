package io.github.leonardogendo.drimok.feature.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokBackground
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokTextPrimary

@Composable
fun HistoryScreen(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DrimokBackground)
            .padding(
                horizontal = 24.dp,
                vertical = 24.dp,
            ),
    ) {
        Text(
            text = "History",
            color = DrimokTextPrimary,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}
