package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.getPhaseEmoji

/**
 * Moon Phase Interpretation for Birth Charts
 * Determines the natal moon phase from Sun-Moon elongation and provides
 * personality interpretations based on the lunar phase at birth.
 */
object MoonPhaseInterpretationService {

    data class MoonPhaseInterpretation(
        val phaseName: String,
        val emoji: String,
        val title: String,
        val overview: String,
        val personality: String,
        val strengths: List<String>,
        val challenges: List<String>,
        val lifeTheme: String,
        val soulPurpose: String
    )

    /**
     * Calculate birth moon phase from Sun and Moon ecliptic longitudes.
     * Returns the phase name and emoji without needing timezone conversion.
     */
    fun getBirthPhaseFromLongitudes(sunLongitude: Double, moonLongitude: Double): Pair<String, String> {
        var elongation = moonLongitude - sunLongitude
        if (elongation < 0) elongation += 360.0
        if (elongation >= 360) elongation -= 360.0

        val phaseName = when {
            elongation < 11.25 || elongation >= 348.75 -> "New Moon"
            elongation < 67.5 -> "Waxing Crescent"
            elongation < 112.5 -> "First Quarter"
            elongation < 157.5 -> "Waxing Gibbous"
            elongation < 191.25 -> "Full Moon"
            elongation < 247.5 -> "Waning Gibbous"
            elongation < 292.5 -> "Last Quarter"
            else -> "Waning Crescent"
        }

        return Pair(phaseName, getPhaseEmoji(phaseName))
    }

    /**
     * Get the full interpretation for a birth moon phase
     */
    fun getInterpretation(phaseName: String): MoonPhaseInterpretation? {
        return interpretations[phaseName.lowercase()]
    }

