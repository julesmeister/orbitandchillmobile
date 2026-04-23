package com.julesmeister.orbitandchill.service.astrocartography

import android.util.Log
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

        // Log paran summary for debugging
        val typeCounts = parans.groupingBy { it.crossingType }.eachCount()
        Log.d("ParanCalc", "Total parans found: ${parans.size}")
        Log.d("ParanCalc", "By type: $typeCounts")
        parans.take(5).forEachIndexed { index, paran ->
            Log.d("ParanCalc", "Paran $index: ${paran.planet1}-${paran.planet2} ${paran.crossingType} at (${paran.latitude}, ${paran.longitude})")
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
     * Handles antimeridian wraparound correctly
     */
    private fun couldIntersect(
        seg1Start: AstroLinePoint,
        seg1End: AstroLinePoint,
        seg2Start: AstroLinePoint,
        seg2End: AstroLinePoint
    ): Boolean {
        // Check latitude overlap first (simpler, no wraparound)
        val minLat1 = minOf(seg1Start.lat, seg1End.lat)
        val maxLat1 = maxOf(seg1Start.lat, seg1End.lat)
        val minLat2 = minOf(seg2Start.lat, seg2End.lat)
        val maxLat2 = maxOf(seg2Start.lat, seg2End.lat)

        if (maxLat1 < minLat2 || maxLat2 < minLat1) {
            return false  // No latitude overlap
        }

        // Check longitude overlap with antimeridian handling
        return segmentsOverlapInLongitude(seg1Start.lng, seg1End.lng, seg2Start.lng, seg2End.lng)
    }

    /**
     * Check if two line segments overlap in longitude, handling antimeridian wraparound
     */
    private fun segmentsOverlapInLongitude(lng1Start: Double, lng1End: Double, lng2Start: Double, lng2End: Double): Boolean {
        // Normalize all longitudes to -180..+180
        val s1 = normalizeLongitude(lng1Start)
        val e1 = normalizeLongitude(lng1End)
        val s2 = normalizeLongitude(lng2Start)
        val e2 = normalizeLongitude(lng2End)

        // Check if segment 1 crosses antimeridian
        val seg1CrossesAntimeridian = abs(s1 - e1) > 180
        // Check if segment 2 crosses antimeridian
        val seg2CrossesAntimeridian = abs(s2 - e2) > 180

        return when {
            // Neither crosses antimeridian - simple check
            !seg1CrossesAntimeridian && !seg2CrossesAntimeridian -> {
                val min1 = minOf(s1, e1)
                val max1 = maxOf(s1, e1)
                val min2 = minOf(s2, e2)
                val max2 = maxOf(s2, e2)
                max1 >= min2 && max2 >= min1
            }
            // Segment 1 crosses antimeridian
            seg1CrossesAntimeridian && !seg2CrossesAntimeridian -> {
                // Split seg1 into two parts: [s1, 180] and [-180, e1]
                val seg1Part1Min = minOf(s1, 180.0)
                val seg1Part1Max = maxOf(s1, 180.0)
                val seg1Part2Min = minOf(-180.0, e1)
                val seg1Part2Max = maxOf(-180.0, e1)
                val min2 = minOf(s2, e2)
                val max2 = maxOf(s2, e2)
                (seg1Part1Max >= min2 && max2 >= seg1Part1Min) ||
                (seg1Part2Max >= min2 && max2 >= seg1Part2Min)
            }
            // Segment 2 crosses antimeridian
            !seg1CrossesAntimeridian && seg2CrossesAntimeridian -> {
                // Split seg2 into two parts
                val seg2Part1Min = minOf(s2, 180.0)
                val seg2Part1Max = maxOf(s2, 180.0)
                val seg2Part2Min = minOf(-180.0, e2)
                val seg2Part2Max = maxOf(-180.0, e2)
                val min1 = minOf(s1, e1)
                val max1 = maxOf(s1, e1)
                (seg2Part1Max >= min1 && max1 >= seg2Part1Min) ||
                (seg2Part2Max >= min1 && max1 >= seg2Part2Min)
            }
            // Both cross antimeridian - they might overlap
            else -> true  // Conservative: assume they might intersect
        }
    }

    /**
     * Calculate intersection point of two line segments
     * Handles antimeridian wraparound correctly
     */
    private fun calculateSegmentIntersection(
        p1: AstroLinePoint,
        p2: AstroLinePoint,
        p3: AstroLinePoint,
        p4: AstroLinePoint
    ): AstroLinePoint? {
        // Line 1: p1 to p2 - handle antimeridian wraparound
        val (x1, y1, x2, y2) = prepareSegmentForIntersection(p1, p2)

        // Line 2: p3 to p4 - handle antimeridian wraparound
        val (x3, y3, x4, y4) = prepareSegmentForIntersection(p3, p4)

        // Calculate intersection using line-line intersection formula
        val denom = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4)

        if (abs(denom) < 0.0001) return null  // Lines are parallel

        val t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / denom
        val u = -((x1 - x2) * (y1 - y3) - (y1 - y2) * (x1 - x3)) / denom

        // Check if intersection is within both segments
        if (t in 0.0..1.0 && u in 0.0..1.0) {
            val intersectLngRaw = x1 + t * (x2 - x1)
            val intersectLat = y1 + t * (y2 - y1)
            // Normalize the result longitude back to -180..+180
            val intersectLng = normalizeLongitude(intersectLngRaw)
            return AstroLinePoint(intersectLat, intersectLng)
        }

        return null
    }

    /**
     * Prepare segment coordinates for intersection calculation
     * Handles antimeridian wraparound by unwrapping longitudes if needed
     */
    private fun prepareSegmentForIntersection(
        p1: AstroLinePoint,
        p2: AstroLinePoint
    ): SegmentCoords {
        var x1 = p1.lng
        val y1 = p1.lat
        var x2 = p2.lng
        val y2 = p2.lat

        // Check if segment crosses antimeridian
        if (abs(x1 - x2) > 180) {
            // Unwrap the coordinates to make calculation work
            // Move the point that's on the "other side" to be continuous
            if (x1 < 0) {
                x1 += 360  // Make x1 the "unwrapped" positive version
            } else {
                x2 += 360  // Make x2 the "unwrapped" positive version
            }
        }

        return SegmentCoords(x1, y1, x2, y2)
    }

    private data class SegmentCoords(val x1: Double, val y1: Double, val x2: Double, val y2: Double)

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
