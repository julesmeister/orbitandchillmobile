package com.julesmeister.orbitandchill.service

import io.github.cosinekitty.astronomy.*
import java.time.*
import java.time.format.DateTimeFormatter

/**
 * Data class representing a single planetary hour
 */
data class PlanetaryHour(
    val hour: Int,              // 1-24
    val planet: String,         // Planet name
    val symbol: String,         // Unicode symbol
    val color: String,          // Hex color
    val influence: String,      // Key influence description
    val timeRange: String,      // Formatted time range
    val isCurrent: Boolean,     // Is this the current hour?
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val isDayHour: Boolean      // true = day hour, false = night hour
)

/**
 * Complete planetary hours data for a day
 */
data class PlanetaryHoursData(
    val hours: List<PlanetaryHour>,
    val sunrise: LocalDateTime,
    val sunset: LocalDateTime,
    val currentHour: PlanetaryHour?,
    val nextHour: PlanetaryHour?,
    val dayRuler: String,
    val locationName: String,
    val latitude: Double,
    val longitude: Double,
    val date: LocalDate
)

/**
 * Cache key for planetary hours calculation
 */
private data class PlanetaryHoursCacheKey(
    val latitude: Double,
    val longitude: Double,
    val date: LocalDate,
    val timezone: ZoneId
)

/**
 * Service for calculating planetary hours using the traditional Chaldean Order system.
 *
 * Planetary hours are based on ancient astrology, where each hour after sunrise
 * is ruled by a planet following the Chaldean order (Saturn, Jupiter, Mars, Sun,
 * Venus, Mercury, Moon). Day and night are each divided into 12 unequal hours.
 */
object PlanetaryHoursService {

