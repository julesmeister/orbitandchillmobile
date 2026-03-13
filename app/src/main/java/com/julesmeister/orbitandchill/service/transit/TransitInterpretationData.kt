package com.julesmeister.orbitandchill.service.transit

/**
 * Data structure for comprehensive transit interpretations
 */
data class TransitInterpretation(
    val transitPlanet: String,
    val natalPlanet: String,
    val aspectType: String,
    val overview: String,
    val whatsHappening: String,
    val commonExperiences: List<String>,
    val opportunities: List<String>,
    val challenges: List<String>,
    val howToNavigate: String,
    val warnings: List<String>? = null,
    val psychologicalWork: String? = null,
    val longTermImpact: String? = null,
    val timing: String? = null,
    val phases: List<String>? = null,
    val ageSpecific: String? = null
) {
    /**
     * Generate a comprehensive interpretation text
     */
    fun toFullInterpretation(): String {
        val sections = mutableListOf<String>()

        // Title
        sections.add("**${transitPlanet.replaceFirstChar { it.uppercase() }} ${aspectType.replaceFirstChar { it.uppercase() }} Natal ${natalPlanet.replaceFirstChar { it.uppercase() }}**")

        // Timing if available
        timing?.let { sections.add("\n$it\n") }

        // Overview
        sections.add(overview)

        // What's Happening
        sections.add("\n**What's Happening:**\n$whatsHappening")

        // Common Experiences
        if (commonExperiences.isNotEmpty()) {
            sections.add("\n**Common Experiences:**")
            commonExperiences.forEach { sections.add("- $it") }
        }

        // Opportunities
        if (opportunities.isNotEmpty()) {
            sections.add("\n**Opportunities:**")
            opportunities.forEach { sections.add("- $it") }
        }

        // Challenges
        if (challenges.isNotEmpty()) {
            sections.add("\n**Challenges:**")
            challenges.forEach { sections.add("- $it") }
        }

        // How to Navigate
        sections.add("\n**How to Navigate:**\n$howToNavigate")

        // Warnings if present
        warnings?.let {
            if (it.isNotEmpty()) {
                sections.add("\n**Watch For:**")
                it.forEach { warning -> sections.add("- $warning") }
            }
        }

        // Psychological Work if relevant
        psychologicalWork?.let {
            sections.add("\n**Psychological Work:**\n$it")
        }

        // Phases if multi-pass transit
        phases?.let {
            if (it.isNotEmpty()) {
                sections.add("\n**Phases:**")
                it.forEachIndexed { index, phase ->
                    sections.add("${index + 1}. $phase")
                }
            }
        }

        // Long-term Impact
        longTermImpact?.let {
            sections.add("\n**Long-term Impact:**\n$it")
        }

        // Age-specific info
        ageSpecific?.let {
            sections.add("\n**Timing:**\n$it")
        }

        return sections.joinToString("\n")
    }

    /**
     * Generate a concise summary
     */
    fun toSummary(): String {
        return "$overview ${commonExperiences.firstOrNull() ?: ""}"
    }
}

/**
 * Transit duration and timing information
 */
enum class TransitDuration(val description: String) {
    HOURS("Hours to 1 day"),
    DAYS_1_3("1-3 days"),
    DAYS_3_7("3-7 days"),
    WEEKS_1_2("1-2 weeks"),
    WEEKS_2_4("2-4 weeks"),
    MONTHS_1_2("1-2 months with multiple passes"),
    MONTHS_2_3("2-3 months with multiple passes"),
    MONTHS_6_12("6-12 months with multiple passes over 2-3 years")
}

/**
 * Transit significance level
 */
enum class TransitSignificance {
    MINOR,      // Daily transits, fleeting influence
    MODERATE,   // Weekly transits, noticeable but temporary
    MAJOR,      // Multi-week transits, significant life themes
    CRITICAL    // Multi-month/year transits, life-changing events
}
