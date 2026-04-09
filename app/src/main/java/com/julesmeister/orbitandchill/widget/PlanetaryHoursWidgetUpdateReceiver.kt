package com.julesmeister.orbitandchill.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.GlanceAppWidgetManager
import kotlinx.coroutines.runBlocking

/**
 * Broadcast receiver for system events that should trigger widget updates.
 * Handles: BOOT_COMPLETED, TIME_SET, TIMEZONE_CHANGED
 */
class PlanetaryHoursWidgetUpdateReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED -> {
                // Trigger immediate widget update
                PlanetaryHoursWidgetUpdateWorker.enqueueOneTime(context)

                // Check if any widgets exist and re-enqueue periodic updates
                runBlocking {
                    val manager = GlanceAppWidgetManager(context)
                    val widget = PlanetaryHoursGlanceWidget()

                    if (manager.getGlanceIds(widget.javaClass).isNotEmpty()) {
                        PlanetaryHoursWidgetUpdateWorker.enqueuePeriodic(context)
                    }
                }
            }
        }
    }
}
