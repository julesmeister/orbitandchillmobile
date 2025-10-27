package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.*
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import io.github.cosinekitty.astronomy.*
import io.github.cosinekitty.astronomy.Observer
import java.util.*
import kotlin.math.*

/**
 * Astronomical Calculation Service
 * Core planetary position calculations and aspect detection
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
 * Calculate planetary positions using astronomy-engine
 * This provides professional-grade accuracy (±1 arcminute) with MIT license
 */
fun calculatePlanetaryPositions(
    astroTime: Time,
    latitude: Double,
    longitude: Double
): NatalChartData {
    // Validate inputs
    require(latitude in -90.0..90.0) { "Latitude out of range: $latitude. Must be between -90 and 90." }
    require(longitude in -180.0..180.0) { "Longitude out of range: $longitude. Must be between -180 and 180." }

    try {
        // Create Observer for astronomy-engine
        val observer = Observer(latitude, longitude, 0.0)

        // Temporarily convert astroTime to Date for other calculations
        // TODO: Refactor celestial points to use Time directly
        val date = Date(((astroTime.ut + 10957.5) * 86400000).toLong())

        // Calculate planetary positions
        val planets = PLANETS.map { planetName ->
            val body = ASTRONOMY_BODIES[planetName]
                ?: throw IllegalArgumentException("Unknown planet: $planetName")

            // Get ecliptic longitude and equatorial coordinates
            val eclipticLon: Double
            val equatorial = equator(body, astroTime, observer, EquatorEpoch.OfDate, Aberration.Corrected)
            val rightAscension = equatorial.ra
            val declination = equatorial.dec
            val distance: Double

            if (planetName == "sun") {
                // For the Sun, calculate ecliptic longitude
                val geoVec = geoVector(body, astroTime, Aberration.Corrected)
                val eclipticCoords = equatorialToEcliptic(geoVec)
                eclipticLon = eclipticCoords.elon
                distance = 1.0  // 1 AU for Sun
            } else {
                // For planets, use GeoVector and Ecliptic conversion
                val geoVec = geoVector(body, astroTime, Aberration.Corrected)
                val eclipticCoords = equatorialToEcliptic(geoVec)
                eclipticLon = eclipticCoords.elon
                distance = sqrt(geoVec.x * geoVec.x + geoVec.y * geoVec.y + geoVec.z * geoVec.z)
            }

            // Determine retrograde motion
            val dayBefore = dateToTime(Date(date.time - 24 * 60 * 60 * 1000))
            val dayAfter = dateToTime(Date(date.time + 24 * 60 * 60 * 1000))

            val geoVecBefore = geoVector(body, dayBefore, Aberration.Corrected)
            val eclipticBefore = equatorialToEcliptic(geoVecBefore)
            val longitudeBefore = eclipticBefore.elon

            val geoVecAfter = geoVector(body, dayAfter, Aberration.Corrected)
            val eclipticAfter = equatorialToEcliptic(geoVecAfter)
            val longitudeAfter = eclipticAfter.elon

            // Check if retrograde (longitude is decreasing)
            var retrograde = false
            if (planetName != "sun" && planetName != "moon") {
                var motion = longitudeAfter - longitudeBefore
                if (motion > 180) motion -= 360
                if (motion < -180) motion += 360
                retrograde = motion < 0
            }

            // Determine zodiac sign
            val sign = SIGNS[floor(eclipticLon / 30).toInt()]

            PlanetPosition(
                name = planetName,
                longitude = eclipticLon,
                sign = sign,
                house = 0,  // Will be calculated later
                retrograde = retrograde,
                rightAscension = rightAscension,
                declination = declination,
                distance = distance,
                isPlanet = true,
                pointType = "planet"
            )
        }.toMutableList()

        // Calculate houses using Placidus system
        val housesData = calculatePlacidusHouses(astroTime, latitude, longitude)

        // Calculate additional celestial points
        val celestialPoints = mutableListOf<PlanetPosition>()

        // Add Lilith (Black Moon Lilith)
        val lilith = calculateLilith(date).copy(
            house = determineHouse(calculateLilith(date).longitude, housesData.houses)
        )
        celestialPoints.add(lilith)

        // Add Chiron
        // COMMENTED OUT: Chiron calculation removed due to insufficient accuracy
        // The linear interpolation method provides only ±0.5° accuracy and is not
        // feasible to derive from other planetary positions due to chaotic orbit.
        // See docs/CHIRON.md for detailed research and rationale.
        // val chiron = calculateChiron(date).copy(
        //     house = determineHouse(calculateChiron(date).longitude, housesData.houses)
        // )
        // celestialPoints.add(chiron)

        // Calculate Lunar Nodes
        val (northNode, southNode) = calculateLunarNodes(date)
        celestialPoints.add(northNode.copy(
            house = determineHouse(northNode.longitude, housesData.houses)
        ))
        celestialPoints.add(southNode.copy(
            house = determineHouse(southNode.longitude, housesData.houses)
        ))

        // Calculate Part of Fortune
        val sun = planets.find { it.name == "sun" }
        val moon = planets.find { it.name == "moon" }
        if (sun != null && moon != null) {
            // Determine if it's a day birth (sun above horizon)
            // Houses 7, 8, 9, 10, 11, 12 are ABOVE the horizon (daytime)
            // Houses 1, 2, 3, 4, 5, 6 are BELOW the horizon (nighttime)
            val sunHouse = determineHouse(sun.longitude, housesData.houses)
            val isDayBirth = sunHouse >= 7

            val partOfFortune = calculatePartOfFortune(
                sun.longitude,
                moon.longitude,
                housesData.ascendant,
                isDayBirth
            ).copy(
                house = determineHouse(
                    calculatePartOfFortune(sun.longitude, moon.longitude, housesData.ascendant, isDayBirth).longitude,
                    housesData.houses
                )
            )
            celestialPoints.add(partOfFortune)
        }

        // Calculate Vertex
        val vertex = calculateVertex(date, latitude, longitude).copy(
            house = determineHouse(calculateVertex(date, latitude, longitude).longitude, housesData.houses)
        )
        celestialPoints.add(vertex)

        // Combine regular planets with celestial points
        val allCelestialBodies = (planets + celestialPoints).map { body ->
            if (body.house == 0) {
                body.copy(house = determineHouse(body.longitude, housesData.houses))
            } else {
                body
            }
        }

        // Calculate aspects including celestial points
        val aspects = calculateAspects(allCelestialBodies)

        // Detect aspect patterns (Grand Trines, T-Squares, etc.)
        val aspectPatterns = AspectPatternService.detectPatterns(allCelestialBodies, aspects)

        return NatalChartData(
            planets = allCelestialBodies,
            houses = housesData.houses,
            aspects = aspects,
            ascendant = housesData.ascendant,
            midheaven = housesData.midheaven,
            aspectPatterns = aspectPatterns
        )
    } catch (error: Exception) {
        throw RuntimeException("Failed to calculate planetary positions: ${error.message}", error)
    }
}

