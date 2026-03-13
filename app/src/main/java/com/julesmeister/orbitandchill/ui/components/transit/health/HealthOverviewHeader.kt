package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * Health Overview Header
 * Shows overall vitality and health status
 * Optimized for both phone and tablet layouts
 */
@Composable
internal fun HealthOverviewHeader(
    healthOutlook: String,
    vitalityScore: Int,
    activeSystemsCount: Int,
    sixthHouseHealth: SixthHouseHealth,
    onForecastClick: () -> Unit
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isTablet) 16.dp else 12.dp),
            verticalArrangement = Arrangement.spacedBy(if (isTablet) 8.dp else 6.dp)
        ) {
            // Title row with 6th house indicator on right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = "🏥 HEALTH ASTROLOGY",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontSize = if (isTablet) 16.sp else 14.sp,
                    letterSpacing = 0.5.sp
                )

                // 6th House indicator (top-right)
                if (sixthHouseHealth.isActive) {
                    SixthHouseHealthBar(
                        sixthHouseHealth = sixthHouseHealth,
                        isTablet = isTablet
                    )
                }
            }

            // Subtitle
            Text(
                text = "Medical astrology insights based on current transits",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                fontSize = if (isTablet) 12.sp else 10.sp,
                lineHeight = if (isTablet) 16.sp else 14.sp
            )

            // Overall outlook with forecast button
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(if (isTablet) 12.dp else 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Overall Outlook",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        fontSize = if (isTablet) 10.sp else 9.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = healthOutlook,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = if (isTablet) 13.sp else 12.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = if (isTablet) 18.sp else 16.sp
                    )
                }
            }

            // Active systems count
            if (activeSystemsCount > 0) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔍",
                        fontSize = if (isTablet) 14.sp else 12.sp
                    )
                    Text(
                        text = "$activeSystemsCount body systems affected",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = if (isTablet) 11.sp else 10.sp
                    )
                }
            }
        }
    }
}
