package com.julesmeister.orbitandchill.ui.components.astrocartography.localspace

import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.OrbitPrimaryStrong
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaItemFillActive
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaItemFill
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitPrimarySoftBg
import com.julesmeister.orbitandchill.ui.components.OrbitDialogSurface
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.astrocartography.LocalSpaceCalculator
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Bottom sheet showing analysis of a tapped direction in Local Space
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocalSpaceDirectionSheet(
    targetAzimuth: Double?,
    localSpaceData: LocalSpaceResult,
    onDismiss: () -> Unit
) {
    if (targetAzimuth == null) return

    val analysis = remember(targetAzimuth, localSpaceData) {
        LocalSpaceCalculator.analyzeDirection(localSpaceData, targetAzimuth)
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(),
        containerColor = OrbitDialogSurface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(OrbitPrimarySoftBg)
                            .padding(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Navigation,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    
                    Column {
                        Text(
                            text = analysis.targetDirection.displayName,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${analysis.targetAzimuth.toInt()}° azimuth",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Summary card
            SummaryCard(analysis.summary)

            Spacer(modifier = Modifier.height(16.dp))

            // Nearby lines section
            if (analysis.nearbyLines.isNotEmpty()) {
                NearbyLinesSection(analysis.nearbyLines)
            } else {
                NoInfluencesCard()
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Directional tips
            DirectionalTipsCard(analysis.targetDirection)

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SummaryCard(summary: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = OrbitAccent.Indigo.copy(alpha = OrbitAlphaItemFill)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Direction Analysis",
                style = MaterialTheme.typography.titleSmall,
                color = OrbitPrimaryStrong,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = summary,
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitPrimaryStrong
            )
        }
    }
}

@Composable
private fun NearbyLinesSection(nearbyLines: List<LocalSpaceProximity>) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Planetary Influences",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        nearbyLines.forEach { prox ->
            LineProximityCard(prox)
        }
    }
}

@Composable
private fun LineProximityCard(prox: LocalSpaceProximity) {
    val line = prox.line
    
    Card(
        colors = CardDefaults.cardColors(
            containerColor = when (prox.influenceLevel) {
                LocalInfluenceLevel.EXACT -> OrbitAccent.Violet.copy(alpha = OrbitAlphaItemFillActive)
                LocalInfluenceLevel.STRONG -> OrbitAccent.Indigo.copy(alpha = OrbitAlphaItemFill)
                else -> OrbitWhite
            }
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Planet color indicator
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(line.color, CircleShape)
                )
                
                Text(
                    text = line.planet,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Angular distance
                Text(
                    text = "${prox.angularDistance.toInt()}° away",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                // Influence level badge
                InfluenceBadge(prox.influenceLevel)
            }

            // Altitude info
            Text(
                text = if (line.isAboveHorizon) {
                    "Above horizon at ${line.altitudeDegrees.toInt()}° altitude"
                } else {
                    "Below horizon (${line.altitudeDegrees.toInt()}°)"
                },
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Short interpretation
            Text(
                text = LocalSpaceInterpretations.getDirectionalMeaning(
                    line.planet, 
                    CardinalDirection.fromAzimuth(line.azimuthDegrees)
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun InfluenceBadge(level: LocalInfluenceLevel) {
    val (text, color) = when (level) {
        LocalInfluenceLevel.EXACT -> "Exact" to OrbitAccent.Violet
        LocalInfluenceLevel.STRONG -> "Strong" to OrbitAccent.Indigo
        LocalInfluenceLevel.MODERATE -> "Moderate" to MaterialTheme.colorScheme.primary
        LocalInfluenceLevel.WEAK -> "Weak" to MaterialTheme.colorScheme.outline
    }
    
    Surface(
        color = color.copy(alpha = 0.2f),
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun NoInfluencesCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "No Strong Influences",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "This direction is outside the 10° influence orb of all planetary lines. " +
                       "You may experience neutral or mixed energies in this direction.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DirectionalTipsCard(direction: CardinalDirection) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "How to Use This Direction",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            
            val tips = when (direction) {
                CardinalDirection.NORTH -> listOf(
                    "Face north for career decisions",
                    "Place your desk facing north for authority",
                    "Sleep with head to north for stability"
                )
                CardinalDirection.EAST -> listOf(
                    "Face east for new beginnings",
                    "Meditate facing east for fresh energy",
                    "Start new projects in eastern locations"
                )
                CardinalDirection.SOUTH -> listOf(
                    "Face south for visibility and fame",
                    "Presentations work well facing south",
                    "Social gatherings thrive in southern spaces"
                )
                CardinalDirection.WEST -> listOf(
                    "Face west for endings and completion",
                    "Creative work benefits from western exposure",
                    "Reflection and rest is supported westward"
                )
                else -> listOf(
                    "Use this direction for daily activities",
                    "Travel in this direction for specific planetary energies",
                    "Position yourself facing this way for relevant activities"
                )
            }
            
            tips.forEach { tip ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = tip,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
