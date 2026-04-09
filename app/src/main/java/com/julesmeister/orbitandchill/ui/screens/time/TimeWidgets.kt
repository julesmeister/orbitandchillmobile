package com.julesmeister.orbitandchill.ui.screens.time

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import com.julesmeister.orbitandchill.ui.components.*
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

// ── Planetary Hours Widget ──────────────────────────────────────────────────

@Composable
fun PlanetaryHoursWidget(
    hoursData: PlanetaryHoursData?,
    isLoading: Boolean,
    onViewMore: () -> Unit,
) {
    OrbitDashboardCard(
        label = "Planetary Hours",
        labelColor = Color(0xFF4338CA),
        animationDelay = 0,
        actions = {
            OrbitTonalActionButton(
                icon = Icons.AutoMirrored.Filled.ArrowForward,
                onClick = onViewMore,
                tint = Color(0xFF4338CA),
            )
        },
    ) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(32.dp),
                        color = Color(0xFF4338CA),
                        strokeWidth = 3.dp,
                    )
                }
            } else if (hoursData != null) {
                CurrentHourPreview(hoursData)

                Spacer(Modifier.height(10.dp))

                // Day ruler + date in one badge row
                OrbitTonalBadge(
                    text = "${hoursData.dayRuler} · ${hoursData.date.format(DateTimeFormatter.ofPattern("EEE, MMM d"))}",
                    icon = Icons.Default.Star,
                    color = Color(0xFF4338CA),
                )
            } else {
                Text(
                    "Unable to load planetary hours",
                    fontSize = 14.sp,
                    color = OrbitOnSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun CurrentHourPreview(hoursData: PlanetaryHoursData) {
    val currentHour = hoursData.currentHour
    val nextHour = hoursData.nextHour

    if (currentHour != null) {
        val hourColor = parseWidgetColor(currentHour.color)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(hourColor.copy(alpha = 0.10f))
                .padding(14.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        // Planet symbol in squircle (replaces AccessTime icon)
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(hourColor.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                currentHour.symbol,
                                fontSize = 22.sp,
                                color = hourColor,
                            )
                        }
                        Column {
                            Text(
                                currentHour.planet,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = OrbitOnSurface,
                            )
                            Text(
                                currentHour.timeRange,
                                fontSize = 12.sp,
                                color = OrbitOnSurfaceVariant,
                            )
                        }
                    }

                    // Live countdown (isolated to prevent parent recompositions)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(hourColor.copy(alpha = 0.12f))
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                    ) {
                        CountdownText(
                            endTime = currentHour.endTime,
                            color = hourColor,
                            fontSize = 15.sp,
                        )
                    }
                }

                // Next hour preview
                if (nextHour != null) {
                    OrbitListDivider()
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            "Next:",
                            fontSize = 12.sp,
                            color = OrbitOnSurfaceVariant,
                        )
                        Text(
                            "${nextHour.symbol} ${nextHour.planet}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = OrbitOnSurface,
                        )
                        Text(
                            "at ${nextHour.startTime.format(DateTimeFormatter.ofPattern("HH:mm"))}",
                            fontSize = 12.sp,
                            color = OrbitOnSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

private fun parseWidgetColor(colorString: String): Color {
    return try {
        Color(android.graphics.Color.parseColor(colorString))
    } catch (_: Exception) {
        Color.Gray
    }
}

/**
 * Isolated countdown text that only recomposes itself every second.
 * Prevents parent composables from recomposing on every tick.
 */
@Composable
fun CountdownText(
    endTime: LocalDateTime,
    color: Color,
    fontSize: androidx.compose.ui.unit.TextUnit = 16.sp,
) {
    var timeRemaining by remember { mutableStateOf("") }

    LaunchedEffect(endTime) {
        while (true) {
            timeRemaining = PlanetaryHoursService.getTimeUntilNextHour(
                com.julesmeister.orbitandchill.service.PlanetaryHour(
                    hour = 0,
                    planet = "",
                    symbol = "",
                    color = "#000000",
                    influence = "",
                    timeRange = "",
                    isCurrent = true,
                    startTime = LocalDateTime.now(),
                    endTime = endTime,
                    isDayHour = true
                ),
                LocalDateTime.now()
            )
            kotlinx.coroutines.delay(1000)
        }
    }

    Text(
        text = timeRemaining,
        fontSize = fontSize,
        fontWeight = FontWeight.Bold,
        color = color,
    )
}
