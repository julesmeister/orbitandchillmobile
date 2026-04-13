package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import io.github.cosinekitty.astronomy.Observer
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.*
import kotlin.math.floor

/**
 * Service for calculating planetary transit positions.
 * Aspect calculations are delegated to TransitAspectCalculator.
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

        val planets = listOf(
            Body.Sun, Body.Moon, Body.Mercury, Body.Venus, Body.Mars,
            Body.Jupiter, Body.Saturn, Body.Uranus, Body.Neptune, Body.Pluto
        )

        for (planet in planets) {
            try {
                val geoVec = geoVector(planet, astroTime, Aberration.Corrected)
                val eclipticCoords = equatorialToEcliptic(geoVec)
                val longitude = eclipticCoords.elon
                val normalizedLongitude = if (longitude < 0) longitude + 360 else longitude

                val signIndex = floor(normalizedLongitude / 30).toInt()
                val degreeInSign = normalizedLongitude % 30
                val sign = SIGNS[signIndex]
                val planetName = planet.toString().replaceFirstChar { it.uppercase() }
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
            } catch (_: Exception) {
                continue
            }
        }

        if (includeCelestialPoints) {
            addCelestialPointTransits(transits, dateTime)
        }

        return transits
    }

    /**
     * Add celestial point transits (Lilith, Nodes, Vertex, Part of Fortune)
     */
    private fun addCelestialPointTransits(
        transits: MutableList<Transit>,
        dateTime: LocalDateTime
    ) {
        try {
            val javaDate = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant())
            val observer = Observer(51.5074, -0.1278, 0.0)

            // Lilith
            try {
                val lilith = calculateLilith(javaDate)
                transits.add(createCelestialTransit("lilith", lilith.longitude, true, dateTime))
            } catch (_: Exception) {}

            // Lunar Nodes
            try {
                val (northNode, southNode) = calculateLunarNodes(javaDate)
                transits.add(createCelestialTransit("northNode", northNode.longitude, true, dateTime))
                transits.add(createCelestialTransit("southNode", southNode.longitude, true, dateTime))
            } catch (_: Exception) {}

            // Vertex
            try {
                val vertex = calculateVertex(javaDate, observer.latitude, observer.longitude)
                transits.add(createCelestialTransit("vertex", vertex.longitude, false, dateTime))
            } catch (_: Exception) {}

            // Part of Fortune
            try {
                val sunTransit = transits.find { it.planetName == "Sun" }
                val moonTransit = transits.find { it.planetName == "Moon" }
                if (sunTransit != null && moonTransit != null) {
                    val sunLon = (SIGNS.indexOf(sunTransit.sign) * 30.0) + sunTransit.degree
                    val moonLon = (SIGNS.indexOf(moonTransit.sign) * 30.0) + moonTransit.degree
                    val pof = calculatePartOfFortune(sunLon, moonLon, 0.0, true)
                    transits.add(createCelestialTransit("partOfFortune", pof.longitude, false, dateTime))
                }
            } catch (_: Exception) {}
        } catch (_: Exception) {}
    }

    /**
     * Create a Transit from a celestial point longitude
     */
    private fun createCelestialTransit(
        name: String,
        longitude: Double,
        retrograde: Boolean,
        dateTime: LocalDateTime
    ): Transit {
        val signIndex = floor(longitude / 30).toInt()
        val degreeInSign = longitude % 30
        return Transit(
            planetName = name,
            sign = SIGNS[signIndex],
            degree = degreeInSign,
            retrograde = retrograde,
            transitDateTime = dateTime
        )
    }

    /**
     * Check if a planet is retrograde by comparing positions 1 day apart
     */
    private fun checkRetrograde(planet: Body, time: Time): Boolean {
        if (planet == Body.Sun || planet == Body.Moon) return false

        try {
            val now = geoVector(planet, time, Aberration.Corrected)
            val nowLongitude = equatorialToEcliptic(now).elon

            val later = geoVector(planet, time.addDays(1.0), Aberration.Corrected)
            val laterLongitude = equatorialToEcliptic(later).elon

            var diff = laterLongitude - nowLongitude
            if (diff > 180) diff -= 360
            if (diff < -180) diff += 360

            return diff < 0
        } catch (_: Exception) {
            return false
        }
    }

    // ── Delegation to TransitAspectCalculator ────────────────────────────────────

    fun calculateTransitAspects(
        transits: List<Transit>,
        natalPlanets: List<PlanetPosition>,
        houses: List<HousePosition>? = null
    ): List<TransitAspect> =
        TransitAspectCalculator.calculateTransitAspects(transits, natalPlanets, houses)

    fun calculateTransitToTransitAspects(transits: List<Transit>): List<TransitAspect> =
        TransitAspectCalculator.calculateTransitToTransitAspects(transits)

    fun calculateAllTransitAspects(
        transits: List<Transit>,
        natalPlanets: List<PlanetPosition>,
        houses: List<HousePosition>? = null,
        includeTransitToTransit: Boolean = true
    ): List<TransitAspect> =
        TransitAspectCalculator.calculateAllTransitAspects(transits, natalPlanets, houses, includeTransitToTransit)

    fun groupTransitAspects(
        transits: List<Transit>,
        transitAspects: List<TransitAspect>
    ): List<GroupedTransitAspects> =
        TransitAspectCalculator.groupTransitAspects(transits, transitAspects)

    fun getPlanetGlyph(planetName: String): String =
        TransitAspectCalculator.getPlanetGlyph(planetName)

    // ═════════════════════════════════════════════════════════════════════════════
    // Mars Transit Injury Tracker - Podcast-derived feature
    // ═════════════════════════════════════════════════════════════════════════════

    /**
     * Analyze Mars transit injury risk for a person
     * Source: 1st House Birth Chart Readings Livestream.log
     */
    fun analyzeMarsInjuryRisk(
        natalChart: NatalChartData,
        dateTime: LocalDateTime = LocalDateTime.now()
    ): MarsInjuryAnalysis {
        val currentTransits = getCurrentTransits(dateTime)
        return MarsInjuryTracker.analyzeMarsInjuryRisk(natalChart, currentTransits, dateTime)
    }

    /**
     * Predict upcoming Mars transit windows to 1st house
     */
    fun predictUpcomingMarsTransits(
        natalChart: NatalChartData,
        startDate: LocalDateTime = LocalDateTime.now()
    ): List<FutureMarsTransit> =
        MarsInjuryTracker.predictUpcomingMarsTransits(natalChart, startDate)
}
