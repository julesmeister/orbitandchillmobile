package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.Stem

/**
 * Detailed interpretations for Hidden Stems (Cang Gan / 藏干)
 * Each earthly branch contains hidden heavenly stems representing latent energies and talents.
 */
object HiddenStemInterpretations {

    fun getHiddenStemOverview(): HiddenStemOverview {
        return HiddenStemOverview(
            title = "Understanding Hidden Stems",
            description = "Every branch in your chart hides stems underneath \u2014 talents you haven\u2019t fully claimed, drives you don\u2019t always recognize, and potential that wakes up when the timing\u2019s right.",
            sections = listOf(
                "Each branch hides 1\u20133 stems with different strengths",
                "Main stems are the dominant energy; secondary/residual add nuance",
                "Which pillar they\u2019re in changes *where* that talent shows up in your life",
                "These activate when the same stem appears in your luck pillars"
            )
        )
    }

    fun getPositionMeaning(position: String): String = when (position) {
        "Year" -> "This hidden talent shapes how the world sees you \u2014 your public reputation, ancestry, and the vibe people pick up before they know you."
        "Month" -> "This is your career and social GPS \u2014 it influences your work style, ambitions, and how you operate in groups."
        "Day" -> "This one runs deep \u2014 it\u2019s wired into your closest relationships and sense of self. It\u2019s the talent most tied to who you really are."
        "Hour" -> "This is your endgame energy \u2014 it governs your dreams, retirement, and what you\u2019re quietly becoming. Also shows up in how your kids turn out."
        else -> "This hidden talent adds depth to an important layer of your chart."
    }

