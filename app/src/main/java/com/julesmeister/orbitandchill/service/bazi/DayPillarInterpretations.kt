package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.data.Pillar
import com.julesmeister.orbitandchill.data.Stem

/**
 * Day Pillar (Day Master) detailed interpretation - THE MOST IMPORTANT PILLAR
 */
object DayPillarInterpretations {

    fun getInterpretation(pillar: Pillar): PillarInterpretation {
        val branch = pillar.branch
        val stem = pillar.stem

        return PillarInterpretation(
            name = "Day Pillar (Day Master) — ${pillar.displayName}",
            translation = getPillarTranslation(pillar),
            position = "Third Pillar - THE CORE",
            branchAnimal = branch.zodiac,
            timeframe = "Your Core Identity",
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
        Your Day Pillar is the center of your entire Four Pillars chart - it represents YOU. 
        This is the energy you're born with, your core identity, and what makes you uniquely you.

        In career, your Day Master determines your natural leadership style and how you achieve 
        success. It shows whether you lead through authority (Metal), creativity (Wood), 
        charisma (Fire), stability (Earth), or wisdom (Water).

        In relationships, your Day Pillar reveals what you need from partners and how you show 
        up in intimate connections. It also shows how you maintain your independence within 
        relationships.

        Your health tendencies, physical vitality, and how you express your will are all 
        governed by your Day Master.
    """.trimIndent()

    private fun getStrengths(b: Branch, s: Stem): String = "Your Day Master gives you natural strengths: As a ${s.element.englishName} type, you naturally ${getElementStrengthKeyword(s.element)}. Your branch adds ${getBranchStrengthKeywords(b)} energy."

    private fun getChallenges(b: Branch, s: Stem): String = "Your Day Master also shows your core challenges: You tend toward ${getElementChallengeKeyword(s.element)}. Your branch (${b.zodiac}) may create tensions around ${getBranchChallengeKeywords(b)}."

    private fun getAdvice(b: Branch, s: Stem): String = "Your life path: As a ${s.element.englishName} Day Master, your growth comes from ${getElementGrowthPath(s.element)}. Your ${b.zodiac} branch suggests you thrive when ${getBranchGrowthPath(b)}."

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

    private fun getElementGrowthPath(e: Element): String = when (e) {
        Element.WOOD -> "growing through expansion and leadership"
        Element.FIRE -> "growing through authentic self-expression"
        Element.EARTH -> "growing through service and stability"
        Element.METAL -> "growing through refinement and clarity"
        Element.WATER -> "growing through wisdom and adaptation"
    }

    private fun getBranchGrowthPath(b: Branch): String = when (b) {
        Branch.ZI -> "embracing change and using your adaptability constructively"
        Branch.CHOU -> "learning to be flexible while maintaining your reliability"
        Branch.YIN -> "directing your courage toward worthy causes"
        Branch.MAO -> "asserting yourself when harmony is not serving you"
        Branch.CHEN -> "using your power to inspire rather than control"
        Branch.SI -> "sharing your wisdom without being preachy"
        Branch.WU -> "channeling your energy into meaningful pursuits"
        Branch.WEI -> "setting boundaries while staying compassionate"
        Branch.SHEN -> "using your cleverness with integrity"
        Branch.YOU -> "perfecting your craft with humility"
        Branch.XU -> "trusting after being hurt"
        Branch.HAI -> "maintaining your openness while developing discernment"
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