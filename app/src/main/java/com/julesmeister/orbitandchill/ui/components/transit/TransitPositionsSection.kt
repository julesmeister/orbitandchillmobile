package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Transit

/**
 * Collapsible section showing current planetary positions
 * Persists collapse state in SharedPreferences
 */
@Composable
fun TransitPositionsSection(
    currentTransits: List<Transit>,
    sharedPrefs: android.content.SharedPreferences
) {
    var showPositions by remember {
        mutableStateOf(sharedPrefs.getBoolean("show_planetary_positions", true))
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFE3F2FD),  // Light blue - consistent on all devices
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        indication = null,
                        interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                    ) {
                        showPositions = !showPositions
                        sharedPrefs.edit().putBoolean("show_planetary_positions", showPositions).apply()
                    },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Current Planetary Positions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1565C0)  // Dark blue for light background
                )
                Icon(
                    imageVector = if (showPositions)
                        Icons.Filled.KeyboardArrowUp
                    else
                        Icons.Filled.KeyboardArrowDown,
                    contentDescription = if (showPositions) "Collapse" else "Expand",
                    tint = Color(0xFF1565C0).copy(alpha = 0.6f),
                    modifier = Modifier.size(24.dp)
                )
            }

            if (showPositions) {
                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    currentTransits.forEach { transit ->
                        TransitPositionCard(transit = transit)
                    }
                }
            }
        }
    }
}