package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.MoonTransitService
import com.julesmeister.orbitandchill.service.calculateElementalBalance
import com.julesmeister.orbitandchill.service.getElementEmoji
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.chartheader.TabletChartHeader
import com.julesmeister.orbitandchill.ui.components.chartheader.PhoneChartHeader
import com.julesmeister.orbitandchill.ui.components.chartheader.ChartSystemSwitcher

/**
 * Main chart header component - responsive layout for tablet and phone
 * Split into modular components in chartheader/ subdirectory
 */
@Composable
fun ChartHeader(
    person: Person?,
    chartData: NatalChartData?,
    chartSystem: ChartSystemType = ChartSystemType.PLACIDUS,
    onSystemChanged: ((ChartSystemType) -> Unit)? = null
) {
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
                brush = Brush.linearGradient(
                    colors = listOf(
                        OrbitPrimary,
                        OrbitPrimary.copy(alpha = 0.92f),
                        Color(0xFF4338CA),
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
            .padding(if (isTablet) 20.dp else 16.dp)
    ) {
        if (person != null) {
            if (isTablet) {
                // Tablet: Full detailed layout (compact for portrait)
                TabletChartHeader(person, chartData, isCompact, chartSystem, onSystemChanged)
            } else {
                // Phone: Minimalist compact layout
                PhoneChartHeader(person, chartData, chartSystem, onSystemChanged)
            }
        } else {
            // Current Day Chart mode - simplified header
            CurrentDayChartHeader(chartData, chartSystem, onSystemChanged)
        }
    }
}

@Composable
private fun CurrentDayChartHeader(
    chartData: NatalChartData?,
    chartSystem: ChartSystemType = ChartSystemType.PLACIDUS,
    onSystemChanged: ((ChartSystemType) -> Unit)? = null
) {
    val now = java.time.LocalDateTime.now(java.time.ZoneId.of("UTC"))
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM d, yyyy")
    val timeFormatter = java.time.format.DateTimeFormatter.ofPattern("h:mm a")
    val date = now.format(dateFormatter)
    val time = now.format(timeFormatter)
    val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"
    val currentMoonPhase = remember { MoonTransitService.getCurrentMoonPhase(now) }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Compact top row: Title and Sun Sign
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's Chart",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            // Sun Sign and Moon Phase
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Sun Sign
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = null,
                        tint = AppColors.SunGold,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = sunSign,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
                // Moon Phase
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = currentMoonPhase.emoji,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = currentMoonPhase.phaseName,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Date and time in one compact row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = date,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.9f)
            )
            Text(
                text = "\u2022",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.5f)
            )
            Text(
                text = time + " UTC",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.9f)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Location with chart system switcher
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Greenwich (UTC+0)",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Normal,
                color = Color.White.copy(alpha = 0.7f)
            )

            // Chart System Switcher
            ChartSystemSwitcher(
                selectedSystem = chartData?.chartSystem ?: chartSystem,
                onSystemChanged = onSystemChanged ?: {}
            )
        }

        // Elemental Balance (compact) - if chart data available
        chartData?.let {
            val balance = remember(chartData) { calculateElementalBalance(chartData) }
            Spacer(modifier = Modifier.height(8.dp))

            // Single compact row with dominant/lacking and counts
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Dominant and lacking in compact format
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Dominant
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = getElementEmoji(balance.dominant),
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = balance.dominant,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    // Lacking (if any)
                    balance.lacking?.let { lacking ->
                        Text(
                            text = "\u2022",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.5f)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = getElementEmoji(lacking),
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                text = "lacks $lacking",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Normal,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                    }
                }

                // Element counts (compact)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "\uD83D\uDD25${balance.fire}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "\uD83C\uDF0D${balance.earth}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "\uD83D\uDCA8${balance.air}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "\uD83D\uDCA7${balance.water}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}