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
            timing = "Lasts 1-2 weeks, but you'll feel it for months. Happens once every 12 years!",
            overview = "Lucky you! This is like having the universe say 'YES' to everything you do. Think of it as your personal lucky streak - the kind of timing when doors open easily and life just... flows.",
            whatsHappening = "You feel unstoppable right now. More confident. More optimistic. Like you can do anything. Opportunities pop up out of nowhere. People notice you. Good things just seem to happen. It's like the universe turned up the volume on all the good stuff.",
            commonExperiences = listOf(
                "Big new starts that feel totally right",
                "Getting recognized at work (raises, promotions, kudos)",
                "Travel plans coming together perfectly",
                "Meeting people who really help you level up",
                "Taking on bigger roles and crushing it",
                "Things you start now actually succeed"
            ),
            opportunities = listOf(
                "Start that passion project you've been thinking about",
                "Take smart risks - stretch yourself a little",
                "Say yes even if you feel slightly underqualified",
                "Share your good luck with others",
                "Learn something new or go somewhere you've never been",
                "Step into leadership roles"
            ),
            challenges = listOf(
                "Feeling so confident you bite off more than you can chew",
                "Thinking nothing can go wrong (it still can)",
                "Overdoing it with food, spending, or partying",
                "Promising things you can't actually deliver",
                "Getting a big head about your success"
            ),
            howToNavigate = "This is YOUR time - go for it. Take chances. Start things. Say yes to stuff that scares you a little. Jupiter's got your back. Just don't go totally wild. Be smart about it. This only happens once every 12 years so make it count.",
            longTermImpact = "What you start now can shape the next 12 years of your life. Choose things that match who you really are, not just what looks good."
        ),

        "square" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Sun",
            aspectType = "Square",
            timing = "Lasts about 1-2 weeks",
            overview = "You want MORE right now - more freedom, more adventure, more meaning. But it's not coming easy. There's friction. Think of it like growing pains - you're expanding, but it's awkward.",
            whatsHappening = "You feel restless. Stuck. Like your life is too small for you. You want to break free and do something big. But when you try, you hit walls. Or you're not sure which direction to go. It's frustrating.",
            commonExperiences = listOf(
                "Taking on way too much and getting overwhelmed",
                "Good opportunities that require giving something up",
                "Wanting to quit things that aren't actually bad",
                "Grass-is-greener syndrome - everything else looks better",
                "Questioning your whole life without clear answers"
            ),
            opportunities = listOf(
                "Breaking through limits you put on yourself",
                "Learning what you're actually capable of",
                "Figuring out what needs to change (vs. what's just restlessness)",
                "Getting better at knowing what's real vs. what's fantasy",
                "Finding creative ways around obstacles"
            ),
            challenges = listOf(
                "Making impulsive choices because you're bored",
                "Throwing away good stuff chasing shiny new things",
                "Saying yes to everything, then drowning",
                "Fighting between staying safe and taking risks",
                "Being too optimistic about sketchy opportunities"
            ),
            howToNavigate = "Slow down. Jupiter makes everything feel urgent, but it's not. You DO need to grow, but not recklessly. If something looks too good to be true, check it out carefully. Maybe you need to let go of something that's become too small. Just make sure it's the right thing.",
            longTermImpact = "Sometimes roadblocks are actually saving you from disasters. Real growth might be on the inside - getting more confident, wiser, broader-minded - not just getting more stuff or doing more things."
        ),

        "trine" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Sun",
            aspectType = "Trine",
            timing = "Lasts 1-2 weeks",
            overview = "This is Jupiter's sweet spot. Things just... work. Doors open. People say yes. Life feels easy. It's like being on a winning streak without even trying.",
            whatsHappening = "Everything flows. You ask for something and get it. You try something and it works. People like you. Opportunities show up. You feel good about life. Not in a fake way - things really are going well.",
            commonExperiences = listOf(
                "Right opportunities at the right time",
                "People appreciating you and showing it",
                "Goals happening easier than expected",
                "Meeting helpful people randomly",
                "Feeling genuinely optimistic (not forcing it)",
                "Creativity and work flowing naturally"
            ),
            opportunities = listOf(
                "Start projects that'll be easy to maintain",
                "Ask for things - people are likely to say yes",
                "Plant seeds for later (momentum continues)",
                "Share your good fortune - pay it forward",
                "Build stuff now while it's easy",
                "Don't ignore opportunities just because they came easily"
            ),
            challenges = listOf(
                "Taking it for granted",
                "Not using the opportunities because they feel too easy",
                "Getting lazy - why push when everything flows?",
                "Missing chances because you're too comfortable"
            ),
            howToNavigate = "Don't waste this by being lazy. Yes, things are easy right now, but you still have to show up. Start stuff. Ask for things. Reach out to people. Say yes to opportunities. Easy doesn't mean zero effort - it means less resistance. Use it.",
            longTermImpact = "These easy periods come a few times every 12 years. They're bonuses - use them to build foundations that'll help when things get hard again."
        ),

        "opposition" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Sun",
            aspectType = "Opposition",
            timing = "Lasts 1-2 weeks",
            overview = "Growth is coming through OTHER PEOPLE right now. Partners, friends, even random encounters are bringing opportunities. It's like the universe is using them to show you what's possible.",
            whatsHappening = "You're meeting people who change your perspective. Or situations are forcing you to think about someone else, not just yourself. Growth isn't solo right now - it's through relationship, collaboration, compromise.",
            commonExperiences = listOf(
                "Meeting people who totally expand your world",
                "Partnership offers (business or romantic)",
                "Seeing parts of yourself in other people",
                "Having to balance what YOU want with what THEY want",
                "Learning from totally different perspectives",
                "Growing by making compromises or adjustments"
            ),
            opportunities = listOf(
                "Partnerships that actually benefit both people",
                "Learning from people nothing like you",
                "Growing through teamwork instead of going solo",
                "Finding mentors or teachers",
                "Travel or education through connections",
                "Getting better at give-and-take"
            ),
            challenges = listOf(
                "Giving too much hoping they'll give back",
                "Expecting them to make you grow (you gotta do it)",
                "Fighting between independence and partnership",
                "Promising too much in relationships",
                "Putting your growth on other people"
            ),
            howToNavigate = "Say yes to good partnerships and collaborations, but don't lose yourself. Growing WITH someone doesn't mean giving up who you are. Look for win-wins where both people benefit. Be generous but have boundaries. Others can spark growth, but you do the work.",
            longTermImpact = "The people you meet now often reflect qualities YOU'RE developing. If you meet generous, wise, optimistic people, you're probably waking up those qualities in yourself."
        )
    )

    private val jupiterToMoon = mapOf(
        "conjunction" to TransitInterpretation(
            transitPlanet = "Jupiter",
            natalPlanet = "Moon",
            aspectType = "Conjunction",
            timing = "Lasts 1-2 weeks",
            overview = "Your feelings get an upgrade. You feel more emotionally secure, generous, and optimistic. Home and family stuff benefits big time. It's like emotional abundance - there's more than enough to go around.",
            whatsHappening = "You feel GOOD. Emotionally full in the best way. More patient. More generous. More trusting that life will work out. Home feels cozy. Family feels supportive. Your gut instincts are probably spot-on right now.",
            commonExperiences = listOf(
                "Feeling generous and abundant emotionally",
                "Family relationships getting better",
                "Feeling secure and supported",
                "Being able to care for others without burning out",
                "Intuition on point",
                "Home improvements going well",
                "Feeling optimistic about the future",
                "Actually enjoying home and family time"
            ),
            opportunities = listOf(
                "Heal old family drama with fresh perspective",
                "Make your home more comfortable and abundant",
                "Connect with your roots or heritage",
                "Get emotionally wiser and more mature",
                "Level up your ability to care for people",
                "Start a family or improve family bonds"
            ),
            challenges = listOf(
                "Overdoing comfort food or cozy vibes",
                "Using shopping or eating to feel even better",
                "Giving too much in caretaking roles",
                "Putting family on a pedestal (they're still human)",
                "Spending too much on home stuff"
            ),
            howToNavigate = "Invest in your home and emotional life. Fix up your space. Heal family stuff. Be generous with care - to yourself AND others. Trust your gut right now - it's probably right. Build the emotional foundation you need for bigger things later.",
            longTermImpact = "The emotional security you build now will support you for years. Great time to start a family, buy a home, or heal emotional wounds that've been holding you back from feeling truly safe."
        )
    )
}