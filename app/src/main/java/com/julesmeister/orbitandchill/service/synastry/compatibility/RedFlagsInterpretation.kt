package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Red Flags Interpretation Service
 *
 * Provides COMPREHENSIVE interpretations for challenging synastry aspects (Neptune, Pluto).
 * These are warning signs that require conscious awareness and work.
 *
 * Each red flag includes:
 * - What it is (the pattern)
 * - Why it's challenging (the danger)
 * - How to work with it (the solution)
 * - When to be concerned (severity indicators)
 */
object RedFlagsInterpretation {

    data class RedFlag(
        val title: String,
        val pattern: String,
        val danger: String,
        val solution: String,
        val severity: String
    ) {
        fun toFormattedString(): String {
            return """
                **${title}**

                **The Pattern:** ${pattern}

                **Why This Is Challenging:** ${danger}

                **How to Work With This:** ${solution}

                **Severity Level:** ${severity}
            """.trimIndent()
        }
    }

    private val interpretations = mapOf(
        // Neptune-Venus aspects: Idealization, deception, fantasy vs reality
        "Neptune-Venus-Square" to RedFlag(
            title = "⚠️ Neptune-Venus Square: Fantasy vs Reality in Love",
            pattern = "Neptune's fog obscures Venus's values and romantic perception. The Neptune person may idealize, deceive, or confuse the Venus person about love, affection, and relationship reality. Alternatively, Venus might project unrealistic fantasies onto Neptune. There's a mismatch between romantic fantasy and actual compatibility.",
            danger = "The primary danger is **loving an illusion rather than a real person**. You might stay in an incompatible relationship because you're in love with who you THINK they are or who they COULD BE, not who they actually are. Neptune can bring deception (intentional or unintentional), addiction issues that are hidden initially, financial irresponsibility masked by charm, or spiritual/artistic pretensions without substance. Venus might waste years waiting for the fantasy version to appear. Disillusionment, when it comes, is devastating because you realize you never truly knew your partner.",
            solution = "**Radical honesty and reality checks.** Have a trusted friend or therapist who knows you both and can give objective feedback. Watch for red flags: Do their actions match their words? Are they financially responsible? Are substances involved? Don't ignore warning signs hoping love will fix them. Set clear boundaries early and see if they're respected. If you find yourself constantly making excuses for their behavior or waiting for them to 'become' something, you're in fantasy, not reality. Give the relationship TIME before committing - Neptune's fog takes 1-2 years to clear.",
            severity = "**HIGH** if substances, dishonesty, or financial irresponsibility are present. **MODERATE** if it's mostly idealization without deception. This aspect is why some people wake up 5 years in and realize they're with a stranger."
        ),
        "Neptune-Venus-Opposition" to RedFlag(
            title = "⚠️ Neptune-Venus Opposition: Romantic Illusion & Disillusionment Cycle",
            pattern = "Neptune and Venus are in direct opposition, creating a seesaw between idealization and disillusionment. One partner (usually Venus) is constantly confused about whether the relationship is real, loving, and committed, or if they're being strung along. Neptune may not even realize they're sending mixed signals - their boundary-less nature feels loving to them but feels flaky to Venus.",
            danger = "The **disillusionment cycle** is brutal. Periods of intense romantic connection (when Neptune is 'on') followed by periods of distance, confusion, or neglect (when Neptune disappears into their own world). Venus feels crazy - 'Are we together or not? Do they love me or not?' Neptune might have addiction issues, be involved with someone else, or simply be too ungrounded to show up consistently. Venus sacrifices their own needs trying to help/save/wait for Neptune. Years can pass in this ambiguous limbo.",
            solution = "**Define the relationship clearly with concrete commitments.** If Neptune cannot or will not commit to clear relationship terms, you have your answer. Watch for: secretiveness, unavailability, substances, financial dependence on you, or constant crisis/drama. Don't stay hoping they'll change when sober/medicated/healed. See a relationship counselor TOGETHER early on. If Neptune won't go or doesn't follow through, that's information. Set a private deadline for yourself: 'If X doesn't happen by Y date, I'm leaving.' Sometimes leaving is the loving thing to do for both people.",
            severity = "**HIGH** if addiction, infidelity, or financial dependence are factors. **MODERATE** if it's mostly confusion without major dysfunction. Many people with this aspect report it as one of their most painful relationship experiences."
        ),

        // Neptune-Mars aspects: Passive aggression, unclear motivations, energy drain
        "Neptune-Mars-Square" to RedFlag(
            title = "⚠️ Neptune-Mars Square: Passive Aggression & Unclear Motivations",
            pattern = "Neptune dissolves Mars's direct, assertive energy, creating confusion about desires, anger, and boundaries. The Mars person's directness feels threatening or crude to Neptune; Neptune's vagueness or passive-aggressive behavior frustrates Mars. Neither can straightforwardly express what they want sexually, in conflict, or regarding life direction.",
            danger = "**Passive-aggressive warfare** replaces honest conflict. Neptune withdraws, gives silent treatment, plays victim, or subtly sabotages Mars's goals rather than directly disagreeing. Mars feels like they're shadowboxing - they can't pin down what Neptune actually wants or believes. Sexually, signals get badly crossed - consent might be unclear, desires go unexpressed, or Neptune later claims they 'didn't really want' something they seemed to agree to. Mars's anger 'disappears' into guilt because Neptune makes Mars feel like the bad guy for being direct. Energy drain: Mars feels exhausted trying to extract clarity from Neptune's fog.",
            solution = "**Require explicit verbal communication about important matters.** Don't accept vague responses to direct questions. Use written communication (text, email) for important agreements so there's a record. In conflict: 'I need a clear yes or no: Do you want X?' Don't move forward with ambiguous answers. Sexually: practice enthusiastic, verbal consent every time - not just absence of 'no' but clear 'yes.' If Neptune consistently cannot be direct, this might be fundamentally incompatible. Consider whether Neptune's vagueness is protecting something (another relationship, different goals) or if it's just their communication style. Couples therapy specializing in communication is essential.",
            severity = "**HIGH** if sexual consent is ever unclear or if passive-aggressive behavior becomes the norm. **MODERATE** if both partners are willing to work on direct communication. This aspect can improve with conscious effort, but it requires BOTH people working on it."
        ),
        "Neptune-Mars-Opposition" to RedFlag(
            title = "⚠️ Neptune-Mars Opposition: Energy Vampirism & Motivation Confusion",
            pattern = "Mars's drive and assertiveness is directly opposed by Neptune's dissolution and fog. What Mars wants to DO, Neptune wants to dream about. Mars takes action, Neptune withdraws into fantasy. Mars asserts boundaries, Neptune's boundary-less nature leaks through. Mars's sexual desire meets Neptune's dissociation or confusion about sexuality.",
            danger = "**Energy vampirism** can occur where Mars exhausts themselves trying to motivate, save, or energize Neptune. Neptune might have addiction issues, depression, chronic illness, or simply be passive/unmotivated. Mars becomes the 'doer' in the relationship, carrying all responsibility while Neptune drifts. Resentment builds: Mars feels like they're in a relationship with a ghost, while Neptune feels criticized for not being Mars. Sexual issues: Neptune might dissociate during sex, have unclear boundaries, or confuse sex with love/rescue. Mars might become aggressive trying to penetrate Neptune's fog. Drug/alcohol use often accompanies this aspect as Neptune seeks escape from Mars's intensity.",
            solution = "**Each person must maintain their own energy and goals independent of the relationship.** Mars: stop trying to save/motivate Neptune. Let Neptune experience consequences of their inaction. If Neptune won't take responsibility for their life (job, health, sobriety), you cannot do it for them. Neptune: get help for any addiction, depression, or avoidance issues - make this YOUR goal, not something Mars drags you to. Set boundaries around caretaking: 'I will support you going to rehab, but I won't call your boss to cover for you.' Sometimes the most loving thing is to separate so Neptune can find their own motivation. Don't stay hoping things will change - Neptune opposition Mars rarely improves without professional intervention.",
            severity = "**VERY HIGH** if addiction or codependency is present. **HIGH** even without substances because the energy drain on Mars can lead to burnout, and Neptune's lack of boundaries can lead to boundary violations. This is one of the more difficult aspects to sustain long-term."
        ),

        // Pluto-Venus aspects: Control, obsession, power struggles in love
        "Pluto-Venus-Square" to RedFlag(
            title = "⚠️ Pluto-Venus Square: Control, Jealousy & Possessive Love",
            pattern = "Pluto's need for control, depth, and transformation clashes with Venus's need for harmony, pleasure, and affection. Pluto person may become obsessed with Venus, exhibiting jealousy, possessiveness, or controlling behavior disguised as 'love.' Venus feels suffocated but also intensely drawn to Pluto's depth and passion. The attraction is powerful but toxic patterns emerge quickly.",
            danger = "**Control disguised as love.** Pluto might: track Venus's location, demand access to their phone, isolate them from friends/family, control finances, or use jealousy to manipulate. 'I only act this way because I love you so much' becomes the justification for controlling behavior. Venus might initially feel 'special' being so desired, but it rapidly becomes a cage. Emotional manipulation: guilt trips, threats of leaving, dramatic reactions to minor issues. Financial control: Pluto might make Venus financially dependent. The intensity feels like love initially but is actually enmeshment and loss of self. Hardest to leave: the sex is often incredible, creating a trauma bond where Venus knows it's unhealthy but can't let go.",
            solution = "**Maintain fierce independence and clear boundaries from day one.** Keep your own bank account, friends, job, and life outside the relationship. If Pluto objects to you having independence, that's a MASSIVE red flag - leave immediately. Watch for: love bombing early on (too much too fast), isolation from support systems, financial control, jealousy that goes beyond normal insecurity, checking your devices, or making you feel guilty for normal activities. Get couples therapy EARLY (within first 6 months) if these patterns start. However, if there's ANY hint of physical violence, stalking, or threats: **LEAVE SAFELY** with a support system. Pluto-Venus square can absolutely become dangerous. Trust your gut: if you're scared, get out.",
            severity = "**VERY HIGH** - this is one of the classic 'toxic relationship' aspects in synastry. Can become emotionally or physically abusive. Even without abuse, the jealousy and control often make the relationship unsustainable. Requires BOTH people in serious therapy and Pluto person doing work on their control issues. If Pluto refuses to acknowledge the problem, you cannot fix this."
        ),
        "Pluto-Venus-Opposition" to RedFlag(
            title = "⚠️ Pluto-Venus Opposition: Obsession, Betrayal Wounds & Power Dynamics",
            pattern = "Pluto and Venus are in direct opposition, creating a magnetic but volatile dynamic. The attraction is INTENSE - almost compulsive. Pluto is obsessed with possessing Venus completely (body, mind, soul). Venus is drawn to Pluto's depth and intensity but terrified of being consumed. Power dynamics become central: who has control? The relationship often involves themes of betrayal, deep wounds being triggered, or past-life karma (if you believe in that).",
            danger = "**All-consuming obsession that destroys both people's individual lives.** You can't stop thinking about each other, checking their social media, analyzing every interaction. The relationship becomes your entire identity. Fear of betrayal dominates: both partners become hypervigilant for signs of infidelity (real or imagined). Jealousy spirals create actual betrayals in a self-fulfilling prophecy. Financial/power imbalances: one person might have significantly more money/status and use it as leverage. Sexual intensity creates trauma bonding: the sex is so powerful it overrides red flags. Cycles of breakup and makeup: you split, swear it's over, then reunite in passionate intensity. Years can pass in this exhausting cycle. Stalking behavior post-breakup is common.",
            solution = "**This aspect is VERY difficult to handle in a healthy way.** Best-case scenario requires: Both people in individual therapy addressing their own control/abandonment/betrayal wounds BEFORE trying to be together. Strict boundaries around jealousy: 'I will reassure you when you're insecure, but I will not accept accusations or controlling behavior.' Complete financial independence - never become financially dependent on someone with this aspect. Take breaks: spend time apart regularly to maintain individual identity. Have a 'breakup clause': decide in advance what behaviors would require immediate separation (violence, infidelity, financial abuse). MANY astrologers recommend NOT pursuing relationships with this aspect - the work required is enormous and many people get badly hurt. If you're in this relationship: go slow, maintain extreme self-awareness, and have an exit plan.",
            severity = "**VERY HIGH** - one of the most difficult synastry aspects. High potential for emotional abuse, obsession, stalking, and trauma bonding. Even with therapy and awareness, this aspect causes immense pain. Many people report this as their most intense but also most damaging relationship. If you see this aspect, think VERY carefully before getting deeply involved."
        ),

        // Pluto-Mars aspects: Power struggles, domination, sexual intensity/aggression
        "Pluto-Mars-Square" to RedFlag(
            title = "⚠️ Pluto-Mars Square: Power Struggles & Sexual Intensity/Aggression",
            pattern = "Both Pluto and Mars are powerful, assertive, dominant energies. In square aspect, they're fighting for control. Both partners want to be in charge, have the final say, and dominate the relationship. Conflicts become battles of will. Sexual energy is EXTREMELY intense but can cross into aggression, conquest, or using sex as a power play rather than intimacy.",
            danger = "**Constant power struggles make daily life exhausting.** Every decision becomes a battle: where to live, how to spend money, whose career takes priority, how to raise kids. Neither can back down without feeling they've 'lost.' Resentment and revenge cycles: if one wins an argument, the other finds ways to 'get even.' Sexual aggression: the intensity can cross boundaries if both people aren't very conscious. Rough sex might escalate beyond comfortable limits. One person might use sex to dominate or control. Outside the bedroom: competitiveness in careers, social status, or who's 'better.' Physical violence is a serious risk with this aspect - both Mars and Pluto can be aggressive when frustrated. Even without physical violence, emotional/verbal aggression is common.",
            solution = "**Define clear, non-negotiable boundaries around respect and aggression IMMEDIATELY.** ANY hint of physical violence, throwing things, blocking exits, or physical intimidation means you leave - no second chances with this aspect. For sexual intensity: use a safe word system, have explicit conversations about boundaries, never engage sexually when angry/drunk. For power struggles: divide domains where each person has final say (you choose career, they choose home location) - stop fighting over everything. If you can't stop competing, this relationship won't work. Channel the intensity: competitive sports together, working on projects with shared goals (business partners can thrive with this aspect if the power is balanced). Both people MUST be in therapy/anger management. This aspect can work in mature, self-aware individuals, but it's explosive in people with unresolved anger or control issues.",
            severity = "**VERY HIGH** - physical violence risk is real. Emotional abuse through power plays is common. This aspect can become dangerous quickly. However, if BOTH people are very conscious and committed to equality, the intensity can be channeled into passionate, transformative (in a positive way) partnership. Requires extreme self-awareness from both partners."
        ),
        "Pluto-Mars-Opposition" to RedFlag(
            title = "⚠️ Pluto-Mars Opposition: Dominance, Sexual Power Dynamics & Transformation Through Crisis",
            pattern = "Mars and Pluto in direct opposition create a seesaw of power and aggression. One person dominates, the other submits, then roles flip. The relationship is defined by power: who has it, who wants it, how it's expressed. Sexual intensity is off the charts - primal, consuming, almost violent in its passion. The relationship might feel fated or karmic, like you're meant to destroy and transform each other.",
            danger = "**Destruction without transformation is the primary danger.** This aspect brings CRISIS: financial disasters, infidelity, major life upheavals that test the relationship. Pluto forces transformation through breakdown. If both people don't consciously work together, you destroy each other rather than growing. Sexual dynamics can become unhealthy: BDSM without proper consent, using sex to dominate, sexual jealousy and ownership, or one person feeling used/objectified. Mars might feel controlled; Pluto might feel threatened by Mars's independence. Outside the bedroom: one person might sabotage the other's career out of competition. Major fights can become explosive - throwing things, screaming, possibly violence. Makeup sex is intense, creating a toxic cycle where conflict becomes the pathway to connection. Financial power struggles: fights over money, control of resources, or using finances to dominate.",
            solution = "**This aspect requires both people to be EXTREMELY psychologically mature and self-aware.** Both in intensive therapy - not couples therapy alone but individual work on power, anger, and control issues. Sexual relationship needs explicit ongoing consent and communication: 'Are you okay with this? Let's check in.' If practicing BDSM, use safe words religiously and research how to do it safely. Create an 'emergency protocol' for intense conflicts: 'When we start yelling, we separate for 24 hours, no contact, then come back to discuss calmly.' Financial independence: never be financially dependent on someone with this aspect - maintain your own money/career. Consider whether this relationship is actually good for you or if the intensity is mistaken for love. Some astrologers believe Pluto-Mars opposition is a 'karmic' aspect meant to teach both people about power and can't be sustained long-term. Many people with this aspect report learning crucial lessons but ultimately separating because the relationship was too intense to sustain.",
            severity = "**VERY HIGH** - among the most difficult synastry aspects. High risk for abuse (emotional/physical), extremely volatile, exhausting even for conscious people. The transformation this aspect brings often happens THROUGH ending the relationship, not within it. If you're in this relationship: proceed with extreme caution, maintain independence, and have an exit plan."
        )
    )

