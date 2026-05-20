@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.lifestory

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
import com.julesmeister.orbitandchill.service.lifestory.*
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Essential Dignities Card
 * 
 * Displays traditional Hellenistic/Medieval planetary strength assessment
 * with complete scoring breakdown.
 */
@Composable
internal fun EssentialDignitiesCard(
    essentialDignities: EssentialDignitiesAnalysis
) {
    val mostDignified = essentialDignities.mostDignifiedPlanet
    val mostChallenged = essentialDignities.mostChallengedPlanet

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F5F5)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Essential Dignities",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Traditional planetary strength assessment",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color(0xFF8B5CF6).copy(alpha = 0.15f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFF8B5CF6),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            WavyDivider(
                color = Color(0xFFE8E8E8), // Match container (0xFFF5F5F5) but darker
                amplitude = 2.dp,
                wavelength = 15.dp
            )

            // Summary section
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = OrbitCardBg
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = essentialDignities.dignitySummary,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = essentialDignities.predictiveAdvice,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Most dignified planet
            mostDignified?.let { planet ->
                DignityPlanetCard(
                    planet = planet,
                    title = "Most Dignified Planet",
                    iconColor = Color(0xFF10B981),
                    badgeColor = Color(0xFFD1FAE5)
                )
            }

            // Most challenged planet
            mostChallenged?.let { planet ->
                if (planet.totalScore < 0) {
                    DignityPlanetCard(
                        planet = planet,
                        title = "Most Challenged Planet",
                        iconColor = Color(0xFFEF4444),
                        badgeColor = Color(0xFFFEE2E2)
                    )
                }
            }

            // Scoring explanation
            Text(
                text = essentialDignities.scoringExplanation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DignityPlanetCard(
    planet: PlanetDignityInfo,
    title: String,
    iconColor: Color,
    badgeColor: Color
) {
    val scoreColor = when {
        planet.totalScore >= 5 -> Color(0xFF10B981)
        planet.totalScore >= 0 -> Color(0xFF6B7280)
        else -> Color(0xFFEF4444)
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = badgeColor
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = iconColor
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = scoreColor.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = if (planet.totalScore >= 0) "+${planet.totalScore}" else "${planet.totalScore}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = scoreColor,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }

            // Planet info
            Text(
                text = "${planet.planet} in ${planet.sign} at ${planet.degree.toInt()}°",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            // Dignities list
            if (planet.dignities.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    planet.dignities.forEach { dignity ->
                        DignityRow(dignity, isPositive = true)
                    }
                }
            }

            // Debilities list
            if (planet.debilities.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    planet.debilities.forEach { debility ->
                        DignityRow(debility, isPositive = false)
                    }
                }
            }

            // Interpretation
            Text(
                text = planet.strengthInterpretation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DignityRow(dignity: DignityEntry, isPositive: Boolean) {
    val color = if (isPositive) Color(0xFF10B981) else Color(0xFFEF4444)
    val sign = if (isPositive) "+" else ""

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (isPositive) Icons.Default.Check else Icons.Default.Close,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = "${getDignityLabel(dignity.type)}: $sign${dignity.score}",
            style = MaterialTheme.typography.bodySmall,
            color = color,
            fontWeight = FontWeight.Medium
        )
    }
}

private fun getDignityLabel(type: DignityType): String {
    return when (type) {
        DignityType.DOMICILE -> "Domicile"
        DignityType.EXALTATION -> "Exaltation"
        DignityType.TRIPLICITY_DAY -> "Triplicity (Day)"
        DignityType.TRIPLICITY_NIGHT -> "Triplicity (Night)"
        DignityType.TERM -> "Terms/Bounds"
        DignityType.FACE -> "Decan/Face"
        DignityType.DETRIMENT -> "Detriment"
        DignityType.FALL -> "Fall"
    }
}
