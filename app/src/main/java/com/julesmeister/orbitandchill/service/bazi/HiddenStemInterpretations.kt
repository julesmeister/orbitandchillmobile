package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.data.Stem

/**
 * Detailed interpretations for Hidden Stems (Cang Gan / 藏干)
 * Each earthly branch contains hidden heavenly stems representing latent energies and talents.
 */
object HiddenStemInterpretations {

    fun getHiddenStemOverview(): HiddenStemOverview {
        return HiddenStemOverview(
            title = "Understanding Hidden Stems",
            description = "Every earthly branch contains hidden heavenly stems - these are the subtle, latent energies that influence your life beneath the surface. They represent hidden talents, unconscious drives, and potential that may not be immediately obvious.",
            sections = listOf(
                "Each branch contains 1-3 hidden stems with different strengths",
                "The main hidden stem (本气) is the dominant energy of that branch",
                "Secondary stems (中气, 余气) add nuance and complexity",
                "Hidden stems reveal talents you may not consciously recognize",
                "When a hidden stem appears in your luck pillars, that talent activates"
            )
        )
    }

    fun getHiddenStemInterpretation(branch: Branch, position: String): HiddenStemDetail {
        val hiddenStems = getHiddenStemsForBranch(branch)
        val meaning = getHiddenStemMeaning(branch)
        val talents = getTalents(branch)
        val challenges = getChallenges(branch)
        val activation = getActivationAdvice(branch)

        return HiddenStemDetail(
            name = "${branch.chinese} ${branch.zodiac} Hidden Stems",
            position = "$position Pillar",
            timeframe = "Latent Energy",
            hiddenStems = hiddenStems,
            meaning = meaning,
            talents = talents,
            challenges = challenges,
            activation = activation
        )
    }

    private fun getHiddenStemsForBranch(branch: Branch): List<HiddenStemInfo> = when (branch) {
        Branch.ZI -> listOf(
            HiddenStemInfo(Stem.GUI_YIN, "Main", "癸 Yin Water - Deep emotional wisdom and intuition")
        )
        Branch.CHOU -> listOf(
            HiddenStemInfo(Stem.JI_YIN, "Main", "己 Yin Earth - Nurturing stability and resource management"),
            HiddenStemInfo(Stem.GUI_YIN, "Secondary", "癸 Yin Water - Hidden emotional depth"),
            HiddenStemInfo(Stem.XIN_YIN, "Residual", "辛 Yin Metal - Refined analytical skills")
        )
        Branch.YIN -> listOf(
            HiddenStemInfo(Stem.JIA_YANG, "Main", "甲 Yang Wood - Ambitious growth and leadership"),
            HiddenStemInfo(Stem.BING_YANG, "Secondary", "丙 Yang Fire - Creative expression and visibility"),
            HiddenStemInfo(Stem.WU_YANG, "Residual", "戊 Yang Earth - Grounded practicality")
        )
        Branch.MAO -> listOf(
            HiddenStemInfo(Stem.YI_YIN, "Main", "乙 Yin Wood - Creative flexibility and diplomacy"),
            HiddenStemInfo(Stem.JIA_YANG, "Secondary", "甲 Yang Wood - Underlying ambition and drive")
        )
        Branch.CHEN -> listOf(
            HiddenStemInfo(Stem.WU_YANG, "Main", "戊 Yang Earth - Accumulation and structural thinking"),
            HiddenStemInfo(Stem.YI_YIN, "Secondary", "乙 Yin Wood - Creative problem-solving"),
            HiddenStemInfo(Stem.GUI_YIN, "Residual", "癸 Yin Water - Strategic emotional intelligence")
        )
        Branch.SI -> listOf(
            HiddenStemInfo(Stem.BING_YANG, "Main", "丙 Yang Fire - Intelligence and strategic vision"),
            HiddenStemInfo(Stem.GENG_YANG, "Secondary", "庚 Yang Metal - Decisive action and discipline"),
            HiddenStemInfo(Stem.WU_YANG, "Residual", "戊 Yang Earth - Practical grounding")
        )
        Branch.WU -> listOf(
            HiddenStemInfo(Stem.DING_YIN, "Main", "丁 Yin Fire - Refined inspiration and mentorship"),
            HiddenStemInfo(Stem.JI_YIN, "Secondary", "己 Yin Earth - Nurturing support for others")
        )
        Branch.WEI -> listOf(
            HiddenStemInfo(Stem.JI_YIN, "Main", "己 Yin Earth - Creative nurturing and artistic expression"),
            HiddenStemInfo(Stem.DING_YIN, "Secondary", "丁 Yin Fire - Inner warmth and inspiration"),
            HiddenStemInfo(Stem.YI_YIN, "Residual", "乙 Yin Wood - Gentle creative growth")
        )
        Branch.SHEN -> listOf(
            HiddenStemInfo(Stem.GENG_YANG, "Main", "庚 Yang Metal - Analytical precision and adaptability"),
            HiddenStemInfo(Stem.REN_YANG, "Secondary", "壬 Yang Water - Strategic flow and movement"),
            HiddenStemInfo(Stem.WU_YANG, "Residual", "戊 Yang Earth - Structured thinking")
        )
        Branch.YOU -> listOf(
            HiddenStemInfo(Stem.XIN_YIN, "Main", "辛 Yin Metal - Refined precision and attention to detail"),
            HiddenStemInfo(Stem.DING_YIN, "Secondary", "丁 Yin Fire - Artistic refinement and elegance")
        )
        Branch.XU -> listOf(
            HiddenStemInfo(Stem.WU_YANG, "Main", "戊 Yang Earth - Loyalty and protective structure"),
            HiddenStemInfo(Stem.XIN_YIN, "Secondary", "辛 Yin Metal - Organizational precision"),
            HiddenStemInfo(Stem.DING_YIN, "Residual", "丁 Yin Fire - Inner conviction and values")
        )
        Branch.HAI -> listOf(
            HiddenStemInfo(Stem.REN_YANG, "Main", "壬 Yang Water - Expansive wisdom and intuition"),
            HiddenStemInfo(Stem.JIA_YANG, "Secondary", "甲 Yang Wood - Growth-oriented thinking")
        )
    }

