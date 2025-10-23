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
            timing = "Lasts 2-4 weeks, but you'll feel it for months. Happens once every 29 years!",
            overview = "This is a BIG one - it only happens every 29 years. Think of it as life saying 'time to grow up' in a very specific way. Not fun, but necessary. The universe is asking you to get real about who you are and where you're going.",
            whatsHappening = "Reality check incoming. Who you THINK you are meets who you ACTUALLY are. Your whole life gets tested. Are you on the right path? Being yourself? Meeting your responsibilities? It's heavy. Saturn strips away the BS and makes you deal with the truth.",
            commonExperiences = listOf(
                "Feeling tired and drained (especially at first)",
                "Responsibilities feeling crushing",
                "Success or recognition delayed or blocked",
                "Doubting yourself and your path big time",
                "Bosses, parents, or life itself limiting you",
                "Feeling old, serious, less fun",
                "Having to work twice as hard for half the credit"
            ),
            opportunities = listOf(
                "Actually growing up and owning your life",
                "Becoming your own boss (internally)",
                "Committing fully to what's really you",
                "Building stuff that'll last for decades",
                "Getting disciplined and realistic",
                "Earning real success through real work",
                "Dropping fake versions of yourself and being real"
            ),
            challenges = listOf(
                "Feeling depressed or super heavy",
                "Feeling stuck or blocked",
                "Being way too hard on yourself",
                "Fighting with authority figures",
                "Totally running out of energy",
                "Questioning if you're good enough or on the right path"
            ),
            howToNavigate = "Accept that this is NOT a growth period - it's a consolidation period. Work your butt off. Be disciplined. Face your limits honestly. Take responsibility for EVERYTHING in your life. Let go of what's not working - jobs, relationships, fake versions of yourself. Build what's real. This isn't punishment - it's alignment. What you build now through honest work will last 29 years.",
            psychologicalWork = "Real talk: Am I being my real self? Am I on the right path? Am I taking full responsibility? Am I building something real? Saturn wants honest answers, not pretty lies.",
            longTermImpact = "Yeah, this transit sucks. But it's the MOST maturing thing you'll experience. People look back at their Saturn-Sun moments as 'when I finally grew up and became myself.' What you build now lasts until the next cycle in 29 years.",
            ageSpecific = "Usually hits around ages 29-30 (hello Saturn Return!), 58-60, and 87-90. Each one brings level-appropriate adulting tests."
        ),

        "square" to TransitInterpretation(
            transitPlanet = "Saturn",
            natalPlanet = "Sun",
            aspectType = "Square",
            timing = "Lasts 2-4 weeks",
            overview = "This is one of the harder transits. Everything feels blocked, delayed, or just... hard. Like life turned up the difficulty setting. Saturn is testing you, building your character through obstacles.",
            whatsHappening = "You're hitting walls. Lots of them. Your efforts meet resistance. Recognition doesn't come. Responsibilities pile up. Nothing seems good enough. You feel blocked, limited, stuck. Saturn's basically saying: 'Get stronger. Work harder. Be more real.'",
            commonExperiences = listOf(
                "Major roadblocks to your goals",
                "Fighting with bosses, parents, or The System",
                "Feeling undervalued or constantly criticized",
                "Physical exhaustion and heaviness",
                "Responsibilities killing your freedom",
                "Doubting yourself hardcore",
                "Everything taking WAY longer than it should",
                "Feeling behind everyone else"
            ),
            opportunities = listOf(
                "Building real self-discipline and inner strength",
                "Getting realistic about yourself",
                "Learning to keep going when it's hard",
                "Developing actual integrity",
                "Getting good at working through obstacles",
                "Maturing through challenges"
            ),
            challenges = listOf(
                "Giving up because it's too hard",
                "Blaming everyone else for your problems",
                "Trying to rush or force things",
                "Avoiding responsibility or taking shortcuts",
                "Playing victim or wallowing in self-pity"
            ),
            howToNavigate = "Work harder AND smarter - effort counts now. Accept your limits and work within them. Don't take obstacles personally - they just ARE. Keep building even though progress is slow. Be realistic about timing. Face your fears and flaws honestly. Get disciplined. Be patient. Ask: 'What is this teaching me?'",
            longTermImpact = "Saturn squares aren't trying to break you - they're making you stronger. The obstacles aren't punishments; they're training. You're building the discipline and strength needed for your real path. What doesn't kill you makes you stronger - actually true with Saturn.",
            ageSpecific = "These hit around ages 7, 21, 36, 51, 66, and 81. They suck every time, but they build the character you need. What you achieve through this struggle will be solid and real."
        ),

        "opposition" to TransitInterpretation(
            transitPlanet = "Saturn",
            natalPlanet = "Sun",
            aspectType = "Opposition",
            timing = "Lasts 2-4 weeks",
            overview = "Saturn's reality testing comes through OTHER PEOPLE now. Relationships get real. Partnerships get tested. Life uses other people to show you where you need to grow up.",
            whatsHappening = "Saturn's 'get real' energy comes through partners, bosses, or other people. They're forcing you to be more responsible, mature, or realistic in relationships. You might face hard truths about partnerships or need to commit fully (or end things that aren't working).",
            commonExperiences = listOf(
                "Relationship reality checks",
                "Make-or-break commitment questions",
                "Responsibilities from or to partners",
                "Bosses or authority figures demanding more",
                "Seeing your own flaws in other people",
                "Partnership duties feeling heavy AF",
                "Needing better boundaries in relationships"
            ),
            opportunities = listOf(
                "Deepening real relationships through honest work",
                "Ending relationships that block your growth",
                "Learning how mature partnerships actually work",
                "Getting realistic about relationship expectations",
                "Building lasting partnerships on solid ground",
                "Being your own person even in relationships"
            ),
            challenges = listOf(
                "Relationship conflicts or breakups",
                "Feeling crushed by partnership obligations",
                "Fighting with authority figures",
                "Struggling to balance yourself and the relationship",
                "Harsh wake-up calls about relationships"
            ),
            howToNavigate = "Face relationship realities head-on. Commit fully to what's working, let go of what's not. Take responsibility in partnerships without losing yourself. Build mature boundaries and structures. Don't blame them for your growth needs. Build relationships on real foundations. Honor commitments but don't be a martyr.",
            longTermImpact = "Real partnership needs mature commitment and realistic expectations. You can't be yourself while avoiding real relationship responsibility. But you also can't carry everything - balance matters. The right relationships get stronger through this. Relationships based on illusion, immaturity, or avoiding reality will struggle or end. Trust it - what survives is real."
        )
    )
}