package com.julesmeister.orbitandchill.service.matrix

/**
 * Emotional Nature (Position B) - Month of Birth Energy
 * How you FEEL about everything and process emotions
 */
object EmotionalNatureInterpretations {

    fun getInterpretation(arcana: Int): String {
        return when (arcana) {
            1 -> "Your emotions come out as ACTION. Feeling sad? Time to reorganize your life. Happy? You're starting three new projects. You process feelings by DOING something about them. Sitting with emotions? Not your style—you'd rather fix them."

            2 -> "You feel EVERYTHING, and that's your gift. Your emotional antenna picks up on everyone's moods before they even speak. You process feelings by talking, crying, or creating deep connections. Warning: remember that not everyone's emotions are yours to carry."

            3 -> "Your feelings are VIBRANT. When you're happy, you're glowing. When you're upset, everyone knows. You express emotions through creativity, conversation, and probably your Instagram stories. Keep it real: it's okay to process privately sometimes."

            4 -> "You're the emotional fortress. Feelings? You file them away, deal with them later. You process by building, fixing, or creating structure. Crying at work? Never. Crying at home alone at 2am while organizing your closet? More likely."

            5 -> "Your emotions are RESTLESS. Feeling stuck? You need to move, travel, or at least rearrange your furniture. You process feelings through change and new experiences. Static emotions make you uncomfortable—you need movement to feel free."

            6 -> "Love and harmony are your emotional language. You feel through relationships and beauty. A good playlist, a beautiful sunset, or quality time with loved ones heals your heart. Challenge: learn to sit with discord instead of always seeking peace."

            7 -> "You feel in LAYERS. There's what you show, what you think you feel, and what you actually feel deep down. You process emotions through analysis, solitude, and probably journaling. Surface-level feelings? Not in your vocabulary."

            8 -> "Power and control help you feel safe emotionally. When life feels chaotic, you double down on achievement. You process feelings through accomplishment and proving yourself. Remember: vulnerability is strength, not weakness."

            9 -> "Your emotional range is VAST. You feel not just your feelings but everyone's, plus the weight of the world. You process through helping others, teaching, or finding the lesson. Pro tip: you can't save everyone, and that's okay."

            10 -> "Your emotions are a WHEEL—constantly changing, evolving, surprising even you. What felt important yesterday might not matter today. You process feelings by accepting that change is the only constant. Emotional permanence? Not really your thing."

            11 -> "You feel through your sense of JUSTICE. Unfairness hurts you emotionally more than personal slights. You process feelings by speaking truth and balancing scales. Your emotional trigger? Hypocrisy and lies."

            12 -> "You process emotions by RELEASING them. You're the queen of letting go, surrendering control, and trusting the flow. Holding grudges? Exhausting. You'd rather flip your perspective and move on. Challenge: some things are worth fighting for."

            13 -> "Your emotions are INTENSE. You don't do surface-level feelings—it's all or nothing, deep dive or nothing. You process by transforming, ending old patterns, and rising from the ashes. Small talk about feelings? Not happening."

            14 -> "You feel in BALANCE. Too much emotion? You rationalize. Too logical? You tap into feelings. You process by finding the middle ground and avoiding extremes. Your emotional superpower? Staying calm when everyone else is spiraling."

            15 -> "Your emotions are PASSIONATE and sometimes possessive. You feel desire, attachment, and connection deeply. You process through physical experiences and pleasure. Shadow work: knowing when to release instead of cling."

            16 -> "Your emotions are EXPLOSIVE. When you feel, everyone feels it. You process through breakthrough moments, sudden releases, and sometimes dramatic exits. Slow burn? Nah. You're more of a lightning strike."

            17 -> "You feel through HOPE. Even in dark times, you emotionally orient toward light and possibility. You process feelings by finding meaning, trusting the universe, and sometimes spiritual bypassing. Real talk: it's okay to feel negative emotions fully."

            18 -> "Your emotions are MYSTERIOUS, even to you. You feel in dreams, intuitions, and vibes you can't quite explain. You process through creative expression and diving into the subconscious. Logic can't touch this—your heart speaks in symbols."

            19 -> "You feel OPTIMISTICALLY. Your emotional default is sunshine and confidence. Setbacks? Just temporary clouds. You process feelings through positivity and action. Shadow work: allowing yourself to feel sadness without immediately looking for the silver lining."

            20 -> "You've felt it ALL and came out the other side wiser. Your emotional maturity is next-level. You process through self-awareness, forgiveness, and acceptance. You know your patterns and actively work on them. The work never ends, but you're built for it."

            21 -> "You feel FULFILLED when you're achieving and celebrating. Success is emotional nourishment for you. You process feelings through manifestation and making dreams real. Warning: worth isn't just what you accomplish."

            22 -> "Your emotions are SPONTANEOUS and wild. You feel in the moment, trust your gut, and let your heart lead even when it doesn't make sense. You process through adventure and leaps of faith. Overthinking feelings? Not your vibe."

            else -> "Your emotional world is uniquely yours. Trust how you feel and process—it's exactly right for you."
        }
    }

