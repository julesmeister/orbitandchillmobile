package com.julesmeister.orbitandchill.data

import androidx.compose.ui.graphics.Color

/**
 * Paran (Paranatellonta) - intersection of two planetary lines
 * Represents powerful combined planetary energy at a specific latitude
 */
data class Paran(
    val planet1: String,
    val planet2: String,
    val crossingType: ParanType,
    val latitude: Double,
    val longitude: Double?,
    val combinedEnergy: String,
    val strength: ParanStrength
)

enum class ParanType {
    MC_AC,    // Meridian crosses Ascendant - career meets identity
    MC_DC,    // Meridian crosses Descendant - career meets relationships
    IC_AC,    // IC crosses Ascendant - home meets identity
    IC_DC,    // IC crosses Descendant - home meets relationships
    AC_AC,    // Two Ascendants cross - identity fusion
    DC_DC,    // Two Descendants cross - relationship fusion
    AC_DC     // Ascendant crosses Descendant - self meets other
}

enum class ParanStrength {
    MAJOR,    // Sun, Moon, major planets involved
    MINOR     // Other planetary combinations
}

/**
 * Result of analyzing a clicked/tapped location on the map
 */
data class LocationAnalysis(
    val clickedLat: Double,
    val clickedLng: Double,
    val nearbyLines: List<LineProximityResult>,
    val paransWithinOrb: List<ParanProximity>,
    val closestParan: ParanProximity?,
    val summary: String
)

/**
 * Distance from a point to a planetary line
 */
data class LineProximityResult(
    val planet: String,
    val lineType: AstroLineType,
    val distanceKm: Double,
    val distanceMiles: Double,
    val closestPoint: AstroLinePoint,
    val isWithinOrb: Boolean,  // Within ~200-250 miles
    val influenceLevel: InfluenceLevel
)

enum class InfluenceLevel {
    DIRECT,    // Very close (< 75 miles)
    STRONG,  // Within orb (75-175 miles)
    MODERATE, // Noticeable (175-300 miles)
    WEAK,    // Distant influence (300-500 miles)
    DISTANT  // Minimal influence (> 500 miles)
}

/**
 * Paran proximity to a clicked location
 */
data class ParanProximity(
    val paran: Paran,
    val distanceKm: Double,
    val distanceMiles: Double,
    val isWithinOrb: Boolean  // Within ~70-75 miles
)

/**
 * Extended astrocartography result with parans
 */
data class AstrocartographyResultExtended(
    val birthLatitude: Double,
    val birthLongitude: Double,
    val planets: List<PlanetaryAstroData>,
    val parans: List<Paran>,
    val calculatedAt: Long = System.currentTimeMillis()
)

/**
 * Helper functions for influence levels
 */
object InfluenceCalculator {
    fun getInfluenceLevel(distanceKm: Double): InfluenceLevel {
        return when {
            distanceKm < 120 -> InfluenceLevel.DIRECT      // ~75 miles
            distanceKm < 280 -> InfluenceLevel.STRONG      // ~175 miles
            distanceKm < 480 -> InfluenceLevel.MODERATE     // ~300 miles
            distanceKm < 800 -> InfluenceLevel.WEAK         // ~500 miles
            else -> InfluenceLevel.DISTANT
        }
    }

    fun isWithinLineOrb(distanceKm: Double): Boolean = distanceKm < 400  // ~250 miles
    fun isWithinParanOrb(distanceKm: Double): Boolean = distanceKm < 120  // ~75 miles

    fun kmToMiles(km: Double): Double = km * 0.621371
}

/**
 * Paran interpretation helper
 */
object ParanInterpretations {
    fun getInterpretation(planet1: String, planet2: String, type: ParanType): String {
        val combo = when {
            (planet1 == "Sun" && planet2 == "Moon") || (planet1 == "Moon" && planet2 == "Sun") ->
                "Integration of conscious will and emotional needs. Authentic self-expression."
            (planet1 == "Venus" && planet2 == "Jupiter") || (planet1 == "Jupiter" && planet2 == "Venus") ->
                "Exceptional luck in love and abundance. Harmonious expansion."
            (planet1 == "Saturn" && planet2 == "Mars") || (planet1 == "Mars" && planet2 == "Saturn") ->
                "Disciplined action meets obstacles. Hard work required but significant achievement possible."
            (planet1 == "Mercury" && planet2 == "Uranus") || (planet1 == "Uranus" && planet2 == "Mercury") ->
                "Brilliant insights and innovative communication. Mental breakthroughs."
            (planet1 == "Sun" && planet2 == "Jupiter") || (planet1 == "Jupiter" && planet2 == "Sun") ->
                "Expansion of self and abundant opportunities. Fortunate and optimistic energy."
            else -> "Combined influence of ${planet1} and ${planet2} energies."
        }

        val typeDesc = when (type) {
            ParanType.MC_AC -> "Career success meets personal identity. Be authentic in your public life."
            ParanType.MC_DC -> "Professional success through partnerships. Collaborate for career growth."
            ParanType.IC_AC -> "Home life supports who you truly are. Safe space for self-expression."
            ParanType.IC_DC -> "Family connections influence relationships. Home base affects partnerships."
            ParanType.AC_AC -> "Strong identity presence. Know who you are in this place."
            ParanType.DC_DC -> "Relationship focus. Important partnerships form or transform here."
            ParanType.AC_DC -> "Balance between self and others. Learn to give and receive."
        }

        return "$combo $typeDesc"
    }

    fun getCrossingTypeName(type: ParanType): String {
        return when (type) {
            ParanType.MC_AC -> "MC-AC (Career & Identity)"
            ParanType.MC_DC -> "MC-DC (Career & Partnerships)"
            ParanType.IC_AC -> "IC-AC (Home & Identity)"
            ParanType.IC_DC -> "IC-DC (Home & Partnerships)"
            ParanType.AC_AC -> "AC-AC (Double Identity)"
            ParanType.DC_DC -> "DC-DC (Double Relationships)"
            ParanType.AC_DC -> "AC-DC (Self & Other)"
        }
    }
}
