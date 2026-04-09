package com.julesmeister.orbitandchill.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback

/**
 * Action callback for manual widget refresh.
 */
class RefreshWidgetAction : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        // Trigger immediate widget refresh
        PlanetaryHoursWidgetUpdateWorker.refreshNow(context)
    }
}
