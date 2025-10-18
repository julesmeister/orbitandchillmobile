package com.julesmeister.orbitandchill.data

/**
 * Placement Attributes - Actionable attributes extracted from Planet + Sign + House combinations
 *
 * This data class represents the synthesis of astrological placements into practical,
 * real-world applications across different life areas.
 *
 * Example: Sun in Leo in 10th House would have:
 * - careerFields: ["Entertainment", "Politics", "Executive Leadership"]
 * - businessIdeas: ["Personal brand consulting", "Content creation", "Event planning"]
 * - workStyle: "Needs recognition and creative freedom in leadership roles"
 */
data class PlacementAttributes(
    // Identification
    val planetName: String,
    val signName: String,
    val houseNumber: Int,

    // Core Qualities (extracted from interpretations)
    val strengths: List<String> = emptyList(),
    val challenges: List<String> = emptyList(),
    val motivations: List<String> = emptyList(),
    val talents: List<String> = emptyList(),
    val coreTraits: List<String> = emptyList(),

    // Energy & Expression
    val energyType: EnergyType = EnergyType.BALANCED,
    val expressionStyle: String = "",

    // 💼 CAREER & BUSINESS
    val careerFields: List<String> = emptyList(),
    val businessIdeas: List<String> = emptyList(),
    val workStyle: String = "",
    val idealWorkEnvironment: String = "",
    val leadershipStyle: String = "",

    // ❤️ LOVE & RELATIONSHIPS
    val loveStyle: String = "",
    val romanticNeeds: List<String> = emptyList(),
    val idealPartnerTraits: List<String> = emptyList(),
    val relationshipChallenges: List<String> = emptyList(),
    val dealbreakers: List<String> = emptyList(),

    // 💰 MONEY & FINANCES
    val moneyApproach: String = "",
    val incomeStreams: List<String> = emptyList(),
    val spendingTendencies: String = "",
    val wealthBuildingTips: List<String> = emptyList(),

    // 📚 LEARNING & GROWTH
    val learningStyle: String = "",
    val educationApproach: String = "",
    val skillDevelopment: List<String> = emptyList(),
    val mentalStrengths: List<String> = emptyList(),

    // 🏋️ HEALTH & WELLNESS
    val healthFocus: List<String> = emptyList(),
    val wellnessActivities: List<String> = emptyList(),
    val stressManagement: String = "",
    val bodyAreas: List<String> = emptyList(),

    // 🎨 HOBBIES & INTERESTS
    val hobbySuggestions: List<String> = emptyList(),
    val creativeOutlets: List<String> = emptyList(),
    val leisureActivities: List<String> = emptyList(),

    // 🌟 LIFE PATH & PURPOSE
    val lifeThemes: List<String> = emptyList(),
    val soulPurpose: String = "",
    val karmaLessons: List<String> = emptyList(),
    val spiritualGifts: List<String> = emptyList(),

    // 🏠 HOME & FAMILY
    val homeStyle: String = "",
    val familyRole: String = "",
    val domesticNeeds: List<String> = emptyList(),

    // 👥 SOCIAL & COMMUNICATION
    val socialStyle: String = "",
    val communicationStrengths: List<String> = emptyList(),
    val networkingApproach: String = "",
    val friendshipStyle: String = ""
)

/**
 * Energy type classification for placements
 */
enum class EnergyType {
    ACTIVE,      // Cardinal signs, fire element, angular houses
    PASSIVE,     // Fixed signs, earth element, succedent houses
    BALANCED,    // Mutable signs, air/water element, cadent houses
    DYNAMIC,     // Mixed energy, adaptable
    INTENSE,     // Strong placements with high focus
    GENTLE       // Soft placements, flowing energy
}

/**
 * Life area categories for tab organization
 */
enum class LifeArea {
    CAREER_BUSINESS,
    LOVE_RELATIONSHIPS,
    MONEY_FINANCES,
    LEARNING_EDUCATION,
    HEALTH_WELLNESS,
    HOBBIES_INTERESTS,
    LIFE_PURPOSE,
    HOME_FAMILY,
    SOCIAL_COMMUNICATION
}