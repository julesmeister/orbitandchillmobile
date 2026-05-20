package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.NatalInsightsService
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

// ═════════════════════════════════════════════════════════════════════════════
// PLANETARY JOYS CARD
// Traditional astrology feature showing planets in their houses of joy
// Based on 3rd House and 5th House podcast episodes
// ═════════════════════════════════════════════════════════════════════════════

@Composable
fun PlanetaryJoysCard(
    planetaryJoys: List<NatalInsightsService.PlanetaryJoy>
) {
    if (planetaryJoys.isEmpty()) return

    val joysColor = Color(0xFF00897B)
    val inJoyColor = Color(0xFF388E3C)
    val notInJoyColor = Color(0xFF757575)

    // Count planets in their joy
    val planetsInJoy = planetaryJoys.count { it.isInHouseOfJoy }
    val hasPlanetsInJoy = planetsInJoy > 0

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (hasPlanetsInJoy) joysColor.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = joysColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = joysColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Planetary Joys",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (hasPlanetsInJoy) {
                            "$planetsInJoy of ${planetaryJoys.size} planets in houses of joy"
                        } else {
                            "Traditional planetary placements"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Summary explanation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = OrbitCardBg
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "What are Planetary Joys?",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = joysColor
                    )
                    Text(
                        text = "In traditional astrology, each planet has a 'house of joy' where it functions especially well. When a planet is in its joy, its natural qualities flow more easily.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                    )
                }
            }

            // Individual planet joys
            planetaryJoys.forEach { joy ->
                val planetColor = when (joy.planet) {
                    "Sun" -> Color(0xFFFFA000)
                    "Moon" -> Color(0xFF9E9E9E)
                    "Mercury" -> Color(0xFF00ACC1)
                    "Venus" -> Color(0xFFE91E63)
                    "Mars" -> Color(0xFFD32F2F)
                    "Jupiter" -> Color(0xFF7B1FA2)
                    "Saturn" -> Color(0xFF455A64)
                    else -> joysColor
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (joy.isInHouseOfJoy) inJoyColor.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Planet icon
                        Surface(
                            shape = CircleShape,
                            color = planetColor.copy(alpha = 0.18f),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = getPlanetIcon(joy.planet),
                                    contentDescription = null,
                                    tint = planetColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        // Planet info
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = joy.planet,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (joy.isInHouseOfJoy) {
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = inJoyColor.copy(alpha = 0.2f)
                                    ) {
                                        Text(
                                            text = "IN JOY",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = inJoyColor,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                            Text(
                                text = if (joy.isInHouseOfJoy) {
                                    "Rejoices in House ${joy.houseOfJoy} ✓"
                                } else {
                                    "In House ${joy.houseActuallyIn} (joys in House ${joy.houseOfJoy})"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (joy.isInHouseOfJoy) inJoyColor else notInJoyColor,
                                fontWeight = if (joy.isInHouseOfJoy) FontWeight.Medium else FontWeight.Normal
                            )
                            Text(
                                text = if (joy.isInHouseOfJoy) joy.manifestation else joy.joyMeaning,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                            )
                        }
                    }
                }
            }

            // Joy scheme reference
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = joysColor.copy(alpha = 0.05f)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "The Joy Scheme (Traditional)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = joysColor
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("☉ Sun → 9th", style = MaterialTheme.typography.bodySmall, color = Color(0xFFFFA000))
                            Text("☽ Moon → 3rd", style = MaterialTheme.typography.bodySmall, color = Color(0xFF9E9E9E))
                            Text("☿ Mercury → 1st", style = MaterialTheme.typography.bodySmall, color = Color(0xFF00ACC1))
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("♀ Venus → 5th", style = MaterialTheme.typography.bodySmall, color = Color(0xFFE91E63))
                            Text("♂ Mars → 6th", style = MaterialTheme.typography.bodySmall, color = Color(0xFFD32F2F))
                            Text("♃ Jupiter → 11th", style = MaterialTheme.typography.bodySmall, color = Color(0xFF7B1FA2))
                        }
                    }
                    Text(
                        text = "♄ Saturn → 12th",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF455A64),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun getPlanetIcon(planet: String): androidx.compose.ui.graphics.vector.ImageVector {
    return when (planet) {
        "Sun" -> Icons.Default.WbSunny
        "Moon" -> Icons.Default.Nightlight
        "Mercury" -> Icons.Default.Speed
        "Venus" -> Icons.Default.Favorite
        "Mars" -> Icons.Default.FlashOn
        "Jupiter" -> Icons.Default.AutoAwesome
        "Saturn" -> Icons.Default.AccountBalance
        else -> Icons.Default.Star
    }
}
