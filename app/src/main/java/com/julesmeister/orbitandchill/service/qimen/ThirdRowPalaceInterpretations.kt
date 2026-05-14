package com.julesmeister.orbitandchill.service.qimen

/**
 * Third row of Nine Palaces (positions 7-9)
 * Dui (West), Gen (Northeast), Li (South)
 */
object ThirdRowPalaceInterpretations {

    fun getDuiPalaceInterpretation() = PalaceInterpretation(
        position = 7,
        name = "Dui Palace (兑宫)",
        direction = "West (酉位)",
        trigram = "☱ Dui (Lake)",
        element = "Metal",
        lifeDomain = "Relationships, Children, Creativity, Joy",
        whatItMeans = """
            The Dui Palace represents your romantic relationships, children (or younger 
            connections), creativity, and relationship with joy and pleasure. This is your 
            "connection" energy - how you relate intimately.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: Relationships are central - you may prioritize partnership 
            or struggle with them. Creative expression (or creative blocks) is significant. 
            Joy and pleasure may be elusive or a core value.

            Your approach: You likely seek harmony in relationships and may compromise 
            too much. Creative outlets are important for wellbeing. Children (or younger 
            people) may be a joy or challenge.

            Relationships: Partnership is a key life theme - you're learning through 
            relationships. Your approach to pleasure and joy reveals self-nurturing patterns.
        """.trimIndent(),
        strengths = """
            Natural charm and social skills, creative ability, understanding of relationship 
            dynamics. You bring joy to others and have diplomatic skills. Can create 
            harmony in difficult situations.
        """.trimIndent(),
        challenges = """
            Relationship patterns may be difficult - repeating negative cycles. Can 
            compromise too much or people-please. Creative blocks may indicate blocked 
            joy. May struggle with boundaries in relationships.
        """.trimIndent(),
        advice = """
            Relationships are your teacher - every partner reflects unhealed parts. 
            Create joy for yourself, don't depend on others. Let children be children 
            - they're not your therapists. Boundaries create healthy relationships.
        """.trimIndent()
    )

    fun getGenPalaceInterpretation() = PalaceInterpretation(
        position = 8,
        name = "Gen Palace (艮宫)",
        direction = "Northeast (丑位)",
        trigram = "☶ Gen (Mountain)",
        element = "Earth",
        lifeDomain = "Youngest Child, Property, Endings, Spirituality",
        whatItMeans = """
            The Gen Palace represents your relationship with your youngest child (or youngest 
            energy), property and real estate, how you handle endings, and your spiritual 
            connection. This is your "foundation" and "completion" energy.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: Property matters (buying/selling/inheriting) may feature. 
            Endings and new beginnings are a theme - you may have experienced significant 
            closures. Spiritual connection may be important or overlooked.

            Your approach: You likely value privacy and may be reserved about inner life. 
            Real estate may be a significant investment or interest. You may have complex 
            relationship with the youngest child or youngest energy in your life.

            Relationships: Youngest child (if applicable) has special influence. Endings 
            may have been traumatic - you may resist them. Property represents security 
            and foundation.
        """.trimIndent(),
        strengths = """
            Deep inner wisdom, ability to complete what you start, privacy protection. 
            Strong connection to property/roots. You know how to handle endings. Spiritual 
            depth when cultivated.
        """.trimIndent(),
        challenges = """
            Youngest child relationships may be difficult. May resist necessary endings. 
            Property issues can cause stress. Can be too private or closed off spiritually. 
            Endings trigger fears.
        """.trimIndent(),
        advice = """
            Youngest child needs your attention. Endings create space for new beginnings - 
            embrace them. Property is foundation, not identity. Your inner life needs 
            expression - spiritual practice helps.
        """.trimIndent()
    )

    fun getLiPalaceInterpretation() = PalaceInterpretation(
        position = 9,
        name = "Li Palace (离宫)",
        direction = "South (午位)",
        trigram = "☲ Li (Fire)",
        element = "Fire",
        lifeDomain = "Fame, Reputation, Vision, Spirituality",
        whatItMeans = """
            The Li Palace represents your fame and reputation (how you're known), your 
            vision and consciousness, and your spiritual awareness. This is your "visibility" 
            energy - how you shine and what you see.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: Your reputation and how you're perceived matters deeply. 
            You may have visible success or struggle with visibility. Vision and spiritual 
            awareness are either developed or seeking development.

            Your approach: You likely have strong opinions about truth and can see through 
            deception. Fame matters - either you seek it or it was denied. Spiritual 
            matters may have been significant in your life.

            Relationships: How you're known in relationships matters to you. Your vision 
            influences partnership choices. Others may see you differently than you see yourself.
        """.trimIndent(),
        strengths = """
            Clear vision and perception, natural integrity that builds reputation. Strong 
            spiritual awareness. You can see truth clearly and have ability to inspire 
            others. Fire gives charisma.
        """.trimIndent(),
        challenges = """
            Reputation anxiety - fear of being misunderstood. Can become preachy about 
            truth. Vision may be limited by ego. Fame-seeking can lead to burnout. 
            Others may not see your true self.
        """.trimIndent(),
        advice = """
            Your reputation is built through integrity, not image management. Your vision 
            is your gift - share it. Fame follows service, not seeking. Your spiritual 
            sight is accurate - trust it while staying humble.
        """.trimIndent()
    )
}