package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.HealthAstrologyService
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * 6th House Health Data
 * Tracks harmonious vs challenging aspects to the health house
 */
data class SixthHouseHealth(
    val isActive: Boolean,
    val harmonious: Int,
    val challenging: Int,
    val score: Int
)

/**
 * Health Insights View
 *
 * Shows medical astrology analysis based on current transits.
 * Displays body systems affected by transits with health recommendations.
 */
@Composable
fun HealthInsightsView(
    transitAspects: List<TransitAspect>,
    natalPlanets: List<PlanetPosition>,
    transitPlanets: List<PlanetPosition> = emptyList(),
    natalHouses: List<com.julesmeister.orbitandchill.data.HousePosition>? = null,
    onForecastClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Analyze health transits
    val healthInsights = remember(transitAspects, natalPlanets, transitPlanets, natalHouses) {
        val result = HealthAstrologyService.analyzeHealthTransits(
            transitAspects,
            natalPlanets,
            transitPlanets,
            natalHouses  // Pass natal houses for 6th house detection
        )
        android.util.Log.d("HealthAstrology", "Analyzed ${result.size} body systems, transitAspects: ${transitAspects.size}, 6th house check: ${natalHouses != null}")
        result
    }

    // Get vitality score
    val vitalityScore = remember(transitAspects) {
        HealthAstrologyService.getVitalityScore(transitAspects)
    }

    // Get overall health outlook
    val healthOutlook = remember(healthInsights) {
        HealthAstrologyService.getHealthOutlook(healthInsights)
    }

    // Filter to show active systems first
    val displayInsights = remember(healthInsights) {
        val active = healthInsights.filter { it.totalAspects > 0 }
        android.util.Log.d("HealthAstrology", "Displaying ${active.size} active body systems")
        active
    }

    // Check if 6th house is involved and calculate health quality

    val sixthHouseHealth = remember(healthInsights) {
        val hasInfluence = healthInsights.any { it.sixthHouseInfluence }
        if (hasInfluence) {
            // Sum up all 6th house related aspects
            val harmonious = healthInsights.filter { it.sixthHouseInfluence }.sumOf { it.harmonious }
            val challenging = healthInsights.filter { it.sixthHouseInfluence }.sumOf { it.challenging }
            val score = harmonious - challenging
            SixthHouseHealth(true, harmonious, challenging, score)
        } else {
            SixthHouseHealth(false, 0, 0, 0)
        }
    }

    // Health overview header
    HealthOverviewHeader(
        healthOutlook = healthOutlook,
        vitalityScore = vitalityScore,
        activeSystemsCount = displayInsights.size,
        sixthHouseHealth = sixthHouseHealth,
        onForecastClick = onForecastClick
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Selected insight for detail dialog
    var selectedInsight by remember { mutableStateOf<HealthAstrologyService.HealthInsight?>(null) }

    if (displayInsights.isEmpty()) {
        // Empty state
        EmptyHealthState()
    } else {
        // Render health insight cards directly (just like THEMES tab)
        android.util.Log.d("HealthAstrology", "Rendering ${displayInsights.size} health cards")
        displayInsights.forEach { insight ->
            HealthInsightCard(
                insight = insight,
                isCompact = !isTablet,
                onClick = { selectedInsight = insight }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }

    // Show detail dialog when insight is clicked
    selectedInsight?.let { insight ->
        HealthDetailDialog(
            insight = insight,
            onDismiss = { selectedInsight = null }
        )
    }
}

/**
 * Health Overview Header
 * Shows overall vitality and health status
 * Optimized for both phone and tablet layouts
 */
@Composable
private fun HealthOverviewHeader(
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
                    // Header row with label and forecast button
                    /*Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {*/
                        Text(
                            text = "Overall Outlook",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            fontSize = if (isTablet) 10.sp else 9.sp,
                            fontWeight = FontWeight.Bold
                        )

                        // Forecast button
                        /*Surface(
                            modifier = Modifier.clickable { onForecastClick() },
                            shape = RoundedCornerShape(4.dp),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "📅",
                                    fontSize = if (isTablet) 12.sp else 10.sp
                                )
                                Text(
                                    text = "Forecast",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    fontSize = if (isTablet) 10.sp else 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }*/
                    /*}*/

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

/**
 * Vitality Badge - Shows overall energy level
 * Supports compact mode for phones and full mode for tablets
 * Uses warm peach/orange color palette
 */
@Composable
private fun VitalityBadge(score: Int, isCompact: Boolean = false) {
    // Peach/orange color scheme
    data class BadgeStyle(val icon: String, val text: String, val bgColor: Color, val textColor: Color)

    val style = when {
        score > 4 -> BadgeStyle("⭐", "Excellent", Color(0xFFFFECB3), Color(0xFF6D4C00))  // Light peach-yellow, dark brown
        score > 0 -> BadgeStyle("✨", "Good", Color(0xFFFFE0B2), Color(0xFF8B4513))       // Soft peach, saddle brown
        score == 0 -> BadgeStyle("⚖️", "Balanced", Color(0xFFFFD4A3), Color(0xFF8B5A00))  // Warm peach, dark orange-brown
        score > -4 -> BadgeStyle("🔔", "Careful", Color(0xFFFFCC80), Color(0xFF994D00))   // Medium orange, burnt orange text
        else -> BadgeStyle("⚠️", "Low", Color(0xFFFFB74D), Color(0xFF663300))            // Deep orange, dark chocolate text
    }

    Surface(
        modifier = if (isCompact) Modifier.fillMaxWidth() else Modifier,
        shape = RoundedCornerShape(8.dp),
        color = style.bgColor
    ) {
        if (isCompact) {
            // PHONE: Horizontal full-width layout
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = style.icon,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "Vitality",
                        style = MaterialTheme.typography.labelMedium,
                        color = style.textColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = style.text,
                    style = MaterialTheme.typography.titleSmall,
                    color = style.textColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black
                )
            }
        } else {
            // TABLET: Compact vertical badge
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = style.icon,
                    fontSize = 16.sp
                )
                Column {
                    Text(
                        text = "Vitality",
                        style = MaterialTheme.typography.labelSmall,
                        color = style.textColor,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = style.text,
                        style = MaterialTheme.typography.labelMedium,
                        color = style.textColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}

/**
 * 6th House Health Quality Bar
 * Single row of 10 segments - green for harmonious, red for challenging
 */
@Composable
private fun SixthHouseHealthBar(
    sixthHouseHealth: SixthHouseHealth,
    isTablet: Boolean
) {
    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        // Label
        Text(
            text = "⚕️ 6th",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            fontSize = if (isTablet) 9.sp else 8.sp,
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
        )

        // Single bar with 10 segments
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            val totalAspects = sixthHouseHealth.harmonious + sixthHouseHealth.challenging

            // Scale to fit within 10 segments if needed
            val harmoniousCount = if (totalAspects > 10) {
                // Proportional scaling
                ((sixthHouseHealth.harmonious.toFloat() / totalAspects) * 10).toInt()
            } else {
                sixthHouseHealth.harmonious
            }

            val challengingCount = if (totalAspects > 10) {
                // Fill the rest up to 10
                10 - harmoniousCount
            } else {
                sixthHouseHealth.challenging
            }

            repeat(10) { index ->
                Box(
                    modifier = Modifier
                        .width(if (isTablet) 8.dp else 6.dp)
                        .height(if (isTablet) 10.dp else 8.dp)
                        .padding(1.dp)
                ) {
                    val color = when {
                        index < harmoniousCount -> Color(0xFF10B981)  // Green for harmonious
                        index < harmoniousCount + challengingCount -> Color(0xFFEF4444)  // Red for challenging
                        else -> Color(0xFFE5E7EB)  // Gray for empty
                    }

                    Surface(
                        shape = RoundedCornerShape(2.dp),
                        color = color
                    ) {
                        Box(modifier = Modifier.fillMaxSize())
                    }
                }
            }
        }
    }
}

/**
 * Empty state when no health transits are active
 */
@Composable
private fun EmptyHealthState() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "🌿",
                style = MaterialTheme.typography.displayMedium
            )
            Text(
                text = "Peaceful health period",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
            Text(
                text = "No significant planetary influences on health right now",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
        }
    }
}
