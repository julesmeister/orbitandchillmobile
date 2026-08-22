package com.julesmeister.orbitandchill.ui.components.aspectdialog

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.OrbitPositiveBubbleBg
import com.julesmeister.orbitandchill.ui.components.OrbitPositiveDeep
import com.julesmeister.orbitandchill.ui.components.OrbitPositiveStrong
import com.julesmeister.orbitandchill.ui.components.OrbitSpace10
import com.julesmeister.orbitandchill.ui.components.OrbitSpace8
import com.julesmeister.orbitandchill.ui.components.OrbitText22
import com.julesmeister.orbitandchill.ui.components.OrbitWarningBubbleBg
import com.julesmeister.orbitandchill.ui.components.OrbitWarningStrong
import com.julesmeister.orbitandchill.ui.components.OrbitWarningText
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Score explanation bubble showing aspect significance breakdown.
 * Displays the aspect score with a detailed explanation of scoring factors:
 * aspect type, orb tightness, and planets involved.
 */
@Composable
fun AspectScoreBubble(
    aspect: ChartAspect,
    score: Int,
    interpretation: String,
    visible: Boolean
) {
    val isHarmonious = score > 0
    val scoreExplanation = buildString {
        append("This aspect scores ")
        if (isHarmonious) {
            append("+$score points, indicating a harmonious influence. ")
        } else {
            append("$score points, indicating a challenging influence. ")
        }

        // Explain scoring factors
        append("The score is based on: ")

        // 1. Aspect type
        val aspectTypeExplanation = when (aspect.aspect.lowercase()) {
            "conjunction" -> "Conjunction is a powerful merging aspect"
            "trine" -> "Trine is a strong harmonious aspect"
            "sextile" -> "Sextile is a moderate harmonious aspect"
            "square" -> "Square is a strong challenging aspect"
            "opposition" -> "Opposition is a very strong polarizing aspect"
            "quincunx" -> "Quincunx is a mild challenging aspect"
            else -> "This aspect type has ${if (isHarmonious) "harmonious" else "challenging"} energy"
        }
        append("(1) $aspectTypeExplanation. ")

        // 2. Orb tightness
        val orbTightness = if (aspect.orb < 1.0) {
            "The orb is very tight (${String.format("%.1f", aspect.orb)}°), making it especially significant"
        } else if (aspect.orb < 3.0) {
            "The orb is quite tight (${String.format("%.1f", aspect.orb)}°), giving it strong influence"
        } else if (aspect.orb < 6.0) {
            "The orb is moderate (${String.format("%.1f", aspect.orb)}°), with noticeable influence"
        } else {
            "The orb is wide (${String.format("%.1f", aspect.orb)}°), giving it gentler influence"
        }
        append("(2) $orbTightness. ")

        // 3. Planets involved
        val isPersonalPlanet1 = aspect.planet1.lowercase() in listOf("sun", "moon", "mercury", "venus", "mars")
        val isPersonalPlanet2 = aspect.planet2.lowercase() in listOf("sun", "moon", "mercury", "venus", "mars")
        val planetSignificance = when {
            isPersonalPlanet1 && isPersonalPlanet2 -> "${aspect.planet1.capitalizedFirst()} and ${aspect.planet2.capitalizedFirst()} are both personal planets, making this highly relevant to your daily life and personality"
            isPersonalPlanet1 || isPersonalPlanet2 -> "One of these planets is a personal planet, giving this aspect personal significance"
            else -> "These outer planets create generational themes that manifest uniquely in your life"
        }
        append("(3) $planetSignificance.")
    }

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = if (isHarmonious) OrbitPositiveBubbleBg else OrbitWarningBubbleBg,
        delay = if (interpretation.isNotEmpty()) 200 else 100,
        straightEdgeOnLeft = if (interpretation.isNotEmpty()) true else false,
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
                    color = if (isHarmonious) OrbitPositiveStrong else OrbitWarningStrong
                )
                Text(
                    text = if (isHarmonious) "✨ Aspect Significance Score" else "⚡ Aspect Significance Score",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isHarmonious) OrbitPositiveStrong else OrbitWarningStrong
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
