package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.HealthAstrologyService
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton

/**
 * Health Detail Dialog - Bubble Format
 * Shows comprehensive health information with animated bubbles
 */
@Composable
fun HealthDetailDialog(
    insight: HealthAstrologyService.HealthInsight,
    onDismiss: () -> Unit
) {
    val isSupported = insight.score > 0
    val needsAttention = insight.score < 0

    // Health-specific pastel colors with good contrast
    val (backgroundColor, textColor) = when {
        isSupported -> Color(0xFF86EFAC) to Color(0xFF052E16)
        needsAttention -> Color(0xFFFDE68A) to Color(0xFF78350F)
        else -> Color(0xFFC7D2FE) to Color(0xFF1E1B4B)
    }

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = backgroundColor,
        headerContent = { onClose, closeButtonTint ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = insight.bodySystem.icon,
                    fontSize = 32.sp
                )
                Column {
                    Text(
                        text = insight.bodySystem.name.uppercase(),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                    Text(
                        text = "Health Astrology",
                        style = MaterialTheme.typography.titleMedium,
                        color = textColor.copy(alpha = 0.9f)
                    )
                }
            }
            DialogCloseButton(
                onClick = onClose,
                tint = textColor,
                backgroundColor = textColor.copy(alpha = 0.2f)
            )
        },
        content = { visible ->
            AnatomyBubble(insight = insight, visible = visible)

            CorrelationsBubble(insight = insight, visible = visible)

            if (insight.totalAspects > 0) {
                TransitInfluencesBubble(insight = insight, visible = visible)
            }

            if (insight.recommendations.isNotEmpty()) {
                RecommendationsBubble(
                    recommendations = insight.recommendations,
                    visible = visible
                )
            }

            DisclaimerBubble(visible = visible)
        }
    )
}
