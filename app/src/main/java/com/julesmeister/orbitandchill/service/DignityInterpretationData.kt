package com.julesmeister.orbitandchill.service

/**
 * Dignity Interpretation Data Structure
 *
 * Provides structured interpretations for planetary dignities with practical guidance
 */

/**
 * Complete dignity interpretation with practical guidance
 */
data class DignityInterpretation(
    val planet: String,
    val sign: String,
    val dignityType: DignityType,
    val overview: String,
    val strengths: List<String>,
    val howToUse: String? = null,
    val challenges: List<String>? = null,
    val howToWorkAround: String? = null,
    val examples: List<String>? = null
) {
    /**
     * Generate full interpretation text
     */
    fun toFullInterpretation(): String {
        val sections = mutableListOf<String>()

        // Title
        val dignityName = when (dignityType) {
            DignityType.DOMICILE -> "Domicile (Ruler)"
            DignityType.EXALTATION -> "Exaltation"
            DignityType.DETRIMENT -> "Detriment"
            DignityType.FALL -> "Fall"
        }
        sections.add("**${planet.replaceFirstChar { it.uppercase() }} in ${sign.replaceFirstChar { it.uppercase() }} - $dignityName**\n")

        // Overview
        sections.add(overview)

        // For strong dignities (Domicile, Exaltation)
        if (dignityType == DignityType.DOMICILE || dignityType == DignityType.EXALTATION) {
            // Strengths
            sections.add("\n**Natural Strengths:**")
            strengths.forEach { sections.add("- $it") }

            // How to use
            howToUse?.let {
                sections.add("\n**How to Use This Advantage:**\n$it")
            }

            // Examples if provided
            examples?.let {
                if (it.isNotEmpty()) {
                    sections.add("\n**Practical Examples:**")
                    it.forEach { example -> sections.add("- $example") }
                }
            }
        }
        // For weak dignities (Detriment, Fall)
        else {
            // Challenges
            challenges?.let {
                if (it.isNotEmpty()) {
                    sections.add("\n**Common Challenges:**")
                    it.forEach { challenge -> sections.add("- $challenge") }
                }
            }

            // How to work around
            howToWorkAround?.let {
                sections.add("\n**How to Work With This Placement:**\n$it")
            }

            // Strengths that can emerge
            if (strengths.isNotEmpty()) {
                sections.add("\n**Potential Strengths Through Conscious Work:**")
                strengths.forEach { sections.add("- $it") }
            }

            // Examples if provided
            examples?.let {
                if (it.isNotEmpty()) {
                    sections.add("\n**Real-World Examples:**")
                    it.forEach { example -> sections.add("- $example") }
                }
            }
        }

        return sections.joinToString("\n")
    }

    /**
     * Generate brief summary
     */
    fun toSummary(): String {
        return when (dignityType) {
            DignityType.DOMICILE, DignityType.EXALTATION ->
                "$overview Key strength: ${strengths.firstOrNull() ?: ""}"
            DignityType.DETRIMENT, DignityType.FALL ->
                "$overview Main challenge: ${challenges?.firstOrNull() ?: ""}"
        }
    }
}

/**
 * Dignity type enum
 */
enum class DignityType {
    DOMICILE,    // Ruler - planet in its home sign (strongest)
    EXALTATION,  // Planet elevated/honored (very strong)
    DETRIMENT,   // Planet in opposite of home (challenged)
    FALL         // Planet in opposite of exaltation (weakened)
}
