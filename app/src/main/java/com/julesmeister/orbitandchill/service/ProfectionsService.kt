package com.julesmeister.orbitandchill.service

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

// Import shared zodiac constants
import com.julesmeister.orbitandchill.service.ZODIAC_SIGNS
import com.julesmeister.orbitandchill.service.SIGN_ELEMENTS
import com.julesmeister.orbitandchill.service.SIGN_MODALITIES
import com.julesmeister.orbitandchill.service.TRADITIONAL_RULERS
import com.julesmeister.orbitandchill.service.MODERN_RULERS
import com.julesmeister.orbitandchill.service.HOUSE_THEMES
import com.julesmeister.orbitandchill.service.PLANET_DAYS
import com.julesmeister.orbitandchill.service.SIGN_COLORS
import com.julesmeister.orbitandchill.service.SIGN_LUCKY_NUMBERS
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Result of an annual profection calculation.
 */
data class ProfectionResult(
    val age: Int,
    val profectedHouse: Int,
    val profectedSign: String,
    val risingSign: String,
    val timeLord: String,
    val modernTimeLord: String,
    val houseTheme: String,
    val progress: Float,
    val yearStart: LocalDate,
    val yearEnd: LocalDate,
    val timeline: List<ProfectionYear>,
    val interpretation: String,
    val luckyDay: String,
    val luckyColor: String,
    val luckyNumber: String,
    val element: String,
    val modality: String,
    val adviceItems: List<String>,
    val adviceFooter: String,
    val avoidanceItems: List<String>,
    val alignmentEffects: String,
    // New fields based on Chris Brennan's profections technique
    val pastCycleAge: Int, // Age 12 years ago
    val pastCycleHouse: Int, // House activated 12 years ago
    val pastCycleTheme: String, // Theme from 12 years ago
    val timeLordNatalHouse: Int, // Which house the Time Lord is in natally
    val timeLordNatalHouseTheme: String, // Theme of that house
    val timeLordConnection: String, // Interpretation of the house connection
    val isDayChart: Boolean, // Sect: true if day chart, false if night
    val sectEffect: String, // How sect affects the Time Lord
    val planetsInProfectedHouse: List<String>, // Planets in the profected house
    val profectedHouseModifiers: String, // How those planets modify the year
    val timeLordCondition: String, // Essential dignity condition
    val retrogradeNote: String // Note about Time Lord retrograde periods
)

/**
 * A single year in the 12-year profection cycle.
 */
data class ProfectionYear(
    val age: Int,
    val house: Int,
    val sign: String,
    val isCurrent: Boolean
)

/**
 * Annual Profections calculator following Hellenistic tradition.
 *
 * Each birthday the profected house advances by one from the Ascendant.
 * Age 0 = 1st house, Age 1 = 2nd house, … Age 11 = 12th house, Age 12 = 1st house again.
 * The Time Lord is the traditional ruler of the profected sign.
 */
object ProfectionsService {

