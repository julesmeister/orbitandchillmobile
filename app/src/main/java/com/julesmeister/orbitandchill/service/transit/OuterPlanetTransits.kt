package com.julesmeister.orbitandchill.service.transit

/**
 * Uranus, Neptune, and Pluto Transit Interpretations
 *
 * These are the slowest-moving, most transformative transits
 * - Uranus: 1-2 months exact with multiple passes, themes of change and awakening
 * - Neptune: 2-3 months exact with multiple passes, themes of spirituality and dissolution
 * - Pluto: 6-12 months exact with 2-3 years total influence, themes of transformation
 */
object OuterPlanetTransits {

    fun getOuterPlanetTransits(): Map<String, Map<String, Map<String, TransitInterpretation>>> {
        return mapOf(
            "uranus" to uranusTransits,
            "neptune" to neptuneTransits,
            "pluto" to plutoTransits
        )
    }

    private val uranusTransits = mapOf(
        "sun" to mapOf(
            "conjunction" to TransitInterpretation(
                transitPlanet = "Uranus",
                natalPlanet = "Sun",
                aspectType = "Conjunction",
                timing = "Duration: Influence lasts 1-2 years with multiple exact passes. Occurs once every 84 years.",
                overview = "This is one of the most significant transits of your life. Uranus meeting your Sun represents a complete revolution in your sense of identity and life direction. Nothing will be the same after this transit completes.",
                whatsHappening = "Uranus shatters whatever has become too limiting, predictable, or inauthentic in your life. Your sense of who you are undergoes radical transformation. What felt certain dissolves. What felt impossible becomes necessary. You're awakening to a more authentic, liberated version of yourself - but the process can be incredibly disorienting.",
                commonExperiences = listOf(
                    "Sudden, unexpected life changes (often external events)",
                    "Complete shifts in identity, goals, or life direction",
                    "Feeling you can't continue as before",
                    "Liberation from old patterns, relationships, or situations",
                    "Attraction to radical changes or unconventional paths",
                    "Feeling like you're waking up from a dream",
                    "Increased need for freedom and authenticity",
                    "Brilliant insights about who you really are"
                ),
                opportunities = listOf(
                    "Become truly yourself - authentic and liberated",
                    "Break free from conformity and others' expectations",
                    "Discover hidden talents or new directions",
                    "Make deliberate changes before circumstances force them",
                    "Channel disruptive energy into conscious innovation",
                    "Question everything you thought was fixed"
                ),
                challenges = listOf(
                    "Sudden disruptions beyond your control",
                    "Security feels uncertain",
                    "Carefully built life may be disrupted",
                    "Feeling you're going crazy when actually waking up",
                    "Impulse to blow up life without reflection"
                ),
                howToNavigate = "Expect the unexpected - stay flexible. Don't resist necessary changes, even if they're scary. Channel the energy into conscious innovation rather than unconscious disruption. Honor your need for freedom and authenticity. Make deliberate changes before circumstances force them. Ground the electric energy through conscious practice. Trust your sudden insights and intuitions. Question everything you thought was fixed.",
                warnings = listOf(
                    "Don't blow up your life impulsively without reflection",
                    "Don't resist all change out of fear",
                    "Don't assume every new impulse must be acted on immediately",
                    "Don't burn bridges unnecessarily",
                    "Don't ignore the need for some stability while transforming"
                ),
                phases = listOf(
                    "First pass (direct): Initial awakening or disruption",
                    "Retrograde period: Internal processing and integration",
                    "Final pass (direct): Full manifestation of new identity"
                ),
                longTermImpact = "This transit, which typically lasts 1-2 years with Uranus moving direct and retrograde over your Sun multiple times, fundamentally rewrites who you are. The person you are after this transit will be more authentic, free, and aligned with your true nature than before. Most people look back on their Uranus-Sun conjunctions as pivotal awakening points, even if the process was chaotic or difficult."
            ),

            "square" to TransitInterpretation(
                transitPlanet = "Uranus",
                natalPlanet = "Sun",
                aspectType = "Square",
                timing = "Duration: Multiple passes over months",
                overview = "The square brings Uranus's revolutionary energy in harsh friction with your identity. This often manifests as sudden disruptions, crises, or breakthroughs that force rapid change and awakening.",
                whatsHappening = "Your life is being disrupted - sometimes by external circumstances, sometimes by internal restlessness you can no longer ignore. Something must change, but the change comes with friction, resistance, or crisis. You're outgrowing who you've been, but the new you hasn't fully emerged.",
                commonExperiences = listOf(
                    "Sudden upheavals or unexpected events",
                    "Feeling trapped and desperate for freedom",
                    "Impulses to radically change your life",
                    "Conflicts with authority or restrictions",
                    "Anxiety, restlessness, feeling 'electrically charged'",
                    "Rebellion against limitations",
                    "Attraction to risky or radical changes"
                ),
                opportunities = listOf(
                    "Breaking free from genuine limitations",
                    "Awakening to authentic identity",
                    "Innovation and creative problem-solving",
                    "Liberating yourself from others' expectations",
                    "Discovering hidden aspects of yourself"
                ),
                challenges = listOf(
                    "Impulsive, destructive choices",
                    "Burning bridges or blowing up what's working",
                    "Resistance from others to your changes",
                    "Uncertainty about where you're headed",
                    "Difficulty balancing freedom needs with responsibilities"
                ),
                howToNavigate = "The key is conscious revolution versus unconscious explosion. Yes, change is necessary - the square demands it. But channel the disruptive energy intentionally: Identify what genuinely needs to change. Make conscious choices rather than reactive explosions. Find creative solutions to restrictions. Honor your need for freedom while maintaining necessary stability. Take smart risks, not reckless ones.",
                longTermImpact = "Crisis often precedes breakthrough with Uranus. What feels like everything falling apart may be necessary dismantling before authentic rebuilding. Trust the process, but stay conscious. True freedom comes from being authentically yourself, not just from breaking rules or changing circumstances."
            )
        )
    )

