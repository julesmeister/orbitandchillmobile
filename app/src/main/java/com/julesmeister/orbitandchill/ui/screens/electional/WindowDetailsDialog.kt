package com.julesmeister.orbitandchill.ui.screens.electional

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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.ElectionWindow
import com.julesmeister.orbitandchill.data.ElectionFactor
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.DialogBlurredBackground

/**
 * Dialog showing all transits and details in this election window
 * Uses bubble design like AspectInfoDialog
 */
@Composable
fun WindowDetailsDialog(
    window: ElectionWindow,
    rank: Int,
    backgroundColor: Color,
    onDismiss: () -> Unit
) {
    // Animation state
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    fun dismissWithAnimation() {
        visible = false
    }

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
            DialogBlurredBackground(color = backgroundColor)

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
                        Column {
                            Text(
                                text = "Window #$rank",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy")
                            val isSingleDay = window.startDate.toLocalDate() == window.endDate.toLocalDate()
                            Text(
                                text = if (isSingleDay) {
                                    window.startDate.format(dateFormatter)
                                } else {
                                    "${window.startDate.format(dateFormatter)} - ${window.endDate.format(dateFormatter)}"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )

                            // Rating bars in header
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                                repeat(5) { index ->
                                    Box(
                                        modifier = Modifier
                                            .width(28.dp)
                                            .height(6.dp)
                                            .clip(RoundedCornerShape(3.dp))
                                            .background(
                                                if (index < window.rating) {
                                                    Color.White.copy(alpha = 0.95f)
                                                } else {
                                                    Color.White.copy(alpha = 0.25f)
                                                }
                                            )
                                    )
                                }
                            }
                        }

                        IconButton(
                            onClick = { dismissWithAnimation() },
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.2f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color.White
                            )
                        }
                    }
                }

                // Scrollable content with bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Separate transits from strategy tips
                    val transits = mutableListOf<String>()
                    val strategies = mutableListOf<String>()

                    window.strategyTips.forEach { tip ->
                        if (tip.contains("Trine") || tip.contains("Sextile") ||
                            tip.contains("Conjunction") || tip.contains("Square") ||
                            tip.contains("Opposition") || tip.contains("$")) {
                            transits.add(tip)
                        } else {
                            strategies.add(tip)
                        }
                    }

                    // Active Transits section with animated bubbles
                    if (transits.isNotEmpty()) {
                        // Section header bubble
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = backgroundColor.copy(alpha = 0.3f),
                            delay = 0L,
                            straightEdgeOnLeft = false
                        ) {
                            Text(
                                text = "✨ Active Transits",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        // Transit bubbles
                        transits.forEachIndexed { index, transit ->
                            val transitColor = when {
                                transit.contains("Trine") || transit.contains("Sextile") -> Color(0xFF4CAF50) // Green
                                transit.contains("Conjunction") -> Color(0xFF2196F3) // Blue
                                transit.contains("Square") || transit.contains("Opposition") -> Color(0xFFFF9800) // Orange
                                else -> backgroundColor
                            }

                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = transitColor,
                                delay = 100L + (index * 50L),
                                straightEdgeOnLeft = index % 2 == 1
                            ) {
                                // Extract emoji if present
                                val emoji = transit.split(" ").lastOrNull {
                                    it.length <= 2 && it.any { char -> char.code > 127 }
                                } ?: ""

                                val textWithoutEmoji = if (emoji.isNotEmpty()) {
                                    transit.replace(emoji, "").trim()
                                } else {
                                    transit
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (emoji.isNotEmpty()) {
                                        Text(
                                            text = emoji,
                                            style = MaterialTheme.typography.titleLarge
                                        )
                                    }
                                    Text(
                                        text = textWithoutEmoji,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }

                    // Strategy Tips section with animated bubbles
                    if (strategies.isNotEmpty()) {
                        // Section header bubble
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                            delay = (transits.size * 50L) + 150L,
                            straightEdgeOnLeft = false
                        ) {
                            Text(
                                text = "💡 Strategy Tips",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        // Strategy bubbles
                        strategies.forEachIndexed { index, strategy ->
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = MaterialTheme.colorScheme.secondary,
                                delay = (transits.size * 50L) + 200L + (index * 50L),
                                straightEdgeOnLeft = index % 2 == 1
                            ) {
                                Text(
                                    text = strategy,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.White
                                )
                            }
                        }
                    }

                    // Supportive Factors section
                    if (window.supportiveFactors.isNotEmpty()) {
                        val sfBaseDelay = ((transits.size + strategies.size) * 50L) + 250L
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFF4CAF50).copy(alpha = 0.7f),
                            delay = sfBaseDelay,
                            straightEdgeOnLeft = false
                        ) {
                            Text(
                                text = "✅ Supportive Factors",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        window.supportiveFactors.forEachIndexed { index, factor ->
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = Color(0xFF4CAF50),
                                delay = sfBaseDelay + 50L + (index * 50L),
                                straightEdgeOnLeft = index % 2 == 1
                            ) {
                                FactorBubbleContent(factor)
                            }
                        }
                    }

                    // Challenges section
                    if (window.challenges.isNotEmpty()) {
                        val chBaseDelay = ((transits.size + strategies.size + window.supportiveFactors.size) * 50L) + 300L
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFEF4444).copy(alpha = 0.7f),
                            delay = chBaseDelay,
                            straightEdgeOnLeft = false
                        ) {
                            Text(
                                text = "⚠️ Challenges",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        window.challenges.forEachIndexed { index, factor ->
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = Color(0xFFEF4444),
                                delay = chBaseDelay + 50L + (index * 50L),
                                straightEdgeOnLeft = index % 2 == 1
                            ) {
                                FactorBubbleContent(factor)
                            }
                        }
                    }

                    // Avoid Dates section
                    if (window.avoidDates.isNotEmpty()) {
                        val avBaseDelay = ((transits.size + strategies.size + window.supportiveFactors.size + window.challenges.size) * 50L) + 350L
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF59E0B).copy(alpha = 0.7f),
                            delay = avBaseDelay,
                            straightEdgeOnLeft = false
                        ) {
                            Column {
                                Text(
                                    text = "🚫 Dates to Avoid",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                val fmt = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy")
                                window.avoidDates.forEach { date ->
                                    Text(
                                        text = "• ${date.format(fmt)}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                }
                            }
                        }
                    }

                    // Best Moment bubble
                    window.bestMoment?.let { moment ->
                        val totalDelay = ((transits.size + strategies.size + window.supportiveFactors.size + window.challenges.size) * 50L) + 400L
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFFF6B6B),
                            delay = totalDelay,
                            straightEdgeOnLeft = false
                        ) {
                            Column {
                                Text(
                                    text = "⏰ Best Moment",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                val timeFormatter = java.time.format.DateTimeFormatter.ofPattern("h:mm a")
                                val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy")
                                Text(
                                    text = "${moment.format(dateFormatter)} at ${moment.format(timeFormatter)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.95f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Displays an ElectionFactor inside a bubble — strength dots + description
 */
@Composable
private fun FactorBubbleContent(factor: ElectionFactor) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Strength dots
        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            repeat(5) { i ->
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(
                            if (i < factor.strength) Color.White.copy(alpha = 0.9f)
                            else Color.White.copy(alpha = 0.25f)
                        )
                )
            }
        }
        Text(
            text = factor.description,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = Color.White,
            modifier = Modifier.weight(1f)
        )
    }
}
