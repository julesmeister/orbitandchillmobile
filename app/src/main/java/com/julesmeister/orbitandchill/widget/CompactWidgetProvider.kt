package com.julesmeister.orbitandchill.widget

import android.content.Context
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.provideContent
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import java.time.LocalDate
import java.time.ZoneId

/**
 * Fixed 2x2 widget for Samsung One UI and other launchers.
 * Size: 120dp x 110dp (2 columns x 2 rows)
 */
class CompactWidgetProvider : GlanceAppWidget() {

    // Fixed size - no resize support
    override val sizeMode = SizeMode.Single

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val latitude = getStoredLatitude(context)
        val longitude = getStoredLongitude(context)
        val timezone = ZoneId.systemDefault()

        val locationName = getStoredLocationName(context)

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

    private fun getStoredLatitude(context: Context): Double = 14.5995
    private fun getStoredLongitude(context: Context): Double = 120.9842
    private fun getStoredLocationName(context: Context): String = "Current Location"
}

/**
 * Receiver for CompactWidgetProvider (2x2)
 */
class CompactWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CompactWidgetProvider()
}
