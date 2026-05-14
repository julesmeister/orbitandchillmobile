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

data class AspectPattern(
    val name: String,              // "Grand Trine", "T-Square"
    val patternType: String,       // "grand_trine", "t_square"
    val element: String? = null,   // For Grand Trine: "Fire", "Earth", "Air", "Water"
    val quality: String? = null,   // For T-Square: "Cardinal", "Fixed", "Mutable"
    val planets: List<String>,     // All planets involved in the pattern
    val apexPlanet: String? = null, // For T-Square: the planet receiving the squares
    val strength: Double,          // 0.0-1.0 based on orb tightness
    val aspects: List<ChartAspect> // The specific aspects that form this pattern
)

data class NatalChartData(
    val planets: List<PlanetPosition>,
    val houses: List<HousePosition>,
    val aspects: List<ChartAspect>,
    val ascendant: Double,
    val midheaven: Double,
    val aspectPatterns: List<AspectPattern> = emptyList(), // Major aspect patterns (Grand Trines, T-Squares, etc.)
    val houseSystem: HouseSystemType = HouseSystemType.PLACIDUS,
    val chartSystem: ChartSystemType = ChartSystemType.PLACIDUS
)

enum class ChartSystemType(val displayName: String, val abbreviation: String) {
    PLACIDUS("Placidus", "PLAC"),
    DRACONIAN("Draconian", "DRAC"),
    VEDIC("Vedic", "VEDIC");

    fun next(): ChartSystemType {
        val entries = entries.toTypedArray()
        return entries[(this.ordinal + 1) % entries.size]
    }

    companion object {
        fun fromName(name: String): ChartSystemType {
            return entries.find { it.displayName.equals(name, ignoreCase = true) ||
                                  it.abbreviation.equals(name, ignoreCase = true) ||
                                  it.name.equals(name, ignoreCase = true) } ?: PLACIDUS
        }
    }
}

enum class HouseSystemType(val displayName: String, val abbreviation: String) {
    PLACIDUS("Placidus", "PLAC"),
    REGIOMONTANUS("Regiomontanus", "REG"),
    WHOLE_SIGN("Whole Sign", "WS"),
    KOCH("Koch", "KOCH"),
    EQUAL("Equal", "EQ"),
    CAMPANUS("Campanus", "CAMP"),
    MORINUS("Morinus", "MOR"),
    PORPHYRY("Porphyry", "PORP");

    companion object {
        fun fromName(name: String): HouseSystemType {
            return entries.find { it.displayName.equals(name, ignoreCase = true) ||
                                  it.abbreviation.equals(name, ignoreCase = true) ||
                                  it.name.equals(name, ignoreCase = true) } ?: PLACIDUS
        }
    }
}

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
