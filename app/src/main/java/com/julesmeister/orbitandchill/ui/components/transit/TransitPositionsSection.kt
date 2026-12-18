package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.Transit
import androidx.compose.ui.graphics.Color
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetColor
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetGlyph
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Collapsible section showing current planetary positions
 * Uses OrbitDashboardCard with tonal planet rows
 */
@Composable
fun TransitPositionsSection(
    currentTransits: List<Transit>,
    sharedPrefs: android.content.SharedPreferences
) {
    var showPositions by remember {
        mutableStateOf(sharedPrefs.getBoolean("show_planetary_positions", true))
    }

    OrbitDashboardCard(
        label = "Positions",
        labelColor = Color(0xFF4F46E5),
        animationDelay = 0,
        actions = {
            OrbitTonalActionButton(
                icon = if (showPositions) Icons.Filled.KeyboardArrowUp
                       else Icons.Filled.KeyboardArrowDown,
                onClick = {
                    showPositions = !showPositions
                    sharedPrefs.edit().putBoolean("show_planetary_positions", showPositions).apply()
                },
                tint = Color(0xFF4F46E5),
                contentDescription = if (showPositions) "Hide positions" else "Show positions",
            )
        },
    ) {
        if (showPositions) {
            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                currentTransits.forEachIndexed { index, transit ->
                    if (index > 0) {
                        OrbitListDivider()
                    }
                    TransitPositionRow(transit = transit)
                }
            }
        }
    }
}

@Composable
private fun TransitPositionRow(transit: Transit) {
    val planetColor = getPlanetColor(transit.planetName)
    val planetGlyph = getPlanetGlyph(transit.planetName)

    OrbitListRow(
        icon = {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(planetColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    planetGlyph,
                    fontSize = 20.sp,
                    color = planetColor,
                )
            }
        },
        label = transit.planetName,
        description = if (transit.retrograde) "Retrograde ℞" else "",
        trailing = {
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    transit.sign.capitalizedFirst(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = planetColor,
                )
                Text(
                    "${String.format("%.1f", transit.degree)}°",
                    fontSize = 12.sp,
                    color = OrbitOnSurfaceVariant,
                )
            }
        },
    )
}
