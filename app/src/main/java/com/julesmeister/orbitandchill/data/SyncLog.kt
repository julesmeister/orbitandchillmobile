package com.julesmeister.orbitandchill.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

data class SyncLogEntry(
    val id: String,
    val timestamp: Long,
    val type: SyncType,
    val status: SyncStatus,
    val syncedCount: Int = 0,
    val deletedCount: Int = 0,
    val errorMessage: String? = null,
    val durationMs: Long = 0
) {
    fun formattedTime(): String {
        val instant = Instant.ofEpochMilli(timestamp)
        val localTime = instant.atZone(ZoneId.systemDefault())
        return localTime.format(DateTimeFormatter.ofPattern("MMM d, h:mm a"))
    }

    fun formattedDuration(): String {
        if (durationMs < 1000) return "${durationMs}ms"
        val seconds = durationMs / 1000.0
        return "%.1fs".format(seconds)
    }
}

enum class SyncType {
    MANUAL,
    AUTO_PUSH,
    FULL_SYNC
}

object SyncLogManager {
    private const val PREFS_KEY = "sync_log_entries"
    private const val MAX_ENTRIES = 50
    private val gson = Gson()

    fun addLog(context: Context, entry: SyncLogEntry) {
        val entries = getLogs(context).toMutableList()
        entries.add(0, entry)
        if (entries.size > MAX_ENTRIES) {
            entries.removeAt(entries.size - 1)
        }
        saveLogs(context, entries)
    }

    fun getLogs(context: Context): List<SyncLogEntry> {
        val prefs = context.getSharedPreferences("orbit_and_chill_prefs", Context.MODE_PRIVATE)
        val json = prefs.getString(PREFS_KEY, null) ?: return emptyList()
        return try {
            val type = object : TypeToken<List<SyncLogEntry>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun getLastSyncTime(context: Context): Long? {
        val logs = getLogs(context)
        return logs.firstOrNull { it.status == SyncStatus.SUCCESS }?.timestamp
    }

    fun getLastSyncError(context: Context): String? {
        val logs = getLogs(context)
        return logs.firstOrNull { it.status == SyncStatus.FAILED }?.errorMessage
    }

    fun clearLogs(context: Context) {
        val prefs = context.getSharedPreferences("orbit_and_chill_prefs", Context.MODE_PRIVATE)
        prefs.edit().remove(PREFS_KEY).apply()
    }

    private fun saveLogs(context: Context, entries: List<SyncLogEntry>) {
        val prefs = context.getSharedPreferences("orbit_and_chill_prefs", Context.MODE_PRIVATE)
        prefs.edit().putString(PREFS_KEY, gson.toJson(entries)).apply()
    }
}