    fun calculateProfection(
        ascendantLongitude: Double,
        birthDateTime: LocalDateTime,
        chartData: NatalChartData? = null
    ): ProfectionResult {
        val now = LocalDate.now()
        val birthDate = birthDateTime.toLocalDate()

        // Current age (completed years)
        val age = ChronoUnit.YEARS.between(birthDate, now).toInt()

        // Profected house = (age % 12) + 1
        val profectedHouse = (age % 12) + 1

        // Rising sign index from Ascendant longitude
        val risingSignIndex = (ascendantLongitude / 30.0).toInt().coerceIn(0, 11)
        val risingSign = ZODIAC_SIGNS[risingSignIndex]

        // Profected sign = rising sign advanced by (profectedHouse - 1) signs
        val profectedSignIndex = (risingSignIndex + profectedHouse - 1) % 12
        val profectedSign = ZODIAC_SIGNS[profectedSignIndex]

        // Time Lord
        val timeLord = TRADITIONAL_RULERS[profectedSign] ?: "Sun"
        val modernTimeLord = MODERN_RULERS[profectedSign] ?: timeLord

        // Year boundaries (birthday to birthday)
        val yearStart = birthDate.withYear(now.year).let {
            if (it.isAfter(now)) it.minusYears(1) else it
        }
        val yearEnd = yearStart.plusYears(1)

        // Progress through the current profection year
        val totalDays = ChronoUnit.DAYS.between(yearStart, yearEnd).toFloat()
        val elapsed = ChronoUnit.DAYS.between(yearStart, now).toFloat()
        val progress = (elapsed / totalDays).coerceIn(0f, 1f)

        // House theme
        val houseTheme = HOUSE_THEMES[profectedHouse - 1]

        // Build 12-year timeline (current cycle)
        val cycleStartAge = (age / 12) * 12
        val timeline = (0 until 12).map { i ->
            val yearAge = cycleStartAge + i
            val house = (yearAge % 12) + 1
            val signIndex = (risingSignIndex + house - 1) % 12
            ProfectionYear(
                age = yearAge,
                house = house,
                sign = ZODIAC_SIGNS[signIndex],
                isCurrent = yearAge == age
            )
        }

        // Calculate 12-year repetition pattern
        val pastCycleAge = age - 12
        val pastCycleHouse = if (pastCycleAge >= 0) (pastCycleAge % 12) + 1 else profectedHouse
        val pastCycleTheme = if (pastCycleAge >= 0) HOUSE_THEMES[pastCycleHouse - 1] else houseTheme

        // Calculate sect (day vs night chart)
        val isDayChart = calculateSect(chartData, birthDateTime)
        val sectEffect = buildSectEffect(timeLord, isDayChart)

        // Find Time Lord's natal house placement
        val (timeLordNatalHouse, timeLordNatalHouseTheme, timeLordConnection) = 
            calculateTimeLordPlacement(timeLord, profectedHouse, chartData)

        // Find planets in the profected house
        val (planetsInProfectedHouse, profectedHouseModifiers) = 
            calculatePlanetsInProfectedHouse(profectedHouse, profectedSign, chartData, timeLord)

        // Calculate Time Lord's essential dignity condition
        val timeLordCondition = calculateTimeLordCondition(timeLord, chartData)

        // Build retrograde note
        val retrogradeNote = buildRetrogradeNote(timeLord)

        // Interpretation
        val interpretation = buildInterpretation(profectedHouse, profectedSign, timeLord, modernTimeLord)

        return ProfectionResult(
            age = age,
            profectedHouse = profectedHouse,
            profectedSign = profectedSign,
            risingSign = risingSign,
            timeLord = timeLord,
            modernTimeLord = modernTimeLord,
            houseTheme = houseTheme,
            progress = progress,
            yearStart = yearStart,
            yearEnd = yearEnd,
            timeline = timeline,
            interpretation = interpretation,
            luckyDay = PLANET_DAYS[timeLord] ?: "Sunday",
            luckyColor = SIGN_COLORS[profectedSign] ?: "White",
            luckyNumber = SIGN_LUCKY_NUMBERS[profectedSign] ?: "7",
            element = SIGN_ELEMENTS[profectedSign] ?: "Fire",
            modality = SIGN_MODALITIES[profectedSign] ?: "Cardinal",
            adviceItems = getAdviceItems(profectedHouse, profectedSign),
            adviceFooter = "Honor $timeLord by dedicating ${PLANET_DAYS[timeLord] ?: "your lucky day"} to ${timeLord}-ruled activities.",
            avoidanceItems = getAvoidanceItems(profectedHouse),
            alignmentEffects = getAlignmentEffects(profectedHouse, timeLord),
            // New fields
            pastCycleAge = pastCycleAge,
            pastCycleHouse = pastCycleHouse,
            pastCycleTheme = pastCycleTheme,
            timeLordNatalHouse = timeLordNatalHouse,
            timeLordNatalHouseTheme = timeLordNatalHouseTheme,
            timeLordConnection = timeLordConnection,
            isDayChart = isDayChart,
            sectEffect = sectEffect,
            planetsInProfectedHouse = planetsInProfectedHouse,
            profectedHouseModifiers = profectedHouseModifiers,
            timeLordCondition = timeLordCondition,
            retrogradeNote = retrogradeNote
        )
    }

