package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import com.julesmeister.orbitandchill.ui.components.dignity.PersonalityTraitsChips
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Scrollable content area for the TransitAspectDialog, containing
 * interpretation, score, characteristics, and personality traits bubbles.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TransitAspectDialogContent(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    interpretation: String,
    score: Int,
    traits: List<String>,
    visible: Boolean
) {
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
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "🌟 Transit Meaning",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.ZodiacText
                    )
                    Text(
                        text = interpretation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = AppColors.ZodiacText,
                        lineHeight = 24.sp
                    )
                }
            }
        }

        // Score explanation bubble
        if (score != 0) {
            TransitScoreBubble(
                transitAspect = transitAspect,
                score = score,
                visible = visible
            )
        }

        // Transit characteristics bubble
        TransitCharacteristicsBubble(
            transitAspect = transitAspect,
            score = score,
            visible = visible
        )

        // Personality traits influenced by transit bubble
        if (traits.isNotEmpty()) {
            val isHarmoniousAspect = score > 0 || transitAspect.aspectType.lowercase() in listOf("trine", "sextile")

            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFE8F5E9),
                delay = if (score != 0) 400 else 300,
                straightEdgeOnLeft = if (score != 0) true else false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "💫 Traits Influenced by This Transit",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E20)
                    )
                    Text(
                        text = "This transit temporarily activates or challenges these aspects of your personality:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF2E7D32),
                        lineHeight = 20.sp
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

/**
 * Bubble showing the transit significance score with detailed explanation
 */
@Composable
fun TransitScoreBubble(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    score: Int,
    visible: Boolean
) {
    val isHarmonious = score > 0
    val scoreExplanation = buildString {
        append("This transit scores ")
        if (isHarmonious) {
            append("+$score points, indicating a harmonious influence. ")
        } else {
            append("$score points, indicating a challenging influence. ")
        }

        // Explain scoring factors
        append("The score is based on: ")

        // 1. Aspect type
        val aspectTypeExplanation = when (transitAspect.aspectType.lowercase()) {
            "conjunction" -> "Conjunction is a powerful merging aspect"
            "trine" -> "Trine is a strong harmonious aspect"
            "sextile" -> "Sextile is a moderate harmonious aspect"
            "square" -> "Square is a strong challenging aspect"
            "opposition" -> "Opposition is a very strong polarizing aspect"
            else -> "This aspect type has ${if (isHarmonious) "harmonious" else "challenging"} energy"
        }
        append("(1) $aspectTypeExplanation. ")

        // 2. Orb tightness
        val orbTightness = if (transitAspect.orb < 1.0) {
            "The orb is very tight (${String.format("%.1f", transitAspect.orb)}°), making it especially significant"
        } else if (transitAspect.orb < 3.0) {
            "The orb is quite tight (${String.format("%.1f", transitAspect.orb)}°), giving it strong influence"
        } else if (transitAspect.orb < 6.0) {
            "The orb is moderate (${String.format("%.1f", transitAspect.orb)}°), with noticeable influence"
        } else {
            "The orb is wide (${String.format("%.1f", transitAspect.orb)}°), giving it gentler influence"
        }
        append("(2) $orbTightness. ")

        // 3. Applying/Separating bonus
        if (transitAspect.applying) {
            append("(3) This aspect is applying (building toward exact), which makes it stronger and more noticeable in your life.")
        } else {
            append("(3) This aspect is separating (moving away from exact), so its influence is waning.")
        }
    }

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = if (isHarmonious) Color(0xFFD4F4DD) else Color(0xFFFFE4D6),
        delay = 200,
        straightEdgeOnLeft = true,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isHarmonious) "+$score" else "$score",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isHarmonious) Color(0xFF0A5D2E) else Color(0xFF92400E)
                )
                Text(
                    text = if (isHarmonious) "✨ Transit Significance Score" else "⚡ Transit Significance Score",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isHarmonious) Color(0xFF0A5D2E) else Color(0xFF92400E)
                )
            }
            Text(
                text = scoreExplanation,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isHarmonious) Color(0xFF0F4C2A) else Color(0xFF7C2D12),
                lineHeight = 22.sp
            )
        }
    }
}

/**
 * Bubble showing transit characteristics (planets, aspect type, status, duration)
 */
@Composable
fun TransitCharacteristicsBubble(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    score: Int,
    visible: Boolean
) {
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFE0F2FE),
        delay = if (score != 0) 300 else 200,
        straightEdgeOnLeft = if (score != 0) false else true,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "⏱️ Transit Characteristics",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0C4A6E)
            )
            Text(
                text = "• Transiting Planet: ${transitAspect.transitingPlanet.capitalizedFirst()} (currently in the sky)",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF075985),
                lineHeight = 22.sp
            )
            Text(
                text = "• Natal Planet: ${transitAspect.natalPlanet.capitalizedFirst()} (your birth chart)",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF075985),
                lineHeight = 22.sp
            )
            Text(
                text = "• Aspect Type: ${transitAspect.aspectType.capitalizedFirst()}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF075985),
                lineHeight = 22.sp
            )
            Text(
                text = "• Status: ${if (transitAspect.applying) "Building toward exact" else "Moving away from exact"}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF075985),
                lineHeight = 22.sp
            )
            // Add transit duration info
            Text(
                text = "• Duration: ${com.julesmeister.orbitandchill.service.TransitInterpretationService.getTransitDuration(transitAspect.transitingPlanet)}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF075985),
                lineHeight = 22.sp
            )
        }
    }
}
