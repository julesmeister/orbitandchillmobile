package com.julesmeister.orbitandchill.service

/**
 * Standardized interpretation structure for consistent formatting across all interpretation services
 */
data class Interpretation(
    val title: String,
    val coreMeaning: String,
    val practicalApplication: String,
    val challenges: String,
    val gifts: String,
    val advice: String,
    val seeAlso: List<String> = emptyList(),
    val experienceLevel: ExperienceLevel = ExperienceLevel.BEGINNER
) {

    /**
     * Format as a full interpretation with all sections
     */
    fun toFullText(): String {
        val sections = mutableListOf<String>()
        sections.add("**$title**")
        sections.add("")
        sections.add(coreMeaning)
        sections.add("")
        sections.add("Practical Application")
        sections.add(practicalApplication)
        sections.add("")
        sections.add("Challenges to Watch For")
        sections.add(challenges)
        sections.add("")
        sections.add("Natural Gifts & Strengths")
        sections.add(gifts)
        sections.add("")
        sections.add("Guidance & Advice")
        sections.add(advice)
        if (seeAlso.isNotEmpty()) {
            sections.add("")
            sections.add("Related Topics")
            sections.add(seeAlso.joinToString(", "))
        }
        return sections.joinToString("\n")
    }

    /**
     * Format as a brief summary (title + core meaning + one practical tip)
     */
    fun toSummaryText(): String {
        val tip = practicalApplication.lines().firstOrNull { it.isNotBlank() } ?: practicalApplication
        return "**$title**\n\n$coreMeaning\n\nTip: $tip"
    }
}

enum class ExperienceLevel(val description: String) {
    BEGINNER("Beginner - Easy to understand for those new to astrology"),
    INTERMEDIATE("Intermediate - Assumes basic astrological knowledge"),
    ADVANCED("Advanced - For experienced astrology practitioners")
}
