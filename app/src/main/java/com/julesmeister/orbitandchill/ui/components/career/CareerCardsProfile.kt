@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.career.CareerPathScore
import com.julesmeister.orbitandchill.service.career.CareerElementalProfile
import com.julesmeister.orbitandchill.service.career.WorkEnvironmentScore

// ═════════════════════════════════════════════════════════════════════════════
// CAREER PROFILE CARDS - Batch 2
// CareerPathsCard, ElementalBalanceCard, WorkEnvironmentCard, WorkStyleCard
// Lines 454-823 from original CareerCards.kt
// ═════════════════════════════════════════════════════════════════════════════

// ── Career Paths Card ─────────────────────────────────────────────────

@Composable
internal fun CareerPathsCard(
    careerPaths: List<CareerPathScore>
) {
    val accentColor = MaterialTheme.colorScheme.primary
    var showExpandedList by remember { mutableStateOf(false) }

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
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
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

                // More button
                TextButton(
                    onClick = { showExpandedList = true }
                ) {
                    Text(
                        text = "More",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Medium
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

    // Expanded career list dialog
    if (showExpandedList) {
        ExpandedCareerListDialog(
            careerPaths = careerPaths,
            onDismiss = { showExpandedList = false }
        )
    }
}

@Composable
private fun ExpandedCareerListDialog(
    careerPaths: List<CareerPathScore>,
    onDismiss: () -> Unit
) {
    val accentColor = MaterialTheme.colorScheme.primary

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Work,
                    contentDescription = null,
                    tint = accentColor
                )
                Text(
                    text = "All Career Paths",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(careerPaths.take(20)) { path ->
                    val index = careerPaths.indexOf(path)
                    CareerPathCardMinimal(
                        rank = index + 1,
                        careerType = path.careerType,
                        score = path.score,
                        matchingFactors = path.matchingFactors,
                        accentColor = getPlanetColor(careerPathToPlanet(path.careerType))
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
private fun CareerPathCardMinimal(
    rank: Int,
    careerType: String,
    score: Float,
    matchingFactors: List<String>,
    accentColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Rank
        Surface(
            shape = CircleShape,
            color = when (rank) {
                1 -> Color(0xFFFFD700).copy(alpha = 0.2f)
                2 -> Color(0xFFC0C0C0).copy(alpha = 0.2f)
                3 -> Color(0xFFCD7F32).copy(alpha = 0.2f)
                else -> accentColor.copy(alpha = 0.15f)
            },
            modifier = Modifier.size(28.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "$rank",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = when (rank) {
                        1 -> Color(0xFFB8860B)
                        2 -> Color(0xFF808080)
                        3 -> Color(0xFF8B4513)
                        else -> accentColor
                    }
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = careerType,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "${(score * 100).toInt()}% - ${matchingFactors.take(2).joinToString(", ")}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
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
    elementalProfile: CareerElementalProfile
) {
    val elements = listOf(
        "Fire" to elementalProfile.fire,
        "Earth" to elementalProfile.earth,
        "Air" to elementalProfile.air,
        "Water" to elementalProfile.water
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
                    color = getElementColor(elementalProfile.dominantElement).copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = null,
                            tint = getElementColor(elementalProfile.dominantElement),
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

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                elements.forEach { (element, percentage) ->
                    ElementBalanceBar(
                        element = element,
                        percentage = percentage,
                        isDominant = element == elementalProfile.dominantElement
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = getElementColor(elementalProfile.dominantElement).copy(alpha = 0.12f)
            ) {
                Text(
                    text = elementalProfile.careerImplication,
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
