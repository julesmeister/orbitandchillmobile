package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.*
import kotlin.math.abs
import kotlin.math.floor

/**
 * Service for calculating planetary transits
 */
object TransitService {

    /**
     * Convert LocalDateTime to Astronomy Engine Time
     */
    private fun localDateTimeToTime(dateTime: LocalDateTime): Time {
        return Time(
            dateTime.year,
            dateTime.monthValue,
            dateTime.dayOfMonth,
            dateTime.hour,
            dateTime.minute,
            dateTime.second.toDouble()
        )
    }

    /**
     * Get current transits for all major planets
     */
    fun getCurrentTransits(dateTime: LocalDateTime = LocalDateTime.now()): List<Transit> {
        val transits = mutableListOf<Transit>()
        val astroTime = localDateTimeToTime(dateTime)

        // List of planets to calculate transits for
        val planets = listOf(
            Body.Sun,
            Body.Moon,
            Body.Mercury,
            Body.Venus,
            Body.Mars,
            Body.Jupiter,
            Body.Saturn,
            Body.Uranus,
            Body.Neptune,
            Body.Pluto
        )

        for (planet in planets) {
            try {
                val geoVec = geoVector(planet, astroTime, Aberration.Corrected)
                val eclipticCoords = equatorialToEcliptic(geoVec)
                val longitude = eclipticCoords.elon

                // Normalize longitude to 0-360
                val normalizedLongitude = if (longitude < 0) longitude + 360 else longitude

                val signIndex = floor(normalizedLongitude / 30).toInt()
                val degreeInSign = normalizedLongitude % 30

                val sign = SIGNS[signIndex]
                val planetName = planet.toString().replaceFirstChar { it.uppercase() }

                // Check if planet is retrograde (for outer planets)
                val isRetrograde = checkRetrograde(planet, astroTime)

                transits.add(
                    Transit(
                        planetName = planetName,
                        sign = sign,
                        degree = degreeInSign,
                        retrograde = isRetrograde,
                        transitDateTime = dateTime
                    )
                )
            } catch (e: Exception) {
                // Skip planets that fail
                continue
            }
        }

        return transits
    }

    /**
     * Check if a planet is retrograde
     * A planet is retrograde when its velocity is negative (moving backward through the zodiac)
     */
    private fun checkRetrograde(planet: Body, time: Time): Boolean {
        // Only check retrograde for planets that can be retrograde
        if (planet == Body.Sun || planet == Body.Moon) {
            return false
        }

        try {
            // Get position now and a day later
            val now = geoVector(planet, time, Aberration.Corrected)
            val nowEcliptic = equatorialToEcliptic(now)
            val nowLongitude = nowEcliptic.elon

            // Check position 1 day later
            val later = geoVector(planet, time.addDays(1.0), Aberration.Corrected)
            val laterEcliptic = equatorialToEcliptic(later)
            val laterLongitude = laterEcliptic.elon

            // Handle zodiac wrap-around
            var diff = laterLongitude - nowLongitude
            if (diff > 180) diff -= 360
            if (diff < -180) diff += 360

            // If longitude decreased, planet is retrograde
            return diff < 0
        } catch (e: Exception) {
            return false
        }
    }