    private val interpretations = mapOf(
        "new moon" to MoonPhaseInterpretation(
            phaseName = "New Moon",
            emoji = getPhaseEmoji("New Moon"),
            title = "The Seed Soul",
            overview = "Born under a New Moon, you came into this world at the very beginning of the lunar cycle — when the Moon and Sun occupy the same region of the sky. This is the phase of pure potential, fresh starts, and instinctive action. You carry the energy of a new beginning in everything you do.",
            personality = "You are a natural initiator who thrives on starting new projects, relationships, and adventures. There's an almost childlike quality to your enthusiasm — you leap before you look, driven by gut instinct rather than careful analysis. You experience life subjectively and personally, often struggling to see situations from others' perspectives until you've matured. Your emotional and rational natures are fused together, making you intensely focused but sometimes blind to your own patterns.",
            strengths = listOf(
                "Powerful instincts and gut feelings",
                "Natural ability to start fresh and begin again",
                "Spontaneous, enthusiastic, and action-oriented",
                "Lives fully in the present moment",
                "Strong sense of personal identity and purpose"
            ),
            challenges = listOf(
                "Can be impulsive and act without thinking things through",
                "Difficulty seeing other perspectives objectively",
                "May repeat the same patterns without self-awareness",
                "Tendency to project feelings onto situations",
                "Can struggle with follow-through after the initial spark fades"
            ),
            lifeTheme = "Your life is about planting seeds. You are here to initiate, to begin new cycles, and to trust your instincts even when the path ahead is unclear. Each new venture teaches you something essential about yourself.",
            soulPurpose = "To courageously begin new cycles and trust the process of emergence. You are learning that every ending creates space for a powerful new beginning."
        ),

        "waxing crescent" to MoonPhaseInterpretation(
            phaseName = "Waxing Crescent",
            emoji = getPhaseEmoji("Waxing Crescent"),
            title = "The Pioneer Soul",
            overview = "Born under the Waxing Crescent Moon, you arrived during the phase of emergence and determination. The first sliver of moonlight has appeared, symbolizing your innate drive to push forward against resistance. You carry the energy of someone who must break free from the past to establish something new.",
            personality = "You possess a deep, almost primal determination to move forward and assert your individuality. There's an underlying tension in your nature — part of you clings to familiar patterns while another part urgently pushes toward growth. This internal tug-of-war gives you remarkable resilience and fighting spirit. You often feel like you're swimming against the current, but this is precisely what builds your extraordinary strength of character.",
            strengths = listOf(
                "Incredible determination and willpower",
                "Resilient in the face of obstacles and setbacks",
                "Pioneer spirit — willing to forge new paths",
                "Strong sense of personal conviction",
                "Ability to break free from limiting patterns"
            ),
            challenges = listOf(
                "Inner tension between old patterns and new growth",
                "Can feel like life is always an uphill struggle",
                "May become stubborn or fixated on proving themselves",
                "Tendency to feel misunderstood or like an outsider",
                "Can exhaust themselves pushing against resistance"
            ),
            lifeTheme = "Your life is about emerging from the shell and finding the courage to be yourself. Every challenge you face is building the foundation for something meaningful and lasting.",
            soulPurpose = "To break free from inherited or past-life patterns and establish your unique identity. You are learning that struggle itself is the teacher, and determination is your greatest gift."
        ),

        "first quarter" to MoonPhaseInterpretation(
            phaseName = "First Quarter",
            emoji = getPhaseEmoji("First Quarter"),
            title = "The Builder Soul",
            overview = "Born under the First Quarter Moon, you came into the world at a point of crisis and decisive action. The Moon is half-illuminated, symbolizing the tension between what was and what could be. You carry the energy of someone who must make bold decisions and take concrete action to build their vision into reality.",
            personality = "You are a natural builder and decision-maker with a strong bias toward action. When you see something that needs to be done, you do it — sometimes before fully considering the consequences. There's a crisis-oriented quality to your nature; you actually perform best under pressure and when forced to choose a direction. You have little patience for fence-sitting or endless deliberation. Your emotional nature is dynamic and sometimes volatile, with strong reactions that propel you forward.",
            strengths = listOf(
                "Decisive and action-oriented under pressure",
                "Natural builder who creates structure from chaos",
                "Courageous in the face of conflict and challenge",
                "Strong management and organizational abilities",
                "Ability to make tough calls when others hesitate"
            ),
            challenges = listOf(
                "Can be reactive and make hasty decisions",
                "Tendency to create or attract crisis situations",
                "May struggle with patience and long-term planning",
                "Can become combative when feeling challenged",
                "Difficulty relaxing — always feels the need to act"
            ),
            lifeTheme = "Your life is about building something tangible and meaningful through decisive action. The crises you encounter are not obstacles — they are the catalysts that reveal your strength and purpose.",
            soulPurpose = "To overcome inertia through courageous action and build lasting structures. You are learning that every crisis is an opportunity to demonstrate your strength and commitment to growth."
        ),

        "waxing gibbous" to MoonPhaseInterpretation(
            phaseName = "Waxing Gibbous",
            emoji = getPhaseEmoji("Waxing Gibbous"),
            title = "The Perfectionist Soul",
            overview = "Born under the Waxing Gibbous Moon, you arrived during the phase of refinement and preparation. The Moon is nearly full but not quite there, symbolizing your constant drive to improve, analyze, and perfect. You carry the energy of someone who is always preparing for a great revelation or accomplishment.",
            personality = "You have an analytical, improvement-oriented mind that naturally seeks to refine everything it touches. There's a restless quality to your nature — a feeling that things could always be better, more polished, more complete. You're drawn to learning, self-improvement, and helping others develop their potential. Your emotional nature is thoughtful and questioning; you process feelings through analysis and seek to understand the deeper meaning behind every experience.",
            strengths = listOf(
                "Analytical mind with attention to detail",
                "Strong drive for self-improvement and growth",
                "Natural teacher and mentor to others",
                "Excellent at refining ideas and processes",
                "Dedicated and thorough in all pursuits"
            ),
            challenges = listOf(
                "Perfectionism that can become paralyzing",
                "Tendency to over-analyze feelings and situations",
                "Can be overly critical of self and others",
                "May never feel \"ready\" or \"good enough\"",
                "Difficulty accepting things as they are"
            ),
            lifeTheme = "Your life is about the journey of refinement — taking raw potential and polishing it into something beautiful. The perfection you seek is not a destination but a practice of continuous growth.",
            soulPurpose = "To develop mastery through dedicated refinement and share your knowledge with others. You are learning that the pursuit of excellence is itself the reward, and that imperfection is part of the beauty."
        ),

        "full moon" to MoonPhaseInterpretation(
            phaseName = "Full Moon",
            emoji = getPhaseEmoji("Full Moon"),
            title = "The Illuminated Soul",
            overview = "Born under a Full Moon, you came into the world at the peak of the lunar cycle — when the Moon and Sun face each other across the sky. This is the phase of maximum illumination, relationships, and awareness. You carry the energy of someone who sees both sides of every situation and lives in the dynamic tension of opposites.",
            personality = "You are intensely relational — your sense of self is deeply connected to your relationships and how others reflect you back to yourself. There's a natural objectivity to your awareness; you can see multiple perspectives simultaneously, which is both a gift and a burden. Your emotional and rational natures often pull in opposite directions, creating an inner seesaw effect. You may feel torn between what you want and what others need, between your inner world and outer reality. At your best, you achieve a brilliant synthesis of these opposing forces.",
            strengths = listOf(
                "Exceptional awareness and objectivity",
                "Natural ability to see all sides of a situation",
                "Strong relationship skills and emotional intelligence",
                "Charismatic presence that draws others in",
                "Ability to achieve balance and synthesis of opposites"
            ),
            challenges = listOf(
                "Inner tension between personal needs and relationships",
                "Can feel pulled in opposing directions simultaneously",
                "Tendency to over-identify with others' perspectives",
                "May struggle with decision-making due to seeing all sides",
                "Emotional intensity that can overwhelm self and others"
            ),
            lifeTheme = "Your life is about illumination — bringing hidden things to light and learning to integrate the opposites within yourself. Relationships are your greatest teachers and your most transformative arena.",
            soulPurpose = "To achieve wholeness through the integration of opposing forces and to illuminate truth for yourself and others. You are learning that balance is not about choosing sides but about holding both truths simultaneously."
        ),

        "waning gibbous" to MoonPhaseInterpretation(
            phaseName = "Waning Gibbous",
            emoji = getPhaseEmoji("Waning Gibbous"),
            title = "The Teacher Soul",
            overview = "Born under the Waning Gibbous Moon (also called the Disseminating Moon), you arrived during the phase of sharing and distribution. The Full Moon's illumination has begun to wane, and you carry the energy of someone who has received wisdom and must now share it with the world.",
            personality = "You are a natural communicator and teacher with a deep desire to share what you've learned with others. There's a generosity of spirit in your nature — you genuinely want to help others benefit from your insights and experiences. You may be drawn to teaching, writing, mentoring, or any form of knowledge distribution. Your emotional nature is warm and expressive, and you process your feelings by talking about them and connecting them to larger truths. You have a gift for making complex ideas accessible and meaningful.",
            strengths = listOf(
                "Natural teacher, writer, and communicator",
                "Generous with knowledge and wisdom",
                "Ability to make complex ideas accessible",
                "Strong sense of social purpose and mission",
                "Gift for inspiring and motivating others"
            ),
            challenges = listOf(
                "Can become preachy or overly evangelical about beliefs",
                "May impose their worldview on others",
                "Tendency to give advice when people just need to be heard",
                "Can become frustrated when others don't listen",
                "May neglect their own learning in favor of teaching"
            ),
            lifeTheme = "Your life is about sharing wisdom and helping others see the bigger picture. You are a bridge between knowledge and understanding, translating insights into practical guidance.",
            soulPurpose = "To distribute wisdom and inspire others through your lived experience. You are learning that the greatest teaching comes from embodying your truth, not just speaking it."
        ),

        "last quarter" to MoonPhaseInterpretation(
            phaseName = "Last Quarter",
            emoji = getPhaseEmoji("Last Quarter"),
            title = "The Revolutionary Soul",
            overview = "Born under the Last Quarter Moon, you arrived during a phase of crisis in consciousness — a time of breaking down old structures to make way for the new. Like the First Quarter, the Moon is half-illuminated, but now the light is fading, symbolizing your drive to question, deconstruct, and reimagine established systems.",
            personality = "You carry the energy of a reformer — someone who instinctively questions the status quo and feels compelled to tear down what no longer serves. There's a rebellious streak in your nature, not for rebellion's sake, but because you genuinely see where systems are broken and feel called to fix them. Your emotional nature is intense and idealistic, driven by a vision of how things could be better. You may experience internal crises that force you to let go of old beliefs and embrace new ways of thinking.",
            strengths = listOf(
                "Strong critical thinking and analytical abilities",
                "Courage to challenge outdated systems and beliefs",
                "Visionary thinker who sees what needs to change",
                "Ability to let go of what no longer serves",
                "Natural reformer and agent of positive change"
            ),
            challenges = listOf(
                "Can become destructive without a constructive alternative",
                "Tendency toward cynicism or disillusionment",
                "May struggle with authority and established structures",
                "Internal crises that can feel overwhelming",
                "Difficulty finding peace with the way things are"
            ),
            lifeTheme = "Your life is about conscious revolution — questioning what is accepted and daring to envision something better. You are here to break down barriers and clear the path for new growth.",
            soulPurpose = "To transform consciousness by questioning established truths and making room for new understanding. You are learning that destruction in service of renewal is a sacred act."
        ),

        "waning crescent" to MoonPhaseInterpretation(
            phaseName = "Waning Crescent",
            emoji = getPhaseEmoji("Waning Crescent"),
            title = "The Mystic Soul",
            overview = "Born under the Waning Crescent Moon (also called the Balsamic Moon), you arrived during the final phase of the lunar cycle — the period of surrender, release, and deep inner knowing. You carry the energy of an old soul who is completing a great cycle and preparing for profound renewal.",
            personality = "There is a quality of deep wisdom and otherworldliness about you. You may have felt from an early age that you were different — more sensitive, more intuitive, more attuned to invisible currents than those around you. You have a natural connection to the spiritual and mystical dimensions of life. Your emotional nature is deep and complex, often processing feelings that seem to come from beyond your personal experience. You may be drawn to solitude, meditation, or contemplative practices. There's a quality of surrender in your nature — an understanding that some things must simply be released.",
            strengths = listOf(
                "Deep intuition and psychic sensitivity",
                "Wisdom beyond your years — old soul energy",
                "Natural connection to spiritual dimensions",
                "Ability to surrender and trust the process",
                "Gift for healing, closure, and completion"
            ),
            challenges = listOf(
                "Can feel like a stranger in the material world",
                "Tendency toward escapism or withdrawal",
                "May carry karmic weight or unexplained sadness",
                "Difficulty being fully present in mundane reality",
                "Can struggle to assert themselves or set boundaries"
            ),
            lifeTheme = "Your life is about completion, surrender, and preparing the soil for the next great cycle. You are here to release the past with grace and to trust in the mystery of what comes next.",
            soulPurpose = "To bring closure to old cycles with wisdom and compassion, and to serve as a bridge between the seen and unseen worlds. You are learning that endings are not losses but sacred completions."
        )
    )
}
