package com.julesmeister.orbitandchill.service.love

/**
 * Love and Relationship Constants for Planetary Signs (Venus & Mars)
 * All interpretations in layman's terms
 */
internal object LoveSignConstants {

    // ═════════════════════════════════════════════════════════════════════════════
    // VENUS SIGN INTERPRETATIONS - How you love and what you value
    // ═════════════════════════════════════════════════════════════════════════════

    val VENUS_SIGN_INTERPRETATIONS = mapOf(
        "Aries" to VenusSignData(
            loveLanguage = "You show love through action and excitement. Grand gestures, surprise dates, and bold declarations work best for you.",
            attractionStyle = "You're drawn to confidence, athleticism, and people who can keep up with your energy. You like the chase.",
            relationshipNeeds = "You need independence within relationships. You want a partner who encourages your personal goals.",
            strengths = listOf("Passionate and direct", "Exciting to be around", "Fearless in pursuing love"),
            challenges = listOf("Can be impatient", "May rush into things", "Needs constant stimulation"),
            giftGiving = "You give spontaneous gifts and experiences - concert tickets, adventure outings, or something bold.",
            aesthetics = "You prefer bold, striking looks. Red, athletic wear, or anything that makes a statement.",
            primaryStrength = "Fearless in pursuing love",
            primaryChallenge = "Can be impatient in relationships",
            summaryPhrase = "boldly and spontaneously"
        ),
        "Taurus" to VenusSignData(
            loveLanguage = "You show love through physical touch and creating comfortable environments. Quality time at home is your love language.",
            attractionStyle = "You're drawn to stability, sensuality, and people who appreciate the finer things. You like slow, steady courtship.",
            relationshipNeeds = "You need loyalty and consistency. You want a partner who builds something lasting with you.",
            strengths = listOf("Deeply loyal", "Creates beautiful environments", "Patient and steady"),
            challenges = listOf("Can be stubborn", "Dislikes change", "May be possessive"),
            giftGiving = "You give high-quality, lasting gifts - fine jewelry, gourmet food, or something handmade.",
            aesthetics = "You love luxury textures, earth tones, and timeless elegance. Comfort meets sophistication.",
            primaryStrength = "Deeply loyal and steady",
            primaryChallenge = "Can be stubborn about change",
            summaryPhrase = "through sensual comfort and loyalty"
        ),
        "Gemini" to VenusSignData(
            loveLanguage = "You show love through conversation and mental connection. Long talks and witty banter are your foreplay.",
            attractionStyle = "You're drawn to intelligence, humor, and versatility. You need someone who keeps you mentally engaged.",
            relationshipNeeds = "You need variety and mental stimulation. You want a partner who is also your best friend.",
            strengths = listOf("Charming communicator", "Adaptable and fun", "Curious about partners"),
            challenges = listOf("Can be inconsistent", "May overthink", "Gets bored easily"),
            giftGiving = "You give books, interesting gadgets, or experiences that spark conversation.",
            aesthetics = "You like variety and trends. Your style changes often and reflects your curious nature.",
            primaryStrength = "Charming and communicative",
            primaryChallenge = "Can be inconsistent in love",
            summaryPhrase = "through conversation and variety"
        ),
        "Cancer" to VenusSignData(
            loveLanguage = "You show love through nurturing and emotional care. Cooking for someone is your ultimate love expression.",
            attractionStyle = "You're drawn to emotional depth, sensitivity, and people who feel like 'home'. You like feeling safe.",
            relationshipNeeds = "You need emotional security and deep bonding. You want a partner who understands your feelings.",
            strengths = listOf("Deeply caring", "Creates emotional safety", "Intuitive about needs"),
            challenges = listOf("Can be moody", "Holds onto past hurts", "Needs lots of reassurance"),
            giftGiving = "You give sentimental items, homemade meals, or things that show you remember details.",
            aesthetics = "You love cozy, nostalgic styles. Soft colors, vintage items, and homey comforts appeal to you.",
            primaryStrength = "Deeply caring and nurturing",
            primaryChallenge = "Can be moody and sensitive",
            summaryPhrase = "with nurturing care and deep emotion"
        ),
        "Leo" to VenusSignData(
            loveLanguage = "You show love through grand romantic gestures and public displays of affection. You want to make your partner feel like royalty.",
            attractionStyle = "You're drawn to confidence, creativity, and people who shine. You want someone you can be proud of.",
            relationshipNeeds = "You need admiration and loyalty. You want a partner who celebrates you and lets you shine.",
            strengths = listOf("Generous and warm", "Makes partners feel special", "Creative in romance"),
            challenges = listOf("Needs lots of attention", "Can be dramatic", "Wants to be in control"),
            giftGiving = "You give impressive, show-stopping gifts - luxury items, surprise parties, or public declarations.",
            aesthetics = "You love bold, glamorous styles. Gold, dramatic silhouettes, and anything that turns heads.",
            primaryStrength = "Generous and warm-hearted",
            primaryChallenge = "Needs lots of attention",
            summaryPhrase = "generously and dramatically"
        ),
        "Virgo" to VenusSignData(
            loveLanguage = "You show love through acts of service and practical help. Fixing problems for loved ones is how you care.",
            attractionStyle = "You're drawn to competence, intelligence, and people who take care of themselves. You notice the details.",
            relationshipNeeds = "You need appreciation for your efforts and a partner who values practical support.",
            strengths = listOf("Thoughtfully helpful", "Notices small details", "Reliable and devoted"),
            challenges = listOf("Can be critical", "Overthinks relationships", "Hard to please sometimes"),
            giftGiving = "You give practical, useful items or things that solve problems for your partner.",
            aesthetics = "You prefer clean, polished looks. Neutral tones, quality fabrics, and understated elegance.",
            primaryStrength = "Thoughtfully helpful and reliable",
            primaryChallenge = "Can be overly critical",
            summaryPhrase = "through practical help and attention"
        ),
        "Libra" to VenusSignData(
            loveLanguage = "You show love through partnership and creating harmony. Romantic dinners and beautiful settings are your love language.",
            attractionStyle = "You're drawn to beauty, charm, and social grace. You love the idea of being part of a stylish couple.",
            relationshipNeeds = "You need balance and fairness. You want a true partner who shares decision-making.",
            strengths = listOf("Diplomatic and fair", "Creates beauty together", "Natural romantic"),
            challenges = listOf("Avoids conflict too much", "Can be indecisive", "Needs partnership to feel complete"),
            giftGiving = "You give beautiful, artistic items or experiences that can be shared together.",
            aesthetics = "You love balanced, harmonious styles. Pastels, symmetry, and refined elegance define your taste.",
            primaryStrength = "Diplomatic and fair-minded",
            primaryChallenge = "Avoids conflict too much",
            summaryPhrase = "beautifully and harmoniously"
        ),
        "Scorpio" to VenusSignData(
            loveLanguage = "You show love through deep emotional and physical intimacy. You want to merge completely with your partner.",
            attractionStyle = "You're drawn to mystery, intensity, and emotional depth. Surface-level connections bore you.",
            relationshipNeeds = "You need complete loyalty and emotional honesty. You want all-or-nothing commitment.",
            strengths = listOf("Deeply passionate", "Loyal to the core", "Transformative lover"),
            challenges = listOf("Can be jealous", "Tests partners", "Hard to let go"),
            giftGiving = "You give meaningful, intimate gifts with personal significance - often things no one else knows about.",
            aesthetics = "You love dark, mysterious, sensual styles. Black, deep reds, and anything with hidden meaning.",
            primaryStrength = "Deeply passionate and loyal",
            primaryChallenge = "Can be jealous and possessive",
            summaryPhrase = "intensely and completely"
        ),
        "Sagittarius" to VenusSignData(
            loveLanguage = "You show love through adventure and shared experiences. Travel and exploration are your love languages.",
            attractionStyle = "You're drawn to freedom, humor, and open-mindedness. You want someone who won't clip your wings.",
            relationshipNeeds = "You need space and adventure. You want a partner who explores life with you.",
            strengths = listOf("Fun and optimistic", "Encourages growth", "Honest and direct"),
            challenges = listOf("Can be commitment-phobic", "Restless in routine", "Too blunt sometimes"),
            giftGiving = "You give travel experiences, learning opportunities, or anything that expands horizons.",
            aesthetics = "You love eclectic, global styles. Mixing cultures, bold patterns, and comfortable adventure wear.",
            primaryStrength = "Fun and adventurous in love",
            primaryChallenge = "Can be commitment-phobic",
            summaryPhrase = "adventurously and honestly"
        ),
        "Capricorn" to VenusSignData(
            loveLanguage = "You show love through commitment and building a future together. Long-term security is your romance.",
            attractionStyle = "You're drawn to ambition, maturity, and people with goals. You respect achievements.",
            relationshipNeeds = "You need structure and clear commitment. You want a partner who takes relationships seriously.",
            strengths = listOf("Loyal and dependable", "Builds lasting bonds", "Respectful and mature"),
            challenges = listOf("Can be work-obsessed", "Emotionally reserved", "Slow to open up"),
            giftGiving = "You give practical investments, career-related items, or things that last a lifetime.",
            aesthetics = "You prefer classic, professional styles. Quality over flash, timeless pieces, and structured looks.",
            primaryStrength = "Loyal and dependable",
            primaryChallenge = "Can be work-obsessed",
            summaryPhrase = "through commitment and building"
        ),
        "Aquarius" to VenusSignData(
            loveLanguage = "You show love through friendship and intellectual connection. Being weird together is your romance.",
            attractionStyle = "You're drawn to uniqueness, intelligence, and humanitarian spirit. You want someone different.",
            relationshipNeeds = "You need freedom and friendship first. You want an unconventional partnership.",
            strengths = listOf("Accepts quirks", "Stimulating conversations", "Progressive views on love"),
            challenges = listOf("Can be detached", "Fears conventional commitment", "Needs lots of space"),
            giftGiving = "You give quirky, unique items or tech gadgets. You remember their weird interests.",
            aesthetics = "You love futuristic, unconventional styles. Tech-inspired, eclectic, or avant-garde looks.",
            primaryStrength = "Accepting of uniqueness",
            primaryChallenge = "Can be emotionally detached",
            summaryPhrase = "as a friend and intellectual partner"
        ),
        "Pisces" to VenusSignData(
            loveLanguage = "You show love through empathy and spiritual connection. You feel what your partner feels.",
            attractionStyle = "You're drawn to artists, dreamers, and sensitive souls. You want a soulmate connection.",
            relationshipNeeds = "You need emotional merging and romantic fantasy. You want to dissolve into love.",
            strengths = listOf("Deeply compassionate", "Romantic dreamer", "Selfless in love"),
            challenges = listOf("Can lose boundaries", "Escapes into fantasy", "Easily disappointed"),
            giftGiving = "You give artistic, spiritual, or emotionally meaningful items - often things you made yourself.",
            aesthetics = "You love ethereal, flowing styles. Soft colors, dreamy fabrics, and anything with artistic soul.",
            primaryStrength = "Deeply compassionate and romantic",
            primaryChallenge = "Can lose boundaries in love",
            summaryPhrase = "with romantic idealism and empathy"
        )
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // MARS SIGN INTERPRETATIONS - How you pursue and express desire
    // ═════════════════════════════════════════════════════════════════════════════

    val MARS_SIGN_INTERPRETATIONS = mapOf(
        "Aries" to MarsSignData(
            desireStyle = "You go after what you want directly and immediately. Waiting is torture.",
            passionExpression = "Passionate and spontaneous. You express desire boldly without overthinking.",
            pursuitApproach = "You pursue with confidence and directness. You ask people out without games.",
            sexualNature = "Energetic, passionate, and quick to ignite. You like to lead and initiate.",
            conflictStyle = "You confront issues head-on but cool down quickly. Anger doesn't last long.",
            initiativeStyle = "You take initiative in everything - planning dates, making moves, leading the way.",
            strength = "Courage to pursue what you want",
            challenge = "May be too impulsive or aggressive at times",
            summaryPhrase = "directly and immediately"
        ),
        "Taurus" to MarsSignData(
            desireStyle = "You pursue slowly but with determination. Once interested, you're unwavering.",
            passionExpression = "Steady, sensual, and deeply physical. You express passion through touch.",
            pursuitApproach = "Patient and persistent. You build slowly toward what you want.",
            sexualNature = "Sensual, slow-building, and focused on physical pleasure. You have great stamina.",
            conflictStyle = "You avoid conflict until pushed too far, then you're immovable. Slow to anger, slow to forgive.",
            initiativeStyle = "You take practical initiative - setting up comfortable environments, providing security.",
            strength = "Persistent determination in love",
            challenge = "Can be stubborn and slow to adapt",
            summaryPhrase = "slowly but persistently"
        ),
        "Gemini" to MarsSignData(
            desireStyle = "You're curious about many people. Mental attraction is as important as physical.",
            passionExpression = "Playful, verbal, and experimental. You like variety and new experiences.",
            pursuitApproach = "Flirtatious and witty. You pursue through conversation and cleverness.",
            sexualNature = "Curious, experimental, and mentally engaged. You like trying new things.",
            conflictStyle = "You debate and discuss conflicts. You prefer talking things out.",
            initiativeStyle = "You initiate through communication - texting, calling, making plans verbally.",
            strength = "Mental agility in relationships",
            challenge = "May scatter energy across too many interests",
            summaryPhrase = "through curiosity and wit"
        ),
        "Cancer" to MarsSignData(
            desireStyle = "You pursue indirectly, testing waters first. You need emotional safety.",
            passionExpression = "Deeply emotional and nurturing. You express passion through caring.",
            pursuitApproach = "Cautious and protective. You pursue by creating emotional connections first.",
            sexualNature = "Emotionally connected and nurturing. You need to feel safe to be passionate.",
            conflictStyle = "You withdraw when upset. You may use silence or passive resistance.",
            initiativeStyle = "You initiate by taking care of others' needs and creating comfort.",
            strength = "Emotional depth in pursuing love",
            challenge = "Can withdraw or use passive resistance",
            summaryPhrase = "indirectly but protectively"
        ),
        "Leo" to MarsSignData(
            desireStyle = "You pursue with confidence and drama. You want to be wanted.",
            passionExpression = "Dramatic, enthusiastic, and warm. You give your full attention.",
            pursuitApproach = "Bold and romantic. You pursue with grand gestures and confidence.",
            sexualNature = "Playful, generous, and attention-focused. You want to be appreciated.",
            conflictStyle = "You express anger dramatically but get over it quickly. Pride is the real issue.",
            initiativeStyle = "You take bold initiative - planning impressive dates, making dramatic declarations.",
            strength = "Bold confidence in pursuing love",
            challenge = "May need too much attention and validation",
            summaryPhrase = "boldly and confidently"
        ),
        "Virgo" to MarsSignData(
            desireStyle = "You analyze before pursuing. You notice details about your crush.",
            passionExpression = "Thoughtful, service-oriented, and attentive to details.",
            pursuitApproach = "Cautious and helpful. You pursue by being useful and solving problems.",
            sexualNature = "Attentive, health-conscious, and focused on pleasing partners.",
            conflictStyle = "You criticize when upset. You want to fix problems through analysis.",
            initiativeStyle = "You take practical initiative - organizing, planning, handling details.",
            strength = "Attentive care in relationships",
            challenge = "Can be overly critical of partners",
            summaryPhrase = "strategically and helpfully"
        ),
        "Libra" to MarsSignData(
            desireStyle = "You weigh options carefully. You want the 'right' partner, not just any partner.",
            passionExpression = "Romantic and harmony-seeking. You express passion beautifully.",
            pursuitApproach = "Charming and diplomatic. You pursue through social grace.",
            sexualNature = "Aesthetic, balanced, and focused on mutual pleasure. You want harmony.",
            conflictStyle = "You avoid direct confrontation. You seek compromise and fairness.",
            initiativeStyle = "You initiate through collaboration - suggesting shared activities.",
            strength = "Diplomatic approach to desire",
            challenge = "May avoid necessary confrontations",
            summaryPhrase = "diplomatically and charmingly"
        ),
        "Scorpio" to MarsSignData(
            desireStyle = "You pursue with intensity and strategy. You research your target thoroughly.",
            passionExpression = "Deeply intense and transformative. You want complete merging.",
            pursuitApproach = "Strategic and magnetic. You pursue with psychological insight.",
            sexualNature = "Intense, deep, and transformative. You want soul-level intimacy.",
            conflictStyle = "You hold grudges. You may seek revenge or test partners deliberately.",
            initiativeStyle = "You take powerful, transformative initiative - changing situations completely.",
            strength = "Intense passion and loyalty",
            challenge = "Can be controlling or jealousy-prone",
            summaryPhrase = "intensely and strategically"
        ),
        "Sagittarius" to MarsSignData(
            desireStyle = "You pursue adventure and freedom. You want partners who explore with you.",
            passionExpression = "Enthusiastic, adventurous, and philosophical. You love learning together.",
            pursuitApproach = "Direct and honest. You pursue by inviting people on adventures.",
            sexualNature = "Playful, experimental, and freedom-loving. You need space even in intimacy.",
            conflictStyle = "You avoid heavy conflict. You prefer to move on or use humor.",
            initiativeStyle = "You take adventurous initiative - spontaneous trips, new experiences.",
            strength = "Adventurous spirit in love",
            challenge = "May resist commitment and depth",
            summaryPhrase = "adventurously and honestly"
        ),
        "Capricorn" to MarsSignData(
            desireStyle = "You pursue strategically and patiently. You climb toward goals methodically.",
            passionExpression = "Controlled, committed, and status-conscious. You express passion through achievement.",
            pursuitApproach = "Ambitious and structured. You pursue by demonstrating worthiness.",
            sexualNature = "Disciplined, enduring, and focused on mastery. You improve with time.",
            conflictStyle = "You control anger. You may use authority or strategic responses.",
            initiativeStyle = "You take long-term strategic initiative - building foundations for success.",
            strength = "Strategic patience in pursuit",
            challenge = "Can prioritize work over relationships",
            summaryPhrase = "ambitiously and patiently"
        ),
        "Aquarius" to MarsSignData(
            desireStyle = "You pursue intellectually. Mental connection must come first.",
            passionExpression = "Experimental, detached, and unconventional. You try new approaches.",
            pursuitApproach = "Friendly and unconventional. You pursue as a friend first.",
            sexualNature = "Experimental, intellectual, and freedom-oriented. You need mental stimulation.",
            conflictStyle = "You detach from conflict. You prefer logical discussion over emotion.",
            initiativeStyle = "You take innovative initiative - unusual dates, new methods, group activities.",
            strength = "Intellectual approach to passion",
            challenge = "May be emotionally detached",
            summaryPhrase = "unconventionally and intellectually"
        ),
        "Pisces" to MarsSignData(
            desireStyle = "You pursue through intuition and fantasy. You idealize your targets.",
            passionExpression = "Romantic, dreamy, and self-sacrificing. You merge completely.",
            pursuitApproach = "Indirect and empathetic. You pursue by understanding feelings.",
            sexualNature = "Spiritual, transcendent, and boundary-dissolving. You want soul connection.",
            conflictStyle = "You avoid conflict through escape. You may play victim or sacrifice yourself.",
            initiativeStyle = "You take subtle, intuitive initiative - sensing needs, creating art together.",
            strength = "Romantic idealism in love",
            challenge = "Can lose boundaries or escape reality",
            summaryPhrase = "intuitively and idealistically"
        )
    )
}
