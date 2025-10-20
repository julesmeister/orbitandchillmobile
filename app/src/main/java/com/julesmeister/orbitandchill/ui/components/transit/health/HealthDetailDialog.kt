package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.service.HealthAstrologyService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow

/**
 * Health Detail Dialog - Bubble Format
 * Shows comprehensive health information with animated bubbles
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HealthDetailDialog(
    insight: HealthAstrologyService.HealthInsight,
    onDismiss: () -> Unit
) {
    val isSupported = insight.score > 0
    val needsAttention = insight.score < 0

    // Health-specific pastel colors with good contrast
    val (backgroundColor, textColor) = when {
        isSupported -> Color(0xFF86EFAC) to Color(0xFF052E16)  // Pastel green with dark green text
        needsAttention -> Color(0xFFFDE68A) to Color(0xFF78350F)  // Pastel yellow with dark brown text
        else -> Color(0xFFC7D2FE) to Color(0xFF1E1B4B)  // Pastel indigo with dark indigo text
    }

    // Animation state for dialog
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    // Handle dismissal with animation
    fun dismissWithAnimation() {
        visible = false
    }

    // Wait for animation to complete before actually dismissing
    LaunchedEffect(visible) {
        if (!visible) {
            kotlinx.coroutines.delay(300)
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
        ) {
            // Blurred animated background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(100.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                backgroundColor.copy(alpha = 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble - fully rounded
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    backgroundColor.copy(alpha = 0.95f),
                                    backgroundColor.copy(alpha = 0.85f)
                                )
                            ),
                            shape = RoundedCornerShape(32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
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
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = textColor.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = textColor,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with interpretation bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Body system description bubble - Pastel blue
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFDDEAF6),  // Soft pastel blue
                        delay = 100,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "📋 Anatomy & Physiology",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E3A5F),  // Deep blue
                                fontSize = 15.sp
                            )
                            Text(
                                text = insight.bodySystem.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1E3A5F),  // Deep blue
                                lineHeight = 22.sp
                            )
                        }
                    }

                    // Astrological correlations bubble - Pastel lavender
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFE9D5FF),  // Pastel lavender/purple
                        delay = 200,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = "🔮 Astrological Correlations",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF581C87),  // Deep purple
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
                                        color = Color(0xFF581C87),  // Deep purple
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
                                        color = Color(0xFF581C87),  // Deep purple
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }

                    // Current transit influences bubble - Pastel green/peach
                    if (insight.totalAspects > 0) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = if (isSupported) Color(0xFFBBF7D0) else Color(0xFFFED7AA),  // Pastel green / pastel peach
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
                                        color = if (isSupported) Color(0xFF14532D) else Color(0xFF7C2D12)  // Dark green / dark brown
                                    )
                                    Text(
                                        text = if (isSupported) "✨ Health Support Score" else "🔔 Attention Score",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSupported) Color(0xFF14532D) else Color(0xFF7C2D12)  // Dark green / dark brown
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
                                    color = if (isSupported) Color(0xFF14532D) else Color(0xFF7C2D12),  // Dark green / dark brown
                                    lineHeight = 22.sp,
                                    fontWeight = FontWeight.Medium
                                )

                                // Affected signs/planets
                                if (insight.affectedSigns.isNotEmpty() || insight.affectedPlanets.isNotEmpty()) {
                                    Divider(color = (if (isSupported) Color(0xFF14532D) else Color(0xFF7C2D12)).copy(alpha = 0.3f))

                                    if (insight.affectedSigns.isNotEmpty()) {
                                        Text(
                                            text = "Signs transited: ${insight.affectedSigns.joinToString(", ") { it.replaceFirstChar { c -> c.uppercase() } }}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isSupported) Color(0xFF14532D) else Color(0xFF7C2D12),  // Dark green / dark brown
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                    if (insight.affectedPlanets.isNotEmpty()) {
                                        Text(
                                            text = "Natal planets aspected: ${insight.affectedPlanets.joinToString(", ") { it.replaceFirstChar { c -> c.uppercase() } }}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isSupported) Color(0xFF14532D) else Color(0xFF7C2D12),  // Dark green / dark brown
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Recommendations bubble - Pastel mint
                    if (insight.recommendations.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFD1FAE5),  // Pastel mint green
                            delay = 400,
                            straightEdgeOnLeft = true,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "💡 Health Recommendations",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF065F46),  // Deep emerald green
                                    fontSize = 15.sp
                                )

                                insight.recommendations.forEach { recommendation ->
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "•",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF065F46),  // Deep emerald green
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                        )
                                        Text(
                                            text = recommendation,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF065F46),  // Deep emerald green
                                            lineHeight = 22.sp,
                                            fontWeight = FontWeight.Medium,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Medical disclaimer bubble - Pastel rose
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFFECDD3),  // Pastel rose/pink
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
                                    color = Color(0xFF881337),  // Deep rose
                                    fontSize = 13.sp
                                )
                                Text(
                                    text = "These are astrological insights based on traditional medical astrology, not medical advice. Always consult qualified healthcare professionals for health concerns, diagnosis, or treatment.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF881337),  // Deep rose
                                    lineHeight = 18.sp,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                                )
                            }
                        }
                    }

                    // Bottom padding for scrolling
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

/**
 * Aspect Type Badge - Shows count of aspect type
 */
@Composable
private fun AspectTypeBadge(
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
