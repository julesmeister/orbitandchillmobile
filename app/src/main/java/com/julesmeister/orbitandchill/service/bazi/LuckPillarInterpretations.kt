package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.Branch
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
            description = "Luck Pillars are your life\u2019s seasons \u2014 each one shifts the vibe for a decade. Think of them as weather patterns: some bring sunshine, some bring rain, but nothing lasts forever.",
            sections = listOf(
                "Each pillar runs for exactly 10 years, then the energy shifts",
                "Your birth month determines the sequence \u2014 forward or backward",
                "The stem sets the decade\u2019s theme, the branch shows how it plays out daily",
                "Supportive pillars feel like coasting; challenging ones feel like resistance training",
                "Transitions between pillars often shake things up \u2014 that\u2019s normal"
            )
        )
    }

    fun getLuckPillarInterpretation(ageStart: Int, pillar: Pillar): LuckPillarDetail {
        val stemMeaning = getStemLuckMeaning(pillar.stem)
        val branchMeaning = getBranchLuckMeaning(pillar.branch)
        val strengths = getStrengths(pillar)
        val challenges = getChallenges(pillar)
        val advice = getAdvice(pillar)

        return LuckPillarDetail(
            name = "${pillar.stem.chinese} ${pillar.branch.chinese} Luck",
            position = "Ages $ageStart-${ageStart + 9}",
            stemMeaning = stemMeaning,
            branchMeaning = branchMeaning,
            strengths = strengths,
            challenges = challenges,
            advice = advice
        )
    }

    private fun getStemLuckMeaning(stem: Stem): String = when (stem) {
        Stem.JIA_YANG -> "A decade of starting things that matter. Like a tree pushing through concrete \u2014 slow but unstoppable."
        Stem.YI_YIN -> "A decade of working smarter, not harder. You\u2019ll find sideways paths through walls others can\u2019t climb."
        Stem.BING_YANG -> "A decade of being seen. People notice you \u2014 use that attention wisely or it\u2019ll burn you."
        Stem.DING_YIN -> "A decade of quiet influence. Like a candle in a dark room \u2014 small but everything orbits around it."
        Stem.WU_YANG -> "A decade of building your foundation. Not glamorous, but what you put down now will hold for decades."
        Stem.JI_YIN -> "A decade of tending your garden. Small consistent care compounds \u2014 in relationships, health, and craft."
        Stem.GENG_YANG -> "A decade of sharp decisions. You\u2019ll see clearly what needs cutting \u2014 jobs, habits, people \u2014 and the courage to do it."
        Stem.XIN_YIN -> "A decade of polishing. Not making new things, but making what you have damn near perfect."
        Stem.REN_YANG -> "A decade of going wide. New places, new people, new ideas \u2014 let the current carry you somewhere unexpected."
        Stem.GUI_YIN -> "A decade of going deep. Old patterns surface, hidden truths emerge \u2014 this is your healing and knowing era."
    }

    private fun getBranchLuckMeaning(branch: Branch): String = when (branch) {
        Branch.ZI -> "The Rat decade: hustle smart. Your network becomes your net worth \u2014 one conversation can change everything."
        Branch.CHOU -> "The Ox decade: put your head down and grind. Boring consistency beats flashy brilliance every time."
        Branch.YIN -> "The Tiger decade: go big. This isn\u2019t the decade to play it safe \u2014 the universe rewards bold moves right now."
        Branch.MAO -> "The Rabbit decade: charm works harder than force. Negotiate, create, and let diplomacy open doors."
        Branch.CHEN -> "The Dragon decade: power move era. You\u2019re not waiting for permission \u2014 you\u2019re building the thing others talk about."
        Branch.SI -> "The Snake decade: play the long game. Watch, wait, and strike when the moment\u2019s right. Patience is your superpower."
        Branch.WU -> "The Horse decade: move. Relocate, switch tracks, take the trip. Staying still is the only risk."
        Branch.WEI -> "The Goat decade: make things beautiful. Art, home, relationships \u2014 invest in what feeds your soul, not just your bank account."
        Branch.SHEN -> "The Monkey decade: outsmart the room. Problems become puzzles, and you\u2019ve got the cheat codes."
        Branch.YOU -> "The Rooster decade: get organized. Systems, routines, standards \u2014 structure creates the freedom you actually want."
        Branch.XU -> "The Dog decade: stand for something. Loyalty and integrity aren\u2019t just values \u2014 they\u2019re your competitive edge."
        Branch.HAI -> "The Pig decade: enjoy what you\u2019ve built. This is the decade of harvest \u2014 good food, good people, good returns on old investments."
    }

    private fun getStrengths(pillar: Pillar): String = when (pillar.stem) {
        Stem.JIA_YANG -> "\u2022 Starting things that last \u2022 Unshakeable persistence \u2022 Inspiring others through action"
        Stem.YI_YIN -> "\u2022 Bending without breaking \u2022 Reading the room \u2022 Finding backdoors others miss"
        Stem.BING_YANG -> "\u2022 Captivating presence \u2022 Energizing groups \u2022 Leading through enthusiasm"
        Stem.DING_YIN -> "\u2022 Subtle influence \u2022 Spotting what others overlook \u2022 Saying the right thing at the right time"
        Stem.WU_YANG -> "\u2022 Rock-solid reliability \u2022 Building things that endure \u2022 Making others feel safe"
        Stem.JI_YIN -> "\u2022 Emotional intelligence \u2022 Creating comfort and belonging \u2022 Slow-and-steady mastery"
        Stem.GENG_YANG -> "\u2022 Cutting through noise \u2022 Making hard calls fast \u2022 Discipline that compounds"
        Stem.XIN_YIN -> "\u2022 Spotting flaws before they matter \u2022 Elevating good to great \u2022 Making things beautiful"
        Stem.REN_YANG -> "\u2022 Big-picture thinking \u2022 Adapting to any environment \u2022 Connecting unrelated ideas"
        Stem.GUI_YIN -> "\u2022 Reading between the lines \u2022 Emotional depth others can\u2019t fake \u2022 Timing that feels almost psychic"
    }

    private fun getChallenges(pillar: Pillar): String = when (pillar.stem) {
        Stem.JIA_YANG -> "\u2022 Overcommitting to new starts \u2022 Too stubborn to pivot \u2022 Growing aggressively but blindly"
        Stem.YI_YIN -> "\u2022 Avoiding conflict at all costs \u2022 Overthinking instead of acting \u2022 Losing yourself in others\u2019 needs"
        Stem.BING_YANG -> "\u2022 Burning out from the spotlight \u2022 Skipping details for drama \u2022 Ego taking the wheel"
        Stem.DING_YIN -> "\u2022 Playing small when you shouldn\u2019t \u2022 Manipulating instead of asking directly \u2022 Over-correcting others"
        Stem.WU_YANG -> "\u2022 Staying comfortable too long \u2022 Confusing busyness with progress \u2022 Resisting necessary change"
        Stem.JI_YIN -> "\u2022 Absorbing others\u2019 stress \u2022 Micromanaging out of care \u2022 Neglecting yourself while serving others"
        Stem.GENG_YANG -> "\u2022 Cutting ties too fast \u2022 Being harsh when softness would work \u2022 Equating rest with weakness"
        Stem.XIN_YIN -> "\u2022 Perfectionism paralysis \u2022 Judging others by your impossible standards \u2022 Overthinking the polish"
        Stem.REN_YANG -> "\u2022 Scattering energy across too many things \u2022 Avoiding commitment \u2022 Escaping instead of processing"
        Stem.GUI_YIN -> "\u2022 Getting lost in feelings \u2022 Withdrawing when things get real \u2022 Knowing what\u2019s wrong but not fixing it"
    }

    private fun getAdvice(pillar: Pillar): String = when (pillar.stem) {
        Stem.JIA_YANG -> "Start things, but stick around to finish them. This decade rewards persistence more than speed."
        Stem.YI_YIN -> "Use your flexibility \u2014 but pick a direction. charm opens doors, commitment walks you through them."
        Stem.BING_YANG -> "Shine, but rest. Your biggest wins come from sustained brilliance, not one-hit flashes."
        Stem.DING_YIN -> "Trust that quiet influence is real influence. You don\u2019t need the microphone \u2014 you need the moment."
        Stem.WU_YANG -> "Build the foundation. Nobody\u2019s handing out medals for it, but in 10 years you\u2019ll be grateful."
        Stem.JI_YIN -> "Care for yourself as much as you care for others. You can\u2019t pour from an empty cup."
        Stem.GENG_YANG -> "Cut what needs cutting \u2014 and stop there. Not everything that can be trimmed should be."
        Stem.XIN_YIN -> "Refine, but ship. Perfect is the enemy of done, and done is what moves your life forward."
        Stem.REN_YANG -> "Explore widely, but anchor somewhere. A river with no banks just floods the valley."
        Stem.GUI_YIN -> "Go deep, but come back up for air. Your greatest insights mean nothing if you don\u2019t act on them."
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
    val stemMeaning: String,
    val branchMeaning: String,
    val strengths: String,
    val challenges: String,
    val advice: String
)
