package com.julesmeister.orbitandchill.service.astrocartography

import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import java.time.LocalDateTime
import java.time.ZoneOffset
import kotlin.math.*

/**
 * Local Space Astrology Calculator
 * 
 * Calculates azimuth (direction) and altitude of planets from a center point.
 * Unlike global astrocartography, Local Space lines radiate outward from the center
 * in the direction (azimuth) where each planet appears in the sky.
 * 
 * Key concepts:
 * - Azimuth: Direction on horizon (0°=North, 90°=East, 180°=South, 270°=West)
 * - Altitude: Height above horizon (-90° to +90°, positive = visible)
 * - Lines radiate outward from center point like spokes on a wheel
 * - 10° orb (tight) vs 200+ miles for global astrocartography
 */
object LocalSpaceCalculator {

    private val PLANETS = listOf(
        Body.Sun, Body.Moon, Body.Mercury, Body.Venus, Body.Mars,
        Body.Jupiter, Body.Saturn, Body.Uranus, Body.Neptune, Body.Pluto
    )

    /**
     * Calculate Local Space chart from a center point
     * 
     * @param centerLat Center point latitude (user's birth or current location)
     * @param centerLng Center point longitude
     * @param birthDateTime Birth time for calculating planetary positions
     * @param birthTimezone Birth timezone
     * @param locationName Optional name of center location
     */
    fun calculateLocalSpace(
        centerLat: Double,
        centerLng: Double,
        birthDateTime: LocalDateTime? = null,
        birthTimezone: String = "UTC",
        locationName: String? = null
    ): LocalSpaceResult {
        
        // Validate inputs
        if (centerLat.isNaN() || centerLng.isNaN() || centerLat !in -90.0..90.0 || centerLng !in -180.0..180.0) {
            return LocalSpaceResult(
                centerLatitude = if (centerLat.isNaN()) 0.0 else centerLat.coerceIn(-90.0, 90.0),
                centerLongitude = if (centerLng.isNaN()) 0.0 else centerLng.coerceIn(-180.0, 180.0),
                centerLocationName = locationName,
                lines = emptyList(),
                centerInfo = LocalSpaceCenterInfo(null, null, null, null)
            )
        }
        
        // Convert to astronomy Time
        val time = try {
            birthDateTime?.let {
                val zoneId = java.time.ZoneId.of(birthTimezone)
                val zonedDateTime = it.atZone(zoneId)
                val utcInstant = zonedDateTime.toInstant()
                val utcDateTime = LocalDateTime.ofInstant(utcInstant, ZoneOffset.UTC)
                
                Time(
                    utcDateTime.year,
                    utcDateTime.monthValue,
                    utcDateTime.dayOfMonth,
                    utcDateTime.hour,
                    utcDateTime.minute,
                    utcDateTime.second.toDouble()
                )
            } ?: Time(2000, 1, 1, 12, 0, 0.0)
        } catch (_: Exception) {
            Time(2000, 1, 1, 12, 0, 0.0)
        }

        // Create observer at center point
        val observer = Observer(centerLat, centerLng, 0.0)

        // Calculate Local Space lines for each planet
        val lines = PLANETS.mapNotNull { body ->
            calculateLocalSpaceLine(body, time, observer, centerLat, centerLng)
        }

        // Find planets at key points (zenith, nadir, rising, setting)
        val centerInfo = findCenterInfo(lines)

        return LocalSpaceResult(
            centerLatitude = centerLat,
            centerLongitude = centerLng,
            centerLocationName = locationName,
            lines = lines,
            centerInfo = centerInfo
        )
    }

