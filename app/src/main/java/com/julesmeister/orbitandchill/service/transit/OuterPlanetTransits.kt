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
                timing = "Lasts 1-2 YEARS with multiple hits. Happens once every 84 years (basically once in a lifetime).",
                overview = "Your entire life is about to get SHAKEN UP. Uranus is the cosmic earthquake that demolishes whatever's become too boring, fake, or limiting. Nothing stays the same after this. Think total identity reboot.",
                whatsHappening = "Everything that's been holding you back? Gone. Everything predictable? Disrupted. Everything you thought you were? Questioned. You're waking up to a more authentic, free version of yourself. It's exciting AND terrifying.",
                commonExperiences = listOf(
                    "Sudden, WTF life changes (often stuff you didn't see coming)",
                    "Complete identity shifts - who even AM I anymore?",
                    "Feeling like you CAN'T keep living the old way",
                    "Breaking free from old patterns, relationships, situations",
                    "Suddenly wanting radical changes or weird new paths",
                    "Feeling like you just woke up from a decades-long nap",
                    "NEEDING freedom and authenticity like oxygen",
                    "Lightbulb moments about who you really are"
                ),
                opportunities = listOf(
                    "Actually become yourself - no more faking it",
                    "Break free from what everyone else expects",
                    "Discover talents or paths you never knew existed",
                    "Change things yourself before life forces it",
                    "Channel the chaos into actual innovation",
                    "Question literally everything you thought was permanent"
                ),
                challenges = listOf(
                    "Sudden disruptions you can't control",
                    "Security going poof",
                    "Life you carefully built getting wrecked",
                    "Feeling crazy when you're actually waking up",
                    "Wanting to blow everything up without thinking"
                ),
                howToNavigate = "Expect chaos - stay flexible. Don't fight necessary changes even if they're scary. Use this energy for conscious change, not unconscious destruction. Honor your need for freedom and being real. Make changes on YOUR terms before life makes them for you. Trust your sudden insights. Question everything.",
                warnings = listOf(
                    "Don't nuke your whole life impulsively without thinking",
                    "Don't resist ALL change because you're scared",
                    "Don't act on every random impulse immediately",
                    "Don't burn bridges you might actually need",
                    "Don't go full chaos mode - you still need SOME stability"
                ),
                phases = listOf(
                    "First hit (going forward): Initial wake-up call or disruption",
                    "Middle (going backward): Processing and integrating internally",
                    "Final hit (going forward): Full transformation complete"
                ),
                longTermImpact = "This 1-2 year journey fundamentally rewrites who you are. After it's done, you'll be more authentic, free, and REAL than ever before. People look back at their Uranus-Sun moments as 'when everything changed' - even if it was chaotic AF."
            ),

            "square" to TransitInterpretation(
                transitPlanet = "Uranus",
                natalPlanet = "Sun",
                aspectType = "Square",
                timing = "Multiple hits over several months",
                overview = "Life's getting disrupted - suddenly. Sometimes it's outside events, sometimes it's internal restlessness you can't ignore anymore. Either way, something's gotta change and it's not coming easy.",
                whatsHappening = "You're being shaken up - by circumstances, by yourself, by life. Something MUST change, but there's friction and crisis involved. You're outgrowing the old you, but the new you hasn't shown up yet. It's awkward.",
                commonExperiences = listOf(
                    "Sudden upheavals or curveballs",
                    "Feeling trapped and desperate to break free",
                    "Impulses to radically change everything",
                    "Fighting with authority or rules",
                    "Anxiety, restlessness, feeling 'electrically charged'",
                    "Rebelling against anything limiting you",
                    "Wanting to take risky or radical chances"
                ),
                opportunities = listOf(
                    "Breaking free from real limitations",
                    "Waking up to your authentic self",
                    "Innovation and creative problem-solving",
                    "Liberating yourself from others' expectations",
                    "Discovering hidden parts of yourself"
                ),
                challenges = listOf(
                    "Impulsive, destructive choices",
                    "Burning bridges or wrecking good things",
                    "People resisting your changes",
                    "Not knowing where you're headed",
                    "Balancing freedom needs with actual responsibilities"
                ),
                howToNavigate = "Conscious revolution, not unconscious explosion. Yes, change is necessary. But do it intentionally. Figure out what ACTUALLY needs to change. Make conscious choices, not reactive blow-ups. Find creative solutions. Honor your freedom needs while keeping necessary stability. Take smart risks, not dumb ones.",
                longTermImpact = "Crisis often comes before breakthrough with Uranus. What feels like everything falling apart might be necessary demolition before authentic rebuilding. Trust it, but stay conscious. Real freedom = being yourself, not just breaking rules."
            )
        )
    )

    private val neptuneTransits = mapOf(
        "sun" to mapOf(
            "conjunction" to TransitInterpretation(
                transitPlanet = "Neptune",
                natalPlanet = "Sun",
                aspectType = "Conjunction",
                timing = "Lasts 2-3 YEARS with multiple passes. Super long.",
                overview = "This is the most subtle but profound trip. Neptune dissolves your normal ego and identity, opening you to spiritual stuff, creativity, and universal connection. But it's also super disorienting and foggy.",
                whatsHappening = "Your normal sense of self gets... fuzzy. Goals feel less important. Ego boundaries dissolve. Material success feels hollow. You're more sensitive, intuitive, spiritual, or artistic. But functioning in regular reality? Hard.",
                commonExperiences = listOf(
                    "Identity confusion - who even am I anymore?",
                    "Not caring about worldly success as much",
                    "Increased sensitivity and empathy (feeling EVERYTHING)",
                    "Spiritual seeking or awakening",
                    "Creative and artistic inspiration flowing",
                    "Dreams becoming vivid and meaningful",
                    "Feeling like you're dissolving or losing yourself",
                    "Low energy and unclear direction"
                ),
                opportunities = listOf(
                    "Profound spiritual opening",
                    "Access to creative genius and artistic vision",
                    "Compassion and universal love",
                    "Letting go of ego attachments",
                    "Connecting to something bigger than yourself",
                    "Healing through spiritual practice",
                    "Being able to serve selflessly"
                ),
                challenges = listOf(
                    "Confusion about who you are and where you're going",
                    "Terrible boundaries and discernment",
                    "Vulnerable to illusions, deception, fantasy",
                    "Escapism through substances or victim stories",
                    "Loss of motivation and direction",
                    "Can't function in normal reality"
                ),
                howToNavigate = "This is NOT the time for achievement or ego-building. It's for spiritual development, creativity, and service. Surrender needing to know exactly who you are. Trust the dissolution. Do: meditation, creative expression, helping others, spend time near water, dream journaling, therapy, gentle boundaries.",
                warnings = listOf(
                    "Don't make major commitments or decisions - your judgment is clouded",
                    "Watch for escapism or substance abuse",
                    "Be careful with gurus or 'savior' figures",
                    "Don't give away ALL practical grounding",
                    "Question idealized visions - reality-check them"
                ),
                psychologicalWork = "Neptune wants you to dissolve the separate, defended self and connect to something larger. This means surrendering control and trusting, while staying grounded enough to function. It's a tightrope walk.",
                longTermImpact = "After this completes, you'll have gone through profound spiritual transformation. Your identity becomes less ego-based, more soul-connected. Creative gifts emerge. Compassion deepens. But you gotta navigate the fog to reach clarity. Losing yourself might actually be dissolving the FAKE self to reveal something more real."
            )
        )
    )

    private val plutoTransits = mapOf(
        "sun" to mapOf(
            "conjunction" to TransitInterpretation(
                transitPlanet = "Pluto",
                natalPlanet = "Sun",
                aspectType = "Conjunction",
                timing = "Lasts 2-3 YEARS with multiple exact hits. Happens once every 248 years (you'll never experience this twice).",
                overview = "This is THE MOST intense, profound, life-altering transit possible. Pluto meeting your Sun = complete death and rebirth of your identity. Nothing - NOTHING - stays the same.",
                whatsHappening = "Pluto strips everything down to bedrock truth. Who you thought you were? Dies. Your path? Might be revealed as illusion. Everything fake, superficial, or misaligned gets systematically destroyed - sometimes by your choices, often by circumstances you can't control. From the ashes, a new, authentic, POWERFUL you emerges.",
                commonExperiences = listOf(
                    "Major life crises or transformations",
                    "Death (literal or metaphorical) - relationships ending, careers ending, old identities dying",
                    "Encounters with power - yours or others'",
                    "Psychological intensity and DEEP emotional work",
                    "Obsession, compulsion, or crazy intense focus",
                    "Discovering hidden strength you didn't know you had",
                    "Confronting shadow parts of yourself",
                    "Complete life redirection"
                ),
                opportunities = listOf(
                    "Becoming truly empowered and authentic",
                    "Discovering your real power (soul power, not ego power)",
                    "Stripping away everything false to reveal what's essential",
                    "Deep psychological or therapeutic breakthroughs",
                    "Transformation through facing what you've avoided",
                    "Reclaiming authentic power from toxic dynamics"
                ),
                challenges = listOf(
                    "You CANNOT control this process",
                    "Resistance = crisis",
                    "Everything not real WILL be stripped away",
                    "Feeling like you're being torn apart",
                    "Power struggles or feeling overpowered",
                    "Intensity that's overwhelming"
                ),
                howToNavigate = "Accept that transformation is happening - work WITH it. Let go when Pluto says let go. Face what you've avoided or hidden. Allow the death of what's outgrown. Do deep therapy or psychological work. Don't grasp at what's leaving. Don't resist what's emerging. Feel the intensity without being destroyed. Trust that something authentic is being born.",
                psychologicalWork = "Prime time for deep therapy and shadow work. Pluto WILL bring unconscious stuff to the surface. Engage with it through: depth psychology or therapy, shadow work and confronting denied parts, processing trauma or buried emotions, power dynamics awareness, sexuality and intimacy healing.",
                warnings = listOf(
                    "Don't try to maintain the old identity if it's clearly dying",
                    "Don't use power manipulatively or destructively",
                    "Don't go obsessive without awareness",
                    "Don't avoid the deep work through escapism",
                    "Don't think you're going crazy - transformation IS this intense"
                ),
                phases = listOf(
                    "Encounter (first hit): Something powerful you can't ignore happens",
                    "Deepening (backward motion): You go DEEPER into the transformation",
                    "Integration (final hit): The new you emerges from the ashes"
                ),
                longTermImpact = "After this completes, you are FUNDAMENTALLY TRANSFORMED. The old you? Gone. What emerges is more authentic, powerful, and aligned with your soul's purpose. People describe their Pluto-Sun moments as the most transformative (if brutal) periods of their lives. Death is required for rebirth. What's dying isn't you - it's who you THOUGHT you were. What's being born is who you REALLY are."
            ),

            "square" to TransitInterpretation(
                transitPlanet = "Pluto",
                natalPlanet = "Sun",
                aspectType = "Square",
                timing = "Multiple passes over 1-2 years",
                overview = "Pluto's transformative power comes with HARSH friction. This shows up as crisis, power struggles, or circumstances forcing deep change against your will. It's transformation by ordeal, not gentle evolution.",
                whatsHappening = "Your life or identity is being challenged at the deepest level. Something must transform, but you're resisting OR the transformation is coming through external pressure, crisis, or power dynamics. You might feel like you're fighting for your life.",
                commonExperiences = listOf(
                    "Major crises or life challenges",
                    "Power struggles (with authorities, partners, or yourself)",
                    "Forced endings or transformations",
                    "Encountering your limits and vulnerabilities",
                    "Obsession or compulsion",
                    "Feeling overpowered by circumstances",
                    "Confronting fears or shadow material"
                ),
                opportunities = listOf(
                    "Discovering resilience you didn't know existed",
                    "Authentic empowerment through facing powerlessness",
                    "Deep psychological healing and growth",
                    "Elimination of what's false or limiting",
                    "Strength forged through ordeal"
                ),
                challenges = listOf(
                    "Feeling powerless or overpowered",
                    "Destructive power struggles",
                    "Resisting necessary change creating worse crisis",
                    "Obsessive or compulsive patterns",
                    "Control battles you can't win through force"
                ),
                howToNavigate = "Let go of what's clearly ending, even if it's painful. Face your shadow - the parts you've denied. Transform from WITHIN rather than fighting externally. Accept what you can't control. Use the intensity for deep psychological work. Release the need to dominate OR avoid being dominated. Find your authentic power beneath the power struggles.",
                psychologicalWork = "Essential time for: therapy or depth psychology, confronting trauma or buried material, shadow integration, processing power dynamics in relationships, healing compulsive or obsessive patterns. Real power isn't about control - it's about authentic alignment with your deepest truth and courage to transform.",
                longTermImpact = "Pluto squares are intense refining fires. What survives is real, authentic, powerful. What burns away was already outgrown. Trust that you're being transformed into something more genuine, even if the process is brutal."
            )
        )
    )
}