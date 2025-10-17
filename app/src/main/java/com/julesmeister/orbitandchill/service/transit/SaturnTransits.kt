package com.julesmeister.orbitandchill.service.transit

/**
 * Saturn Transit Interpretations
 *
 * Saturn transits last 2-4 weeks exact, with influence extending months
 * Themes: Responsibility, discipline, limitation, maturity, structure, lessons
 * Saturn transits occur roughly every 29 years to the same natal planet
 */
object SaturnTransits {

    fun getSaturnTransits(): Map<String, Map<String, TransitInterpretation>> {
        return mapOf(
            "sun" to saturnToSun
        )
    }

    private val saturnToSun = mapOf(
        "conjunction" to TransitInterpretation(
            transitPlanet = "Saturn",
            natalPlanet = "Sun",
            aspectType = "Conjunction",
            timing = "Duration: 2-4 weeks exact, influence lasts months. Occurs roughly every 29 years.",
            overview = "This is one of the most significant transits you'll experience in your lifetime, occurring roughly every 29 years. Saturn meeting your Sun represents a major maturation point - the universe asking you to grow up in specific ways related to your identity and life purpose.",
            whatsHappening = "Saturn brings reality checks to your core identity. Who you thought you were meets who you actually are. Your life path is tested: Are you on track? Are you living authentically? Are you meeting your responsibilities? This transit strips away pretense and forces honest self-assessment.",
            commonExperiences = listOf(
                "Decreased energy and vitality (especially initially)",
                "Responsibilities feel heavy and limiting",
                "Recognition or success feels delayed or blocked",
                "Self-doubt and questioning of your path",
                "Authority figures or circumstances limiting your freedom",
                "Feeling older, more serious, less spontaneous",
                "Having to prove yourself or work twice as hard"
            ),
            opportunities = listOf(
                "Authentic maturity and self-mastery",
                "Becoming your own authority",
                "Committing fully to your true path",
                "Building lasting foundations for the future",
                "Developing discipline and realistic self-assessment",
                "Earning real achievement through genuine effort",
                "Stripping away false personas to find authentic self"
            ),
            challenges = listOf(
                "Depression or heaviness",
                "Feeling blocked or limited",
                "Harsh self-criticism",
                "Authority conflicts",
                "Energy depletion",
                "Questioning your worth or path"
            ),
            howToNavigate = "Accept that this is a time of consolidation, not expansion. Work hard. Be disciplined. Face your limitations honestly. Take responsibility for your life completely. Release what isn't working - relationships, careers, or self-concepts that are based on illusion. Build what will last. This isn't a punishment - it's an opportunity to align with reality and build something solid. What you construct now, through genuine effort and honest self-assessment, will support you for decades.",
            psychologicalWork = "Ask yourself: Am I being who I authentically am? Am I on my true path? Am I taking full responsibility for my life? Am I building something that will last? Saturn demands honest answers.",
            longTermImpact = "This transit can be challenging, but it's profoundly maturing. People often look back at their Saturn-Sun conjunctions as the time they finally grew up and became who they truly are. Foundations built now last 29 years until the next cycle.",
            ageSpecific = "This typically occurs around ages 29-30 (Saturn Return generation), 58-60, and 87-90. Each brings age-appropriate maturity tests."
        ),

        "square" to TransitInterpretation(
            transitPlanet = "Saturn",
            natalPlanet = "Sun",
            aspectType = "Square",
            timing = "Duration: 2-4 weeks exact",
            overview = "The square brings Saturn's limiting, testing energy in harsh friction with your core identity. This is often experienced as one of the more difficult transits, bringing obstacles, delays, and a general feeling of life being harder than usual.",
            whatsHappening = "You're facing tests and obstacles that challenge your sense of self and life direction. Efforts meet resistance. Recognition is delayed. Responsibilities feel overwhelming. You may feel blocked, limited, or that nothing you do is good enough. This is Saturn saying: 'Strengthen yourself. Work harder. Be more realistic.'",
            commonExperiences = listOf(
                "Major obstacles to goals and plans",
                "Authority conflicts (bosses, parents, institutions)",
                "Feeling undervalued or criticized",
                "Energy depletion and physical heaviness",
                "Responsibilities that limit freedom",
                "Self-doubt and harsh self-criticism",
                "Things taking longer and being harder than expected",
                "Feeling behind or not measuring up"
            ),
            opportunities = listOf(
                "Developing authentic self-discipline and inner authority",
                "Realistic self-assessment",
                "Perseverance and resilience",
                "Character and integrity",
                "The ability to work through obstacles",
                "Maturity forged through challenge"
            ),
            challenges = listOf(
                "Giving up because things are hard",
                "Blaming others for your limitations",
                "Rushing or trying to force outcomes",
                "Avoiding responsibilities or cutting corners",
                "Wallowing in self-pity or victimhood"
            ),
            howToNavigate = "Work harder but smarter - effort matters now. Accept limitations and work within them. Don't take obstacles personally - they're neutral. Build foundations even if progress feels slow. Be realistic about timelines and capabilities. Face fears and inadequacies honestly. Develop discipline and patience. Ask: 'What is this difficulty teaching me?'",
            longTermImpact = "Saturn squares aren't meant to break you - they're meant to strengthen you. The obstacles aren't punishments; they're training. You're developing the character, discipline, and resilience needed for your authentic path. What doesn't kill you makes you stronger - literally, with Saturn.",
            ageSpecific = "Saturn squares typically happen around ages 7, 21, 36, 51, 66, and 81 in the Saturn cycle. They're tough, but they build the character needed for your journey. What you achieve through this difficulty will be solid and lasting."
        ),

        "opposition" to TransitInterpretation(
            transitPlanet = "Saturn",
            natalPlanet = "Sun",
            aspectType = "Opposition",
            timing = "Duration: 2-4 weeks exact",
            overview = "The opposition brings Saturn's reality-testing through relationships and external circumstances. This often manifests as significant relationship challenges or responsibilities that force maturity through your interactions with others.",
            whatsHappening = "Saturn's maturity demands come through other people - partners, authorities, or circumstances that require you to be more responsible, realistic, or disciplined in relationship. You may face hard truths about partnerships or be asked to commit more fully (or end what isn't working).",
            commonExperiences = listOf(
                "Relationship tests and reality checks",
                "Commitment questions (deeper commitment or ending?)",
                "Responsibilities from or to partners",
                "Authority figures demanding accountability",
                "Seeing your limitations reflected in others",
                "Partnership obligations feeling heavy",
                "Need for better boundaries or structure in relationships"
            ),
            opportunities = listOf(
                "Deepening committed relationships through honest work",
                "Ending relationships that prevent authentic growth",
                "Learning mature partnership skills",
                "Developing realistic relationship expectations",
                "Building lasting partnerships on solid foundations",
                "Becoming your own authority even in relationship"
            ),
            challenges = listOf(
                "Relationship conflicts or endings",
                "Feeling burdened by partnership obligations",
                "Authority confrontations",
                "Difficulty balancing self and relationship",
                "Harsh relationship reality checks"
            ),
            howToNavigate = "Face relationship realities honestly. Commit fully to what's working, release what isn't. Take responsibility in partnerships without losing yourself. Develop mature boundaries and structures. Don't blame others for your growth needs. Build relationships on realistic foundations. Honor commitments but don't martyr yourself.",
            longTermImpact = "True partnership requires mature commitment and realistic expectations. You can't be who you authentically are while avoiding real relationship responsibility. Nor can you carry all the weight - balance is needed. The right relationships will deepen and strengthen through this transit. Relationships based on illusion, immaturity, or avoidance of reality will struggle or end. Trust the process - what survives is real."
        )
    )
}