    fun getHiddenStemInterpretation(branch: Branch, position: String): HiddenStemDetail {
        val hiddenStems = getHiddenStemsForBranch(branch)
        val meaning = getHiddenStemMeaning(branch)
        val positionMeaning = getPositionMeaning(position)
        val talents = getTalents(branch)
        val challenges = getChallenges(branch)
        val activation = getActivationAdvice(branch)

        return HiddenStemDetail(
            name = "${branch.chinese} ${branch.zodiac} Hidden Stems",
            position = "$position Pillar",
            positionMeaning = positionMeaning,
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
        Branch.ZI -> "You pick up on things others miss \u2014 hidden motives, unspoken tension, the real story behind the story. Trust that instinct."
        Branch.CHOU -> "You\u2019re quietly resourceful: patient enough to build, disciplined enough to keep, perceptive enough to know when to pivot."
        Branch.YIN -> "You\u2019re a sleeper powerhouse \u2014 ambition hiding behind charm, vision backed by the guts to actually follow through."
        Branch.MAO -> "You navigate social terrain like water \u2014 graceful on the surface, driven underneath. Charm is your stealth weapon."
        Branch.CHEN -> "You think in empires. Patient, strategic, and quietly commanding \u2014 you build things that outlast the trend."
        Branch.SI -> "You see three moves ahead and act with surgical timing. Your power is in what you don\u2019t show."
        Branch.WU -> "You light people up \u2014 and genuinely care while doing it. Warmth and drive in one package."
        Branch.WEI -> "You create beauty and belonging wherever you go. Home, art, relationships \u2014 you make things worth coming back to."
        Branch.SHEN -> "You see shortcuts others can\u2019t, solve problems before they\u2019re problems, and adapt faster than anyone expects."
        Branch.YOU -> "You have an eye others don\u2019t \u2014 for flaws, for quality, for the detail that makes the difference between good and great."
        Branch.XU -> "You\u2019re the person people want in their corner. Principled, organized, and fiercely loyal to what matters."
        Branch.HAI -> "You understand the currents others can\u2019t even see \u2014 emotional, spiritual, interpersonal. Depth is your default setting."
    }

    private fun getTalents(branch: Branch): String = when (branch) {
        Branch.ZI -> "\u2022 Reading people instantly \u2022 Making big calls on instinct \u2022 Seeing what\u2019s really going on"
        Branch.CHOU -> "\u2022 Building things that last \u2022 Managing resources wisely \u2022 Staying calm when others panic"
        Branch.YIN -> "\u2022 Turning ideas into action \u2022 Leading without trying \u2022 Convincing anyone to follow"
        Branch.MAO -> "\u2022 Defusing tension effortlessly \u2022 Creating beauty \u2022 Getting people on the same page"
        Branch.CHEN -> "\u2022 Strategic long-term thinking \u2022 Commanding respect quietly \u2022 Building systems that scale"
        Branch.SI -> "\u2022 Three-steps-ahead planning \u2022 Saying a lot with a little \u2022 Perfect timing on decisions"
        Branch.WU -> "\u2022 Energizing any room \u2022 Making people feel included \u2022 Turning passion into results"
        Branch.WEI -> "\u2022 Making spaces feel like home \u2022 Expressing emotion through craft \u2022 Nurturing without losing yourself"
        Branch.SHEN -> "\u2022 Finding shortcuts nobody sees \u2022 Pivoting fast \u2022 Making complex things simple"
        Branch.YOU -> "\u2022 Spotting what\u2019s off \u2022 Elevating good to great \u2022 Making things look effortless"
        Branch.XU -> "\u2022 Standing your ground \u2022 Organizing chaos \u2022 Being the person others count on"
        Branch.HAI -> "\u2022 Sensing the emotional weather \u2022 Knowing the right thing to say \u2022 Flowing around obstacles"
    }

    private fun getChallenges(branch: Branch): String = when (branch) {
        Branch.ZI -> "\u2022 Over-analyzing every feeling \u2022 Absorbing others\u2019 stress \u2022 Knowing too much to act"
        Branch.CHOU -> "\u2022 Hoarding instead of investing \u2022 Suppressing emotion \u2022 Staying in dead situations too long"
        Branch.YIN -> "\u2022 Committing before thinking \u2022 Burnout from doing too much \u2022 Forgetting to pace yourself"
        Branch.MAO -> "\u2022 Avoiding necessary conflict \u2022 People-pleasing instead of leading \u2022 Smoothing over what needs confrontation"
        Branch.CHEN -> "\u2022 Micromanaging your vision \u2022 Refusing to abandon a plan \u2022 Controlling instead of delegating"
        Branch.SI -> "\u2022 Keeping too many secrets \u2022 Over-planning instead of acting \u2022 Trusting no one with your plans"
        Branch.WU -> "\u2022 Burning out from nonstop motion \u2022 Ignoring routine \u2022 Leaving things unfinished for the next rush"
        Branch.WEI -> "\u2022 Giving until you\u2019re empty \u2022 Avoiding hard conversations \u2022 Putting everyone else first"
        Branch.SHEN -> "\u2022 Overcomplicating simple things \u2022 Dodging commitment \u2022 Chasing novelty over depth"
        Branch.YOU -> "\u2022 Perfect-is-the-enemy-of-done \u2022 Judging others by impossible standards \u2022 Nitpicking what already works"
        Branch.XU -> "\u2022 Defending what doesn\u2019t deserve it \u2022 Refusing to bend \u2022 Staying loyal past the point of health"
        Branch.HAI -> "\u2022 Drifting instead of choosing \u2022 Absorbing everyone\u2019s emotion \u2022 Knowing what\u2019s wrong but not changing it"
    }

    private fun getActivationAdvice(branch: Branch): String = when (branch) {
        Branch.ZI -> "Journal your gut reads \u2014 you\u2019ll see how often you\u2019re right. Space and silence unlock your best thinking."
        Branch.CHOU -> "Build systems, then trust them. Your patience is a superpower only if you don\u2019t let it become a cage."
        Branch.YIN -> "Commit to one thing and finish it. Your energy multiplies when you stop scattering it."
        Branch.MAO -> "Use your charm on purpose \u2014 negotiate, create, pitch. Stop smoothing over what genuinely bothers you."
        Branch.CHEN -> "Think in decades, but ship this week. Your power is wasted on planning without action."
        Branch.SI -> "Share one plan you\u2019ve been sitting on. Your best moves happen when you stop over-guarding them."
        Branch.WU -> "Pick your battles and rest between them. You\u2019re most magnetic when you\u2019re not running on fumes."
        Branch.WEI -> "Create something tangible \u2014 a meal, a space, a piece of art. That\u2019s where your energy flows best."
        Branch.SHEN -> "Channel your cleverness into one project that matters..Depth beats breadth when you\u2019re this smart."
        Branch.YOU -> "Ship it. Your standards are already higher than everyone else\u2019s \u2014 let that be enough."
        Branch.XU -> "Protect what matters, but question what you\u2019re protecting. Some walls need doors."
        Branch.HAI -> "Stop floating and choose. Your depth is a gift, but it needs direction to become power."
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
    val positionMeaning: String,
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
