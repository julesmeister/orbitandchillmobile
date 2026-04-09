package com.julesmeister.orbitandchill.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import kotlinx.coroutines.runBlocking
import java.util.concurrent.TimeUnit

/**
 * Worker that updates all Planetary Hours widgets periodically.
 * Updates every 5 minutes automatically, with manual refresh available.
 */
class PlanetaryHoursWidgetUpdateWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {
        return try {
            runBlocking {
                val manager = GlanceAppWidgetManager(applicationContext)
                val widget = PlanetaryHoursGlanceWidget()

                // Update all widget instances
                manager.getGlanceIds(widget.javaClass).forEach { glanceId ->
                    widget.update(applicationContext, glanceId)
                }
            }
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }

    companion object {
        private const val WORK_NAME = "planetary_hours_widget_update"
        private const val ONE_TIME_WORK_NAME = "planetary_hours_widget_update_one_time"

        /**
         * Enqueue periodic updates every 5 minutes for battery efficiency.
         */
        fun enqueuePeriodic(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiresBatteryNotLow(false)
                .build()

            val workRequest = PeriodicWorkRequestBuilder<PlanetaryHoursWidgetUpdateWorker>(
                5, TimeUnit.MINUTES,  // Update every 5 minutes
                1, TimeUnit.MINUTES   // Flex interval
            )
                .setConstraints(constraints)
                .addTag(WORK_NAME)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                workRequest
            )
        }

        /**
         * Trigger immediate widget refresh with 1-second debounce.
         */
        fun refreshNow(context: Context) {
            val workRequest = OneTimeWorkRequestBuilder<PlanetaryHoursWidgetUpdateWorker>()
                .addTag("manual_refresh")
                .build()

            WorkManager.getInstance(context).enqueueUniqueWork(
                "manual_refresh_work",
                ExistingWorkPolicy.KEEP,  // Don't queue multiple manual refreshes
                workRequest
            )
        }

        /**
         * Enqueue a one-time immediate update.
         */
        fun enqueueOneTime(context: Context) {
            val workRequest = OneTimeWorkRequestBuilder<PlanetaryHoursWidgetUpdateWorker>()
                .addTag(ONE_TIME_WORK_NAME)
                .build()

            WorkManager.getInstance(context).enqueueUniqueWork(
                ONE_TIME_WORK_NAME,
                ExistingWorkPolicy.REPLACE,
                workRequest
            )
        }

        /**
         * Cancel all widget update work.
         */
        fun cancel(context: Context) {
            WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
            WorkManager.getInstance(context).cancelUniqueWork(ONE_TIME_WORK_NAME)
        }
    }
}