    /**
     * Calculate aspects between current transits and natal planets
     */
    fun calculateTransitAspects(
        transits: List<Transit>,
        natalPlanets: List<PlanetPosition>,
        houses: List<com.julesmeister.orbitandchill.data.HousePosition>? = null
    ): List<TransitAspect> {
        val transitAspects = mutableListOf<TransitAspect>()

        // Aspect definitions with orbs
        val aspectDefinitions = mapOf(
            "conjunction" to Pair(0.0, 8.0),
            "opposition" to Pair(180.0, 8.0),
            "trine" to Pair(120.0, 8.0),
            "square" to Pair(90.0, 8.0),
            "sextile" to Pair(60.0, 6.0)
        )

        for (transit in transits) {
            // Convert transit position to absolute longitude (0-360)
            val transitLongitude = getAbsoluteLongitude(transit.sign, transit.degree)

            // Calculate transiting planet's house if house cusps are provided
            val transitingHouse = houses?.let {
                determineHouse(transitLongitude, it)
            }

            for (natalPlanet in natalPlanets) {
                // Skip aspects to calculated points (but include nodes, Lilith, and Chiron for house themes)
                if (natalPlanet.name.lowercase() in listOf("vertex", "partoffortune")) {
                    continue
                }

                // IMPORTANT: Skip outer-planet-to-outer-planet transits (not personally meaningful)
                // Only show transits TO personal planets (Sun-Mars) and angles/points
                val outerPlanets = setOf("jupiter", "saturn", "uranus", "neptune", "pluto")
                val transitPlanetLower = transit.planetName.lowercase()
                val natalPlanetLower = natalPlanet.name.lowercase()

                // If BOTH are outer planets, skip this aspect (generational, not personal)
                if (transitPlanetLower in outerPlanets && natalPlanetLower in outerPlanets) {
                    continue
                }

                val natalLongitude = natalPlanet.longitude

                // Check each aspect type
                for ((aspectType, aspectData) in aspectDefinitions) {
                    val (targetAngle, maxOrb) = aspectData

                    // Calculate angular distance
                    var angularDistance = abs(transitLongitude - natalLongitude)
                    if (angularDistance > 180) {
                        angularDistance = 360 - angularDistance
                    }

                    // Check if within orb of aspect
                    val orbToAspect = abs(angularDistance - targetAngle)
                    if (orbToAspect <= maxOrb) {
                        // Determine if applying or separating (simplified - always applying for now)
                        val applying = true

                        transitAspects.add(
                            TransitAspect(
                                transitingPlanet = transit.planetName,
                                natalPlanet = natalPlanet.name,
                                aspectType = aspectType,
                                orb = orbToAspect,
                                applying = applying,
                                transitDegree = transitLongitude,
                                natalDegree = natalLongitude,
                                exactDate = null, // Could calculate this
                                transitingHouse = transitingHouse,
                                natalHouse = natalPlanet.house,
                                transitingSign = transit.sign,
                                natalSign = natalPlanet.sign
                            )
                        )
                    }
                }
            }
        }

        // Sort by orb (closest aspects first)
        return transitAspects.sortedBy { it.orb }
    }

    /**
     * Convert sign and degree to absolute longitude (0-360)
     */
    private fun getAbsoluteLongitude(sign: String, degree: Double): Double {
        val signIndex = SIGNS.indexOf(sign.lowercase())
        return signIndex * 30.0 + degree
    }

    /**
     * Group transit aspects by transiting planet
     */
    fun groupTransitAspects(
        transits: List<Transit>,
        transitAspects: List<TransitAspect>
    ): List<GroupedTransitAspects> {
        val grouped = mutableListOf<GroupedTransitAspects>()

        // Group aspects by transiting planet
        val aspectsByPlanet = transitAspects.groupBy { it.transitingPlanet }

        for (transit in transits) {
            val aspects = aspectsByPlanet[transit.planetName] ?: emptyList()

            if (aspects.isNotEmpty()) {
                val weightedSummary = createWeightedSummary(transit.planetName, aspects)
                val tone = calculateAspectTone(aspects)

                grouped.add(
                    GroupedTransitAspects(
                        transitingPlanet = transit.planetName,
                        transit = transit,
                        aspects = aspects.sortedByDescending { getAspectWeight(it.aspectType, it.orb) },
                        weightedSummary = weightedSummary,
                        overallTone = tone
                    )
                )
            }
        }

        return grouped
    }

    /**
     * Get planet glyph/emoji
     */
    fun getPlanetGlyph(planetName: String): String {
        return when (planetName.lowercase()) {
            "sun" -> "☉"
            "moon" -> "☽"
            "mercury" -> "☿"
            "venus" -> "♀"
            "mars" -> "♂"
            "jupiter" -> "♃"
            "saturn" -> "♄"
            "uranus" -> "♅"
            "neptune" -> "♆"
            "pluto" -> "♇"
            else -> ""
        }
    }
}
