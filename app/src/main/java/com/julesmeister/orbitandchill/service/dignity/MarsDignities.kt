package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Mars dignity interpretations
 */
object MarsDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Mars",
            sign = "Aries/Scorpio",
            dignityType = DignityType.DOMICILE,
            overview = "Mars in Aries or Scorpio is in its domicile, giving powerful drive and effective action. In Aries, Mars expresses as direct, pioneering courage. In Scorpio, as strategic power and transformative will. Either placement strengthens your ability to assert yourself, pursue goals, and overcome obstacles.",
            strengths = listOf(
                "Strong will and determination",
                "Courage to face challenges and take risks",
                "Ability to assert yourself effectively",
                "Natural competitive drive and fighting spirit",
                "Direct action (Aries) or strategic power (Scorpio)",
                "Physical energy and vitality",
                "Capacity to overcome obstacles and opposition"
            ),
            howToUse = """
In Aries: Your gift is direct, immediate, courageous action. When others hesitate, you move. Use this in situations requiring quick decisions, bold initiatives, or pioneering efforts. Don't second-guess your instincts - act on them. Your warrior energy is meant to be expressed directly. Channel it into physical activity, competition, or causes that need a champion. Lead from the front. Start things. Be first. Your courage gives others permission to be brave.

In Scorpio: Your gift is strategic power and sustained intensity. You can commit to long-term goals with laser focus. Use this in situations requiring depth, persistence, and transformative power. Your intensity isn't too much - it's your strength. Channel it into deep work, psychological transformation, or situations requiring sustained will. You can handle intensity others avoid. Your power is meant to transform, not just to act.

Either way: Honor your warrior nature. You're built for challenge, competition, and conquest. Physical expression is essential - exercise, sports, martial arts, or active work. Don't suppress your fighting spirit; direct it toward worthy goals. Assert yourself clearly. Set boundaries firmly. Take what you want through direct action.
            """.trimIndent(),
            examples = listOf(
                "Use your courage in leadership or pioneering efforts",
                "Channel competitive drive into sports or challenging goals",
                "Assert boundaries and needs clearly and directly",
                "Take decisive action when situations require courage",
                "Express warrior energy through physical activity or worthy causes"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Mars",
            sign = "Capricorn",
            dignityType = DignityType.EXALTATION,
            overview = "Mars exalted in Capricorn brings disciplined, strategic action to peak effectiveness. Your drive is controlled, ambitious, and directed toward lasting achievement. You combine martial energy with saturnian discipline, making you exceptionally capable of sustained effort and strategic success.",
            strengths = listOf(
                "Exceptional self-discipline and controlled power",
                "Strategic, long-term approach to goals",
                "Ability to sustain effort over time",
                "Ambition combined with patient execution",
                "Professional competence and mastery",
                "Authority and leadership through proven capability",
                "Turning obstacles into achievements"
            ),
            howToUse = """
Your gift is controlled, strategic power directed toward concrete achievement. You don't just act - you plan, execute, and accomplish. Use this in professional contexts requiring sustained effort, strategic thinking, and real results. You excel at turning ambition into reality through disciplined action.

Play the long game. Others may have more immediate fire, but your strength is persistence. Set ambitious goals and work toward them systematically. Your ability to delay gratification and maintain effort over time is exceptional. Use it to build real, lasting achievement.

Lead through competence. Your authority doesn't come from force or charisma - it comes from proven capability. You earn respect through results. Continue building your skills and demonstrating your mastery. Your leadership is based on being genuinely capable.

Channel martial energy professionally. You have the warrior's drive combined with professional discipline. This makes you formidable in career, business, or any arena requiring both ambition and execution. Your competitive energy is expressed through real-world success, not just action for its own sake.
            """.trimIndent(),
            examples = listOf(
                "Build professional mastery through disciplined effort",
                "Pursue ambitious goals with strategic, sustained action",
                "Lead through demonstrated competence and results",
                "Turn obstacles into opportunities for achievement",
                "Exercise self-control while maintaining powerful drive"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Mars",
            sign = "Libra/Taurus",
            dignityType = DignityType.DETRIMENT,
            overview = "Mars in Libra or Taurus (detriment) experiences difficulty with direct action and assertion. In Libra, drive meets need for harmony. In Taurus, quick action meets slow deliberation. This challenges you to develop strategic action that includes consideration and patience.",
            challenges = listOf(
                "Difficulty acting decisively without considering all perspectives (Libra)",
                "Passive-aggressive behavior instead of direct assertion",
                "Anger that's suppressed or expressed indirectly",
                "Slow to anger but explosive when pushed (Taurus)",
                "Difficulty with confrontation or conflict",
                "Hesitation and second-guessing (Libra)",
                "Stubbornness replacing flexibility (Taurus)"
            ),
            howToWorkAround = """
For Libra Mars: Your consideration of others' perspectives isn't weakness - it can be strategic strength. But you must learn to act decisively even when consensus isn't possible. Not every action requires everyone's agreement. Practice making decisions and taking action even when someone might be unhappy.

Develop direct assertion that includes diplomacy. You can be both considerate AND clear. "I understand your perspective, and I'm choosing this course" is valid. Direct doesn't mean rude - it means clear. Your natural diplomacy is an asset when combined with decisiveness, not instead of it.

For Taurus Mars: Your deliberate approach isn't slowness - it's thoroughness. But learn to act before you have complete certainty. Some situations require action with imperfect information. Practice responding, not just reacting. Build flexibility into your strength.

For both: Learn that assertion doesn't threaten relationship or stability. You can have strong boundaries AND harmony, decisive action AND consideration. The key is integrating both, not choosing between them. Your challenge makes you more thoughtful in action - that's valuable when you don't let it paralyze you.
            """.trimIndent(),
            strengths = listOf(
                "Thoughtful action that considers consequences (Libra)",
                "Diplomatic assertion that maintains relationships",
                "Patient, sustained effort (Taurus)",
                "Strategic thinking before acting",
                "Learning to balance action with consideration",
                "Steady determination once committed (Taurus)"
            ),
            examples = listOf(
                "Practice decisive action even without full consensus",
                "Assert boundaries clearly while maintaining diplomacy",
                "Develop flexibility alongside your natural persistence",
                "Express anger directly and constructively",
                "Take action at appropriate speed - not always fast, not always slow"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Mars",
            sign = "Cancer",
            dignityType = DignityType.FALL,
            overview = "Mars in Cancer (fall) experiences action disrupted by emotional sensitivity. Drive becomes defensive rather than assertive. You may act from hurt feelings rather than clear will. This challenges you to develop protective courage - learning that true strength includes emotional awareness.",
            challenges = listOf(
                "Action motivated by emotional reactivity rather than clear will",
                "Defensive aggression instead of healthy assertion",
                "Difficulty knowing what you want independent of emotional state",
                "Passive-aggressive behavior to avoid direct conflict",
                "Taking things personally and responding emotionally",
                "Anger tied to feeling hurt or unsafe",
                "Difficulty asserting without emotional charge"
            ),
            howToWorkAround = """
The key is learning to feel your feelings AND choose your actions consciously. Emotions inform you, but they don't have to control you. You can feel hurt and still respond effectively. You can feel angry and still choose how to express it.

Develop emotional clarity before action. When you feel the urge to act, pause and identify the feeling beneath it. Are you hurt? Scared? Angry? Once you name the emotion, you can respond to the actual need rather than reacting to the feeling. This isn't suppression - it's emotional intelligence leading to effective action.

Practice protective rather than defensive action. Your instinct is to defend when you feel threatened emotionally. But real strength is protecting what matters (yourself, loved ones, values) without attacking. You can set firm boundaries from a place of strength rather than reacting from a place of hurt.

Use your emotional awareness as strength. Your sensitivity to emotional undercurrents is valuable - you can sense tension or threat that others miss. When combined with conscious action rather than reaction, this makes you capable of both fierce protection and genuine caring. Your warrior energy can protect and nurture simultaneously.
            """.trimIndent(),
            strengths = listOf(
                "Fierce protectiveness of loved ones and values",
                "Emotional awareness informing action",
                "Capacity to fight for what you care about deeply",
                "Courage that includes vulnerability",
                "Developing conscious choice in emotional situations",
                "Strength that can be both fierce and caring"
            ),
            examples = listOf(
                "Pause to identify emotions before acting on them",
                "Protect what matters without attacking from hurt",
                "Express anger about the real issue, not the emotional trigger",
                "Use emotional sensitivity to inform strategic action",
                "Practice asserting needs clearly rather than defensively"
            )
        )
    )
}
