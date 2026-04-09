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
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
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
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.MainActivity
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
                .background(Color(0xFFF1F5F9)) // OrbitSurfaceBg
                .clickable {
                    // Open the app when widget is clicked
                    val intent = Intent(context, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                        putExtra("navigate_to", "planetary_hours")
                    }
                    context.startActivity(intent)
                }
                .padding(16.dp)
        ) {
            if (hoursData == null) {
                // Loading or error state
                Text(
                    text = "Tap to load planetary hours",
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF64748B)),
                        fontSize = 14.sp
                    ),
                    modifier = GlanceModifier.fillMaxWidth()
                )
            } else {
                val currentHour = hoursData.currentHour
                val nextHour = hoursData.nextHour

                if (currentHour != null) {
                    val hourColor = parseColor(currentHour.color)
                    val timeRemaining = PlanetaryHoursService.getTimeUntilNextHour(
                        currentHour,
                        LocalDateTime.now()
                    )

                    Column(
                        modifier = GlanceModifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Header with planet symbol and name
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = GlanceModifier.fillMaxWidth()
                        ) {
                            // Planet symbol box (using padding for rounded appearance)
                            Box(
                                modifier = GlanceModifier
                                    .size(44.dp)
                                    .background(hourColor.copy(alpha = 0.15f))
                                    .padding(4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = currentHour.symbol,
                                    style = TextStyle(
                                        color = ColorProvider(hourColor),
                                        fontSize = 22.sp
                                    )
                                )
                            }

                            Spacer(GlanceModifier.width(12.dp))

                            Column {
                                Text(
                                    text = currentHour.planet,
                                    style = TextStyle(
                                        color = ColorProvider(Color(0xFF1E293B)),
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Text(
                                    text = currentHour.timeRange,
                                    style = TextStyle(
                                        color = ColorProvider(Color(0xFF64748B)),
                                        fontSize = 12.sp
                                    )
                                )
                            }

                            // Countdown pill on the right
                            Box(
                                modifier = GlanceModifier
                                    .background(hourColor.copy(alpha = 0.12f))
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = timeRemaining,
                                    style = TextStyle(
                                        color = ColorProvider(hourColor),
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Spacer(GlanceModifier.height(10.dp))

                        // Next hour preview
                        if (nextHour != null) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = GlanceModifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Next: ",
                                    style = TextStyle(
                                        color = ColorProvider(Color(0xFF64748B)),
                                        fontSize = 12.sp
                                    )
                                )
                                Text(
                                    text = "${nextHour.symbol} ${nextHour.planet}",
                                    style = TextStyle(
                                        color = ColorProvider(Color(0xFF1E293B)),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                                Text(
                                    text = " at ${nextHour.startTime.format(DateTimeFormatter.ofPattern("HH:mm"))}",
                                    style = TextStyle(
                                        color = ColorProvider(Color(0xFF64748B)),
                                        fontSize = 12.sp
                                    )
                                )
                            }
                        }

                        Spacer(GlanceModifier.height(8.dp))

                        // Day ruler badge
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = GlanceModifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(Color(0xFF4338CA).copy(alpha = 0.10f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${hoursData.dayRuler} · ${hoursData.date.format(DateTimeFormatter.ofPattern("EEE, MMM d"))}",
                                    style = TextStyle(
                                        color = ColorProvider(Color(0xFF4338CA)),
                                        fontSize = 11.sp,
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
