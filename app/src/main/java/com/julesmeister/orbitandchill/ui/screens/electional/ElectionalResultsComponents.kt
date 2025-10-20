package com.julesmeister.orbitandchill.ui.screens.electional

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.SurfaceCard
import java.time.format.DateTimeFormatter

/**
 * Results Display with Windows - Transit-style Design
 */
@Composable
fun ElectionalResults(
    windows: List<ElectionWindow>,
    person: Person,
    goal: ElectionGoalType,
    onShowCalendar: () -> Unit
) {
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(if (isTablet) 16.dp else 12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(if (isTablet) 12.dp else 8.dp)
    ) {
        // Compact header
        SurfaceCard(
            backgroundColor = Color(0xFFD1C4E9), // Soft lavender
            cornerRadius = 12.dp,
            padding = if (isTablet) 16.dp else 12.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = goal.icon,
                    style = if (isTablet) MaterialTheme.typography.headlineLarge else MaterialTheme.typography.headlineMedium
                )
                Column {
                    Text(
                        text = goal.displayName,
                        style = if (isTablet) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1a1a1a)
                    )
                    Text(
                        text = person.name,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1a1a1a).copy(alpha = 0.7f)
                    )
                }
            }
        }

        // Compact calendar button
        Button(
            onClick = onShowCalendar,
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isTablet) 48.dp else 40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("View Calendar", style = MaterialTheme.typography.bodyMedium)
        }

        // Results
        if (windows.isEmpty()) {
            NoResultsCard(goal)
        } else {
            // Count header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${windows.size} Window${if (windows.size > 1) "s" else ""} Found",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Showing ${windows.take(10).size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            // Windows list
            windows.take(10).forEachIndexed { index, window ->
                WindowCard(window = window, rank = index + 1, isTablet = isTablet)
            }

            if (windows.size > 10) {
                Text(
                    text = "+${windows.size - 10} more windows in calendar view",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }
    }
}

/**
 * Transit-style window card - clean and modern
 */
@Composable
fun WindowCard(window: ElectionWindow, rank: Int, isTablet: Boolean = false) {
    var showDialog by remember { mutableStateOf(false) }

    // Unique color for each rank position (cycles through palette)
    val colorPalette = listOf(
        Color(0xFF9C27B0),  // Rich purple
        Color(0xFF66BB6A),  // Vibrant green
        Color(0xFF42A5F5),  // Bright blue
        Color(0xFFEF5350),  // Coral red
        Color(0xFFFF7043),  // Deep orange
        Color(0xFF26A69A),  // Teal
        Color(0xFFAB47BC),  // Deep purple
        Color(0xFF5C6BC0),  // Indigo
        Color(0xFF29B6F6),  // Light blue
        Color(0xFF66BB6A)   // Green
    )

    val backgroundColor = colorPalette[(rank - 1) % colorPalette.size]

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { showDialog = true },
        shape = RoundedCornerShape(12.dp),
        color = backgroundColor,
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isTablet) 16.dp else 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header: Rank + Rating Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Rank badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White.copy(alpha = 0.9f))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "#$rank",
                        style = if (isTablet) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = backgroundColor
                    )
                }

                // Segmented rating bar
                Row(
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(5) { index ->
                        Box(
                            modifier = Modifier
                                .width(if (isTablet) 28.dp else 24.dp)
                                .height(if (isTablet) 8.dp else 6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(
                                    if (index < window.rating) {
                                        Color.White.copy(alpha = 0.95f)
                                    } else {
                                        Color.White.copy(alpha = 0.25f)
                                    }
                                )
                        )
                    }
                }
            }

            // Date range - white text
            val dateFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")
            val isSingleDay = window.startDate == window.endDate

            Text(
                text = if (isSingleDay) {
                    window.startDate.format(dateFormatter)
                } else {
                    "${window.startDate.format(dateFormatter)} - ${window.endDate.format(dateFormatter)}"
                },
                style = if (isTablet) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            // Best moment
            window.bestMoment?.let { moment ->
                val timeFormatter = DateTimeFormatter.ofPattern("h:mm a")
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.White.copy(alpha = 0.25f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "BEST TIME",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Text(
                        text = "${moment.format(dateFormatter)} at ${moment.format(timeFormatter)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.95f)
                    )
                }
            }

            // Strategy tips with improved bullets (no divider)
            if (window.strategyTips.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    window.strategyTips.take(3).forEach { tip ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            // Circle bullet
                            Box(
                                modifier = Modifier
                                    .padding(top = 6.dp)
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.9f))
                            )
                            Text(
                                text = tip,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.95f),
                                modifier = Modifier.weight(1f),
                                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
                            )
                        }
                    }
                }
            }
        }
    }

    // Show dialog with transit details
    if (showDialog) {
        WindowDetailsDialog(
            window = window,
            rank = rank,
            backgroundColor = backgroundColor,
            onDismiss = { showDialog = false }
        )
    }
}

/**
 * No results message
 */
@Composable
private fun NoResultsCard(goal: ElectionGoalType) {
    SurfaceCard(
        backgroundColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        cornerRadius = 12.dp,
        padding = 20.dp
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "No Strong Windows Found",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Try a longer time range or view the calendar to see all days",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}
