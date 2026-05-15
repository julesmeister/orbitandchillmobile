package com.julesmeister.orbitandchill.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.LocalContext
import androidx.glance.action.clickable
import androidx.glance.background
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import com.julesmeister.orbitandchill.widget.common.CosmicSurface
import com.julesmeister.orbitandchill.widget.common.EmptyState
import com.julesmeister.orbitandchill.widget.common.ErrorState
import com.julesmeister.orbitandchill.widget.views.WideView
import java.time.LocalDateTime

/**
 * Dedicated content for WideWidget - ALWAYS shows WideView with full timeline
 * Bypasses all size detection - directly renders WideView
 */
@Composable
internal fun WideWidgetContent(hoursData: PlanetaryHoursData?) {
    val context = LocalContext.current

    android.util.Log.d("WideWidget", "Content called, hoursData=${hoursData != null}")

    Box(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(CosmicSurface)
            .clickable {
                val intent = android.content.Intent(context, com.julesmeister.orbitandchill.MainActivity::class.java).apply {
                    flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP
                    putExtra("navigate_to", "planetary_hours")
                }
                context.startActivity(intent)
            }
            .padding(12.dp)
    ) {
        when {
            hoursData == null -> {
                android.util.Log.d("WideWidget", "Showing EmptyState")
                EmptyState(com.julesmeister.orbitandchill.widget.common.WidgetSizeMode.WIDE)
            }
            hoursData.currentHour == null -> {
                android.util.Log.d("WideWidget", "Showing ErrorState")
                ErrorState(com.julesmeister.orbitandchill.widget.common.WidgetSizeMode.WIDE)
            }
            else -> {
                val currentHour = hoursData.currentHour!!
                val hourColor = parseColor(currentHour.color)
                val timeRemaining = PlanetaryHoursService.getTimeUntilNextHour(
                    currentHour,
                    LocalDateTime.now()
                )

                android.util.Log.d("WideWidget", "Showing WideView with ${hoursData.hours.size} hours")
                WideView(currentHour, hourColor, timeRemaining, hoursData)
            }
        }
    }
}
