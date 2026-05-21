package com.julesmeister.orbitandchill.service.housesystem

import kotlin.math.*

/**
 * Placidus house cusp calculation using iterative algorithm
 *
 * The Placidus system divides the SEMI-ARC (time from horizon to meridian)
 * into proportional parts. For each intermediate cusp, we find the ecliptic
 * point whose position in its diurnal arc matches the target fraction.
 */

/**
 * Calculate Placidus house cusp using iterative method
 *
 * @param startAngle Starting cardinal angle (MC or ASC) in degrees
 * @param endAngle Ending cardinal angle in degrees
 * @param latitude Geographic latitude in degrees
 * @param obliquity Obliquity of ecliptic in degrees
 * @param fraction Fraction of semi-arc (1/3 or 2/3)
 * @return Ecliptic longitude of the intermediate cusp in degrees
 */
fun calculatePlacidusIntermediateCusp(
    startAngle: Double,
    endAngle: Double,
    latitude: Double,
    obliquity: Double,
    fraction: Double
): Double {
    val oblRad = Math.toRadians(obliquity)
    val latRad = Math.toRadians(latitude)

    val startRA = eclipticToRA(startAngle, oblRad)
    var endRA = eclipticToRA(endAngle, oblRad)

    if (endRA < startRA) endRA += 360.0

    val raArc = endRA - startRA
    var lon = startAngle + (endAngle - startAngle) * fraction
    if (lon < 0) lon += 360.0
    if (lon >= 360.0) lon -= 360.0

    for (iteration in 0 until 50) {
        val currentRA = eclipticToRA(lon, oblRad)
        val currentDecl = eclipticToDeclination(lon, oblRad)
        val currentSemiArc = calculateSemiArc(currentDecl, latitude)

        var timeFromStart = currentRA - startRA
        if (timeFromStart < 0) timeFromStart += 360.0

        val targetTime = currentSemiArc * fraction
        var error = timeFromStart - targetTime
        if (error > 180) error -= 360.0
        if (error < -180) error += 360.0

        lon -= error * 0.5
        lon = ((lon % 360.0) + 360.0) % 360.0

        if (abs(error) < 0.0001) break
    }

    return lon
}
