package com.julesmeister.orbitandchill.ui.screens.healthforecast

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.ForecastTimeFrame
import com.julesmeister.orbitandchill.data.HealthForecast
import com.julesmeister.orbitandchill.ui.screens.ForecastSortBy
import java.time.format.DateTimeFormatter

/**
 * Time Frame Selector - Split button style
 */
@Composable
fun TimeFrameSelector(
    selectedTimeFrame: ForecastTimeFrame,
    onTimeFrameSelected: (ForecastTimeFrame) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "⏱️ Time Frame",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Row(
            modifier = Modifier.fillMaxWidth().height(40.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            ForecastTimeFrame.values().forEachIndexed { index, timeFrame ->
                val isFirst = index == 0
                val isLast = index == ForecastTimeFrame.values().size - 1
                Surface(
                    onClick = { onTimeFrameSelected(timeFrame) },
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    shape = when {
                        isFirst -> RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp, topEnd = 4.dp, bottomEnd = 4.dp)
                        isLast -> RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp, topEnd = 12.dp, bottomEnd = 12.dp)
                        else -> RoundedCornerShape(4.dp)
                    },
                    color = if (selectedTimeFrame == timeFrame) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedTimeFrame == timeFrame) 3.dp else 1.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = timeFrame.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (selectedTimeFrame == timeFrame) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 11.sp,
                            color = if (selectedTimeFrame == timeFrame) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

/**
 * Forecast Description Card
 */
@Composable
fun ForecastDescriptionCard(timeFrame: ForecastTimeFrame) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("🔮 What This Shows", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
            Text(
                text = buildString {
                    append("This forecast analyzes sustained outer planet transits (Saturn, Uranus, Neptune, Pluto) over the next ${timeFrame.label.lowercase()}.\n\n")
                    append("These slow-moving planets indicate:\n• Chronic health conditions\n• Major health transformations\n• Long-term wellness patterns\n• Preventive care opportunities")
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                lineHeight = 18.sp
            )
        }
    }
}

/**
 * Forecast Card - Adaptive design for phone and tablet
 */
@Composable
fun ForecastCard(forecast: HealthForecast, modifier: Modifier = Modifier) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
    val severityColor = when (forecast.severityLevel) {
        "Critical" -> Color(0xFFEF4444)
        "High" -> Color(0xFFFB923C)
        "Moderate" -> Color(0xFFFBBF24)
        else -> Color(0xFF10B981)
    }
    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy")

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(if (isTablet) 16.dp else 12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(if (isTablet) 20.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(if (isTablet) 14.dp else 12.dp)
        ) {
            // Header row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("${forecast.transitingPlanet} ${forecast.aspectType}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(forecast.natalPoint, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
                Surface(shape = RoundedCornerShape(4.dp), color = severityColor.copy(alpha = 0.15f)) {
                    Text(forecast.severityLevel, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = severityColor, fontSize = 10.sp)
                }
            }
            // Date range
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("📅", fontSize = 14.sp)
                Text("${forecast.startDate.format(dateFormatter)} - ${forecast.endDate.format(dateFormatter)}", style = MaterialTheme.typography.bodySmall, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
            // Affected systems
            if (forecast.affectedBodySystems.isNotEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🫀", fontSize = 14.sp)
                    Text(forecast.affectedBodySystems, style = MaterialTheme.typography.bodySmall, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
            HorizontalDivider()
            Text("Health Concern", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Text(forecast.healthConcern, style = MaterialTheme.typography.bodySmall, lineHeight = 18.sp)
            Text("Recommendations", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Text(forecast.recommendations, style = MaterialTheme.typography.bodySmall, lineHeight = 18.sp, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun LoadingStateCard() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                com.julesmeister.orbitandchill.ui.components.WavyCircularProgressIndicator()
                Text("Calculating outer planet transits...", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
            }
        }
    }
}

@Composable
fun EmptyStateCard(message: String) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
            Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        }
    }
}

@Composable
fun SortSelector(selectedSort: ForecastSortBy, onSortSelected: (ForecastSortBy) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("🔽 Sort By", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Row(modifier = Modifier.fillMaxWidth().height(36.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            ForecastSortBy.values().forEachIndexed { index, sortOption ->
                val isFirst = index == 0
                val isLast = index == ForecastSortBy.values().size - 1
                Surface(
                    onClick = { onSortSelected(sortOption) },
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    shape = when {
                        isFirst -> RoundedCornerShape(topStart = 10.dp, bottomStart = 10.dp, topEnd = 4.dp, bottomEnd = 4.dp)
                        isLast -> RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp, topEnd = 10.dp, bottomEnd = 10.dp)
                        else -> RoundedCornerShape(4.dp)
                    },
                    color = if (selectedSort == sortOption) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedSort == sortOption) 3.dp else 1.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            sortOption.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (selectedSort == sortOption) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 11.sp,
                            color = if (selectedSort == sortOption) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ErrorStateCard(message: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("⚠️", fontSize = 32.sp)
                Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
            }
        }
    }
}
