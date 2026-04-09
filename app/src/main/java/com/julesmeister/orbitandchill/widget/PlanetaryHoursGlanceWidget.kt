package com.julesmeister.orbitandchill.widget

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.LocalContext
import androidx.glance.action.ActionParameters
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.layout.wrapContentHeight
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.MainActivity
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

/**
 * Glance widget implementation for Planetary Hours.
 * Displays current hour, countdown, and next hour preview.
 */
class PlanetaryHoursGlanceWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        // Calculate planetary hours with default location (Manila) or last known location
        // In a full implementation, you'd store location in DataStore/SharedPreferences
        val latitude = getStoredLatitude(context)
        val longitude = getStoredLongitude(context)
        val locationName = getStoredLocationName(context)
        val timezone = ZoneId.systemDefault()

        val hoursData = try {
            PlanetaryHoursService.calculatePlanetaryHours(
                latitude = latitude,
                longitude = longitude,
                date = LocalDate.now(),
                timezone = timezone,
                locationName = locationName
            )
        } catch (e: Exception) {
            null
        }

        provideContent {
            WidgetContent(hoursData = hoursData)
        }
    }

    @Composable
    private fun WidgetContent(hoursData: PlanetaryHoursData?) {
        val context = LocalContext.current

        Box(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC)) // Lighter surface for M3
                .clickable {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                        putExtra("navigate_to", "planetary_hours")
                    }
                    context.startActivity(intent)
                }
                .padding(12.dp)
        ) {
            if (hoursData == null) {
                Text(
                    text = "Tap to load planetary hours",
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF64748B)),
                        fontSize = 16.sp
                    ),
                    modifier = GlanceModifier.fillMaxWidth()
                )
            } else {
                val currentHour = hoursData.currentHour

                if (currentHour != null) {
                    val hourColor = parseColor(currentHour.color)
                    val timeRemaining = PlanetaryHoursService.getTimeUntilNextHour(
                        currentHour,
                        LocalDateTime.now()
                    )

                    // Get surrounding hours for the timeline
                    val surroundingHours = getSurroundingHours(hoursData)

                    Column(
                        modifier = GlanceModifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Main planet section with M3 curves
                        Box(
                            modifier = GlanceModifier
                                .fillMaxWidth()
                                .wrapContentHeight()
                                .background(Color.White)
                                .cornerRadius(20.dp)
                                .padding(14.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = GlanceModifier.fillMaxWidth()
                            ) {
                                // Large planet symbol with M3 style pill shape
                                Box(
                                    modifier = GlanceModifier
                                        .size(56.dp)
                                        .background(hourColor.copy(alpha = 0.12f))
                                        .cornerRadius(16.dp)
                                        .padding(4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = currentHour.symbol,
                                        style = TextStyle(
                                            color = ColorProvider(hourColor),
                                            fontSize = 28.sp
                                        )
                                    )
                                }

                                Spacer(GlanceModifier.width(14.dp))

                                Column(
                                    modifier = GlanceModifier.defaultWeight()
                                ) {
                                    Text(
                                        text = currentHour.planet,
                                        style = TextStyle(
                                            color = ColorProvider(Color(0xFF1E293B)),
                                            fontSize = 22.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                    Spacer(GlanceModifier.height(2.dp))
                                    Text(
                                        text = currentHour.timeRange,
                                        style = TextStyle(
                                            color = ColorProvider(Color(0xFF64748B)),
                                            fontSize = 14.sp
                                        )
                                    )
                                }

                                // Countdown pill with M3 style
                                Box(
                                    modifier = GlanceModifier
                                        .background(hourColor.copy(alpha = 0.12f))
                                        .cornerRadius(12.dp)
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = timeRemaining,
                                        style = TextStyle(
                                            color = ColorProvider(hourColor),
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }

                                Spacer(GlanceModifier.width(8.dp))

                                // Refresh button
                                Box(
                                    modifier = GlanceModifier
                                        .size(36.dp)
                                        .background(Color(0xFFF1F5F9))
                                        .cornerRadius(10.dp)
                                        .clickable(
                                            onClick = actionRunCallback<RefreshWidgetAction>()
                                        )
                                        .padding(4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "↻",
                                        style = TextStyle(
                                            color = ColorProvider(Color(0xFF64748B)),
                                            fontSize = 18.sp
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(GlanceModifier.height(10.dp))

                        // Planet timeline - surrounding planets in smaller fashion
                        if (surroundingHours.isNotEmpty()) {
                            PlanetTimeline(
                                hours = surroundingHours,
                                currentHourIndex = surroundingHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0)
                            )
                        }

                        Spacer(GlanceModifier.height(10.dp))

                        // Day ruler badge with M3 chip style
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = GlanceModifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(Color(0xFF4F46E5).copy(alpha = 0.10f))
                                    .cornerRadius(10.dp)
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "${hoursData.dayRuler} rules ${hoursData.date.format(DateTimeFormatter.ofPattern("EEE, MMM d"))}",
                                    style = TextStyle(
                                        color = ColorProvider(Color(0xFF4F46E5)),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun PlanetTimeline(
        hours: List<PlanetaryHour>,
        currentHourIndex: Int
    ) {
        Box(
            modifier = GlanceModifier
                .fillMaxWidth()
                .wrapContentHeight()
                .background(Color.White)
                .cornerRadius(16.dp)
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = GlanceModifier.fillMaxWidth()
            ) {
                hours.forEachIndexed { index, hour ->
                    val isCurrent = index == currentHourIndex
                    val hourColor = parseColor(hour.color)

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = GlanceModifier.defaultWeight()
                    ) {
                        // Planet symbol
                        Box(
                            modifier = GlanceModifier
                                .size(if (isCurrent) 36.dp else 28.dp)
                                .background(
                                    if (isCurrent) hourColor.copy(alpha = 0.15f)
                                    else Color(0xFFF1F5F9)
                                )
                                .cornerRadius(if (isCurrent) 10.dp else 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = hour.symbol,
                                style = TextStyle(
                                    color = ColorProvider(
                                        if (isCurrent) hourColor else Color(0xFF94A3B8)
                                    ),
                                    fontSize = if (isCurrent) 18.sp else 14.sp
                                )
                            )
                        }

                        Spacer(GlanceModifier.height(4.dp))

                        // Time label
                        Text(
                            text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
                            style = TextStyle(
                                color = ColorProvider(
                                    if (isCurrent) Color(0xFF1E293B) else Color(0xFF94A3B8)
                                ),
                                fontSize = 11.sp,
                                fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
                            )
                        )

                        // Current indicator dot
                        if (isCurrent) {
                            Spacer(GlanceModifier.height(3.dp))
                            Box(
                                modifier = GlanceModifier
                                    .size(5.dp)
                                    .background(hourColor)
                                    .cornerRadius(3.dp)
                            ) { }
                        }
                    }

                    // Connector line between planets (except after last)
                    if (index < hours.size - 1) {
                        Box(
                            modifier = GlanceModifier
                                .width(1.dp)
                                .height(20.dp)
                                .background(Color(0xFFE2E8F0))
                        ) { }
                    }
                }
            }
        }
    }

    /**
     * Get surrounding hours for timeline display (previous, current, and next 2 hours)
     */
    private fun getSurroundingHours(hoursData: PlanetaryHoursData): List<PlanetaryHour> {
        val currentHour = hoursData.currentHour ?: return emptyList()
        val allHours = hoursData.hours
        val currentIndex = allHours.indexOfFirst { it.hour == currentHour.hour }

        if (currentIndex == -1) return emptyList()

        // Get previous hour, current, and next 2 hours (4 total for balanced look)
        val startIndex = (currentIndex - 1).coerceAtLeast(0)
        val endIndex = (currentIndex + 2).coerceAtMost(allHours.size - 1)

        return allHours.subList(startIndex, endIndex + 1)
    }

    private fun parseColor(colorString: String): Color {
        return try {
            Color(android.graphics.Color.parseColor(colorString))
        } catch (_: Exception) {
            Color.Gray
        }
    }

    // Placeholder methods - in a full implementation, these would read from DataStore
    private fun getStoredLatitude(context: Context): Double = 14.5995 // Manila default
    private fun getStoredLongitude(context: Context): Double = 120.9842
    private fun getStoredLocationName(context: Context): String = "Current Location"
}

/**
 * Action callback for manual widget refresh.
 */
class RefreshWidgetAction : androidx.glance.appwidget.action.ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: androidx.glance.GlanceId,
        parameters: ActionParameters
    ) {
        // Trigger immediate widget refresh
        PlanetaryHoursWidgetUpdateWorker.refreshNow(context)
    }
}
