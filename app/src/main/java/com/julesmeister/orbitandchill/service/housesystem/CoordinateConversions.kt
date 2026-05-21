package com.julesmeister.orbitandchill.service.housesystem

import kotlin.math.*

/**
 * Coordinate conversion utilities for house system calculations
 * Converts between ecliptic longitude and equatorial coordinates (RA/Declination)
 */

/**
 * Convert ecliptic longitude to Right Ascension
 */
fun eclipticToRA(longitude: Double, obliquity: Double): Double {
    val lonRad = Math.toRadians(longitude)
    val ra = atan2(sin(lonRad) * cos(obliquity), cos(lonRad))
    var raDeg = Math.toDegrees(ra)
    if (raDeg < 0) raDeg += 360.0
    return raDeg
}

/**
 * Convert ecliptic longitude to Declination
 */
fun eclipticToDeclination(longitude: Double, obliquity: Double): Double {
    val lonRad = Math.toRadians(longitude)
    return Math.toDegrees(asin(sin(obliquity) * sin(lonRad)))
}

/**
 * Calculate semi-arc (time from rising to culmination)
 * Returns the diurnal semi-arc in degrees of RA
 */
fun calculateSemiArc(declination: Double, latitude: Double): Double {
    val latRad = Math.toRadians(latitude)
    val declRad = Math.toRadians(declination)

    val cosH = -tan(latRad) * tan(declRad)

    return if (cosH in -1.0..1.0) {
        Math.toDegrees(acos(cosH))
    } else {
        90.0 // Circumpolar case
    }
}