    /**
     * Calculate sect: day chart (Sun above horizon) vs night chart (Sun below horizon)
     */
    private fun calculateSect(chartData: NatalChartData?, birthDateTime: LocalDateTime): Boolean {
        if (chartData == null) return true // Default to day chart if no data
        
        val sunPosition = chartData.planets.find { it.name == "Sun" }
            ?: return birthDateTime.hour in 6..17 // Fallback to approximate time
        
        // Sun is above horizon if it's in houses 7-12 (using whole sign approximation)
        // Actually, we need to compare Sun longitude with Ascendant/Descendant
        val ascendant = chartData.ascendant
        val descendant = (ascendant + 180) % 360
        
        val sunLongitude = sunPosition.longitude
        
        // Sun is above horizon if it's between Ascendant and Descendant going clockwise
        // (i.e., in the bottom half of the chart, houses 1-6 in whole sign)
        // Actually let's use a simpler approach - check if Sun is in houses 7-12
        return sunPosition.house in 7..12
    }

    /**
     * Build description of how sect affects the Time Lord
     */
    private fun buildSectEffect(timeLord: String, isDayChart: Boolean): String {
        return when (timeLord) {
            "Mars" -> if (isDayChart) 
                "Mars is more challenging in a day chart. Difficulties are surmountable but may test your strength." 
            else 
                "Mars works better in a night chart. Challenges build resilience and strength."
            "Saturn" -> if (isDayChart)
                "Saturn is less malefic in a day chart. Hard work yields solid results."
            else
                "Saturn is more difficult in a night chart. Patience and persistence are essential."
            "Jupiter" -> if (isDayChart)
                "Jupiter is most helpful in a day chart. Benefits and opportunities flow more easily."
            else
                "Jupiter still brings blessings, though slightly muted in a night chart."
            "Venus" -> if (isDayChart)
                "Venus brings harmony, though it's most powerful in a night chart."
            else
                "Venus is especially favorable in a night chart. Relationships and pleasures flourish."
            else -> "The time lord operates according to its natal condition."
        }
    }

    /**
     * Calculate where the Time Lord is placed in the natal chart
     */
    private fun calculateTimeLordPlacement(
        timeLord: String, 
        profectedHouse: Int,
        chartData: NatalChartData?
    ): Triple<Int, String, String> {
        if (chartData == null) {
            return Triple(1, "Unknown", "Time Lord placement cannot be determined without natal chart data.")
        }

        val timeLordPlanet = chartData.planets.find { 
            it.name.equals(timeLord, ignoreCase = true) 
        }

        if (timeLordPlanet == null) {
            return Triple(1, "Unknown", "Time Lord $timeLord not found in natal chart.")
        }

        val natalHouse = timeLordPlanet.house
        val houseTheme = HOUSE_THEMES[natalHouse - 1]
        
        // Build connection interpretation
        val connection = buildTimeLordConnection(profectedHouse, natalHouse, timeLord)

        return Triple(natalHouse, houseTheme, connection)
    }

