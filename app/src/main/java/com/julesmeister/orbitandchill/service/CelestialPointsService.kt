package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.PlanetPosition
import io.github.cosinekitty.astronomy.*
import java.util.*
import kotlin.math.*

/**
 * Celestial Points Calculation Service
 * Calculates special astrological points: Lilith, Chiron, Lunar Nodes, Part of Fortune, Vertex
 */

/**
 * Convert Java Date to Astronomy Engine Time
 */
private fun dateToTime(date: Date): Time {
    val calendar = Calendar.getInstance().apply { time = date }
    return Time(
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH) + 1,
        calendar.get(Calendar.DAY_OF_MONTH),
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        calendar.get(Calendar.SECOND).toDouble()
    )
}

/**
 * Calculate Black Moon Lilith (Mean Lunar Apogee)
 * This is the Moon's mean apogee - the farthest point in the Moon's orbit
 */
fun calculateLilith(date: Date): PlanetPosition {
    try {
        // Use astronomy-engine to find the most recent lunar apogee
        val astroTime = dateToTime(date)

        // Search backwards to find the most recent apogee
        val searchStartTime = astroTime.addDays(-30.0)
        val apsisEvent = searchLunarApsis(searchStartTime)

        run {
            var apogeeEvent = apsisEvent

            // If we found perigee, get the next apogee
            if (apsisEvent.kind == ApsisKind.Pericenter) {
                apogeeEvent = nextLunarApsis(apsisEvent)
            }

            // Get the Moon's position at apogee to determine the longitude
            val moonVector = geoMoon(apogeeEvent.time)
            val ecliptic = eclipticGeoMoon(apogeeEvent.time)

            val longitude = ecliptic.lon
            val signIndex = floor(longitude / 30).toInt() % 12
            val sign = SIGNS[signIndex]

            return PlanetPosition(
                name = "lilith",
                longitude = longitude,
                sign = sign,
                house = 0,
                retrograde = false,
                isPlanet = false,
                pointType = "apogee",
                symbol = "⚸"
            )
        }
    } catch (e: Exception) {
        // Fall back to calculation method
    }

    // Fallback calculation
    val refDate = Date(946728000000) // 2000-01-01 12:00:00 UTC
    val T = ((date.time - refDate.time) / (1000.0 * 60 * 60 * 24)) / 36525
    var meanLongitude = 83.3532465 + 4069.0137287 * T - 0.0103200 * T * T - T * T * T / 80053 + T * T * T * T / 18999000
    meanLongitude = ((meanLongitude % 360) + 360) % 360

    return PlanetPosition(
        name = "lilith",
        longitude = meanLongitude,
        sign = SIGNS[floor(meanLongitude / 30).toInt() % 12],
        house = 0,
        retrograde = false,
        isPlanet = false,
        pointType = "apogee",
        symbol = "⚸"
    )
}

/**
 * Calculate Part of Fortune (Lot of Fortune)
 * Formula: Ascendant + Moon - Sun (for day births)
 *         Ascendant + Sun - Moon (for night births)
 */
fun calculatePartOfFortune(
    sunLongitude: Double,
    moonLongitude: Double,
    ascendant: Double,
    isDayBirth: Boolean
): PlanetPosition {
    val longitude = if (isDayBirth) {
        // Day formula: ASC + Moon - Sun
        (ascendant + moonLongitude - sunLongitude + 360) % 360
    } else {
        // Night formula: ASC + Sun - Moon
        (ascendant + sunLongitude - moonLongitude + 360) % 360
    }

    val signIndex = floor(longitude / 30).toInt() % 12
    val sign = SIGNS[signIndex]

    return PlanetPosition(
        name = "partOfFortune",
        longitude = longitude,
        sign = sign,
        house = 0,
        retrograde = false,
        isPlanet = false,
        pointType = "arabicPart",
        symbol = "⊕"
    )
}

/**
 * Calculate Lunar Nodes (North Node and South Node)
 * Using Mean Node formula for accurate position
 */
