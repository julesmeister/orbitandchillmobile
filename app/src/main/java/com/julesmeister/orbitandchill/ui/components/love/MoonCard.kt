@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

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
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.ui.components.common.*

/**
 * Moon Card
 * Displays information about Moon placement and emotional needs
 */

@Composable
internal fun MoonCard(
    moonSign: String,
    moonHouse: Int,
    emotionalNeeds: String,
    securityNeeds: String,
    comfortLanguage: String,
    intimacyTriggers: List<String>
) {
    val moonColor = getLovePlanetColor("Moon")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = moonColor.copy(alpha = 0.12f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LoveCardHeader(
                title = "Moon - Emotional Needs",
                subtitle = "$moonSign in ${moonHouse}${getOrdinalSuffix(moonHouse)} house",
                icon = Icons.Default.Nightlight,
                color = moonColor
            )

            LoveDetailSection("Emotional Needs", emotionalNeeds)
            LoveDetailSection("Security Needs", securityNeeds)
            LoveDetailSection("Comfort Language", comfortLanguage)

            if (intimacyTriggers.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    intimacyTriggers.forEach { trigger ->
                        AnalysisChip(text = trigger, color = moonColor)
                    }
                }
            }
        }
    }
}
