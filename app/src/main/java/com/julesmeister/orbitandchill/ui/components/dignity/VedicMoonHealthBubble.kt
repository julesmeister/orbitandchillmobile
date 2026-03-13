package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.VedicMoonHealthService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble

/**
 * Vedic Moon Health Bubble
 * Shows Vedic medical astrology interpretation for Moon placement by house
 */
@Composable
fun VedicMoonHealthBubble(
    house: Int,
    delay: Int,
    straightEdgeOnLeft: Boolean,
    dialogVisible: Boolean
) {
    val healthInterpretation = VedicMoonHealthService.getMoonHealthInterpretation(house)

    if (healthInterpretation == null) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFDCFCE7), // Light green/medical
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Section title
            Text(
                text = "🔮 Vedic Medical Astrology",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF166534)
            )

            // Body area highlight
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF10B981).copy(alpha = 0.15f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🔍 Sensitive Body Area",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF047857)
                    )
                    Text(
                        text = healthInterpretation.bodyArea,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF064E3B)
                    )
                }
            }

            // Sensitivity description
            Text(
                text = healthInterpretation.sensitivity,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF065F46),
                lineHeight = 22.sp
            )

            // Common symptoms
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFFED7AA).copy(alpha = 0.3f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "⚠️ Common Stress Symptoms",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706)
                    )
                    Text(
                        text = healthInterpretation.symptoms,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF92400E),
                        lineHeight = 20.sp
                    )
                }
            }

            // Healing approach
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFDDD6FE).copy(alpha = 0.5f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "✨ Healing Approach",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6D28D9)
                    )
                    Text(
                        text = healthInterpretation.healingApproach,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF5B21B6),
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}