    private val neptuneTransits = mapOf(
        "sun" to mapOf(
            "conjunction" to TransitInterpretation(
                transitPlanet = "Neptune",
                natalPlanet = "Sun",
                aspectType = "Conjunction",
                timing = "Duration: Influence lasts 2-3 years with multiple passes",
                overview = "This is one of the most subtle yet profound transits. Neptune dissolves the boundaries of ego and ordinary identity, opening you to spiritual dimensions, creative inspiration, and universal consciousness. But the process can be deeply disorienting.",
                whatsHappening = "Your normal sense of self, goals, and purpose becomes foggy, uncertain, or less important. Ego boundaries dissolve. Material ambitions may feel hollow. You're more sensitive, intuitive, and connected to spiritual or artistic dimensions, but you may struggle to function in ordinary reality.",
                commonExperiences = listOf(
                    "Identity confusion - not sure who you are anymore",
                    "Decreased motivation for worldly success",
                    "Increased sensitivity and empathy",
                    "Spiritual awakening or seeking",
                    "Creative inspiration and artistic gifts",
                    "Dreams becoming more vivid and significant",
                    "Feeling you're dissolving or losing yourself",
                    "Decreased energy and unclear direction"
                ),
                opportunities = listOf(
                    "Profound spiritual opening",
                    "Access to creative inspiration and artistic vision",
                    "Compassion and universal love",
                    "Letting go of ego attachments",
                    "Connection to something greater than self",
                    "Healing through spiritual practice",
                    "Ability to serve selflessly"
                ),
                challenges = listOf(
                    "Confusion about identity and direction",
                    "Difficulty with boundaries and discernment",
                    "Vulnerability to illusion, deception, or fantasy",
                    "Escapism through substances or victim mentality",
                    "Loss of motivation and direction",
                    "Difficulty functioning in ordinary reality"
                ),
                howToNavigate = "This isn't a transit for achievement or ego-building. It's a time for spiritual development, creative expression, and service. Surrender the need to know exactly who you are or where you're going. Trust the dissolution process. Practices that help: meditation, creative expression, service to others, time near water, dream work, therapy or spiritual counseling, gentle boundaries while remaining open.",
                warnings = listOf(
                    "Avoid major commitments or decisions - judgment is clouded",
                    "Watch for escapism or substance abuse tendencies",
                    "Be careful with gurus or savior figures",
                    "Don't give away all practical grounding",
                    "Question idealized visions - test them against reality"
                ),
                psychologicalWork = "Neptune asks you to dissolve the separate, defended self and connect to something larger. This requires surrendering control and trusting the process, while maintaining enough grounding to function. It's a delicate balance between opening to transcendence and maintaining necessary boundaries.",
                longTermImpact = "After this transit completes, most people find they've undergone profound spiritual transformation. Your identity becomes less ego-based and more soul-connected. Creative gifts often emerge. Compassion deepens. But you must navigate the fog and confusion to reach the clarity on the other side. What feels like losing yourself may actually be dissolving the false self to reveal something more authentic and connected."
            )
        )
    )