    private fun getHiddenStemMeaning(branch: Branch): String = when (branch) {
        Branch.ZI -> "The Rat's hidden Yin Water represents deep emotional wisdom that operates beneath conscious awareness. You have an intuitive understanding of people's hidden motivations."
        Branch.CHOU -> "The Ox's hidden stems combine Earth, Water, and Metal - creating a foundation of practical wisdom, emotional depth, and analytical precision. You build wealth through patient accumulation."
        Branch.YIN -> "The Tiger's hidden Wood, Fire, and Earth create a powerful combination of ambition, creative expression, and grounded action. You're a natural pioneer who turns vision into reality."
        Branch.MAO -> "The Rabbit's hidden Wood stems create a foundation of creative flexibility and diplomatic skill. You navigate social situations with grace while maintaining underlying ambition."
        Branch.CHEN -> "The Dragon's hidden Earth, Wood, and Water create a complex energy of accumulation, creativity, and strategic thinking. You build empires through patient, calculated moves."
        Branch.SI -> "The Snake's hidden Fire, Metal, and Earth create a foundation of intelligence, decisiveness, and practicality. You're a strategic thinker who acts with precision."
        Branch.WU -> "The Horse's hidden Fire and Earth create passionate drive grounded in nurturing support. You inspire others while maintaining emotional warmth."
        Branch.WEI -> "The Goat's hidden Earth, Fire, and Wood create a nurturing, creative, and growth-oriented energy. You express yourself through art, home, and caring for others."
        Branch.SHEN -> "The Monkey's hidden Metal, Water, and Earth create analytical precision, strategic flow, and structured thinking. You solve complex problems with clever adaptability."
        Branch.YOU -> "The Rooster's hidden Metal and Fire create refined precision combined with artistic elegance. You excel at quality control and perfecting systems."
        Branch.XU -> "The Dog's hidden Earth, Metal, and Fire create loyalty, organizational skill, and inner conviction. You protect what matters through structured integrity."
        Branch.HAI -> "The Pig's hidden Water and Wood create expansive wisdom combined with growth-oriented thinking. You understand life's deeper currents and flow with them."
    }

