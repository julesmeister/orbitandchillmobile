package com.julesmeister.orbitandchill.service.insights

/**
 * Parental Wound Interpretations
 *
 * Deep, narrative interpretations for aspect patterns that indicate
 * parental wounding — the kind of insights that make clients cry
 * because they feel truly seen for the first time.
 *
 * Moon = Mother/nurturing figure
 * Saturn = Father/authority figure
 * Pluto = Power dynamics, control, enmeshment
 * Chiron = Core wound
 */
object ParentalWoundInterpretations {

    data class WoundInterpretation(
        val title: String,
        val wound: String,
        val pattern: String,
        val healing: String
    )

    /** Moon-Saturn aspects: The "conditional love" wound */
    val moonSaturnAspects = mapOf(
        "conjunction" to WoundInterpretation(
            title = "The Responsible Child",
            wound = "You learned very early that emotions were a luxury you couldn't afford. Your mother (or primary caregiver) may have been emotionally unavailable, depressed, or burdened — and you became the little adult in the family. You felt that love had to be earned through good behavior, achievement, or taking care of others.",
            pattern = "As an adult, you struggle to let yourself be vulnerable. You equate being emotional with being weak. You may attract partners who need you to be the 'strong one,' or you withdraw emotionally when things get intense. You have an inner critic that sounds suspiciously like a parent.",
            healing = "Learning that your feelings are valid and that you don't have to earn love. The breakthrough comes when you allow yourself to need someone without feeling ashamed of it."
        ),
        "square" to WoundInterpretation(
            title = "Love vs. Duty",
            wound = "Your emotional needs and the expectations placed on you were constantly at war. Your mother's nurturing style clashed with a rigid, demanding, or emotionally cold family structure. You felt you had to choose between what you felt and what was expected — and feelings always lost.",
            pattern = "You oscillate between emotional neediness and cold self-sufficiency. Intimacy feels like a trap — the closer someone gets, the more you fear being controlled or judged. You may sabotage relationships just when they start feeling safe, because 'safe' never lasted in childhood.",
            healing = "Integrating your emotional needs with your sense of responsibility. You don't have to be either the needy child or the stoic adult — you can be both tender and strong."
        ),
        "opposition" to WoundInterpretation(
            title = "The Divided Loyalty",
            wound = "You experienced a deep split between your parents or between nurturing and authority. One parent represented warmth and emotion; the other represented rules, restriction, or absence. You felt caught in the middle, unable to fully please either side.",
            pattern = "In relationships, you project this split — you may be drawn to partners who are either very nurturing or very authoritative, but rarely both. You struggle to balance your need for security with your need for emotional closeness. Work-life balance is a constant tension.",
            healing = "Recognizing that you can create inner security while still being emotionally available. The parent figures weren't your fault to reconcile — that was never your job."
        ),
        "trine" to WoundInterpretation(
            title = "The Quiet Strength",
            wound = "While less acute, you internalized a subtle message that maturity meant suppressing emotions. Your family valued composure and resilience, and you learned to handle feelings with a stoic grace that others admire — but it came at the cost of not fully processing your emotions.",
            pattern = "You're everyone's rock, but rarely let anyone be yours. You handle crises beautifully but may not recognize when you're actually hurting. Emotional numbness can creep in disguised as 'having it together.'",
            healing = "Allowing cracks in your composure. Your emotional wisdom is real, but it deepens when you let yourself feel the messy, uncontrolled feelings too."
        ),
        "sextile" to WoundInterpretation(
            title = "The Practical Heart",
            wound = "You learned to channel emotions into productive action. While the wound is gentler, you may still struggle to simply sit with feelings rather than immediately trying to fix or organize them.",
            pattern = "You express care through acts of service rather than words or touch. When overwhelmed, you clean, organize, or work. You're uncomfortable with emotional chaos but excellent at creating structure around feelings.",
            healing = "Recognizing that not everything needs to be fixed. Sometimes love means just being present without an action plan."
        )
    )

