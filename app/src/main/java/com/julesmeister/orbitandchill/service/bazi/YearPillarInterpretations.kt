package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.data.Pillar
import com.julesmeister.orbitandchill.data.Stem

/**
 * Year Pillar detailed interpretation
 */
object YearPillarInterpretations {

    fun getInterpretation(pillar: Pillar): PillarInterpretation {
        val branch = pillar.branch
        val stem = pillar.stem

        return PillarInterpretation(
            name = "Year Pillar — ${pillar.displayName}",
            translation = getPillarTranslation(pillar),
            position = "First Pillar",
            branchAnimal = branch.zodiac,
            timeframe = "Ages 0-15, Ancestral Influence",
            stemMeaning = getStemMeaning(stem),
            branchMeaning = getBranchMeaning(branch),
            lifeApplication = getLifeApplication(branch, stem),
            strengths = getStrengths(branch, stem),
            challenges = getChallenges(branch, stem),
            advice = getAdvice(branch, stem)
        )
    }

    private fun getStemMeaning(stem: Stem): String = when (stem) {
        Stem.JIA_YANG -> "Yang Wood - Growth, leadership, pioneering spirit. You have natural authority and drive to initiate new projects."
        Stem.YI_YIN -> "Yin Wood - Flexibility, creativity, artistic sensitivity. You adapt gracefully and see beauty in unconventional ways."
        Stem.BING_YANG -> "Yang Fire - Excitement, charisma, dynamic energy. You shine in the spotlight and inspire others with enthusiasm."
        Stem.DING_YIN -> "Yin Fire - Warmth, illumination, artistic expression. You bring light to others and have emotional depth."
        Stem.WU_YANG -> "Yang Earth - Stability, nurturing, material focus. You create lasting structures and provide for others."
        Stem.JI_YIN -> "Yin Earth - Grounding, practicality, transformation. You transform situations through pure being and patience."
        Stem.GENG_YANG -> "Yang Metal - Structure, clarity, decisive action. You have sharp analytical mind and strong will."
        Stem.XIN_YIN -> "Yin Metal - Refinement, diplomacy, artistic precision. You excel at bringing beauty and harmony to projects."
        Stem.REN_YANG -> "Yang Water - Wisdom, flow, adaptability. You navigate change gracefully and understand deep truths."
        Stem.GUI_YIN -> "Yin Water - Intuition, emotional depth, spiritual connection. You have psychic sensitivity and emotional intelligence."
    }

    private fun getBranchMeaning(branch: Branch): String = when (branch) {
        Branch.ZI -> "Rat - Resourceful, quick-witted, adaptable. You find ways to survive and thrive in any situation."
        Branch.CHOU -> "Ox - Reliable, patient, hardworking. You achieve through persistent effort and stability."
        Branch.YIN -> "Tiger - Brave, ambitious, competitive. You have natural leadership and drive to succeed."
        Branch.MAO -> "Rabbit - Gentle, artistic, diplomatic. You navigate life with grace and seek harmony."
        Branch.CHEN -> "Dragon - Charismatic, powerful, fortunate. You attract opportunities and inspire others."
        Branch.SI -> "Snake - Wise, intuitive, mysterious. You have deep understanding and secret knowledge."
        Branch.WU -> "Horse - Energetic, free-spirited, optimistic. You need freedom to express your full potential."
        Branch.WEI -> "Goat - Creative, empathetic, peaceful. You bring beauty and comfort to those around you."
        Branch.SHEN -> "Monkey - Clever, versatile, curious. You adapt quickly and solve problems creatively."
        Branch.YOU -> "Rooster - Observant, capable, organized. You see details others miss and have high standards."
        Branch.XU -> "Dog - Loyal, honest, protective. You value truth and will defend those you love."
        Branch.HAI -> "Pig - Generous, sincere, naive. You attract goodwill and have spiritual gifts."
    }

