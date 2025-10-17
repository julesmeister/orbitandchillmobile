package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Saturn dignity interpretations
 */
object SaturnDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Saturn",
            sign = "Capricorn/Aquarius",
            dignityType = DignityType.DOMICILE,
            overview = "Saturn in Capricorn or Aquarius is in its domicile, bringing powerful discipline and authentic authority. In Capricorn, Saturn expresses as practical mastery and sustained achievement. In Aquarius, as structured innovation and social responsibility. Either placement strengthens your ability to build lasting structures and exercise wise authority.",
            strengths = listOf(
                "Natural self-discipline and capacity for sustained effort",
                "Ability to build lasting structures and achievements",
                "Authentic authority earned through mastery",
                "Patience and realistic understanding of time",
                "Maturity and wisdom that comes through experience",
                "Practical mastery (Capricorn) or structured innovation (Aquarius)",
                "Ability to handle responsibility and limitation effectively"
            ),
            howToUse = """
In Capricorn: Your gift is turning discipline into mastery and effort into achievement. You understand that real success requires sustained work, that authority must be earned, that structures must be built carefully. Use this in professional contexts where results matter more than promises. Build your career systematically. Develop genuine competence. Your ability to delay gratification and work patiently toward goals is exceptional. Take on responsibility you can handle and fulfill it completely. Your authority grows naturally from demonstrated capability.

In Aquarius: Your gift is structured innovation - you can create systems that serve progress, discipline that supports freedom, authority that benefits the collective. Use this in contexts requiring both structure and innovation. You can build frameworks for social change, create systems that serve humanity, exercise authority that respects individual freedom. Your discipline serves your ideals rather than just personal ambition.

Either way: Trust your capacity for sustained effort. Your ability to work patiently, build systematically, and fulfill responsibilities is a profound strength. Take on worthy long-term goals. Build structures that last. Earn authority through genuine mastery. Your discipline creates freedom; your structures enable possibility.
            """.trimIndent(),
            examples = listOf(
                "Build professional mastery through patient, sustained effort",
                "Take on significant responsibilities and fulfill them completely",
                "Create lasting structures or systems in your field",
                "Exercise authority earned through demonstrated competence",
                "Use discipline to achieve ambitious long-term goals"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Saturn",
            sign = "Libra",
            dignityType = DignityType.EXALTATION,
            overview = "Saturn exalted in Libra brings balanced judgment and fair authority to peak expression. Your discipline includes social grace, and your structures serve harmony and justice. You understand that true authority requires fairness and that lasting achievement includes relationship balance.",
            strengths = listOf(
                "Fair, balanced judgment and decision-making",
                "Authority that serves justice and harmony",
                "Discipline that includes relationship awareness",
                "Ability to create structures that balance competing needs",
                "Maturity in partnership and collaboration",
                "Strategic thinking that considers all perspectives",
                "Building lasting relationships through commitment"
            ),
            howToUse = """
Your gift is disciplined fairness - the ability to make hard decisions that serve justice and balance. Use this in roles requiring judgment, mediation, or leadership that must balance diverse needs. Your authority is enhanced by your fairness, your structures strengthened by their balance.

Build through partnership. Unlike Saturn in Capricorn which achieves alone, you excel at sustained collaboration. Long-term partnerships, carefully structured agreements, committed relationships - these are your domain. Your ability to maintain balance over time is exceptional.

Exercise authority with grace. Your discipline doesn't have to be harsh to be effective. Fair, balanced, considerate - and still firm. Your structures can serve relationship while maintaining integrity. Use this to create frameworks that honor both individual needs and collective harmony.

Make difficult decisions with consideration. You can hold boundaries AND maintain relationship. You can be fair AND decisive. You can structure things for the long-term AND consider immediate impact on people. This integration of Saturn's discipline with Libra's balance makes you capable of wise, sustainable leadership.
            """.trimIndent(),
            examples = listOf(
                "Exercise leadership that balances diverse needs fairly",
                "Build lasting partnerships through sustained commitment",
                "Make difficult decisions that serve justice",
                "Create structures that honor both individuals and relationships",
                "Maintain fairness while exercising necessary authority"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Saturn",
            sign = "Cancer/Leo",
            dignityType = DignityType.DETRIMENT,
            overview = "Saturn in Cancer or Leo (detriment) experiences difficulty with emotional warmth and creative expression within structure. In Cancer, discipline meets emotional flow. In Leo, restriction meets creative self-expression. This challenges you to develop structures that support rather than suppress emotion and creativity.",
            challenges = listOf(
                "Emotional needs conflicting with responsibility (Cancer)",
                "Feeling structure and duty suppress emotional expression",
                "Creative spontaneity restricted by discipline or fear (Leo)",
                "Difficulty receiving or expressing emotional warmth",
                "Authority feeling cold or harsh",
                "Responsibility without joy or playfulness (Leo)",
                "Taking on too much emotional responsibility (Cancer)"
            ),
            howToWorkAround = """
For Cancer Saturn: The key is integrating emotional awareness with structure. Real maturity includes feelings, doesn't suppress them. Learn that responsibility can coexist with emotional expression, that structure can support emotional needs rather than restricting them.

Give yourself permission to have emotional needs while being responsible. You don't have to choose. Create structures that honor your emotional life - regular time with family, scheduled self-care, boundaries that protect your feelings. Your discipline can serve your emotional wellbeing, not oppose it.

For Leo Saturn: Learn that structure can support creativity, discipline can enhance self-expression. Real artistic mastery requires practice and discipline. Authority doesn't have to dim your light - it can give you platform to shine more effectively.

Allow yourself joy within responsibility. Work doesn't have to be joyless to be serious. Achievement can be playful. Authority can be warm. Your creative self-expression actually benefits from structure that channels it effectively. Stop seeing discipline and joy as opposites.

For both: You're learning that real maturity includes the fullness of being human - emotions (Cancer), creativity and joy (Leo), alongside responsibility and discipline. Structure that supports human needs is stronger than structure that suppresses them. Your challenge is creating warm, alive discipline rather than cold duty.
            """.trimIndent(),
            strengths = listOf(
                "Developing emotional maturity that includes feelings (Cancer)",
                "Learning to structure creativity rather than suppress it (Leo)",
                "Authority that becomes warmer through conscious work",
                "Discipline that serves joy and emotional wellbeing",
                "Creating structures that support human needs",
                "Maturity that includes the full self"
            ),
            examples = listOf(
                "Create structures that support emotional needs and creativity",
                "Practice responsibility that includes emotional expression",
                "Use discipline to enhance rather than restrict self-expression",
                "Exercise warm, encouraging authority",
                "Find joy within structure rather than despite it"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Saturn",
            sign = "Aries",
            dignityType = DignityType.FALL,
            overview = "Saturn in Aries (fall) experiences discipline disrupted by impulsive action. Patience conflicts with need for immediate results. You may struggle between restraint and bold initiative. This challenges you to develop disciplined courage - learning that real strength includes both action and restraint.",
            challenges = listOf(
                "Impatience with necessary processes or delays",
                "Impulsive action undermining long-term plans",
                "Frustration with limitations and restrictions",
                "Difficulty with sustained effort - wanting immediate results",
                "Authority that feels restrictive rather than earned",
                "Either too reckless or too restricted - difficulty finding balance",
                "Anger at obstacles that require patience"
            ),
            howToWorkAround = """
The key is integrating courage with discipline, immediacy with patience. You don't have to choose between bold action and sustained effort. Real mastery requires both - knowing when to act decisively and when to persist patiently.

Learn strategic initiative. You want to act NOW, but some goals require time. Practice identifying which situations need immediate action and which need sustained effort. Your courage is valuable when applied strategically. Not everything requires immediate response; not everything can wait. Develop discernment.

Build discipline around what you care about. You resist arbitrary restrictions but can commit to goals you genuinely value. Channel your warrior energy into long-term achievements you actually want. Your impatience becomes drive when directed toward meaningful goals. Use your urgency to maintain momentum rather than to scatter effort.

Practice patience with your impatience. You'll never be naturally patient, but you can develop functional discipline. Use tools, systems, and accountability to maintain effort when enthusiasm wanes. Your challenge is sustaining initial courage long enough to achieve real results.

Reframe obstacles as challenges. Your instinct is to fight restrictions or give up when things take time. But real achievement requires working with and through obstacles. Your warrior nature can handle this if you frame it as conquest rather than limitation. Master the obstacle; don't just resist it.
            """.trimIndent(),
            strengths = listOf(
                "Ability to take bold, courageous action",
                "Drive and initiative that overcomes inertia",
                "Pioneering spirit willing to start difficult things",
                "Learning to combine courage with sustained effort",
                "Developing disciplined courage through conscious work",
                "Quick response when situations truly need immediate action"
            ),
            examples = listOf(
                "Apply your courage to long-term goals you genuinely care about",
                "Develop strategic timing - knowing when to act and when to persist",
                "Use your impatience as drive rather than as excuse to quit",
                "Practice functional discipline even when it feels restrictive",
                "Frame obstacles as challenges to master rather than reasons to give up"
            )
        )
    )
}
