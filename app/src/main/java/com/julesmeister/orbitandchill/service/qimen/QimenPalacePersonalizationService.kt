package com.julesmeister.orbitandchill.service.qimen

import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.data.QimenGong
import com.julesmeister.orbitandchill.data.QimenPosition

/**
 * Deeply personalized Nine Palaces interpretations that synthesize the user's
 * actual chart data into meaningful, specific guidance.
 *
 * Unlike generic lookup tables, this service:
 * - Analyzes the specific star+door+god+stem combinations in each palace
 * - Identifies cross-palace patterns (strongest/weakest, element balance)
 * - Creates a unique "Chart Signature" for the person
 * - Generates advice that references the actual configuration
 */
object QimenPalacePersonalizationService {

    data class ChartSignature(
        val dominantElement: String,
        val dominantElementDescription: String,
        val strongestPalace: Int,
        val strongestPalaceName: String,
        val weakestPalace: Int,
        val weakestPalaceName: String,
        val overallTheme: String,
        val lifeAdvice: String,
        val keyStrength: String,
        val blindSpot: String
    )

    data class PersonalizedPalaceReading(
        val position: Int,
        val palaceName: String,
        val direction: String,
        val element: String,
        val star: String,
        val door: String,
        val god: String,
        val heavenStem: String,
        val earthStem: String,
        val lifeDomain: String,
        val energySummary: String,
        val realLifeImpact: String,
        val actionableAdvice: List<String>,
        val timingGuidance: String,
        val cautionAreas: List<String>,
        val palaceScore: Float,
        val isFavorable: Boolean
    )

    fun getChartSignature(chart: QimenChart): ChartSignature {
        val palaceScores = chart.pan.map { palace ->
            palace.position to calculatePalaceScore(palace)
        }.toMap()

        val strongestPalace = palaceScores.maxByOrNull { it.value }?.key ?: 1
        val weakestPalace = palaceScores.minByOrNull { it.value }?.key ?: 5

        val elementCounts = mutableMapOf<String, Int>()
        chart.pan.forEach { palace ->
            val gong = QimenGong.entries.find { it.luoshuNumber == palace.position }
            gong?.let { elementCounts[it.trigramMeaning] = elementCounts.getOrDefault(it.trigramMeaning, 0) + 1 }
        }

        val dominantElement = elementCounts.maxByOrNull { it.value }?.key ?: "Earth"

        val strongestGong = QimenGong.entries.find { it.luoshuNumber == strongestPalace }
        val weakestGong = QimenGong.entries.find { it.luoshuNumber == weakestPalace }

        val zhiFuStar = chart.zhiFuStar
        val zhiShiDoor = chart.zhiShiDoor

        val overallTheme = when {
            zhiFuStar == "天辅" && zhiShiDoor == "开" -> "The Scholar-Leader: Your chart combines wisdom with opportunity. You're here to teach, guide, and open doors for others while building your own legacy."
            zhiFuStar == "天心" && zhiShiDoor == "生" -> "The Healer-Builder: Your energy combines strategic insight with growth. You heal through creating systems that help others thrive."
            zhiFuStar == "天英" && zhiShiDoor == "景" -> "The Visionary Spotlight: Double fire energy means you're meant to be seen. Your creative expression is your greatest asset."
            zhiFuStar == "天任" && zhiShiDoor == "休" -> "The Steady Anchor: Your power comes from consistency and knowing when to rest. Others rely on your unshakeable presence."
            zhiFuStar == "天蓬" -> "The Bold Pioneer: Your chart favors risk-takers. You're here to go where others won't and claim what others fear to pursue."
            zhiShiDoor == "死" -> "The Transformer: Your life path involves significant endings and rebirths. Each cycle of release makes you stronger."
            chart.isYangDun -> "The Yang Driver: Active, outward energy defines your chart. You create momentum through action and visibility."
            else -> "The Yin Strategist: Your power comes from patience, observation, and timing. You win by waiting for the right moment."
        }

        val dominantElementDescription = when (dominantElement) {
            "Wood" -> "Wood dominates your chart - you're a natural grower, planner, and connector. Your life expands through learning and relationships."
            "Fire" -> "Fire dominates your chart - you illuminate, inspire, and transform. Your presence changes the energy of any room."
            "Earth" -> "Earth dominates your chart - you ground, stabilize, and nurture. You're the foundation others build upon."
            "Metal" -> "Metal dominates your chart - you refine, structure, and cut through noise. Precision and clarity are your gifts."
            "Water" -> "Water dominates your chart - you adapt, flow, and penetrate. Your wisdom comes from going deep rather than wide."
            else -> "Your chart has balanced elemental distribution - you can adapt to many situations."
        }

        return ChartSignature(
            dominantElement = dominantElement,
            dominantElementDescription = dominantElementDescription,
            strongestPalace = strongestPalace,
            strongestPalaceName = strongestGong?.trigram ?: "Unknown",
            weakestPalace = weakestPalace,
            weakestPalaceName = weakestGong?.trigram ?: "Unknown",
            overallTheme = overallTheme,
            lifeAdvice = when {
                strongestPalace == 1 -> "Your career palace is your strongest - lean into public visibility and leadership roles."
                strongestPalace == 2 -> "Your relationship palace is your strongest - partnerships and nurturing are your superpower."
                strongestPalace == 6 -> "Your authority palace is your strongest - step into leadership and structural roles."
                strongestPalace == 9 -> "Your visibility palace is your strongest - creative expression and public presence favor you."
                else -> "Your strongest energy is in palace $strongestPalace - focus your efforts where this palace's domain intersects with your goals."
            },
            keyStrength = "${strongestGong?.trigram} palace (position $strongestPalace) is your chart's powerhouse - this is where your natural talents concentrate.",
            blindSpot = "${weakestGong?.trigram} palace (position $weakestPalace) needs conscious attention - this area won't develop on its own."
        )
    }