    /**
     * Build interpretation of the connection between profected house and Time Lord's house
     */
    private fun buildTimeLordConnection(profectedHouse: Int, timeLordHouse: Int, timeLord: String): String {
        // If Time Lord is in the same house as the profection, it's intensified
        if (profectedHouse == timeLordHouse) {
            return "$timeLord is placed in the profected house, intensifying these themes significantly this year."
        }

        // Key house pairings from traditional astrology
        return when (profectedHouse to timeLordHouse) {
            // 2nd house profection connections
            2 to 8 -> "Your year's ruler $timeLord is in the 8th house of other people's money. This strongly suggests financial matters involving debts, loans, inheritances, or partner's finances may be prominent."
            8 to 2 -> "Your year's ruler $timeLord is in your 2nd house of personal finances. Shared resources and financial partnerships become connected to your personal income."
            
            // 7th house profection connections
            7 to 2 -> "Your year's ruler $timeLord is in your 2nd house. Partnerships this year may significantly involve financial matters."
            7 to 8 -> "Your year's ruler $timeLord is in the 8th house. Deep intimacy, shared resources, and transformation through relationships are highlighted."
            2 to 7 -> "Your year's ruler $timeLord is in your 7th house. Finances this year may be closely tied to partnerships and contracts."
            
            // Career connections
            10 to 2 -> "Your year's ruler $timeLord is in your 2nd house. Career advancement directly impacts your income and personal finances."
            10 to 6 -> "Your year's ruler $timeLord is in your 6th house. Career success comes through daily work, service, and attention to detail."
            6 to 10 -> "Your year's ruler $timeLord is in your 10th house. Daily work and routines lead to public recognition and career advancement."
            
            // Communication/learning connections
            3 to 9 -> "Your year's ruler $timeLord is in your 9th house. Local communications and learning expand into higher education or foreign matters."
            9 to 3 -> "Your year's ruler $timeLord is in your 3rd house. Higher learning and travel manifest through writing, teaching, or local connections."
            
            // Home/career axis
            4 to 10 -> "Your year's ruler $timeLord is in your 10th house. Family matters and home life connect to your public career and reputation."
            10 to 4 -> "Your year's ruler $timeLord is in your 4th house. Career success creates changes in your home and family life."
            
            // Self/partnership axis
            1 to 7 -> "Your year's ruler $timeLord is in your 7th house. Your identity and personal development are expressed through relationships."
            7 to 1 -> "Your year's ruler $timeLord is in your 1st house. Partnerships this year profoundly shape your identity and self-image."
            
            // Friends/career
            11 to 10 -> "Your year's ruler $timeLord is in your 10th house. Friends, groups, and community connections support your career goals."
            10 to 11 -> "Your year's ruler $timeLord is in your 11th house. Career success expands your social network and community involvement."
            
            // Hidden matters connections
            12 to 6 -> "Your year's ruler $timeLord is in your 6th house. Spiritual matters and hidden things emerge through daily work and health routines."
            6 to 12 -> "Your year's ruler $timeLord is in your 12th house. Work and health matters may require solitude, rest, or behind-the-scenes effort."
            
            else -> {
                val profectedTheme = HOUSE_THEMES[profectedHouse - 1].split(", ").first()
                val timeLordTheme = HOUSE_THEMES[timeLordHouse - 1].split(", ").first()
                "Your year's ruler $timeLord is in your ${timeLordHouse}${getOrdinalSuffix(timeLordHouse)} house ($timeLordTheme), connecting $profectedTheme matters to this area of life."
            }
        }
    }

    /**
     * Find planets in the profected house and interpret their effect
     */
    private fun calculatePlanetsInProfectedHouse(
        profectedHouse: Int,
        profectedSign: String,
        chartData: NatalChartData?,
        timeLord: String
    ): Pair<List<String>, String> {
        if (chartData == null) {
            return Pair(emptyList(), "Planets in the profected house cannot be determined without natal chart data.")
        }

        // Find planets in the profected house
        val planetsInHouse = chartData.planets.filter { it.house == profectedHouse }
            .map { it.name }

        if (planetsInHouse.isEmpty()) {
            return Pair(emptyList(), "No planets are placed in the profected house. The year's quality is primarily determined by the Time Lord $timeLord and its natal placement.")
        }

        val planetsList = planetsInHouse.joinToString(" and ")
        
        val modifierText = when (planetsInHouse.size) {
            1 -> "${planetsInHouse.first()} is placed in the profected house, adding its energy to this year's themes."
            2 -> "$planetsList are both placed in the profected house, significantly modifying this year's expression."
            else -> "You have a stellium with $planetsList in the profected house. This year will be especially significant and eventful!"
        }

        return Pair(planetsInHouse, modifierText)
    }

    /**
     * Calculate Time Lord's essential dignity condition
     */
    private fun calculateTimeLordCondition(timeLord: String, chartData: NatalChartData?): String {
        if (chartData == null) return "Cannot determine without natal chart data"

        val planetData = chartData.planets.find { it.name.equals(timeLord, ignoreCase = true) }
            ?: return "Planet not found in natal chart"

        val sign = planetData.sign

        // Check dignities
        val domiciles = mapOf(
            "Sun" to listOf("Leo"), "Moon" to listOf("Cancer"),
            "Mercury" to listOf("Gemini", "Virgo"), "Venus" to listOf("Taurus", "Libra"),
            "Mars" to listOf("Aries", "Scorpio"), "Jupiter" to listOf("Sagittarius", "Pisces"),
            "Saturn" to listOf("Capricorn", "Aquarius")
        )
        
        val detriments = mapOf(
            "Sun" to listOf("Aquarius"), "Moon" to listOf("Capricorn"),
            "Mercury" to listOf("Sagittarius", "Pisces"), "Venus" to listOf("Aries", "Scorpio"),
            "Mars" to listOf("Taurus", "Libra"), "Jupiter" to listOf("Gemini", "Virgo"),
            "Saturn" to listOf("Cancer", "Leo")
        )

        return when {
            domiciles[timeLord]?.contains(sign) == true -> 
                "$timeLord is in its domicile ($sign), giving it strength and favorable expression this year."
            detriments[timeLord]?.contains(sign) == true -> 
                "$timeLord is in detriment ($sign), which may require more effort to achieve desired results."
            else -> "$timeLord is in $sign, operating with neutral essential dignity."
        }
    }

