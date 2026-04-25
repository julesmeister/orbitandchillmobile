package com.julesmeister.orbitandchill.ui.components.astrocartography.analysis

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.AstrocartographyService
import com.julesmeister.orbitandchill.service.astrocartography.AstrocartographyCalculator
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import java.text.DecimalFormat

/**
 * Bottom sheet dialog showing location analysis
 * Appears when user taps on the astrocartography map
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationAnalysisSheet(
    location: Pair<Double, Double>?,  // lat, lng
    astroData: AstrocartographyResultExtended,
    onDismiss: () -> Unit
) {
    if (location == null) return

    val (lat, lng) = location

    // Calculate analysis
    val analysis = remember(lat, lng, astroData) {
        AstrocartographyCalculator.analyzeLocation(lat, lng, astroData)
    }

    val df = DecimalFormat("#.##")

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header with close button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Location Analysis",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
            }

            // Coordinates
            Text(
                text = "${df.format(lat)}°${if (lat >= 0) "N" else "S"}, ${df.format(lng)}°${if (lng >= 0) "E" else "W"}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Summary card
            AnalysisSummaryCard(analysis.summary)

            Spacer(modifier = Modifier.height(16.dp))

            // Parans section (if any)
            if (analysis.paransWithinOrb.isNotEmpty()) {
                ParansSection(analysis.paransWithinOrb)
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Nearby lines section
            NearbyLinesSection(analysis.nearbyLines)

            Spacer(modifier = Modifier.height(16.dp))
            
            // Planetary line meanings reference
            PlanetaryLineMeaningsSection()

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun AnalysisSummaryCard(summary: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Summary",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun ParansSection(parans: List<ParanProximity>) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Planetary Crossings (Parans)",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        parans.take(3).forEach { paranProx ->
            val paran = paranProx.paran
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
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
                        // Planet indicators
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(PlanetColors.getColor(paran.planet1), CircleShape)
                        )
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(PlanetColors.getColor(paran.planet2), CircleShape)
                        )
                        Text(
                            text = "${paran.planet1} + ${paran.planet2}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "${paranProx.distanceMiles.toInt()} mi",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }

                    Text(
                        text = ParanInterpretations.getCrossingTypeName(paran.crossingType),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )

                    Text(
                        text = paran.combinedEnergy,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }

        if (parans.size > 3) {
            Text(
                text = "+ ${parans.size - 3} more paran(s)",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
private fun NearbyLinesSection(lines: List<LineProximityResult>) {
    var showAll by remember { mutableStateOf(false) }
    val displayedLines = if (showAll) lines else lines.take(6)

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Nearby Planetary Lines",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "${lines.size} found",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Direct/Strong influence warning
        val directLines = lines.filter { it.influenceLevel == InfluenceLevel.DIRECT }
        if (directLines.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onErrorContainer
                    )
                    Text(
                        text = "${directLines.size} line(s) within 75 miles - strong influence!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }

        // Line cards
        displayedLines.forEach { line ->
            LineProximityCard(line)
        }

        // Show more/less button
        if (lines.size > 6) {
            TextButton(
                onClick = { showAll = !showAll },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(if (showAll) "Show Less" else "Show All ${lines.size} Lines")
            }
        }
    }
}

@Composable
private fun LineProximityCard(line: LineProximityResult) {
    val color = PlanetColors.getColor(line.planet)
    val interpretation = remember(line.planet, line.lineType) {
        AstrocartographyService.getLineInterpretation(line.planet, line.lineType)
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(color, CircleShape)
                )
                Text(
                    text = interpretation.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = color
                )
                Spacer(modifier = Modifier.weight(1f))

                // Distance chip
                val chipColor = when (line.influenceLevel) {
                    InfluenceLevel.DIRECT -> Color(0xFF4CAF50)
                    InfluenceLevel.STRONG -> Color(0xFF8BC34A)
                    InfluenceLevel.MODERATE -> Color(0xFFFFC107)
                    InfluenceLevel.WEAK -> Color(0xFFFF9800)
                    InfluenceLevel.DISTANT -> Color(0xFF9E9E9E)
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(chipColor.copy(alpha = 0.2f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "${line.distanceMiles.toInt()} mi",
                        style = MaterialTheme.typography.labelSmall,
                        color = chipColor,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Description
            Text(
                text = interpretation.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Influence level indicator
            Text(
                text = "Influence: ${line.influenceLevel.name.lowercase().replaceFirstChar { it.uppercase() }}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PlanetaryLineMeaningsSection() {
    var expanded by remember { mutableStateOf(false) }
    
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Planetary Line Meanings",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        
        TextButton(
            onClick = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (expanded) "Hide meanings" else "Show what each line means")
        }
        
        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Line type meanings
                LineTypeMeaningCard("MC (Career Line)", "Places where your career and public reputation shine. You'll feel professionally energized, recognized for achievements, and opportunities for advancement flow naturally")
                LineTypeMeaningCard("IC (Home Line)", "Places where you feel deeply grounded and secure. Great for family life, building roots, and finding emotional peace. You'll retreat here to recharge")
                LineTypeMeaningCard("AC (Self Line)", "Places where you feel most like your authentic self. Your personality shines, confidence flows, and you naturally attract attention and respect")
                LineTypeMeaningCard("DC (Relationship Line)", "Places where you connect deeply with others. Partnerships thrive, relationships feel meaningful, and you'll find your people")
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Planet meanings - what it's like to live there
                Text(
                    text = "Living on Planetary Lines",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                PlanetMeaningCard("Sun", "You'll feel energized, confident, and recognized. Success comes more easily, leadership roles feel natural, and your vitality is high")
                PlanetMeaningCard("Moon", "You'll feel emotionally nourished and intuitively guided. Home life is peaceful, relationships feel nurturing, and you trust your feelings")
                PlanetMeaningCard("Mercury", "Your mind is sharp and communication flows. Great for learning, writing, business, and intellectual pursuits. Ideas come easily")
                PlanetMeaningCard("Venus", "Beauty, love, and harmony surround you. Relationships feel blessed, artistic creativity flows, and life feels more pleasurable")
                PlanetMeaningCard("Mars", "You'll feel driven, active, and ambitious. Energy is high, initiative comes naturally, and you're motivated to take action and achieve")
                PlanetMeaningCard("Jupiter", "Luck, growth, and expansion find you. Opportunities appear, life feels abundant, and optimism is your natural state")
                PlanetMeaningCard("Saturn", "You'll build lasting foundations. Discipline feels natural, long-term goals succeed, and you master challenges through patience and structure")
                PlanetMeaningCard("Uranus", "Life is exciting and unconventional. Innovation flows, you embrace change, and breakthrough insights come naturally. Freedom is essential")
                PlanetMeaningCard("Neptune", "Dreams and intuition guide you. Creativity flows, spiritual insights deepen, and life feels more magical and inspired")
                PlanetMeaningCard("Pluto", "Deep transformation and empowerment occur. You face and overcome challenges, emerge stronger, and access hidden power within yourself")
            }
        }
    }
}

@Composable
private fun LineTypeMeaningCard(title: String, description: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun PlanetMeaningCard(planet: String, description: String) {
    val color = PlanetColors.getColor(planet)
    
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, CircleShape)
        )
        Text(
            text = planet,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = color,
            modifier = Modifier.width(70.dp)
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
