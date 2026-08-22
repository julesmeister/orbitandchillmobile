package com.julesmeister.orbitandchill.ui.components.aspects

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.ui.components.OrbitSpace16
import com.julesmeister.orbitandchill.ui.components.OrbitSpace6
import com.julesmeister.orbitandchill.ui.components.OrbitSpace8
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.AspectArchetypeService
import com.julesmeister.orbitandchill.service.DetectedArchetype
import com.julesmeister.orbitandchill.service.ChartScoringService
import com.julesmeister.orbitandchill.ui.components.AspectPatternRow
import com.julesmeister.orbitandchill.ui.components.AspectRow
import com.julesmeister.orbitandchill.ui.components.aspectdialog.ArchetypeDetailDialog
import com.julesmeister.orbitandchill.ui.components.aspectdialog.AspectArchetypeCard

/**
 * Displays aspect patterns and scored aspects in adaptive layout.
 * Uses two-column grid on tablet, single column on phone.
 * Now includes aspect archetype detection for personality/career signatures.
 */
@Composable
fun AspectsListLayout(
    isTablet: Boolean,
    hasPatterns: Boolean,
    aspectPatterns: List<AspectPattern>,
    scoredAspects: List<ChartScoringService.ScoredAspect>,
    planetPositions: Map<String, PlanetPosition>? = null,
    chartData: com.julesmeister.orbitandchill.data.NatalChartData? = null,
    onAspectClick: (ChartAspect) -> Unit,
    onPatternClick: (AspectPattern) -> Unit,
    showArchetypes: Boolean = true
) {
    // Detect archetypes from aspects
    val allAspects = scoredAspects.map { it.aspect }
    val detectedArchetypes = AspectArchetypeService.getTopArchetypes(allAspects, planetPositions, limit = 5) as List<DetectedArchetype>

    // Build sign map for aspect rows
    val planetSignMap = planetPositions?.mapValues { it.value.sign } ?: emptyMap()

    if (!hasPatterns && scoredAspects.isEmpty() && detectedArchetypes.isEmpty()) {
        Text(
            text = "No planetary aspects found",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(vertical = OrbitSpace16)
        )
        return
    }

    // State for archetype detail dialog — store index instead of object reference
    // to avoid stale data when chart system changes
    var selectedArchetypeIndex by remember { mutableStateOf<Int?>(null) }
    val selectedArchetype = selectedArchetypeIndex?.let { detectedArchetypes.getOrNull(it) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(OrbitSpace8)
    ) {
        // Display archetypes first (before individual aspects)
        if (showArchetypes && detectedArchetypes.isNotEmpty()) {
            AspectArchetypeCard(
                archetypes = detectedArchetypes,
                onArchetypeClick = { archetype ->
                    val index = detectedArchetypes.indexOf(archetype)
                    selectedArchetypeIndex = if (index >= 0) index else null
                }
            )
        }

        // Show patterns and aspects below archetypes
        if (isTablet) {
            TabletAspectsLayout(
                hasPatterns = hasPatterns,
                aspectPatterns = aspectPatterns,
                scoredAspects = scoredAspects,
                planetSigns = planetSignMap,
                onAspectClick = onAspectClick,
                onPatternClick = onPatternClick
            )
        } else {
            PhoneAspectsLayout(
                hasPatterns = hasPatterns,
                aspectPatterns = aspectPatterns,
                scoredAspects = scoredAspects,
                planetSigns = planetSignMap,
                onAspectClick = onAspectClick,
                onPatternClick = onPatternClick
            )
        }
    }

    // Archetype detail dialog
    selectedArchetype?.let { archetype ->
        ArchetypeDetailDialog(
            archetype = archetype,
            chartData = chartData,
            onDismiss = { selectedArchetypeIndex = null }
        )
    }
}

@Composable
private fun TabletAspectsLayout(
    hasPatterns: Boolean,
    aspectPatterns: List<AspectPattern>,
    scoredAspects: List<ChartScoringService.ScoredAspect>,
    planetSigns: Map<String, String>,
    onAspectClick: (ChartAspect) -> Unit,
    onPatternClick: (AspectPattern) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(OrbitSpace8)
    ) {
        if (hasPatterns) {
            PatternsHeader(aspectPatterns.size)

            val chunkedPatterns = remember(aspectPatterns) {
                aspectPatterns.chunked(2)
            }
            chunkedPatterns.forEach { rowPatterns ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(OrbitSpace8)
                ) {
                    rowPatterns.forEach { pattern ->
                        Box(modifier = Modifier.weight(1f)) {
                            AspectPatternRow(
                                pattern = pattern,
                                isTablet = true,
                                onClick = { onPatternClick(pattern) }
                            )
                        }
                    }
                    if (rowPatterns.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            PatternAspectDivider()
        }

        val chunkedAspects = remember(scoredAspects) { scoredAspects.chunked(2) }
        chunkedAspects.forEach { rowAspects ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(OrbitSpace8)
            ) {
                rowAspects.forEach { scoredAspect ->
                    Box(modifier = Modifier.weight(1f)) {
                        AspectRow(
                            aspect = scoredAspect.aspect,
                            score = scoredAspect.score,
                            isTablet = true,
                            planetSigns = planetSigns,
                            onClick = { onAspectClick(scoredAspect.aspect) }
                        )
                    }
                }
                if (rowAspects.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun PhoneAspectsLayout(
    hasPatterns: Boolean,
    aspectPatterns: List<AspectPattern>,
    scoredAspects: List<ChartScoringService.ScoredAspect>,
    planetSigns: Map<String, String>,
    onAspectClick: (ChartAspect) -> Unit,
    onPatternClick: (AspectPattern) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(OrbitSpace6)
    ) {
        if (hasPatterns) {
            PatternsHeader(aspectPatterns.size)

            aspectPatterns.forEach { pattern ->
                AspectPatternRow(
                    pattern = pattern,
                    isTablet = false,
                    onClick = { onPatternClick(pattern) }
                )
            }

            PatternAspectDivider()
        }

        scoredAspects.forEach { scoredAspect ->
            AspectRow(
                aspect = scoredAspect.aspect,
                score = scoredAspect.score,
                isTablet = false,
                planetSigns = planetSigns,
                onClick = { onAspectClick(scoredAspect.aspect) }
            )
        }
    }
}

@Composable
private fun PatternsHeader(count: Int) {
    Text(
        text = "Major Aspect Patterns ($count)",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(vertical = OrbitSpace8)
    )
}

@Composable
private fun PatternAspectDivider() {
    Spacer(modifier = Modifier.height(OrbitSpace8))
    Text(
        text = "Planetary Aspects",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(vertical = OrbitSpace8)
    )
}