    /** Sun-Saturn aspects: The "father wound" / authority wound */
    val sunSaturnAspects = mapOf(
        "conjunction" to WoundInterpretation(
            title = "The Heavy Crown",
            wound = "Your sense of identity is fused with responsibility, duty, and the weight of expectation. Your father may have been a powerful but heavy presence — either demanding perfection or absent, leaving you to fill shoes that were too big. You felt like your childhood was cut short.",
            pattern = "You're driven to prove yourself, but success never feels quite enough. Imposter syndrome runs deep. You may have become your father in ways you swore you wouldn't — either by being overly controlling or by feeling perpetually inadequate despite real achievements.",
            healing = "Separating your worth from your achievements. You are not your résumé. The father's approval you're chasing may be one you need to give yourself."
        ),
        "square" to WoundInterpretation(
            title = "The Blocked Sun",
            wound = "Your father (or authority figures) actively blocked your self-expression, confidence, or creative identity. You may have been criticized for being yourself, told your dreams were impractical, or made to feel that who you are isn't good enough. There's a fundamental tension between who you are and who you were told to be.",
            pattern = "You unconsciously undermine your own success or sabotage yourself just before breaking through. Authority figures trigger you — you either rebel against them or desperately seek their approval. You may swing between grandiose confidence and crushing self-doubt.",
            healing = "Claiming your identity on YOUR terms. The father figure who couldn't see you doesn't get the final word. Your authentic self-expression IS the rebellion that heals."
        ),
        "opposition" to WoundInterpretation(
            title = "The Absent King",
            wound = "Your father was either physically absent, emotionally unavailable, or so dominant that your own identity couldn't develop freely. You were defined by his presence or his absence — either way, he took up all the space in the room.",
            pattern = "You may struggle with authority — becoming either overly compliant or rebellious. In partnerships, you recreate the father dynamic, attracting people who are emotionally distant or controlling. You work harder than anyone else but feel invisible.",
            healing = "Becoming your own authority. You don't need a father figure to validate your path. The throne was always yours to claim."
        ),
        "trine" to WoundInterpretation(
            title = "The Natural Authority",
            wound = "Your father figure provided structure that generally supported your growth, though this came with subtle pressure to conform to a specific mold. You may have been groomed for a path that was meaningful but not entirely yours.",
            pattern = "You handle responsibility well — perhaps too well. You naturally step into leadership but may not question whether it's what you actually want. Your 'duty' and your 'desire' are so intertwined that you can't tell them apart.",
            healing = "Asking yourself: 'Is this what I want, or what I was shaped to want?' Your father's gifts are real — but so is your right to redefine success."
        ),
        "sextile" to WoundInterpretation(
            title = "The Structured Creator",
            wound = "Your father's influence gave you discipline and structure that supports your creative expression, though you may occasionally feel constrained by practicality when you want to dream big.",
            pattern = "You have a healthy relationship with authority and goal-setting, but may underestimate your capacity for spontaneity and wild creative leaps. You play it safe more than necessary.",
            healing = "Trusting that your foundation is strong enough to support bigger risks. Not every creative impulse needs a business plan."
        )
    )

    /** Moon-Pluto aspects: The "enmeshment" / power wound with mother */
    val moonPlutoAspects = mapOf(
        "conjunction" to WoundInterpretation(
            title = "The Consumed Heart",
            wound = "Your emotional world was shaped by a mother (or caregiver) whose love felt consuming, controlling, or psychologically intense. Boundaries didn't exist — you may have been your mother's confidant, therapist, or emotional spouse. Her emotions flooded yours until you couldn't tell whose feelings were whose.",
            pattern = "You experience emotions at a volcanic intensity that both draws and terrifies people. Relationships become all-or-nothing. You fear abandonment but also fear being consumed. Jealousy, possessiveness, or emotional manipulation can surface — patterns inherited directly from the mother dynamic.",
            healing = "Learning where you end and others begin. Your emotional depth is a superpower, not a curse — but only when you choose what to feel rather than being hijacked by inherited patterns."
        ),
        "square" to WoundInterpretation(
            title = "The Power Struggle",
            wound = "Your mother wielded emotional power in ways that felt manipulative, controlling, or suffocating. Love came with strings attached — guilt, obligation, or the threat of emotional withdrawal. You learned that vulnerability could be weaponized.",
            pattern = "You're hypervigilant about power dynamics in relationships. You may control situations to avoid being controlled, or you submit to avoid conflict — then resent it deeply. Trust is hard-won and easily shattered. You have an uncanny ability to read people's true motivations.",
            healing = "Recognizing that not all intimacy is a power game. You can be vulnerable without being destroyed. Your psychological insight is a gift — use it for understanding, not for armor."
        ),
        "opposition" to WoundInterpretation(
            title = "The Emotional Tug-of-War",
            wound = "You experienced your mother's power as something external that pulled against your own emotional needs. She may have been dramatic, emotionally volatile, or manipulative — and you learned to either absorb her intensity or cut off entirely.",
            pattern = "You attract intense emotional connections that mirror the mother dynamic. Partners may be possessive, dramatic, or emotionally overwhelming. You vacillate between deep emotional merging and complete withdrawal. The middle ground feels impossible.",
            healing = "Finding the space between fusion and isolation. You can have deep, transformative love without losing yourself in it."
        ),
        "trine" to WoundInterpretation(
            title = "The Intuitive Depths",
            wound = "Your mother's emotional intensity flowed more naturally, giving you deep psychological insight and emotional resilience. The wound is subtle — you may normalize emotional intensity that others find overwhelming.",
            pattern = "You're naturally drawn to deep emotional experiences and may unconsciously seek out drama or crisis because 'calm' feels boring. Your emotional intelligence is exceptional but you may use it to manage others rather than process your own needs.",
            healing = "Appreciating calm without interpreting it as emptiness. Your depth doesn't require turbulence to be real."
        ),
        "sextile" to WoundInterpretation(
            title = "The Emotional Alchemist",
            wound = "Your relationship with your mother gave you the ability to transform emotional pain into growth, though the lessons came through subtle power dynamics rather than overt control.",
            pattern = "You naturally process and transform emotions, sometimes before fully experiencing them. You're the person friends come to for deep conversations, but you may skip over your own emotional processing.",
            healing = "Slowing down the alchemical process. Not every feeling needs to be immediately transformed into wisdom — sometimes you just need to feel it."
        )
    )

