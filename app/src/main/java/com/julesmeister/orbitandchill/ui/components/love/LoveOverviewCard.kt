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
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.common.*
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Love Overview Card
 * Displays the user's love profile with Venus, Mars, and Moon signs
 */

@Composable
internal fun LoveOverviewCard(
    venusSign: String,
    marsSign: String,
    moonSign: String,
    loveStyle: String,
    summary: String
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = loveColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OverviewCardHeader(
                title = "Love Profile",
                subtitle = "Your relationship style and needs",
                indicatorText = "♥",
                indicatorColor = loveColor
            )

            WavyDivider(color = loveColor.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoColumn(
                    label = "Venus (Love)",
                    value = venusSign,
                    icon = Icons.Default.Favorite,
                    color = getLovePlanetColor("Venus"),
                    modifier = Modifier.weight(1f)
                )
                InfoColumn(
                    label = "Mars (Desire)",
                    value = marsSign,
                    icon = Icons.Default.Whatshot,
                    color = getLovePlanetColor("Mars"),
                    modifier = Modifier.weight(1f)
                )
                InfoColumn(
                    label = "Moon (Needs)",
                    value = moonSign,
                    icon = Icons.Default.Nightlight,
                    color = getLovePlanetColor("Moon"),
                    modifier = Modifier.weight(1f)
                )
            }

            HighlightedText(
                text = summary.takeIf { it.isNotBlank() } ?: "Your love profile is being calculated based on your chart positions.",
                color = OrbitCardBg
            )
        }
    }
}
