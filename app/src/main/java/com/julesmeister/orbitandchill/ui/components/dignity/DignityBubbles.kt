package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors

/**
 * Bubble components for dignified placements (Domicile, Exaltation, Detriment, Fall)
 */

/**
 * Overview Bubble - Shows the main interpretation overview
 */
@Composable
fun OverviewBubble(
    overview: String,
    dialogVisible: Boolean
) {
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = AppColors.Bubbles.OffWhite,
        delay = 100,
        straightEdgeOnLeft = true,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "✨ Overview",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF374151)
            )
            Text(
                text = overview,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1F2937),
                lineHeight = 22.sp
            )
        }
    }
}

/**
 * Strengths Bubble - For strong dignities (Domicile, Exaltation)
 */
@Composable
fun StrengthsBubble(
    strengths: List<String>,
    dialogVisible: Boolean
) {
    if (strengths.isEmpty()) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = AppColors.Bubbles.MintGreen,
        delay = 200,
        straightEdgeOnLeft = false,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "💪 Natural Strengths",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF14532D)
            )
            strengths.forEach { strength ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF15803D),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strength,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF166534),
                        modifier = Modifier.weight(1f),
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

/**
 * How to Use Bubble - For strong dignities
 */
@Composable
fun HowToUseBubble(
    howToUse: String,
    dialogVisible: Boolean
) {
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFDBEAFE),
        delay = 300,
        straightEdgeOnLeft = false,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "🎯 How to Use This Advantage",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E3A8A)
            )
            Text(
                text = howToUse,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1E3A8A),
                lineHeight = 22.sp
            )
        }
    }
}

/**
 * Challenges Bubble - For weak dignities (Detriment, Fall)
 */
@Composable
fun ChallengesBubble(
    challenges: List<String>,
    dialogVisible: Boolean
) {
    if (challenges.isEmpty()) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFFFE4D6),
        delay = 200,
        straightEdgeOnLeft = true,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "⚡ Common Challenges",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF92400E)
            )
            challenges.forEach { challenge ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF92400E),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = challenge,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF7C2D12),
                        modifier = Modifier.weight(1f),
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

/**
 * How to Work Around Bubble - For weak dignities
 */
@Composable
fun HowToWorkAroundBubble(
    howToWorkAround: String,
    dialogVisible: Boolean
) {
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFE9D5FF),
        delay = 300,
        straightEdgeOnLeft = false,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "🔮 How to Work With This Placement",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF581C87)
            )
            Text(
                text = howToWorkAround,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF6B21A8),
                lineHeight = 22.sp
            )
        }
    }
}

/**
 * Potential Strengths Bubble - Hidden strengths in weak dignities
 */
@Composable
fun PotentialStrengthsBubble(
    strengths: List<String>,
    dialogVisible: Boolean
) {
    if (strengths.isEmpty()) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFCCFBF1),
        delay = 400,
        straightEdgeOnLeft = true,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "✨ Hidden Potential",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF134E4A)
            )
            Text(
                text = "These strengths emerge when you work with this placement consciously:",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF115E59),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )
            strengths.forEach { strength ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF0F766E),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strength,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF115E59),
                        modifier = Modifier.weight(1f),
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

/**
 * Examples Bubble - Real-world examples
 */
@Composable
fun ExamplesBubble(
    examples: List<String>,
    delay: Int,
    dialogVisible: Boolean
) {
    if (examples.isEmpty()) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFFFF4CC),
        delay = delay.toLong(),
        straightEdgeOnLeft = false,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "📖 Real-Life Examples",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF92400E)
            )
            examples.forEach { example ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF92400E),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = example,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF78350F),
                        modifier = Modifier.weight(1f),
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}
