package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors

/**
 * Personality trait bubble components used across dignity and neutral placements
 */

/**
 * Personality Traits Bubble
 * Shows personality traits in chip format
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PersonalityTraitsBubble(
    traits: List<String>,
    delay: Int,
    straightEdgeOnLeft: Boolean,
    dialogVisible: Boolean,
    isDignified: Boolean = true
) {
    if (traits.isEmpty()) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = AppColors.Bubbles.PaleGreen,
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = dialogVisible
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
                isDignified = isDignified
            )
        }
    }
}

/**
 * Personality Traits Chips - Shared component for rendering personality trait chips
 * Can be used standalone without the bubble wrapper
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PersonalityTraitsChips(
    traits: List<String>,
    isDignified: Boolean = true,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        traits.forEach { trait ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (isDignified) {
                    Color(0xFFB8E6C0) // Pastel mint green
                } else {
                    AppColors.Bubbles.LightTeal // Light teal/emerald green (lighter shade)
                },
                tonalElevation = 2.dp
            ) {
                Text(
                    text = trait,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = if (isDignified) {
                        Color(0xFF1B5E20) // Deep forest green
                    } else {
                        Color(0xFF065F46) // Darker emerald green
                    },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}
