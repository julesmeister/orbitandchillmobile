package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import io.github.cosinekitty.astronomy.Observer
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
     * Get current transits for all major planets and celestial points
     */
    fun getCurrentTransits(
        dateTime: LocalDateTime = LocalDateTime.now(),
        includeCelestialPoints: Boolean = true
    ): List<Transit> {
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

        // Add celestial points if requested
        if (includeCelestialPoints) {
            try {
                // Convert LocalDateTime to Date for celestial calculations
                val javaDate = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant())

                // Observer location for Vertex calculation (use London as default)
                val observer = Observer(51.5074, -0.1278, 0.0)

                // Calculate Lilith
                try {
                    val lilith = calculateLilith(javaDate)
                    val signIndex = floor(lilith.longitude / 30).toInt()
                    val degreeInSign = lilith.longitude % 30
                    val sign = SIGNS[signIndex]
                    transits.add(
                        Transit(
                            planetName = "lilith", // Use camelCase to match natal chart naming
                            sign = sign,
                            degree = degreeInSign,
                            retrograde = true, // Lilith is technically retrograde
                            transitDateTime = dateTime
                        )
                    )
                } catch (e: Exception) {
                    // Skip Lilith if calculation fails
                }

                // Calculate Lunar Nodes (returns pair of North and South)
                try {
                    val (northNode, southNode) = calculateLunarNodes(javaDate)

                    // North Node
                    val nnSignIndex = floor(northNode.longitude / 30).toInt()
                    val nnDegreeInSign = northNode.longitude % 30
                    val nnSign = SIGNS[nnSignIndex]
                    transits.add(
                        Transit(
                            planetName = "northNode", // Use camelCase to match natal chart naming
                            sign = nnSign,
                            degree = nnDegreeInSign,
                            retrograde = true, // Nodes are always retrograde
                            transitDateTime = dateTime
                        )
                    )

                    // South Node
                    val snSignIndex = floor(southNode.longitude / 30).toInt()
                    val snDegreeInSign = southNode.longitude % 30
                    val snSign = SIGNS[snSignIndex]
                    transits.add(
                        Transit(
                            planetName = "southNode", // Use camelCase to match natal chart naming
                            sign = snSign,
                            degree = snDegreeInSign,
                            retrograde = true, // Nodes are always retrograde
                            transitDateTime = dateTime
                        )
                    )
                } catch (e: Exception) {
                    // Skip nodes if calculation fails
                }

                // Calculate Vertex
                try {
                    val vertex = calculateVertex(javaDate, observer.latitude, observer.longitude)
                    val vSignIndex = floor(vertex.longitude / 30).toInt()
                    val vDegreeInSign = vertex.longitude % 30
                    val vSign = SIGNS[vSignIndex]
                    transits.add(
                        Transit(
                            planetName = "vertex", // Use camelCase to match natal chart naming
                            sign = vSign,
                            degree = vDegreeInSign,
                            retrograde = false,
                            transitDateTime = dateTime
                        )
                    )
                } catch (e: Exception) {
                    // Skip Vertex if calculation fails
                }

                // Calculate Part of Fortune (needs Sun and Moon positions)
                try {
                    // Get Sun and Moon from already calculated transits
                    val sunTransit = transits.find { it.planetName == "Sun" }
                    val moonTransit = transits.find { it.planetName == "Moon" }

                    if (sunTransit != null && moonTransit != null) {
                        // Calculate absolute longitudes
                        val sunLon = (SIGNS.indexOf(sunTransit.sign) * 30.0) + sunTransit.degree
                        val moonLon = (SIGNS.indexOf(moonTransit.sign) * 30.0) + moonTransit.degree

                        // Assume day chart (Sun above horizon) and use 0.0 as simplified ascendant
                        val pof = calculatePartOfFortune(sunLon, moonLon, 0.0, true)
                        val pofSignIndex = floor(pof.longitude / 30).toInt()
                        val pofDegreeInSign = pof.longitude % 30
                        val pofSign = SIGNS[pofSignIndex]
                        transits.add(
                            Transit(
                                planetName = "partOfFortune", // Use camelCase to match natal chart naming
                                sign = pofSign,
                                degree = pofDegreeInSign,
                                retrograde = false,
                                transitDateTime = dateTime
                            )
                        )
                    }
                } catch (e: Exception) {
                    // Skip Part of Fortune if calculation fails
                }
            } catch (e: Exception) {
                // Skip all celestial points if there's a general error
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

    // Aspect definitions with orbs for transit aspects (tighter than natal aspects)
    // Using 3° max orb to match AstroSeek behavior and reduce clutter
    private val ASPECT_DEFINITIONS = mapOf(
        "conjunction" to Pair(0.0, 3.0),
        "opposition" to Pair(180.0, 3.0),
        "trine" to Pair(120.0, 3.0),
        "square" to Pair(90.0, 3.0),
        "sextile" to Pair(60.0, 3.0)
    )

    // Outer planets set - shared constant
    private val OUTER_PLANETS = setOf("jupiter", "saturn", "uranus", "neptune", "pluto")

    // Skip points for transit aspects - shared constant
    // Note: We skip celestial points (nodes, lilith, chiron) for transits to reduce clutter
    // These are included in natal chart aspects but not transit aspects (matching AstroSeek behavior)
    private val SKIP_POINTS = setOf("vertex", "partoffortune", "lilith", "chiron", "northnode", "southnode")

    /**
     * Helper: Calculate angular distance between two longitudes
     */
    private inline fun calculateAngularDistance(lon1: Double, lon2: Double): Double {
        var distance = abs(lon1 - lon2)
        if (distance > 180) distance = 360 - distance
        return distance
    }

    /**
     * Helper: Find aspects between two positions
     */
    private inline fun findAspects(
        lon1: Double,
        lon2: Double,
        aspectDefinitions: Map<String, Pair<Double, Double>> = ASPECT_DEFINITIONS
    ): List<Pair<String, Double>> {
        val angularDistance = calculateAngularDistance(lon1, lon2)
        return aspectDefinitions.mapNotNull { (aspectType, aspectData) ->
            val (targetAngle, maxOrb) = aspectData
            val orbToAspect = abs(angularDistance - targetAngle)
            if (orbToAspect <= maxOrb) aspectType to orbToAspect else null
        }
    }

    /**
     * Calculate aspects between current transits and natal planets
     * Optimized version with reduced allocations and lookups
     */
    fun calculateTransitAspects(
        transits: List<Transit>,
        natalPlanets: List<PlanetPosition>,
        houses: List<com.julesmeister.orbitandchill.data.HousePosition>? = null
    ): List<TransitAspect> {
        // Pre-calculate transit longitudes to avoid repeated conversions
        val transitData = transits.map { transit ->
            val longitude = getAbsoluteLongitude(transit.sign, transit.degree)
            val house = houses?.let { determineHouse(longitude, it) }
            Triple(transit, longitude, house)
        }

        // Calculate aspects with optimized loop
        val transitAspects = buildList {
            for ((transit, transitLon, transitHouse) in transitData) {
                val transitPlanetLower = transit.planetName.lowercase()

                for (natalPlanet in natalPlanets) {
                    // Skip calculated points
                    if (natalPlanet.name.lowercase() in SKIP_POINTS) continue

                    // Note: We now include outer-to-outer transits to match AstroSeek behavior
                    // These are generational but can be significant when exact (e.g., Uranus square Saturn)

                    // Find all aspects between these positions
                    val aspects = findAspects(transitLon, natalPlanet.longitude)

                    for ((aspectType, orb) in aspects) {
                        // Calculate duration information
                        val duration = TransitDurationService.calculateTransitDuration(
                            transitingPlanet = transit.planetName,
                            aspectType = aspectType,
                            currentOrb = orb,
                            applying = true,  // TODO: Calculate properly by comparing transit speed
                            referenceTime = transit.transitDateTime
                        )

                        add(TransitAspect(
                            transitingPlanet = transit.planetName,
                            natalPlanet = natalPlanet.name,
                            aspectType = aspectType,
                            orb = orb,
                            applying = true,  // TODO: Calculate properly
                            transitDegree = transitLon,
                            natalDegree = natalPlanet.longitude,
                            exactDate = duration.exactDate,
                            transitingHouse = transitHouse,
                            natalHouse = natalPlanet.house,
                            transitingSign = transit.sign,
                            natalSign = natalPlanet.sign,
                            duration = duration
                        ))
                    }
                }
            }
        }

        return transitAspects.sortedBy { it.orb }
    }

    /**
     * Calculate aspects between transiting planets (transit-to-transit)
     * Optimized version using shared helper functions
     */
    fun calculateTransitToTransitAspects(transits: List<Transit>): List<TransitAspect> {
        // Pre-calculate longitudes once
        val transitLongitudes = transits.map { getAbsoluteLongitude(it.sign, it.degree) }

        // Use buildList for efficient collection building
        val transitAspects = buildList {
            for (i in transits.indices) {
                val transit1 = transits[i]
                val lon1 = transitLongitudes[i]

                for (j in (i + 1) until transits.size) {
                    val transit2 = transits[j]
                    val lon2 = transitLongitudes[j]

                    // Find all aspects using shared helper
                    val aspects = findAspects(lon1, lon2)

                    for ((aspectType, orb) in aspects) {
                        add(TransitAspect(
                            transitingPlanet = transit1.planetName,
                            natalPlanet = transit2.planetName,
                            aspectType = aspectType,
                            orb = orb,
                            applying = true,  // TODO: Calculate properly
                            transitDegree = lon1,
                            natalDegree = lon2,
                            exactDate = null,
                            transitingHouse = null,
                            natalHouse = null,
                            transitingSign = transit1.sign,
                            natalSign = transit2.sign,
                            isTransitToTransit = true
                        ))
                    }
                }
            }
        }

        return transitAspects.sortedBy { it.orb }
    }

    /**
     * Combine transit-to-natal and transit-to-transit aspects
     * Returns a single list sorted by orb (like AstroSeek)
     */
    fun calculateAllTransitAspects(
        transits: List<Transit>,
        natalPlanets: List<PlanetPosition>,
        houses: List<com.julesmeister.orbitandchill.data.HousePosition>? = null,
        includeTransitToTransit: Boolean = true
    ): List<TransitAspect> {
        val allAspects = mutableListOf<TransitAspect>()

        // Add transit-to-natal aspects
        allAspects.addAll(calculateTransitAspects(transits, natalPlanets, houses))

        // Optionally add transit-to-transit aspects
        if (includeTransitToTransit) {
            allAspects.addAll(calculateTransitToTransitAspects(transits))
        }

        // Sort by orb (tightest aspects first)
        return allAspects.sortedBy { it.orb }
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
