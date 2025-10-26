package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.ChartAspect
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.math.abs

/**
 * Service for calculating composite (midpoint) charts
 *
 * A composite chart is created by calculating the mathematical midpoint
 * between corresponding points in two natal charts. It represents the
 * relationship itself as a third entity.
 */
object CompositeChartService {

    data class CompositeChartData(
        val compositePlanets: List<PlanetPosition>,
        val compositeHouses: List<HousePosition>,
        val compositeAscendant: Double,
        val compositeMidheaven: Double,
        val compositeAspects: List<ChartAspect>,
        val meetingDateTime: LocalDateTime?,
        val meetingPlace: String?,
        val meetingLatitude: Double?,
        val meetingLongitude: Double?
    )

    /**
     * Calculate composite chart from two natal charts
     */
    fun calculateCompositeChart(
        chart1: NatalChartData,
        chart2: NatalChartData,
        meetingDateTime: LocalDateTime? = null,
        meetingPlace: String? = null,
        meetingLatitude: Double? = null,
        meetingLongitude: Double? = null
    ): CompositeChartData {
        // Calculate midpoint planets
        val compositePlanets = calculateMidpointPlanets(chart1, chart2)

        // Calculate midpoint ascendant and midheaven
        val compositeAscendant = calculateMidpoint(chart1.ascendant, chart2.ascendant)
        val compositeMidheaven = calculateMidpoint(chart1.midheaven, chart2.midheaven)

        // Calculate composite houses (using composite ASC and MC)
        val compositeHouses = calculateCompositeHouses(compositeAscendant, compositeMidheaven)

        // Calculate aspects between composite planets
        val compositeAspects = calculateCompositeAspects(compositePlanets)

        return CompositeChartData(
            compositePlanets = compositePlanets,
            compositeHouses = compositeHouses,
            compositeAscendant = compositeAscendant,
            compositeMidheaven = compositeMidheaven,
            compositeAspects = compositeAspects,
            meetingDateTime = meetingDateTime,
            meetingPlace = meetingPlace,
            meetingLatitude = meetingLatitude,
            meetingLongitude = meetingLongitude
        )
    }

    /**
     * Calculate midpoint between two planetary positions
     * Handles the 360-degree wrap-around properly
     */
    private fun calculateMidpoint(lon1: Double, lon2: Double): Double {
        val diff = abs(lon1 - lon2)

        return if (diff <= 180) {
            // Take the shorter arc
            ((lon1 + lon2) / 2.0) % 360.0
        } else {
            // Take the longer arc (across 0°)
            ((lon1 + lon2 + 360.0) / 2.0) % 360.0
        }
    }

    /**
     * Calculate composite planets by finding midpoints
     * Only includes actual planets, not celestial points
     */
    private fun calculateMidpointPlanets(
        chart1: NatalChartData,
        chart2: NatalChartData
    ): List<PlanetPosition> {
        val compositePlanets = mutableListOf<PlanetPosition>()

        // List of actual planets to include (exclude celestial points like Lilith, Chiron, Nodes, etc.)
        val actualPlanets = setOf(
            "sun", "moon", "mercury", "venus", "mars",
            "jupiter", "saturn", "uranus", "neptune", "pluto"
        )

        // Match planets by name and calculate midpoints
        chart1.planets.forEach { planet1 ->
            // Only process actual planets
            if (planet1.name.lowercase() in actualPlanets) {
                val planet2 = chart2.planets.find {
                    it.name.equals(planet1.name, ignoreCase = true)
                }

                if (planet2 != null) {
                    val midpointLon = calculateMidpoint(planet1.longitude, planet2.longitude)
                    val sign = SIGNS[(midpointLon / 30).toInt()]

                    // Composite planets are never retrograde (it's a calculated point)
                    compositePlanets.add(
                        PlanetPosition(
                            name = planet1.name,
                            longitude = midpointLon,
                            sign = sign,
                            house = 0, // Will be calculated later if needed
                            retrograde = false
                        )
                    )
                }
            }
        }

        return compositePlanets
    }

    /**
     * Calculate composite houses using composite ASC and MC
     * Uses Placidus house system approximation
     */
    private fun calculateCompositeHouses(
        compositeAsc: Double,
        compositeMc: Double
    ): List<HousePosition> {
        val houses = mutableListOf<HousePosition>()

        // House 1 (Ascendant)
        houses.add(HousePosition(1, compositeAsc, SIGNS[(compositeAsc / 30).toInt()]))

        // House 10 (Midheaven)
        var house10Cusp = compositeMc
        houses.add(HousePosition(10, house10Cusp, SIGNS[(house10Cusp / 30).toInt()]))

        // Calculate intermediate houses (simplified Placidus approximation)
        // Houses 11 and 12 (between MC and ASC)
        val mcToAsc = if (compositeAsc > compositeMc) {
            compositeAsc - compositeMc
        } else {
            360.0 - compositeMc + compositeAsc
        }

        val house11Cusp = (compositeMc + mcToAsc / 3.0) % 360.0
        val house12Cusp = (compositeMc + 2.0 * mcToAsc / 3.0) % 360.0

        houses.add(HousePosition(11, house11Cusp, SIGNS[(house11Cusp / 30).toInt()]))
        houses.add(HousePosition(12, house12Cusp, SIGNS[(house12Cusp / 30).toInt()]))

        // Houses 2 and 3 (between ASC and IC)
        val house2Cusp = (compositeAsc + 30.0) % 360.0
        val house3Cusp = (compositeAsc + 60.0) % 360.0
        houses.add(HousePosition(2, house2Cusp, SIGNS[(house2Cusp / 30).toInt()]))
        houses.add(HousePosition(3, house3Cusp, SIGNS[(house3Cusp / 30).toInt()]))

        // House 4 (IC - opposite MC)
        val house4Cusp = (compositeMc + 180.0) % 360.0
        houses.add(HousePosition(4, house4Cusp, SIGNS[(house4Cusp / 30).toInt()]))

        // Houses 5 and 6 (between IC and DSC)
        val house5Cusp = (house4Cusp + 30.0) % 360.0
        val house6Cusp = (house4Cusp + 60.0) % 360.0
        houses.add(HousePosition(5, house5Cusp, SIGNS[(house5Cusp / 30).toInt()]))
        houses.add(HousePosition(6, house6Cusp, SIGNS[(house6Cusp / 30).toInt()]))

        // House 7 (Descendant - opposite ASC)
        val house7Cusp = (compositeAsc + 180.0) % 360.0
        houses.add(HousePosition(7, house7Cusp, SIGNS[(house7Cusp / 30).toInt()]))

        // Houses 8 and 9 (between DSC and MC)
        val house8Cusp = (house7Cusp + 30.0) % 360.0
        val house9Cusp = (house7Cusp + 60.0) % 360.0
        houses.add(HousePosition(8, house8Cusp, SIGNS[(house8Cusp / 30).toInt()]))
        houses.add(HousePosition(9, house9Cusp, SIGNS[(house9Cusp / 30).toInt()]))

        return houses.sortedBy { it.number }
    }

