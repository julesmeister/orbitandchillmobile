package com.julesmeister.orbitandchill.service.synastry.outer

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Mars aspects to outer planets (Jupiter, Saturn, Uranus, Neptune, Pluto)
 * These aspects bring ambitious action, disciplined energy, revolutionary drive, spiritual action, and transformative power
 */
object MarsOuterPlanetSynastry {
    val interpretations = mapOf(
        // Mars-Jupiter Aspects - Action and Expansion
        "Mars-Jupiter-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Conjunction",
            interpretation = "Energizing, adventurous connection. The Jupiter person expands the Mars person's drive and ambition, while the Mars person activates Jupiter's enthusiasm. This aspect creates mutual motivation for adventure, accomplishment, and taking risks together.",
            relationshipTheme = "Adventurous Drive",
            strengths = listOf("Mutual motivation", "Adventure", "Confidence", "Accomplishment", "Enthusiasm"),
            challenges = listOf("Over-confidence", "Recklessness", "Excess", "Over-reaching")
        ),
        "Mars-Jupiter-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Trine",
            interpretation = "Flowing energy and optimistic action. The Jupiter person naturally supports the Mars person's initiatives, while the Mars person energizes Jupiter's expansion. This aspect creates easy accomplishment, shared adventures, and mutual encouragement.",
            relationshipTheme = "Flowing Success",
            strengths = listOf("Easy success", "Shared adventures", "Confidence", "Mutual encouragement", "Optimistic action"),
            challenges = listOf("May take for granted", "Over-confidence", "Recklessness")
        ),
        "Mars-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Supportive action and growing confidence. The Jupiter person encourages the Mars person's initiatives with conscious support. This aspect creates mutual motivation and accomplishment through effort.",
            relationshipTheme = "Motivated Action",
            strengths = listOf("Mutual motivation", "Supportive action", "Growing confidence", "Shared goals", "Positive energy"),
            challenges = listOf("Requires active engagement", "May not manifest without effort", "Needs conscious support")
        ),
        "Mars-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Dynamic polarity between action and expansion. The Jupiter person encourages the Mars person's ambitions, while the Mars person energizes Jupiter's optimism. This aspect creates mutual motivation but potential recklessness.",
            relationshipTheme = "Ambitious Polarity",
            strengths = listOf("Mutual motivation", "Complementary drive", "Ambitious energy", "Confidence", "Shared goals"),
            challenges = listOf("Recklessness", "Over-reaching", "Different approaches", "Excessive risk-taking", "Lack of caution")
        ),

        // Mars-Saturn Aspects - Action and Discipline
        "Mars-Saturn-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Conjunction",
            interpretation = "Disciplined, controlled energy dynamic. The Saturn person restricts or channels the Mars person's drive, while the Mars person activates Saturn's sense of responsibility. This aspect creates disciplined accomplishment or frustration and blocked energy.",
            relationshipTheme = "Controlled Energy",
            strengths = listOf("Discipline", "Controlled action", "Long-term building", "Patience", "Strategic planning"),
            challenges = listOf("Frustration", "Blocked energy", "Mars feels restricted", "Anger at limits", "Coldness")
        ),
        "Mars-Saturn-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Trine",
            interpretation = "Harmonious discipline and productive energy. The Saturn person helps the Mars person channel energy productively, while the Mars person energizes Saturn's plans. This aspect creates steady, strategic accomplishment together.",
            relationshipTheme = "Strategic Action",
            strengths = listOf("Productive energy", "Discipline", "Strategic action", "Steady progress", "Mutual respect"),
            challenges = listOf("May lack spontaneity", "Too cautious", "Controlled")
        ),
        "Mars-Saturn-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Square",
            interpretation = "Frustrating energy blockage and conflict. The Saturn person blocks or criticizes the Mars person's actions, while the Mars person rebels against Saturn's restrictions. This difficult aspect creates anger, frustration, and power struggles.",
            relationshipTheme = "Blocked Energy",
            strengths = listOf("Learning discipline", "Patience development", "Overcoming obstacles", "Strength through resistance"),
            challenges = listOf("Frustration", "Anger", "Blocked action", "Criticism", "Feeling inadequate", "Resentment")
        ),
        "Mars-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Constructive discipline and productive action. The Saturn person helps the Mars person channel energy effectively with trust. This aspect creates steady accomplishment through mutual effort.",
            relationshipTheme = "Productive Discipline",
            strengths = listOf("Constructive action", "Productive discipline", "Steady progress", "Mutual respect", "Strategic planning"),
            challenges = listOf("Needs trust to develop", "May feel restrictive", "Requires patience")
        ),
        "Mars-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized energy dynamic between drive and discipline. The Saturn person represents control to the Mars person, while the Mars person embodies action Saturn must manage. This aspect creates productive tension or frustration.",
            relationshipTheme = "Action vs Control",
            strengths = listOf("Complementary energy", "Learning balance", "Productive discipline", "Strategic action"),
            challenges = listOf("Frustration", "Blocked energy", "Anger", "Different approaches", "Power struggles")
        ),

        // Mars-Uranus Aspects - Revolutionary Action
        "Mars-Uranus-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Conjunction",
            interpretation = "Explosive, exciting energy connection. The Uranus person electrifies the Mars person's drive and desire, while the Mars person activates Uranus's rebellious energy. This aspect creates exciting, impulsive action but potential accidents or sudden breakups.",
            relationshipTheme = "Electric Action",
            strengths = listOf("Excitement", "Innovation", "Breakthrough action", "Liberation", "Authentic expression"),
            challenges = listOf("Impulsiveness", "Accidents", "Instability", "Recklessness", "Sudden conflicts")
        ),
        "Mars-Uranus-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Trine",
            interpretation = "Flowing innovation and liberated action. The Uranus person inspires the Mars person to act authentically and originally, while the Mars person energizes Uranus's innovations. This aspect creates progressive, exciting action together.",
            relationshipTheme = "Progressive Action",
            strengths = listOf("Original action", "Innovation", "Freedom", "Excitement", "Authentic expression"),
            challenges = listOf("May lack follow-through", "Too impulsive", "Unstable")
        ),
        "Mars-Uranus-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Square",
            interpretation = "Volatile, accident-prone energy. The Uranus person's erratic energy disrupts the Mars person's actions, while the Mars person triggers Uranus's rebellious outbursts. This dangerous aspect creates sudden conflicts, accidents, or explosive breakups.",
            relationshipTheme = "Explosive Conflict",
            strengths = listOf("Breaking patterns", "Liberation", "Authentic action", "Awakening"),
            challenges = listOf("Accidents", "Explosive fights", "Sudden endings", "Recklessness", "Instability", "Violence potential")
        ),
        "Mars-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Innovative action and refreshing energy. The Uranus person inspires the Mars person's originality with openness. This aspect creates progressive action through conscious collaboration.",
            relationshipTheme = "Innovative Drive",
            strengths = listOf("Original action", "Innovative energy", "Fresh approaches", "Mutual inspiration", "Progressive drive"),
            challenges = listOf("Requires openness to change", "May not manifest spontaneously", "Needs engagement")
        ),
        "Mars-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric polarity between action and revolution. The Uranus person represents radical change to the Mars person, while the Mars person embodies direct action Uranus liberates. This volatile aspect creates excitement and sudden conflicts.",
            relationshipTheme = "Explosive Polarity",
            strengths = listOf("Intense energy", "Complementary action", "Liberation", "Excitement", "Breakthrough potential"),
            challenges = listOf("Volatility", "Accidents", "Sudden conflicts", "Unstable energy", "Recklessness")
        ),

        // Mars-Neptune Aspects - Spiritual Action
        "Mars-Neptune-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Conjunction",
            interpretation = "Confusing, spiritual energy connection. The Neptune person dissolves or confuses the Mars person's drive and desire, while the Mars person tries to activate Neptune's dreams. This aspect creates spiritual action, artistic collaboration, or loss of direction.",
            relationshipTheme = "Spiritual Action",
            strengths = listOf("Spiritual action", "Artistic collaboration", "Compassionate drive", "Selfless action", "Creative energy"),
            challenges = listOf("Confusion", "Loss of direction", "Deception", "Passive-aggression", "Victim/savior dynamics")
        ),
        "Mars-Neptune-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Trine",
            interpretation = "Flowing spiritual and creative energy. The Neptune person inspires the Mars person's compassion and creativity in action, while the Mars person helps Neptune manifest dreams. This aspect creates artistic, spiritual action together.",
            relationshipTheme = "Creative Flow",
            strengths = listOf("Artistic action", "Spiritual energy", "Compassionate drive", "Creative collaboration", "Inspired action"),
            challenges = listOf("May lack boundaries", "Too idealistic", "Avoiding conflict")
        ),
        "Mars-Neptune-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Square",
            interpretation = "Confusing, passive-aggressive dynamics. The Neptune person undermines or confuses the Mars person's actions, while the Mars person feels frustrated by Neptune's evasiveness. This challenging aspect creates passive-aggression, deception, or victim dynamics.",
            relationshipTheme = "Passive Aggression",
            strengths = listOf("Spiritual lessons", "Developing compassion", "Releasing anger", "Creative problem-solving"),
            challenges = listOf("Passive-aggression", "Deception", "Confusion", "Undermining", "Victim/savior", "Sexual deception")
        ),
        "Mars-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle creative action and spiritual drive. The Neptune person offers compassionate, artistic motivation to the Mars person when welcomed. This aspect creates inspired action with conscious intention.",
            relationshipTheme = "Inspired Action",
            strengths = listOf("Creative drive", "Spiritual action", "Compassionate motivation", "Artistic collaboration", "Inspired energy"),
            challenges = listOf("Subtle influence", "May lack direction", "Requires conscious focus")
        ),
        "Mars-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical polarity between action and dissolution. The Neptune person represents spiritual action to the Mars person, while the Mars person embodies direct drive Neptune confuses. This aspect creates creative collaboration or passive-aggressive dynamics.",
            relationshipTheme = "Action vs Confusion",
            strengths = listOf("Creative collaboration", "Spiritual action", "Complementary energy", "Artistic work", "Compassion"),
            challenges = listOf("Confusion", "Passive-aggression", "Lost direction", "Deception", "Victim/savior dynamics")
        ),

        // Mars-Pluto Aspects - Transformative Power
        "Mars-Pluto-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Conjunction",
            interpretation = "Explosive, transformative power connection. The Pluto person profoundly transforms the Mars person's drive and sexuality, while the Mars person triggers Pluto's power. This intense aspect creates obsessive passion, empowerment, or violence potential.",
            relationshipTheme = "Power Passion",
            strengths = listOf("Powerful passion", "Transformation", "Empowerment", "Intense sexuality", "Accomplishment"),
            challenges = listOf("Violence potential", "Obsession", "Power struggles", "Destruction", "Control battles", "Abuse risk")
        ),
        "Mars-Pluto-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Trine",
            interpretation = "Flowing power and transformative action. The Pluto person empowers the Mars person's drive naturally, while the Mars person activates Pluto's transformation. This aspect creates powerful, accomplishing energy together with intense sexuality.",
            relationshipTheme = "Empowered Action",
            strengths = listOf("Powerful action", "Empowerment", "Accomplishment", "Intense sexuality", "Transformation"),
            challenges = listOf("May be too intense", "Difficulty relaxing", "Power focus")
        ),
        "Mars-Pluto-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Square",
            interpretation = "Dangerous power struggles and potential violence. The Pluto person tries to control the Mars person's actions and sexuality, while the Mars person fights back aggressively. This volatile aspect creates explosive conflicts and abuse potential.",
            relationshipTheme = "Violent Power Battles",
            strengths = listOf("Transformation through crisis", "Empowerment after struggle", "Breaking patterns", "Depth"),
            challenges = listOf("Violence potential", "Abuse risk", "Control battles", "Explosive rage", "Destruction", "Obsession")
        ),
        "Mars-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual empowerment and transformative action. The Pluto person offers powerful motivation to the Mars person through trust. This aspect creates deep accomplishment with willing effort.",
            relationshipTheme = "Empowered Drive",
            strengths = listOf("Growing power", "Transformative action", "Deep motivation", "Accomplishment", "Strategic intensity"),
            challenges = listOf("Requires trust", "Needs conscious engagement", "May not activate without intention")
        ),
        "Mars-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Explosive power polarity between action and transformation. The Pluto person represents intense power to the Mars person, while the Mars person embodies direct action Pluto seeks to control. This dangerous aspect creates power battles.",
            relationshipTheme = "Power Opposition",
            strengths = listOf("Powerful energy", "Transformative action", "Complementary power", "Deep intensity", "Accomplishment potential"),
            challenges = listOf("Power struggles", "Violence potential", "Control battles", "Obsession", "Explosive conflicts")
        )
    )
}
