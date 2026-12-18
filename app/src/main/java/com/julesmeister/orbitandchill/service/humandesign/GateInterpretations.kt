package com.julesmeister.orbitandchill.service.humandesign

/**
 * Plain-language meaning of each of the 64 Human Design gates.
 * [GateInfo.theme] is a one-line description; [GateInfo.advice] describes how the
 * gate tends to show up in everyday life (descriptive, not instructions).
 */
object GateInterpretations {

    data class GateInfo(val name: String, val theme: String, val advice: String)

    fun getGateInfo(gate: Int): GateInfo = GATES[gate] ?: GateInfo(
        "Gate $gate",
        "One of the 64 traits in Human Design.",
        "It's one of the themes that tends to come up in your life."
    )

    private val GATES = mapOf(
        1 to GateInfo("Self-Expression", "A strong need to express yourself in your own way.", "You tend to do things differently from others, and people notice your personal style."),
        2 to GateInfo("Direction", "An inner sense of where your life should go.", "You often end up in the right place without a detailed plan, as if something is steering you."),
        3 to GateInfo("New Beginnings", "Energy for starting new things, even when they're messy.", "The start of anything new can feel chaotic for you before it finds its order."),
        4 to GateInfo("Answers", "A mind that's always coming up with explanations.", "You often have a theory or answer ready, sometimes before anyone has asked the question."),
        5 to GateInfo("Routine", "A strong need for regular habits and timing.", "You feel steadier with consistent daily routines, and off-balance when they're disrupted."),
        6 to GateInfo("Boundaries", "Emotional walls that open and close with your feelings.", "You let people close at some times and keep them at a distance at others, depending on how you feel."),
        7 to GateInfo("Leadership", "A knack for guiding the direction of a group.", "People often look to you to point the way, especially in groups."),
        8 to GateInfo("Contribution", "Wanting to add something unique to the world.", "You're drawn to contributing in a way that's distinctly yours, and others can find it inspiring."),
        9 to GateInfo("Focus", "The ability to concentrate on details.", "You can work on small, detailed tasks for a long time without losing interest."),
        10 to GateInfo("Being Yourself", "Behaving in a way that's true to who you are.", "You feel best when you can act naturally, and awkward when you're trying to be someone else."),
        11 to GateInfo("Ideas", "A constant stream of ideas and possibilities.", "Your head is often full of ideas, more than you could ever act on yourself."),
        12 to GateInfo("Careful Expression", "A voice that's powerful when you're in the right mood.", "Some days you have plenty to say and it lands well; other days you'd rather stay quiet."),
        13 to GateInfo("The Listener", "A talent for hearing and remembering people's stories.", "People tend to open up to you and tell you things they don't tell others."),
        14 to GateInfo("Resources", "Energy for building wealth and following your passions.", "When you're doing work you care about, money and resources tend to follow."),
        15 to GateInfo("Extremes", "A flow of energy that swings between extremes.", "Your habits and moods can vary a lot, and you get along with very different kinds of people."),
        16 to GateInfo("Skills", "Enthusiasm for practicing and mastering skills.", "You can get really good at things by repeating them, especially when they excite you."),
        17 to GateInfo("Opinions", "Forming clear, logical opinions.", "You often have a well-thought-out opinion and can explain why you hold it."),
        18 to GateInfo("Improvement", "An eye for what could be better.", "You notice flaws and things that could be fixed, in work, systems and sometimes people."),
        19 to GateInfo("Needs", "Sensitivity to what people need.", "You often notice what someone needs, like food, comfort or attention, before they say it."),
        20 to GateInfo("The Present", "Being fully in the moment.", "You tend to act and speak in the moment rather than planning far ahead."),
        21 to GateInfo("Control", "Wanting control over your own work and resources.", "You prefer to be in charge of your own space, money and way of doing things."),
        22 to GateInfo("Grace", "Social warmth that depends on your mood.", "When you're in a good mood you're charming and open; when you're not, you'd rather be left alone."),
        23 to GateInfo("Explaining", "Turning unusual insights into words.", "You have original ideas that can sound strange until people get used to them."),
        24 to GateInfo("Rethinking", "A mind that keeps going back over ideas.", "You often replay thoughts until they finally make sense."),
        25 to GateInfo("Innocence", "An open, accepting heart.", "You tend to approach life and people with openness and without judgment."),
        26 to GateInfo("Persuasion", "A talent for selling and convincing.", "You know how to present things so people want them."),
        27 to GateInfo("Caring", "The urge to look after others.", "You're often the one making sure others are fed, safe and looked after."),
        28 to GateInfo("Purpose", "A need for life to feel meaningful.", "You can feel lost when life lacks purpose, and fearless when it has one."),
        29 to GateInfo("Commitment", "Throwing yourself fully into what you agree to.", "Once you say yes to something, you tend to go all in."),
        30 to GateInfo("Desire", "Strong feelings and longing for experiences.", "You feel things intensely and often dream about what you want to experience next."),
        31 to GateInfo("Influence", "Leadership that others choose to follow.", "People tend to listen to you and follow your lead."),
        32 to GateInfo("Lasting Value", "Sensing what will last and what won't.", "You often have a good instinct for which ideas, jobs or deals will hold up over time."),
        33 to GateInfo("Reflection", "Needing time alone to reflect and share lessons.", "You need to step back from people to process your experiences, then you share what you learned."),
        34 to GateInfo("Strength", "A big supply of physical energy.", "You have plenty of energy for the things you genuinely want to do."),
        35 to GateInfo("Variety", "Hunger for new experiences.", "You get bored easily and are often looking for the next new experience."),
        36 to GateInfo("Emotional Growth", "Learning through emotional ups and downs.", "You often find yourself in new, intense situations that teach you a lot about feelings."),
        37 to GateInfo("Friendship", "Warmth, loyalty and a sense of family.", "You care about belonging and fair give-and-take in your relationships."),
        38 to GateInfo("The Fighter", "Stubborn determination about what matters to you.", "You keep going when things get hard, especially for something you believe in."),
        39 to GateInfo("Provocation", "Stirring people up and bringing out their feelings.", "You can provoke strong reactions in others, sometimes without trying."),
        40 to GateInfo("Alone Time", "Needing solitude to recharge after helping others.", "You work hard for others, then need time on your own to recover."),
        41 to GateInfo("Imagination", "Daydreaming about new experiences.", "You often imagine and fantasize about what could be."),
        42 to GateInfo("Finishing", "Seeing things through to the end.", "You feel satisfied when you complete things, and restless when they're left half-done."),
        43 to GateInfo("Insight", "Sudden flashes of understanding.", "Answers sometimes come to you out of nowhere, and they can be hard to explain to others."),
        44 to GateInfo("Instinct for People", "Sensing patterns in people from past experience.", "You often get a quick read on whether someone will work out, based on gut memory."),
        45 to GateInfo("Gathering", "Bringing people and resources together.", "You're often the one organizing people, money or supplies for a group."),
        46 to GateInfo("Good Timing", "Being in the right place at the right time.", "Lucky breaks often happen to you when you follow what feels physically right."),
        47 to GateInfo("Realization", "Confusion that turns into sudden understanding.", "Things can feel muddled for a while, then suddenly click into place."),
        48 to GateInfo("Depth", "Deep knowledge, often paired with self-doubt.", "You may feel you don't know enough, even when you know a lot."),
        49 to GateInfo("Change in Relationships", "Sensing when relationships or rules need to change.", "You notice when an arrangement isn't working and push for things to be different."),
        50 to GateInfo("Values", "A strong sense of right and wrong.", "You care about fairness and responsibility, and often look after the group's well-being."),
        51 to GateInfo("Shock", "Courage and a competitive streak.", "Surprises and setbacks tend to wake you up rather than knock you down."),
        52 to GateInfo("Stillness", "The ability to stay calm and focused.", "You can sit still and concentrate while others get restless."),
        53 to GateInfo("Starting", "Pressure to start new things.", "You often feel an urge to begin something new."),
        54 to GateInfo("Ambition", "The drive to rise and improve your situation.", "You're motivated to move up in life and work hard to get there."),
        55 to GateInfo("Moods", "Strong moods that fuel creativity.", "Your moods can swing a lot, and they often feed your creative work."),
        56 to GateInfo("Storytelling", "Bringing ideas to life through stories.", "You love telling stories and people enjoy listening to them."),
        57 to GateInfo("Intuition", "Quiet, in-the-moment instincts.", "You often get a gentle hunch about people or situations that turns out to be right."),
        58 to GateInfo("Zest for Life", "Joyful energy for making things better.", "You enjoy improving things, and your enthusiasm is catching."),
        59 to GateInfo("Intimacy", "Breaking down the walls between people.", "You tend to form close bonds quickly."),
        60 to GateInfo("Limits", "Working creatively within limits.", "Restrictions can frustrate you at first and then spark your best ideas."),
        61 to GateInfo("Mystery", "Wanting to understand life's big questions.", "You're drawn to deep questions that don't have easy answers."),
        62 to GateInfo("Details", "Putting precise details into words.", "You're good at explaining things clearly and accurately."),
        63 to GateInfo("Doubt", "Questioning whether things are true.", "You naturally question things and want proof before you believe them."),
        64 to GateInfo("Making Sense", "Trying to make sense of the past.", "Your mind often replays memories, looking for what they mean.")
    )
}
