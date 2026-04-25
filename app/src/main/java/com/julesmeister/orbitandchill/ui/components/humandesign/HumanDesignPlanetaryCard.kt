package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.GateActivation
import com.julesmeister.orbitandchill.service.humandesign.GateInterpretations

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN PLANETARY CARD
// Planetary imprint showing gates activated by each planet
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignPlanetaryCard(
    designGates: List<GateActivation>,
    personalityGates: List<GateActivation>
) {
    val planetaryColor = Color(0xFF8B5CF6) // Purple for planetary

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = planetaryColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            CardHeader(
                icon = {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = planetaryColor,
                        modifier = Modifier.size(22.dp)
                    )
                },
                title = "Planetary Imprint",
                subtitle = "How each planet activates your gates",
                importance = ImportanceLevel.SUPPORTING,
                accentColor = planetaryColor
            )

            // Explanation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Understanding Your Activation",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = planetaryColor
                    )
                    Text(
                        text = "Conscious (Personality) gates come from your birth moment — traits you recognize in yourself. " +
                               "Unconscious (Design) gates come from ~88 days before birth — what others see in you.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                    )
                }
            }

            // Planet activations
            val pMap = personalityGates.associateBy { it.planet }
            val dMap = designGates.associateBy { it.planet }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PLANET_ORDER.forEach { planetKey ->
                    val p = pMap[planetKey]
                    val d = dMap[planetKey]
                    if (p != null || d != null) {
                        val meta = PLANET_METADATA[planetKey] ?: return@forEach
                        PlanetItem(
                            planetKey = planetKey,
                            planetName = meta.name,
                            meaning = meta.meaning,
                            personalityGate = p,
                            designGate = d,
                            planetColor = meta.color
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PlanetItem(
    planetKey: String,
    planetName: String,
    meaning: String,
    personalityGate: GateActivation?,
    designGate: GateActivation?,
    planetColor: Color
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Planet header
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = planetColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = PLANET_SYMBOLS[planetKey] ?: "☉",
                            style = MaterialTheme.typography.titleMedium,
                            color = planetColor
                        )
                    }
                }
                Column {
                    Text(
                        text = planetName,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = meaning,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Gate activations
            if (personalityGate != null) {
                GateInfo(
                    type = "Conscious",
                    gate = personalityGate.gate,
                    isConscious = true,
                    accentColor = Color(0xFF9CA3AF)
                )
            }
            if (designGate != null) {
                GateInfo(
                    type = "Unconscious",
                    gate = designGate.gate,
                    isConscious = false,
                    accentColor = DESIGN_GATE_COLOR
                )
            }
        }
    }
}

@Composable
private fun GateInfo(
    type: String,
    gate: Int,
    isConscious: Boolean,
    accentColor: Color
) {
    val gateInfo = GateInterpretations.getGateInfo(gate)

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = accentColor.copy(alpha = 0.1f)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = accentColor.copy(alpha = 0.3f)
                ) {
                    Text(
                        text = type,
                        style = MaterialTheme.typography.labelSmall,
                        color = accentColor,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = "Gate $gate — ${gateInfo.name}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = gateInfo.theme,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
            )
            Text(
                text = gateInfo.advice,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
            )
        }
    }
}

// Planet data
private val PLANET_ORDER = listOf(
    "sun", "earth", "northnode", "southnode", "moon", "mercury",
    "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"
)

private val PLANET_SYMBOLS = mapOf(
    "sun" to "\u2609", "earth" to "\u2295", "northnode" to "\u260A",
    "southnode" to "\u260B", "moon" to "\u263D", "mercury" to "\u263F",
    "venus" to "\u2640", "mars" to "\u2642", "jupiter" to "\u2643",
    "saturn" to "\u2644", "uranus" to "\u2645", "neptune" to "\u2646",
    "pluto" to "\u2647"
)

private data class PlanetMeta(
    val name: String,
    val meaning: String,
    val color: Color
)

private val PLANET_METADATA = mapOf(
    "sun" to PlanetMeta("Sun", "Your life purpose shines when you express yourself authentically. You're most energized when following what truly lights you up.", Color(0xFFD97706)),
    "earth" to PlanetMeta("Earth", "You feel grounded when working with practical, tangible results. Your purpose is realized through real-world actions.", Color(0xFF059669)),
    "northnode" to PlanetMeta("North Node", "Your growth happens when you step into new directions. Trust the pull toward unfamiliar territory.", Color(0xFF7C3AED)),
    "southnode" to PlanetMeta("South Node", "You have natural talents from past patterns. Use these skills, but don't stay in your comfort zone.", Color(0xFF6D28D9)),
    "moon" to PlanetMeta("Moon", "Your emotional needs guide you. You thrive when environments honor what makes you feel safe and nurtured.", Color(0xFF6366F1)),
    "mercury" to PlanetMeta("Mercury", "You communicate best when you share what you genuinely understand. Your ideas flow naturally when you're curious.", Color(0xFF0891B2)),
    "venus" to PlanetMeta("Venus", "You're drawn to relationships and experiences that align with your values. Love what you do, and you'll do it well.", Color(0xFFDB2777)),
    "mars" to PlanetMeta("Mars", "Your energy is highest when you're taking action on what matters to you. Move before you overthink.", Color(0xFFDC2626)),
    "jupiter" to PlanetMeta("Jupiter", "Growth comes easily when you follow opportunities that expand your horizons. Say yes to what feels expansive.", Color(0xFF2563EB)),
    "saturn" to PlanetMeta("Saturn", "Your greatest strengths come from mastering challenges. What feels difficult now becomes your expertise later.", Color(0xFF4B5563)),
    "uranus" to PlanetMeta("Uranus", "You innovate when you break from tradition. Your unique perspective is valuable—don't conform just to fit in.", Color(0xFF0EA5E9)),
    "neptune" to PlanetMeta("Neptune", "Your imagination and intuition guide you best. Trust your dreams and creative visions even when they don't make logical sense.", Color(0xFF8B5CF6)),
    "pluto" to PlanetMeta("Pluto", "Deep transformation happens when you face your fears. Your power emerges from letting go of what no longer serves you.", Color(0xFF991B1B))
)
