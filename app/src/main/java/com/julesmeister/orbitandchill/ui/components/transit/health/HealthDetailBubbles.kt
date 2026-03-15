package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.HealthAstrologyService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow

/**
 * Body system description bubble - Pastel blue
 * Shows anatomy and physiology information
 */
@Composable
internal fun AnatomyBubble(
    insight: HealthAstrologyService.HealthInsight,
    visible: Boolean
) {
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFDDEAF6),
        delay = 100,
        straightEdgeOnLeft = false,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "📋 Anatomy & Physiology",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E3A5F),
                fontSize = 15.sp
            )
            Text(
                text = insight.bodySystem.description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1E3A5F),
                lineHeight = 22.sp
            )
        }
    }
}

/**
 * Astrological correlations bubble - Pastel lavender
 * Shows ruling signs and planets
 */
@Composable
internal fun CorrelationsBubble(
    insight: HealthAstrologyService.HealthInsight,
    visible: Boolean
) {
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = AppColors.Bubbles.LightLavender,
        delay = 200,
        straightEdgeOnLeft = true,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "🔮 Astrological Correlations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF581C87),
                fontSize = 15.sp
            )

            // Signs
            if (insight.bodySystem.signs.isNotEmpty()) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "♈",
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Ruled by: ${insight.bodySystem.signs.joinToString(", ") { it.replaceFirstChar { c -> c.uppercase() } }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF581C87),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Planets
            if (insight.bodySystem.planets.isNotEmpty()) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🪐",
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Planets: ${insight.bodySystem.planets.joinToString(", ") { it.replaceFirstChar { c -> c.uppercase() } }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF581C87),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

/**
 * Current transit influences bubble - Pastel green/peach
 * Shows score, aspect breakdown, interpretation, and affected signs/planets
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TransitInfluencesBubble(
    insight: HealthAstrologyService.HealthInsight,
    visible: Boolean
) {
    val isSupported = insight.score > 0
    val supportedColor = Color(0xFF14532D)
    val attentionColor = Color(0xFF7C2D12)
    val contentColor = if (isSupported) supportedColor else attentionColor

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = if (isSupported) Color(0xFFBBF7D0) else Color(0xFFFED7AA),
        delay = 300,
        straightEdgeOnLeft = false,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isSupported) "+${insight.score}" else "${insight.score}",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
                Text(
                    text = if (isSupported) "✨ Health Support Score" else "🔔 Attention Score",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
            }

            // Aspect breakdown
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (insight.harmonious > 0) {
                    AspectTypeBadge("💚 Supportive", insight.harmonious, Color(0xFF059669))
                }
                if (insight.challenging > 0) {
                    AspectTypeBadge("⚠️ Challenging", insight.challenging, Color(0xFFEA580C))
                }
                if (insight.neutral > 0) {
                    AspectTypeBadge("⚡ Activating", insight.neutral, Color(0xFF6B7280))
                }
            }

            Text(
                text = insight.interpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = contentColor,
                lineHeight = 22.sp,
                fontWeight = FontWeight.Medium
            )

            // Affected signs/planets
            if (insight.affectedSigns.isNotEmpty() || insight.affectedPlanets.isNotEmpty()) {
                HorizontalDivider(color = contentColor.copy(alpha = 0.3f))

                if (insight.affectedSigns.isNotEmpty()) {
                    Text(
                        text = "Signs transited: ${insight.affectedSigns.joinToString(", ") { it.replaceFirstChar { c -> c.uppercase() } }}",
                        style = MaterialTheme.typography.bodySmall,
                        color = contentColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                if (insight.affectedPlanets.isNotEmpty()) {
                    Text(
                        text = "Natal planets aspected: ${insight.affectedPlanets.joinToString(", ") { it.replaceFirstChar { c -> c.uppercase() } }}",
                        style = MaterialTheme.typography.bodySmall,
                        color = contentColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

/**
 * Recommendations bubble - Pastel mint
 */
@Composable
internal fun RecommendationsBubble(
    recommendations: List<String>,
    visible: Boolean
) {
    val emeraldGreen = Color(0xFF065F46)

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFD1FAE5),
        delay = 400,
        straightEdgeOnLeft = true,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "💡 Health Recommendations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = emeraldGreen,
                fontSize = 15.sp
            )

            recommendations.forEach { recommendation ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = emeraldGreen,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = recommendation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = emeraldGreen,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

/**
 * Medical disclaimer bubble - Pastel rose
 */
@Composable
internal fun DisclaimerBubble(visible: Boolean) {
    val deepRose = Color(0xFF881337)

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFFECDD3),
        delay = 500,
        straightEdgeOnLeft = false,
        dialogVisible = visible
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = "⚠️",
                fontSize = 20.sp
            )
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Medical Disclaimer",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = deepRose,
                    fontSize = 13.sp
                )
                Text(
                    text = "These are astrological insights based on traditional medical astrology, not medical advice. Always consult qualified healthcare professionals for health concerns, diagnosis, or treatment.",
                    style = MaterialTheme.typography.bodySmall,
                    color = deepRose,
                    lineHeight = 18.sp,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
        }
    }
}

/**
 * Aspect Type Badge - Shows count of aspect type
 */
@Composable
internal fun AspectTypeBadge(
    label: String,
    count: Int,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = color,
                fontSize = 12.sp
            )
            Surface(
                shape = CircleShape,
                color = color
            ) {
                Text(
                    text = "$count",
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    fontSize = 11.sp
                )
            }
        }
    }
}
