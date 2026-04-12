@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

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
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.ui.components.common.*

// ═════════════════════════════════════════════════════════════════════════════
// LOVE CARDS - Uses shared components from common.AnalysisCardComponents
// ═════════════════════════════════════════════════════════════════════════════

// ── Love Overview Card ──────────────────────────────────────────────────────

@Composable
internal fun LoveOverviewCard(
    venusSign: String,
    marsSign: String,
    moonSign: String,
    loveStyle: String,
    summary: String
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = loveColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OverviewCardHeader(
                title = "Love Profile",
                subtitle = "Your relationship style and needs",
                indicatorText = "♥",
                indicatorColor = loveColor
            )

            HorizontalDivider(color = loveColor.copy(alpha = 0.15f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoColumn(
                    label = "Venus (Love)",
                    value = venusSign,
                    icon = Icons.Default.Favorite,
                    color = getLovePlanetColor("Venus"),
                    modifier = Modifier.weight(1f)
                )
                InfoColumn(
                    label = "Mars (Desire)",
                    value = marsSign,
                    icon = Icons.Default.Whatshot,
                    color = getLovePlanetColor("Mars"),
                    modifier = Modifier.weight(1f)
                )
                InfoColumn(
                    label = "Moon (Needs)",
                    value = moonSign,
                    icon = Icons.Default.Nightlight,
                    color = getLovePlanetColor("Moon"),
                    modifier = Modifier.weight(1f)
                )
            }

            HighlightedText(
                text = summary.takeIf { it.isNotBlank() } ?: "Your love profile is being calculated based on your chart positions.",
                color = MaterialTheme.colorScheme.surfaceContainerLow
            )
        }
    }
}

// ── Venus Card ─────────────────────────────────────────────────────────────

@Composable
internal fun VenusCard(
    venusSign: String,
    venusHouse: Int,
    loveLanguage: String,
    attractionStyle: String,
    relationshipNeeds: String,
    giftGivingStyle: String
) {
    val venusColor = getLovePlanetColor("Venus")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = venusColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AnalysisCardHeader(
                title = "Venus - How You Love",
                subtitle = "$venusSign in ${venusHouse}${getOrdinalSuffix(venusHouse)} house",
                icon = Icons.Default.Favorite,
                color = venusColor
            )

            DetailSection("Your Love Language", loveLanguage)
            DetailSection("What Attracts You", attractionStyle)
            DetailSection("What You Need", relationshipNeeds)
            DetailSection("Gift Style", giftGivingStyle)
        }
    }
}

// ── Mars Card ─────────────────────────────────────────────────────────────

@Composable
internal fun MarsCard(
    marsSign: String,
    marsHouse: Int,
    desireStyle: String,
    pursuitApproach: String,
    sexualNature: String,
    conflictStyle: String
) {
    val marsColor = getLovePlanetColor("Mars")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = marsColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AnalysisCardHeader(
                title = "Mars - How You Pursue",
                subtitle = "$marsSign in ${marsHouse}${getOrdinalSuffix(marsHouse)} house",
                icon = Icons.Default.Whatshot,
                color = marsColor
            )

            DetailSection("Your Desire Style", desireStyle)
            DetailSection("How You Pursue", pursuitApproach)
            DetailSection("Passion Expression", sexualNature)
            DetailSection("Handling Conflict", conflictStyle)
        }
    }
}

// ── Moon Card ──────────────────────────────────────────────────────────────

@Composable
internal fun MoonCard(
    moonSign: String,
    moonHouse: Int,
    emotionalNeeds: String,
    securityNeeds: String,
    comfortLanguage: String,
    intimacyTriggers: List<String>
) {
    val moonColor = getLovePlanetColor("Moon")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = moonColor.copy(alpha = 0.12f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LoveCardHeader(
                title = "Moon - Emotional Needs",
                subtitle = "$moonSign in ${moonHouse}${getOrdinalSuffix(moonHouse)} house",
                icon = Icons.Default.Nightlight,
                color = moonColor
            )

            LoveDetailSection("Emotional Needs", emotionalNeeds)
            LoveDetailSection("Security Needs", securityNeeds)
            LoveDetailSection("Comfort Language", comfortLanguage)

            if (intimacyTriggers.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    intimacyTriggers.forEach { trigger ->
                        AnalysisChip(text = trigger, color = moonColor)
                    }
                }
            }
        }
    }
}

