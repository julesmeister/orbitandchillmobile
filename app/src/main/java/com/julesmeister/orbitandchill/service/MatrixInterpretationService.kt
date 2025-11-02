package com.julesmeister.orbitandchill.service

/**
 * Matrix of Destiny Interpretation Service
 * Provides fun, engaging 1-paragraph interpretations for each of the 22 Major Arcana
 * Based on the Russian Matrix of Destiny system by Natalia Ladini (2006)
 */
object MatrixInterpretationService {

    data class ArcanaInterpretation(
        val number: Int,
        val name: String,
        val interpretation: String,
        val keywords: List<String>
    )

    private val interpretations = mapOf(
        1 to ArcanaInterpretation(
            number = 1,
            name = "Magician",
            interpretation = "You're the cosmic manifestor, baby! This energy gives you the power to turn dreams into reality with just a snap of your fingers (okay, maybe a little more work than that, but you get the vibe). You've got natural leadership flowing through your veins and the confidence to walk into any room like you own it. Your superpower? Taking ideas and making them HAPPEN. Whether it's starting businesses, leading teams, or just being that person everyone turns to for direction, you've got the magic touch. Just remember: with great power comes great responsibility—use your manifestation mojo for good, not for creating more chaos in an already chaotic world!",
            keywords = listOf("Leadership", "Manifestation", "Confidence", "Initiative", "Willpower")
        ),
        2 to ArcanaInterpretation(
            number = 2,
            name = "High Priestess",
            interpretation = "Welcome to the realm of mystic wisdom and intuitive downloads! You're basically a walking, talking oracle who just KNOWS things without being able to explain how. People probably ask you \"how did you know that?\" about seventeen times a day, and your answer is always a mysterious shrug. This energy makes you the friend everyone comes to for advice, the one who can read between the lines of any situation, and the person who trusts their gut feelings like a religion. Your patience is legendary (seriously, you could teach meditation to hyperactive squirrels), and you've got this otherworldly calm that makes stressed-out people gravitate toward you like moths to a zen flame. The trick? Learning to trust those hunches even when logic says otherwise!",
            keywords = listOf("Intuition", "Wisdom", "Patience", "Inner Knowledge", "Mystery")
        ),
        3 to ArcanaInterpretation(
            number = 3,
            name = "Empress",
            interpretation = "You're the cosmic nurturer with style! This energy makes you a creative powerhouse who can turn anything into art, whether it's a gourmet meal, a beautifully decorated space, or a thriving garden (even if it's just succulents on your windowsill—we see you!). You've got this natural abundance mindset that attracts beautiful things and wonderful people into your orbit. Your superpower is making others feel cared for and creating environments where creativity blooms like wildflowers in spring. You're the friend who always has snacks, remembers birthdays, and somehow makes everything look effortlessly gorgeous. Just watch out for over-giving—you can't pour from an empty cup, gorgeous!",
            keywords = listOf("Creativity", "Abundance", "Nurturing", "Beauty", "Growth")
        ),
        4 to ArcanaInterpretation(
            number = 4,
            name = "Emperor",
            interpretation = "Hello, architect of reality! You're the one who builds empires (or at least really solid five-year plans). This energy gives you a superhuman ability to create structure, maintain discipline, and turn chaos into organized perfection. You're the friend with the color-coded calendar, the detailed budget spreadsheet, and the ability to stick to a workout routine for more than three days. People look to you for stability, solid advice, and that rare ability to actually finish what you start. You've got natural authority that makes others listen when you speak, and you can spot inefficiency from a mile away. The challenge? Learning that sometimes controlled chaos is okay, and not everything needs a project management plan!",
            keywords = listOf("Authority", "Structure", "Stability", "Discipline", "Leadership")
        ),
        5 to ArcanaInterpretation(
            number = 5,
            name = "Hierophant",
            interpretation = "You're the wise teacher and keeper of traditions! This energy makes you that person who actually reads the instruction manual, respects cultural customs, and knows why we do things the way we do them. You've got a gift for teaching that makes complex concepts click for others, and you naturally become a mentor figure (even if you're the youngest in the room). You understand that some traditions exist for good reasons, and you've got the wisdom to know which rules to follow and which to question. Whether you're formally teaching yoga, informally mentoring coworkers, or just being the voice of reason in your friend group, you help others connect with deeper meaning and timeless wisdom. Just remember: tradition is great, but so is evolution!",
            keywords = listOf("Tradition", "Wisdom", "Teaching", "Spiritual Guidance", "Mentorship")
        ),
        6 to ArcanaInterpretation(
            number = 6,
            name = "Lovers",
            interpretation = "Love is your superpower, and we're not just talking about romance! This energy gives you the ability to see the beauty in everyone and everything, making connections that feel absolutely cosmic. You're all about harmony, whether that's in relationships, aesthetics, or finding the perfect wine pairing for dinner. Your decision-making process might take a while because you genuinely see the value in multiple paths, and choosing just one feels like leaving potential happiness on the table. You've got this magnetic quality that draws people to you, and you're probably the friend everyone wants to set up on dates. The lesson here? Sometimes you have to choose, even when all options seem equally dreamy, and that's okay—your heart will guide you right!",
            keywords = listOf("Love", "Relationships", "Choices", "Harmony", "Connection")
        ),
        7 to ArcanaInterpretation(
            number = 7,
            name = "Chariot",
            interpretation = "Buckle up, because you're going places—FAST! This energy gives you unstoppable momentum and the ability to overcome obstacles like a cosmic bulldozer (but, you know, a graceful one). You've got determination that would make a mountain goat jealous and the willpower to stick to your path even when everyone says you're crazy. Your secret? You've learned to harness opposing forces and make them work together—like steering a chariot pulled by two very different horses. You're the person who sets a goal and actually CRUSHES it, leaving everyone wondering how you made it look so easy. The challenge is making sure you're heading in a direction that actually serves you, not just moving for the sake of movement!",
            keywords = listOf("Determination", "Willpower", "Victory", "Direction", "Control")
        ),
        8 to ArcanaInterpretation(
            number = 8,
            name = "Strength",
            interpretation = "Plot twist: real strength isn't about muscles, it's about taming your inner beast with compassion! This energy gives you the superpower of courage combined with kindness—you can face your fears while still being gentle with yourself and others. You've got this incredible ability to influence situations through patience and understanding rather than force, like a lion whisperer but for human emotions. When life gets tough (and honey, it does), you don't crumble—you dig deep, find your inner roar, and handle it with grace. You're the friend who stays calm in a crisis, the one who can defuse tense situations with empathy, and the person who proves that being soft and being strong aren't opposites. Remember: your gentle strength is changing the world one patient moment at a time!",
            keywords = listOf("Courage", "Inner Power", "Compassion", "Patience", "Gentle Strength")
        ),
        9 to ArcanaInterpretation(
            number = 9,
            name = "Hermit",
            interpretation = "Welcome to the enlightened introvert's paradise! This energy makes you the sage on the mountain who's not antisocial—you're selectively social. You need that alone time like plants need sunlight, and you're totally okay with missing the party because you're busy having deep conversations with yourself or your favorite books. Your superpower is the ability to look within and find answers that others search for externally. You've got wisdom that comes from introspection, and when you do share your insights (in carefully measured doses), people stop and listen. You're that friend who disappears for weeks and comes back with life-changing revelations. The challenge? Remembering that sometimes you need to come down from your mountain and share your light with the world—they need your wisdom, even if you'd rather stay home in your comfy pants!",
            keywords = listOf("Introspection", "Solitude", "Wisdom", "Inner Guidance", "Soul Searching")
        ),
        10 to ArcanaInterpretation(
            number = 10,
            name = "Wheel of Fortune",
            interpretation = "Life's a cosmic roulette wheel, and you've got VIP access to understanding its cycles! This energy gives you an almost supernatural ability to sense when change is coming and ride those waves like a pro surfer. You understand that what goes up must come down (and vice versa), so you don't get too attached to either the highs or the lows. Luck seems to follow you around, but it's not random—you've got this knack for being in the right place at the right time because you're paying attention to the universe's patterns. You're adaptable as heck, turning potential disasters into opportunities and making lemonade out of life's lemons. Just remember: you're not a victim of fate's whims—you're co-creating with destiny!",
            keywords = listOf("Cycles", "Destiny", "Change", "Opportunity", "Good Fortune")
        ),
        11 to ArcanaInterpretation(
            number = 11,
            name = "Justice",
            interpretation = "You're the cosmic scales in human form, baby! This energy makes you deeply allergic to unfairness and gives you an almost psychic ability to see through BS. You've got this built-in truth detector that makes lying to you basically impossible, and your moral compass is so finely tuned it could navigate ships through fog. People come to you when they need fair judgment or honest advice because you'll tell it like it is, even when the truth isn't pretty. You believe in karma not as a concept but as a lived reality, and you understand that every action has consequences. Your superpower? Making balanced decisions even when emotions run high. The challenge is learning that sometimes mercy matters as much as justice, and not everything needs to be perfectly fair to be right!",
            keywords = listOf("Balance", "Fairness", "Truth", "Accountability", "Integrity")
        ),
        12 to ArcanaInterpretation(
            number = 12,
            name = "Hanged Man",
            interpretation = "You're the master of the plot twist perspective! This energy gives you the unique ability to see situations upside down, backwards, and inside out—and somehow it all makes MORE sense that way. While everyone else is running in circles trying to force solutions, you're chilling in suspension, waiting for the perfect moment and the perfect insight. You've learned that sometimes the best action is non-action, and that surrendering control can actually give you more power (paradox much?). People might think you're weird for approaching problems backwards or taking breaks when they'd push harder, but you know that letting go and shifting perspective often reveals the answers that forcing never could. Just make sure you're not using your ability to see things differently as an excuse to avoid making necessary moves!",
            keywords = listOf("Surrender", "New Perspective", "Letting Go", "Patience", "Reversal")
        ),
        13 to ArcanaInterpretation(
            number = 13,
            name = "Death",
            interpretation = "Don't freak out—this isn't about actual death! You're the phoenix rising from the ashes, the cosmic transformer who understands that endings are just beginnings in disguise. This energy gives you the ability to release what no longer serves you with the grace of someone cleaning out their closet after a spiritual awakening. You're not afraid of change; you're the one actively burning down your own towers when they stop serving your growth. While others cling to the familiar, you're out here reinventing yourself every few years like a butterfly with a penchant for dramatic metamorphosis. Your superpower is helping others through transitions because you know that death of the old self is necessary for rebirth. The lesson? Sometimes you need to grieve what's ending, even when you know something better is coming!",
            keywords = listOf("Transformation", "Endings", "New Beginnings", "Release", "Rebirth")
        ),
        14 to ArcanaInterpretation(
            number = 14,
            name = "Temperance",
            interpretation = "You're the cosmic mixologist, blending opposing forces into perfect harmony! This energy gives you the gift of moderation (yes, that's actually a superpower in our all-or-nothing world). You understand that life isn't about extremes—it's about finding that sweet spot where everything flows together beautifully. You're the friend who can mediate between fighting friends, create work-life balance without making it look impossible, and somehow make healthy living look appealing instead of restrictive. Your ability to stay centered when everyone else is losing their minds is basically a superpower, and you've got this natural sense of timing that helps you know when to push and when to chill. The challenge? Making sure you're not suppressing your passions in the name of balance—sometimes a little healthy excess is exactly what the soul ordered!",
            keywords = listOf("Balance", "Moderation", "Harmony", "Patience", "Purpose")
        ),
        15 to ArcanaInterpretation(
            number = 15,
            name = "Devil",
            interpretation = "Hello, shadow worker! This energy isn't about being evil—it's about acknowledging your wild side, your addictions, your attachments, and those delicious temptations that make you feel so alive (even when they're kind of terrible for you). You've got intense magnetism and probably a closet full of secrets that make you infinitely more interesting at parties. This energy gives you the power to dive deep into taboo topics, understand human desires without judgment, and work with the shadow aspects of life that others find too uncomfortable. You're comfortable with intensity, passion, and the messier parts of human nature. Your lesson is recognizing when you're trapped by your own chains and understanding that the cage door is usually unlocked—you just have to choose freedom!",
            keywords = listOf("Shadow Work", "Temptation", "Attachment", "Intensity", "Material World")
        ),
        16 to ArcanaInterpretation(
            number = 16,
            name = "Tower",
            interpretation = "You're the cosmic demolition expert, bringing down structures that need to FALL! This energy means your life probably looks like a highlight reel of plot twists, sudden changes, and foundations crumbling at the worst possible (or best possible?) times. While others build slowly and carefully, you're learning that sometimes the universe needs to hit the reset button HARD. You've got this almost supernatural ability to survive chaos that would break others, emerging from the rubble with new wisdom and a better blueprint. You're not afraid of upheaval because you've learned that those lightning-bolt moments of destruction are actually clearing the way for something more authentic. The gift? You help others rebuild after their towers fall too, showing them that sudden change isn't the end—it's liberation in disguise!",
            keywords = listOf("Sudden Change", "Upheaval", "Revelation", "Awakening", "Liberation")
        ),
        17 to ArcanaInterpretation(
            number = 17,
            name = "Star",
            interpretation = "You're literally stardust with a hope-dealer license! This energy makes you the person who can find light in the darkest situations and inspire others to keep believing when everything looks hopeless. You've got this cosmic optimism that isn't naive—it's earned through surviving your own dark nights and choosing to shine anyway. Your superpower is healing, whether that's through your presence, your words, or your ability to help others reconnect with their dreams. You're guided by a vision of how things COULD be, and that faith in the future pulls miracles into your reality. People are drawn to your light like moths to a very gentle, nurturing flame. Just remember: you can't pour from an empty cup, so make sure you're taking time to soak in the starlight yourself!",
            keywords = listOf("Hope", "Inspiration", "Healing", "Renewal", "Divine Guidance")
        ),
        18 to ArcanaInterpretation(
            number = 18,
            name = "Moon",
            interpretation = "Welcome to the realm of dreams, illusions, and things that go bump in your psyche! This energy gives you heightened intuition that borders on psychic abilities, but it also means you're navigating a world where reality and illusion love to play tricks on you. You feel EVERYTHING deeply, picking up on vibes, emotions, and undercurrents that others completely miss. Your dreams are vivid, your imagination is wild, and your subconscious is basically a surrealist art installation. This makes you incredibly creative and intuitive, but it can also make you prone to anxiety, confusion, and seeing problems that may or may not actually exist. Your superpower is working with the hidden realms of emotion and intuition; your challenge is learning to distinguish between fear and actual danger, between intuition and imagination!",
            keywords = listOf("Illusion", "Intuition", "Subconscious", "Dreams", "Mystery")
        ),
        19 to ArcanaInterpretation(
            number = 19,
            name = "Sun",
            interpretation = "You're pure sunshine in human form, and yes, we're jealous! This energy gives you natural confidence, vitality, and the ability to light up any room just by walking into it. Success follows you around like a loyal puppy, not because you're lucky, but because you radiate such genuine joy and positivity that opportunities gravitate toward you. You've got this childlike enthusiasm for life that's infectious, making others feel more alive just by being around you. Your optimism isn't toxic positivity—it's grounded in a deep trust that things will work out because YOU make them work out. You're the friend everyone wants at their party, the person who can lift others out of bad moods, and the walking reminder that life is meant to be enjoyed. Just remember: it's okay to have cloudy days too—you don't have to shine 24/7!",
            keywords = listOf("Success", "Vitality", "Joy", "Confidence", "Radiance")
        ),
        20 to ArcanaInterpretation(
            number = 20,
            name = "Judgment",
            interpretation = "You're experiencing a cosmic wake-up call that's louder than any alarm clock! This energy brings moments of profound realization where suddenly everything makes sense—past experiences, current situations, and future possibilities all click into place like a spiritual puzzle. You're learning to see yourself and your life with fresh eyes, releasing old judgments (both from yourself and others) and stepping into a new version of who you're meant to be. This is your rebirth energy, where you get to reinvent yourself based on everything you've learned. You've got the ability to help others through their own awakening processes because you understand that true judgment isn't about condemnation—it's about honest evaluation and conscious choice. The call to rise up is here; the only question is: are you ready to answer it?",
            keywords = listOf("Rebirth", "Awakening", "Renewal", "Higher Calling", "Evaluation")
        ),
        21 to ArcanaInterpretation(
            number = 21,
            name = "World",
            interpretation = "Congratulations, you've unlocked the cosmic achievement badge for completing a major life chapter! This energy represents fulfillment, completion, and that satisfying feeling when everything finally comes together perfectly. You've integrated all your experiences, learned your lessons, and you're standing at a point of true accomplishment—not the hustle-culture kind, but the deep soul-satisfaction kind. You understand your place in the larger cosmic dance, feeling connected to something bigger while still being uniquely yourself. This makes you naturally good at seeing the big picture, understanding different cultures and perspectives, and bringing unity to divided groups. You're the world traveler, the accomplished achiever, the integrated soul who's done the work. Just remember: every ending is a new beginning, so enjoy this victory lap before the next adventure calls!",
            keywords = listOf("Completion", "Achievement", "Fulfillment", "Unity", "Wholeness")
        ),
        22 to ArcanaInterpretation(
            number = 22,
            name = "Fool",
            interpretation = "You're the wild card, the cosmic beginner, the eternal optimist who jumps off cliffs with a smile! This energy gives you the gift of seeing every day as a new adventure, every mistake as a learning opportunity, and every ending as a chance to start fresh. You've got childlike wonder that adults have forgotten how to access, and your willingness to be a beginner makes you fearless in ways that terrify more serious folks. People might call you naive, but you're not—you're just choosing trust over cynicism, possibility over limitation, and joy over fear. Your superpower is beginning new journeys with enthusiasm, taking risks that lead to magic, and inspiring others to lighten up and take chances. The trick? Balancing your spontaneity with just enough wisdom to avoid the same cliff twice (unless it's really fun, then maybe yes)!",
            keywords = listOf("New Beginnings", "Spontaneity", "Innocence", "Adventure", "Trust")
        )
    )

    /**
     * Get interpretation for a specific arcana number
     */
    fun getInterpretation(arcanaNumber: Int): ArcanaInterpretation? {
        return interpretations[arcanaNumber]
    }

    /**
     * Get all interpretations
     */
    fun getAllInterpretations(): List<ArcanaInterpretation> {
        return interpretations.values.toList().sortedBy { it.number }
    }

    /**
     * Get interpretation by name
     */
    fun getInterpretationByName(name: String): ArcanaInterpretation? {
        return interpretations.values.find { it.name.equals(name, ignoreCase = true) }
    }
}