    fun getKeywords(arcana: Int): List<String> {
        return when (arcana) {
            1 -> listOf("Action-Based Feelings", "Doer Not Dweller", "Fix-It Mode", "Emotional Warrior")
            2 -> listOf("All The Feels", "Empath Energy", "Emotional Sponge", "Heart Wide Open")
            3 -> listOf("Expressive AF", "Wear Heart on Sleeve", "Creative Emotions", "Colorful Feels")
            4 -> listOf("Emotional Vault", "Controlled Feelings", "Private Processor", "Stable Heart")
            5 -> listOf("Restless Heart", "Needs Movement", "Change Processor", "Emotional Freedom")
            6 -> listOf("Harmony Seeker", "Love Language", "Beauty Healer", "Relationship Feels")
            7 -> listOf("Deep Feeler", "Emotional Analyst", "Layered Heart", "Solitude Processor")
            8 -> listOf("Power Feelings", "Achievement Heals", "Controlled Vulnerability", "Strong Emotions")
            9 -> listOf("Compassion Overload", "Feels Everything", "Wise Heart", "Universal Emotions")
            10 -> listOf("Ever-Changing Feels", "Emotional Wheel", "Accepting Flow", "Mood Cycles")
            11 -> listOf("Justice Feels", "Fair Heart", "Truth Emotions", "Balanced Processing")
            12 -> listOf("Surrender Specialist", "Release Expert", "Let Go Pro", "Perspective Shifter")
            13 -> listOf("Intense Emotions", "Transform or Die", "Deep Dive Feeler", "Phoenix Heart")
            14 -> listOf("Balanced Emotions", "Moderate Feeler", "Calm Center", "Even Keel")
            15 -> listOf("Passionate Heart", "Desire Driven", "Intense Attachments", "Physical Feels")
            16 -> listOf("Explosive Emotions", "Lightning Heart", "Breakthrough Feels", "Dramatic Release")
            17 -> listOf("Hopeful Heart", "Optimistic Processor", "Faith Feeler", "Dream Emotions")
            18 -> listOf("Mysterious Feelings", "Subconscious Heart", "Intuitive Emotions", "Dream Processor")
            19 -> listOf("Sunny Disposition", "Optimistic Heart", "Confident Feels", "Joy Default")
            20 -> listOf("Emotionally Evolved", "Self-Aware Heart", "Mature Feelings", "Awakened Processor")
            21 -> listOf("Achievement Feels", "Success Emotions", "Fulfilled Heart", "Manifestation Joy")
            22 -> listOf("Spontaneous Heart", "Wild Feelings", "Gut-Driven Emotions", "Free Spirit Feels")
            else -> listOf("Unique Emotions", "Personal Processing", "Your Way", "Authentic Feels")
        }
    }
}