    private fun getLifeApplication(b: Branch, s: Stem): String = """
        Your Year Pillar represents the ancestral energy you inherited - the karmic background 
        you were born into. This energy shaped your early childhood and continues to influence 
        how you approach life today.

        In relationships, you may find yourself drawn to patterns similar to your father or 
        family traditions. This pillar shows your default approach to responsibility and structure.

        Career-wise, this pillar influences your relationship with authority and established 
        systems. You may either naturally align with traditional paths or feel a pull to break 
        from family expectations.
    """.trimIndent()

    private fun getStrengths(b: Branch, s: Stem): String = "You have inherited strengths that serve as your foundation: ${b.zodiac} energy gives you ${getBranchStrengthKeywords(b)}, while your stem adds ${getElementStrengthKeyword(s.element)} qualities."

    private fun getChallenges(b: Branch, s: Stem): String = "The challenge: You may carry ancestral patterns that don't serve you. You might struggle with ${getBranchChallengeKeywords(b)} or find ${getElementChallengeKeyword(s.element)} energies from your lineage difficult."

    private fun getAdvice(b: Branch, s: Stem): String = "To harness this pillar: Recognize that family patterns are not your destiny. Consciously choose which traditions to keep and which to release. Your early environment shaped you but doesn't define you."

    private fun getBranchStrengthKeywords(b: Branch): String = when (b) {
        Branch.ZI -> "adaptability, resourcefulness, quick thinking"
        Branch.CHOU -> "persistence, reliability, steady work"
        Branch.YIN -> "courage, leadership, pioneering"
        Branch.MAO -> "diplomacy, creativity, grace"
        Branch.CHEN -> "charisma, magnetic presence, influence"
        Branch.SI -> "wisdom, intuition, deep understanding"
        Branch.WU -> "enthusiasm, freedom, vitality"
        Branch.WEI -> "creativity, empathy, beauty"
        Branch.SHEN -> "adaptability, intelligence, wit"
        Branch.YOU -> "perfectionism, attention to detail"
        Branch.XU -> "loyalty, integrity, protection"
        Branch.HAI -> "generosity, openness, spiritual connection"
    }

    private fun getElementStrengthKeyword(e: Element): String = when (e) {
        Element.WOOD -> "growth-oriented, ambitious, creative"
        Element.FIRE -> "passionate, charismatic, inspiring"
        Element.EARTH -> "stable, nurturing, practical"
        Element.METAL -> "structured, decisive, organized"
        Element.WATER -> "adaptable, wise, flowing"
    }

    private fun getBranchChallengeKeywords(b: Branch): String = when (b) {
        Branch.ZI -> "being scattered or indecisive"
        Branch.CHOU -> "being rigid or overly conservative"
        Branch.YIN -> "being aggressive or impatient"
        Branch.MAO -> "being too passive or conflict-avoidant"
        Branch.CHEN -> "being demanding or dominating"
        Branch.SI -> "being suspicious or overly critical"
        Branch.WU -> "being restless or impatient"
        Branch.WEI -> "being indecisive or self-indulgent"
        Branch.SHEN -> "being manipulative or dishonest"
        Branch.YOU -> "being overly critical or proud"
        Branch.XU -> "being overly suspicious or cynical"
        Branch.HAI -> "being naive or easily taken advantage of"
    }

    private fun getElementChallengeKeyword(e: Element): String = when (e) {
        Element.WOOD -> "being too rigid or dominating"
        Element.FIRE -> "being too intense or volatile"
        Element.EARTH -> "being too controlling or materialistic"
        Element.METAL -> "being too harsh or critical"
        Element.WATER -> "being too passive or indecisive"
    }

    private fun getPillarTranslation(pillar: Pillar): String {
        val stemLabel = when (pillar.stem) {
            Stem.JIA_YANG -> "Yang Wood"
            Stem.YI_YIN -> "Yin Wood"
            Stem.BING_YANG -> "Yang Fire"
            Stem.DING_YIN -> "Yin Fire"
            Stem.WU_YANG -> "Yang Earth"
            Stem.JI_YIN -> "Yin Earth"
            Stem.GENG_YANG -> "Yang Metal"
            Stem.XIN_YIN -> "Yin Metal"
            Stem.REN_YANG -> "Yang Water"
            Stem.GUI_YIN -> "Yin Water"
        }
        return "$stemLabel ${pillar.branch.zodiac}"
    }
}