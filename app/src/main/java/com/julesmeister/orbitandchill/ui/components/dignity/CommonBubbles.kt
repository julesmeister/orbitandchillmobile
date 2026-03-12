package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.service.HouseRulershipService
import com.julesmeister.orbitandchill.service.HouseInterpretationService
import com.julesmeister.orbitandchill.service.MoonPhaseInterpretationService
import com.julesmeister.orbitandchill.service.VedicMoonHealthService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble

/**
 * Common bubble components used across dignity and neutral placements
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
        color = Color(0xFFE8F5E9),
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
 * House Rulership Bubble
 * Shows which houses the planet rules and their significance
 */
@Composable
fun HouseRulershipBubble(
    planetName: String,
    rulesHouses: List<Int>,
    houses: List<HousePosition>,
    delay: Int,
    straightEdgeOnLeft: Boolean,
    dialogVisible: Boolean
) {
    if (rulesHouses.isEmpty()) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFD1FAE5), // Light teal/emerald
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "👑 House Rulership",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF065F46)
            )
            Text(
                text = HouseRulershipService.getRulershipDescription(planetName, houses) ?: "",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF047857),
                lineHeight = 22.sp
            )
            rulesHouses.forEach { houseNum ->
                val interpretation = HouseRulershipService.getRulershipInterpretation(planetName, houseNum)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF047857),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = interpretation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF065F46),
                        modifier = Modifier.weight(1f),
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

/**
 * House Placement Bubble
 * Shows the house the planet is located in and its interpretation
 */
@Composable
fun HousePlacementBubble(
    planetName: String,
    house: Int,
    delay: Int,
    straightEdgeOnLeft: Boolean,
    dialogVisible: Boolean
) {
    if (house < 1 || house > 12) return

    val houseInterpretation = HouseInterpretationService.getPlanetInHouseInterpretation(
        planetName.lowercase(),
        house
    )

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFFCE7F3), // Light pink
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "🏠 ${getHouseOrdinal(house)} House Placement",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF831843)
            )
            Text(
                text = "${planetName.replaceFirstChar { it.uppercase() }} in the ${getHouseOrdinal(house)} house",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF9F1239),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )
            Text(
                text = houseInterpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF881337),
                lineHeight = 22.sp
            )
        }
    }
}

/**
 * Helper function to convert house number to ordinal string
 */
private fun getHouseOrdinal(house: Int): String {
    return when (house) {
        1 -> "1st"
        2 -> "2nd"
        3 -> "3rd"
        else -> "${house}th"
    }
}

/**
 * Vedic Moon Health Bubble
 * Shows Vedic medical astrology interpretation for Moon placement by house
 */
@Composable
fun VedicMoonHealthBubble(
    house: Int,
    delay: Int,
    straightEdgeOnLeft: Boolean,
    dialogVisible: Boolean
) {
    val healthInterpretation = VedicMoonHealthService.getMoonHealthInterpretation(house)

    if (healthInterpretation == null) return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFDCFCE7), // Light green/medical
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Section title
            Text(
                text = "🔮 Vedic Medical Astrology",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF166534)
            )

            // Body area highlight
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF10B981).copy(alpha = 0.15f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🔍 Sensitive Body Area",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF047857)
                    )
                    Text(
                        text = healthInterpretation.bodyArea,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF064E3B)
                    )
                }
            }

            // Sensitivity description
            Text(
                text = healthInterpretation.sensitivity,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF065F46),
                lineHeight = 22.sp
            )

            // Common symptoms
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFFED7AA).copy(alpha = 0.3f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "⚠️ Common Stress Symptoms",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706)
                    )
                    Text(
                        text = healthInterpretation.symptoms,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF92400E),
                        lineHeight = 20.sp
                    )
                }
            }

            // Healing approach
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFDDD6FE).copy(alpha = 0.5f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "✨ Healing Approach",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6D28D9)
                    )
                    Text(
                        text = healthInterpretation.healingApproach,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF5B21B6),
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

/**
 * Birth Moon Phase Bubble
 * Shows the natal moon phase interpretation for Moon placements
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BirthMoonPhaseBubble(
    sunLongitude: Double,
    moonLongitude: Double,
    delay: Int,
    straightEdgeOnLeft: Boolean,
    dialogVisible: Boolean
) {
    val (phaseName, emoji) = MoonPhaseInterpretationService.getBirthPhaseFromLongitudes(sunLongitude, moonLongitude)
    val interpretation = MoonPhaseInterpretationService.getInterpretation(phaseName) ?: return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFEDE9FE), // Light lavender
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Title
            Text(
                text = "$emoji Birth Moon Phase: ${interpretation.phaseName}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4C1D95)
            )

            // Subtitle
            Text(
                text = interpretation.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF6D28D9),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )

            // Overview
            Text(
                text = interpretation.overview,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5B21B6),
                lineHeight = 22.sp
            )

            // Personality
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF8B5CF6).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🪞 Personality",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6D28D9)
                    )
                    Text(
                        text = interpretation.personality,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF4C1D95),
                        lineHeight = 20.sp
                    )
                }
            }

            // Strengths
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF10B981).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "✨ Strengths",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF047857)
                    )
                    interpretation.strengths.forEach { strength ->
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "•",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF047857),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strength,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF065F46),
                                lineHeight = 18.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Challenges
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF59E0B).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "⚡ Challenges",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706)
                    )
                    interpretation.challenges.forEach { challenge ->
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "•",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFD97706),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = challenge,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF92400E),
                                lineHeight = 18.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Life Theme
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF3B82F6).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🌀 Life Theme",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1D4ED8)
                    )
                    Text(
                        text = interpretation.lifeTheme,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1E3A8A),
                        lineHeight = 20.sp
                    )
                }
            }

            // Soul Purpose
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFDDD6FE).copy(alpha = 0.5f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🔮 Soul Purpose",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6D28D9)
                    )
                    Text(
                        text = interpretation.soulPurpose,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF5B21B6),
                        lineHeight = 20.sp
                    )
                }
            }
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
                    Color(0xFFD1FAE5) // Light teal/emerald green (lighter shade)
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
