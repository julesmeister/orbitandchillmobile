package com.julesmeister.orbitandchill.ui.screens.planetaryhours

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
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
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.ui.screens.time.CountdownText
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Location + date with navigation — inline content (no card wrapper, used inside dashboard card)
 */
@Composable
fun LocationAndDateCard(
    data: PlanetaryHoursData,
    selectedDate: LocalDate,
    onPreviousDay: () -> Unit,
    onNextDay: () -> Unit,
    onResetToToday: () -> Unit,
    onLocationClick: () -> Unit = {},
) {
    // Date navigation row with location
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Previous day button
        OrbitTonalActionButton(
            icon = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
            onClick = onPreviousDay,
            tint = Color(0xFF4F46E5),
            size = 36.dp,
            iconSize = 20.dp,
            contentDescription = "Previous day",
        )

        // Location and date info (center, takes available space)
        Row(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(12.dp))
                .clickable { onLocationClick() },
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OrbitIconBox(
                icon = Icons.Default.Place,
                tint = Color(0xFF4F46E5),
                size = 40.dp,
                iconSize = 20.dp,
            )
            Column {
                Text(
                    text = data.locationName,
                    fontSize = 15.sp,
                    lineHeight = OrbitLineHeight15,
                    fontWeight = FontWeight.SemiBold,
                    color = OrbitOnSurface,
                )
                Text(
                    text = data.date.format(DateTimeFormatter.ofPattern("EEE, MMM d, yyyy")),
                    fontSize = 12.sp,
                    lineHeight = OrbitLineHeight12,
                    color = OrbitOnSurfaceVariant,
                )
            }
        }

        // Next day button
        OrbitTonalActionButton(
            icon = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            onClick = onNextDay,
            tint = Color(0xFF4F46E5),
            size = 36.dp,
            iconSize = 20.dp,
            contentDescription = "Next day",
        )
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Today button (only show if not on current date)
    val isToday = selectedDate == LocalDate.now()
    if (!isToday) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            Surface(
                onClick = onResetToToday,
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFF4F46E5).copy(alpha = 0.12f),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        Icons.Default.Today,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = Color(0xFF4F46E5),
                    )
                    Text(
                        "Go to Today",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF4F46E5),
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
    }

    // Coordinates row
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        OrbitTonalBadge(
            text = "Lat: ${String.format("%.4f°", data.latitude)}",
            icon = Icons.Default.MyLocation,
            color = Color(0xFF64748B),
        )
        OrbitTonalBadge(
            text = "Lon: ${String.format("%.4f°", data.longitude)}",
            icon = Icons.Default.MyLocation,
            color = Color(0xFF64748B),
        )
    }
}

/**
 * Current hour — tonal card with countdown
 */
@Composable
fun CurrentHourCard(data: PlanetaryHoursData) {
    val currentHour = data.currentHour
    val nextHour = data.nextHour

    if (currentHour != null) {
        val hourColor = planetHourColor(currentHour.planet)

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
                        // Planet symbol in squircle
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(hourColor.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                currentHour.symbol,
                                fontSize = 24.sp,
                                color = hourColor,
                            )
                        }
                        Column {
                            Text(
                                currentHour.planet,
                                fontSize = 18.sp,
                                lineHeight = OrbitLineHeight18,
                                fontWeight = FontWeight.Bold,
                                color = OrbitOnSurface,
                            )
                            Text(
                                currentHour.timeRange,
                                fontSize = 12.sp,
                                lineHeight = OrbitLineHeight12,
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
                        )
                    }
                }

                // Next hour
                if (nextHour != null) {
                    OrbitListDivider()
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("Next:", fontSize = 12.sp, color = OrbitOnSurfaceVariant)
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

/**
 * Sunrise/Sunset — tonal badges side by side
 */
@Composable
fun SunInfoCard(data: PlanetaryHoursData) {
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // Sunrise
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFFFEF3C7))
                .padding(14.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OrbitIconBox(
                    icon = Icons.Default.WbTwilight,
                    tint = Color(0xFFB45309),
                    size = 36.dp,
                    iconSize = 18.dp,
                )
                Column {
                    Text("Sunrise", fontSize = 11.sp, lineHeight = OrbitLineHeight11, color = OrbitOnSurfaceVariant)
                    Text(
                        data.sunrise.format(timeFormatter),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = OrbitOnSurface,
                    )
                }
            }
        }

        // Sunset
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFFEDE9FE))
                .padding(14.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OrbitIconBox(
                    icon = Icons.Default.WbSunny,
                    tint = Color(0xFF7C3AED),
                    size = 36.dp,
                    iconSize = 18.dp,
                )
                Column {
                    Text("Sunset", fontSize = 11.sp, lineHeight = OrbitLineHeight11, color = OrbitOnSurfaceVariant)
                    Text(
                        data.sunset.format(timeFormatter),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = OrbitOnSurface,
                    )
                }
            }
        }
    }
}

/**
 * Day Ruler + Current Hour — tonal squircles side by side
 */