    /**
     * Build note about Time Lord retrograde periods
     */
    private fun buildRetrogradeNote(timeLord: String): String {
        return when (timeLord) {
            "Mercury" -> "Mercury goes retrograde 3-4 times per year. When retrograde, review and revise plans rather than initiating new projects."
            "Venus" -> "Venus retrograde (every ~18 months) brings relationship and financial reviews. Avoid major decisions during these periods."
            "Mars" -> "Mars retrograde (every ~2 years) suggests channeling energy inward. Perfect for strategic planning rather than aggressive action."
            "Jupiter" -> "Jupiter retrograde (yearly, ~4 months) is ideal for internal growth and reviewing beliefs and opportunities."
            "Saturn" -> "Saturn retrograde (yearly, ~4.5 months) requires patience. Structure and commitments may need re-evaluation."
            else -> "Watch for when $timeLord goes retrograde this year - these periods may be significant turning points."
        }
    }

    private fun buildInterpretation(
        house: Int,
        sign: String,
        timeLord: String,
        modernTimeLord: String
    ): String {
        val houseDesc = when (house) {
            1 -> "This is a 1st house profection year — a year of personal reinvention. Your identity, appearance, and how you present yourself to the world take center stage. New beginnings and fresh starts are favored."
            2 -> "This is a 2nd house profection year — a year focused on finances, values, and self-worth. Material security and what you truly value come into sharper focus. Building stable foundations is key."
            3 -> "This is a 3rd house profection year — a year of communication, learning, and local connections. Writing, teaching, siblings, and short-distance travel are highlighted. Your mind is especially active."
            4 -> "This is a 4th house profection year — a year centered on home, family, and emotional roots. Matters related to your living situation, parents, ancestry, and inner emotional life demand attention."
            5 -> "This is a 5th house profection year — a year of creativity, romance, and joy. Self-expression, artistic pursuits, love affairs, and anything that brings pleasure are strongly activated."
            6 -> "This is a 6th house profection year — a year to focus on health, daily habits, and service. Refining your routines, addressing wellness, and your relationship to work and duty are central themes."
            7 -> "This is a 7th house profection year — a year of partnerships and significant relationships. Marriage, business partnerships, contracts, and one-on-one dynamics are the primary focus."
            8 -> "This is an 8th house profection year — a year of deep transformation. Shared resources, intimacy, endings, inheritance, and psychological depth are activated. Letting go is part of the journey."
            9 -> "This is a 9th house profection year — a year of expansion through higher learning, long-distance travel, and philosophical growth. Your worldview broadens and belief systems evolve."
            10 -> "This is a 10th house profection year — a year of career ambition and public visibility. Professional achievements, reputation, authority figures, and your life direction are in the spotlight."
            11 -> "This is an 11th house profection year — a year focused on community, friendships, and future visions. Group activities, social networks, and your hopes and wishes are strongly activated."
            12 -> "This is a 12th house profection year — a year of retreat, reflection, and spiritual growth. Solitude, rest, hidden matters, and releasing what no longer serves you are important themes."
            else -> ""
        }

        val rulerNote = if (timeLord != modernTimeLord) {
            "\n\nThe traditional Time Lord is $timeLord (ruler of $sign), while the modern ruler is $modernTimeLord. Watch transits to both planets for significant timing triggers this year."
        } else {
            "\n\nThe Time Lord is $timeLord (ruler of $sign). Pay close attention to transits involving $timeLord — they will be especially significant timing triggers this year."
        }

        return houseDesc + rulerNote
    }

