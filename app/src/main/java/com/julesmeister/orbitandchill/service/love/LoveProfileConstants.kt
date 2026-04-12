package com.julesmeister.orbitandchill.service.love

/**
 * Love and Relationship Constants for Profiles, Compatibility, and Guidance
 * All interpretations in layman's terms
 */
internal object LoveProfileConstants {

    // ═════════════════════════════════════════════════════════════════════════════
    // LOVE STYLE PROFILES
    // ═════════════════════════════════════════════════════════════════════════════

    val LOVE_STYLE_PROFILES = mapOf(
        "Romantic Dreamer" to LoveStyleProfileData(
            description = "You approach love with idealism and deep feeling. You want a soulmate connection and may have romantic fantasies.",
            idealDate = "A sunset walk, intimate dinner with meaningful conversation, or stargazing together.",
            flirtingStyle = "Poetic, subtle, and emotionally revealing. You share your dreams and vulnerabilities.",
            relationshipPace = "Slow Burn",
            commitmentReadiness = "You commit when you feel a spiritual or emotional soul connection."
        ),
        "Passionate Pursuer" to LoveStyleProfileData(
            description = "You pursue love with intensity and directness. You know what you want and go after it boldly.",
            idealDate = "Something exciting and active - adventure sports, live events, or competitive activities.",
            flirtingStyle = "Bold, confident, and physically expressive. You make your interest obvious.",
            relationshipPace = "Fast and Furious",
            commitmentReadiness = "You commit quickly when attracted, but need ongoing excitement."
        ),
        "Steady Builder" to LoveStyleProfileData(
            description = "You build love slowly and methodically. You value trust, consistency, and practical compatibility.",
            idealDate = "Comfortable, low-pressure settings - cooking together, home movie night, or practical workshops.",
            flirtingStyle = "Subtle, helpful, and reliable. You show up consistently and prove your worth.",
            relationshipPace = "Slow Burn",
            commitmentReadiness = "You commit only after time and practical assessment, but then it's permanent."
        ),
        "Playful Connector" to LoveStyleProfileData(
            description = "You approach love with curiosity and fun. You need mental connection and variety.",
            idealDate = "Social, varied experiences - parties, trivia nights, trying new restaurants, or cultural events.",
            flirtingStyle = "Witty, teasing, and conversational. You use humor and intelligence to attract.",
            relationshipPace = "Steady",
            commitmentReadiness = "You commit when someone is also your best friend and intellectual partner."
        ),
        "Intense Transformer" to LoveStyleProfileData(
            description = "You experience love as deep transformation. You want to merge completely with your partner.",
            idealDate = "Intimate, mysterious settings - private dinners, deep conversation spots, or meaningful rituals.",
            flirtingStyle = "Magnetic, mysterious, and psychologically perceptive. You make intense eye contact.",
            relationshipPace = "Fast and Furious",
            commitmentReadiness = "You commit all-or-nothing when you feel complete trust and loyalty."
        ),
        "Free Spirit" to LoveStyleProfileData(
            description = "You need freedom within love. You want a partner who explores and grows with you.",
            idealDate = "Adventurous, learning experiences - travel, workshops, outdoor exploration, or philosophical discussions.",
            flirtingStyle = "Friendly, enthusiastic, and honest. You invite people on adventures with you.",
            relationshipPace = "Steady",
            commitmentReadiness = "You commit to partners who give you space and share your quest for meaning."
        ),
        "Balanced Lover" to LoveStyleProfileData(
            description = "You approach love with a balanced, adaptable style. You can be romantic, passionate, or steady depending on the situation and partner.",
            idealDate = "Flexible - you enjoy variety from quiet dinners to exciting adventures based on your mood.",
            flirtingStyle = "Warm, genuine, and attentive. You adjust your approach based on who you're connecting with.",
            relationshipPace = "Steady",
            commitmentReadiness = "You commit when you find someone who complements your balanced nature and meets you halfway."
        )
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // COMPATIBILITY MAPPINGS
    // ═════════════════════════════════════════════════════════════════════════════

    val BEST_COMPATIBILITY_MATCHES = mapOf(
        "Aries" to listOf("Leo", "Sagittarius", "Gemini", "Aquarius"),
        "Taurus" to listOf("Virgo", "Capricorn", "Cancer", "Pisces"),
        "Gemini" to listOf("Libra", "Aquarius", "Aries", "Leo"),
        "Cancer" to listOf("Scorpio", "Pisces", "Taurus", "Virgo"),
        "Leo" to listOf("Aries", "Sagittarius", "Gemini", "Libra"),
        "Virgo" to listOf("Taurus", "Capricorn", "Cancer", "Scorpio"),
        "Libra" to listOf("Gemini", "Aquarius", "Leo", "Sagittarius"),
        "Scorpio" to listOf("Cancer", "Pisces", "Virgo", "Capricorn"),
        "Sagittarius" to listOf("Aries", "Leo", "Libra", "Aquarius"),
        "Capricorn" to listOf("Taurus", "Virgo", "Scorpio", "Pisces"),
        "Aquarius" to listOf("Gemini", "Libra", "Aries", "Sagittarius"),
        "Pisces" to listOf("Cancer", "Scorpio", "Taurus", "Capricorn")
    )

    val CHALLENGING_COMPATIBILITY_MATCHES = mapOf(
        "Aries" to listOf("Cancer", "Capricorn"),
        "Taurus" to listOf("Leo", "Aquarius"),
        "Gemini" to listOf("Virgo", "Pisces"),
        "Cancer" to listOf("Aries", "Libra"),
        "Leo" to listOf("Taurus", "Scorpio"),
        "Virgo" to listOf("Gemini", "Sagittarius"),
        "Libra" to listOf("Cancer", "Capricorn"),
        "Scorpio" to listOf("Leo", "Aquarius"),
        "Sagittarius" to listOf("Virgo", "Pisces"),
        "Capricorn" to listOf("Aries", "Libra"),
        "Aquarius" to listOf("Taurus", "Scorpio"),
        "Pisces" to listOf("Gemini", "Sagittarius")
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // ACTION STEPS BY SIGN
    // ═════════════════════════════════════════════════════════════════════════════

    val LOVE_ACTION_STEPS = mapOf(
        "Aries" to listOf(
            "Practice patience - not everyone moves at your speed",
            "Channel your passion into planning thoughtful dates",
            "Learn to listen as actively as you pursue",
            "Find partners who match your energy and independence"
        ),
        "Taurus" to listOf(
            "Be open to some change and spontaneity in relationships",
            "Express your feelings verbally, not just through gifts",
            "Don't let possessiveness suffocate good connections",
            "Build love slowly but communicate along the way"
        ),
        "Gemini" to listOf(
            "Practice consistency even when things feel routine",
            "Deepen conversations beyond surface topics",
            "Follow through on promises to build trust",
            "Give relationships time before deciding they're boring"
        ),
        "Cancer" to listOf(
            "Don't let fear of hurt keep you from opening up",
            "Develop interests outside relationships for balance",
            "Communicate needs directly instead of hinting",
            "Remember your partner's feelings matter too"
        ),
        "Leo" to listOf(
            "Make sure your partner also gets attention and celebration",
            "Learn to share the spotlight in relationships",
            "Don't let pride prevent apologizing when wrong",
            "Find partners who genuinely admire you, not just perform"
        ),
        "Virgo" to listOf(
            "Accept imperfections in yourself and partners",
            "Show love through presence, not just practical help",
            "Don't over-analyze every relationship dynamic",
            "Compliment freely, not just criticize constructively"
        ),
        "Libra" to listOf(
            "Learn to handle conflict rather than avoiding it",
            "Develop comfort being alone before coupling",
            "Make decisions without always needing consensus",
            "Express your real feelings, not just harmonious ones"
        ),
        "Scorpio" to listOf(
            "Practice trust before requiring proof of loyalty",
            "Let go of control and allow partners freedom",
            "Don't test partners - it creates self-fulfilling problems",
            "Share your depth without overwhelming others"
        ),
        "Sagittarius" to listOf(
            "Commit to exploring within relationships, not just outside them",
            "Stay present when things get emotionally heavy",
            "Balance honesty with kindness in communication",
            "Find adventure partners, not just adventure escapes"
        ),
        "Capricorn" to listOf(
            "Make time for love among your ambitious goals",
            "Express emotions openly, not just through actions",
            "Don't let work always take priority over relationships",
            "Choose partners for emotional fit, not just status match"
        ),
        "Aquarius" to listOf(
            "Engage emotionally, not just intellectually",
            "Accept some traditional relationship elements work",
            "Give partners attention even when focused on causes",
            "Find unique people who also want closeness"
        ),
        "Pisces" to listOf(
            "Maintain boundaries - don't lose yourself in love",
            "See partners as they are, not as you imagine them",
            "Communicate clearly instead of hoping they'll intuit",
            "Ground romantic dreams in practical relationship work"
        )
    )
}
