package com.julesmeister.orbitandchill.service.housesystem

import com.julesmeister.orbitandchill.data.HousePosition

/**
 * Determine which house a planet is in based on its ecliptic longitude
 */
fun determineHouse(planetLongitude: Double, houses: List<HousePosition>): Int {
    for (i in 0 until 12) {
        val currentHouse = houses[i]
        val nextHouse = houses[(i + 1) % 12]

        val houseStart = currentHouse.cusp
        val houseEnd = nextHouse.cusp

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

    return 1
}
