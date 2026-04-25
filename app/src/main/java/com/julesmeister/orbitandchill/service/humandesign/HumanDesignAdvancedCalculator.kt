package com.julesmeister.orbitandchill.service.humandesign

/**
 * Advanced Human Design calculations
 * Incarnation Cross, Variables, Circuitry, Hanging Gates, Transits
 */

// ── Incarnation Cross Calculator ───────────────────────────────────────────

fun calculateIncarnationCross(
    personalitySunGate: Int,
    personalitySunLine: Int,
    personalityEarthGate: Int,
    personalityEarthLine: Int,
    designSunGate: Int,
    designSunLine: Int,
    designEarthGate: Int,
    designEarthLine: Int
): IncarnationCross {
    val crossName = getIncarnationCrossName(personalitySunGate, designSunGate)
    val theme = getIncarnationCrossTheme(personalitySunGate, designSunGate)
    val lifePurpose = getLifePurpose(personalitySunGate, personalityEarthGate, designSunGate, designEarthGate)

    return IncarnationCross(
        name = crossName,
        theme = theme,
        lifePurpose = lifePurpose,
        personalitySunGate = personalitySunGate,
        personalitySunLine = personalitySunLine,
        personalityEarthGate = personalityEarthGate,
        personalityEarthLine = personalityEarthLine,
        designSunGate = designSunGate,
        designSunLine = designSunLine,
        designEarthGate = designEarthGate,
        designEarthLine = designEarthLine
    )
}

private fun getIncarnationCrossName(sunGate: Int, designSunGate: Int): String {
    // Simplified cross naming based on Sun gates
    val crosses = mapOf(
        Pair(1, 1) to "Right Angle Cross of the Sphinx",
        Pair(2, 2) to "Left Angle Cross of the Sphinx",
        Pair(3, 3) to "Right Angle Cross of Explanation",
        Pair(4, 4) to "Left Angle Cross of Explanation",
        Pair(5, 5) to "Right Angle Cross of Service",
        Pair(6, 6) to "Left Angle Cross of Service",
        Pair(7, 7) to "Right Angle Cross of the Alpha",
        Pair(8, 8) to "Left Angle Cross of the Alpha",
        Pair(9, 9) to "Right Angle Cross of Planning",
        Pair(10, 10) to "Left Angle Cross of Planning",
        Pair(11, 11) to "Right Angle Cross of Explanation",
        Pair(12, 12) to "Left Angle Cross of Explanation",
        Pair(13, 13) to "Right Angle Cross of the Prodigal",
        Pair(14, 14) to "Left Angle Cross of the Prodigal",
        Pair(15, 15) to "Right Angle Cross of the Wounded Healer",
        Pair(16, 16) to "Left Angle Cross of the Wounded Healer",
        Pair(17, 17) to "Right Angle Cross of Service",
        Pair(18, 18) to "Left Angle Cross of Service",
        Pair(19, 19) to "Right Angle Cross of the Sleeping Phoenix",
        Pair(20, 20) to "Left Angle Cross of the Sleeping Phoenix",
        Pair(21, 21) to "Right Angle Cross of the Phoenix",
        Pair(22, 22) to "Left Angle Cross of the Phoenix",
        Pair(23, 23) to "Right Angle Cross of Structure",
        Pair(24, 24) to "Left Angle Cross of Structure",
        Pair(25, 25) to "Right Angle Cross of Love",
        Pair(26, 26) to "Left Angle Cross of Love",
        Pair(27, 27) to "Right Angle Cross of Caring",
        Pair(28, 28) to "Left Angle Cross of Caring",
        Pair(29, 29) to "Right Angle Cross of the Descending",
        Pair(30, 30) to "Left Angle Cross of the Descending",
        Pair(31, 31) to "Right Angle Cross of the Alpha",
        Pair(32, 32) to "Left Angle Cross of the Alpha",
        Pair(33, 33) to "Right Angle Cross of the Prodigal",
        Pair(34, 34) to "Left Angle Cross of the Prodigal",
        Pair(35, 35) to "Right Angle Cross of the Sphinx",
        Pair(36, 36) to "Left Angle Cross of the Sphinx",
        Pair(37, 37) to "Right Angle Cross of the Phoenix",
        Pair(38, 38) to "Left Angle Cross of the Phoenix",
        Pair(39, 39) to "Right Angle Cross of the Sleeping Phoenix",
        Pair(40, 40) to "Left Angle Cross of the Sleeping Phoenix",
        Pair(41, 41) to "Right Angle Cross of the Descending",
        Pair(42, 42) to "Left Angle Cross of the Descending",
        Pair(43, 43) to "Right Angle Cross of Structure",
        Pair(44, 44) to "Left Angle Cross of Structure",
        Pair(45, 45) to "Right Angle Cross of Love",
        Pair(46, 46) to "Left Angle Cross of Love",
        Pair(47, 47) to "Right Angle Cross of Caring",
        Pair(48, 48) to "Left Angle Cross of Caring",
        Pair(49, 49) to "Right Angle Cross of the Wounded Healer",
        Pair(50, 50) to "Left Angle Cross of the Wounded Healer",
        Pair(51, 51) to "Right Angle Cross of the Sphinx",
        Pair(52, 52) to "Left Angle Cross of the Sphinx",
        Pair(53, 53) to "Right Angle Cross of Service",
        Pair(54, 54) to "Left Angle Cross of Service",
        Pair(55, 55) to "Right Angle Cross of the Phoenix",
        Pair(56, 56) to "Left Angle Cross of the Phoenix",
        Pair(57, 57) to "Right Angle Cross of the Descending",
        Pair(58, 58) to "Left Angle Cross of the Descending",
        Pair(59, 59) to "Right Angle Cross of Service",
        Pair(60, 60) to "Left Angle Cross of Service",
        Pair(61, 61) to "Right Angle Cross of Explanation",
        Pair(62, 62) to "Left Angle Cross of Explanation",
        Pair(63, 63) to "Right Angle Cross of Structure",
        Pair(64, 64) to "Left Angle Cross of Structure"
    )
    return crosses[Pair(sunGate, designSunGate)] ?: "Juxtaposition Cross"
}

