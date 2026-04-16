@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.ui.components.common.*

/**
 * Mars Card
 * Displays information about Mars placement and desire style
 */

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
