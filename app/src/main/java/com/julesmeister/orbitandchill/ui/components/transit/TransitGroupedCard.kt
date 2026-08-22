package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.AspectTone
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.service.TransitService
import com.julesmeister.orbitandchill.ui.components.OrbitDashboardCard
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

@Composable
fun GroupedTransitCard(
    groupedTransit: GroupedTransitAspects,
    onClick: () -> Unit
) {
    val toneColor = when (groupedTransit.overallTone) {
        AspectTone.HIGHLY_BENEFICIAL -> com.julesmeister.orbitandchill.ui.components.AppColors.AspectTones.HighlyBeneficial
        AspectTone.BENEFICIAL -> com.julesmeister.orbitandchill.ui.components.AppColors.AspectTones.Beneficial
        AspectTone.MIXED -> com.julesmeister.orbitandchill.ui.components.AppColors.AspectTones.Mixed
        AspectTone.CHALLENGING -> com.julesmeister.orbitandchill.ui.components.AppColors.AspectTones.Challenging
        AspectTone.HIGHLY_CHALLENGING -> com.julesmeister.orbitandchill.ui.components.AppColors.AspectTones.HighlyChallenging
    }

    val label = "${groupedTransit.transitingPlanet}  ·  ${groupedTransit.aspects.size} aspects"

    OrbitDashboardCard(
        label = label,
        labelColor = toneColor,
        modifier = Modifier.clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = TransitService.getPlanetGlyph(groupedTransit.transitingPlanet),
                    style = MaterialTheme.typography.headlineSmall,
                    color = toneColor
                )
                Text(
                    text = "${groupedTransit.transit.sign.capitalizedFirst()} ${String.format("%.1f", groupedTransit.transit.degree)}°",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OrbitOnSurfaceVariant
                )
                if (groupedTransit.transit.retrograde) {
                    Text(
                        text = "℞",
                        style = MaterialTheme.typography.bodyMedium,
                        color = toneColor
                    )
                }
            }

            Text(
                text = groupedTransit.weightedSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitOnSurface
            )

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                groupedTransit.aspects.take(3).forEach { aspect ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${aspect.aspectType} natal ${aspect.natalPlanet}",
                            style = MaterialTheme.typography.bodySmall,
                            color = OrbitOnSurfaceVariant
                        )
                        Text(
                            text = "${String.format("%.1f", aspect.orb)}°",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = OrbitOnSurface
                        )
                    }
                }
                if (groupedTransit.aspects.size > 3) {
                    Text(
                        text = "+ ${groupedTransit.aspects.size - 3} more...",
                        style = MaterialTheme.typography.bodySmall,
                        color = toneColor,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}
