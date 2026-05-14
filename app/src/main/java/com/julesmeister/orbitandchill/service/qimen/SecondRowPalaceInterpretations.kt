package com.julesmeister.orbitandchill.service.qimen

/**
 * Second row of Nine Palaces (positions 4-6)
 * Xun (Southeast), Zhong (Center), Qian (Northwest)
 */
object SecondRowPalaceInterpretations {

    fun getXunPalaceInterpretation() = PalaceInterpretation(
        position = 4,
        name = "Xun Palace (巽宫)",
        direction = "Southeast (辰位)",
        trigram = "☴ Xun (Wind)",
        element = "Wood",
        lifeDomain = "Communication, Siblings, Travel, Traditions",
        whatItMeans = """
            The Xun Palace represents communication, relationships with siblings, long-distance 
            travel, and connection to traditions and methodologies. This is your "exchange" 
            energy - how you communicate and transfer knowledge.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: Communication is central - perhaps you're in sales, teaching, 
            writing, or media. Sibling relationships are significant. Travel features often, 
            or you have interest in foreign cultures.

            Your approach: You likely think and process information quickly. You may have 
            learned a lot from siblings or early peer groups. Traditional knowledge or methods 
            may interest you.

            Relationships: Sibling relationships heavily influence your life path. You 
            communicate your way into others' hearts - or sometimes get in trouble for 
            what you say.
        """.trimIndent(),
        strengths = """
            Excellent communication skills, adaptability, ability to learn and share knowledge. 
            Natural curiosity about different cultures and traditions. Can broker information 
            and connect people. Quick learner who picks up new skills easily.
        """.trimIndent(),
        challenges = """
            May struggle with consistency in communication - can be duplicitous. Sibling 
            relationships may bring more stress than support. Travel can become avoidance 
            of responsibility. May absorb too much information without processing.
        """.trimIndent(),
        advice = """
            Your communication is your power - use it wisely. Honor sibling relationships 
            even when difficult. Travel expands but doesn't escape. Find a tradition or 
            methodology that grounds your scattered energy.
        """.trimIndent()
    )

    fun getZhongPalaceInterpretation() = PalaceInterpretation(
        position = 5,
        name = "Zhong Palace (中宫)",
        direction = "Center",
        trigram = "Transforms based on surrounding",
        element = "Earth (transforms)",
        lifeDomain = "Self, Transformation, Core Identity",
        whatItMeans = """
            The Zhong Palace represents your core self - the center of your chart. While 
            often appearing empty, this palace shows your transformation ability and how 
            you hold the entire chart together.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: You're the type who can handle complex, multi-faceted 
            situations. You have the ability to transform and adapt - no single label fits. 
            Your identity is central to how your chart functions.

            Your approach: You likely know yourself well and have strong self-awareness. 
            When balanced, you can navigate any situation. When imbalanced, identity crisis 
            may occur.

            Relationships: How you see yourself significantly impacts relationships. Your 
            self-worth affects partnership dynamics. Your ability to transform influences 
            how you grow together.
        """.trimIndent(),
        strengths = """
            Central role - ability to harmonize all chart elements. Strong transformation 
            capability - you can reinvent yourself. Core stability that supports others. 
            Versatility and adaptability in any situation.
        """.trimIndent(),
        challenges = """
            May struggle to define yourself outside of relationships or roles. Identity 
            crisis is possible when core is imbalanced. Can take on too much responsibility 
            for others' transformations. Center can become hollow if not nurtured.
        """.trimIndent(),
        advice = """
            Your center is your strength - nurture it through regular self-reflection. 
            You transform through action, not just thought. Don't wait for identity - 
            become who you want to be through doing.
        """.trimIndent()
    )

    fun getQianPalaceInterpretation() = PalaceInterpretation(
        position = 6,
        name = "Qian Palace (乾宫)",
        direction = "Northwest (戌位)",
        trigram = "☰ Qian (Heaven)",
        element = "Metal",
        lifeDomain = "Father, Philosophy, Legacy, Higher Education",
        whatItMeans = """
            The Qian Palace represents your relationship with your father (or father figures), 
            your philosophical beliefs, your legacy, and connection to higher education. 
            This is your "structure" energy - how you organize and leave behind.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: Father relationships and philosophical/educational pursuits 
            are significant. You likely have strong opinions about how things should be 
            organized and have authority to implement structures.

            Your approach: You may seek higher education or have advanced degrees. Your 
            belief system is important - either deeply developed or actively questioning.

            Relationships: Your relationship with your father shaped your relationship 
            with authority. In partnerships, you may take the structured/organizing role. 
            How you leave a legacy (children, work, ideas) is important.
        """.trimIndent(),
        strengths = """
            Strong organizational ability, clear belief systems, natural authority. 
            Connection to father or father figures brings resources. You know how to 
            create lasting structures. Higher education aptitude.
        """.trimIndent(),
        challenges = """
            Father relationship may have been difficult or absent. Can become rigid in 
            beliefs. May struggle with letting go of control. Legacy anxiety - worry about 
            what you'll leave behind.
        """.trimIndent(),
        advice = """
            Father wounds can be healed - seek to understand rather than blame. Your 
            beliefs serve you but don't become dogma. Your legacy is created daily through 
            how you show up, not just what you leave.
        """.trimIndent()
    )
}