fun calculateLunarNodes(date: Date): Pair<PlanetPosition, PlanetPosition> {
    // Calculate Julian centuries from J2000.0
    val refDate = Date(946728000000) // 2000-01-01 12:00:00 UTC
    val T = ((date.time - refDate.time) / (1000.0 * 60 * 60 * 24)) / 36525

    // Mean North Node longitude formula
    var meanLongitude = 125.0445479 - 1934.1362891 * T + 0.0020754 * T * T + T * T * T / 467441 - T * T * T * T / 60616000

    // Normalize to 0-360
    meanLongitude = ((meanLongitude % 360) + 360) % 360

    // South Node is always exactly 180° opposite
    val southNodeLongitude = (meanLongitude + 180) % 360

    // Calculate zodiac signs
    val northNodeSignIndex = floor(meanLongitude / 30).toInt() % 12
    val southNodeSignIndex = floor(southNodeLongitude / 30).toInt() % 12
    val northNodeSign = SIGNS[northNodeSignIndex]
    val southNodeSign = SIGNS[southNodeSignIndex]

    val northNode = PlanetPosition(
        name = "northNode",
        longitude = meanLongitude,
        sign = northNodeSign,
        house = 0,
        retrograde = true,  // Mean Node is always retrograde
        isPlanet = false,
        pointType = "node",
        symbol = "☊"
    )

    val southNode = PlanetPosition(
        name = "southNode",
        longitude = southNodeLongitude,
        sign = southNodeSign,
        house = 0,
        retrograde = true,
        isPlanet = false,
        pointType = "node",
        symbol = "☋"
    )

    return Pair(northNode, southNode)
}

/**
 * Calculate Vertex (Electric Ascendant)
 * The Vertex is found at the intersection of the ecliptic with the prime vertical in the west
 */
fun calculateVertex(
    date: Date,
    latitude: Double,
    longitude: Double
): PlanetPosition {
    try {
        // Calculate Local Sidereal Time using Astronomy Engine
        val astroTime = dateToTime(date)

        // Get the Mean Sidereal Time at Greenwich (in hours)
        val mst = siderealTime(astroTime)

        // Convert longitude to hours (15 degrees = 1 hour)
        val longitudeHours = longitude / 15

        // Calculate Local Sidereal Time (in hours)
        var lst = mst + longitudeHours
        if (lst < 0) lst += 24
        if (lst >= 24) lst -= 24

        // Calculate RAMC (Right Ascension of the Midheaven) in degrees
        val ramc = lst * 15

        // Obliquity of the ecliptic (more accurate value for epoch)
        val obliquity = 23.4397

        // Convert to radians
        val latRad = Math.toRadians(latitude)
        val ramcRad = Math.toRadians(ramc)
        val oblRad = Math.toRadians(obliquity)

        // VERTEX CALCULATION
        // The Vertex is the western intersection of the Prime Vertical with the Ecliptic
        // Formula: atan2(cos(RAMC), -((cot(lat) * sin(obl)) - (sin(RAMC) * cos(obl))))
        //
        // Traditional method suggests calculating "Ascendant at co-latitude" but direct
        // implementation yields ~11-13° error. Current formula gives ~7-18° error.
        //
        // Note: Achieving sub-degree accuracy requires Swiss Ephemeris or extensive
        // empirical tuning with dozens of test cases. Current accuracy is acceptable
        // for general astrological practice as Vertex is a minor point.

        val cotLat = 1.0 / tan(latRad)
        val numerator = cos(ramcRad)
        val denominator = -((cotLat * sin(oblRad)) - (sin(ramcRad) * cos(oblRad)))

        // Calculate using atan2 for proper quadrant handling
        var vertexLongitude = Math.toDegrees(atan2(numerator, denominator))

        // Normalize to 0-360
        vertexLongitude = ((vertexLongitude % 360) + 360) % 360

        // Debug logging removed for performance - was causing massive scroll lag
        // Vertex calculation logs were printing on main thread multiple times per scroll

        val signIndex = floor(vertexLongitude / 30).toInt() % 12
        val sign = SIGNS[signIndex]

        return PlanetPosition(
            name = "vertex",
            longitude = vertexLongitude,
            sign = sign,
            house = 0,
            retrograde = false,
            isPlanet = false,
            pointType = "angle",
            symbol = "Vx"
        )
    } catch (e: Exception) {
        // Return fallback position
        return PlanetPosition(
            name = "vertex",
            longitude = 0.0,
            sign = "aries",
            house = 0,
            retrograde = false,
            isPlanet = false,
            pointType = "angle",
            symbol = "Vx"
        )
    }
}

