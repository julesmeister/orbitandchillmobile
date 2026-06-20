package com.julesmeister.orbitandchill.service

/**
 * Matrix of Destiny Interpretation Service
 * Provides fun, engaging interpretations for each of the 22 Major Arcana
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
            interpretation = """YOUR ESSENCE: You're the cosmic manifestor—turning dreams into reality with natural leadership and unstoppable confidence. Your superpower is taking ideas and making them HAPPEN, whether that's starting businesses, leading teams, or being the person everyone turns to for direction.

SHADOW SIDE: Using your power to control instead of empower. Impatience with those who can't keep up can make you dismissive or manipulative.

GROWTH PATH: With great power comes great responsibility. Channel your manifestation mojo for good, not for creating more chaos. Learn that true leadership lifts others, not just yourself.""",
            keywords = listOf("Leadership", "Manifestation", "Confidence", "Initiative", "Willpower")
        ),
        2 to ArcanaInterpretation(
            number = 2,
            name = "High Priestess",
            interpretation = """YOUR ESSENCE: You're a walking oracle who just KNOWS things without being able to explain how. Your intuition borders on psychic—you read between the lines, trust your gut like a religion, and have a calming presence that draws stressed people toward you.

SHADOW SIDE: Mistrusting your own knowing when logic contradicts it. Withdrawing into silence when communication is what's needed.

GROWTH PATH: Trust those hunches even when logic says otherwise. Your inner knowing is your compass—learn to speak its truths out loud, not just hold them within.""",
            keywords = listOf("Intuition", "Wisdom", "Patience", "Inner Knowledge", "Mystery")
        ),
        3 to ArcanaInterpretation(
            number = 3,
            name = "Empress",
            interpretation = """YOUR ESSENCE: You're the cosmic nurturer who turns everything into art. Creativity, abundance, and beauty flow through you naturally. Your superpower is making others feel cared for and creating environments where life blooms.

SHADOW SIDE: Over-giving until you're empty. Tying your worth to how much you nurture others, neglecting your own needs.

GROWTH PATH: You can't pour from an empty cup. Nurture yourself with the same devotion you give others. Your creativity thrives when you're replenished, not depleted.""",
            keywords = listOf("Creativity", "Abundance", "Nurturing", "Beauty", "Growth")
        ),
        4 to ArcanaInterpretation(
            number = 4,
            name = "Emperor",
            interpretation = """YOUR ESSENCE: You're the architect of reality—building empires, creating structure, and turning chaos into organized perfection. Your discipline and authority make others listen when you speak, and you finish what you start.

SHADOW SIDE: Rigidity that blocks spontaneity and joy. Using structure to control instead of support, becoming cold and authoritarian.

GROWTH PATH: Controlled chaos is okay. Not everything needs a project management plan. The best structures have room for flexibility and heart.""",
            keywords = listOf("Authority", "Structure", "Stability", "Discipline", "Leadership")
        ),
        5 to ArcanaInterpretation(
            number = 5,
            name = "Hierophant",
            interpretation = """YOUR ESSENCE: You're the wise teacher who makes complex concepts click for others. You honor tradition while knowing which rules to follow and which to question. Naturally a mentor, you connect others with deeper meaning.

SHADOW SIDE: Dogmatism and rigid adherence to tradition. Lecturing instead of teaching, prioritizing being right over being helpful.

GROWTH PATH: Tradition is great, but so is evolution. Teach with openness, not certainty. The best mentors learn from their students too.""",
            keywords = listOf("Tradition", "Wisdom", "Teaching", "Spiritual Guidance", "Mentorship")
        ),
        6 to ArcanaInterpretation(
            number = 6,
            name = "Lovers",
            interpretation = """YOUR ESSENCE: Love is your superpower—not just romance, but the ability to see beauty in everyone and make connections that feel cosmic. Your heart guides you through decisions, and you naturally create harmony wherever you go.

SHADOW SIDE: Indecision from seeing value in every path. Avoiding commitment because choosing one means losing another possibility.

GROWTH PATH: Sometimes you have to choose, even when all options seem dreamy. Your heart will guide you right—commitment isn't limitation, it's depth.""",
            keywords = listOf("Love", "Relationships", "Choices", "Harmony", "Connection")
        ),
        7 to ArcanaInterpretation(
            number = 7,
            name = "Chariot",
            interpretation = """YOUR ESSENCE: You're unstoppable momentum in human form. Determination, willpower, and the ability to overcome any obstacle define you. You harness opposing forces and make them work together toward victory.

SHADOW SIDE: Running over people in your path. Forcing your way forward without considering whether the destination serves you.

GROWTH PATH: Make sure you're heading in a direction that actually serves you, not just moving for the sake of movement. Victory without direction is just exhaustion.""",
            keywords = listOf("Determination", "Willpower", "Victory", "Direction", "Control")
        ),
        8 to ArcanaInterpretation(
            number = 8,
            name = "Strength",
            interpretation = """YOUR ESSENCE: Real strength isn't muscles—it's taming your inner beast with compassion. You face fears with courage while staying gentle with yourself and others. You influence through patience, not force.

SHADOW SIDE: Suppressing your power to stay "nice." Mistaking passivity for patience and avoiding necessary confrontation.

GROWTH PATH: Being soft and being strong aren't opposites. Your gentle strength changes the world one patient moment at a time—but don't confuse gentleness with silence.""",
            keywords = listOf("Courage", "Inner Power", "Compassion", "Patience", "Gentle Strength")
        ),
        9 to ArcanaInterpretation(
            number = 9,
            name = "Hermit",
            interpretation = """YOUR ESSENCE: You're the sage on the mountain—deeply introspective, selectively social, and wise beyond your years. Solitude fuels you like sunlight fuels plants, and you find answers within that others search for externally.

SHADOW SIDE: Isolation as avoidance. Using solitude to escape connection, staying on the mountain so long the world moves on without you.

GROWTH PATH: The world needs your wisdom. Come down from your mountain sometimes—share your light in measured doses. Solitude is fuel, not a destination.""",
            keywords = listOf("Introspection", "Solitude", "Wisdom", "Inner Guidance", "Soul Searching")
        ),
        10 to ArcanaInterpretation(
            number = 10,
            name = "Wheel of Fortune",
            interpretation = """YOUR ESSENCE: You understand life's cycles like a pro surfer reads waves. You sense change coming and ride it gracefully, turning potential disasters into opportunities. Luck follows you because you pay attention to the universe's patterns.

SHADOW SIDE: Fatalism—believing you're a victim of fate instead of a co-creator. Passively riding waves instead of steering your ship.

GROWTH PATH: You're not a victim of fate's whims—you're co-creating with destiny. Learn to steer between the cycles, not just ride them.""",
            keywords = listOf("Cycles", "Destiny", "Change", "Opportunity", "Good Fortune")
        ),
        11 to ArcanaInterpretation(
            number = 11,
            name = "Justice",
            interpretation = """YOUR ESSENCE: You're deeply allergic to unfairness with a built-in BS detector. Your moral compass is finely tuned, and people come to you for honest judgment because you tell it like it is, even when it's uncomfortable.

SHADOW SIDE: Coldness disguised as fairness. Using righteousness to distance yourself from compassion and human complexity.

GROWTH PATH: Sometimes mercy matters as much as justice. Not everything needs to be perfectly fair to be right—balance truth with kindness.""",
            keywords = listOf("Balance", "Fairness", "Truth", "Accountability", "Integrity")
        ),
        12 to ArcanaInterpretation(
            number = 12,
            name = "Hanged Man",
            interpretation = """YOUR ESSENCE: You see things upside down, backwards, and inside out—and somehow it all makes MORE sense that way. While others force solutions, you pause, surrender, and let the perfect insight arrive in its own time.

SHADOW SIDE: Passive resignation masquerading as enlightenment. Using patience as an excuse for inaction when movement is required.

GROWTH PATH: Surrender is powerful, but so is action. Know when to pause and when to move—wisdom is knowing the difference between waiting and stalling.""",
            keywords = listOf("Surrender", "New Perspective", "Letting Go", "Patience", "Reversal")
        ),
        13 to ArcanaInterpretation(
            number = 13,
            name = "Death",
            interpretation = """YOUR ESSENCE: You're the phoenix who understands that endings are just beginnings in disguise. Transformation is your native language—you release what no longer serves you and reinvent yourself with grace.

SHADOW SIDE: Destroying what still works. Addiction to reinvention at the cost of stability, burning bridges that could have been crossed.

GROWTH PATH: Grieve what's ending, even when you know something better is coming. Not everything needs to die—some things just need to evolve.""",
            keywords = listOf("Transformation", "Endings", "New Beginnings", "Release", "Rebirth")
        ),
        14 to ArcanaInterpretation(
            number = 14,
            name = "Temperance",
            interpretation = """YOUR ESSENCE: You're the cosmic mixologist, blending opposing forces into perfect harmony. Moderation is your superpower in an all-or-nothing world. You stay centered when everyone else loses their minds.

SHADOW SIDE: Avoiding extremes so thoroughly that you suppress passion. Using balance as an excuse to never take a stand.

GROWTH PATH: Sometimes a little healthy excess is exactly what the soul ordered. Balance doesn't mean gray—it means knowing when to be bold and when to hold.""",
            keywords = listOf("Balance", "Moderation", "Harmony", "Patience", "Purpose")
        ),
        15 to ArcanaInterpretation(
            number = 15,
            name = "Devil",
            interpretation = """YOUR ESSENCE: You're comfortable with the shadow side of life—desire, temptation, intensity, and the messy parts others avoid. Your magnetism draws people in, and you understand power dynamics instinctively.

SHADOW SIDE: Getting trapped by your own attachments. Mistaking intensity for intimacy and mistaking possession for love.

GROWTH PATH: The cage door is usually unlocked—you just have to choose freedom. Master your desires instead of being ruled by them. Shadow work is wisdom, not permission.""",
            keywords = listOf("Shadow Work", "Temptation", "Attachment", "Intensity", "Material World")
        ),
        16 to ArcanaInterpretation(
            number = 16,
            name = "Tower",
            interpretation = """YOUR ESSENCE: You're the cosmic demolition expert. When structures need to fall, you're the lightning strike. Sudden change doesn't break you—it reveals you. You survive chaos that would shatter others and emerge wiser.

SHADOW SIDE: Creating unnecessary crisis for the thrill of rebuilding. Burning down what's still salvageable because you only know how to start over.

GROWTH PATH: Sometimes a small renovation works better than total demolition. Evolution doesn't always require revolution—let some things stand and improve them.""",
            keywords = listOf("Sudden Change", "Upheaval", "Revelation", "Awakening", "Liberation")
        ),
        17 to ArcanaInterpretation(
            number = 17,
            name = "Star",
            interpretation = """YOUR ESSENCE: You're stardust with a hope-dealer license. You find light in the darkest situations and inspire others to keep believing. Your optimism is earned through surviving dark nights and choosing to shine anyway.

SHADOW SIDE: Spiritual bypassing—using hope to avoid processing pain. Toxic positivity that dismisses real hurt.

GROWTH PATH: You can't pour from an empty cup. Take time to soak in the starlight yourself. Hope isn't about ignoring pain—it's about trusting you can survive it.""",
            keywords = listOf("Hope", "Inspiration", "Healing", "Renewal", "Divine Guidance")
        ),
        18 to ArcanaInterpretation(
            number = 18,
            name = "Moon",
            interpretation = """YOUR ESSENCE: Dreams, intuition, and the subconscious are your playground. You feel everything deeply, picking up on vibes others miss entirely. Your imagination is wild, your dreams are vivid, and your intuition is borderline psychic.

SHADOW SIDE: Getting lost in fear and illusion. Seeing problems that don't exist, letting anxiety spiral, confusing intuition with paranoia.

GROWTH PATH: Learn to distinguish between fear and actual danger, between intuition and imagination. Ground your insights in reality before acting on them.""",
            keywords = listOf("Illusion", "Intuition", "Subconscious", "Dreams", "Mystery")
        ),
        19 to ArcanaInterpretation(
            number = 19,
            name = "Sun",
            interpretation = """YOUR ESSENCE: You're pure sunshine—confidence, vitality, and joy radiate from you naturally. Success follows you because your positivity attracts opportunity. You make others feel more alive just by being around.

SHADOW SIDE: Basing self-worth on external validation. Toxic positivity—refusing to acknowledge pain or failure.

GROWTH PATH: Even the sun sets sometimes. It's okay to have cloudy days—you don't have to shine 24/7. Rest doesn't diminish your light; it replenishes it.""",
            keywords = listOf("Success", "Vitality", "Joy", "Confidence", "Radiance")
        ),
        20 to ArcanaInterpretation(
            number = 20,
            name = "Judgment",
            interpretation = """YOUR ESSENCE: You're experiencing a profound awakening where past, present, and future click into place like a spiritual puzzle. You see yourself with fresh eyes and feel called to rise into a new version of who you are.

SHADOW SIDE: Judging others who haven't awakened yet. Impatience with people still in their process, forgetting how long your journey took.

GROWTH PATH: True judgment isn't condemnation—it's honest evaluation and conscious choice. Call yourself up without putting anyone down. Awakening is a lifelong process.""",
            keywords = listOf("Rebirth", "Awakening", "Renewal", "Higher Calling", "Evaluation")
        ),
        21 to ArcanaInterpretation(
            number = 21,
            name = "World",
            interpretation = """YOUR ESSENCE: You've completed a major life chapter—achievement, fulfillment, and integration are your energy. You understand your place in the cosmic dance and have that satisfying feeling of everything coming together.

SHADOW SIDE: Resting on laurels and stopping growth. Thinking you've "arrived" and closing yourself to further evolution.

GROWTH PATH: Every ending is a new beginning. Enjoy the victory lap, then ask: what's next? Completion isn't the destination—it's the launch pad.""",
            keywords = listOf("Completion", "Achievement", "Fulfillment", "Unity", "Wholeness")
        ),
        22 to ArcanaInterpretation(
            number = 22,
            name = "Fool",
            interpretation = """YOUR ESSENCE: You're the wild card—eternal beginner, fearless explorer, and truster of the universe. Every day is a new adventure, every mistake is a lesson, and your childlike wonder makes you more alive than most.

SHADOW SIDE: Recklessness disguised as spontaneity. Avoiding responsibility by staying the "beginner" forever and never committing to mastery.

GROWTH PATH: Balance spontaneity with enough wisdom to avoid the same cliff twice. Freedom WITH structure is true liberation—keep the wonder, add the wisdom.""",
            keywords = listOf("New Beginnings", "Spontaneity", "Innocence", "Adventure", "Trust")
        )
    )

    fun getInterpretation(arcanaNumber: Int): ArcanaInterpretation? {
        return interpretations[arcanaNumber]
    }

    fun getAllInterpretations(): List<ArcanaInterpretation> {
        return interpretations.values.toList().sortedBy { it.number }
    }

    fun getInterpretationByName(name: String): ArcanaInterpretation? {
        return interpretations.values.find { it.name.equals(name, ignoreCase = true) }
    }
}
