package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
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
 * Content area for the TransitAspectDialog, containing
 * interpretation, score, characteristics, and personality traits bubbles.
 * Called inside BaseAnimatedDialog's content lambda (already scrollable).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ColumnScope.TransitAspectDialogContent(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    interpretation: String,
    score: Int,
    traits: List<String>,
    visible: Boolean
) {
    // Main interpretation bubble
    if (interpretation.isNotEmpty()) {
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = AppColors.Bubbles.LightGray,
            delay = 100,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace8)) {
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
                    lineHeight = OrbitText24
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
            color = AppColors.Bubbles.PaleGreen,
            delay = if (score != 0) 400 else 300,
            straightEdgeOnLeft = if (score != 0) true else false,
            dialogVisible = visible
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace12)) {
                Text(
                    text = "💫 Traits Influenced by This Transit",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = OrbitPositiveTitle
                )
                Text(
                    text = "This transit temporarily activates or challenges these aspects of your personality:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OrbitPositiveText,
                    lineHeight = OrbitText20
                )
                PersonalityTraitsChips(
                    traits = traits,
                    isDignified = isHarmoniousAspect
                )
            }
        }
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
        color = if (isHarmonious) AppColors.Bubbles.LightGreen else AppColors.Bubbles.LightOrange,
        delay = 200,
        straightEdgeOnLeft = true,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace10)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(OrbitSpace8),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isHarmonious) "+$score" else "$score",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isHarmonious) OrbitPositiveStrong else OrbitNoteWarmText
                )
                Text(
                    text = if (isHarmonious) "✨ Transit Significance Score" else "⚡ Transit Significance Score",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isHarmonious) OrbitPositiveStrong else OrbitNoteWarmText
                )
            }
            Text(
                text = scoreExplanation,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isHarmonious) OrbitPositiveDeep else OrbitWarningText,
                lineHeight = OrbitText22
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
        color = OrbitInfoBg,
        delay = if (score != 0) 300 else 200,
        straightEdgeOnLeft = if (score != 0) false else true,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace10)) {
            Text(
                text = "⏱️ Transit Characteristics",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = OrbitInfoTitle
            )
            Text(
                text = "• Transiting Planet: ${transitAspect.transitingPlanet.capitalizedFirst()} (currently in the sky)",
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitInfoText,
                lineHeight = OrbitText22
            )
            Text(
                text = "• Natal Planet: ${transitAspect.natalPlanet.capitalizedFirst()} (your birth chart)",
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitInfoText,
                lineHeight = OrbitText22
            )
            Text(
                text = "• Aspect Type: ${transitAspect.aspectType.capitalizedFirst()}",
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitInfoText,
                lineHeight = OrbitText22
            )
            Text(
                text = "• Status: ${if (transitAspect.applying) "Building toward exact" else "Moving away from exact"}",
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitInfoText,
                lineHeight = OrbitText22
            )
            // Add transit duration info
            Text(
                text = "• Duration: ${com.julesmeister.orbitandchill.service.TransitInterpretationService.getTransitDuration(transitAspect.transitingPlanet)}",
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitInfoText,
                lineHeight = OrbitText22
            )
        }
    }
}
