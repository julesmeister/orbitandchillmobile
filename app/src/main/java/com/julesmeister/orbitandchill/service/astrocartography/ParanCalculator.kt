package com.julesmeister.orbitandchill.service.astrocartography

import com.julesmeister.orbitandchill.data.*
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/**
 * Paran (Paranatellonta) Calculator
 * Calculates intersections between planetary lines
 */
object ParanCalculator {

    /**
     * Calculate all parans (line intersections) for a set of planetary data
     */
    fun calculateParans(planets: List<PlanetaryAstroData>): List<Paran> {
        val parans = mutableListOf<Paran>()

        // Compare each planet with every other planet
        for (i in planets.indices) {
            for (j in i + 1 until planets.size) {
                val planet1 = planets[i]
                val planet2 = planets[j]

                // Find intersections between all line combinations
                val intersections = findLineIntersections(planet1, planet2)
                parans.addAll(intersections)
            }
        }

        // Sort by absolute latitude (distance from equator)
        return parans.sortedByDescending { abs(it.latitude) }
    }

    /**
     * Find all intersections between two planets' lines
     */
    private fun findLineIntersections(
        planet1: PlanetaryAstroData,
        planet2: PlanetaryAstroData
    ): List<Paran> {
        val parans = mutableListOf<Paran>()

        // MC/MC and IC/IC intersections don't create parans (parallel lines)
        // But MC-IC of different planets can intersect

        // Check MC of planet1 with AC/DC of planet2
        planet1.mcLine?.let { mcLine ->
            planet2.acLine?.let { acLine ->
                findIntersection(mcLine, acLine, planet1.planet, planet2.planet)?.let {
                    parans.add(it.copy(crossingType = ParanType.MC_AC))
                }
            }
            planet2.dcLine?.let { dcLine ->
                findIntersection(mcLine, dcLine, planet1.planet, planet2.planet)?.let {
                    parans.add(it.copy(crossingType = ParanType.MC_DC))
                }
            }
        }

        // Check IC of planet1 with AC/DC of planet2
        planet1.icLine?.let { icLine ->
            planet2.acLine?.let { acLine ->
                findIntersection(icLine, acLine, planet1.planet, planet2.planet)?.let {
                    parans.add(it.copy(crossingType = ParanType.IC_AC))
                }
            }
            planet2.dcLine?.let { dcLine ->
                findIntersection(icLine, dcLine, planet1.planet, planet2.planet)?.let {
                    parans.add(it.copy(crossingType = ParanType.IC_DC))
                }
            }
        }

        // Check AC of planet1 with AC/DC of planet2
        planet1.acLine?.let { ac1Line ->
            planet2.acLine?.let { ac2Line ->
                findIntersection(ac1Line, ac2Line, planet1.planet, planet2.planet)?.let {
                    parans.add(it.copy(crossingType = ParanType.AC_AC))
                }
            }
            planet2.dcLine?.let { dcLine ->
                findIntersection(ac1Line, dcLine, planet1.planet, planet2.planet)?.let {
                    parans.add(it.copy(crossingType = ParanType.AC_DC))
                }
            }
        }

        // Check DC of planet1 with DC of planet2
        planet1.dcLine?.let { dc1Line ->
            planet2.dcLine?.let { dc2Line ->
                findIntersection(dc1Line, dc2Line, planet1.planet, planet2.planet)?.let {
                    parans.add(it.copy(crossingType = ParanType.DC_DC))
                }
            }
        }

        return parans
    }

    /**
     * Find intersection between two lines
     * For meridian-horizon crossings, intersection is straightforward
     * For horizon-horizon crossings, need more complex calculation
     */
    private fun findIntersection(
        line1: AstroLine,
        line2: AstroLine,
        planetName1: String,
        planetName2: String
    ): Paran? {
        return when {
            // Meridian crossing horizon
            line1.type in listOf(AstroLineType.MC, AstroLineType.IC) &&
                    line2.type in listOf(AstroLineType.AC, AstroLineType.DC) -> {
                findMeridianHorizonIntersection(line1, line2, planetName1, planetName2)
            }
            // Horizon crossing meridian (swap)
            line1.type in listOf(AstroLineType.AC, AstroLineType.DC) &&
                    line2.type in listOf(AstroLineType.MC, AstroLineType.IC) -> {
                findMeridianHorizonIntersection(line2, line1, planetName2, planetName1)
            }
            // Horizon-horizon crossing
            line1.type in listOf(AstroLineType.AC, AstroLineType.DC) &&
                    line2.type in listOf(AstroLineType.AC, AstroLineType.DC) -> {
                findHorizonHorizonIntersection(line1, line2, planetName1, planetName2)
            }
            // Meridian-meridian - parallel lines, no intersection
            else -> null
        }
    }

