package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.data.Pillar
import com.julesmeister.orbitandchill.data.Stem

/**
 * Detailed interpretations for Luck Pillars (Da Yun / 大运)
 * Each 10-year luck cycle shows how energy shifts through different life phases.
 */
object LuckPillarInterpretations {

    fun getLuckPillarOverview(): LuckPillarOverview {
        return LuckPillarOverview(
            title = "Understanding Luck Pillars",
            description = "Your 10-year luck cycles (Da Yun) show how the cosmic energy shifts through different phases of your life. Each pillar brings a unique combination of opportunities and challenges.",
            sections = listOf(
                "Each Luck Pillar lasts exactly 10 years",
                "They flow in a specific sequence based on your birth month pillar",
                "The stem represents the dominant energy theme for that decade",
                "The branch represents how that energy manifests in your daily life",
                "Your Day Master interacts differently with each luck pillar's energy"
            )
        )
    }

    fun getLuckPillarInterpretation(ageStart: Int, pillar: Pillar): LuckPillarDetail {
        val stemMeaning = getStemLuckMeaning(pillar.stem)
        val branchMeaning = getBranchLuckMeaning(pillar.branch)
        val lifeApplication = getLifeApplication(ageStart, pillar)
        val strengths = getStrengths(pillar)
        val challenges = getChallenges(pillar)
        val advice = getAdvice(pillar)

        return LuckPillarDetail(
            name = "${pillar.stem.chinese} ${pillar.branch.chinese} Luck",
            position = "Ages $ageStart-${ageStart + 9}",
            timeframe = "10-Year Cycle",
            stemMeaning = stemMeaning,
            branchMeaning = branchMeaning,
            lifeApplication = lifeApplication,
            strengths = strengths,
            challenges = challenges,
            advice = advice
        )
    }

    private fun getStemLuckMeaning(stem: Stem): String = when (stem) {
        Stem.JIA_YANG -> "Yang Wood energy brings growth, expansion, and new beginnings. This is a decade of planting seeds for long-term success. Focus on building foundations and developing patience."
        Stem.YI_YIN -> "Yin Wood energy brings flexibility, creativity, and adaptability. This decade favors artistic pursuits, networking, and finding innovative solutions to old problems."
        Stem.BING_YANG -> "Yang Fire energy brings visibility, recognition, and passion. This is a decade to step into the spotlight, take leadership roles, and pursue your ambitions with confidence."
        Stem.DING_YIN -> "Yin Fire energy brings refinement, inspiration, and strategic thinking. This decade favors intellectual pursuits, mentorship, and cultivating inner wisdom."
        Stem.WU_YANG -> "Yang Earth energy brings stability, accumulation, and grounded progress. This is a decade for building wealth, establishing routines, and creating lasting structures."
        Stem.JI_YIN -> "Yin Earth energy brings nurturing, support, and careful cultivation. This decade favors relationships, health, and developing emotional intelligence."
        Stem.GENG_YANG -> "Yang Metal energy brings discipline, precision, and decisive action. This is a decade for cutting through clutter, making hard decisions, and achieving clarity."
        Stem.XIN_YIN -> "Yin Metal energy brings refinement, elegance, and attention to detail. This decade favors artistic expression, quality over quantity, and perfecting your craft."
        Stem.REN_YANG -> "Yang Water energy brings flow, intuition, and expansive thinking. This is a decade for exploration, learning, and trusting your inner compass."
        Stem.GUI_YIN -> "Yin Water energy brings depth, wisdom, and emotional insight. This decade favors introspection, healing, and developing spiritual awareness."
    }

