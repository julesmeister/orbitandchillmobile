package com.julesmeister.orbitandchill.data

/**
 * Type definitions for astrological chart calculations
 */

data class PlanetPosition(
    val name: String,
    val longitude: Double,
    val sign: String,
    var house: Int,
    val retrograde: Boolean,
    // Equatorial coordinates for astrocartography
    val rightAscension: Double? = null,  // RA in hours
    val declination: Double? = null,     // Dec in degrees
    val distance: Double? = null,        // Distance in AU
    // Additional metadata for celestial points
    val isPlanet: Boolean = true,        // True for actual planets, false for calculated points
    val pointType: String = "planet",    // Type: planet, asteroid, centaur, node, arabicPart, apogee, angle
    val symbol: String? = null           // Astrological symbol
)

data class HousePosition(
    val number: Int,
    val cusp: Double,
    val sign: String
)

data class ChartAspect(
    val planet1: String,
    val planet2: String,
    val aspect: String,
    val angle: Double,
    val orb: Double,
    val color: String,
    val applying: Boolean
)

data class NatalChartData(
    val planets: List<PlanetPosition>,
    val houses: List<HousePosition>,
    val aspects: List<ChartAspect>,
    val ascendant: Double,
    val midheaven: Double
)

data class ChartMetadata(
    val name: String,
    val dateOfBirth: String,
    val timeOfBirth: String,
    val locationOfBirth: String,
    val coordinates: Coordinates,
    val generatedAt: String,
    val chartData: NatalChartData,
    val timeZone: String? = null,  // IANA timezone (e.g., "Asia/Manila")
    val utcOffset: Double? = null  // UTC offset in hours at time of birth
)

data class Coordinates(
    val lat: Double,
    val lon: Double
)
