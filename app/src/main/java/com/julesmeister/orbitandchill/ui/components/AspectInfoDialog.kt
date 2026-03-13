package com.julesmeister.orbitandchill.ui.components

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
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.service.AspectInterpretationService
import com.julesmeister.orbitandchill.ui.components.aspectdialog.AspectScoreBubble
import com.julesmeister.orbitandchill.ui.components.dignity.PersonalityTraitsChips
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

// Re-export getPersonalityTraits for callers in this package
fun getPersonalityTraits(planet1: String, planet2: String, aspectType: String): List<String> =
    com.julesmeister.orbitandchill.ui.components.aspectdialog.getPersonalityTraits(planet1, planet2, aspectType)

// Re-export AspectPatternInfoDialog for callers in this package
@Composable
fun AspectPatternInfoDialog(
    pattern: AspectPattern,
    onDismiss: () -> Unit
) {
    com.julesmeister.orbitandchill.ui.components.aspectdialog.AspectPatternInfoDialog(
        pattern = pattern,
        onDismiss = onDismiss
    )
}

@Composable
fun AspectInfoDialog(
    aspect: ChartAspect,
    score: Int = 0,
    onDismiss: () -> Unit
) {
    val fullInterpretation = AspectInterpretationService.getAspectInterpretation(aspect)
    val aspectColors = getAspectColors(aspect.aspect)
    val traits = getPersonalityTraits(aspect.planet1, aspect.planet2, aspect.aspect)

    // Parse interpretation to separate main text from example
    val (interpretation, example) = remember(fullInterpretation) {
        val parts = fullInterpretation.split("\n\n", limit = 2)
        if (parts.size == 2) {
            // Remove "Example: " prefix from the scenario
            val exampleText = parts[1].removePrefix("Example: ")
            parts[0] to exampleText
        } else {
            fullInterpretation to ""
        }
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
            DialogBlurredBackground(color = aspectColors.first)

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
                                    aspectColors.first.copy(alpha = 0.95f),
                                    aspectColors.first.copy(alpha = 0.85f)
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
                            Text(
                                text = "${aspect.planet1.capitalizedFirst()} ${aspect.aspect.capitalizedFirst()} ${aspect.planet2.capitalizedFirst()}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = aspectColors.second
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "Orb: ${String.format("%.1f", aspect.orb)}°",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = if (aspect.applying) "Applying" else "Separating",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                            }
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = aspectColors.second.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = aspectColors.second,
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
                    // Main interpretation bubble (if exists)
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

                    // Score explanation bubble (if score is not zero)
                    if (score != 0) {
                        AspectScoreBubble(
                            aspect = aspect,
                            score = score,
                            interpretation = interpretation,
                            visible = visible
                        )
                    }

                    // Example bubble (separate bubble, alternating corner)
                    if (example.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFFEF3C7),
                            delay = if (interpretation.isNotEmpty()) 200 else 100,
                            straightEdgeOnLeft = if (interpretation.isNotEmpty()) true else false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "📋 Example",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF78350F)
                                )
                                Text(
                                    text = example,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF92400E),
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }

                    // Personality traits bubble (at the bottom)
                    if (traits.isNotEmpty()) {
                        // Determine if this aspect is harmonious based on score or aspect type
                        val isHarmoniousAspect = score > 0 || aspect.aspect.lowercase() in listOf("trine", "sextile", "conjunction")

                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFE8F5E9),
                            delay = if (example.isNotEmpty()) 300 else if (interpretation.isNotEmpty()) 200 else 100,
                            straightEdgeOnLeft = if (example.isNotEmpty()) false else if (interpretation.isNotEmpty()) true else false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "💫 Personality Traits",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B5E20)
                                )
                                PersonalityTraitsChips(
                                    traits = traits,
                                    isDignified = isHarmoniousAspect
                                )
                            }
                        }
                    }

                    // Bottom spacing
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

