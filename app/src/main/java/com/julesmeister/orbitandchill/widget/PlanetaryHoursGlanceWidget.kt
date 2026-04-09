package com.julesmeister.orbitandchill.widget

import android.content.Context
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.provideContent
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import java.time.LocalDate
import java.time.ZoneId

/**
 * Glance widget implementation for Planetary Hours.
 * Displays current hour, countdown, timeline, and next hour preview.
 */
class PlanetaryHoursGlanceWidget : GlanceAppWidget() {

    // Size buckets matching actual cell grid (1 cell ≈ 55-70dp)
    // 3 layers = ~165dp, 4 layers = ~220dp, 5 layers = ~275dp
    override val sizeMode = SizeMode.Responsive(
        setOf(
            DpSize(120.dp, 110.dp),    // 2x2 cells - Compact
            DpSize(240.dp, 110.dp),    // 4x2 cells - Wide short
            DpSize(240.dp, 165.dp),    // 4x3 cells - Wide medium (3 layers)
            DpSize(240.dp, 220.dp),    // 4x4 cells - Wide tall (4 layers)
            DpSize(320.dp, 220.dp)     // 5x4 cells - Extra wide
        )
    )

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val latitude = getStoredLatitude(context)
        val longitude = getStoredLongitude(context)
        val locationName = getStoredLocationName(context)
        val timezone = ZoneId.systemDefault()

        val hoursData: PlanetaryHoursData? = try {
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

    // Placeholder methods - in a full implementation, these would read from DataStore
    private fun getStoredLatitude(context: Context): Double = 14.5995 // Manila default
    private fun getStoredLongitude(context: Context): Double = 120.9842
    private fun getStoredLocationName(context: Context): String = "Current Location"
}