    /**
     * Find where a meridian line crosses a horizon line
     */
    private fun findMeridianHorizonIntersection(
        meridian: AstroLine,
        horizon: AstroLine,
        planetName1: String,
        planetName2: String
    ): Paran? {
        // Meridian has constant longitude
        val meridianLng = meridian.coordinates.firstOrNull()?.lng ?: return null

        // Find where horizon line crosses this longitude
        for (i in 0 until horizon.coordinates.size - 1) {
            val coord1 = horizon.coordinates[i]
            val coord2 = horizon.coordinates[i + 1]

            // Check if meridian longitude is between these two points
            if (isBetween(coord1.lng, coord2.lng, meridianLng)) {
                // Linear interpolation to find exact latitude
                val t = (meridianLng - coord1.lng) / (coord2.lng - coord1.lng)
                val intersectionLat = coord1.lat + t * (coord2.lat - coord1.lat)

                return createParan(
                    planetName1,
                    planetName2,
                    intersectionLat,
                    meridianLng
                )
            }
        }

        return null
    }

    /**
     * Find where two horizon lines cross
     */
    private fun findHorizonHorizonIntersection(
        line1: AstroLine,
        line2: AstroLine,
        planetName1: String,
        planetName2: String
    ): Paran? {
        // Check for crossings between segments
        for (i in 0 until line1.coordinates.size - 1) {
            val seg1Start = line1.coordinates[i]
            val seg1End = line1.coordinates[i + 1]

            for (j in 0 until line2.coordinates.size - 1) {
                val seg2Start = line2.coordinates[j]
                val seg2End = line2.coordinates[j + 1]

                // Check if segments could intersect (rough bounds check)
                if (couldIntersect(seg1Start, seg1End, seg2Start, seg2End)) {
                    // Calculate precise intersection
                    val intersection = calculateSegmentIntersection(
                        seg1Start, seg1End, seg2Start, seg2End
                    )

                    if (intersection != null) {
                        return createParan(
                            planetName1,
                            planetName2,
                            intersection.lat,
                            intersection.lng
                        )
                    }
                }
            }
        }

        return null
    }

    /**
     * Check if two line segments could intersect (rough bounds check)
     */
    private fun couldIntersect(
        seg1Start: AstroLinePoint,
        seg1End: AstroLinePoint,
        seg2Start: AstroLinePoint,
        seg2End: AstroLinePoint
    ): Boolean {
        val minLng1 = minOf(seg1Start.lng, seg1End.lng)
        val maxLng1 = maxOf(seg1Start.lng, seg1End.lng)
        val minLng2 = minOf(seg2Start.lng, seg2End.lng)
        val maxLng2 = maxOf(seg2Start.lng, seg2End.lng)

        return maxLng1 >= minLng2 && maxLng2 >= minLng1
    }

    /**
     * Calculate intersection point of two line segments
     */
    private fun calculateSegmentIntersection(
        p1: AstroLinePoint,
        p2: AstroLinePoint,
        p3: AstroLinePoint,
        p4: AstroLinePoint
    ): AstroLinePoint? {
        // Line 1: p1 to p2
        val x1 = p1.lng
        val y1 = p1.lat
        val x2 = p2.lng
        val y2 = p2.lat

        // Line 2: p3 to p4
        val x3 = p3.lng
        val y3 = p3.lat
        val x4 = p4.lng
        val y4 = p4.lat

        // Calculate intersection
        val denom = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4)

        if (abs(denom) < 0.0001) return null  // Lines are parallel

        val t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / denom
        val u = -((x1 - x2) * (y1 - y3) - (y1 - y2) * (x1 - x3)) / denom

        // Check if intersection is within both segments
        if (t in 0.0..1.0 && u in 0.0..1.0) {
            val intersectLng = x1 + t * (x2 - x1)
            val intersectLat = y1 + t * (y2 - y1)
            return AstroLinePoint(intersectLat, intersectLng)
        }

        return null
    }

    /**
     * Check if a value is between two other values (with wraparound for longitude)
     */
    private fun isBetween(a: Double, b: Double, value: Double): Boolean {
        // Handle longitude wraparound
        val normalizedA = normalizeLongitude(a)
        val normalizedB = normalizeLongitude(b)
        val normalizedValue = normalizeLongitude(value)

        return if (abs(normalizedA - normalizedB) > 180) {
            // Wraparound case (e.g., 170 to -170)
            normalizedValue >= max(normalizedA, normalizedB) ||
                    normalizedValue <= min(normalizedA, normalizedB)
        } else {
            // Normal case
            normalizedValue in min(normalizedA, normalizedB)..max(normalizedA, normalizedB)
        }
    }

    private fun normalizeLongitude(lng: Double): Double {
        var result = lng
        while (result > 180) result -= 360
        while (result < -180) result += 360
        return result
    }

    private fun createParan(
        planet1: String,
        planet2: String,
        lat: Double,
        lng: Double
    ): Paran {
        val type = ParanType.MC_AC  // Will be overridden by caller
        val combinedEnergy = ParanInterpretations.getInterpretation(planet1, planet2, type)
        val strength = if (isMajorPlanet(planet1) || isMajorPlanet(planet2)) {
            ParanStrength.MAJOR
        } else {
            ParanStrength.MINOR
        }

        return Paran(
            planet1 = planet1,
            planet2 = planet2,
            crossingType = type,
            latitude = lat,
            longitude = lng,
            combinedEnergy = combinedEnergy,
            strength = strength
        )
    }

    private fun isMajorPlanet(planet: String): Boolean {
        return planet in listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn")
    }
}
