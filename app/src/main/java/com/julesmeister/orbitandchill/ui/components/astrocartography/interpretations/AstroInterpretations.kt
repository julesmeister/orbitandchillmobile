package com.julesmeister.orbitandchill.ui.components.astrocartography.interpretations

import com.julesmeister.orbitandchill.ui.components.OrbitPrimaryStrong
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaItemFill
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.AstrocartographyService
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Interpretation cards for astrocartography planetary lines
 */

@Composable
fun InterpretationsSection(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    isTablet: Boolean
) {
    val interpretations = remember(astroData, selectedPlanets, selectedLineTypes) {
        buildList {
            astroData.planets.forEach { planetData ->
                if (planetData.planet in selectedPlanets) {
                    listOfNotNull(
                        planetData.mcLine?.takeIf { AstroLineType.MC in selectedLineTypes },
                        planetData.icLine?.takeIf { AstroLineType.IC in selectedLineTypes },
                        planetData.acLine?.takeIf { AstroLineType.AC in selectedLineTypes },
                        planetData.dcLine?.takeIf { AstroLineType.DC in selectedLineTypes }
                    ).forEach { line ->
                        add(AstrocartographyService.getLineInterpretation(line.planet, line.type))
                    }
                }
            }
        }
    }

    if (isTablet) {
        // Two-column layout for tablet
        val leftColumn = interpretations.filterIndexed { i, _ -> i % 2 == 0 }
        val rightColumn = interpretations.filterIndexed { i, _ -> i % 2 == 1 }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                leftColumn.forEach { interpretation ->
                    InterpretationCard(interpretation)
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rightColumn.forEach { interpretation ->
                    InterpretationCard(interpretation)
                }
            }
        }
    } else {
        // Single column for phone
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            interpretations.forEach { interpretation ->
                InterpretationCard(interpretation)
            }
        }
    }
}

@Composable
private fun InterpretationCard(interpretation: LineInterpretation) {
    val color = PlanetColors.getColor(interpretation.planet)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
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
                    color = color
                )
            }

            Text(
                text = interpretation.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = OrbitAccent.Indigo.copy(alpha = OrbitAlphaItemFill)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = interpretation.recommendation,
                    style = MaterialTheme.typography.bodySmall,
                    color = OrbitPrimaryStrong,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}
