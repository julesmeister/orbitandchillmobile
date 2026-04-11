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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.CareerResult
import com.julesmeister.orbitandchill.service.CareerPathScore
import com.julesmeister.orbitandchill.service.WorkEnvironmentScore
import com.julesmeister.orbitandchill.service.ElementalBalance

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
            // Header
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

                // Dominant element badge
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

            // Key indicators row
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

            // Summary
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

            // House 2
            HouseRow(
                houseNumber = 2,
                title = "Finances & Values",
                sign = house2Sign,
                element = house2Element,
                planetCount = house2Planets,
                description = "How you earn and what you value most"
            )

            // House 6
            HouseRow(
                houseNumber = 6,
                title = "Daily Work & Service",
                sign = house6Sign,
                element = house6Element,
                planetCount = house6Planets,
                description = "Your work environment and routines"
            )

            // House 10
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
            // House badge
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
    influenceScore: Float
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
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Planet icon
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

                Column(modifier = Modifier.weight(1f)) {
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

                // Influence score
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${(influenceScore * 100).toInt()}%",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = planetColor
                    )
                    Text(
                        text = "Influence",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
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

// ── Career Paths Card ─────────────────────────────────────────────────

@Composable
internal fun CareerPathsCard(
    careerPaths: List<CareerPathScore>
) {
    val accentColor = MaterialTheme.colorScheme.primary

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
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
                    color = accentColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Work,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Top Career Paths",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Best professional matches based on your chart",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            careerPaths.take(5).forEachIndexed { index, path ->
                CareerPathCard(
                    rank = index + 1,
                    careerType = path.careerType,
                    score = path.score,
                    description = path.description,
                    matchingFactors = path.matchingFactors,
                    accentColor = getPlanetColor(careerPathToPlanet(path.careerType))
                )
            }
        }
    }
}

private fun careerPathToPlanet(careerType: String): String {
    return when (careerType) {
        "Leadership", "Management" -> "Sun"
        "Entrepreneurship", "Engineering" -> "Mars"
        "Medicine", "Healthcare" -> "Moon"
        "Technology", "Analytics" -> "Mercury"
        "Arts", "Design", "Fashion" -> "Venus"
        "Law", "Higher Education" -> "Jupiter"
        "Corporate", "Research" -> "Saturn"
        "Innovation", "Science" -> "Uranus"
        "Film", "Music", "Spirituality" -> "Neptune"
        "Psychology", "Investigation" -> "Pluto"
        else -> "Jupiter"
    }
}

// ── Elemental Balance Card ─────────────────────────────────────────────

@Composable
internal fun ElementalBalanceCard(
    elementalBalance: ElementalBalance
) {
    val elements = listOf(
        "Fire" to elementalBalance.fire,
        "Earth" to elementalBalance.earth,
        "Air" to elementalBalance.air,
        "Water" to elementalBalance.water
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = getElementColor(elementalBalance.dominantElement).copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = null,
                            tint = getElementColor(elementalBalance.dominantElement),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Elemental Balance",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Your elemental makeup shapes career preferences",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Element bars
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                elements.forEach { (element, percentage) ->
                    ElementBalanceBar(
                        element = element,
                        percentage = percentage,
                        isDominant = element == elementalBalance.dominantElement
                    )
                }
            }

            // Career implication
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = getElementColor(elementalBalance.dominantElement).copy(alpha = 0.12f)
            ) {
                Text(
                    text = elementalBalance.careerImplication,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                )
            }
        }
    }
}

// ── Work Environment Card ─────────────────────────────────────────────

@Composable
internal fun WorkEnvironmentCard(
    environment: WorkEnvironmentScore
) {
    val accentColor = MaterialTheme.colorScheme.secondary

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = accentColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Groups,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Work Environment Preferences",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "How you thrive in professional settings",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Progress bars
            EnvironmentDimensionCard(
                label = "Leadership Potential",
                score = environment.leadershipPotential,
                lowLabel = "Supportive",
                highLabel = "Leading",
                color = Color(0xFFFF9800)
            )

            EnvironmentDimensionCard(
                label = "Teamwork Orientation",
                score = environment.teamworkOrientation,
                lowLabel = "Independent",
                highLabel = "Collaborative",
                color = Color(0xFF29B6F6)
            )

            EnvironmentDimensionCard(
                label = "Need for Independence",
                score = environment.independenceNeed,
                lowLabel = "Guided",
                highLabel = "Autonomous",
                color = Color(0xFF7E57C2)
            )

            EnvironmentDimensionCard(
                label = "Structure Preference",
                score = environment.structurePreference,
                lowLabel = "Flexible",
                highLabel = "Organized",
                color = Color(0xFF66BB6A)
            )

            EnvironmentDimensionCard(
                label = "Creativity Need",
                score = environment.creativityNeed,
                lowLabel = "Procedural",
                highLabel = "Innovative",
                color = Color(0xFFEC407A)
            )

            EnvironmentDimensionCard(
                label = "Social Interaction",
                score = environment.socialInteraction,
                lowLabel = "Reserved",
                highLabel = "Engaged",
                color = Color(0xFFAB47BC)
            )
        }
    }
}