    private val plutoTransits = mapOf(
        "sun" to mapOf(
            "conjunction" to TransitInterpretation(
                transitPlanet = "Pluto",
                natalPlanet = "Sun",
                aspectType = "Conjunction",
                timing = "Duration: Influence lasts 2-3 years with multiple exact passes. Occurs once every 248 years.",
                overview = "This is the most intense, profound, and life-altering transit you can experience. Pluto meeting your Sun represents a complete death and rebirth of your identity, life direction, and sense of self. Nothing will remain the same.",
                whatsHappening = "Pluto strips everything down to bedrock truth. Who you thought you were dies. What you thought was your path may be revealed as illusion. Everything false, superficial, or not aligned with your deepest truth is systematically destroyed - sometimes through your choices, often through circumstances beyond your control. From the ashes, a new, more authentic, more powerful you is forged.",
                commonExperiences = listOf(
                    "Major life crises or transformations",
                    "Death (literal or metaphorical) - endings of relationships, careers, identities",
                    "Encounters with power - your own or others'",
                    "Psychological intensity and deep emotional work",
                    "Obsession, compulsion, or intense focus",
                    "Discovery of hidden strength and resilience",
                    "Confrontation with shadow aspects of self",
                    "Complete redirection of life path"
                ),
                opportunities = listOf(
                    "Becoming truly empowered and authentic",
                    "Discovering your real power - not ego power, but soul power",
                    "Stripping away everything false to reveal what's essential",
                    "Deep psychological or therapeutic breakthroughs",
                    "Transformation through facing what you've avoided",
                    "Reclaiming authentic power from manipulative dynamics"
                ),
                challenges = listOf(
                    "Cannot control this process",
                    "Resistance creates crisis",
                    "Everything not real will be stripped away",
                    "May feel you're being torn apart",
                    "Power struggles or feeling overpowered",
                    "Intensity that feels overwhelming"
                ),
                howToNavigate = "Accept that transformation is inevitable - work with it. Let go when Pluto asks you to let go. Face what you've avoided or hidden. Allow the death of what's outgrown. Do deep psychological or therapeutic work. Don't grasp at what's leaving or resist what's emerging. Feel the intensity without being destroyed by it. Trust that something authentic is being born.",
                psychologicalWork = "This is prime time for deep therapy, shadow work, or transformative practices. Pluto will bring unconscious material to the surface. Engage with it consciously through: depth psychology or therapy, shadow work and confronting denied aspects, processing trauma or buried emotions, power dynamics awareness, sexuality and intimacy healing.",
                warnings = listOf(
                    "Don't try to maintain the old identity if it's clearly ending",
                    "Don't use power manipulatively or destructively",
                    "Don't become obsessive without awareness",
                    "Don't avoid the deep work through escapism",
                    "Don't assume you're going crazy - transformation is intense"
                ),
                phases = listOf(
                    "Encounter (first pass): Something powerful happens that you can't ignore",
                    "Deepening (retrograde): You go deeper into the transformation",
                    "Integration (final pass): The new you emerges"
                ),
                longTermImpact = "After this transit completes, you will be fundamentally transformed. The person you were before no longer exists. What emerges is more authentic, powerful, and aligned with your soul's purpose. Most people describe their Pluto-Sun conjunctions as the most transformative, if difficult, periods of their lives. Death is required for rebirth. What's dying isn't you - it's who you thought you were. What's being born is who you truly are."
            ),

            "square" to TransitInterpretation(
                transitPlanet = "Pluto",
                natalPlanet = "Sun",
                aspectType = "Square",
                timing = "Duration: Multiple passes over 1-2 years",
                overview = "The square brings Pluto's transformative power in harsh friction with your identity. This often manifests as crisis, power struggles, or circumstances that force deep change against your will. It's Pluto's transformative fire, but delivered as ordeal rather than natural evolution.",
                whatsHappening = "Your life or identity is being challenged at a fundamental level. Something must transform, but you're resisting or the transformation is coming through external pressure, crisis, or power dynamics. You may feel you're fighting for your life, literal or metaphorical.",
                commonExperiences = listOf(
                    "Major crises or life challenges",
                    "Power struggles (with authorities, partners, or yourself)",
                    "Forced endings or transformations",
                    "Encountering your limits and vulnerabilities",
                    "Obsession or compulsion",
                    "Feeling overpowered by circumstances",
                    "Confrontation with fears or shadow material"
                ),
                opportunities = listOf(
                    "Discovering resilience you didn't know you had",
                    "Authentic empowerment through facing powerlessness",
                    "Deep psychological healing and growth",
                    "Elimination of what's false or limiting",
                    "Strength forged through ordeal"
                ),
                challenges = listOf(
                    "Feeling powerless or overpowered",
                    "Destructive power struggles",
                    "Resistance to necessary change creating crisis",
                    "Obsessive or compulsive patterns",
                    "Control battles that can't be won through force"
                ),
                howToNavigate = "Let go of what's clearly ending, even if painful. Face your shadow - the parts you've denied. Transform from within rather than fighting externally. Accept what you cannot control. Use the intensity for deep psychological work. Release the need to dominate or avoid being dominated. Find your authentic power beneath the power struggles.",
                psychologicalWork = "Essential time for: therapy or depth psychological work, confronting trauma or buried material, shadow integration, processing power dynamics in relationships, healing compulsive or obsessive patterns. Real power isn't about control. It's about authentic alignment with your deepest truth and the courage to transform when necessary.",
                longTermImpact = "Pluto squares are intense, but they're refining fires. What survives is real, authentic, and powerful. What burns away was already outgrown. Trust that you're being transformed into something more genuine, even if the process is painful."
            )
        )
    )
}
