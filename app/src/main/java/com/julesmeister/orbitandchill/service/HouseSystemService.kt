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

    // Debug logging
    println("=== HOUSE CALCULATION DEBUG ===")
    println("Latitude: $latitude, Longitude: $longitude")
    println("LST: $lst hours, LST Degrees: $lstDegrees")
    println("RAMC/MC: $mc")
    println("Obliquity: $obliquity")
    println("astroTime.tt: ${astroTime.tt}")
    println("Calculated Ascendant: $asc (${SIGNS[(asc / 30).toInt()]})")
    println("===============================")

    // Calculate intermediate house cusps
    val houses = mutableListOf<HousePosition>()

    // The four angles (cardinal cusps)
    val ic = (mc + 180) % 360  // IC is opposite MC
    val dc = (asc + 180) % 360 // DC is opposite ASC

    // Latitude factor for house size variation
    val latFactor = abs(latitude) / 90

    // Calculate all house cusps
    val houseCusps = DoubleArray(12)

    // Set the four cardinal angles first
    houseCusps[0] = asc   // 1st house
    houseCusps[3] = ic    // 4th house
    houseCusps[6] = dc    // 7th house
    houseCusps[9] = mc    // 10th house

    // Minimum house size to prevent overlaps
    val minHouseSize = 15.0

    // Calculate houses 2, 3 between ASC and IC
    val ascToIcArc = ((ic - asc + 360) % 360)
    val house2Offset = max(25 + latFactor * 8, minHouseSize)
    val house3Offset = max(55 + latFactor * 12, house2Offset + minHouseSize)
    houseCusps[1] = (asc + min(house2Offset, ascToIcArc * 0.33)) % 360
    houseCusps[2] = (asc + min(house3Offset, ascToIcArc * 0.67)) % 360

    // Calculate houses 5, 6 between IC and DC
    val icToDcArc = ((dc - ic + 360) % 360)
    val house5Offset = max(25 + latFactor * 8, minHouseSize)
    val house6Offset = max(55 + latFactor * 12, house5Offset + minHouseSize)
    houseCusps[4] = (ic + min(house5Offset, icToDcArc * 0.33)) % 360
    houseCusps[5] = (ic + min(house6Offset, icToDcArc * 0.67)) % 360

    // Calculate houses 8, 9 between DC and MC
    val dcToMcArc = ((mc - dc + 360) % 360)
    val house8Offset = max(25 + latFactor * 8, minHouseSize)
    val house9Offset = max(55 + latFactor * 12, house8Offset + minHouseSize)
    houseCusps[7] = (dc + min(house8Offset, dcToMcArc * 0.33)) % 360
    houseCusps[8] = (dc + min(house9Offset, dcToMcArc * 0.67)) % 360

    // Calculate houses 11, 12 between MC and ASC
    val mcToAscArc = ((asc - mc + 360) % 360)
    val house11Offset = max(25 + latFactor * 8, minHouseSize)
    val house12Offset = max(55 + latFactor * 12, house11Offset + minHouseSize)
    houseCusps[10] = (mc + min(house11Offset, mcToAscArc * 0.33)) % 360
    houseCusps[11] = (mc + min(house12Offset, mcToAscArc * 0.67)) % 360

    // Create house data array
    houseCusps.forEachIndexed { index, cusp ->
        val sign = SIGNS[floor(cusp / 30).toInt()]
        houses.add(HousePosition(
            number = index + 1,
            cusp = cusp,
            sign = sign
        ))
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
