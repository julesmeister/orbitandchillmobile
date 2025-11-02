package com.julesmeister.orbitandchill.service.matrix

/**
 * Love Formula (Position M) - What makes relationships work for you
 * Your secret ingredients for successful love
 */
object LoveFormulaInterpretations {

    fun getInterpretation(arcana: Int): String {
        return when (arcana) {
            1 -> "You need a partner who can keep up with you. Slow burners? Not your type. You fall for CONFIDENCE, independence, and people who have their own thing going on. Clingy kills the vibe. Your love language? Mutual respect and shared ambitions. Attraction tip: be a challenge, not a chase."

            2 -> "You're drawn to EMOTIONAL DEPTH and nurturing energy. Surface-level dating exhausts you—you need someone who can match your empathy and create a safe space. Your love ingredient? Being truly SEEN and understood. Red flag: partners who can't handle feelings."

            3 -> "You need FUN, laughter, and someone who appreciates your creativity. Boring relationships? Hard pass. You're attracted to expressive, playful, communicative people. Your love formula? Keep it light, keep it interesting, and never stop dating each other. Warning: don't mistake entertainment for connection."

            4 -> "STABILITY and loyalty are your non-negotiables. You're drawn to reliable, grounded people who are building something real. Flaky energy? Next. Your love language? Acts of service, consistency, and building a life together. Patience is sexy to you."

            5 -> "You need FREEDOM and adventure in love. Possessive partners kill your spark. You're attracted to people who are okay with space, spontaneity, and growth. Your formula? Independence within togetherness. Relationship that feels like a cage? You're out."

            6 -> "ROMANCE, beauty, and harmony are essential for you. You're drawn to aesthetically pleasing people (yes, that matters to you) who value love as much as you do. Your ingredient? Keeping the romance alive—dates, effort, beauty in the everyday. Harsh energy repels you."

            7 -> "You need DEPTH and intellectual connection. Small talk in relationships? Torture. You're attracted to mysterious, introspective people who can match your mental game. Your formula? Deep conversations, emotional intimacy, and space to be alone together. Surface-level love doesn't cut it."

            8 -> "You're drawn to POWERFUL, ambitious people who respect your strength. Weak energy turns you off fast. Your love ingredient? Mutual respect, shared goals, and a partnership that looks like a power couple. Control issues? That's your shadow—balance power with vulnerability."

            9 -> "You need someone who shares your VALUES and vision for making the world better. You're attracted to wise, compassionate people with a purpose. Your formula? Grow together spiritually and emotionally. Selfish partners don't last with you—you need generosity of spirit."

            10 -> "You're attracted to people who can roll with CHANGE and aren't afraid of life's ups and downs. Rigid personalities bore you. Your love ingredient? Accepting that relationships evolve, and that's beautiful. Static love doesn't work for you—you need growth and surprise."

            11 -> "HONESTY and fairness are your love requirements. You're drawn to people with integrity who keep their word. Your formula? Equal partnership, clear communication, and mutual respect. Lies or imbalance? Deal breakers. You need someone who plays fair."

            12 -> "You're attracted to people who aren't controlling and can go with the flow. You need someone who understands that love means LETTING GO sometimes. Your ingredient? Trust, surrender, and not forcing outcomes. Aggressive energy pushes you away; gentle energy draws you in."

            13 -> "You need INTENSITY and transformation in love. Casual dating isn't your thing—you're all in or all out. You're drawn to deep, passionate people who aren't afraid of shadows. Your formula? Transform together through challenges. Surface-level love feels empty to you."

            14 -> "You're attracted to BALANCED people who aren't extreme in any direction. Drama queens/kings? No thanks. Your love ingredient? Patience, moderation, and taking things at a steady pace. You need someone who can meet you in the middle."

            15 -> "PASSION and physical chemistry are non-negotiable for you. You're drawn to magnetic, sensual people who understand desire. Your formula? Keep the spark alive—boredom is the relationship killer. Shadow work: make sure there's substance beyond the attraction."

            16 -> "You're attracted to people who can handle your INTENSITY and aren't afraid of change. You need a partner who won't run when things get real or when you need to shake things up. Your ingredient? Growth through challenges. Stagnant relationships don't work for you."

            17 -> "You need HOPE and optimism in love. You're drawn to dreamers, artists, and people who inspire you. Your formula? Believe in the best of each other and support each other's dreams. Cynical partners drain you—you need someone who still believes in magic."

            18 -> "You're attracted to MYSTERIOUS, intuitive people who understand the unsaid. Surface-level connections confuse you. Your love ingredient? Emotional and spiritual depth, dreams shared, and understanding that goes beyond words. Logical-only types don't get you."

            19 -> "You need POSITIVITY and celebration in love. You're drawn to confident, successful people who lift you up. Your formula? Shine together, celebrate each other, and keep the vibe high. Negative energy in relationships drains your light—you need a partner who matches your glow."

            20 -> "You're attracted to people who've done their INNER WORK and know themselves. You can't save people anymore—been there, done that. Your ingredient? Two whole people choosing each other, not two halves looking to complete. Emotional maturity is sexy to you."

            21 -> "You're drawn to SUCCESSFUL, fulfilled people who are living their dreams. You need a partner who has their life together and celebrates your achievements too. Your formula? Support each other's success and build an amazing life together. You don't compete; you collaborate."

            22 -> "You're attracted to FREE SPIRITS who are spontaneous and adventurous like you. Planned relationships feel forced. Your love ingredient? Trust the journey, take leaps of faith together, and don't overthink it. Let love surprise you—it usually does."

            else -> "Your love formula is unique to you. Trust what your heart says it needs—it knows best."
        }
    }

