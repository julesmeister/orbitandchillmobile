package com.julesmeister.orbitandchill.data

/**
 * Represents different electional astrology goals with their timing requirements
 */
enum class ElectionGoalType(
    val displayName: String,
    val icon: String,
    val description: String
) {
    LAUNCH_PROJECT(
        "Launch Something",
        "🚀",
        "Business, social media, project kickoff"
    ),
    CAREER_MOVE(
        "Career Move",
        "💼",
        "Ask for raise, promotion, job interview"
    ),
    ROMANCE(
        "Romance",
        "💕",
        "First date, start relationship, propose"
    ),
    SIGN_CONTRACT(
        "Sign Contract",
        "📝",
        "Important agreements, legal documents"
    ),
    REAL_ESTATE(
        "Real Estate",
        "🏠",
        "Move, buy property, lease"
    ),
    MEDICAL(
        "Medical",
        "⚕️",
        "Surgery, medical procedures"
    ),
    TRAVEL(
        "Travel",
        "✈️",
        "Start journey, book flights"
    ),
    CREATIVE_WORK(
        "Creative Work",
        "🎨",
        "Art release, performance, exhibition"
    ),
    SOCIAL_EVENT(
        "Social Event",
        "🎉",
        "Party, wedding, celebration"
    ),
    STUDY_EXAM(
        "Study/Exam",
        "📚",
        "Start course, take test, learning"
    ),
    FINANCIAL(
        "Financial",
        "💰",
        "Investments, major purchase"
    ),
    COMMUNICATION(
        "Communication",
        "💬",
        "Important conversation, presentation"
    )
}

/**
 * Represents an optimal time window for an electional goal
 */
data class ElectionWindow(
    val startDate: java.time.LocalDateTime,
    val endDate: java.time.LocalDateTime,
    val rating: Int, // 1-5 stars
    val bestMoment: java.time.LocalDateTime?,
    val supportiveFactors: List<ElectionFactor>,
    val challenges: List<ElectionFactor>,
    val strategyTips: List<String>,
    val avoidDates: List<java.time.LocalDate>
)

/**
 * Individual astrological factor affecting election timing
 */
data class ElectionFactor(
    val type: FactorType,
    val description: String,
    val strength: Int, // 1-5
    val isPositive: Boolean
)

enum class FactorType {
    JUPITER_ASPECT,
    VENUS_ASPECT,
    MARS_ASPECT,
    SATURN_ASPECT,
    MERCURY_ASPECT,
    HOUSE_PLACEMENT,
    MOON_PHASE,
    MOON_VOID,
    MERCURY_RETROGRADE,
    ANGULAR_PLANET,
    BENEFIC_TRANSIT,
    CHALLENGING_TRANSIT
}

/**
 * Timing preferences for election search
 */
data class ElectionPreferences(
    val goalType: ElectionGoalType,
    val timeRange: TimeRange,
    val mustHaveFactors: List<FactorType> = emptyList(),
    val avoidFactors: List<FactorType> = listOf(FactorType.MERCURY_RETROGRADE, FactorType.MOON_VOID)
)

enum class TimeRange(val displayName: String, val months: Int) {
    ONE_WEEK("1W", 0), // 7 days
    TWO_WEEKS("2W", 0),   // 14 days
    ONE_MONTH("1M", 1),
    THREE_MONTHS("3M", 3),
    SIX_MONTHS("6M", 6),
    ONE_YEAR("1Y", 12),
    TWO_YEARS("2Y", 24),
    FIVE_YEARS("5Y", 60),
    TEN_YEARS("10Y", 120),
    TWENTY_YEARS("20Y", 240)
}

/**
 * Day rating for calendar view
 */
data class DayRating(
    val date: java.time.LocalDate,
    val score: Int, // 0-100
    val color: DayColor,
    val mainFactors: List<String>
)

enum class DayColor {
    POWER_DAY,    // Purple - multiple strong transits
    GREAT,        // Green - highly favorable
    GOOD,         // Light green - favorable
    NEUTRAL,      // Gray - neutral
    CAUTION,      // Yellow - proceed with care
    AVOID         // Red - unfavorable
}
