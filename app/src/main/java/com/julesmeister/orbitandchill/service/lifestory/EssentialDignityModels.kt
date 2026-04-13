package com.julesmeister.orbitandchill.service.lifestory

/**
 * Essential Dignity Data Models
 * 
 * Data classes for the traditional Hellenistic/Medieval dignity scoring system.
 * These models support the complete dignity calculations including:
 * - Domicile (Rulership): +5
 * - Exaltation: +4  
 * - Triplicity Lord: +3
 * - Terms/Bounds: +3
 * - Decan/Face: +1
 * - Detriment: -5
 * - Fall: -4
 */

/**
 * Complete dignity analysis result for a chart
 */
data class DignityAnalysis(
    val planetDignities: List<PlanetDignity>,
    val mostDignifiedPlanet: PlanetDignity?,
    val mostChallengedPlanet: PlanetDignity?,
    val dignitySummary: String,
    val predictiveAdvice: String
)

/**
 * Individual planet dignity assessment
 */
data class PlanetDignity(
    val planet: String,
    val sign: String,
    val degree: Double,
    val totalScore: Int,
    val dignities: List<IndividualDignity>,
    val debilities: List<IndividualDignity>,
    val strengthInterpretation: String
)

/**
 * Single dignity/debility entry
 */
data class IndividualDignity(
    val type: DignityType,
    val score: Int,
    val description: String
)

enum class DignityType {
    DOMICILE,           // +5: Planet in its home sign
    EXALTATION,         // +4: Planet at peak strength
    TRIPLICITY_DAY,     // +3: Day triplicity lord
    TRIPLICITY_NIGHT,   // +3: Night triplicity lord
    TERM,               // +3: In own terms/bounds (degree-based)
    FACE,               // +1: Decan ruler
    DETRIMENT,          // -5: Opposite of domicile
    FALL                // -4: Opposite of exaltation
}

/**
 * Triplicity rulers for an element (Dorotheus system)
 */
data class TripleRulers(
    val dayRuler: String,
    val nightRuler: String,
    val participating: String
)

/**
 * Term/bounds ruler for specific degree ranges (Egyptian system)
 */
data class TermRuler(
    val startDegree: Double,
    val endDegree: Double,
    val ruler: String
)
