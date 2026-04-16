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
 * Venus Card
 * Displays information about Venus placement and love style
 */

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