/**
 * Calculate aspects between planets
 */
fun calculateAspects(planets: List<PlanetPosition>): List<ChartAspect> {
    val aspects = mutableListOf<ChartAspect>()

    // Define aspect colors - matching filter chip colors
    val aspectColors = mapOf(
        "conjunction" to "#FFD700",  // Gold
        "sextile" to "#9B59B6",      // Purple
        "square" to "#FF8C00",       // Orange
        "trine" to "#4ECDC4",        // Teal
        "opposition" to "#FF6B6B",   // Red
        "quincunx" to "#cc6600"
    )

    for (i in planets.indices) {
        for (j in i + 1 until planets.size) {
            val planet1 = planets[i]
            val planet2 = planets[j]

            // Calculate the angular separation
            var angle = abs(planet1.longitude - planet2.longitude)
            if (angle > 180) angle = 360 - angle

            // Check for each aspect type
            for ((aspectName, aspectData) in ASPECTS) {
                val orb = abs(angle - aspectData.angle)

                if (orb <= aspectData.orb) {
                    // Determine if aspect is applying or separating
                    val applying = planet1.longitude < planet2.longitude

                    aspects.add(ChartAspect(
                        planet1 = planet1.name,
                        planet2 = planet2.name,
                        aspect = aspectName,
                        angle = angle,
                        orb = orb,
                        color = aspectColors[aspectName] ?: "#666666",
                        applying = applying
                    ))
                    break  // Only one aspect per planet pair
                }
            }
        }
    }

    return aspects
}