    /**
     * Calculate Local Space line for a single planet
     * Calculates azimuth and altitude from equatorial coordinates (RA/Dec)
     */
    private fun calculateLocalSpaceLine(
        body: Body,
        time: Time,
        observer: Observer,
        centerLat: Double,
        centerLng: Double,
        lineDistanceKm: Double = 100.0
    ): LocalSpaceLine? {
        return try {
            val planetName = getPlanetName(body)
            
            // Get equatorial coordinates
            val equator = equator(body, time, observer, EquatorEpoch.OfDate, Aberration.Corrected)
            
            // Calculate Local Sidereal Time
            val lst = siderealTime(time) + centerLng / 15.0 // Add longitude offset
            
            // Calculate altitude and azimuth from RA/Dec
            val (azimuth, altitude) = calculateHorizontalCoordinates(
                raHours = equator.ra,
                decDegrees = equator.dec,
                latDegrees = centerLat,
                lstHours = lst
            )
            
            LocalSpaceLine(
                planet = planetName,
                azimuthDegrees = azimuth,
                altitudeDegrees = altitude,
                color = PlanetColors.getColor(planetName),
                isAboveHorizon = altitude > 0,
                distanceKm = lineDistanceKm
            )
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Calculate horizontal coordinates (azimuth and altitude) from equatorial coordinates
     * Uses standard spherical astronomy formulas
     * 
     * @param raHours Right Ascension in hours (0-24)
     * @param decDegrees Declination in degrees (-90 to +90)
     * @param latDegrees Observer latitude in degrees (-90 to +90)
     * @param lstHours Local Sidereal Time in hours (0-24)
     * @return Pair of (azimuth in degrees 0-360, altitude in degrees -90 to +90)
     *         Azimuth: 0=North, 90=East, 180°=South, 270°=West
     */
    private fun calculateHorizontalCoordinates(
        raHours: Double,
        decDegrees: Double,
        latDegrees: Double,
        lstHours: Double
    ): Pair<Double, Double> {
        // Convert to radians
        val raRad = Math.toRadians(raHours * 15.0)  // RA to degrees then radians
        val decRad = Math.toRadians(decDegrees)
        val latRad = Math.toRadians(latDegrees)
        
        // Calculate Hour Angle
        var haHours = lstHours - raHours
        // Normalize to -12 to +12
        while (haHours > 12.0) haHours -= 24.0
        while (haHours < -12.0) haHours += 24.0
        val haRad = Math.toRadians(haHours * 15.0)
        
        // Calculate altitude
        val sinAlt = sin(decRad) * sin(latRad) + cos(decRad) * cos(latRad) * cos(haRad)
        val altitude = Math.toDegrees(asin(sinAlt.coerceIn(-1.0, 1.0)))
        
        // Calculate azimuth - guard against division by zero when object is at zenith/nadir
        val cosAlt = cos(Math.toRadians(altitude))
        val azimuth: Double
        if (abs(cosAlt) < 1e-10) {
            // Object is directly overhead or underfoot - azimuth is undefined, use 0° (North)
            azimuth = 0.0
        } else {
            val sinAz = -cos(decRad) * sin(haRad) / cosAlt
            val cosAz = (sin(decRad) - sin(latRad) * sinAlt) / (cos(latRad) * cosAlt)
            azimuth = Math.toDegrees(atan2(sinAz, cosAz))
        }
        
        var resultAz = azimuth
        // Convert to compass azimuth (0=North, clockwise)
        // Standard astronomical azimuth: 0=South, 90=West, etc. (different convention)
        // Our formula gives 0=South, so convert to compass
        resultAz = 180.0 - resultAz
        if (resultAz < 0) resultAz += 360.0
        if (resultAz >= 360.0) resultAz -= 360.0
        
        // Final validation - ensure no NaN/Infinity leaks out
        val safeAzimuth = if (resultAz.isFinite()) resultAz else 0.0
        val safeAltitude = if (altitude.isFinite()) altitude.coerceIn(-90.0, 90.0) else 0.0
        
        return Pair(safeAzimuth, safeAltitude)
    }

    /**
     * Find planets at cardinal points (zenith/MC, nadir/IC, rising/AC, setting/DC)
     */
    private fun findCenterInfo(lines: List<LocalSpaceLine>): LocalSpaceCenterInfo {
        // Zenith = highest altitude (closest to 90°)
        val zenithPlanet = lines.maxByOrNull { it.altitudeDegrees }?.planet
        
        // Nadir = lowest altitude (most negative)
        val nadirPlanet = lines.minByOrNull { it.altitudeDegrees }?.planet
        
        // Rising = closest to East (90°) with positive altitude change
        val risingPlanet = lines.minByOrNull { 
            angularDistance(it.azimuthDegrees, 90.0) 
        }?.takeIf { it.isAboveHorizon }?.planet
        
        // Setting = closest to West (270°) 
        val settingPlanet = lines.minByOrNull { 
            angularDistance(it.azimuthDegrees, 270.0) 
        }?.takeIf { it.isAboveHorizon }?.planet

        return LocalSpaceCenterInfo(
            zenithPlanet = zenithPlanet,
            nadirPlanet = nadirPlanet,
            risingPlanet = risingPlanet,
            settingPlanet = settingPlanet
        )
    }

    /**
     * Calculate angular distance between two azimuths
     */
    private fun angularDistance(azimuth1: Double, azimuth2: Double): Double {
        val diff = abs(azimuth1 - azimuth2)
        return min(diff, 360.0 - diff)
    }

    /**
     * Analyze a specific direction from the center point
     * Find which planets are within orb of that direction
     */
    fun analyzeDirection(
        result: LocalSpaceResult,
        targetAzimuth: Double,
        maxOrbDegrees: Double = 10.0
    ): LocalSpaceDirectionAnalysis {
        
        val nearbyLines = result.lines.mapNotNull { line ->
            val angularDist = angularDistance(line.azimuthDegrees, targetAzimuth)
            if (angularDist <= maxOrbDegrees) {
                LocalSpaceProximity(
                    line = line,
                    angularDistance = angularDist,
                    influenceLevel = LocalSpaceCalculatorHelper.getInfluenceLevel(angularDist),
                    isWithinOrb = true
                )
            } else null
        }.sortedBy { it.angularDistance }

        val strongestPlanet = nearbyLines.firstOrNull()?.line?.planet
        val targetDirection = CardinalDirection.fromAzimuth(targetAzimuth)
        
        val summary = generateDirectionSummary(nearbyLines, targetDirection, targetAzimuth)

        return LocalSpaceDirectionAnalysis(
            targetAzimuth = targetAzimuth,
            targetDirection = targetDirection,
            nearbyLines = nearbyLines,
            strongestPlanet = strongestPlanet,
            summary = summary
        )
    }

    /**
     * Generate summary text for a direction analysis
     */
    private fun generateDirectionSummary(
        nearbyLines: List<LocalSpaceProximity>,
        direction: CardinalDirection,
        azimuth: Double
    ): String {
        val sb = StringBuilder()
        
        sb.append("Looking ${direction.displayName} (${azimuth.toInt()}°)\n\n")
        
        if (nearbyLines.isEmpty()) {
            sb.append("No major planetary lines within 10° of this direction.")
        } else {
            val exactLines = nearbyLines.filter { it.influenceLevel == LocalInfluenceLevel.EXACT }
            val strongLines = nearbyLines.filter { it.influenceLevel == LocalInfluenceLevel.STRONG }
            
            when {
                exactLines.isNotEmpty() -> {
                    sb.append("Strong planetary influence!")
                    exactLines.take(2).forEach { prox ->
                        val line = prox.line
                        sb.append("\n• ${line.planet} within ${prox.angularDistance.toInt()}°")
                        sb.append(" - ${LocalSpaceInterpretations.getShortMeaning(line.planet)}")
                    }
                }
                strongLines.isNotEmpty() -> {
                    sb.append("Noticeable influence:")
                    strongLines.take(2).forEach { prox ->
                        val line = prox.line
                        sb.append("\n• ${line.planet} at ${prox.angularDistance.toInt()}° orb")
                    }
                }
                else -> {
                    sb.append("Mild influences:")
                    nearbyLines.take(2).forEach { prox ->
                        sb.append("\n• ${prox.line.planet}")
                    }
                }
            }
        }
        
        return sb.toString()
    }

    /**
     * Get cardinal direction label for an azimuth
     */
    fun getDirectionLabel(azimuth: Double): String {
        val direction = CardinalDirection.fromAzimuth(azimuth)
        val deviation = (azimuth - direction.degrees).toInt()
        return if (deviation == 0) {
            direction.displayName
        } else {
            "${direction.displayName} ${if (deviation > 0) "+" else ""}$deviation°"
        }
    }

    /**
     * Get all planets within a direction cone (e.g., "what's east of me?")
     */
    fun getPlanetsInDirection(
        result: LocalSpaceResult,
        direction: CardinalDirection,
        orbDegrees: Double = 15.0
    ): List<LocalSpaceProximity> {
        return analyzeDirection(result, direction.degrees, orbDegrees).nearbyLines
    }

    /**
     * Get the primary compass directions with their planetary influences
     */
    fun getCardinalDirections(result: LocalSpaceResult): Map<CardinalDirection, List<LocalSpaceProximity>> {
        return CardinalDirection.entries.associateWith { direction ->
            getPlanetsInDirection(result, direction, 22.5) // 22.5° covers the octant
        }
    }

    private fun getPlanetName(body: Body): String {
        return when (body) {
            Body.Sun -> "Sun"
            Body.Moon -> "Moon"
            Body.Mercury -> "Mercury"
            Body.Venus -> "Venus"
            Body.Mars -> "Mars"
            Body.Jupiter -> "Jupiter"
            Body.Saturn -> "Saturn"
            Body.Uranus -> "Uranus"
            Body.Neptune -> "Neptune"
            Body.Pluto -> "Pluto"
            else -> body.name
        }
    }
}

/**
 * Helper functions for Local Space calculations
 * (duplicate of object in models file for service use)
 */
private object LocalSpaceCalculatorHelper {
    private const val EXACT_ORB = 2.5
    private const val STRONG_ORB = 5.0
    private const val MODERATE_ORB = 10.0

    fun getInfluenceLevel(angularDistance: Double): LocalInfluenceLevel {
        return when {
            angularDistance <= EXACT_ORB -> LocalInfluenceLevel.EXACT
            angularDistance <= STRONG_ORB -> LocalInfluenceLevel.STRONG
            angularDistance <= MODERATE_ORB -> LocalInfluenceLevel.MODERATE
            else -> LocalInfluenceLevel.WEAK
        }
    }
}
