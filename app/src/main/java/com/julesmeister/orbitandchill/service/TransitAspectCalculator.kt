package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.*
import kotlin.math.abs

/**
 * Calculates aspects between transiting planets and natal positions.
 * Split from TransitService for single-responsibility.
 */
object TransitAspectCalculator {

    // Aspect definitions with orbs for transit aspects (tighter than natal aspects)
    // Using 3° max orb to match AstroSeek behavior and reduce clutter
    private val ASPECT_DEFINITIONS = mapOf(
        "conjunction" to Pair(0.0, 3.0),
        "opposition" to Pair(180.0, 3.0),
        "trine" to Pair(120.0, 3.0),
        "square" to Pair(90.0, 3.0),
        "sextile" to Pair(60.0, 3.0)
    )

    // Skip points for transit aspects — celestial points excluded to reduce clutter
    // (matching AstroSeek behavior: included in natal but not transit aspects)
    private val SKIP_POINTS = setOf(
        "vertex", "partoffortune", "lilith", "chiron", "northnode", "southnode"
    )

    /**
     * Calculate angular distance between two longitudes
     */
    private inline fun calculateAngularDistance(lon1: Double, lon2: Double): Double {
        var distance = abs(lon1 - lon2)
        if (distance > 180) distance = 360 - distance
        return distance
    }

    /**
     * Find aspects between two ecliptic positions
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

        val transitAspects = buildList {
            for ((transit, transitLon, transitHouse) in transitData) {
                for (natalPlanet in natalPlanets) {
                    if (natalPlanet.name.lowercase() in SKIP_POINTS) continue

                    val aspects = findAspects(transitLon, natalPlanet.longitude)

                    for ((aspectType, orb) in aspects) {
                        val duration = TransitDurationService.calculateTransitDuration(
                            transitingPlanet = transit.planetName,
                            aspectType = aspectType,
                            currentOrb = orb,
                            applying = true,
                            referenceTime = transit.transitDateTime
                        )

                        add(TransitAspect(
                            transitingPlanet = transit.planetName,
                            natalPlanet = natalPlanet.name,
                            aspectType = aspectType,
                            orb = orb,
                            applying = true,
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
     */
    fun calculateTransitToTransitAspects(transits: List<Transit>): List<TransitAspect> {
        val transitLongitudes = transits.map { getAbsoluteLongitude(it.sign, it.degree) }

        val transitAspects = buildList {
            for (i in transits.indices) {
                val transit1 = transits[i]
                val lon1 = transitLongitudes[i]

                for (j in (i + 1) until transits.size) {
                    val transit2 = transits[j]
                    val lon2 = transitLongitudes[j]

                    val aspects = findAspects(lon1, lon2)

                    for ((aspectType, orb) in aspects) {
                        add(TransitAspect(
                            transitingPlanet = transit1.planetName,
                            natalPlanet = transit2.planetName,
                            aspectType = aspectType,
                            orb = orb,
                            applying = true,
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

        allAspects.addAll(calculateTransitAspects(transits, natalPlanets, houses))

        if (includeTransitToTransit) {
            allAspects.addAll(calculateTransitToTransitAspects(transits))
        }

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
