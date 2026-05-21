package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.service.housesystem.*

/**
 * House System Calculation Service
 * Re-exports from modular house system components for backward compatibility
 */

fun calculatePlacidusHouses(
    astroTime: io.github.cosinekitty.astronomy.Time,
    latitude: Double,
    longitude: Double
): com.julesmeister.orbitandchill.service.housesystem.HousesData {
    return com.julesmeister.orbitandchill.service.housesystem.calculatePlacidusHouses(
        astroTime, latitude, longitude
    )
}

fun determineHouse(
    planetLongitude: Double,
    houses: List<com.julesmeister.orbitandchill.data.HousePosition>
): Int {
    return com.julesmeister.orbitandchill.service.housesystem.determineHouse(
        planetLongitude, houses
    )
}
