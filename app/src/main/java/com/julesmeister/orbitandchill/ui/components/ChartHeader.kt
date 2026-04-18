package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.chartheader.TabletChartHeader
import com.julesmeister.orbitandchill.ui.components.chartheader.PhoneChartHeader
import com.julesmeister.orbitandchill.ui.components.qualities.getZodiacSign

/**
 * Main chart header component - responsive layout for tablet and phone
 * Split into modular components in chartheader/ subdirectory
 */
@Composable
fun ChartHeader(person: Person?, chartData: NatalChartData?) {
    // Detect tablet vs phone layout
    // Use both WindowSizeClass AND screen width to properly detect tablets in portrait mode
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val configuration = androidx.compose.ui.platform.LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val isLandscape = configuration.screenWidthDp > configuration.screenHeightDp

    // Tablet if EXPANDED class OR screen width >= 600dp (standard tablet breakpoint)
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED ||
            screenWidthDp >= 600

    // Use compact mode for portrait tablets
    val isCompact = isTablet && !isLandscape

    // Gradient card with rounded corners
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (isTablet) 16.dp else 12.dp)
            .clip(RoundedCornerShape(if (isTablet) 16.dp else 12.dp))
            .background(
                brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF5936B4),
                        Color(0xFF362A84)
                    )
                )
            )
            .padding(if (isTablet) 20.dp else 16.dp)
    ) {
        if (person != null) {
            if (isTablet) {
                // Tablet: Full detailed layout (compact for portrait)
                TabletChartHeader(person, chartData, isCompact)
            } else {
                // Phone: Minimalist compact layout
                PhoneChartHeader(person, chartData)
            }
        } else {
            // Current Day Chart mode - simplified header
            CurrentDayChartHeader(chartData)
        }
    }
}

@Composable
private fun CurrentDayChartHeader(chartData: NatalChartData?) {
    val now = java.time.LocalDateTime.now()
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy")
    val timeFormatter = java.time.format.DateTimeFormatter.ofPattern("h:mm a")

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Title row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Today,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = "Current Planetary Positions",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        // Date and time
        Text(
            text = now.format(dateFormatter) + " at " + now.format(timeFormatter) + " UTC",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.8f)
        )

        // Location
        Text(
            text = "Calculated for Greenwich (UTC+0)",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.6f)
        )

        // Chart summary if available
        if (chartData != null) {
            val sunSign = chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }?.sign ?: "Unknown"
            val moonSign = chartData.planets.find { it.name.equals("Moon", ignoreCase = true) }?.sign ?: "Unknown"
            val ascendant = getZodiacSign(chartData.ascendant)

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = Color.White.copy(alpha = 0.2f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CurrentDayHeaderItem("Sun", sunSign)
                CurrentDayHeaderItem("Moon", moonSign)
                CurrentDayHeaderItem("ASC", ascendant)
            }
        }
    }
}

@Composable
private fun CurrentDayHeaderItem(label: String, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.7f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White,
            fontWeight = FontWeight.Medium
        )
    }
}