    /**
     * Calculate aspects between composite planets
     */
    private fun calculateCompositeAspects(planets: List<PlanetPosition>): List<ChartAspect> {
        val aspects = mutableListOf<ChartAspect>()

        // Check all planet pairs
        for (i in planets.indices) {
            for (j in i + 1 until planets.size) {
                val planet1 = planets[i]
                val planet2 = planets[j]

                val angle = abs(planet1.longitude - planet2.longitude)
                val normalizedAngle = if (angle > 180) 360 - angle else angle

                // Check for major aspects
                val aspect = when {
                    normalizedAngle <= 8 -> Triple("Conjunction", 0.0, 8.0)
                    abs(normalizedAngle - 60) <= 6 -> Triple("Sextile", 60.0, 6.0)
                    abs(normalizedAngle - 90) <= 7 -> Triple("Square", 90.0, 7.0)
                    abs(normalizedAngle - 120) <= 8 -> Triple("Trine", 120.0, 8.0)
                    abs(normalizedAngle - 180) <= 8 -> Triple("Opposition", 180.0, 8.0)
                    else -> null
                }

                aspect?.let { (aspectName, exactAngle, orb) ->
                    val actualOrb = abs(normalizedAngle - exactAngle)
                    if (actualOrb <= orb) {
                        aspects.add(
                            ChartAspect(
                                planet1 = planet1.name,
                                planet2 = planet2.name,
                                aspect = aspectName,
                                angle = normalizedAngle,
                                orb = actualOrb,
                                color = getAspectColor(aspectName),
                                applying = false // Not applicable for composite
                            )
                        )
                    }
                }
            }
        }

        return aspects
    }

    /**
     * Get color for aspect type
     */
    private fun getAspectColor(aspect: String): String {
        return when (aspect.lowercase()) {
            "conjunction" -> "#FFD700" // Gold
            "opposition" -> "#FF4444" // Red
            "trine" -> "#44FF44" // Green
            "square" -> "#FF8844" // Orange
            "sextile" -> "#4444FF" // Blue
            else -> "#888888" // Gray
        }
    }

    /**
     * Get interpretation for composite planet placement
     */
    fun getCompositePlanetInterpretation(planetName: String, sign: String, house: Int): String {
        return when (planetName.lowercase()) {
            "sun" -> getCompositeSunInterpretation(sign, house)
            "moon" -> getCompositeMoonInterpretation(sign, house)
            "mercury" -> getCompositeMercuryInterpretation(sign, house)
            "venus" -> getCompositeVenusInterpretation(sign, house)
            "mars" -> getCompositeMarsInterpretation(sign, house)
            else -> "Composite $planetName in $sign (House $house) represents how this energy manifests in the relationship itself."
        }
    }

    private fun getCompositeSunInterpretation(sign: String, house: Int): String {
        return "Composite Sun in $sign, House $house: This represents the core purpose and identity of the relationship. " +
                "It shows what the relationship is fundamentally about and how it shines in the world. " +
                "This is where you find your shared sense of purpose and what gives the relationship meaning."
    }

    private fun getCompositeMoonInterpretation(sign: String, house: Int): String {
        return "Composite Moon in $sign, House $house: This shows the emotional foundation of the relationship. " +
                "It reveals how you nurture each other, your instinctive responses as a couple, and what makes you " +
                "feel emotionally secure together. This is the 'home' feeling of the relationship."
    }

    private fun getCompositeMercuryInterpretation(sign: String, house: Int): String {
        return "Composite Mercury in $sign, House $house: This represents how you communicate as a couple. " +
                "It shows your shared mental interests, how you make decisions together, and the style of " +
                "your conversations. This placement reveals what you naturally talk about and think about together."
    }

    private fun getCompositeVenusInterpretation(sign: String, house: Int): String {
        return "Composite Venus in $sign, House $house: This shows the affection and harmony in the relationship. " +
                "It reveals what you enjoy together, how you express love as a couple, and what brings pleasure " +
                "and beauty into the relationship. This is the romantic and aesthetic heart of your connection."
    }

    private fun getCompositeMarsInterpretation(sign: String, house: Int): String {
        return "Composite Mars in $sign, House $house: This represents the drive and energy of the relationship. " +
                "It shows how you take action together, where conflicts may arise, and the passion and motivation " +
                "within the connection. This placement reveals what activates and energizes you as a couple."
    }
}