    private fun getBranchLuckMeaning(branch: Branch): String = when (branch) {
        Branch.ZI -> "Rat energy brings resourcefulness, social connections, and adaptability. This decade favors networking, learning new skills, and being opportunistic."
        Branch.CHOU -> "Ox energy brings diligence, persistence, and steady progress. This decade rewards hard work, patience, and methodical planning."
        Branch.YIN -> "Tiger energy brings courage, initiative, and bold action. This decade favors taking calculated risks, starting new ventures, and leading with confidence."
        Branch.MAO -> "Rabbit energy brings diplomacy, creativity, and harmony. This decade favors relationships, artistic pursuits, and finding peaceful solutions."
        Branch.CHEN -> "Dragon energy brings ambition, power, and transformative change. This decade is for major life shifts, career advancement, and claiming your authority."
        Branch.SI -> "Snake energy brings wisdom, strategy, and deep insight. This decade favors research, planning, and working behind the scenes."
        Branch.WU -> "Horse energy brings freedom, movement, and dynamic energy. This decade favors travel, exploration, and breaking free from limitations."
        Branch.WEI -> "Goat energy brings creativity, nurturing, and artistic expression. This decade favors home, family, and developing your creative talents."
        Branch.SHEN -> "Monkey energy brings intelligence, adaptability, and clever solutions. This decade favors innovation, problem-solving, and thinking outside the box."
        Branch.YOU -> "Rooster energy brings precision, organization, and attention to detail. This decade favors refinement, quality control, and perfecting systems."
        Branch.XU -> "Dog energy brings loyalty, protection, and service. This decade favors community, integrity, and standing up for your values."
        Branch.HAI -> "Pig energy brings abundance, generosity, and emotional fulfillment. This decade favors relationships, enjoyment, and reaping past rewards."
    }

    private fun getLifeApplication(ageStart: Int, pillar: Pillar): String {
        val lifePhase = when {
            ageStart < 20 -> "early development"
            ageStart < 30 -> "young adulthood"
            ageStart < 40 -> "career building"
            ageStart < 50 -> "midlife consolidation"
            ageStart < 60 -> "mastery and teaching"
            else -> "wisdom and legacy"
        }
        return "During this $lifePhase phase, the ${pillar.stem.chinese} ${pillar.branch.chinese} energy will shape your opportunities. Pay attention to how this pillar interacts with your Day Master - supportive elements bring ease, while challenging elements require conscious effort."
    }

    private fun getStrengths(pillar: Pillar): String = when (pillar.stem.element) {
        Element.WOOD -> "Natural growth mindset, ability to adapt and expand, strong networking skills, creative problem-solving."
        Element.FIRE -> "Charismatic leadership, visibility and recognition, passionate drive, ability to inspire others."
        Element.EARTH -> "Stability and reliability, wealth accumulation, grounded decision-making, nurturing relationships."
        Element.METAL -> "Discipline and focus, precision in execution, ability to cut through complexity, strong boundaries."
        Element.WATER -> "Intuitive wisdom, adaptability to change, deep emotional intelligence, strategic thinking."
    }

    private fun getChallenges(pillar: Pillar): String = when (pillar.stem.element) {
        Element.WOOD -> "Impatience with slow progress, overextending yourself, difficulty saying no to new opportunities."
        Element.FIRE -> "Burnout from overexertion, impulsiveness, ego conflicts, difficulty with routine tasks."
        Element.EARTH -> "Resistance to change, stubbornness, overworking, neglecting emotional needs for material security."
        Element.METAL -> "Rigidity, perfectionism, difficulty delegating, being overly critical of yourself and others."
        Element.WATER -> "Overthinking, emotional overwhelm, difficulty with boundaries, getting lost in possibilities."
    }

    private fun getAdvice(pillar: Pillar): String = when (pillar.stem.element) {
        Element.WOOD -> "Plant seeds consistently, nurture relationships, stay flexible with plans, and trust the growth process."
        Element.FIRE -> "Channel passion into focused action, take breaks to avoid burnout, and let your light guide others."
        Element.EARTH -> "Build steadily, invest in long-term security, and remember that patience compounds like interest."
        Element.METAL -> "Refine your systems, make decisive cuts where needed, and trust that precision creates freedom."
        Element.WATER -> "Flow with changes, trust your intuition, and remember that depth of understanding beats surface knowledge."
    }
}

data class LuckPillarOverview(
    val title: String,
    val description: String,
    val sections: List<String>
)

data class LuckPillarDetail(
    val name: String,
    val position: String,
    val timeframe: String,
    val stemMeaning: String,
    val branchMeaning: String,
    val lifeApplication: String,
    val strengths: String,
    val challenges: String,
    val advice: String
)