    // LRU Cache: max 10 entries, keeps last 10 date/location combinations
    private val cache = object : LinkedHashMap<PlanetaryHoursCacheKey, PlanetaryHoursData>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<PlanetaryHoursCacheKey, PlanetaryHoursData>?): Boolean {
            return size > 10
        }
    }

    // Chaldean order (traditional order by orbital period)
    private val CHALDEAN_ORDER = listOf("Sun", "Venus", "Mercury", "Moon", "Saturn", "Jupiter", "Mars")

    // Day rulers by day of week (0=Sunday, 6=Saturday)
    private val DAY_RULERS = listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn")

    // Planetary data with symbols, colors, and influences
    private data class PlanetData(
        val name: String,
        val symbol: String,
        val color: String,
        val influence: String
    )

    private val PLANETARY_DATA = mapOf(
        "Sun" to PlanetData("Sun", "☉", "#FFD700", "Leadership, success, vitality, authority"),
        "Moon" to PlanetData("Moon", "☽", "#C0C0C0", "Intuition, emotions, dreams, healing"),
        "Mars" to PlanetData("Mars", "♂", "#FF4500", "Action, courage, energy, conflict"),
        "Mercury" to PlanetData("Mercury", "☿", "#00CED1", "Communication, learning, trade, travel"),
        "Jupiter" to PlanetData("Jupiter", "♃", "#FF8C00", "Expansion, wisdom, luck, growth"),
        "Venus" to PlanetData("Venus", "♀", "#FF69B4", "Love, beauty, harmony, pleasure"),
        "Saturn" to PlanetData("Saturn", "♄", "#8B4513", "Structure, discipline, responsibility, time")
    )

    /**
     * Calculate planetary hours for a specific date and location.
     * Results are cached to avoid recalculating same date/location.
     */
    fun calculatePlanetaryHours(
        latitude: Double,
        longitude: Double,
        date: LocalDate = LocalDate.now(),
        timezone: ZoneId = ZoneId.systemDefault(),
        locationName: String = "Current Location"
    ): PlanetaryHoursData {
        // Round coordinates to 4 decimal places for cache key (about 11 meters precision)
        val roundedLat = String.format("%.4f", latitude).toDouble()
        val roundedLon = String.format("%.4f", longitude).toDouble()

        val cacheKey = PlanetaryHoursCacheKey(roundedLat, roundedLon, date, timezone)

        // Return cached result if available (and not today - today's current hour changes)
        val cached = cache[cacheKey]
        if (cached != null && date != LocalDate.now()) {
            return cached.copy(locationName = locationName)
        }

        val observer = Observer(latitude, longitude, 0.0)

        // Check if we're before sunrise - if so, we need yesterday's planetary hours
        // because night hours extend from yesterday's sunset to today's sunrise
        val now = LocalDateTime.now(timezone)
        val preliminarySunrise = calculateSunrise(date, timezone, observer)

        val effectiveDate = if (now < preliminarySunrise) {
            // We're before sunrise, use yesterday's date
            date.minusDays(1)
        } else {
            date
        }

        // Get start of day in local timezone
        val startOfDay = effectiveDate.atStartOfDay(timezone)
        val startOfDayUtc = startOfDay.withZoneSameInstant(ZoneOffset.UTC)

        // Calculate sunrise and sunset
        val startTime = Time(
            startOfDayUtc.year,
            startOfDayUtc.monthValue,
            startOfDayUtc.dayOfMonth,
            0, 0, 0.0
        )

        // Find sunrise
        val sunriseResult = searchRiseSet(Body.Sun, observer, Direction.Rise, startTime, 2.0)
        val sunriseUtc = sunriseResult?.let { timeToLocalDateTime(it, timezone) }
            ?: date.atTime(6, 0) // Fallback

        // Find sunset (search from midday)
        val middayTime = Time(
            startOfDayUtc.year,
            startOfDayUtc.monthValue,
            startOfDayUtc.dayOfMonth,
            12, 0, 0.0
        )
        val sunsetResult = searchRiseSet(Body.Sun, observer, Direction.Set, middayTime, 2.0)
        val sunsetUtc = sunsetResult?.let { timeToLocalDateTime(it, timezone) }
            ?: date.atTime(18, 0) // Fallback

        // Find next day's sunrise for night hours calculation
        val nextDayStart = Time(
            startOfDayUtc.year,
            startOfDayUtc.monthValue,
            startOfDayUtc.dayOfMonth + 1,
            0, 0, 0.0
        )
        val nextSunriseResult = searchRiseSet(Body.Sun, observer, Direction.Rise, nextDayStart, 2.0)
        val nextSunriseUtc = nextSunriseResult?.let { timeToLocalDateTime(it, timezone) }
            ?: date.plusDays(1).atTime(6, 0) // Fallback

        // Calculate day and night hour lengths (in nanoseconds for precision)
        val dayLengthNanos = Duration.between(sunriseUtc, sunsetUtc).toNanos()
        val nightLengthNanos = Duration.between(sunsetUtc, nextSunriseUtc).toNanos()
        val dayHourNanos = dayLengthNanos / 12
        val nightHourNanos = nightLengthNanos / 12

        // Get day ruler (use effectiveDate for the ruler, not the display date)
        // Kotlin DayOfWeek: MONDAY=1, TUESDAY=2, ..., SUNDAY=7 (ISO-8601)
        // We need: Sunday=0, Monday=1, Tuesday=2, ..., Saturday=6 (for DAY_RULERS array)
        val dayOfWeek = if (effectiveDate.dayOfWeek.value == 7) 0 else effectiveDate.dayOfWeek.value
        val dayRuler = DAY_RULERS[dayOfWeek]
        val startIndex = CHALDEAN_ORDER.indexOf(dayRuler)

        val hours = mutableListOf<PlanetaryHour>()

        // Calculate 12 day hours
        for (i in 0 until 12) {
            val planetIndex = (startIndex + i) % 7
            val planet = CHALDEAN_ORDER[planetIndex]
            val planetData = PLANETARY_DATA[planet]!!

            val startTime = sunriseUtc.plusNanos(i * dayHourNanos)
            val endTime = sunriseUtc.plusNanos((i + 1) * dayHourNanos)
            val isCurrent = now >= startTime && now < endTime

            hours.add(
                PlanetaryHour(
                    hour = i + 1,
                    planet = planet,
                    symbol = planetData.symbol,
                    color = planetData.color,
                    influence = planetData.influence,
                    timeRange = formatTimeRange(startTime, endTime),
                    isCurrent = isCurrent,
                    startTime = startTime,
                    endTime = endTime,
                    isDayHour = true
                )
            )
        }

        // Calculate 12 night hours
        for (i in 0 until 12) {
            val planetIndex = (startIndex + 12 + i) % 7
            val planet = CHALDEAN_ORDER[planetIndex]
            val planetData = PLANETARY_DATA[planet]!!

            val startTime = sunsetUtc.plusNanos(i * nightHourNanos)
            val endTime = sunsetUtc.plusNanos((i + 1) * nightHourNanos)
            val isCurrent = now >= startTime && now < endTime

            hours.add(
                PlanetaryHour(
                    hour = i + 13,
                    planet = planet,
                    symbol = planetData.symbol,
                    color = planetData.color,
                    influence = planetData.influence,
                    timeRange = formatTimeRange(startTime, endTime),
                    isCurrent = isCurrent,
                    startTime = startTime,
                    endTime = endTime,
                    isDayHour = false
                )
            )
        }

        val currentHour = hours.firstOrNull { it.isCurrent }
        val nextHour = currentHour?.let { current ->
            hours.getOrNull(hours.indexOf(current) + 1)
        }

        // Create result
        val result = PlanetaryHoursData(
            hours = hours,
            sunrise = sunriseUtc,
            sunset = sunsetUtc,
            currentHour = currentHour,
            nextHour = nextHour,
            dayRuler = dayRuler,
            locationName = locationName,
            latitude = latitude,
            longitude = longitude,
            date = date
        )

        // Cache the result (only for past/future dates, not today)
        if (date != LocalDate.now()) {
            cache[cacheKey] = result
        }

        return result
    }

    /**
     * Clear the calculation cache. Call this when location changes significantly.
     */
    fun clearCache() {
        cache.clear()
    }

    /**
     * Get the planetary ruler for a specific day of week
     */
    fun getDayRuler(date: LocalDate): String {
        // Convert ISO-8601 day of week (Monday=1, Sunday=7) to Sunday=0, Monday=1, etc.
        val dayOfWeek = if (date.dayOfWeek.value == 7) 0 else date.dayOfWeek.value
        return DAY_RULERS[dayOfWeek]
    }

    /**
     * Get time remaining until a specific end time.
     * Simpler version that doesn't require a full PlanetaryHour object.
     */
    fun getTimeUntil(endTime: LocalDateTime, now: LocalDateTime = LocalDateTime.now()): String {
        val duration = Duration.between(now, endTime)
        if (duration.isNegative) return "00:00"

        val hours = duration.toHours()
        val minutes = duration.toMinutes() % 60
        val seconds = duration.seconds % 60

        return if (hours > 0) {
            String.format("%d:%02d:%02d", hours, minutes, seconds)
        } else {
            String.format("%02d:%02d", minutes, seconds)
        }
    }

    /**
     * Get time remaining in current hour as formatted string
     */
    fun getTimeUntilNextHour(currentHour: PlanetaryHour?, now: LocalDateTime = LocalDateTime.now()): String {
        if (currentHour == null) return "--:--"

        val duration = Duration.between(now, currentHour.endTime)
        if (duration.isNegative) return "00:00"

        val hours = duration.toHours()
        val minutes = duration.toMinutes() % 60
        val seconds = duration.seconds % 60

        return if (hours > 0) {
            String.format("%d:%02d:%02d", hours, minutes, seconds)
        } else {
            String.format("%02d:%02d", minutes, seconds)
        }
    }

    // Helper function to calculate sunrise for a given date
    private fun calculateSunrise(date: LocalDate, timezone: ZoneId, observer: Observer): LocalDateTime {
        val startOfDay = date.atStartOfDay(timezone)
        val startOfDayUtc = startOfDay.withZoneSameInstant(ZoneOffset.UTC)
        val startTime = Time(
            startOfDayUtc.year,
            startOfDayUtc.monthValue,
            startOfDayUtc.dayOfMonth,
            0, 0, 0.0
        )
        val sunriseResult = searchRiseSet(Body.Sun, observer, Direction.Rise, startTime, 2.0)
        return sunriseResult?.let { timeToLocalDateTime(it, timezone) }
            ?: date.atTime(6, 0) // Fallback
    }

    // Helper function to convert Astronomy Time to LocalDateTime
    private fun timeToLocalDateTime(time: Time, timezone: ZoneId): LocalDateTime {
        // Convert from UT to Unix timestamp
        // time.ut is in Universal Time (Julian Date - 2451545.0)
        // JD 2440587.5 = Unix epoch (1970-01-01 00:00:00 UTC)
        val instant = java.time.Instant.ofEpochMilli(((time.ut + 2451545.0 - 2440587.5) * 86400000.0).toLong())
        return LocalDateTime.ofInstant(instant, timezone)
    }

    // Format time range
    private fun formatTimeRange(start: LocalDateTime, end: LocalDateTime): String {
        val formatter = DateTimeFormatter.ofPattern("HH:mm")
        return "${start.format(formatter)} - ${end.format(formatter)}"
    }
}
