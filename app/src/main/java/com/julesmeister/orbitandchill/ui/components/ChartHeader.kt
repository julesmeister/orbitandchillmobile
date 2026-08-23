package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.MoonTransitService
import com.julesmeister.orbitandchill.service.calculateElementalBalance
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.chartheader.CompactElementalBalanceSection
import com.julesmeister.orbitandchill.ui.components.chartheader.PhoneHeaderShape
import com.julesmeister.orbitandchill.ui.components.chartheader.TabletHeaderShape
import com.julesmeister.orbitandchill.ui.components.chartheader.TabletChartHeader
import com.julesmeister.orbitandchill.ui.components.chartheader.PhoneChartHeader
import com.julesmeister.orbitandchill.ui.components.chartheader.ChartSystemSwitcher
import com.julesmeister.orbitandchill.ui.components.chartheader.chartHeaderSurface
import com.julesmeister.orbitandchill.ui.components.chartheader.DefaultChartHeaderHexagonStyle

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

    // Responsive outer spacing; each header variant owns its gradient container.
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (isTablet) OrbitSpace16 else OrbitSpace12)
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
            CurrentDayChartHeader(chartData, chartSystem, onSystemChanged, isTablet)
        }
    }
}

@Composable
private fun CurrentDayChartHeader(
    chartData: NatalChartData?,
    chartSystem: ChartSystemType = ChartSystemType.PLACIDUS,
    onSystemChanged: ((ChartSystemType) -> Unit)? = null,
    isTablet: Boolean = false
) {
    val now = java.time.LocalDateTime.now(java.time.ZoneId.of("UTC"))
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM d, yyyy")
    val timeFormatter = java.time.format.DateTimeFormatter.ofPattern("h:mm a")
    val date = now.format(dateFormatter)
    val time = now.format(timeFormatter)
    val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"
    val currentMoonPhase = remember { MoonTransitService.getCurrentMoonPhase(now) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .chartHeaderSurface(
                shape = if (isTablet) TabletHeaderShape else PhoneHeaderShape,
                patternStyle = DefaultChartHeaderHexagonStyle,
            )
            .padding(if (isTablet) OrbitSpace20 else OrbitSpace16)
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
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            // Sun Sign and Moon Phase
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(OrbitSpace8)
            ) {
                // Sun Sign
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = null,
                        tint = AppColors.SunGold,
                        modifier = Modifier.size(OrbitIcon18)
                    )
                    Spacer(modifier = Modifier.width(OrbitSpace4))
                    Text(
                        text = sunSign,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                // Moon Phase
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = currentMoonPhase.emoji,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.width(OrbitSpace4))
                    Text(
                        text = currentMoonPhase.phaseName,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(OrbitSpace8))

        // Date and time in one compact row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(OrbitSpace8),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = date,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
            )
            Text(
                text = "\u2022",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = OrbitAlphaMuted)
            )
            Text(
                text = time + " UTC",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
            )
        }

        Spacer(modifier = Modifier.height(OrbitSpace6))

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
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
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
            Spacer(modifier = Modifier.height(OrbitSpace8))
            CompactElementalBalanceSection(balance)
        }
    }
}