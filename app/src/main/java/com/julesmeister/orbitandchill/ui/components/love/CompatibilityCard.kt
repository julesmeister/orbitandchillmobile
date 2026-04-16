@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.common.*

/**
 * Compatibility Card
 * Displays compatibility information with best and challenging matches
 */

@Composable
internal fun CompatibilityCard(
    bestMatches: List<String>,
    challengingMatches: List<String>,
    venusSign: String
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = loveColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LoveCardHeader(
                title = "Compatibility",
                subtitle = "Best matches for Venus in $venusSign",
                icon = Icons.Default.ThumbUp,
                color = loveColor
            )

            if (bestMatches.isNotEmpty()) {
                Text(
                    text = "Great matches",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    bestMatches.take(4).forEach { sign ->
                        LoveChip(
                            text = sign,
                            color = Color(0xFF4CAF50),
                            textColor = Color.White
                        )
                    }
                }
            }

            if (challengingMatches.isNotEmpty()) {
                Text(
                    text = "Growth-oriented matches",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    challengingMatches.take(2).forEach { sign ->
                        LoveChip(
                            text = sign,
                            color = Color(0xFFFF9800),
                            textColor = Color.White
                        )
                    }
                }
            }

            Text(
                text = "Note: Full compatibility requires comparing complete charts, not just Venus signs.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
