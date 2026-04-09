package com.julesmeister.orbitandchill.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver

/**
 * Receiver for the Planetary Hours home screen widget.
 * Uses Glance for modern Compose-based widget rendering.
 * Optimized to use AlarmManager for exact, battery-efficient updates.
 */
class PlanetaryHoursWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = PlanetaryHoursGlanceWidget()

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        // Update immediately and schedule next update
        PlanetaryHoursWidgetScheduler.scheduleNextUpdate(context)
    }

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        // Start smart updates when the first widget is added
        // Uses AlarmManager for exact hour-change updates (battery efficient)
        PlanetaryHoursWidgetScheduler.scheduleNextUpdate(context)
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        // Cancel all scheduled updates when the last widget is removed
        PlanetaryHoursWidgetScheduler.cancelUpdates(context)
    }
}
