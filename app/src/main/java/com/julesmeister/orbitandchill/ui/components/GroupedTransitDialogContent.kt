package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Scrollable content area for the GroupedTransitDialog, displaying
 * a summary bubble and individual aspect bubbles with interpretations.
 */
@Composable
internal fun GroupedTransitDialogContent(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    visible: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Summary bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = AppColors.Bubbles.LightGray,
            delay = 100,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            Text(
                text = groupedTransit.weightedSummary,
                style = MaterialTheme.typography.bodyLarge,
                color = AppColors.ZodiacText,
                lineHeight = 24.sp
            )
        }

        // Aspect bubbles - compact design
        groupedTransit.aspects.forEachIndexed { index, aspect ->
            TransitAspectBubble(
                aspect = aspect,
                index = index,
                visible = visible
            )
        }

        // Bottom spacing
        Spacer(modifier = Modifier.height(16.dp))
    }
}

/**
 * Individual transit aspect bubble with planet details and interpretation.
 */
@Composable
private fun TransitAspectBubble(
    aspect: com.julesmeister.orbitandchill.data.TransitAspect,
    index: Int,
    visible: Boolean
) {
    val aspectColors = getAspectColors(aspect.aspectType)
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = aspectColors.first,
        delay = 200L + (index * 100L),
        straightEdgeOnLeft = index % 2 == 1,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Compact header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Aspect type badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = aspectColors.second.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = aspect.aspectType.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                // Orb badge
                Text(
                    text = "${String.format("%.1f", aspect.orb)}° orb",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = aspectColors.second.copy(alpha = 0.7f)
                )
            }

            // Transiting planet details
            TransitPlanetRow(
                label = "T",
                planetName = aspect.transitingPlanet,
                sign = aspect.transitingSign,
                house = aspect.transitingHouse,
                color = aspectColors.second
            )

            // Natal planet details
            TransitPlanetRow(
                label = "N",
                planetName = aspect.natalPlanet,
                sign = aspect.natalSign,
                house = aspect.natalHouse,
                color = aspectColors.second
            )

            // Interpretation in white curved container
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = Color.White,
                shadowElevation = 1.dp
            ) {
                Text(
                    text = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
                        aspect.transitingPlanet,
                        aspect.natalPlanet,
                        aspect.aspectType
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.ZodiacText,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

/**
 * Compact row showing planet label, name, sign, and house.
 */
@Composable
private fun TransitPlanetRow(
    label: String,
    planetName: String,
    sign: String?,
    house: Int?,
    color: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label ",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = color.copy(alpha = 0.5f)
        )
        Text(
            text = planetName.capitalizedFirst(),
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = color
        )
        sign?.let {
            Text(
                text = "in ${it.replaceFirstChar { c -> c.uppercase() }}",
                style = MaterialTheme.typography.bodySmall,
                color = color.copy(alpha = 0.8f)
            )
        }
        house?.let {
            Text(
                text = "H$it",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = color.copy(alpha = 0.6f)
            )
        }
    }
}
