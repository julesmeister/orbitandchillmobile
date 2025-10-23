package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.service.DignityInterpretations
import com.julesmeister.orbitandchill.service.SignInterpretationService
import com.julesmeister.orbitandchill.service.CelestialPointSignInterpretationService
import com.julesmeister.orbitandchill.service.HouseRulershipService
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation
import com.julesmeister.orbitandchill.ui.components.dignity.*

/**
 * Dignity Info Dialog - Modular version
 * Shows detailed information about a planet's dignity, sign placement, and house rulerships
 * Now split into smaller components for better maintainability
 */
@Composable
fun DignityInfoDialog(
    planet: PlanetPosition,
    dignity: DignityType?,
    houses: List<HousePosition> = emptyList(),
    onDismiss: () -> Unit
) {
    // Get data
    val rulesHouses = HouseRulershipService.getHousesRuled(planet.name, houses)
    val interpretation = if (dignity != null) {
        DignityInterpretations.getInterpretation(planet.name.lowercase(), dignity)
    } else null

    // Get traits - combine sign traits with house-based celestial point traits
    val signTraits = getQualityTraits(planet.name, planet.sign, dignity)
    val houseTraits = getCelestialPointHouseTraits(planet.name, planet.house)
    val traits = if (houseTraits.isNotEmpty()) {
        // For celestial points, combine both sign and house traits (unique traits only)
        (signTraits + houseTraits).distinct()
    } else {
        // For traditional planets, just use sign traits
        signTraits
    }

    // Animation state
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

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
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(100.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                when (dignity) {
                                    DignityType.DOMICILE -> Color(0xFF15803D)
                                    DignityType.EXALTATION -> Color(0xFF1E40AF)
                                    DignityType.DETRIMENT -> Color(0xFFB45309)
                                    DignityType.FALL -> Color(0xFF991B1B)
                                    null -> Color(0xFF6B21A8)
                                }.copy(alpha = 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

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
                                    when (dignity) {
                                        DignityType.DOMICILE -> Color(0xFF15803D)
                                        DignityType.EXALTATION -> Color(0xFF1E40AF)
                                        DignityType.DETRIMENT -> Color(0xFFB45309)
                                        DignityType.FALL -> Color(0xFF991B1B)
                                        null -> Color(0xFF6B21A8)
                                    }.copy(alpha = 0.95f),
                                    when (dignity) {
                                        DignityType.DOMICILE -> Color(0xFF15803D)
                                        DignityType.EXALTATION -> Color(0xFF1E40AF)
                                        DignityType.DETRIMENT -> Color(0xFFB45309)
                                        DignityType.FALL -> Color(0xFF991B1B)
                                        null -> Color(0xFF6B21A8)
                                    }.copy(alpha = 0.85f)
                                )
                            ),
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(32.dp)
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
                                text = "${planet.name.replaceFirstChar { it.uppercase() }} in ${planet.sign.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            if (dignity != null) {
                                Text(
                                    text = when (dignity) {
                                        DignityType.DOMICILE -> "✨ Domicile (Ruler)"
                                        DignityType.EXALTATION -> "⭐ Exaltation"
                                        DignityType.DETRIMENT -> "⚠️ Detriment"
                                        DignityType.FALL -> "🌙 Fall"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            } else {
                                Text(
                                    text = "Planet Information",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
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

                // Scrollable content with bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Show appropriate bubbles based on dignity
                    if (interpretation != null) {
                        DignifiedPlacementContent(interpretation, dignity, traits, planet, rulesHouses, houses, visible)
                    } else {
                        NeutralPlacementContent(planet, traits, rulesHouses, houses, visible)
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogHeader(
    planet: PlanetPosition,
    dignity: DignityType?,
    onClose: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(
                brush = Brush.horizontalGradient(
                    colors = when (dignity) {
                        DignityType.DOMICILE -> listOf(Color(0xFF10B981), Color(0xFF059669))
                        DignityType.EXALTATION -> listOf(Color(0xFF3B82F6), Color(0xFF2563EB))
                        DignityType.DETRIMENT -> listOf(Color(0xFFF59E0B), Color(0xFFD97706))
                        DignityType.FALL -> listOf(Color(0xFFEF4444), Color(0xFFDC2626))
                        null -> listOf(Color(0xFF8B5CF6), Color(0xFF7C3AED))
                    }
                )
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "${planet.name.replaceFirstChar { it.uppercase() }} in ${planet.sign.replaceFirstChar { it.uppercase() }}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                if (dignity != null) {
                    Text(
                        text = dignity.name.lowercase().replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(40.dp)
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
}

@Composable
private fun DignifiedPlacementContent(
    interpretation: DignityInterpretation,
    dignity: DignityType?,
    traits: List<String>,
    planet: PlanetPosition,
    rulesHouses: List<Int>,
    houses: List<HousePosition>,
    visible: Boolean
) {
    val isStrongDignity = dignity == DignityType.DOMICILE || dignity == DignityType.EXALTATION

    // Overview
    OverviewBubble(interpretation.overview, visible)

    if (isStrongDignity) {
        // Strong dignities: Strengths → How to Use → Examples → House Placement → Traits → Rulership
        StrengthsBubble(interpretation.strengths, visible)
        interpretation.howToUse?.let { HowToUseBubble(it, visible) }
    } else {
        // Weak dignities: Challenges → How to Work Around → Potential Strengths → Examples → House Placement → Traits → Rulership
        ChallengesBubble(interpretation.challenges ?: emptyList(), visible)
        interpretation.howToWorkAround?.let { HowToWorkAroundBubble(it, visible) }
        PotentialStrengthsBubble(interpretation.strengths, visible)
    }

    ExamplesBubble(
        interpretation.examples ?: emptyList(),
        delay = if (isStrongDignity) 400 else 500,
        visible
    )

    HousePlacementBubble(
        planet.name,
        planet.house,
        delay = if (isStrongDignity) 500 else 600,
        straightEdgeOnLeft = true,
        visible
    )

    PersonalityTraitsBubble(
        traits,
        delay = if (isStrongDignity) 600 else 700,
        straightEdgeOnLeft = false,
        visible,
        isDignified = true
    )

    HouseRulershipBubble(
        planet.name,
        rulesHouses,
        houses,
        delay = if (isStrongDignity) 700 else 800,
        straightEdgeOnLeft = true,
        visible
    )

    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun NeutralPlacementContent(
    planet: PlanetPosition,
    traits: List<String>,
    rulesHouses: List<Int>,
    houses: List<HousePosition>,
    visible: Boolean
) {
    // Check if this is Ascendant - use Rising Sign interpretations
    val isAscendant = planet.name.uppercase() == "ASCENDANT" || planet.name.uppercase() == "AC"
    val isCelestialPoint = CelestialPointSignInterpretationService.isCelestialPoint(planet.name)

    val signInterpretation = when {
        isAscendant -> {
            // Use Rising Sign interpretation for Ascendant
            com.julesmeister.orbitandchill.service.RisingSignInterpretationService.getRisingSignInterpretation(planet.sign.lowercase())
        }
        isCelestialPoint -> {
            CelestialPointSignInterpretationService.getInterpretation(
                planet.name.lowercase(),
                planet.sign.lowercase()
            )
        }
        else -> {
            SignInterpretationService.getInterpretation(
                planet.name.lowercase(),
                planet.sign.lowercase()
            )
        }
    }
    val hasInterpretation = !signInterpretation.startsWith("Interpretation not available") &&
                           !signInterpretation.contains("coming soon")

    SignInterpretationBubble(
        planet.name.replaceFirstChar { it.uppercase() },
        planet.sign.replaceFirstChar { it.uppercase() },
        planet.longitude,
        planet.house,
        signInterpretation,
        hasInterpretation,
        visible
    )

    HousePlacementBubble(
        planet.name,
        planet.house,
        delay = 200,
        straightEdgeOnLeft = false,
        visible
    )

    PersonalityTraitsBubble(
        traits,
        delay = 300,
        straightEdgeOnLeft = true,
        visible,
        isDignified = false
    )

    HouseRulershipBubble(
        planet.name,
        rulesHouses,
        houses,
        delay = 400,
        straightEdgeOnLeft = false,
        visible
    )

    Spacer(modifier = Modifier.height(16.dp))
}