    fun getPersonalizedReading(chart: QimenChart, position: Int): PersonalizedPalaceReading {
        val palace = chart.pan.find { it.position == position }
        val gong = QimenGong.entries.find { it.luoshuNumber == position } ?: QimenGong.KAN

        val star = palace?.star ?: "天禽"
        val door = palace?.door ?: "开"
        val god = palace?.god ?: "值符"
        val heavenStem = palace?.heavenStem ?: "甲"
        val earthStem = palace?.earthStem ?: "戊"

        val score = calculatePalaceScore(palace)
        val isFavorable = score >= 6.0f

        val baseReading = getBasePalaceReading(position)

        return PersonalizedPalaceReading(
            position = position,
            palaceName = gong.trigram,
            direction = gong.direction,
            element = gong.trigramMeaning,
            star = star,
            door = door,
            god = god,
            heavenStem = heavenStem,
            earthStem = earthStem,
            lifeDomain = baseReading.lifeDomain,
            energySummary = generateEnergySummary(star, door, god, heavenStem, earthStem, gong.trigramMeaning, position),
            realLifeImpact = generateRealLifeImpact(star, door, god, heavenStem, earthStem, position, isFavorable),
            actionableAdvice = generateActionableAdvice(star, door, god, heavenStem, earthStem, position, isFavorable),
            timingGuidance = generateTimingGuidance(door, god, position),
            cautionAreas = generateCautionAreas(star, door, god, heavenStem, earthStem),
            palaceScore = score,
            isFavorable = isFavorable
        )
    }

