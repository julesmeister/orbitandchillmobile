package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors

/**
 * Bubble components for neutral placements (no dignity)
 */

/**
 * Sign Interpretation Bubble
 * Shows the planet-in-sign interpretation for neutral placements
 */
@Composable
fun SignInterpretationBubble(
    planetName: String,
    signName: String,
    longitude: Double,
    house: Int,
    signInterpretation: String,
    hasInterpretation: Boolean,
    dialogVisible: Boolean
) {
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = if (hasInterpretation) AppColors.Bubbles.LightPurple else AppColors.Bubbles.LightOrange,
        delay = 100,
        straightEdgeOnLeft = true,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "$planetName in $signName",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (hasInterpretation) Color(0xFF6B21A8) else Color(0xFF78350F)
            )
            Text(
                text = if (hasInterpretation) {
                    signInterpretation
                } else {
                    "$planetName is in $signName at ${String.format("%.2f", longitude % 30)}° in house $house. This placement combines $planetName's energy with $signName's characteristics.\n\nDetailed interpretation coming soon! For now, check the personality traits below to understand this placement."
                },
                style = MaterialTheme.typography.bodyLarge,
                color = if (hasInterpretation) AppColors.ZodiacText else Color(0xFF78350F),
                lineHeight = 24.sp
            )
        }
    }
}
