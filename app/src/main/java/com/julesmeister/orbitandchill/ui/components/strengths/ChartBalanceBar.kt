package com.julesmeister.orbitandchill.ui.components.strengths

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Visual balance bar showing the ratio of harmonious to challenging aspects.
 * Displays a gradient-filled horizontal bar with percentage labels.
 */
@Composable
fun ChartBalanceBar(positiveScore: Int, negativeScore: Int) {
    val total = positiveScore + negativeScore
    val positivePercentage = if (total > 0) (positiveScore.toFloat() / total.toFloat()) else 0.5f

    Column {
        // Adaptive two-segment bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp),
            horizontalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            // Harmonious section (green) - width based on percentage
            if (positivePercentage > 0f) {
                Box(
                    modifier = Modifier
                        .weight(positivePercentage)
                        .fillMaxHeight()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFF43A047),  // Soft medium green
                                    Color(0xFF81C784)   // Pastel light green
                                )
                            ),
                            shape = RoundedCornerShape(
                                topStart = 12.dp,
                                bottomStart = 12.dp,
                                topEnd = if (positivePercentage >= 1f) 12.dp else 0.dp,
                                bottomEnd = if (positivePercentage >= 1f) 12.dp else 0.dp
                            )
                        )
                )
            }

            // Challenging section (red) - width based on percentage
            if (positivePercentage < 1f) {
                Box(
                    modifier = Modifier
                        .weight(1f - positivePercentage)
                        .fillMaxHeight()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFFFAB91),  // Pastel coral
                                    Color(0xFFE57373)   // Soft red
                                )
                            ),
                            shape = RoundedCornerShape(
                                topStart = if (positivePercentage <= 0f) 12.dp else 0.dp,
                                bottomStart = if (positivePercentage <= 0f) 12.dp else 0.dp,
                                topEnd = 12.dp,
                                bottomEnd = 12.dp
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Percentage labels
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${(positivePercentage * 100).toInt()}% Harmonious",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF43A047) // Soft green
            )
            Text(
                text = "${((1 - positivePercentage) * 100).toInt()}% Challenging",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFE57373) // Soft red
            )
        }
    }
}