    private fun calculatePalaceScore(palace: QimenPosition?): Float {
        if (palace == null) return 5.0f

        val starScore = when (palace.star) {
            "天辅" -> 9.0f
            "天任" -> 8.5f
            "天心" -> 8.0f
            "天禽" -> 7.5f
            "天英" -> 6.0f
            "天蓬" -> 5.0f
            "天芮" -> 4.0f
            "天柱" -> 3.0f
            "天冲" -> 2.0f
            else -> 5.0f
        }

        val doorScore = when (palace.door) {
            "生" -> 9.0f
            "休" -> 8.5f
            "开" -> 8.0f
            "景" -> 5.0f
            "杜" -> 4.5f
            "伤" -> 3.0f
            "惊" -> 2.0f
            "死" -> 1.0f
            else -> 5.0f
        }

        val godScore = when (palace.god) {
            "值符" -> 9.0f
            "九天" -> 8.5f
            "九地" -> 8.0f
            "六合" -> 7.5f
            "太阴" -> 6.0f
            "螣蛇" -> 4.0f
            "玄武" -> 3.0f
            "白虎" -> 2.0f
            else -> 5.0f
        }

        return (starScore * 0.4f + doorScore * 0.4f + godScore * 0.2f)
    }

    private data class BasePalaceReading(val lifeDomain: String)

    private fun getBasePalaceReading(position: Int): BasePalaceReading {
        return when (position) {
            1 -> BasePalaceReading("Career, Life Path, Flow")
            2 -> BasePalaceReading("Relationships, Receptivity, Nurturing")
            3 -> BasePalaceReading("Action, Initiative, New Beginnings")
            4 -> BasePalaceReading("Learning, Communication, Gentle Progress")
            5 -> BasePalaceReading("Center, Integration, Core Self")
            6 -> BasePalaceReading("Authority, Leadership, Structure")
            7 -> BasePalaceReading("Joy, Expression, Social Connection")
            8 -> BasePalaceReading("Stillness, Reflection, Foundation")
            9 -> BasePalaceReading("Visibility, Passion, Recognition")
            else -> BasePalaceReading("General")
        }
    }

    private fun generateEnergySummary(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String, element: String, position: Int
    ): String {
        val stemInteraction = when {
            heavenStem == earthStem -> "Heaven and Earth stems align ($heavenStem over $earthStem) - this palace has internal harmony and focused energy."
            isStemClash(heavenStem, earthStem) -> "Heaven stem $heavenStem clashes with Earth stem $earthStem - tension between what you want and what's available creates friction but also drive."
            isStemHarmony(heavenStem, earthStem) -> "Heaven stem $heavenStem harmonizes with Earth stem $earthStem - opportunities flow naturally into this area."
            else -> "Heaven stem $heavenStem meets Earth stem $earthStem - a unique combination that creates specific conditions in this palace."
        }

        val starDoorCombo = when {
            star == "天辅" && door == "开" -> "Advisor star with Open door creates a powerful learning-to-leadership pipeline."
            star == "天心" && door == "生" -> "Heart star with Life door combines healing insight with growth - you build by helping others."
            star == "天英" && door == "景" -> "Double fire energy - Hero star and Scenery door amplify visibility and creative expression."
            star == "天蓬" && door == "伤" -> "Bandit star with Harm door - bold action meets conflict. High risk, high reward territory."
            star == "天芮" && door == "死" -> "Grass star with Death door - this palace demands you release old patterns around health and detail."
            door == "生" -> "Life door activates this palace for growth and opportunity regardless of star placement."
            door == "开" -> "Open door creates career and opportunity pathways through this palace."
            door == "休" -> "Rest door suggests this area benefits from patience rather than force."
            else -> "$star star governs the mental approach while $door door shapes the practical opportunities."
        }

        val godInfluence = when (god) {
            "值符" -> "Commander deity sits here - this palace carries authority and protection."
            "螣蛇" -> "Snake deity brings intuitive warnings and hidden complexity."
            "太阴" -> "Yin deity works behind the scenes - subtle support you may not notice."
            "六合" -> "Union deity favors partnerships and connections in this area."
            "白虎" -> "Tiger deity demands courage - this palace won't let you play small."
            "玄武" -> "Warrior deity guards against deception - verify before trusting."
            "九地" -> "Earth deity grounds this palace for long-term stability."
            "九天" -> "Heaven deity expands possibilities - think bigger here."
            else -> "Divine influence is neutral."
        }

        return "$stemInteraction\n\n$starDoorCombo\n\n$godInfluence\n\nAll flowing through $element element energy in palace $position."
    }