    fun getKeywords(arcana: Int): List<String> {
        return when (arcana) {
            1 -> listOf("Confident Partners", "Independent Love", "Mutual Ambition", "Respect Required")
            2 -> listOf("Emotional Depth", "Nurturing Love", "Being Seen", "Safe Space")
            3 -> listOf("Fun Required", "Playful Love", "Never Boring", "Creative Connection")
            4 -> listOf("Stability First", "Loyal Love", "Building Together", "Reliable Partners")
            5 -> listOf("Freedom in Love", "Adventurous Hearts", "Space Needed", "Growth Together")
            6 -> listOf("Romance Forever", "Beauty Matters", "Harmonious Love", "Effort Appreciated")
            7 -> listOf("Deep Connection", "Intellectual Love", "Mystery Attracts", "Emotional Intimacy")
            8 -> listOf("Power Couple", "Ambitious Love", "Mutual Respect", "Strong Together")
            9 -> listOf("Shared Values", "Purpose Partners", "Spiritual Growth", "Generous Hearts")
            10 -> listOf("Evolving Love", "Change Accepted", "Growth Mindset", "Flexible Hearts")
            11 -> listOf("Honest Love", "Fair Partnership", "Equal Energy", "Integrity Required")
            12 -> listOf("Trust Fall", "Letting Go", "Flow Love", "Gentle Connection")
            13 -> listOf("All or Nothing", "Intense Love", "Transform Together", "Deep Passion")
            14 -> listOf("Balanced Love", "No Drama", "Patient Hearts", "Middle Ground")
            15 -> listOf("Chemistry Required", "Passionate Love", "Keep Spark Alive", "Magnetic Attraction")
            16 -> listOf("Intensity Welcomed", "Growth Love", "Handle Change", "Break Rebuild")
            17 -> listOf("Hopeful Hearts", "Dream Together", "Inspiring Love", "Believe in Magic")
            18 -> listOf("Mystery Love", "Intuitive Connection", "Unspoken Understanding", "Soul Deep")
            19 -> listOf("Positive Vibes", "Shine Together", "Celebrate Love", "Success Partners")
            20 -> listOf("Whole People", "Self-Aware Love", "Mature Connection", "Conscious Partnership")
            21 -> listOf("Success Love", "Fulfilled Together", "Support Dreams", "Power Pair")
            22 -> listOf("Free Love", "Spontaneous Hearts", "Trust Journey", "Adventure Together")
            else -> listOf("Unique Love", "Your Formula", "Personal Needs", "Heart Knows")
        }
    }
}
