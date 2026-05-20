package com.julesmeister.orbitandchill.ui.components.profections

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.ProfectionResult
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

@Composable
internal fun PlanetsInProfectedHouseCard(profection: ProfectionResult) {
    val signColor = getSignColor(profection.profectedSign)

    if (profection.planetsInProfectedHouse.isEmpty()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = OrbitCardBg
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "Planets in ${profection.profectedHouse}${getOrdinalSuffix(profection.profectedHouse)} House",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    profection.profectedHouseModifiers,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        return
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = signColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = signColor.copy(alpha = 0.15f),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            "✦",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = signColor
                        )
                    }
                }
                Text(
                    "Planets in Your ${profection.profectedHouse}${getOrdinalSuffix(profection.profectedHouse)} House",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = signColor
                )
            }

            PlanetChips(
                planets = profection.planetsInProfectedHouse,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                profection.profectedHouseModifiers,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )
        }
    }
}

@Composable
private fun PlanetChips(
    planets: List<String>,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val chipPadding = with(density) { 70.dp.roundToPx() }
    val gap = with(density) { 8.dp.roundToPx() }

    BoxWithConstraints(modifier = modifier) {
        val maxWidth = constraints.maxWidth

        val rows = mutableListOf<List<String>>()
        var currentRow = mutableListOf<String>()
        var currentRowWidth = 0

        planets.forEach { planet ->
            val planetWidth = planet.length * 10 + chipPadding

            if (currentRow.isNotEmpty() && currentRowWidth + gap + planetWidth > maxWidth) {
                rows.add(currentRow.toList())
                currentRow.clear()
                currentRowWidth = 0
            }

            currentRow.add(planet)
            currentRowWidth += if (currentRow.size == 1) planetWidth else gap + planetWidth
        }

        if (currentRow.isNotEmpty()) {
            rows.add(currentRow.toList())
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            rows.forEach { rowPlanets ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowPlanets.forEach { planet ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = getPlanetColor(planet).copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = planet,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = getPlanetColor(planet),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}