private fun getIncarnationCrossTheme(sunGate: Int, designSunGate: Int): String {
    return when (sunGate) {
        1 -> "Self-expression and leadership"
        2 -> "Direction and higher guidance"
        3 -> "Innovation and mutation"
        4 -> "Logic and structure"
        5 -> "Rhythm and waiting"
        6 -> "Emotional intimacy"
        7 -> "Leadership and direction"
        8 -> "Contribution and service"
        9 -> "Focus and concentration"
        10 -> "Self-love and awakening"
        11 -> "Curiosity and exploration"
        12 -> "Openness and communication"
        13 -> "Leadership and guidance"
        14 -> "Empowerment and skills"
        15 -> "Love and magnetism"
        16 -> "Skills and talents"
        17 -> "Opinion and acceptance"
        18 -> "Judgment and correction"
        19 -> "Need and synthesis"
        20 -> "Charisma and communication"
        21 -> "Will and control"
        22 -> "Openness and emotion"
        23 -> "Structure and logic"
        24 -> "Rationalization and awareness"
        25 -> "Universal love and initiation"
        26 -> "Ego and surrender"
        27 -> "Caring and nourishment"
        28 -> "Struggle and perseverance"
        29 -> "Commitment and discovery"
        30 -> "Desire and recognition"
        31 -> "Leadership and influence"
        32 -> "Transformation and continuity"
        33 -> "Leadership and retreat"
        34 -> "Power and charisma"
        35 -> "Change and progression"
        36 -> "Crisis and emotion"
        37 -> "Friendship and community"
        38 -> "Struggle and seeker"
        39 -> "Emotion and provocation"
        40 -> "Will and support"
        41 -> "Dream and contraction"
        42 -> "Growth and maturity"
        43 -> "Insight and breakthrough"
        44 -> "Surrender and efficiency"
        45 -> "Gathering and sharing"
        46 -> "Determination and success"
        47 -> "Abstraction and mental clarity"
        48 -> "Depth and wisdom"
        49 -> "Principles and synthesis"
        50 -> "Values and preservation"
        51 -> "Initiation and shock"
        52 -> "Stillness and concentration"
        53 -> "Development and maturation"
        54 -> "Transformation and ambition"
        55 -> "Spirit and emotional abundance"
        56 -> "Stimulation and expansion"
        57 -> "Intuition and clarity"
        58 -> "Joy and aliveness"
        59 -> "Dissemination and sexuality"
        60 -> "Truth and acceptance"
        61 -> "Inner truth and mystery"
        62 -> "Details and logic"
        63 -> "Doubt and investigation"
        64 -> "Confusion and possibilities"
        else -> "Unique life path"
    }
}

private fun getLifePurpose(pSun: Int, pEarth: Int, dSun: Int, dEarth: Int): String {
    return "Your life purpose blends the energies of gates $pSun, $pEarth, $dSun, and $dEarth. " +
            "This creates a unique theme for your journey, guiding you toward specific opportunities " +
            "and relationships that align with your authentic self."
}
