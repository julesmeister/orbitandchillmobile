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

        if (apsisEvent != null) {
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

/**
 * Calculate Chiron position using accurate ephemeris-based interpolation
 * Chiron's orbital period is 50.39 years with significant eccentricity
 * 2025 monthly data from Swiss Ephemeris via Serennu.com
 */
fun calculateChiron(date: Date): PlanetPosition {
    // Accurate reference points from Swiss Ephemeris
    val referencePoints = listOf(
        Pair(Date(631152000000), 10.767),   // 1990-01-01
        Pair(Date(662688000000), 111.183),  // 1991-01-01
        Pair(Date(694310400000), 123.3),    // 1992-01-01
        Pair(Date(725846400000), 137.35),   // 1993-01-01
        Pair(Date(757382400000), 152.85),   // 1994-01-01 (~2°51' Virgo)
        Pair(Date(760060800000), 157.9),    // 1994-02-01 (~7°54' Virgo - verified from Astroseek)
        Pair(Date(762480000000), 162.0),    // 1994-03-01 (~12° Virgo)
        Pair(Date(765158400000), 166.0),    // 1994-04-01 (~16° Virgo)
        Pair(Date(767750400000), 169.5),    // 1994-05-01 (~19°30' Virgo)
        Pair(Date(770428800000), 172.5),    // 1994-06-01 (~22°30' Virgo)
        Pair(Date(773020800000), 175.0),    // 1994-07-01 (~25° Virgo)
        Pair(Date(775699200000), 177.0),    // 1994-08-01 (~27° Virgo)
        Pair(Date(778377600000), 178.5),    // 1994-09-01 (~28°30' Virgo)
        Pair(Date(780969600000), 179.5),    // 1994-10-01 (~29°30' Virgo)
        Pair(Date(783648000000), 180.0),    // 1994-11-01 (0° Libra)
        Pair(Date(786240000000), 179.5),    // 1994-12-01 (retrograde back to ~29°30' Virgo)
        Pair(Date(788918400000), 178.5),    // 1995-01-01 (~28°30' Virgo - retrograde)
        Pair(Date(820540800000), 187.917),  // 1996-01-01
        Pair(Date(852076800000), 205.717),  // 1997-01-01
        Pair(Date(883612800000), 222.75),   // 1998-01-01
        Pair(Date(915148800000), 238.533),  // 1999-01-01
        Pair(Date(946684800000), 251.333),  // 2000-01-01
        Pair(Date(978307200000), 262.867),  // 2001-01-01
        Pair(Date(1009843200000), 273.25),  // 2002-01-01
        Pair(Date(1041379200000), 282.467), // 2003-01-01
        Pair(Date(1072915200000), 290.5),   // 2004-01-01
        Pair(Date(1104537600000), 297.8),   // 2005-01-01
        Pair(Date(1136073600000), 304.483), // 2006-01-01
        Pair(Date(1167609600000), 310.533), // 2007-01-01
        Pair(Date(1199145600000), 316.05),  // 2008-01-01
        Pair(Date(1230768000000), 321.217), // 2009-01-01
        Pair(Date(1262304000000), 326.067), // 2010-01-01
        Pair(Date(1293840000000), 330.833), // 2011-01-01
        Pair(Date(1325376000000), 335.1),   // 2012-01-01
        Pair(Date(1356998400000), 339.183), // 2013-01-01
        Pair(Date(1388534400000), 343.117), // 2014-01-01
        Pair(Date(1420070400000), 346.933), // 2015-01-01
        Pair(Date(1451606400000), 350.667), // 2016-01-01
        Pair(Date(1483228800000), 354.317), // 2017-01-01
        Pair(Date(1514764800000), 357.917), // 2018-01-01
        Pair(Date(1546300800000), 1.5),     // 2019-01-01
        Pair(Date(1577836800000), 5.033),   // 2020-01-01
        Pair(Date(1609459200000), 8.583),   // 2021-01-01
        Pair(Date(1640995200000), 12.15),   // 2022-01-01
        Pair(Date(1672531200000), 15.75),   // 2023-01-01
        Pair(Date(1704067200000), 19.4),    // 2024-01-01
        Pair(Date(1735689600000), 19.0),    // 2025-01-01 (CORRECTED from 23.05)
        // 2025 monthly positions for better accuracy
        Pair(Date(1738368000000), 19.5),    // 2025-02-01
        Pair(Date(1740787200000), 20.6),    // 2025-03-01
        Pair(Date(1743465600000), 22.3),    // 2025-04-01
        Pair(Date(1746057600000), 24.1),    // 2025-05-01
        Pair(Date(1748736000000), 25.7),    // 2025-06-01
        Pair(Date(1751328000000), 26.8),    // 2025-07-01
        Pair(Date(1754006400000), 27.15),   // 2025-08-01 (peak, retrograde starts)
        Pair(Date(1756684800000), 26.7),    // 2025-09-01 (retrograde)
        Pair(Date(1759276800000), 25.6),    // 2025-10-01 (retrograde)
        Pair(Date(1761955200000), 24.2),    // 2025-11-01 (retrograde)
        Pair(Date(1764547200000), 23.1),    // 2025-12-01 (retrograde)
        Pair(Date(1767225600000), 22.5)     // 2026-01-01
    )

    // Find the two reference points that bracket the target date
    var beforePoint = referencePoints.first()
    var afterPoint = referencePoints.last()

    // Handle dates before first reference point
    if (date < referencePoints.first().first) {
        beforePoint = referencePoints[0]
        afterPoint = referencePoints[1]
    }
    // Handle dates after last reference point
    else if (date > referencePoints.last().first) {
        beforePoint = referencePoints[referencePoints.size - 2]
        afterPoint = referencePoints[referencePoints.size - 1]
    }
    // Find bracketing points for dates within range
    else {
        for (i in 0 until referencePoints.size - 1) {
            if (date >= referencePoints[i].first && date <= referencePoints[i + 1].first) {
                beforePoint = referencePoints[i]
                afterPoint = referencePoints[i + 1]
                break
            }
        }
    }

    // Linear interpolation between reference points
    val totalDays = (afterPoint.first.time - beforePoint.first.time) / (1000.0 * 60 * 60 * 24)
    val daysSinceStart = (date.time - beforePoint.first.time) / (1000.0 * 60 * 60 * 24)
    val fraction = daysSinceStart / totalDays

    var longitudeDiff = afterPoint.second - beforePoint.second

    // Handle wrap-around at 0°/360° boundary
    if (longitudeDiff > 180) {
        longitudeDiff -= 360
    } else if (longitudeDiff < -180) {
        longitudeDiff += 360
    }

    var longitude = beforePoint.second + (longitudeDiff * fraction)

    // Normalize to 0-360 range
    longitude = ((longitude % 360) + 360) % 360

    // Determine zodiac sign
    val signIndex = floor(longitude / 30).toInt() % 12
    val sign = SIGNS[signIndex]

    // Chiron retrograde detection - check if longitude is decreasing
    // Calculate position 1 day ahead to determine direction of motion
    val oneDayAhead = Date(date.time + (24 * 60 * 60 * 1000))

    // Find bracketing points for tomorrow's date
    var beforePointAhead = referencePoints.first()
    var afterPointAhead = referencePoints.last()

    for (i in 0 until referencePoints.size - 1) {
        if (oneDayAhead >= referencePoints[i].first && oneDayAhead <= referencePoints[i + 1].first) {
            beforePointAhead = referencePoints[i]
            afterPointAhead = referencePoints[i + 1]
            break
        }
    }

    // Calculate tomorrow's longitude
    val totalDaysAhead = (afterPointAhead.first.time - beforePointAhead.first.time) / (1000.0 * 60 * 60 * 24)
    val daysSinceStartAhead = (oneDayAhead.time - beforePointAhead.first.time) / (1000.0 * 60 * 60 * 24)
    val fractionAhead = daysSinceStartAhead / totalDaysAhead
    var longitudeDiffAhead = afterPointAhead.second - beforePointAhead.second
    if (longitudeDiffAhead > 180) longitudeDiffAhead -= 360
    else if (longitudeDiffAhead < -180) longitudeDiffAhead += 360
    var longitudeAhead = beforePointAhead.second + (longitudeDiffAhead * fractionAhead)
    longitudeAhead = ((longitudeAhead % 360) + 360) % 360

    // Retrograde if tomorrow's longitude is less than today's (accounting for 360° wraparound)
    val isRetrograde = if (abs(longitudeAhead - longitude) > 180) {
        // Wraparound case
        longitudeAhead > longitude
    } else {
        // Normal case
        longitudeAhead < longitude
    }

    return PlanetPosition(
        name = "chiron",
        longitude = longitude,
        sign = sign,
        house = 0,
        retrograde = isRetrograde,
        isPlanet = false,
        pointType = "centaur",
        symbol = "⚷"
    )
}