// ── House 7 Partnership Card ─────────────────────────────────────────────

@Composable
internal fun House7Card(
    sign: String,
    planets: List<String>,
    partnershipStyle: String,
    idealPartnerTraits: String,
    commitmentApproach: String,
    marriageIndications: String
) {
    val signColor = getLoveSignColor(sign)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = signColor.copy(alpha = 0.06f)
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
                    color = signColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.People,
                            contentDescription = null,
                            tint = signColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "7th House Partnerships",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "In $sign${if (planets.isNotEmpty()) " with ${planets.joinToString(", ")}" else ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            LoveDetailSection("Partnership Style", partnershipStyle)
            LoveDetailSection("Your Ideal Partner", idealPartnerTraits)
            LoveDetailSection("How You Commit", commitmentApproach)
            LoveDetailSection("Marriage Potential", marriageIndications)
        }
    }
}

// ── House 5 Romance Card ──────────────────────────────────────────────────

@Composable
internal fun House5Card(
    sign: String,
    planets: List<String>,
    romanceStyle: String,
    datingApproach: String,
    funExpression: String
) {
    val signColor = getLoveSignColor(sign)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = signColor.copy(alpha = 0.06f)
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
                    color = signColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = signColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "5th House Romance",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "In $sign${if (planets.isNotEmpty()) " with ${planets.joinToString(", ")}" else ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            LoveDetailSection("Romance Style", romanceStyle)
            LoveDetailSection("Dating Approach", datingApproach)
            LoveDetailSection("Having Fun Together", funExpression)
        }
    }
}

// ── House 8 Deep Intimacy Card ────────────────────────────────────────────

@Composable
internal fun House8Card(
    sign: String,
    planets: List<String>,
    intimacyDepth: String,
    transformationStyle: String,
    emotionalBonding: String,
    sharedResources: String
) {
    val signColor = getLoveSignColor(sign)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = signColor.copy(alpha = 0.06f)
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
                    color = signColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            tint = signColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "8th House Deep Intimacy",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "In $sign${if (planets.isNotEmpty()) " with ${planets.joinToString(", ")}" else ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            LoveDetailSection("Intimacy Depth", intimacyDepth)
            LoveDetailSection("Emotional Bonding", emotionalBonding)
            LoveDetailSection("Transformation Style", transformationStyle)
            if (sharedResources.isNotBlank()) {
                LoveDetailSection("Shared Resources", sharedResources)
            }
        }
    }
}

// ── Love Style Profile Card ────────────────────────────────────────────────