    private fun generateRealLifeImpact(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String, position: Int, isFavorable: Boolean
    ): String {
        val domain = when (position) {
            1 -> "career and public direction"
            2 -> "relationships and material security"
            3 -> "new initiatives and competitive situations"
            4 -> "learning, teaching, and communication"
            5 -> "your core identity and life balance"
            6 -> "leadership, authority, and structural power"
            7 -> "social expression, joy, and creative output"
            8 -> "foundation, stillness, and long-term planning"
            9 -> "visibility, recognition, and passionate pursuits"
            else -> "general life areas"
        }

        val favorability = if (isFavorable) {
            "This palace is favorable in your chart - energy supports your efforts here."
        } else {
            "This palace faces challenges in your chart - it requires more conscious effort and strategy."
        }

        val specificImpact = when {
            star == "天辅" && position == 1 -> "In your career, you're naturally positioned as a teacher, advisor, or guide. People come to you for wisdom. Formal education or certifications serve you well."
            star == "天心" && position == 2 -> "In relationships, you heal through partnership. You're drawn to people who need your strategic support, and you grow through helping them."
            star == "天英" && position == 9 -> "Double fire in your visibility palace - you're meant to be seen. Creative work, public speaking, or any form of expression is your natural channel."
            door == "生" && position == 1 -> "Career growth is actively supported. Promotions, new roles, or business expansion are favored now."
            door == "开" && position == 6 -> "Authority doors are open - this is the time to step into leadership or claim the position you've earned."
            door == "死" -> "Something in this area needs to end before new energy can enter. Identify what's no longer serving you."
            god == "值符" -> "Wherever the Commander sits, that area of life receives protection and authority. You have backing here."
            god == "白虎" -> "The Tiger demands you face something directly. Avoidance costs more than confrontation."
            heavenStem == "甲" -> "The Jia stem (Yang Wood) brings pioneering energy - you're meant to lead, not follow, in this area."
            heavenStem == "戊" -> "The Wu stem (Yang Earth) brings resource energy - financial or material matters are highlighted here."
            else -> "The specific combination of $star, $door, and $god creates a unique dynamic in your $domain."
        }

        return "$favorability\n\n$specificImpact\n\n$domain is where this palace operates in your life."
    }

    private fun generateActionableAdvice(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String, position: Int, isFavorable: Boolean
    ): List<String> {
        val advice = mutableListOf<String>()

        if (isFavorable) {
            advice.add("This palace favors action - don't hesitate to pursue opportunities in this area")
        } else {
            advice.add("This palace needs strategy over force - plan carefully before acting")
        }

        when (door) {
            "休" -> advice.add("Schedule rest as productively as work - recovery IS progress here")
            "生" -> advice.add("Start that project you've been planning - conditions actively support growth")
            "伤" -> advice.add("Before responding to conflict, wait 24 hours. Channel competitive energy into physical activity")
            "杜" -> advice.add("Research thoroughly before committing. Use blocked time to prepare behind the scenes")
            "景" -> advice.add("Update your public profile. Say yes to visibility opportunities - presentations, interviews, showcases")
            "死" -> advice.add("Identify one habit, relationship, or project to release. Endings clear space for new energy")
            "惊" -> advice.add("Keep contingency plans ready. Flexibility is your greatest asset right now")
            "开" -> advice.add("Make the ask - promotion, raise, partnership, or collaboration. The door is open")
        }

        when (god) {
            "值符" -> advice.add("Step into leadership - others are watching for your direction")
            "螣蛇" -> advice.add("Trust your gut feelings but verify before acting on them")
            "太阴" -> advice.add("Work behind the scenes - your influence is stronger than you realize")
            "六合" -> advice.add("Prioritize partnerships - collaboration beats solo effort right now")
            "白虎" -> advice.add("Face the hard conversation you've been avoiding")
            "玄武" -> advice.add("Double-check agreements and read the fine print")
            "九地" -> advice.add("Invest in long-term foundations, not quick wins")
            "九天" -> advice.add("Think bigger than usual - your vision can expand right now")
        }

        when {
            heavenStem == "甲" -> advice.add("Lead from the front - your pioneering energy is needed here")
            heavenStem == "戊" -> advice.add("Review finances and resource allocation in this area")
            heavenStem == earthStem -> advice.add("Internal alignment is strong - act with confidence")
        }

        return advice.take(3)
    }

