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
                strongestPalace == 1 -> "Your career and life direction are your strongest area — lean into public visibility and leadership roles."
                strongestPalace == 2 -> "Your relationships and material security are your strongest area — partnerships and nurturing are your superpower."
                strongestPalace == 6 -> "Your authority and leadership are your strongest area — step into structural roles where people depend on you."
                strongestPalace == 9 -> "Your visibility and recognition are your strongest area — creative expression and public presence favor you."
                else -> "Focus your efforts on the life area that corresponds to your strongest palace — that's where your natural talents concentrate."
            },
            keyStrength = when (strongestPalace) {
                1 -> "Career and life direction — you naturally orient toward purpose and public impact."
                2 -> "Relationships and nurturing — you instinctively build connections and create security."
                3 -> "Initiative and new beginnings — you're wired to start things and move fast."
                4 -> "Learning and communication — you absorb and share knowledge with ease."
                5 -> "Integration and core self — you naturally hold things together from the center."
                6 -> "Authority and structure — you naturally take charge and build systems."
                7 -> "Joy and social connection — you thrive in community and creative expression."
                8 -> "Stillness and foundation — you excel at long-term planning and stability."
                9 -> "Visibility and passion — you light up when seen and recognized for your work."
                else -> "Your natural talents concentrate in this area of life."
            },
            blindSpot = when (weakestPalace) {
                1 -> "Career and life direction — this area needs conscious development; it won't improve on autopilot."
                2 -> "Relationships and security — this area needs intentional effort; don't assume things will work themselves out."
                3 -> "Initiative and action — you may hesitate or struggle to start things here."
                4 -> "Learning and communication — you might overlook details or skip steps in this area."
                5 -> "Core identity and balance — your sense of center can feel unstable under pressure."
                6 -> "Authority and structure — you may avoid taking charge or feel uneasy in hierarchical situations."
                7 -> "Joy and social connection — this area can feel hollow or like you're performing instead of connecting."
                8 -> "Foundation and stillness — you may skip the reflection and planning that this area requires."
                9 -> "Visibility and recognition — you might shy away from the spotlight even when it matters."
                else -> "This area needs conscious attention — it won't develop on its own."
            }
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
            1 -> BasePalaceReading("Career & Life Direction")
            2 -> BasePalaceReading("Relationships & Security")
            3 -> BasePalaceReading("Initiative & New Beginnings")
            4 -> BasePalaceReading("Learning & Communication")
            5 -> BasePalaceReading("Core Self & Integration")
            6 -> BasePalaceReading("Authority & Structure")
            7 -> BasePalaceReading("Joy & Social Connection")
            8 -> BasePalaceReading("Foundation & Stillness")
            9 -> BasePalaceReading("Visibility & Recognition")
            else -> BasePalaceReading("General")
        }
    }

    private fun starEn(star: String): String = QimenInterpretations.Translations.stars[star] ?: star
    private fun doorEn(door: String): String = QimenInterpretations.Translations.doors[door] ?: door
    private fun godEn(god: String): String = QimenInterpretations.Translations.gods[god] ?: god
    private fun stemEn(stem: String): String = QimenInterpretations.Translations.heavenlyStems[stem] ?: stem

    private fun generateEnergySummary(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String, element: String, position: Int
    ): String {
        val mindset = when (star) {
            "天辅" -> "You approach this area with wisdom and a teaching mindset — you learn fast and naturally guide others."
            "天任" -> "You approach this area with patience and reliability — steady effort works better than dramatic moves."
            "天心" -> "You approach this area with strategic insight — you see patterns others miss and plan several steps ahead."
            "天禽" -> "You approach this area with vision and ambition — you're meant to aim high and see the big picture."
            "天英" -> "You approach this area with passion and visibility — you light up when this topic comes up and others notice."
            "天蓬" -> "You approach this area with boldness and risk appetite — you're wired to go where others hesitate."
            "天芮" -> "You approach this area with attention to detail and a healing instinct — small things matter here."
            "天柱" -> "You approach this area with intensity and directness — you push hard and don't back down easily."
            "天冲" -> "You approach this area with speed and initiative — you act first and think later, which can be a strength or a liability."
            else -> "You have a distinct mindset shaping how you handle this area."
        }

        val opportunity = when (door) {
            "生" -> " Right now, conditions actively support new beginnings here — things you start now have strong growth potential."
            "开" -> " Career and opportunity pathways are open — this is a good time to make moves, apply, pitch, or ask."
            "休" -> " This area benefits from patience right now — resting, reflecting, or stepping back is more productive than pushing."
            "景" -> " Visibility and recognition are accessible — others will notice what you do here, so make it count."
            "伤" -> " Conflict and competition are active — handle disagreements carefully and channel competitive energy into physical activity."
            "杜" -> " Things feel blocked right now, but this is prep time. Use the delay to research and plan behind the scenes."
            "死" -> " Something needs to end before new energy can enter — this is about letting go, not pushing forward."
            "惊" -> " Sudden changes and surprises are likely — stay flexible and keep backup plans ready."
            else -> " The openings available to you depend on how you use this moment."
        }

        val undercurrent = when (god) {
            "值符" -> " There's authoritative backing here — you have more support and protection than you realize."
            "螣蛇" -> " Watch for hidden complexity — things aren't exactly as they appear, and your intuition is picking up on it."
            "太阴" -> " Quiet support is working in your favor — people or resources are helping you from behind the scenes."
            "六合" -> " Partnerships are favored — collaboration, teamwork, and one-on-one connections will carry you further here."
            "白虎" -> " This area demands courage and directness — tiptoeing around the issue will only prolong it."
            "玄武" -> " Verify information and intentions here — not everything being presented is the full picture."
            "九地" -> " Slow and steady wins — this is about building foundations that last, not quick wins."
            "九天" -> " Think bigger — the ceiling here is higher than you're imagining right now."
            else -> ""
        }

        val stemDynamic = when {
            heavenStem == earthStem -> " What you want and what's available are aligned — your intentions and resources move in the same direction."
            isStemClash(heavenStem, earthStem) -> " There's tension between what you're aiming for and what's realistically available — timing and compromise matter."
            isStemHarmony(heavenStem, earthStem) -> " Your effort and the available resources naturally feed each other — less friction, more flow."
            else -> ""
        }

        return listOfNotNull(mindset, opportunity, undercurrent, stemDynamic)
            .filter { it.isNotBlank() }
            .joinToString(" ") { it.trim() }
    }

    private fun generateRealLifeImpact(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String, position: Int, isFavorable: Boolean
    ): String {
        val domainShorthand = when (position) {
            1 -> "your career and life direction"
            2 -> "relationships and material security"
            3 -> "new initiatives and competition"
            4 -> "learning, teaching, and communication"
            5 -> "your core identity and life balance"
            6 -> "leadership, authority, and structural power"
            7 -> "social expression, joy, and creativity"
            8 -> "foundations, stillness, and long-term planning"
            9 -> "visibility, recognition, and passion"
            else -> "this area of life"
        }

        val specificImpact = when {
            star == "天辅" && position == 1 -> "You're naturally positioned as a teacher, advisor, or guide in your career. Formal credentials and knowledge-sharing serve you well here."
            star == "天心" && position == 2 -> "In relationships, you heal through partnership — drawn to people who need your strategic support, and growing through helping them."
            star == "天英" && position == 9 -> "Double fire in your visibility area — creative work, public speaking, or self-expression is your natural channel. Don't hide."
            door == "生" && position == 1 -> "Career growth is actively supported. Promotions, new roles, and business expansion are favored right now."
            door == "开" && position == 6 -> "Authority pathways are open — this is the time to step into leadership or claim the position you've earned."
            door == "死" -> "Something in $domainShorthand needs to end before new energy can enter. Identify what's completed its purpose and release it."
            god == "值符" -> "This area of life receives authoritative backing — you have protection and support others don't. Use it."
            god == "白虎" -> "This area demands you face something directly. Avoidance will cost more than the confrontation you're dreading."
            heavenStem == "甲" -> "Pioneering energy is strong here — you're meant to lead, not follow, in $domainShorthand."
            heavenStem == "戊" -> "Financial and material matters are highlighted in $domainShorthand — resources, money, and tangible assets matter here."
            else -> if (isFavorable) "Conditions in $domainShorthand favor your efforts — act with confidence." else "$domainShorthand requires conscious strategy rather than brute force right now."
        }

        return specificImpact
    }

    private fun generateActionableAdvice(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String, position: Int, isFavorable: Boolean
    ): List<String> {
        val advice = mutableListOf<String>()

        when (door) {
            "休" -> advice.add("Treat rest as productive — schedule recovery time like you'd schedule meetings, because progress here comes from pausing, not pushing")
            "生" -> advice.add("Start the project you've been holding back on — conditions actively support growth, so launch before momentum shifts")
            "伤" -> advice.add("If conflict arises, wait 24 hours before responding — channel the aggressive energy into a workout or competitive sport first")
            "杜" -> advice.add("Use this blocked period to research and prepare — the delay is temporary, and preparation now means faster execution later")
            "景" -> advice.add("Update your public profile, say yes to presentations and interviews — visibility is available, but you have to step into it")
            "死" -> advice.add("Identify one thing to intentionally end — a habit, project, or dynamic that's completed its purpose. Making space is the move.")
            "惊" -> advice.add("Keep contingency plans ready and avoid locking into single outcomes — flexibility is more valuable than certainty right now")
            "开" -> advice.add("Make the ask — whether it's a promotion, raise, partnership, or new initiative, the pathway is open right now")
        }

        when (god) {
            "值符" -> advice.add("People are looking to you for direction — step into the leadership role instead of waiting for permission")
            "螣蛇" -> advice.add("Your gut is picking up on something real, but verify with facts before you act — write down what you're sensing, then check it")
            "太阴" -> advice.add("Work behind the scenes before going public — you'll have more influence if you build support quietly first")
            "六合" -> advice.add("Reach out to someone — a partner, collaborator, or mentor. Working with others beats solo effort in this area right now")
            "白虎" -> advice.add("Have that conversation you've been avoiding — directness is required, and the dread is worse than the actual talk")
            "玄武" -> advice.add("Read the fine print, double-check claims, and verify intentions — not everyone is presenting the full picture")
            "九地" -> advice.add("Invest in foundations — skills, relationships, systems — rather than chasing quick wins. What you build here lasts.")
            "九天" -> advice.add("Raise your ambition — the ceiling here is higher than you think. Apply for the stretch role, submit the bigger proposal.")
        }

        when {
            heavenStem == "甲" -> advice.add("This area wants you to go first — pioneer, initiate, lead. Waiting for someone else costs you the advantage.")
            heavenStem == "戊" -> advice.add("Check your finances and resource allocation in this area — where the money goes reveals where the energy goes")
            heavenStem == earthStem -> advice.add("Your intention and available resources are aligned — act now rather than overthinking it")
            isStemClash(heavenStem, earthStem) -> advice.add("There's a gap between what you want and what's available — focus on timing and be willing to compromise on method, not goal")
        }

        return advice.take(3)
    }

    private fun generateTimingGuidance(door: String, god: String, position: Int): String {
        val doorTiming = when (door) {
            "休" -> "Evening hours and weekends favor this area."
            "生" -> "Morning hours (6am-12pm) when growth energy peaks."
            "伤" -> "Avoid major decisions during full moon periods."
            "杜" -> "Prepare now, act when conditions shift — this isn't the time to push."
            "景" -> "Midday (11am-2pm) brings peak visibility."
            "死" -> "End of month or quarter for closure and release."
            "惊" -> "Stay alert during transitions — dawn, dusk, and season changes are key."
            "开" -> "Early week (Monday-Wednesday) for new initiatives."
            else -> "Any time with clear intention."
        }

        val godTiming = when (god) {
            "值符" -> " Authority energy is constant — act whenever ready."
            "九天" -> " Expansive energy favors the first half of any cycle."
            "九地" -> " Grounded energy favors the second half — let things settle."
            "六合" -> " Partnership energy peaks during social hours (5-9pm)."
            else -> ""
        }

        return doorTiming + godTiming
    }

    private fun generateCautionAreas(
        star: String, door: String, god: String,
        heavenStem: String, earthStem: String
    ): List<String> {
        val cautions = mutableListOf<String>()

        when (star) {
            "天蓬" -> cautions.add("Your instinct is to go big, but bold moves can become reckless — calculate the downside before you act")
            "天芮" -> cautions.add("Minor symptoms get ignored and small contract details get skimmed — slow down and read the fine print twice")
            "天柱" -> cautions.add("Your intensity can come across as forceful — people remember how you made them feel, not just what you achieved")
            "天冲" -> cautions.add("Speed feels productive but leads to costly mistakes here — you'll go faster by slowing down")
            "天英" -> cautions.add("Visibility invites criticism — make sure your work is solid before putting it on display")
            "天辅" -> cautions.add("Teaching what you haven't practiced creates a credibility gap — apply your own advice first")
            "天任" -> cautions.add("Patience can slide into passivity — ask yourself: am I strategically waiting, or just avoiding action?")
            "天心" -> cautions.add("Caring for others can drain you empty — set boundaries on your time and energy before you're running on fumes")
            "天禽" -> cautions.add("Big vision can blind you to operational details — have someone ground-check your plans")
        }

        when (door) {
            "伤" -> cautions.add("Disagreements can escalate fast — a small objection can turn into a full conflict if you don't pick your battles")
            "死" -> cautions.add("Holding onto what's already over blocks what's trying to come in — actively release the thing you keep revisiting")
            "惊" -> cautions.add("Panic decisions are almost always wrong — create a 24-hour rule for any major choice in this area")
            "杜" -> cautions.add("A 'no' might actually be 'not yet' — don't close the door on something just because the timing feels off")
            "景" -> cautions.add("Not all attention is good attention — be intentional about what you put on display and to whom")
            "休" -> cautions.add("Rest becomes avoidance when you can't name a return date — if you don't set a deadline, you might never restart")
            "开" -> cautions.add("Just because a door is open doesn't mean you should walk through it — be selective, not just opportunistic")
            "生" -> cautions.add("Growth without structure becomes chaos — build systems and habits to support the expansion, or it overshoots")
        }

        when (god) {
            "螣蛇" -> cautions.add("What feels like intuition may actually be anxiety dressed up — write down your concerns and fact-check them")
            "白虎" -> cautions.add("Coming across as assertive when you're actually being aggressive erodes trust — pause before confrontations")
            "玄武" -> cautions.add("Not everyone in this area has your best interests at heart — verify claims, check references, read between the lines")
            "九天" -> cautions.add("Thinking bigger is good, but overextension is real — know your resource limits before you commit")
            else -> { }
        }

        if (isStemClash(heavenStem, earthStem)) {
            cautions.add("Your intention and available resources are pulling in different directions — don't force it, wait for better timing")
        }

        if (cautions.isEmpty()) {
            cautions.add("Even favorable energy needs direction — set a clear intention for what you want in this area")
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