    private fun getAdviceItems(house: Int, sign: String): List<String> = when (house) {
            1 -> listOf(
                "Start a new personal project or rebrand yourself",
                "Initiate bold changes in how you present to the world",
                "Update your look, wardrobe, or personal style",
                "Set clear intentions for the year ahead",
                "Wear ${sign} colors to amplify your energy"
            )
            2 -> listOf(
                "Review your budget and create a savings plan",
                "Negotiate a raise or explore new income streams",
                "Invest in something lasting and meaningful",
                "Identify and affirm your core values",
                "Strengthen your sense of self-worth through action"
            )
            3 -> listOf(
                "Write, teach, start a blog, or launch a podcast",
                "Reconnect with siblings, cousins, or neighbors",
                "Take a short trip that broadens your perspective",
                "Sign up for a workshop or learn a new skill",
                "Improve how you communicate in relationships"
            )
            4 -> listOf(
                "Renovate, redecorate, or move to a new home",
                "Deepen family bonds and heal old wounds",
                "Start therapy or journaling for emotional processing",
                "Research your ancestry or family history",
                "Create a sanctuary space that nurtures you"
            )
            5 -> listOf(
                "Ask someone out or reignite romantic passion",
                "Start a creative project — art, music, writing",
                "Play more — joy is your medicine this year",
                "Spend quality time with children or your inner child",
                "Take bold risks in self-expression"
            )
            6 -> listOf(
                "Overhaul your health routine — gym, diet, or sleep",
                "Organize your workspace for peak productivity",
                "Adopt a pet or volunteer for a cause you believe in",
                "Get medical checkups and address nagging symptoms",
                "Refine your daily habits and rituals"
            )
            7 -> listOf(
                "Commit to a partnership or renegotiate existing ones",
                "Seek couples counseling or mediation for conflicts",
                "Be open to meaningful one-on-one connections",
                "Collaborate on a business venture or creative project",
                "Practice active listening and compromise"
            )
            8 -> listOf(
                "Clear debts and consolidate shared finances",
                "Update your will, insurance, or estate plans",
                "Explore shadow work, therapy, or deep healing",
                "Release attachments that no longer serve you",
                "Embrace transformation — let the old self die"
            )
            9 -> listOf(
                "Book a long-distance or international trip",
                "Enroll in a course or pursue higher education",
                "Publish something — a book, article, or research",
                "Seek a mentor or become one yourself",
                "Expand your worldview through diverse perspectives"
            )
            10 -> listOf(
                "Apply for that promotion or pivot your career",
                "Build your public reputation deliberately",
                "Set ambitious 5-year professional goals",
                "Seek out authority figures who can champion you",
                "Take on a leadership role in your field"
            )
            11 -> listOf(
                "Join a community, group, or professional network",
                "Attend events, meetups, or conferences",
                "Revisit long-held dreams and take concrete steps",
                "Collaborate with friends on shared visions",
                "Support causes aligned with your values"
            )
            12 -> listOf(
                "Prioritize rest, meditation, and spiritual practice",
                "Take a solo retreat to recharge and reflect",
                "Let go of grudges — practice forgiveness",
                "Explore your subconscious through dream journaling",
                "Serve others quietly and without expectation"
            )
            else -> emptyList()
        }