@Composable
fun DayRulerAndCurrentHourCard(data: PlanetaryHoursData) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // Current Hour
        PlanetSquircleColumn(
            label = "Current Hour",
            name = data.currentHour?.planet ?: "None",
            symbol = data.currentHour?.symbol ?: "—",
            planet = data.currentHour?.planet ?: "",
            modifier = Modifier.weight(1f),
        )
        // Day Ruler
        val dayRulerData = PLANETARY_DATA_MAP[data.dayRuler]
        PlanetSquircleColumn(
            label = "Day Ruler",
            name = data.dayRuler,
            symbol = dayRulerData?.symbol ?: "—",
            planet = data.dayRuler,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun PlanetSquircleColumn(
    label: String,
    name: String,
    symbol: String,
    planet: String,
    modifier: Modifier = Modifier,
) {
    val color = planetHourColor(planet)
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(color.copy(alpha = 0.08f))
            .padding(16.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(color.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(symbol, fontSize = 26.sp, color = color)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(label, fontSize = 11.sp, lineHeight = OrbitLineHeight11, color = OrbitOnSurfaceVariant)
            Text(name, fontSize = 15.sp, lineHeight = OrbitLineHeight15, fontWeight = FontWeight.Bold, color = OrbitOnSurface)
        }
    }
}

/**
 * Planetary hour row — tappable to set alarm
 */
@Composable
fun PlanetaryHourRow(
    hour: PlanetaryHour,
    onSetAlarm: (PlanetaryHour) -> Unit = {},
) {
    val hourColor = planetHourColor(hour.planet)
    var showAlarmDialog by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (hour.isCurrent) Modifier.background(hourColor.copy(alpha = OrbitAlphaItemFillActive))
                else Modifier
            )
            .clickable { showAlarmDialog = true }
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f),
        ) {
            // Planet symbol squircle
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(hourColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(hour.symbol, fontSize = 20.sp, color = hourColor)
            }
            Column {
                Text(
                    hour.planet,
                    fontSize = 15.sp,
                    lineHeight = OrbitLineHeight15,
                    fontWeight = if (hour.isCurrent) FontWeight.Bold else FontWeight.Medium,
                    color = OrbitOnSurface,
                )
                Text(
                    hour.influence,
                    fontSize = 11.sp,
                    lineHeight = OrbitLineHeight11,
                    color = OrbitOnSurfaceVariant,
                    maxLines = 1,
                )
            }
        }
        Column(horizontalAlignment = Alignment.End) {
            if (hour.isCurrent) {
                TintedChip("Now", hourColor)
            } else {
                Text(
                    "Hour ${hour.hour}",
                    fontSize = 11.sp,
                    lineHeight = OrbitLineHeight11,
                    color = OrbitOnSurfaceVariant,
                )
            }
            Text(
                hour.timeRange,
                fontSize = 13.sp,
                lineHeight = OrbitLineHeight13,
                fontWeight = FontWeight.Medium,
                color = OrbitOnSurface,
            )
        }
    }

    if (showAlarmDialog) {
        SetAlarmDialog(
            hour = hour,
            hourColor = hourColor,
            onConfirm = {
                onSetAlarm(hour)
                showAlarmDialog = false
            },
            onDismiss = { showAlarmDialog = false },
        )
    }
}

/**
 * Alarm confirmation dialog
 */
@Composable
private fun SetAlarmDialog(
    hour: PlanetaryHour,
    hourColor: Color,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val timeFormatter = DateTimeFormatter.ofPattern("h:mm a")

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            OrbitIconBox(
                icon = Icons.Default.Alarm,
                tint = hourColor,
                size = 48.dp,
                iconSize = 24.dp,
            )
        },
        title = {
            Text(
                "Set Alarm",
                fontWeight = FontWeight.SemiBold,
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "Set an alarm for the ${hour.planet} hour?",
                    fontSize = 14.sp,
                    color = OrbitOnSurfaceVariant,
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(hourColor.copy(alpha = 0.08f))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(hour.symbol, fontSize = 22.sp, color = hourColor)
                    Column {
                        Text(
                            hour.startTime.format(timeFormatter),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = OrbitOnSurface,
                        )
                        Text(
                            hour.influence,
                            fontSize = 12.sp,
                            color = OrbitOnSurfaceVariant,
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Icon(
                    Icons.Default.Alarm,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = hourColor,
                )
                Spacer(Modifier.width(4.dp))
                Text("Set Alarm", color = hourColor)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
    )
}

// ── Helpers ──────────────────────────────────────────────────────────────────

internal val PLANETARY_DATA_MAP = mapOf(
    "Sun" to PlanetDisplayInfo("☉"),
    "Moon" to PlanetDisplayInfo("☽"),
    "Mars" to PlanetDisplayInfo("♂"),
    "Mercury" to PlanetDisplayInfo("☿"),
    "Jupiter" to PlanetDisplayInfo("♃"),
    "Venus" to PlanetDisplayInfo("♀"),
    "Saturn" to PlanetDisplayInfo("♄")
)

internal data class PlanetDisplayInfo(val symbol: String)

/**
 * Readable planet color for text, symbols and tints. The service's hex colors
 * (gold, silver, cyan…) are too light to read on white, so the screen uses the
 * shared palette instead.
 */
internal fun planetHourColor(planet: String): Color = OrbitPalette.planet(planet)
