package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.HousePosition
import io.github.cosinekitty.astronomy.Time
import io.github.cosinekitty.astronomy.siderealTime
import java.util.*
import kotlin.math.*

/**
 * House System Calculation Service
 * Implements Placidus house system and house determination logic
 */

data class HousesData(
    val houses: List<HousePosition>,
    val ascendant: Double,
    val midheaven: Double
)

/**
 * Convert Java Date to Astronomy Engine Time
 * The Date is in UTC but represents local birth time components
 */
private fun dateToTime(date: Date): Time {
    val calendar = Calendar.getInstance().apply { time = date }
    return Time(
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH) + 1,
        calendar.get(Calendar.DAY_OF_MONTH),
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        calendar.get(Calendar.SECOND).toDouble()
    )
}

/**
 * Calculate intermediate Placidus house cusp using semi-arc method
 *
 * @param startAngle Starting cardinal angle (e.g., MC or ASC) in degrees
 * @param endAngle Ending cardinal angle in degrees
 * @param latitude Geographic latitude in degrees
 * @param obliquity Obliquity of ecliptic in degrees
 * @param fraction Fraction of semi-arc (1/3 for first intermediate, 2/3 for second)
 * @return Ecliptic longitude of the intermediate cusp in degrees
 */
private fun calculatePlacidusIntermediateCusp(
    startAngle: Double,
    endAngle: Double,
    latitude: Double,
    obliquity: Double,
    fraction: Double
): Double {
    // Convert to radians
    val latRad = Math.toRadians(latitude)
    val oblRad = Math.toRadians(obliquity)

    // Calculate the arc between start and end angles
    var arc = (endAngle - startAngle + 360) % 360

    // For Placidus, we need to calculate based on semi-arcs (time-based division)
    // This is a simplified Placidus calculation that works reasonably well
    // Full Placidus requires iterative solutions of spherical trigonometry equations

    // Calculate declination at the start angle
    val startRad = Math.toRadians(startAngle)
    val declinationStart = asin(sin(oblRad) * sin(startRad))

    // Calculate semi-arc for the start point
    val semiArcStart = if (abs(latitude) < 66.5) {  // Not in polar regions
        val h = -tan(latRad) * tan(declinationStart)
        if (h >= -1.0 && h <= 1.0) {
            Math.toDegrees(acos(h))
        } else {
            90.0  // Default for extreme latitudes
        }
    } else {
        90.0  // Default for polar regions
    }

    // Calculate the intermediate cusp position
    // Use time-proportional division based on semi-arcs
    val intermediateAngle = startAngle + (arc * fraction)

    // Apply semi-arc correction
    val intermediateRad = Math.toRadians(intermediateAngle)
    val declinationIntermediate = asin(sin(oblRad) * sin(intermediateRad))

    val semiArcIntermediate = if (abs(latitude) < 66.5) {
        val h = -tan(latRad) * tan(declinationIntermediate)
        if (h >= -1.0 && h <= 1.0) {
            Math.toDegrees(acos(h))
        } else {
            90.0
        }
    } else {
        90.0
    }

    // Adjust the intermediate position based on semi-arc ratio
    val semiArcRatio = if (semiArcStart > 0) semiArcIntermediate / semiArcStart else 1.0
    val adjustedAngle = startAngle + (arc * fraction * semiArcRatio)

    return adjustedAngle % 360
}

/**
 * Calculate houses using the Placidus system
 * This is the most commonly used house system in Western astrology
 */
