@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

// ═════════════════════════════════════════════════════════════════════════════
// MAIN CAREER CARDS
// CareerOverviewCard, EarthTriangleCard, CareerRulerCard
// ═════════════════════════════════════════════════════════════════════════════

// ── Career Overview Card ───────────────────────────────────────────────

@Composable
internal fun CareerOverviewCard(
    dominantElement: String,
    careerRuler: String,
    house10Sign: String,
    summary: String
) {
    val elementColor = getElementColor(dominantElement)
    val house10Color = getSignColor(house10Sign)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = elementColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Career Profile",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Based on your natal chart analysis",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = elementColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(52.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = dominantElement.first().toString(),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = elementColor
                        )
                    }
                }
            }

            WavyDivider(color = elementColor.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoColumn(
                    label = "Dominant Element",
                    value = dominantElement,
                    modifier = Modifier.weight(1f)
                )
                InfoColumn(
                    label = "Career Ruler",
                    value = careerRuler,
                    modifier = Modifier.weight(1f)
                )
                InfoColumn(
                    label = "10th House",
                    value = house10Sign,
                    modifier = Modifier.weight(1f)
                )
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = OrbitCardBg
            ) {
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                )
            }
        }
    }
}

// ── Earth Triangle Card (Houses 2, 6, 10) ────────────────────────────

@Composable
internal fun EarthTriangleCard(
    house2Sign: String,
    house2Element: String,
    house2Planets: Int,
    house6Sign: String,
    house6Element: String,
    house6Planets: Int,
    house10Sign: String,
    house10Element: String,
    house10Planets: Int
) {
    val earthColor = Color(0xFF66BB6A)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = earthColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = earthColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Business,
                            contentDescription = null,
                            tint = earthColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "The Earth Triangle",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Your professional foundation: Finances, Daily Work, and Career",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            HouseRow(
                houseNumber = 2,
                title = "Finances & Values",
                sign = house2Sign,
                element = house2Element,
                planetCount = house2Planets,
                description = "How you earn and what you value most"
            )

            HouseRow(
                houseNumber = 6,
                title = "Daily Work & Service",
                sign = house6Sign,
                element = house6Element,
                planetCount = house6Planets,
                description = "Your work environment and routines"
            )

            HouseRow(
                houseNumber = 10,
                title = "Career & Public Status",
                sign = house10Sign,
                element = house10Element,
                planetCount = house10Planets,
                description = "Your vocation and public reputation",
                isHighlighted = true
            )
        }
    }
}

// ── Career Ruler Card ──────────────────────────────────────────────────

@Composable
internal fun CareerRulerCard(
    rulerPlanet: String,
    modernRuler: String,
    rulerSign: String,
    rulerHouse: Int,
    rulerElement: String,
    interpretation: String,
    influenceScore: Float,
    importance: ImportanceLevel = ImportanceLevel.MAJOR
) {
    val planetColor = getPlanetColor(rulerPlanet)
    val isDifferentRuler = modernRuler != rulerPlanet

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = planetColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = planetColor.copy(alpha = 0.2f),
                        modifier = Modifier.size(52.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = planetColor,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }

                    Column(modifier = Modifier.weight(1f, fill = false)) {
                        Text(
                            text = "Career Ruler",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = if (isDifferentRuler) "$rulerPlanet / $modernRuler" else rulerPlanet,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "in $rulerSign",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = planetColor.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = "${rulerHouse}${ordinalSuffix(rulerHouse)} house",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = planetColor,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }

                ImportanceBadge(importance = importance)
            }

            Text(
                text = interpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )
        }
    }
}

