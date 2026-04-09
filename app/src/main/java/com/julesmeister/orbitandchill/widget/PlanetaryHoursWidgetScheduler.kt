package com.julesmeister.orbitandchill.widget

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.glance.appwidget.GlanceAppWidgetManager
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import kotlinx.coroutines.runBlocking
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

/**
 * Optimized widget scheduler using AlarmManager for exact updates.
 * Only updates when the planetary hour changes, not on a fixed interval.
 * Much more battery efficient than periodic WorkManager.
 */
class PlanetaryHoursWidgetScheduler : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            ACTION_UPDATE_WIDGET -> {
                // Update all widgets
                updateWidgets(context)

                // Schedule next update
                scheduleNextUpdate(context)
            }
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED -> {
                // Reschedule on system events
                scheduleNextUpdate(context)
            }
        }
    }

    companion object {
        private const val ACTION_UPDATE_WIDGET = "com.julesmeister.orbitandchill.UPDATE_PLANETARY_HOURS_WIDGET"
        private const val REQUEST_CODE = 1001

        /**
         * Schedule the next widget update for when the current planetary hour ends.
         * This is much more efficient than periodic updates.
         */
        fun scheduleNextUpdate(context: Context) {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

            // Calculate next planetary hour end time
            val nextUpdateTime = calculateNextHourEndTime(context)

            val intent = Intent(context, PlanetaryHoursWidgetScheduler::class.java).apply {
                action = ACTION_UPDATE_WIDGET
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                REQUEST_CODE,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            // Cancel any existing alarm
            alarmManager.cancel(pendingIntent)

            // Schedule exact alarm for next hour change
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                // Android 12+ requires SCHEDULE_EXACT_ALARM permission check
                if (alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        nextUpdateTime,
                        pendingIntent
                    )
                } else {
                    // Fallback to inexact alarm
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        nextUpdateTime,
                        pendingIntent
                    )
                }
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    nextUpdateTime,
                    pendingIntent
                )
            } else {
                alarmManager.setExact(
                    AlarmManager.RTC_WAKEUP,
                    nextUpdateTime,
                    pendingIntent
                )
            }
        }

        /**
         * Cancel all scheduled updates.
         */
        fun cancelUpdates(context: Context) {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(context, PlanetaryHoursWidgetScheduler::class.java).apply {
                action = ACTION_UPDATE_WIDGET
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                REQUEST_CODE,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            alarmManager.cancel(pendingIntent)
        }

        /**
         * Calculate when the current planetary hour ends (in milliseconds).
         * Uses cached data if available to avoid expensive recalculation.
         */
        private fun calculateNextHourEndTime(context: Context): Long {
            return try {
                // Try to get current hour end time from cached data
                val timezone = ZoneId.systemDefault()
                val now = LocalDateTime.now(timezone)
                val today = LocalDate.now()

                // Use default Manila coordinates - in production these would come from stored prefs
                val hoursData = PlanetaryHoursService.calculatePlanetaryHours(
                    latitude = 14.5995,
                    longitude = 120.9842,
                    date = today,
                    timezone = timezone,
                    locationName = "Current Location"
                )

                val currentHourEnd = hoursData.currentHour?.endTime

                if (currentHourEnd != null && currentHourEnd.isAfter(now)) {
                    // Schedule for end of current hour + 1 second buffer
                    currentHourEnd.atZone(timezone).toInstant().toEpochMilli() + 1000
                } else {
                    // Fallback: schedule 5 minutes from now if we can't determine
                    System.currentTimeMillis() + 5 * 60 * 1000
                }
            } catch (e: Exception) {
                // Fallback to 5 minutes
                System.currentTimeMillis() + 5 * 60 * 1000
            }
        }

        /**
         * Force immediate widget update.
         */
        private fun updateWidgets(context: Context) {
            runBlocking {
                val manager = GlanceAppWidgetManager(context)
                val widget = PlanetaryHoursGlanceWidget()

                manager.getGlanceIds(widget.javaClass).forEach { glanceId ->
                    widget.update(context, glanceId)
                }
            }
        }
    }
}