    private fun getAvoidanceItems(house: Int): List<String> = when (house) {
            1 -> listOf(
                "People-pleasing at the expense of your identity",
                "Letting others define your direction or goals",
                "Ignoring your own needs to keep the peace"
            )
            2 -> listOf(
                "Impulsive spending or retail therapy",
                "Undervaluing your skills or accepting less than you're worth",
                "Staying in situations that erode your self-esteem"
            )
            3 -> listOf(
                "Gossip, scattered thinking, or information overload",
                "Overcommitting to too many small obligations",
                "Neglecting meaningful conversations for surface-level chatter"
            )
            4 -> listOf(
                "Neglecting emotional needs for career demands",
                "Ignoring family tensions — they'll only grow",
                "Avoiding vulnerability with those closest to you"
            )
            5 -> listOf(
                "Suppressing your creative urges or playful side",
                "Romantic risks without emotional honesty",
                "Comparing your self-expression to others"
            )
            6 -> listOf(
                "Burnout — learn to say no to extra work",
                "Ignoring health symptoms or skipping checkups",
                "Perfectionism that paralyzes your progress"
            )
            7 -> listOf(
                "Losing yourself in relationships or codependency",
                "Avoiding difficult conversations with partners",
                "Rushing into commitments without due diligence"
            )
            8 -> listOf(
                "Financial entanglements without clear boundaries",
                "Resisting necessary endings or clinging to the past",
                "Suppressing difficult emotions instead of processing them"
            )
            9 -> listOf(
                "Rigid beliefs or closed-mindedness",
                "Letting fear stop you from exploring the unknown",
                "Preaching without practicing what you teach"
            )
            10 -> listOf(
                "Workaholism or chasing status over fulfillment",
                "Ignoring your personal life for career gains",
                "Compromising integrity for advancement"
            )
            11 -> listOf(
                "Isolating yourself from community and friends",
                "Abandoning dreams because they seem impractical",
                "Conforming to group pressure against your values"
            )
            12 -> listOf(
                "Over-socializing when you need solitude",
                "Ignoring your intuition or spiritual needs",
                "Self-sabotage through escapism or avoidance"
            )
            else -> emptyList()
        }

    private fun getAlignmentEffects(house: Int, timeLord: String): String = when (house) {
        1 -> "When you honor the 1st house themes, you'll notice a surge of confidence and magnetic presence. Opportunities arise that match the new version of yourself you're stepping into. People treat you differently — with more respect and curiosity. $timeLord rewards boldness with doors opening in unexpected places."
        2 -> "Aligning with 2nd house energy stabilizes your finances and deepens your sense of security. You attract resources more easily and feel less anxious about money. Your relationship with self-worth improves, making it easier to ask for what you deserve. $timeLord brings material comfort when you invest wisely."
        3 -> "Following 3rd house activities sharpens your mind and expands your local network. Ideas flow more easily, conversations lead to opportunities, and you become a hub of useful information. $timeLord enhances your communication skills, making your words carry more weight and influence."
        4 -> "Honoring 4th house themes creates emotional stability that ripples through every area of life. Family relationships heal, your home becomes a true refuge, and you feel more grounded. $timeLord rewards inner work with a deep sense of belonging and unshakeable peace."
        5 -> "When you lean into 5th house energy, joy becomes magnetic — attracting romance, creative breakthroughs, and playful connections. You feel more alive and inspired. $timeLord rewards self-expression with recognition, admiration, and authentic connections that feed your soul."
        6 -> "Aligning with 6th house themes transforms your daily life. Health improves noticeably, productivity soars, and you develop routines that actually stick. $timeLord rewards discipline with vitality — you'll have more energy, clearer thinking, and a sense of mastery over your day."
        7 -> "Following 7th house activities deepens your most important relationships. Partnerships become more balanced and fulfilling. Conflicts resolve more easily. $timeLord rewards commitment with loyalty, deeper intimacy, and partnerships that genuinely support your growth."
        8 -> "Honoring 8th house themes brings profound inner transformation. You shed what's heavy and emerge lighter. Financial entanglements untangle, and shared resources grow. $timeLord rewards courage with emotional liberation, unexpected inheritances, and a deeper understanding of life's mysteries."
        9 -> "Aligning with 9th house energy expands your world dramatically. Travel enriches your perspective, education opens new paths, and your beliefs become more aligned with your authentic self. $timeLord rewards exploration with wisdom, mentorship, and a renewed sense of purpose and meaning."
        10 -> "Following 10th house activities accelerates your career trajectory. Your reputation grows, authority figures notice your efforts, and promotions or recognition become likely. $timeLord rewards ambition with tangible achievements, public respect, and a clearer sense of your life's direction."
        11 -> "Honoring 11th house themes builds a powerful support network around you. Friendships deepen, community involvement brings fulfillment, and long-held dreams start taking shape. $timeLord rewards social engagement with serendipitous connections and collective support for your visions."
        12 -> "Aligning with 12th house energy brings spiritual breakthroughs and deep healing. Anxiety dissolves, intuition sharpens, and you develop a peaceful relationship with solitude. $timeLord rewards surrender with creative downloads, synchronicities, and a profound sense of being guided by something greater."
        else -> ""
    }
}
