package com.julesmeister.orbitandchill.ui.components.transit

import java.time.Duration
import java.time.LocalDateTime
import kotlin.math.abs

/**
 * Formats a relative time string (e.g., "2 days ago", "in 5 hours")
 */
internal fun formatRelativeTime(dateTime: LocalDateTime): String {
    val now = LocalDateTime.now()
    val duration = Duration.between(now, dateTime)
    val seconds = duration.seconds
    val isPast = seconds < 0
    val absSeconds = abs(seconds)

    val prefix = if (isPast) "" else "in "
    val suffix = if (isPast) " ago" else ""

    return when {
        absSeconds < 60 -> "now"
        absSeconds < 3600 -> {
            val minutes = absSeconds / 60
            "$prefix${minutes}m$suffix"
        }
        absSeconds < 86400 -> {
            val hours = absSeconds / 3600
            "$prefix${hours}h$suffix"
        }
        absSeconds < 2592000 -> { // 30 days
            val days = absSeconds / 86400
            "$prefix${days}d$suffix"
        }
        absSeconds < 31536000 -> { // 365 days
            val months = absSeconds / 2592000
            "$prefix${months}mo$suffix"
        }
        else -> {
            val years = absSeconds / 31536000
            "$prefix${years}y$suffix"
        }
    }
}

/**
 * Calculates the closest birthday to the target date
 * Returns a LocalDateTime with the birth time on the closest birthday year
 */
internal fun getClosestBirthday(
    birthDateTime: LocalDateTime,
    targetDateTime: LocalDateTime
): LocalDateTime {
    val targetYear = targetDateTime.year

    // Candidate birthdays: same year, previous year, next year
    val sameBirthday = birthDateTime.withYear(targetYear)
    val previousBirthday = birthDateTime.withYear(targetYear - 1)
    val nextBirthday = birthDateTime.withYear(targetYear + 1)

    // Find the closest one
    return listOf(previousBirthday, sameBirthday, nextBirthday)
        .minByOrNull { candidate ->
            abs(Duration.between(targetDateTime, candidate).toDays())
        } ?: sameBirthday
}