// ── Work Style Card ───────────────────────────────────────────────────

@Composable
internal fun WorkStyleCard(
    primaryStyle: String,
    secondaryStyle: String,
    description: String,
    idealRoles: List<String>
) {
    val accentColor = when (primaryStyle) {
        "Initiator" -> Color(0xFFEF5350)
        "Builder" -> Color(0xFF66BB6A)
        "Thinker" -> Color(0xFF29B6F6)
        "Nurturer" -> Color(0xFF7E57C2)
        else -> MaterialTheme.colorScheme.primary
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = accentColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Work Style Analysis",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "$primaryStyle with $secondaryStyle qualities",
                        style = MaterialTheme.typography.bodySmall,
                        color = accentColor,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )

            // Ideal roles
            if (idealRoles.isNotEmpty()) {
                Text(
                    text = "Ideal roles for you:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    idealRoles.forEach { role ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = accentColor.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = role,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

// ── Strengths & Challenges Card ───────────────────────────────────────

@Composable
internal fun StrengthsAndChallengesCard(
    strengths: List<String>,
    challenges: List<String>
) {
    val strengthColor = Color(0xFF2E7D32)
    val challengeColor = Color(0xFFC62828)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Strengths
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = strengthColor.copy(alpha = 0.15f),
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "✓",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = strengthColor
                            )
                        }
                    }
                    Text(
                        text = "Career Strengths",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = strengthColor
                    )
                }

                strengths.forEach { strength ->
                    BulletItem(text = strength, accentColor = strengthColor)
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceContainerHighest)

            // Challenges
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = challengeColor.copy(alpha = 0.12f),
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "!",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = challengeColor
                            )
                        }
                    }
                    Text(
                        text = "Areas for Growth",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = challengeColor
                    )
                }

                challenges.forEach { challenge ->
                    BulletItem(text = challenge, accentColor = challengeColor)
                }
            }
        }
    }
}

@Composable
private fun BulletItem(text: String, accentColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            shape = CircleShape,
            color = accentColor.copy(alpha = 0.12f),
            modifier = Modifier.size(20.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "•",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    textAlign = TextAlign.Center
                )
            }
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
    }
}

// ── Action Steps Card ──────────────────────────────────────────────────

@Composable
internal fun ActionStepsCard(
    actionSteps: List<String>
) {
    val accentColor = Color(0xFF1976D2)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = accentColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(
                    text = "Career Action Steps",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = accentColor
                )
            }

            actionSteps.forEachIndexed { index, step ->
                NumberedItem(number = index + 1, text = step, accentColor = accentColor)
            }
        }
    }
}

@Composable
private fun NumberedItem(number: Int, text: String, accentColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            shape = CircleShape,
            color = accentColor.copy(alpha = 0.15f),
            modifier = Modifier.size(24.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "$number",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            }
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
    }
}

// ── Stellium Card (if applicable) ─────────────────────────────────────

@Composable
internal fun StelliumCard(
    planets: List<String>,
    house: Int,
    description: String,
    careerImpact: Float
) {
    val accentColor = Color(0xFFAB47BC)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = accentColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Planetary Concentration",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${planets.size} planets in ${house}${ordinalSuffix(house)} house",
                        style = MaterialTheme.typography.bodySmall,
                        color = accentColor,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Planet chips
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                planets.forEach { planet ->
                    val planetColor = getPlanetColor(planet)
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = planetColor.copy(alpha = 0.15f)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = planetColor.copy(alpha = 0.3f),
                                modifier = Modifier.size(6.dp)
                            ) {}
                            Text(
                                text = planet,
                                style = MaterialTheme.typography.labelSmall,
                                color = planetColor,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            CareerProgressBar(
                label = "Career Impact",
                score = careerImpact,
                color = accentColor
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
            )
        }
    }
}
