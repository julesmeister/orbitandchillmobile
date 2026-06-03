package com.julesmeister.orbitandchill.service.housesystem

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.HousePosition
import io.github.cosinekitty.astronomy.Time
import io.github.cosinekitty.astronomy.siderealTime
import kotlin.math.*

/**
 * Placidus house system calculation
 * Most commonly used house system in Western astrology
 * Implements the standard Munkasey Placidus iterative algorithm for precision
 */
fun calculatePlacidusHouses(astroTime: Time, latitude: Double, longitude: Double): HousesData {
    val gst = siderealTime(astroTime)
    val lst = (gst + longitude / 15) % 24
    val lstDegrees = lst * 15

    val T = astroTime.tt / 36525.0
    val obliquity = 23.439291111 - 0.01300416667 * T - 1.6388889e-7 * T * T + 5.0361111e-7 * T * T * T

    val ramc = lstDegrees % 360
    val ramcRad = Math.toRadians(ramc)
    val oblRad = Math.toRadians(obliquity)
    
    // Calculate MC
    val mcRad = atan2(sin(ramcRad), cos(ramcRad) * cos(oblRad))
    var mc = Math.toDegrees(mcRad)
    if (mc < 0) mc += 360

    // Calculate Ascendant
    val latRad = Math.toRadians(latitude)
    val ascRad = atan2(
        cos(ramcRad),
        -sin(ramcRad) * cos(oblRad) - tan(latRad) * sin(oblRad)
    )
    var asc = Math.toDegrees(ascRad)
    if (asc < 0) asc += 360

    val houseCusps = DoubleArray(12)
    houseCusps[0] = asc // House 1
    houseCusps[3] = (mc + 180) % 360 // House 4 (IC)
    houseCusps[6] = (asc + 180) % 360 // House 7 (DC)
    houseCusps[9] = mc // House 10

    // Calculate intermediate cusps using Munkasey Placidus iterative method
    val cusp11 = calculatePlacidusCusp(ramc, 30.0, 1.0 / 3.0, latRad, oblRad)
    val cusp12 = calculatePlacidusCusp(ramc, 60.0, 2.0 / 3.0, latRad, oblRad)
    val cusp2  = calculatePlacidusCusp(ramc, 120.0, 2.0 / 3.0, latRad, oblRad)
    val cusp3  = calculatePlacidusCusp(ramc, 150.0, 1.0 / 3.0, latRad, oblRad)

    houseCusps[10] = cusp11
    houseCusps[11] = cusp12
    houseCusps[1]  = cusp2
    houseCusps[2]  = cusp3

    // The remaining houses are the exact opposites (180 degrees offset) of the calculated houses
    houseCusps[4] = (cusp11 + 180) % 360 // House 5
    houseCusps[5] = (cusp12 + 180) % 360 // House 6
    houseCusps[7] = (cusp2 + 180) % 360  // House 8
    houseCusps[8] = (cusp3 + 180) % 360  // House 9

    val houses = houseCusps.mapIndexed { index, cusp ->
        HousePosition(
            number = index + 1,
            cusp = cusp,
            sign = SIGNS[floor(cusp / 30).toInt()]
        )
    }

    return HousesData(
        houses = houses,
        ascendant = asc,
        midheaven = mc
    )
}

/**
 * Calculates a single Placidus intermediate house cusp.
 * 
 * @param ramc Right Ascension of the Midheaven in degrees.
 * @param offset The angular offset from RAMC (30, 60, 120, or 150 degrees).
 * @param fraction The semi-arc fraction (1/3 or 2/3).
 * @param latRad Geographic latitude in radians.
 * @param oblRad Obliquity of the ecliptic in radians.
 */
private fun calculatePlacidusCusp(
    ramc: Double,
    offset: Double,
    fraction: Double,
    latRad: Double,
    oblRad: Double
): Double {
    var h = ramc + offset
    var lastH = h
    
    for (iteration in 0 until 100) {
        val hRad = Math.toRadians(h)
        val declRad = asin(sin(oblRad) * sin(hRad))
        
        val tanLatTanDecl = tan(latRad) * tan(declRad)
        val delta = if (tanLatTanDecl in -1.0..1.0) {
            asin(tanLatTanDecl)
        } else {
            0.0 // Handle poles or out-of-range cases gracefully
        }
        
        h = ramc + offset + fraction * Math.toDegrees(delta)
        
        if (abs(h - lastH) < 0.00001) {
            break
        }
        lastH = h
    }
    
    val finalHRad = Math.toRadians(h)
    val finalDeclRad = asin(sin(oblRad) * sin(finalHRad))
    
    val longitudeRad = atan2(
        sin(finalHRad) * cos(oblRad) + tan(finalDeclRad) * sin(oblRad),
        cos(finalHRad)
    )
    
    var cuspLong = Math.toDegrees(longitudeRad)
    if (cuspLong < 0) cuspLong += 360
    return cuspLong
}
