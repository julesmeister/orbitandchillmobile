package com.julesmeister.orbitandchill.service

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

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
    val alignmentEffects: String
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

    private val SIGNS = listOf(
        "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
        "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
    )

    /** Traditional (Hellenistic) rulers */
    private val TRADITIONAL_RULERS = mapOf(
        "Aries" to "Mars",
        "Taurus" to "Venus",
        "Gemini" to "Mercury",
        "Cancer" to "Moon",
        "Leo" to "Sun",
        "Virgo" to "Mercury",
        "Libra" to "Venus",
        "Scorpio" to "Mars",
        "Sagittarius" to "Jupiter",
        "Capricorn" to "Saturn",
        "Aquarius" to "Saturn",
        "Pisces" to "Jupiter"
    )

    /** Modern rulers (differs for Scorpio, Aquarius, Pisces) */
    private val MODERN_RULERS = mapOf(
        "Aries" to "Mars",
        "Taurus" to "Venus",
        "Gemini" to "Mercury",
        "Cancer" to "Moon",
        "Leo" to "Sun",
        "Virgo" to "Mercury",
        "Libra" to "Venus",
        "Scorpio" to "Pluto",
        "Sagittarius" to "Jupiter",
        "Capricorn" to "Saturn",
        "Aquarius" to "Uranus",
        "Pisces" to "Neptune"
    )

    private val SIGN_ELEMENTS = mapOf(
        "Aries" to "Fire", "Taurus" to "Earth", "Gemini" to "Air", "Cancer" to "Water",
        "Leo" to "Fire", "Virgo" to "Earth", "Libra" to "Air", "Scorpio" to "Water",
        "Sagittarius" to "Fire", "Capricorn" to "Earth", "Aquarius" to "Air", "Pisces" to "Water"
    )

    private val SIGN_MODALITIES = mapOf(
        "Aries" to "Cardinal", "Taurus" to "Fixed", "Gemini" to "Mutable", "Cancer" to "Cardinal",
        "Leo" to "Fixed", "Virgo" to "Mutable", "Libra" to "Cardinal", "Scorpio" to "Fixed",
        "Sagittarius" to "Mutable", "Capricorn" to "Cardinal", "Aquarius" to "Fixed", "Pisces" to "Mutable"
    )

    /** Planet → day of the week (traditional Chaldean order) */
    private val PLANET_DAYS = mapOf(
        "Sun" to "Sunday", "Moon" to "Monday", "Mars" to "Tuesday",
        "Mercury" to "Wednesday", "Jupiter" to "Thursday",
        "Venus" to "Friday", "Saturn" to "Saturday",
        "Uranus" to "Wednesday", "Neptune" to "Thursday", "Pluto" to "Tuesday"
    )

    private val SIGN_COLORS = mapOf(
        "Aries" to "Red", "Taurus" to "Green", "Gemini" to "Yellow", "Cancer" to "Silver",
        "Leo" to "Gold", "Virgo" to "Earth tones", "Libra" to "Pink", "Scorpio" to "Deep purple",
        "Sagittarius" to "Royal blue", "Capricorn" to "Dark brown", "Aquarius" to "Electric blue", "Pisces" to "Sea green"
    )

    private val SIGN_LUCKY_NUMBERS = mapOf(
        "Aries" to "9", "Taurus" to "6", "Gemini" to "5", "Cancer" to "2",
        "Leo" to "1", "Virgo" to "5", "Libra" to "6", "Scorpio" to "8",
        "Sagittarius" to "3", "Capricorn" to "8", "Aquarius" to "4", "Pisces" to "7"
    )

    private val HOUSE_THEMES = listOf(
        "Self, identity, appearance, new beginnings",
        "Finances, values, self-worth, possessions",
        "Communication, siblings, short trips, learning",
        "Home, family, roots, emotional foundations",
        "Creativity, romance, children, self-expression",
        "Health, daily routines, service, work",
        "Partnerships, marriage, contracts, open enemies",
        "Transformation, shared resources, intimacy, death & rebirth",
        "Higher education, travel, philosophy, beliefs",
        "Career, public reputation, authority, ambitions",
        "Friends, groups, hopes, wishes, community",
        "Spirituality, solitude, hidden matters, endings"
    )

    fun calculateProfection(
        ascendantLongitude: Double,
        birthDateTime: LocalDateTime
    ): ProfectionResult {
        val now = LocalDate.now()
        val birthDate = birthDateTime.toLocalDate()

        // Current age (completed years)
        val age = ChronoUnit.YEARS.between(birthDate, now).toInt()

        // Profected house = (age % 12) + 1
        val profectedHouse = (age % 12) + 1

        // Rising sign index from Ascendant longitude
        val risingSignIndex = (ascendantLongitude / 30.0).toInt().coerceIn(0, 11)
        val risingSign = SIGNS[risingSignIndex]

        // Profected sign = rising sign advanced by (profectedHouse - 1) signs
        val profectedSignIndex = (risingSignIndex + profectedHouse - 1) % 12
        val profectedSign = SIGNS[profectedSignIndex]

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
                sign = SIGNS[signIndex],
                isCurrent = yearAge == age
            )
        }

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
            alignmentEffects = getAlignmentEffects(profectedHouse, timeLord)
        )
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
