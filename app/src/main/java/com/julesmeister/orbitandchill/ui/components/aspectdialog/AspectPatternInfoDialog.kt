package com.julesmeister.orbitandchill.ui.components.aspectdialog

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
import com.julesmeister.orbitandchill.ui.components.DialogBlurredBackground
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.service.AspectPatternInterpretationService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors

/**
 * Dialog for aspect pattern details with bubble style matching AspectInfoDialog.
 */
@Composable
fun AspectPatternInfoDialog(
    pattern: AspectPattern,
    onDismiss: () -> Unit
) {
    val interpretation = AspectPatternInterpretationService.getPatternInterpretation(pattern)

    // Get badge color
    val badgeColor = when (pattern.element ?: pattern.quality) {
        "Fire" -> Color(0xFFE74C3C)
        "Earth" -> Color(0xFF27AE60)
        "Air" -> Color(0xFF3498DB)
        "Water" -> Color(0xFF9B59B6)
        "Cardinal" -> Color(0xFFE67E22)
        "Fixed" -> Color(0xFF16A085)
        "Mutable" -> Color(0xFFF39C12)
        else -> Color(0xFF7C3AED)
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
            DialogBlurredBackground(color = badgeColor)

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
                                    badgeColor.copy(alpha = 0.95f),
                                    badgeColor.copy(alpha = 0.85f)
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
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = pattern.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )

                                // Element/Quality badge
                                val badgeText = pattern.element ?: pattern.quality
                                if (badgeText != null) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = Color.White.copy(alpha = 0.3f)
                                    ) {
                                        Text(
                                            text = badgeText,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "Planets: ${pattern.planets.joinToString(", ")}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }

                            // Apex planet for T-Square
                            if (pattern.apexPlanet != null) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Focal Point: ${pattern.apexPlanet}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White.copy(alpha = 0.95f)
                                )
                            }
                        }

                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color.White,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with interpretation bubble(s)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Main interpretation bubble
                    if (interpretation.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Text(
                                text = interpretation,
                                style = MaterialTheme.typography.bodyLarge,
                                color = AppColors.ZodiacText,
                                lineHeight = 24.sp
                            )
                        }
                    }

                    // Strength explanation bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFE8F5E9),
                        delay = if (interpretation.isNotEmpty()) 200 else 100,
                        straightEdgeOnLeft = if (interpretation.isNotEmpty()) true else false,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${(pattern.strength * 100).toInt()}%",
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0A5D2E)
                                )
                                Text(
                                    text = "⭐ Pattern Strength",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0A5D2E)
                                )
                            }
                            Text(
                                text = buildString {
                                    append("This ${pattern.name} has a strength of ${(pattern.strength * 100).toInt()}%. ")
                                    when {
                                        pattern.strength >= 0.8 -> append("This is a very strong pattern, indicating a dominant theme in your chart that significantly shapes your life experiences and personality.")
                                        pattern.strength >= 0.6 -> append("This is a moderately strong pattern with notable influence on your chart dynamics and life path.")
                                        else -> append("This pattern has a subtle but meaningful influence on your overall chart interpretation.")
                                    }
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF0F4C2A),
                                lineHeight = 22.sp
                            )
                        }
                    }

                    // Bottom spacing
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
