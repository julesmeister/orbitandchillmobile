package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = aspectColors.first,
        headerColor = aspectColors.first,
        headerContent = { onClose, _ ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${aspect.planet1.capitalizedFirst()} ${aspect.aspect.capitalizedFirst()} ${aspect.planet2.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = aspectColors.second
                )
                Spacer(modifier = Modifier.height(OrbitSpace4))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(OrbitSpace16)
                ) {
                    Text(
                        text = "Orb: ${String.format("%.1f", aspect.orb)}°",
                        style = MaterialTheme.typography.titleMedium,
                        color = aspectColors.second.copy(alpha = 0.9f)
                    )
                    Text(
                        text = if (aspect.applying) "Applying" else "Separating",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.titleMedium,
                        color = aspectColors.second.copy(alpha = 0.9f)
                    )
                }
            }
            DialogCloseButton(
                onClick = onClose,
                tint = aspectColors.second,
                backgroundColor = aspectColors.second.copy(alpha = 0.2f)
            )
        }
    ) { visible ->
        // Main interpretation bubble (if exists)
        if (interpretation.isNotEmpty()) {
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.LightGray,
                delay = 100,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Text(
                    text = interpretation,
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppColors.ZodiacText,
                    lineHeight = OrbitText24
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
                color = OrbitNoteWarmBg,
                delay = if (interpretation.isNotEmpty()) 200 else 100,
                straightEdgeOnLeft = if (interpretation.isNotEmpty()) true else false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace10)) {
                    Text(
                        text = "📋 Example",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = OrbitNoteWarmTitle
                    )
                    Text(
                        text = example,
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrbitNoteWarmText,
                        lineHeight = OrbitText22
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
                color = AppColors.Bubbles.PaleGreen,
                delay = if (example.isNotEmpty()) 300 else if (interpretation.isNotEmpty()) 200 else 100,
                straightEdgeOnLeft = if (example.isNotEmpty()) false else if (interpretation.isNotEmpty()) true else false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace12)) {
                    Text(
                        text = "💫 Personality Traits",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = OrbitPositiveTitle
                    )
                    PersonalityTraitsChips(
                        traits = traits,
                        isDignified = isHarmoniousAspect
                    )
                }
            }
        }
    }
}