    /** Sun-Pluto aspects: The "power and identity" wound */
    val sunPlutoAspects = mapOf(
        "conjunction" to WoundInterpretation(
            title = "The Phoenix Identity",
            wound = "Your sense of self has been forged through intense, transformative experiences — often involving power struggles with a dominant parent or authority figure. You may have experienced situations where your identity was controlled, suppressed, or had to be rebuilt from ashes.",
            pattern = "You have a magnetic, powerful presence that can intimidate others. You go through dramatic identity reinventions. Control is a central theme — you either seek it or resist it. You sense hidden motives in others because you learned survival required it.",
            healing = "Using your transformative power to empower rather than control. Every death of an old self makes room for a more authentic version of you."
        ),
        "square" to WoundInterpretation(
            title = "The Identity Crisis",
            wound = "Your authentic self-expression was met with power struggles, control, or manipulation from authority figures. Being yourself felt dangerous — visibility meant vulnerability to those who had power over you.",
            pattern = "You hide your true power or wield it in explosive bursts. You may have a public persona that's very different from who you are privately. Authority triggers deep reactions — compliance masking rage, or rebellion masking fear.",
            healing = "Owning your power without apology or disguise. The people who tried to control you had their own wounds — their fear of your power says more about them than about you."
        ),
        "opposition" to WoundInterpretation(
            title = "The Shadow King/Queen",
            wound = "Your identity was shaped by a powerful other — a parent, partner, or authority who either overshadowed you or reflected back a distorted version of who you are. You defined yourself in relation to their power.",
            pattern = "You attract powerful people who challenge your identity. Relationships become arenas of transformation. You may project your own power onto others, then feel diminished by comparison.",
            healing = "Reclaiming the power you've given away. The throne isn't theirs — it never was. Your power and their power can coexist."
        )
    )

    /**
     * Get parental wound interpretation for an aspect between two planets
     */
    fun getWound(planet1: String, planet2: String, aspect: String): WoundInterpretation? {
        val p1 = planet1.lowercase()
        val p2 = planet2.lowercase()
        val asp = aspect.lowercase()

        return when {
            (p1 == "moon" && p2 == "saturn") || (p1 == "saturn" && p2 == "moon") ->
                moonSaturnAspects[asp]
            (p1 == "sun" && p2 == "saturn") || (p1 == "saturn" && p2 == "sun") ->
                sunSaturnAspects[asp]
            (p1 == "moon" && p2 == "pluto") || (p1 == "pluto" && p2 == "moon") ->
                moonPlutoAspects[asp]
            (p1 == "sun" && p2 == "pluto") || (p1 == "pluto" && p2 == "sun") ->
                sunPlutoAspects[asp]
            else -> null
        }
    }
}
