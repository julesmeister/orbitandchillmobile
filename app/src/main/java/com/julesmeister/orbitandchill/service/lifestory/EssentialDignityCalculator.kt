package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person

/**
 * Essential Dignity Calculator
 * 
 * Implements the complete traditional Hellenistic/Medieval dignity scoring system:
 * - Domicile (Rulership): +5
 * - Exaltation: +4  
 * - Triplicity Lord: +3
 * - Terms/Bounds: +3
 * - Decan/Face: +1
 * - Detriment: -5
 * - Fall: -4
 * 
 * Based on the "Table of Essential Dignities and Debilities" shown in traditional texts.
 * Used for assessing planetary strength and predictive outcomes.
 */
object EssentialDignityCalculator {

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
        DOMICILE, EXALTATION, TRIPLICITY_DAY, TRIPLICITY_NIGHT, 
        TERM, FACE, DETRIMENT, FALL
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // DOMICILE MAP (Rulership) - Planet in its home sign: +5
    // ═════════════════════════════════════════════════════════════════════════════
    private val domicileMap = mapOf(
        "Sun" to listOf("Leo"),
        "Moon" to listOf("Cancer"),
        "Mercury" to listOf("Gemini", "Virgo"),
        "Venus" to listOf("Taurus", "Libra"),
        "Mars" to listOf("Aries", "Scorpio"),
        "Jupiter" to listOf("Sagittarius", "Pisces"),
        "Saturn" to listOf("Capricorn", "Aquarius")
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // EXALTATION MAP - Planet at peak strength: +4
    // ═════════════════════════════════════════════════════════════════════════════
    private val exaltationMap = mapOf(
        "Sun" to "Aries",
        "Moon" to "Taurus",
        "Mercury" to "Virgo",
        "Venus" to "Pisces",
        "Mars" to "Capricorn",
        "Jupiter" to "Cancer",
        "Saturn" to "Libra"
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // TRIPLICITY LORDS (Dorotheus system)
    // Each element has Day, Night, and Participating rulers: +3 each
    // ═════════════════════════════════════════════════════════════════════════════
    private val triplicityMap = mapOf(
        "Fire" to TripleRulers("Sun", "Jupiter", "Saturn"),
        "Earth" to TripleRulers("Venus", "Moon", "Mars"),
        "Air" to TripleRulers("Saturn", "Mercury", "Jupiter"),
        "Water" to TripleRulers("Venus", "Mars", "Moon")
    )

    data class TripleRulers(
        val dayRuler: String,
        val nightRuler: String,
        val participating: String
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // TERMS/BOUNDS (Egyptian system) - Degree-specific rulerships: +3
    // Based on Ptolemy's Egyptian terms
    // ═════════════════════════════════════════════════════════════════════════════
    private val termsMap = mapOf(
        "Aries" to listOf(
            TermRuler(0.0, 6.0, "Jupiter"),
            TermRuler(6.0, 12.0, "Venus"),
            TermRuler(12.0, 20.0, "Mercury"),
            TermRuler(20.0, 25.0, "Mars"),
            TermRuler(25.0, 30.0, "Saturn")
        ),
        "Taurus" to listOf(
            TermRuler(0.0, 8.0, "Venus"),
            TermRuler(8.0, 14.0, "Mercury"),
            TermRuler(14.0, 22.0, "Jupiter"),
            TermRuler(22.0, 27.0, "Saturn"),
            TermRuler(27.0, 30.0, "Mars")
        ),
        "Gemini" to listOf(
            TermRuler(0.0, 6.0, "Mercury"),
            TermRuler(6.0, 12.0, "Jupiter"),
            TermRuler(12.0, 17.0, "Venus"),
            TermRuler(17.0, 24.0, "Mars"),
            TermRuler(24.0, 30.0, "Saturn")
        ),
        "Cancer" to listOf(
            TermRuler(0.0, 7.0, "Mars"),
            TermRuler(7.0, 13.0, "Venus"),
            TermRuler(13.0, 19.0, "Mercury"),
            TermRuler(19.0, 26.0, "Jupiter"),
            TermRuler(26.0, 30.0, "Saturn")
        ),
        "Leo" to listOf(
            TermRuler(0.0, 6.0, "Jupiter"),
            TermRuler(6.0, 11.0, "Venus"),
            TermRuler(11.0, 18.0, "Saturn"),
            TermRuler(18.0, 24.0, "Mercury"),
            TermRuler(24.0, 30.0, "Mars")
        ),
        "Virgo" to listOf(
            TermRuler(0.0, 7.0, "Mercury"),
            TermRuler(7.0, 13.0, "Venus"),
            TermRuler(13.0, 18.0, "Jupiter"),
            TermRuler(18.0, 24.0, "Mars"),
            TermRuler(24.0, 30.0, "Saturn")
        ),
        "Libra" to listOf(
            TermRuler(0.0, 6.0, "Saturn"),
            TermRuler(6.0, 14.0, "Venus"),
            TermRuler(14.0, 21.0, "Jupiter"),
            TermRuler(21.0, 28.0, "Mercury"),
            TermRuler(28.0, 30.0, "Mars")
        ),
        "Scorpio" to listOf(
            TermRuler(0.0, 7.0, "Mars"),
            TermRuler(7.0, 11.0, "Venus"),
            TermRuler(11.0, 18.0, "Mercury"),
            TermRuler(18.0, 24.0, "Jupiter"),
            TermRuler(24.0, 30.0, "Saturn")
        ),
        "Sagittarius" to listOf(
            TermRuler(0.0, 12.0, "Jupiter"),
            TermRuler(12.0, 17.0, "Venus"),
            TermRuler(17.0, 21.0, "Mercury"),
            TermRuler(21.0, 26.0, "Mars"),
            TermRuler(26.0, 30.0, "Saturn")
        ),
        "Capricorn" to listOf(
            TermRuler(0.0, 7.0, "Mercury"),
            TermRuler(7.0, 14.0, "Jupiter"),
            TermRuler(14.0, 22.0, "Venus"),
            TermRuler(22.0, 26.0, "Saturn"),
            TermRuler(26.0, 30.0, "Mars")
        ),
        "Aquarius" to listOf(
            TermRuler(0.0, 7.0, "Mercury"),
            TermRuler(7.0, 13.0, "Venus"),
            TermRuler(13.0, 20.0, "Jupiter"),
            TermRuler(20.0, 25.0, "Mars"),
            TermRuler(25.0, 30.0, "Saturn")
        ),
        "Pisces" to listOf(
            TermRuler(0.0, 12.0, "Venus"),
            TermRuler(12.0, 16.0, "Jupiter"),
            TermRuler(16.0, 19.0, "Mercury"),
            TermRuler(19.0, 28.0, "Mars"),
            TermRuler(28.0, 30.0, "Saturn")
        )
    )

    data class TermRuler(
        val startDegree: Double,
        val endDegree: Double,
        val ruler: String
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // DECAN/FACES (Hindu system) - 10-degree segments: +1
    // ═════════════════════════════════════════════════════════════════════════════
    private val faceMap = mapOf(
        "Aries" to listOf("Mars", "Sun", "Venus"),
        "Taurus" to listOf("Mercury", "Moon", "Saturn"),
        "Gemini" to listOf("Jupiter", "Mars", "Sun"),
        "Cancer" to listOf("Venus", "Mercury", "Moon"),
        "Leo" to listOf("Saturn", "Jupiter", "Mars"),
        "Virgo" to listOf("Sun", "Venus", "Mercury"),
        "Libra" to listOf("Moon", "Saturn", "Jupiter"),
        "Scorpio" to listOf("Mars", "Sun", "Venus"),
        "Sagittarius" to listOf("Mercury", "Moon", "Saturn"),
        "Capricorn" to listOf("Jupiter", "Mars", "Sun"),
        "Aquarius" to listOf("Venus", "Mercury", "Moon"),
        "Pisces" to listOf("Saturn", "Jupiter", "Mars")
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // DETRIMENT (Opposite of domicile): -5
    // ═════════════════════════════════════════════════════════════════════════════
    private val detrimentMap = mapOf(
        "Sun" to listOf("Aquarius"),
        "Moon" to listOf("Capricorn"),
        "Mercury" to listOf("Sagittarius", "Pisces"),
        "Venus" to listOf("Scorpio", "Aries"),
        "Mars" to listOf("Libra", "Taurus"),
        "Jupiter" to listOf("Gemini", "Virgo"),
        "Saturn" to listOf("Cancer", "Leo")
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // FALL (Opposite of exaltation): -4
    // ═════════════════════════════════════════════════════════════════════════════
    private val fallMap = mapOf(
        "Sun" to "Libra",
        "Moon" to "Scorpio",
        "Mercury" to "Pisces",
        "Venus" to "Virgo",
        "Mars" to "Cancer",
        "Jupiter" to "Capricorn",
        "Saturn" to "Aries"
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // ELEMENT MAP for triplicity calculations
    // ═════════════════════════════════════════════════════════════════════════════
    private val elementMap = mapOf(
        "Aries" to "Fire", "Leo" to "Fire", "Sagittarius" to "Fire",
        "Taurus" to "Earth", "Virgo" to "Earth", "Capricorn" to "Earth",
        "Gemini" to "Air", "Libra" to "Air", "Aquarius" to "Air",
        "Cancer" to "Water", "Scorpio" to "Water", "Pisces" to "Water"
    )

    /**
     * Calculate complete dignity analysis for the chart
     */
    fun calculateDignities(chartData: NatalChartData, person: Person): DignityAnalysis {
        val sun = chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }
        val isDayChart = sun?.let { it.house in 7..12 } ?: true

        val planetDignities = chartData.planets
            .filter { it.name in listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn") }
            .map { planet ->
                calculatePlanetDignity(planet.name, planet.sign, planet.longitude, isDayChart)
            }
            .sortedByDescending { it.totalScore }

        val mostDignified = planetDignities.firstOrNull { it.totalScore > 0 }
        val mostChallenged = planetDignities.lastOrNull { it.totalScore < 0 }

        return DignityAnalysis(
            planetDignities = planetDignities,
            mostDignifiedPlanet = mostDignified,
            mostChallengedPlanet = mostChallenged,
            dignitySummary = buildDignitySummary(planetDignities, mostDignified, mostChallenged),
            predictiveAdvice = buildPredictiveAdvice(planetDignities, isDayChart)
        )
    }

    /**
     * Calculate dignity score for a single planet
     */
    private fun calculatePlanetDignity(
        planet: String,
        sign: String,
        longitude: Double,
        isDayChart: Boolean
    ): PlanetDignity {
        val dignities = mutableListOf<IndividualDignity>()
        val debilities = mutableListOf<IndividualDignity>()
        var totalScore = 0

        val degreeInSign = longitude % 30.0

        // Check DOMICILE (+5)
        domicileMap[planet]?.let { signs ->
            if (signs.any { it.equals(sign, ignoreCase = true) }) {
                dignities.add(IndividualDignity(
                    DignityType.DOMICILE, 5,
                    "$planet in domicile - operates at full natural strength"
                ))
                totalScore += 5
            }
        }

        // Check EXALTATION (+4)
        exaltationMap[planet]?.let { exaltSign ->
            if (exaltSign.equals(sign, ignoreCase = true)) {
                dignities.add(IndividualDignity(
                    DignityType.EXALTATION, 4,
                    "$planet exalted - elevated expression, honored position"
                ))
                totalScore += 4
            }
        }

        // Check TRIPLICITY (+3)
        val element = elementMap[sign.replaceFirstChar { it.uppercase() }]
        element?.let { elem ->
            val tripleRulers = triplicityMap[elem]
            tripleRulers?.let { rulers ->
                val triplicityType = if (planet == rulers.dayRuler && isDayChart) {
                    DignityType.TRIPLICITY_DAY
                } else if (planet == rulers.nightRuler && !isDayChart) {
                    DignityType.TRIPLICITY_NIGHT
                } else if (planet == rulers.participating) {
                    DignityType.TRIPLICITY_DAY // Participating counts as day
                } else null

                if (triplicityType != null) {
                    val dayNightLabel = if (triplicityType == DignityType.TRIPLICITY_DAY) "day" else "night"
                    dignities.add(IndividualDignity(
                        triplicityType, 3,
                        "$planet as $dayNightLabel triplicity lord of $elem - supportive environment"
                    ))
                    totalScore += 3
                }
            }
        }

        // Check TERMS/BOUNDS (+3)
        val signKey = sign.replaceFirstChar { it.uppercase() }
        termsMap[signKey]?.let { terms ->
            val term = terms.find { degreeInSign >= it.startDegree && degreeInSign < it.endDegree }
            if (term?.ruler == planet) {
                dignities.add(IndividualDignity(
                    DignityType.TERM, 3,
                    "$planet in its own terms at ${degreeInSign.toInt()}° -精细 control of resources"
                ))
                totalScore += 3
            }
        }

        // Check FACES/DECANS (+1)
        faceMap[signKey]?.let { faces ->
            val faceIndex = (degreeInSign / 10).toInt().coerceIn(0, 2)
            if (faces.getOrNull(faceIndex) == planet) {
                dignities.add(IndividualDignity(
                    DignityType.FACE, 1,
                    "$planet ruling decan at ${degreeInSign.toInt()}° - surface level dignity"
                ))
                totalScore += 1
            }
        }

        // Check DETRIMENT (-5)
        detrimentMap[planet]?.let { signs ->
            if (signs.any { it.equals(sign, ignoreCase = true) }) {
                debilities.add(IndividualDignity(
                    DignityType.DETRIMENT, -5,
                    "$planet in detriment - challenged, working against nature"
                ))
                totalScore -= 5
            }
        }

        // Check FALL (-4)
        fallMap[planet]?.let { fallSign ->
            if (fallSign.equals(sign, ignoreCase = true)) {
                debilities.add(IndividualDignity(
                    DignityType.FALL, -4,
                    "$planet in fall - weakened, lowest expression"
                ))
                totalScore -= 4
            }
        }

        return PlanetDignity(
            planet = planet,
            sign = sign,
            degree = degreeInSign,
            totalScore = totalScore,
            dignities = dignities,
            debilities = debilities,
            strengthInterpretation = buildStrengthInterpretation(planet, totalScore, dignities, debilities)
        )
    }

    private fun buildStrengthInterpretation(
        planet: String,
        score: Int,
        dignities: List<IndividualDignity>,
        debilities: List<IndividualDignity>
    ): String {
        return when {
            score >= 10 -> "$planet is exceptionally strong - able to deliver its significations powerfully and consistently"
            score >= 5 -> "$planet is strong and effective - functions well and brings positive outcomes"
            score >= 2 -> "$planet has moderate strength - mixed results, depends on other factors"
            score >= -1 -> "$planet is neutral - neither helped nor hindered significantly"
            score >= -4 -> "$planet is challenged - some difficulties in expression"
            score >= -8 -> "$planet is significantly afflicted - struggles to manifest positively"
            else -> "$planet is severely afflicted - major obstacles to its natural expression"
        }
    }

    private fun buildDignitySummary(
        allDignities: List<PlanetDignity>,
        mostDignified: PlanetDignity?,
        mostChallenged: PlanetDignity?
    ): String {
        val strongCount = allDignities.count { it.totalScore >= 5 }
        val afflictedCount = allDignities.count { it.totalScore <= -4 }
        val neutralCount = allDignities.size - strongCount - afflictedCount

        return buildString {
            append("Your chart shows ")
            when {
                strongCount >= 3 -> append("multiple strong planets")
                strongCount >= 1 -> append("$strongCount strong planet(s)")
                afflictedCount >= 3 -> append("multiple challenged planets")
                afflictedCount >= 1 -> append("$afflictedCount challenged planet(s)")
                else -> append("balanced planetary conditions")
            }
            
            mostDignified?.let {
                append(". ${it.planet} is your most dignified planet")
                if (it.dignities.isNotEmpty()) {
                    append(" (${it.dignities.joinToString(", ") { d ->
                        when (d.type) {
                            DignityType.DOMICILE -> "domicile"
                            DignityType.EXALTATION -> "exalted"
                            DignityType.TRIPLICITY_DAY, DignityType.TRIPLICITY_NIGHT -> "triplicity lord"
                            DignityType.TERM -> "in own terms"
                            DignityType.FACE -> "decan ruler"
                            else -> ""
                        }
                    }})")
                }
            }

            if (mostChallenged != null && mostChallenged.totalScore < -3) {
                append(". ${mostChallenged.planet} faces the most challenges")
                if (mostChallenged.debilities.isNotEmpty()) {
                    val debType = mostChallenged.debilities.first().type
                    append(" (${if (debType == DignityType.DETRIMENT) "in detriment" else "in fall"})")
                }
            }
        }
    }

    private fun buildPredictiveAdvice(
        allDignities: List<PlanetDignity>,
        isDayChart: Boolean
    ): String {
        val mostPositive = allDignities.filter { it.totalScore >= 5 }.maxByOrNull { it.totalScore }
        val mostNegative = allDignities.filter { it.totalScore <= -4 }.minByOrNull { it.totalScore }

        return buildString {
            if (mostPositive != null) {
                append("Your ${mostPositive.planet} is particularly well-placed")
                if (mostPositive.dignities.any { it.type == DignityType.DOMICILE || it.type == DignityType.EXALTATION }) {
                    append(" — this planet can be relied upon to bring fortunate outcomes in its areas of life")
                } else {
                    append(" — supporting your endeavors in ${mostPositive.planet}-related matters")
                }
            }

            if (mostNegative != null) {
                if (isNotEmpty()) append(". However, ")
                append("your ${mostNegative.planet} faces significant challenges")
                if (mostNegative.debilities.any { it.type == DignityType.DETRIMENT || it.type == DignityType.FALL }) {
                    append(" — matters ruled by this planet may require extra effort or bring delays")
                }
            }

            if (isEmpty()) {
                append("Your chart shows relatively balanced planetary strengths — outcomes depend on transits and other timing factors rather than inherent dignity")
            }
        }
    }
}
