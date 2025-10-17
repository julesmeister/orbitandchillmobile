package com.julesmeister.orbitandchill.service.transit

/**
 * Jupiter Transit Interpretations
 *
 * Jupiter transits last 1-2 weeks exact, with influence extending months
 * Themes: Growth, expansion, opportunity, optimism, abundance, learning
 * Jupiter transits occur once every 12 years to the same natal planet
 */
object JupiterTransits {

    fun getJupiterTransits(): Map<String, Map<String, TransitInterpretation>> {
        return mapOf(
            "sun" to jupiterToSun,
            "moon" to jupiterToMoon
        )
    }

    private val jupiterToSun = mapOf(
        "conjunction" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Sun",
            aspectType = "Conjunction",
            timing = "Duration: 1-2 weeks exact, influence lasts months. Occurs once every 12 years.",
            overview = "This is one of the most beneficial transits you can experience. Jupiter expands everything it touches, and your Sun represents your core identity, vitality, and life purpose. This conjunction marks a significant growth period.",
            whatsHappening = "Your confidence, optimism, and sense of possibility are all amplified. Opportunities seem to appear from nowhere. You feel more generous, enthusiastic, and willing to take risks. This is a time when life says 'yes' more often than 'no.'",
            commonExperiences = listOf(
                "Major new beginnings aligned with your authentic path",
                "Recognition, advancement, or promotion in career",
                "Expansion of worldview through travel or education",
                "Meeting influential people who support your growth",
                "Taking on leadership roles or increased responsibility",
                "Success in endeavors you initiate now"
            ),
            opportunities = listOf(
                "Start important projects aligned with life purpose",
                "Take calculated risks that stretch your capacity",
                "Say yes to opportunities slightly beyond current ability",
                "Be generous and share your good fortune",
                "Expand consciousness through learning or travel",
                "Initiate leadership or teaching roles"
            ),
            challenges = listOf(
                "Overconfidence or taking on too much",
                "Excessive optimism without practical planning",
                "Weight gain from overindulgence",
                "Promising more than you can deliver",
                "Arrogance or inflation of ego"
            ),
            howToNavigate = "This is your time to go for what you truly want. Take calculated risks. Say yes to opportunities even if they feel slightly beyond your current capacity - Jupiter will help you grow into them. Start important projects, especially those aligned with your life purpose. Be generous but not foolish. This transit comes once every 12 years - make it count.",
            longTermImpact = "Decisions and beginnings made now can set the tone for the next 12-year Jupiter cycle. Plant seeds that align with who you truly are and want to become."
        ),