@Composable
internal fun LoveStyleCard(
    primaryStyle: String,
    secondaryStyle: String,
    description: String,
    idealDate: String,
    flirtingStyle: String,
    relationshipPace: String
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = loveColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LoveCardHeader(
                title = "Your Love Style: $primaryStyle",
                subtitle = "With $secondaryStyle qualities",
                icon = Icons.Default.LocalBar,
                color = loveColor
            )

            LoveDetailSection("Your Approach", description)
            LoveDetailSection("Ideal Date", idealDate)
            LoveDetailSection("Flirting Style", flirtingStyle)

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = loveColor.copy(alpha = 0.1f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = loveColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Relationship Pace: $relationshipPace",
                        style = MaterialTheme.typography.bodyMedium,
                        color = loveColor,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

// ── Compatibility Card ─────────────────────────────────────────────────────

@Composable
internal fun CompatibilityCard(
    bestMatches: List<String>,
    challengingMatches: List<String>,
    venusSign: String
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = loveColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LoveCardHeader(
                title = "Compatibility",
                subtitle = "Best matches for Venus in $venusSign",
                icon = Icons.Default.ThumbUp,
                color = loveColor
            )

            if (bestMatches.isNotEmpty()) {
                Text(
                    text = "Great matches",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    bestMatches.take(4).forEach { sign ->
                        LoveChip(
                            text = sign,
                            color = Color(0xFF4CAF50),
                            textColor = Color.White
                        )
                    }
                }
            }

            if (challengingMatches.isNotEmpty()) {
                Text(
                    text = "Growth-oriented matches",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    challengingMatches.take(2).forEach { sign ->
                        LoveChip(
                            text = sign,
                            color = Color(0xFFFF9800),
                            textColor = Color.White
                        )
                    }
                }
            }

            Text(
                text = "Note: Full compatibility requires comparing complete charts, not just Venus signs.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// ── Strengths & Challenges Card ────────────────────────────────────────────

@Composable
internal fun LoveStrengthsChallengesCard(
    strengths: List<String>,
    challenges: List<String>
) {
    val loveColor = getLoveColor()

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
                Icon(
                    imageVector = Icons.Default.Psychology,
                    contentDescription = null,
                    tint = loveColor,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = "Your Love Patterns",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (strengths.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Strengths",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF4CAF50),
                        fontWeight = FontWeight.Medium
                    )
                    strengths.forEach { strength ->
                        LoveBulletItem(text = strength, color = Color(0xFF4CAF50))
                    }
                }
            }

            if (challenges.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Watch For",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFFF9800),
                        fontWeight = FontWeight.Medium
                    )
                    challenges.forEach { challenge ->
                        LoveBulletItem(text = challenge, color = Color(0xFFFF9800))
                    }
                }
            }

            if (strengths.isEmpty() && challenges.isEmpty()) {
                Text(
                    text = "Pattern analysis not available for this chart configuration.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
        }
    }
}

// ── Action Steps Card ─────────────────────────────────────────────────────

@Composable
internal fun LoveActionStepsCard(
    actionSteps: List<String>
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = loveColor.copy(alpha = 0.08f)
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
                Icon(
                    imageVector = Icons.Default.TipsAndUpdates,
                    contentDescription = null,
                    tint = loveColor,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = "Love Life Action Steps",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (actionSteps.isEmpty()) {
                Text(
                    text = "No specific action steps available for this chart.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            } else {
                actionSteps.forEachIndexed { index, step ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = loveColor.copy(alpha = 0.15f),
                            modifier = Modifier.size(24.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${index + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = loveColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Text(
                            text = step,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// HELPER COMPONENTS
// ═════════════════════════════════════════════════════════════════════════════

@Composable
private fun LoveCardHeader(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = color.copy(alpha = 0.18f),
            modifier = Modifier.size(34.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LoveDetailSection(
    label: String,
    content: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = content.takeIf { it.isNotBlank() } ?: "Not specified for this chart",
            style = MaterialTheme.typography.bodyMedium,
            color = if (content.isNotBlank()) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
            lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
        )
    }
}

@Composable
private fun LoveInfoColumn(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = color.copy(alpha = 0.15f),
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun LoveChip(
    text: String,
    color: Color,
    textColor: Color = color
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (textColor == color) color.copy(alpha = 0.12f) else color
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = textColor,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun LoveBulletItem(
    text: String,
    color: Color
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = color.copy(alpha = 0.3f),
            modifier = Modifier.size(6.dp)
        ) {}
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
internal fun LoveCategoryHeader(category: FactorCategory) {
    val title = when (category) {
        FactorCategory.CORE -> "Core Love Nature"
        FactorCategory.PARTNERSHIP -> "Partnership Style"
        FactorCategory.ROMANCE -> "Romance & Dating"
        FactorCategory.DEPTH -> "Deep Intimacy"
        FactorCategory.TIMING -> "Timing & Cycles"
        FactorCategory.COMPATIBILITY -> "Compatibility"
    }

    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = getLoveColor(),
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
    )
}