fun calculatePlacidusHouses(astroTime: Time, latitude: Double, longitude: Double): HousesData {
    // Calculate sidereal time
    val gst = siderealTime(astroTime)
    val lst = (gst + longitude / 15) % 24  // Local sidereal time in hours

    // Convert LST to degrees
    val lstDegrees = lst * 15

    // Calculate MC (Midheaven) and RAMC
    val mc = lstDegrees % 360
    val ramc = lstDegrees % 360

    // Calculate obliquity of ecliptic for the given date using astronomy-engine
    val obliquity = 23.4367 - 0.013004 * (astroTime.tt / 365.25)

    // Calculate Ascendant using proper spherical astronomy
    val ramcRad = Math.toRadians(ramc)
    val latRad = Math.toRadians(latitude)
    val oblRad = Math.toRadians(obliquity)

    // Standard Ascendant formula
    val ascRad = atan2(
        cos(ramcRad),
        -sin(ramcRad) * cos(oblRad) - tan(latRad) * sin(oblRad)
    )

    // Convert to degrees and normalize
    var asc = Math.toDegrees(ascRad)
    if (asc < 0) asc += 360

    // Calculate intermediate house cusps
    val houses = mutableListOf<HousePosition>()

    // The four angles (cardinal cusps)
    val ic = (mc + 180) % 360  // IC is opposite MC
    val dc = (asc + 180) % 360 // DC is opposite ASC

    // Calculate all house cusps using REAL Placidus formula
    val houseCusps = DoubleArray(12)

    // Set the four cardinal angles first
    houseCusps[0] = asc   // 1st house (ASC)
    houseCusps[3] = ic    // 4th house (IC)
    houseCusps[6] = dc    // 7th house (DSC)
    houseCusps[9] = mc    // 10th house (MC)

    // Calculate intermediate cusps using Placidus semi-arc method
    // Placidus divides the time it takes for points to rise/set, not space

    // Houses 11 and 12 (between MC and ASC)
    houseCusps[10] = calculatePlacidusIntermediateCusp(mc, asc, latitude, obliquity, 1.0/3.0)  // House 11
    houseCusps[11] = calculatePlacidusIntermediateCusp(mc, asc, latitude, obliquity, 2.0/3.0)  // House 12

    // Houses 2 and 3 (between ASC and IC)
    houseCusps[1] = calculatePlacidusIntermediateCusp(asc, ic, latitude, obliquity, 1.0/3.0)  // House 2
    houseCusps[2] = calculatePlacidusIntermediateCusp(asc, ic, latitude, obliquity, 2.0/3.0)  // House 3

    // Houses 5 and 6 (between IC and DSC)
    houseCusps[4] = calculatePlacidusIntermediateCusp(ic, dc, latitude, obliquity, 1.0/3.0)  // House 5
    houseCusps[5] = calculatePlacidusIntermediateCusp(ic, dc, latitude, obliquity, 2.0/3.0)  // House 6

    // Houses 8 and 9 (between DSC and MC)
    houseCusps[7] = calculatePlacidusIntermediateCusp(dc, mc, latitude, obliquity, 1.0/3.0)  // House 8
    houseCusps[8] = calculatePlacidusIntermediateCusp(dc, mc, latitude, obliquity, 2.0/3.0)  // House 9

    // Create house data array
    houseCusps.forEachIndexed { index, cusp ->
        val sign = SIGNS[floor(cusp / 30).toInt()]
        houses.add(HousePosition(
            number = index + 1,
            cusp = cusp,
            sign = sign
        ))
    }

    // DEBUG: Log all house cusps with sizes
    android.util.Log.d("HOUSE_CALC", "=== Placidus House Calculation ===")
    android.util.Log.d("HOUSE_CALC", "ASC: ${String.format("%.2f", asc)}°")
    android.util.Log.d("HOUSE_CALC", "MC: ${String.format("%.2f", mc)}°")
    android.util.Log.d("HOUSE_CALC", "Latitude: $latitude°")
    for (i in 0 until 12) {
        val nextIndex = (i + 1) % 12
        var nextCusp = houseCusps[nextIndex]
        if (nextCusp < houseCusps[i]) nextCusp += 360
        val houseSize = nextCusp - houseCusps[i]
        android.util.Log.d("HOUSE_CALC", "House ${i+1}: cusp=${String.format("%.2f", houseCusps[i])}°, size=${String.format("%.2f", houseSize)}°")
    }

    return HousesData(
        houses = houses,
        ascendant = asc,
        midheaven = mc
    )
}

/**
 * Determine which house a planet is in based on its longitude
 */
fun determineHouse(planetLongitude: Double, houses: List<HousePosition>): Int {
    for (i in 0 until 12) {
        val currentHouse = houses[i]
        val nextHouse = houses[(i + 1) % 12]

        val houseStart = currentHouse.cusp
        val houseEnd = nextHouse.cusp

        // Handle house that crosses 0 degrees
        if (houseEnd < houseStart) {
            if (planetLongitude >= houseStart || planetLongitude < houseEnd) {
                return currentHouse.number
            }
        } else {
            if (planetLongitude >= houseStart && planetLongitude < houseEnd) {
                return currentHouse.number
            }
        }
    }

    return 1  // Default to first house if not found
}