        "square" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Sun",
            aspectType = "Square",
            timing = "Duration: 1-2 weeks exact",
            overview = "The square brings Jupiter's expansive energy in friction with your core identity. Growth is available, but it requires effort, adjustment, and often comes through obstacles that push you beyond your comfort zone.",
            whatsHappening = "You feel restless and want more - more freedom, more opportunity, more meaning. But you're meeting resistance, either externally or from your own uncertainty about which direction to expand. There's a gap between where you are and where you want to be.",
            commonExperiences = listOf(
                "Overextension - taking on more than you can handle",
                "Conflicts between growth and current commitments",
                "Opportunities that look good but require sacrifice",
                "Tendency toward excess or 'grass is greener' thinking",
                "Questioning your current path without clear alternatives"
            ),
            opportunities = listOf(
                "Pushing past self-imposed limitations",
                "Learning through challenges that expand capacity",
                "Adjusting course toward more authentic expression",
                "Developing better judgment through experience",
                "Finding creative solutions to growth obstacles"
            ),
            challenges = listOf(
                "Impulsive decisions based on restlessness",
                "Abandoning what works in pursuit of novelty",
                "Overcommitting without realistic assessment",
                "Conflicts between expansion and stability",
                "Poor judgment from excessive optimism"
            ),
            howToNavigate = "The key is moderation - something Jupiter doesn't naturally do. Yes, expand, but do so realistically. If something looks too good to be true, examine it carefully. Growth is possible but requires releasing something that's become too small for you. Trust the restlessness as a signal to evolve, but don't throw out what's working in pursuit of the new.",
            longTermImpact = "Sometimes obstacles to easy expansion are protecting you from overextension. True growth might be internal - expanding consciousness, confidence, or philosophical understanding - rather than external acquisition."
        ),

        "trine" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Sun",
            aspectType = "Trine",
            timing = "Duration: 1-2 weeks exact",
            overview = "The trine is Jupiter's most harmonious expression. Growth, opportunity, and good fortune flow naturally without the friction of squares or the intensity of conjunctions. This is a time when things just seem to work out.",
            whatsHappening = "Life feels easier. Doors open. People are supportive. Your natural optimism is rewarded. This isn't luck - it's the universe reflecting your authentic expression back to you in positive ways. Your confidence is well-founded.",
            commonExperiences = listOf(
                "Opportunities that align with your authentic path",
                "Recognition and appreciation from others",
                "Ease in accomplishing goals",
                "Meeting supportive, beneficial people",
                "Increased optimism and faith in life",
                "Natural flow in creative and personal expression"
            ),
            opportunities = listOf(
                "Initiate projects that flow with ease",
                "Make requests and reach out to people",
                "Plant seeds for future growth",
                "Express generosity and share good fortune",
                "Build foundations for harder times ahead",
                "Act on opportunities even though they come easily"
            ),
            challenges = listOf(
                "Taking the ease for granted",
                "Not acting on opportunities because they come too easily",
                "Complacency - why push when everything flows?",
                "Missing opportunities due to comfort"
            ),
            howToNavigate = "Don't waste this gift by being passive. Yes, things flow easily, but you still need to show up and act. Initiate projects, make requests, reach out to people, take opportunities. The ease means less resistance, not zero effort. Plant seeds now that can grow over the coming months. Express generosity - share your good fortune.",
            longTermImpact = "Jupiter trines come 3-4 times in a 12-year cycle. They're bonuses, not guarantees. Use them wisely to advance your authentic path. The ease you feel now can build foundations for harder times ahead."
        ),

        "opposition" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Sun",
            aspectType = "Opposition",
            timing = "Duration: 1-2 weeks exact",
            overview = "The opposition brings Jupiter's expansion through other people and external circumstances. What you seek internally manifests externally, often through relationships, partnerships, or situations that show you yourself from a different angle.",
            whatsHappening = "Growth comes through encounters with others. You might meet people who embody qualities you're developing, or situations that require you to expand beyond your usual self-focus. This transit asks you to balance your needs with others' and grow through relationship.",
            commonExperiences = listOf(
                "Significant meetings with people who expand your worldview",
                "Partnership opportunities (business or personal)",
                "Seeing yourself reflected in others",
                "Balancing self-interest with relationship needs",
                "Learning through different perspectives",
                "Growth requiring compromise or adjustment"
            ),
            opportunities = listOf(
                "Beneficial partnerships or collaborations",
                "Learning from people very different from you",
                "Expanding through relationship rather than solo effort",
                "Finding teachers, mentors, or guides",
                "Travel or education through others",
                "Balancing giving and receiving"
            ),
            challenges = listOf(
                "Giving too much in hopes of receiving",
                "Expecting others to provide growth you must create",
                "Conflicts between independence and relationship",
                "Overcommitting in partnerships",
                "Projecting your growth needs onto others"
            ),
            howToNavigate = "Say yes to significant meetings and partnership opportunities, but maintain your center. Growth through relationship doesn't mean losing yourself in others. Look for win-win situations where both parties expand. Be generous but boundaried. Others can catalyze growth, but you must do the actual growing.",
            longTermImpact = "What you encounter in others during this transit often reflects qualities you're developing. If you meet generous, optimistic, wise people, you're awakening those qualities in yourself."
        )
    )

    private val jupiterToMoon = mapOf(
        "conjunction" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Moon",
            aspectType = "Conjunction",
            timing = "Duration: 1-2 weeks exact",
            overview = "Jupiter expands your emotional nature, needs for security, and connection to home and family. This is generally a wonderfully nurturing transit that brings emotional abundance and the feeling that life is supporting you.",
            whatsHappening = "Your emotions become more expansive, generous, and optimistic. You feel more emotionally secure and able to nurture both yourself and others. Home and family matters benefit. Your intuition may be heightened, and you trust your feelings more.",
            commonExperiences = listOf(
                "Emotional generosity and abundance",
                "Improved family relationships",
                "Feeling emotionally secure and supported",
                "Ability to nurture others without depleting yourself",
                "Enhanced intuition and emotional wisdom",
                "Home improvements or beneficial moves",
                "Feeling optimistic about the future",
                "Comfort and pleasure in domestic life"
            ),
            opportunities = listOf(
                "Heal family wounds through expanded perspective",
                "Create a more abundant home environment",
                "Connect with your heritage or roots",
                "Develop emotional wisdom and maturity",
                "Expand your capacity to care for others",
                "Start a family or improve family relationships"
            ),
            challenges = listOf(
                "Emotional excess or overindulgence in comfort",
                "Using food or security-seeking as emotional compensation",
                "Over-giving in nurturing roles",
                "Idealizing family or past",
                "Emotional spending or domestic extravagance"
            ),
            howToNavigate = "Invest in your emotional foundation. Improve your home. Heal family relationships. Be generous with care and nurturing, to yourself and others. Trust your emotional instincts - they're likely sound now. Create abundance in your personal, private life. Build the emotional security you need for future growth.",
            longTermImpact = "Emotional foundations built now support you for years. This is an excellent time to start a family, buy a home, or heal emotional wounds that have limited your capacity for security and nurturing."
        )
    )
}
