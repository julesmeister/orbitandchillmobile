package com.julesmeister.orbitandchill.service.career

/**
 * Utility functions for mapping career data.
 * Separated from CareerPathCalculator for better maintainability.
 */
internal object CareerMappingUtils {

    /**
     * Extract career keywords from text descriptions.
     * Used for parsing Jupiter expansion areas and Part of Fortune text.
     */
    fun extractCareersFromText(text: String): List<String> {
        val careerKeywords = listOf(
            "Leadership", "Management", "Entrepreneurship", "Innovation", "Technology",
            "Finance", "Healthcare", "Education", "Arts", "Design", "Science",
            "Research", "Writing", "Communications", "Marketing", "Sales",
            "Consulting", "Coaching", "Therapy", "Healing", "Engineering",
            "Architecture", "Law", "Publishing", "Travel", "Hospitality",
            "Real Estate", "Government", "Politics", "Social Work", "Non-profit",
            "Media", "Entertainment", "Sports", "Fitness", "Fashion",
            "Beauty", "Spirituality", "Astrology", "Investigation", "Crisis Management"
        )
        return careerKeywords.filter { keyword ->
            text.contains(keyword, ignoreCase = true)
        }
    }

    /**
     * Map Jupiter expansion areas to career keywords.
     * Used when Jupiter's house placement indicates career expansion areas.
     */
    fun mapExpansionAreaToCareers(expansionArea: String): List<String> {
        return when {
            expansionArea.contains("Personal branding", ignoreCase = true) ->
                listOf("Public Relations", "Marketing", "Entertainment", "Media")
            expansionArea.contains("Entrepreneurship", ignoreCase = true) ->
                listOf("Entrepreneurship", "Leadership", "Management")
            expansionArea.contains("Leadership", ignoreCase = true) ->
                listOf("Leadership", "Management", "Government", "Politics")
            expansionArea.contains("Finance", ignoreCase = true) ->
                listOf("Finance", "Accounting", "Investing", "Real Estate")
            expansionArea.contains("Communication", ignoreCase = true) ->
                listOf("Communications", "Writing", "Teaching", "Marketing")
            expansionArea.contains("Publishing", ignoreCase = true) ->
                listOf("Publishing", "Writing", "Journalism", "Media")
            expansionArea.contains("Technology", ignoreCase = true) ->
                listOf("Technology", "Innovation", "Science", "Engineering")
            expansionArea.contains("Service", ignoreCase = true) ->
                listOf("Healthcare", "Social Work", "Nursing", "Hospitality")
            expansionArea.contains("Partnership", ignoreCase = true) ->
                listOf("Consulting", "Law", "Diplomacy", "Counseling")
            expansionArea.contains("Research", ignoreCase = true) ->
                listOf("Research", "Science", "Investigation", "Psychology")
            expansionArea.contains("Philosophy", ignoreCase = true) ->
                listOf("Higher Education", "Publishing", "Coaching", "Law")
            expansionArea.contains("Career", ignoreCase = true) ->
                listOf("Leadership", "Management", "Government", "Public Relations")
            expansionArea.contains("Community", ignoreCase = true) ->
                listOf("Social Work", "Non-profit", "Politics", "Activism")
            expansionArea.contains("Behind-the-scenes", ignoreCase = true) ->
                listOf("Research", "Healing", "Spirituality", "Psychology")
            else -> listOf("Consulting", "Coaching", "Innovation")
        }
    }

    /**
     * Map work style roles to career keywords.
     * Used when analyzing work style fit with career paths.
     */
    fun mapWorkStyleRoleToCareers(role: String): List<String> {
        return when {
            role.contains("Initiator", ignoreCase = true) ->
                listOf("Entrepreneurship", "Leadership", "Sales", "Marketing")
            role.contains("Builder", ignoreCase = true) ->
                listOf("Engineering", "Architecture", "Project Management", "Finance")
            role.contains("Thinker", ignoreCase = true) ->
                listOf("Technology", "Research", "Analytics", "Consulting")
            role.contains("Nurturer", ignoreCase = true) ->
                listOf("Healthcare", "Social Work", "Education", "Counseling")
            role.contains("Leader", ignoreCase = true) ->
                listOf("Leadership", "Management", "Government", "Politics")
            role.contains("Visionary", ignoreCase = true) ->
                listOf("Innovation", "Technology", "Publishing", "Higher Education")
            role.contains("Innovator", ignoreCase = true) ->
                listOf("Technology", "Innovation", "Science", "Design")
            role.contains("Master", ignoreCase = true) ->
                listOf("Finance", "Research", "Architecture", "Law")
            role.contains("Collaborator", ignoreCase = true) ->
                listOf("Human Resources", "Consulting", "Team Management", "Diplomacy")
            role.contains("Analyst", ignoreCase = true) ->
                listOf("Analytics", "Research", "Technology", "Finance")
            else -> emptyList()
        }
    }
}