    private fun generateTimingGuidance(door: String, god: String, position: Int): String {
        val doorTiming = when (door) {
            "休" -> "Evening hours and weekends favor this area"
            "生" -> "Morning hours (6am-12pm) when growth energy peaks"
            "伤" -> "Avoid major decisions during full moon"
            "杜" -> "Not yet - prepare now, act when conditions shift"
            "景" -> "Midday (11am-2pm) brings peak visibility"
            "死" -> "End of month or quarter for closure"
            "惊" -> "Stay alert during transitions (dawn, dusk, season changes)"
            "开" -> "Early week (Monday-Wednesday) for new initiatives"
            else -> "Any time with clear intention"
        }

        val godTiming = when (god) {
            "值符" -> "Authority energy is constant - act whenever ready"
            "九天" -> "Expansive energy favors the first half of any cycle"
            "九地" -> "Grounded energy favors the second half - let things settle"
            "六合" -> "Partnership energy peaks during social hours (5-9pm)"
            else -> ""
        }

        return "$doorTiming.${if (godTiming.isNotEmpty()) " $godTiming" else ""}"
    }

    private fun generateCautionAreas(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String
    ): List<String> {
        val cautions = mutableListOf<String>()

        when (star) {
            "天蓬" -> cautions.add("Bold moves can become reckless - calculate risks before acting")
            "天芮" -> cautions.add("Don't ignore minor health symptoms or details in contracts")
            "天柱" -> cautions.add("Forceful action damages relationships - soften your approach")
            "天冲" -> cautions.add("Speed over accuracy leads to mistakes - slow down to go faster")
        }

        when (door) {
            "伤" -> cautions.add("Arguments escalate quickly - choose your battles")
            "死" -> cautions.add("Clinging to the past blocks new opportunities")
            "惊" -> cautions.add("Panic decisions are rarely correct - breathe first")
            "杜" -> cautions.add("Assuming 'no' when it's really 'not yet' closes doors prematurely")
        }

        when (god) {
            "螣蛇" -> cautions.add("Paranoia can disguise itself as intuition - verify before acting")
            "白虎" -> cautions.add("Aggression disguised as assertiveness damages trust")
            "玄武" -> cautions.add("Not everyone has your best interest - verify sources")
        }

        if (isStemClash(heavenStem, earthStem)) {
            cautions.add("Stem clash ($heavenStem vs $earthStem) creates internal tension - don't force alignment")
        }

        if (cautions.isEmpty()) {
            cautions.add("Maintain awareness - even favorable energy requires conscious direction")
        }

        return cautions.take(2)
    }

    private fun isStemClash(stem1: String, stem2: String): Boolean {
        val clashPairs = setOf(
            "甲" to "庚", "庚" to "甲",
            "乙" to "辛", "辛" to "乙",
            "丙" to "壬", "壬" to "丙",
            "丁" to "癸", "癸" to "丁"
        )
        return clashPairs.contains(stem1 to stem2)
    }

    private fun isStemHarmony(stem1: String, stem2: String): Boolean {
        val harmonyPairs = setOf(
            "甲" to "己", "己" to "甲",
            "乙" to "庚", "庚" to "乙",
            "丙" to "辛", "辛" to "丙",
            "丁" to "壬", "壬" to "丁",
            "戊" to "癸", "癸" to "戊"
        )
        return harmonyPairs.contains(stem1 to stem2)
    }
}