    private fun getTalents(branch: Branch): String = when (branch) {
        Branch.ZI -> "Emotional intelligence, reading between the lines, intuitive decision-making, understanding hidden dynamics."
        Branch.CHOU -> "Resource management, patient wealth building, analytical thinking, emotional resilience."
        Branch.YIN -> "Leadership, creative vision, pioneering spirit, turning ideas into action."
        Branch.MAO -> "Diplomacy, creative expression, social navigation, peaceful conflict resolution."
        Branch.CHEN -> "Strategic planning, wealth accumulation, structural thinking, long-term vision."
        Branch.SI -> "Strategic analysis, decisive action, intelligence, working effectively behind the scenes."
        Branch.WU -> "Inspiring others, passionate leadership, emotional warmth, dynamic energy."
        Branch.WEI -> "Creative nurturing, artistic expression, home-building, emotional support."
        Branch.SHEN -> "Problem-solving, adaptability, analytical thinking, innovative solutions."
        Branch.YOU -> "Precision work, quality control, artistic refinement, system optimization."
        Branch.XU -> "Loyalty, protective leadership, organizational skills, standing up for values."
        Branch.HAI -> "Intuitive wisdom, emotional flow, understanding life patterns, generous spirit."
    }

    private fun getChallenges(branch: Branch): String = when (branch) {
        Branch.ZI -> "Overthinking emotions, getting lost in others' problems, difficulty expressing feelings directly."
        Branch.CHOU -> "Overworking for security, emotional suppression, difficulty trusting others with resources."
        Branch.YIN -> "Impulsiveness, taking on too much, difficulty with patience and steady progress."
        Branch.MAO -> "Avoiding conflict, people-pleasing, difficulty asserting boundaries."
        Branch.CHEN -> "Over-controlling, hoarding resources, difficulty letting go of plans."
        Branch.SI -> "Over-analyzing, being too secretive, difficulty trusting others with plans."
        Branch.WU -> "Restlessness, burning out from constant activity, difficulty with routine."
        Branch.WEI -> "Over-giving, neglecting own needs, difficulty with direct confrontation."
        Branch.SHEN -> "Over-complicating, restlessness, difficulty committing to one path."
        Branch.YOU -> "Perfectionism, being overly critical, difficulty accepting imperfection."
        Branch.XU -> "Rigidity, being overly protective, difficulty adapting to change."
        Branch.HAI -> "Over-indulgence, difficulty with boundaries, getting swept up in emotions."
    }

    private fun getActivationAdvice(branch: Branch): String = when (branch) {
        Branch.ZI -> "Meditate regularly, journal your emotions, and trust your intuitive insights. Your hidden wisdom activates when you create space for reflection."
        Branch.CHOU -> "Build systems for wealth accumulation, practice emotional awareness, and share your resources wisely. Your hidden talents activate through patient, consistent effort."
        Branch.YIN -> "Take bold action on your visions, lead with confidence, and ground your ambitions in practical steps. Your hidden energy activates when you commit to a path."
        Branch.MAO -> "Express yourself creatively, build harmonious relationships, and use diplomacy to navigate conflicts. Your hidden talents activate through artistic and social expression."
        Branch.CHEN -> "Plan for the long term, invest strategically, and build structures that last. Your hidden energy activates when you think in decades, not days."
        Branch.SI -> "Research deeply, plan strategically, and act with precision. Your hidden talents activate when you work behind the scenes before revealing your plans."
        Branch.WU -> "Channel your passion into focused projects, take breaks to recharge, and use your dynamic energy to inspire others. Your hidden energy activates through movement and expression."
        Branch.WEI -> "Create beauty in your environment, nurture relationships, and express yourself through art. Your hidden talents activate through creative and caring actions."
        Branch.SHEN -> "Solve complex problems, adapt to new situations, and use your analytical mind innovatively. Your hidden energy activates when you're challenged to think differently."
        Branch.YOU -> "Refine your craft, optimize systems, and pursue excellence. Your hidden talents activate when you focus on quality over quantity."
        Branch.XU -> "Stand up for your values, organize your environment, and protect what matters. Your hidden energy activates through loyal service and structured integrity."
        Branch.HAI -> "Flow with life's changes, trust your intuition, and share your wisdom generously. Your hidden talents activate when you embrace emotional depth and spiritual awareness."
    }
}

data class HiddenStemOverview(
    val title: String,
    val description: String,
    val sections: List<String>
)

data class HiddenStemDetail(
    val name: String,
    val position: String,
    val timeframe: String,
    val hiddenStems: List<HiddenStemInfo>,
    val meaning: String,
    val talents: String,
    val challenges: String,
    val activation: String
)

data class HiddenStemInfo(
    val stem: Stem,
    val strength: String,
    val description: String
)
