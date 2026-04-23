package com.julesmeister.orbitandchill.service.astrocartography

import com.julesmeister.orbitandchill.data.*
import kotlin.math.*

/**
 * Distance calculator for astrocartography lines
 * Calculates how close a geographic point is to planetary lines
 */
object AstrocartographyCalculator {

    private const val EARTH_RADIUS_KM = 6371.0

    /**
     * Calculate great circle distance between two points using Haversine formula
     */
    fun calculateDistanceKm(lat1: Double, lng1: Double, lat2: Double, lng2: Double): Double {
        val dLat = Math.toRadians(lat2 - lat1)
        val dLng = Math.toRadians(lng2 - lng1)

        val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLng / 2) * sin(dLng / 2)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return EARTH_RADIUS_KM * c
    }

    /**
     * Calculate distance from a point to a meridian line (MC/IC)
     * These are vertical lines at constant longitude
     */
    private fun distanceToMeridian(
        pointLat: Double,
        pointLng: Double,
        meridianLng: Double
    ): Pair<Double, AstroLinePoint> {
        // Closest point on meridian is same latitude, meridian's longitude
        val closestPoint = AstroLinePoint(pointLat, meridianLng)
        val distance = calculateDistanceKm(pointLat, pointLng, pointLat, meridianLng)
        return Pair(distance, closestPoint)
    }

    /**
     * Calculate distance from a point to a horizon line (AC/DC)
     * These are curved lines, need to check multiple points
     */
    private fun distanceToHorizonLine(
        pointLat: Double,
        pointLng: Double,
        line: AstroLine
    ): Pair<Double, AstroLinePoint> {
        var minDistance = Double.MAX_VALUE
        var closestPoint = AstroLinePoint(pointLat, pointLng)

        // Check all points on the line
        line.coordinates.forEach { linePoint ->
            val distance = calculateDistanceKm(pointLat, pointLng, linePoint.lat, linePoint.lng)
            if (distance < minDistance) {
                minDistance = distance
                closestPoint = linePoint
            }
        }

        return Pair(minDistance, closestPoint)
    }

    /**
     * Calculate distance from a point to any planetary line
     */
    fun calculateLineDistance(
        pointLat: Double,
        pointLng: Double,
        line: AstroLine
    ): LineProximityResult {
        val (distanceKm, closestPoint) = when (line.type) {
            AstroLineType.MC, AstroLineType.IC -> {
                // Meridian lines have constant longitude
                val meridianLng = line.coordinates.firstOrNull()?.lng ?: 0.0
                distanceToMeridian(pointLat, pointLng, meridianLng)
            }
            AstroLineType.AC, AstroLineType.DC -> {
                // Horizon lines are curved
                distanceToHorizonLine(pointLat, pointLng, line)
            }
        }

        val distanceMiles = InfluenceCalculator.kmToMiles(distanceKm)
        val influenceLevel = InfluenceCalculator.getInfluenceLevel(distanceKm)
        val isWithinOrb = InfluenceCalculator.isWithinLineOrb(distanceKm)

        return LineProximityResult(
            planet = line.planet,
            lineType = line.type,
            distanceKm = distanceKm,
            distanceMiles = distanceMiles,
            closestPoint = closestPoint,
            isWithinOrb = isWithinOrb,
            influenceLevel = influenceLevel
        )
    }

    /**
     * Analyze a location - find all nearby planetary lines
     */
    fun analyzeLocation(
        lat: Double,
        lng: Double,
        astroData: AstrocartographyResultExtended,
        maxDistanceKm: Double = 500.0
    ): LocationAnalysis {
        // Find distances to all lines
        val lineDistances = mutableListOf<LineProximityResult>()

        astroData.planets.forEach { planetData ->
            listOfNotNull(
                planetData.mcLine,
                planetData.icLine,
                planetData.acLine,
                planetData.dcLine
            ).forEach { line ->
                val result = calculateLineDistance(lat, lng, line)
                if (result.distanceKm <= maxDistanceKm) {
                    lineDistances.add(result)
                }
            }
        }

        // Sort by distance
        val nearbyLines = lineDistances.sortedBy { it.distanceKm }

        // Find parans within orb
        val paransWithinOrb = findParansAtLocation(lat, lng, astroData.parans)

        // Get closest paran
        val closestParan = paransWithinOrb.minByOrNull { it.distanceKm }

        // Generate summary
        val summary = generateLocationSummary(nearbyLines, closestParan, lat, lng)

        return LocationAnalysis(
            clickedLat = lat,
            clickedLng = lng,
            nearbyLines = nearbyLines,
            paransWithinOrb = paransWithinOrb,
            closestParan = closestParan,
            summary = summary
        )
    }

    /**
     * Find parans within orb of a location
     */
    fun findParansAtLocation(
        lat: Double,
        lng: Double,
        allParans: List<Paran>,
        orbKm: Double = 120.0  // ~75 miles
    ): List<ParanProximity> {
        return allParans.mapNotNull { paran ->
            // For parans, we care about latitude proximity
            val latDistance = abs(lat - paran.latitude)
            val distanceKm = latDistance * 111.0  // Rough conversion: 1 degree latitude ≈ 111 km

            if (distanceKm <= orbKm) {
                ParanProximity(
                    paran = paran,
                    distanceKm = distanceKm,
                    distanceMiles = InfluenceCalculator.kmToMiles(distanceKm),
                    isWithinOrb = true
                )
            } else null
        }.sortedBy { it.distanceKm }
    }

    /**
     * Generate a summary text for a location analysis
     */
    private fun generateLocationSummary(
        nearbyLines: List<LineProximityResult>,
        closestParan: ParanProximity?,
        lat: Double,
        lng: Double
    ): String {
        val sb = StringBuilder()

        // Add coordinate info
        sb.append("Location: ${formatCoordinate(lat, true)}, ${formatCoordinate(lng, false)}\n\n")

        // Add paran info if present
        closestParan?.let {
            sb.append("Powerful planetary crossing nearby! ")
            sb.append("${it.paran.planet1}-${it.paran.planet2} energy within ${it.distanceMiles.toInt()} miles.\n\n")
        }

        // Add line info
        if (nearbyLines.isNotEmpty()) {
            val directLines = nearbyLines.filter { it.influenceLevel == InfluenceLevel.DIRECT }
            val strongLines = nearbyLines.filter { it.influenceLevel == InfluenceLevel.STRONG }

            when {
                directLines.isNotEmpty() -> {
                    sb.append("You are directly on or very close to ${directLines.size} planetary line(s). ")
                    directLines.take(2).forEach { line ->
                        sb.append("${line.planet} ${LineTypeInfo.getShortName(line.lineType)} (${line.distanceMiles.toInt()} mi). ")
                    }
                }
                strongLines.isNotEmpty() -> {
                    sb.append("You are within strong influence of ${strongLines.size} planetary line(s). ")
                    strongLines.take(2).forEach { line ->
                        sb.append("${line.planet} ${LineTypeInfo.getShortName(line.lineType)} (${line.distanceMiles.toInt()} mi). ")
                    }
                }
                else -> {
                    sb.append("You are within moderate influence of ${nearbyLines.size} planetary line(s). ")
                }
            }
        } else {
            sb.append("No major planetary influences within 500 km of this location.")
        }

        return sb.toString()
    }

    private fun formatCoordinate(value: Double, isLat: Boolean): String {
        val direction = if (isLat) {
            if (value >= 0) "N" else "S"
        } else {
            if (value >= 0) "E" else "W"
        }
        return "${abs(value).format(2)}°$direction"
    }

    private fun Double.format(digits: Int) = String.format("%.${digits}f", this)
}
