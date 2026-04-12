package com.julesmeister.orbitandchill.service.love

/**
 * Love and Relationship Constants for Emotional Needs (Moon, House 5, House 7)
 * All interpretations in layman's terms
 */
internal object LoveEmotionalConstants {

    // ═════════════════════════════════════════════════════════════════════════════
    // MOON LOVE INTERPRETATIONS - Emotional needs in relationships
    // ═════════════════════════════════════════════════════════════════════════════

    val MOON_LOVE_INTERPRETATIONS = mapOf(
        "Aries" to MoonLoveData(
            emotionalNeeds = "You need emotional independence and excitement. Partners must respect your autonomy.",
            securityNeeds = "You feel secure when things are happening and moving forward. Stagnation creates anxiety.",
            nurturingStyle = "You nurture through encouragement and action. You push loved ones to be brave.",
            comfortLanguage = "Physical activity, excitement, and direct expressions of care comfort you.",
            intimacyTriggers = listOf("Competition", "Physical touch", "Spontaneity", "Honest directness"),
            strength = "Emotional courage and directness",
            challenge = "Emotional impatience may create friction",
            summaryPhrase = "excitement and independence"
        ),
        "Taurus" to MoonLoveData(
            emotionalNeeds = "You need physical comfort and consistency. Partners must be reliable.",
            securityNeeds = "You feel secure through material stability and sensory pleasure. You need tangible proof of love.",
            nurturingStyle = "You nurture through cooking, creating comfort, and providing physical care.",
            comfortLanguage = "Good food, soft textures, physical touch, and consistent routines comfort you.",
            intimacyTriggers = listOf("Physical touch", "Shared meals", "Nature", "Slow, steady presence"),
            strength = "Steady emotional reliability",
            challenge = "Emotional stubbornness can block growth",
            summaryPhrase = "physical comfort and consistency"
        ),
        "Gemini" to MoonLoveData(
            emotionalNeeds = "You need mental stimulation and variety. Partners must engage your mind.",
            securityNeeds = "You feel secure through communication and information. You need to understand what's happening.",
            nurturingStyle = "You nurture through conversation, teaching, and sharing interesting things.",
            comfortLanguage = "Talking things through, reading together, and mental engagement comfort you.",
            intimacyTriggers = listOf("Conversation", "Shared learning", "Playfulness", "Mental connection"),
            strength = "Adaptable emotional communication",
            challenge = "Emotional restlessness may prevent depth",
            summaryPhrase = "mental stimulation and variety"
        ),
        "Cancer" to MoonLoveData(
            emotionalNeeds = "You need deep emotional bonding and nurturing. Partners must provide 'home' feeling.",
            securityNeeds = "You feel secure through emotional connection and family bonds. You need to belong.",
            nurturingStyle = "You nurture through emotional care, cooking, and creating safe spaces.",
            comfortLanguage = "Home environments, nostalgia, and emotional understanding comfort you deeply.",
            intimacyTriggers = listOf("Emotional safety", "Home together", "Shared history", "Nurturing care"),
            strength = "Deep nurturing and intuition",
            challenge = "Emotional sensitivity may overwhelm",
            summaryPhrase = "deep emotional bonding and security"
        ),
        "Leo" to MoonLoveData(
            emotionalNeeds = "You need attention, appreciation, and creative expression. Partners must celebrate you.",
            securityNeeds = "You feel secure when you're loved and admired. You need to feel special.",
            nurturingStyle = "You nurture through generosity, play, and making others feel important.",
            comfortLanguage = "Praise, warm attention, and fun activities comfort you.",
            intimacyTriggers = listOf("Attention", "Playfulness", "Creative expression", "Generosity"),
            strength = "Warm, generous emotional presence",
            challenge = "Emotional need for attention may dominate",
            summaryPhrase = "attention and creative expression"
        ),
        "Virgo" to MoonLoveData(
            emotionalNeeds = "You need order, helpfulness, and practical care. Partners must appreciate your efforts.",
            securityNeeds = "You feel secure when things are organized and problems are solved.",
            nurturingStyle = "You nurture through practical help, health care, and improving daily life.",
            comfortLanguage = "Clean environments, routines, and being useful comfort you.",
            intimacyTriggers = listOf("Practical help", "Health focus", "Organization", "Being needed"),
            strength = "Thoughtful, helpful emotional care",
            challenge = "Emotional worry may create anxiety",
            summaryPhrase = "order and practical care"
        ),
        "Libra" to MoonLoveData(
            emotionalNeeds = "You need harmony, partnership, and beauty. Partners must be fair and diplomatic.",
            securityNeeds = "You feel secure through balanced relationships and social harmony.",
            nurturingStyle = "You nurture through compromise, creating beauty, and maintaining peace.",
            comfortLanguage = "Beautiful environments, fairness, and partnership comfort you.",
            intimacyTriggers = listOf("Harmony", "Shared decisions", "Beauty", "Partnership rituals"),
            strength = "Harmonious emotional balance",
            challenge = "Emotional dependency on others' moods",
            summaryPhrase = "harmony and partnership"
        ),
        "Scorpio" to MoonLoveData(
            emotionalNeeds = "You need depth, loyalty, and transformation. Partners must be completely committed.",
            securityNeeds = "You feel secure through emotional intensity and absolute loyalty.",
            nurturingStyle = "You nurture through deep emotional support and transformative care.",
            comfortLanguage = "Intensity, privacy, and complete emotional honesty comfort you.",
            intimacyTriggers = listOf("Deep sharing", "Privacy", "Loyalty tests", "Emotional intensity"),
            strength = "Profound emotional insight",
            challenge = "Emotional intensity may intimidate",
            summaryPhrase = "intensity and complete loyalty"
        ),
        "Sagittarius" to MoonLoveData(
            emotionalNeeds = "You need freedom, adventure, and meaning. Partners must not restrict you.",
            securityNeeds = "You feel secure through optimism and future possibilities.",
            nurturingStyle = "You nurture through encouragement, teaching, and sharing adventures.",
            comfortLanguage = "Freedom, philosophy, and new experiences comfort you.",
            intimacyTriggers = listOf("Adventure", "Philosophy", "Freedom to explore", "Optimism"),
            strength = "Optimistic emotional resilience",
            challenge = "Emotional avoidance of heavy feelings",
            summaryPhrase = "freedom and meaning"
        ),
        "Capricorn" to MoonLoveData(
            emotionalNeeds = "You need respect, achievement, and structure. Partners must honor your ambitions.",
            securityNeeds = "You feel secure through control, status, and long-term planning.",
            nurturingStyle = "You nurture through providing structure and teaching responsibility.",
            comfortLanguage = "Achievement, recognition, and clear boundaries comfort you.",
            intimacyTriggers = listOf("Respect", "Long-term plans", "Achievement sharing", "Structure"),
            strength = "Responsible emotional maturity",
            challenge = "Emotional control may feel cold",
            summaryPhrase = "respect and achievement"
        ),
        "Aquarius" to MoonLoveData(
            emotionalNeeds = "You need friendship, uniqueness, and independence. Partners must accept your quirks.",
            securityNeeds = "You feel secure through community and intellectual connection.",
            nurturingStyle = "You nurture through friendship, group inclusion, and innovative solutions.",
            comfortLanguage = "Friendship, humanitarian causes, and mental space comfort you.",
            intimacyTriggers = listOf("Friendship base", "Group activities", "Innovation", "Mental freedom"),
            strength = "Objectively caring emotional support",
            challenge = "Emotional detachment may distance others",
            summaryPhrase = "friendship and uniqueness"
        ),
        "Pisces" to MoonLoveData(
            emotionalNeeds = "You need spiritual connection, empathy, and creative expression. Partners must understand your sensitivity.",
            securityNeeds = "You feel secure through artistic expression and spiritual connection.",
            nurturingStyle = "You nurture through empathy, art, and spiritual support.",
            comfortLanguage = "Music, art, nature, and spiritual practices comfort you.",
            intimacyTriggers = listOf("Art together", "Spiritual connection", "Empathy", "Dream sharing"),
            strength = "Compassionate emotional absorption",
            challenge = "Emotional boundaries may dissolve",
            summaryPhrase = "spiritual connection and empathy"
        )
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // HOUSE 5 - ROMANCE AND DATING
    // ═════════════════════════════════════════════════════════════════════════════

    val HOUSE5_INTERPRETATIONS = mapOf(
        "Aries" to House5Data(
            romanceStyle = "You approach romance with boldness and excitement. You enjoy the chase and spontaneous dates.",
            datingApproach = "You prefer action dates - sports, adventures, anything active. You move fast in dating.",
            funExpression = "You have fun through physical activities, competition, and new experiences.",
            creativityInLove = "You're creative in bold, spontaneous ways - surprise dates, grand gestures.",
            pleasureSeeking = "You seek pleasure through excitement, physical activity, and new thrills."
        ),
        "Taurus" to House5Data(
            romanceStyle = "You approach romance sensually and patiently. You enjoy slow courtship.",
            datingApproach = "You prefer comfortable, sensual dates - fine dining, nature walks, art galleries.",
            funExpression = "You have fun through sensory pleasures - good food, music, comfortable settings.",
            creativityInLove = "You're creative through tangible arts - cooking, gardening, crafting for loved ones.",
            pleasureSeeking = "You seek pleasure through luxury, comfort, and sensual experiences."
        ),
        "Gemini" to House5Data(
            romanceStyle = "You approach romance playfully and mentally. You flirt through conversation.",
            datingApproach = "You prefer varied, social dates - parties, trivia nights, cultural events.",
            funExpression = "You have fun through socializing, learning, and trying new things.",
            creativityInLove = "You're creative through writing, wordplay, and clever communication.",
            pleasureSeeking = "You seek pleasure through mental stimulation and social variety."
        ),
        "Cancer" to House5Data(
            romanceStyle = "You approach romance emotionally and nostalgically. You enjoy cozy, intimate settings.",
            datingApproach = "You prefer home-based or nostalgic dates - cooking together, memory lane walks.",
            funExpression = "You have fun through emotional bonding, family activities, and domestic pleasures.",
            creativityInLove = "You're creative through nurturing acts - cooking, scrapbooking, sentimental gifts.",
            pleasureSeeking = "You seek pleasure through emotional security and home comforts."
        ),
        "Leo" to House5Data(
            romanceStyle = "You approach romance dramatically and generously. You enjoy being admired.",
            datingApproach = "You prefer impressive, theatrical dates - shows, fine dining, grand gestures.",
            funExpression = "You have fun through creative expression, entertainment, and being center stage.",
            creativityInLove = "You're creative through performance, art, and making grand romantic statements.",
            pleasureSeeking = "You seek pleasure through recognition, luxury, and creative expression."
        ),
        "Virgo" to House5Data(
            romanceStyle = "You approach romance thoughtfully and attentively. You notice small details.",
            datingApproach = "You prefer practical, health-conscious dates - cooking classes, nature hikes, workshops.",
            funExpression = "You have fun through learning, organizing, and improving things.",
            creativityInLove = "You're creative through practical crafts, health projects, and detailed planning.",
            pleasureSeeking = "You seek pleasure through order, learning, and self-improvement."
        ),
        "Libra" to House5Data(
            romanceStyle = "You approach romance beautifully and diplomatically. You enjoy partnership.",
            datingApproach = "You prefer elegant, balanced dates - art galleries, concerts, romantic dinners.",
            funExpression = "You have fun through social grace, beauty, and harmonious activities.",
            creativityInLove = "You're creative through aesthetic arts - design, fashion, beautiful environments.",
            pleasureSeeking = "You seek pleasure through beauty, partnership, and social harmony."
        ),
        "Scorpio" to House5Data(
            romanceStyle = "You approach romance intensely and mysteriously. You want deep connections.",
            datingApproach = "You prefer intimate, transformative dates - deep conversations, mystery events.",
            funExpression = "You have fun through intensity, research, and exploring mysteries.",
            creativityInLove = "You're creative through psychological depth, transformation, and secret knowledge.",
            pleasureSeeking = "You seek pleasure through intensity, intimacy, and transformation."
        ),
        "Sagittarius" to House5Data(
            romanceStyle = "You approach romantically adventurously. You enjoy freedom in love.",
            datingApproach = "You prefer expansive, learning dates - travel, lectures, outdoor adventures.",
            funExpression = "You have fun through exploration, learning, and philosophical discussion.",
            creativityInLove = "You're creative through storytelling, teaching, and sharing adventures.",
            pleasureSeeking = "You seek pleasure through freedom, adventure, and expanding horizons."
        ),
        "Capricorn" to House5Data(
            romanceStyle = "You approach romance seriously and maturely. You're selective about partners.",
            datingApproach = "You prefer structured, goal-oriented dates - networking events, educational outings.",
            funExpression = "You have fun through achievement, building things, and long-term projects.",
            creativityInLove = "You're creative through structure, tradition, and building lasting things.",
            pleasureSeeking = "You seek pleasure through achievement, status, and mastery."
        ),
        "Aquarius" to House5Data(
            romanceStyle = "You approach romance unconventionally and friendly. You value uniqueness.",
            datingApproach = "You prefer unusual, group-oriented dates - community events, tech gatherings.",
            funExpression = "You have fun through innovation, groups, and humanitarian causes.",
            creativityInLove = "You're creative through technology, innovation, and unusual approaches.",
            pleasureSeeking = "You seek pleasure through friendship, innovation, and social change."
        ),
        "Pisces" to House5Data(
            romanceStyle = "You approach romance dreamily and spiritually. You idealize love.",
            datingApproach = "You prefer romantic, artistic dates - music events, spiritual gatherings, nature.",
            funExpression = "You have fun through art, music, spirituality, and daydreaming.",
            creativityInLove = "You're creative through all arts - music, painting, poetry, dance.",
            pleasureSeeking = "You seek pleasure through transcendence, art, and spiritual connection."
        )
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // HOUSE 7 - COMMITTED PARTNERSHIPS
    // ═════════════════════════════════════════════════════════════════════════════

    val HOUSE7_INTERPRETATIONS = mapOf(
        "Aries" to House7Data(
            partnershipStyle = "You need a partner who is independent and energetic. You want an equal, not a dependent.",
            commitmentApproach = "You commit impulsively but need freedom within the relationship.",
            idealPartnerTraits = "Confident, active, direct, and someone who can handle your intensity.",
            relationshipDynamics = "Dynamic, active, with lots of individual pursuits alongside togetherness.",
            marriageIndications = "Marriage works best when you have separate interests and active lifestyles."
        ),
        "Taurus" to House7Data(
            partnershipStyle = "You need a stable, loyal partner. You build relationships slowly but permanently.",
            commitmentApproach = "You take time to commit, but once you do, it's for life.",
            idealPartnerTraits = "Reliable, sensual, financially stable, and appreciative of comfort.",
            relationshipDynamics = "Steady, comfortable, with emphasis on shared material security.",
            marriageIndications = "Strong marriage potential. You create comfortable, lasting unions."
        ),
        "Gemini" to House7Data(
            partnershipStyle = "You need an intellectually stimulating partner. Conversation is essential.",
            commitmentApproach = "You may fear commitment but thrive with a friend-first partner.",
            idealPartnerTraits = "Intelligent, communicative, adaptable, and socially engaging.",
            relationshipDynamics = "Mentally active, socially connected, with lots of variety and discussion.",
            marriageIndications = "Marriage succeeds with mental connection and space for independence."
        ),
        "Cancer" to House7Data(
            partnershipStyle = "You need a nurturing, emotionally available partner. Home and family matter.",
            commitmentApproach = "You commit for emotional security and family building.",
            idealPartnerTraits = "Nurturing, family-oriented, emotionally deep, and home-loving.",
            relationshipDynamics = "Emotionally close, domestic, with strong family involvement.",
            marriageIndications = "Very strong marriage potential. You create family-centered unions."
        ),
        "Leo" to House7Data(
            partnershipStyle = "You need a partner who appreciates and celebrates you. You give generously in return.",
            commitmentApproach = "You commit proudly and want a partner you're proud to show off.",
            idealPartnerTraits = "Admiring, generous, creative, and confident enough to share spotlight.",
            relationshipDynamics = "Warm, generous, dramatic at times, with lots of celebration.",
            marriageIndications = "Marriage succeeds when you both feel appreciated and special."
        ),
        "Virgo" to House7Data(
            partnershipStyle = "You need a practical, helpful partner. You show love through service.",
            commitmentApproach = "You commit thoughtfully after analyzing compatibility.",
            idealPartnerTraits = "Practical, health-conscious, detail-oriented, and appreciative of your help.",
            relationshipDynamics = "Service-oriented, organized, focused on daily life improvement.",
            marriageIndications = "Marriage succeeds when you feel useful and appreciated for efforts."
        ),
        "Libra" to House7Data(
            partnershipStyle = "You need a true partner for balance. You may fear being alone.",
            commitmentApproach = "You commit for partnership and harmony. You work hard at relationships.",
            idealPartnerTraits = "Diplomatic, beautiful, fair, and socially graceful.",
            relationshipDynamics = "Harmonious, balanced, with focus on partnership and shared decisions.",
            marriageIndications = "Strong marriage potential. You thrive in committed partnerships."
        ),
        "Scorpio" to House7Data(
            partnershipStyle = "You need intense, all-or-nothing commitment. Surface relationships don't work.",
            commitmentApproach = "You commit deeply and expect total loyalty. Betrayal is unforgivable.",
            idealPartnerTraits = "Deep, loyal, mysterious, and willing to explore emotional depths.",
            relationshipDynamics = "Intensely bonded, transformative, with strong sexual connection.",
            marriageIndications = "Powerful marriage potential when trust and loyalty are absolute."
        ),
        "Sagittarius" to House7Data(
            partnershipStyle = "You need a freedom-loving, philosophical partner. Closeness through shared adventure.",
            commitmentApproach = "You commit best to a friend who explores with you, not a jailer.",
            idealPartnerTraits = "Adventurous, honest, philosophical, and not possessive.",
            relationshipDynamics = "Freedom-oriented, exploring together, with intellectual connection.",
            marriageIndications = "Marriage succeeds when you have shared missions and independence."
        ),
        "Capricorn" to House7Data(
            partnershipStyle = "You need a responsible, ambitious partner. You take commitment seriously.",
            commitmentApproach = "You commit for long-term building. Marriage is a serious institution to you.",
            idealPartnerTraits = "Ambitious, mature, responsible, and interested in building legacy.",
            relationshipDynamics = "Structured, goal-oriented, with emphasis on status and achievement.",
            marriageIndications = "Very strong marriage potential. You create lasting, respectable unions."
        ),
        "Aquarius" to House7Data(
            partnershipStyle = "You need an unconventional, friend-first partner. Traditional roles don't work.",
            commitmentApproach = "You commit to unique arrangements. Freedom within commitment is essential.",
            idealPartnerTraits = "Intellectual, unique, humanitarian, and accepting of quirks.",
            relationshipDynamics = "Friendly, unconventional, with group involvement and shared causes.",
            marriageIndications = "Marriage succeeds when it's a partnership of equals, not traditional roles."
        ),
        "Pisces" to House7Data(
            partnershipStyle = "You need a spiritual, artistic soulmate. You may idealize partners.",
            commitmentApproach = "You commit through spiritual connection, sometimes sacrificing too much.",
            idealPartnerTraits = "Artistic, spiritual, empathetic, and willing to merge souls.",
            relationshipDynamics = "Deeply connected, spiritual, with creative and compassionate elements.",
            marriageIndications = "Marriage succeeds when reality matches your ideals or you accept imperfections."
        )
    )
}
