@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.career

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

// ═════════════════════════════════════════════════════════════════════════════
// CORE CAREER CARDS
// Career Overview, Earth Triangle, Career Ruler, Importance Badge
// ═════════════════════════════════════════════════════════════════════════════

// ── Importance Badge Component ──────────────────────────────────────────

@Composable
internal fun ImportanceBadge(
    importance: ImportanceLevel,
    modifier: Modifier = Modifier
) {
    val (text, color) = when (importance) {
        ImportanceLevel.CRITICAL -> "CRITICAL" to Color(0xFFD32F2F)
        ImportanceLevel.MAJOR -> "MAJOR" to Color(0xFF1976D2)
        ImportanceLevel.SUPPORTING -> "SUPPORTING" to Color(0xFF388E3C)
        ImportanceLevel.CONTEXTUAL -> "CONTEXT" to Color(0xFF757575)
    }

    Surface(
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.12f),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

internal enum class ImportanceLevel {
    CRITICAL, MAJOR, SUPPORTING, CONTEXTUAL
}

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

            HorizontalDivider(color = elementColor.copy(alpha = 0.15f))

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
                color = MaterialTheme.colorScheme.surfaceContainerLow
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

@Composable
private fun HouseRow(
    houseNumber: Int,
    title: String,
    sign: String,
    element: String,
    planetCount: Int,
    description: String,
    isHighlighted: Boolean = false
) {
    val signColor = getSignColor(sign)
    val bgColor = if (isHighlighted) signColor.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceContainerLow

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = bgColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = signColor.copy(alpha = 0.2f),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "$houseNumber",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = signColor
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (isHighlighted) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = signColor.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "★ Key",
                                style = MaterialTheme.typography.labelSmall,
                                color = signColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = signColor.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = sign,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = signColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (planetCount > 0) {
                        Text(
                            text = "$planetCount planet${if (planetCount > 1) "s" else ""}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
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
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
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

                    Column {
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

// ── Helper Components ───────────────────────────────────────────────────

@Composable
internal fun InfoColumn(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

internal fun ordinalSuffix(number: Int): String = when (number) {
    1 -> "st"
    2 -> "nd"
    3 -> "rd"
    else -> "th"
}

// Color helpers
internal fun getElementColor(element: String): Color = when (element) {
    "Fire" -> Color(0xFFE53935)
    "Earth" -> Color(0xFF43A047)
    "Air" -> Color(0xFF1E88E5)
    "Water" -> Color(0xFF00897B)
    else -> Color(0xFF757575)
}

internal fun getSignColor(sign: String): Color = when (sign.lowercase()) {
    "aries" -> Color(0xFFE53935)
    "taurus" -> Color(0xFF43A047)
    "gemini" -> Color(0xFFFFB300)
    "cancer" -> Color(0xFF00897B)
    "leo" -> Color(0xFFE53935)
    "virgo" -> Color(0xFF43A047)
    "libra" -> Color(0xFF1E88E5)
    "scorpio" -> Color(0xFF00897B)
    "sagittarius" -> Color(0xFFFFB300)
    "capricorn" -> Color(0xFF43A047)
    "aquarius" -> Color(0xFF1E88E5)
    "pisces" -> Color(0xFF00897B)
    else -> Color(0xFF757575)
}

internal fun getPlanetColor(planet: String): Color = when (planet.lowercase()) {
    "sun" -> Color(0xFFFFA000)
    "moon" -> Color(0xFF78909C)
    "mercury" -> Color(0xFF8D6E63)
    "venus" -> Color(0xFFEC407A)
    "mars" -> Color(0xFFE53935)
    "jupiter" -> Color(0xFF7E57C2)
    "saturn" -> Color(0xFF5D4037)
    "uranus" -> Color(0xFF26C6DA)
    "neptune" -> Color(0xFF5C6BC0)
    "pluto" -> Color(0xFF8E24AA)
    else -> Color(0xFF757575)
}