    /**
     * Calculate comprehensive red flags with detailed interpretations
     */
    fun calculateRedFlags(chart1: NatalChartData, chart2: NatalChartData): List<String> {
        val redFlags = mutableListOf<String>()

        val neptune1 = chart1.planets.find { it.name.equals("neptune", ignoreCase = true) }
        val neptune2 = chart2.planets.find { it.name.equals("neptune", ignoreCase = true) }
        val pluto1 = chart1.planets.find { it.name.equals("pluto", ignoreCase = true) }
        val pluto2 = chart2.planets.find { it.name.equals("pluto", ignoreCase = true) }
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }
        val mars1 = chart1.planets.find { it.name.equals("mars", ignoreCase = true) }
        val mars2 = chart2.planets.find { it.name.equals("mars", ignoreCase = true) }

        // Neptune-Venus harsh aspects
        if (neptune1 != null && venus2 != null) {
            val aspect = getAspectBetween(neptune1.longitude, venus2.longitude)
            if (aspect == "Square") {
                interpretations["Neptune-Venus-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Neptune-Venus-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }
        if (neptune2 != null && venus1 != null) {
            val aspect = getAspectBetween(neptune2.longitude, venus1.longitude)
            if (aspect == "Square") {
                interpretations["Neptune-Venus-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Neptune-Venus-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }

        // Neptune-Mars harsh aspects
        if (neptune1 != null && mars2 != null) {
            val aspect = getAspectBetween(neptune1.longitude, mars2.longitude)
            if (aspect == "Square") {
                interpretations["Neptune-Mars-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Neptune-Mars-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }
        if (neptune2 != null && mars1 != null) {
            val aspect = getAspectBetween(neptune2.longitude, mars1.longitude)
            if (aspect == "Square") {
                interpretations["Neptune-Mars-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Neptune-Mars-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }

        // Pluto-Venus harsh aspects
        if (pluto1 != null && venus2 != null) {
            val aspect = getAspectBetween(pluto1.longitude, venus2.longitude)
            if (aspect == "Square") {
                interpretations["Pluto-Venus-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Pluto-Venus-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }
        if (pluto2 != null && venus1 != null) {
            val aspect = getAspectBetween(pluto2.longitude, venus1.longitude)
            if (aspect == "Square") {
                interpretations["Pluto-Venus-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Pluto-Venus-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }

        // Pluto-Mars harsh aspects
        if (pluto1 != null && mars2 != null) {
            val aspect = getAspectBetween(pluto1.longitude, mars2.longitude)
            if (aspect == "Square") {
                interpretations["Pluto-Mars-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Pluto-Mars-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }
        if (pluto2 != null && mars1 != null) {
            val aspect = getAspectBetween(pluto2.longitude, mars1.longitude)
            if (aspect == "Square") {
                interpretations["Pluto-Mars-Square"]?.let { redFlags.add(it.toFormattedString()) }
            } else if (aspect == "Opposition") {
                interpretations["Pluto-Mars-Opposition"]?.let { redFlags.add(it.toFormattedString()) }
            }
        }

        if (redFlags.isEmpty()) {
            redFlags.add("""
                **✅ No Major Red Flag Aspects Detected**

                Your synastry doesn't show the classic "warning sign" aspects (harsh Neptune or Pluto contacts). This doesn't guarantee a perfect relationship - every couple has challenges - but it means you're not dealing with the specific patterns of:

                • **Deception/Illusion** (Neptune-Venus): Fantasy vs reality in love
                • **Control/Obsession** (Pluto-Venus): Possessive or controlling dynamics
                • **Power Struggles** (Pluto-Mars): Battles for dominance
                • **Passive Aggression** (Neptune-Mars): Unclear communication and boundaries

                The absence of these aspects means your challenges will likely be more straightforward and easier to navigate with normal relationship skills, communication, and compromise. You're less likely to encounter toxic patterns that require intensive therapy to manage.

                Remember: astrology shows potentials and tendencies, not fate. Even without red flag aspects, relationships require work, respect, and conscious effort from both partners.
            """.trimIndent())
        }

        return redFlags
    }

    private fun getAspectBetween(lon1: Double, lon2: Double): String? {
        val diff = abs((lon1 - lon2 + 180) % 360 - 180)

        return when {
            diff <= 6 -> "Conjunction"
            abs(diff - 60) <= 4 -> "Sextile"
            abs(diff - 90) <= 5 -> "Square"
            abs(diff - 120) <= 6 -> "Trine"
            abs(diff - 180) <= 6 -> "Opposition"
            else -> null
        }
    }
}
