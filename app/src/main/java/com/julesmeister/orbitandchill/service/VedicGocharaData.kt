package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.PlanetName
import com.julesmeister.orbitandchill.data.VedicEventNature

data class GocharaResult(
    val planet: PlanetName,
    val house: Int,
    val nature: VedicEventNature,
    val description: String
)

/**
 * Gochara: how a moving planet's position, counted from your birth Moon sign, colours a period.
 * Natures follow the classical tables; texts are plain-language summaries.
 */
object VedicGocharaData {

    /** The life area each house counted from the Moon is linked to. */
    val HOUSE_AREAS = mapOf(
        1 to "you, your body and mood",
        2 to "money, food and family",
        3 to "courage, siblings and short trips",
        4 to "home, mother and peace of mind",
        5 to "children, creativity and the mind",
        6 to "health, work and rivals",
        7 to "partners and travel",
        8 to "sudden events and health",
        9 to "luck, elders and beliefs",
        10 to "career and reputation",
        11 to "income, gains and friends",
        12 to "spending, rest and letting go"
    )

    /** Roughly how long each planet stays in one sign. */
    val STAY = mapOf(
        "Sun" to "about a month",
        "Moon" to "about 2½ days",
        "Mars" to "about 6 weeks",
        "Mercury" to "about 3–4 weeks",
        "Jupiter" to "about a year",
        "Venus" to "about a month",
        "Saturn" to "about 2½ years",
        "Rahu" to "about 1½ years",
        "Ketu" to "about 1½ years"
    )

    fun getGocharaNature(planet: PlanetName, houseFromMoon: Int): GocharaResult {
        val pair = GOCHARA[planet.name]?.get(houseFromMoon)
        return if (pair != null) {
            GocharaResult(planet, houseFromMoon, pair.first, pair.second)
        } else {
            GocharaResult(planet, houseFromMoon, VedicEventNature.Neutral, "")
        }
    }

    fun getGocharaForHouse(houseFromMoon: Int): List<GocharaResult> {
        return PlanetName.all().filter { it.name in GOCHARA }.map { planet ->
            getGocharaNature(planet, houseFromMoon)
        }
    }

    private val G = VedicEventNature.Good
    private val B = VedicEventNature.Bad

    private val GOCHARA = mapOf(
        "Sun" to mapOf(
            1 to (B to "Low energy, money going out and tiring, aimless travel. You may feel less respected than usual."),
            2 to (B to "Spending rises and money feels tight. Eye strain and feeling misled by someone are traditional themes."),
            3 to (G to "Money comes in, health improves and courage is high. Recognition from superiors, and rivals back off."),
            4 to (B to "Little peace at home, pressure from rivals or creditors, and friction with a partner, along with general aches and low mood."),
            5 to (B to "A restless, agitated mind, minor health dips and awkward moments. Rivals may multiply."),
            6 to (G to "Worries lift, rivals are beaten, and health and peace of mind return."),
            7 to (B to "Tiring travel, stomach or digestive trouble and feeling slighted."),
            8 to (B to "Friction with friends or a partner, health strain and displeasure from officials."),
            9 to (B to "Setbacks, disappointment and feeling dependent on others, with some stomach trouble and opposition."),
            10 to (G to "Plans succeed and ambitions are realised. Recognition and success at work."),
            11 to (G to "Respect, good health, money and success across the board."),
            12 to (B to "Expenses, losses, quarrels and low health, with a sense of things slipping away.")
        ),
        "Moon" to mapOf(
            1 to (G to "Comfort, good food and feeling cared for."),
            2 to (B to "Money and respect dip and small obstacles pile up."),
            3 to (G to "Home life is pleasant and money is within reach."),
            4 to (B to "Unease and trouble trusting others. Peace of mind is hard to find."),
            5 to (B to "Disappointment, low mood and minor health dips."),
            6 to (G to "Good health, success over rivals and general happiness."),
            7 to (G to "Respect from others, comfort and unexpected resources arriving."),
            8 to (B to "Worry, unease and fear of the unexpected."),
            9 to (B to "Mental strain, tiredness and stomach trouble."),
            10 to (G to "Success, authority and progress toward your ambitions."),
            11 to (G to "Prosperity, new friends and good income."),
            12 to (B to "Higher spending and a higher chance of falls or minor accidents.")
        ),
        "Mars" to mapOf(
            1 to (B to "Arguments with relatives and friends, money loss, aches and mental strain."),
            2 to (B to "Money goes on unwanted things, with health dips and trouble from rivals."),
            3 to (G to "Money, happiness, wins over rivals and favour from superiors."),
            4 to (B to "Quarrels, pressure from rivals or authorities, and losses. Superiors may be displeased."),
            5 to (B to "Money worries, anxiety and concern over children's health."),
            6 to (G to "Good health, wins over rivals, money and happiness."),
            7 to (B to "Disputes and misunderstandings with a partner, money loss and eye strain."),
            8 to (B to "A tense time with a higher risk of accidents, theft or fire, plus illness and losses."),
            9 to (B to "Friction with elders, little peace of mind, obstacles and aches."),
            10 to (G to "Success, recognition and good results at work."),
            11 to (G to "Money, happiness, recognition and wins over rivals."),
            12 to (B to "Higher spending, obstacles, quarrels and aches.")
        ),
        "Mercury" to mapOf(
            1 to (B to "Anxiety, arguments and money loss, with worry about rivals."),
            2 to (B to "Money feels unstable, with obstacles and worry."),
            3 to (G to "Money, new friends, happiness and success in what you start."),
            4 to (B to "Anxiety, money loss, minor illness and friction with relatives."),
            5 to (B to "Worry, concern over children's health and money loss."),
            6 to (G to "Success, recognition, good health and wins over rivals."),
            7 to (B to "Disputes, anxiety, minor illness and wasted spending."),
            8 to (G to "Gains, happiness, success, recognition and good health."),
            9 to (B to "Delays, obstacles, worry and friction with elders."),
            10 to (G to "Success, recognition, good income and happiness."),
            11 to (G to "Money, happiness, success and prosperity."),
            12 to (B to "Money loss, obstacles and embarrassment.")
        ),
        "Jupiter" to mapOf(
            1 to (B to "Money worries, obstacles and a possible change of home."),
            2 to (G to "Money, good food, happiness and success in what you start."),
            3 to (B to "Loss of face, money worries and a possible change of home."),
            4 to (B to "Health dips, anxiety, obstacles and friction with friends."),
            5 to (G to "Money and knowledge grow, with happiness, recognition and the possible birth of a child."),
            6 to (B to "Money loss, obstacles, health dips and rivals doing well."),
            7 to (B to "Misunderstandings with a partner, money loss and obstacles."),
            8 to (B to "Pressure from rivals or authorities, health dips and a possible change of home."),
            9 to (G to "Faith, recognition, prosperity, happiness and good health."),
            10 to (B to "Loss of money or position, worry and obstacles at work."),
            11 to (G to "Money, recognition, happiness, success and good health."),
            12 to (B to "Worry, obstacles, health dips and money loss.")
        ),
        "Venus" to mapOf(
            1 to (B to "Worry, minor illness, money loss and obstacles."),
            2 to (G to "Money, happiness, good food and comfort at home."),
            3 to (G to "Happiness, success, money and new clothes or jewellery."),
            4 to (G to "A happy home, a new vehicle, good food and respect."),
            5 to (G to "Learning, prosperity, joy through children and recognition."),
            6 to (B to "Health dips, anxiety, obstacles and money loss."),
            7 to (G to "Happiness, good food, success, recognition and a possible new vehicle."),
            8 to (G to "Money, happiness, success and good health."),
            9 to (G to "Happiness, prosperity, money, recognition and spiritual interest."),
            10 to (B to "Money loss, embarrassment, obstacles and rivals."),
            11 to (G to "Money, happiness, success, recognition and prosperity."),
            12 to (G to "New friends, money, nice things and a happy home.")
        ),
        "Saturn" to mapOf(
            1 to (B to "Health dips, money loss, anxiety, obstacles and embarrassment. This is the middle of Sade Sati, Saturn's well-known 7½-year heavy stretch."),
            2 to (B to "Loss of money or position, worry, illness and rivals. Traditionally the last part of Sade Sati."),
            3 to (G to "Money, happiness, success, recognition and reliable help."),
            4 to (B to "Quarrels, health dips, money loss and anxiety. Known as a smaller heavy patch (Ardhashtama Shani)."),
            5 to (B to "Money loss, worry and concern over children's health."),
            6 to (G to "Good health, wins over rivals, money and happiness."),
            7 to (B to "Misunderstandings with a partner, health dips, money loss and obstacles."),
            8 to (B to "A heavy time (Ashtama Shani): illness, losses and a feeling of being trapped."),
            9 to (B to "Loss of money or position, quarrels, anxiety and many obstacles."),
            10 to (B to "Loss of money or position, worry and pressure from rivals or authorities."),
            11 to (G to "Money, happiness, success, recognition and prosperity."),
            12 to (B to "Money loss, obstacles, illness, quarrels and embarrassment. Traditionally the start of Sade Sati.")
        ),
        "Rahu" to mapOf(
            1 to (B to "Money loss, anxiety, quarrels, rivals and health dips."),
            2 to (B to "Money loss, obstacles, worry and rivals."),
            3 to (B to "Friction with siblings, money loss, anxiety and obstacles."),
            4 to (B to "Unhappiness at home, money loss, health dips and anxiety."),
            5 to (B to "Money loss, worry, concern over children's health and rivals."),
            6 to (G to "Good health, wins over rivals, money and happiness."),
            7 to (B to "Misunderstandings with a partner, money loss, health dips and obstacles."),
            8 to (B to "A fearful time with illness, losses, embarrassment and obstacles."),
            9 to (B to "Money loss, obstacles, anxiety and friction with superiors."),
            10 to (B to "Loss of position, worry, obstacles and embarrassment."),
            11 to (G to "Money, happiness, success, recognition and prosperity."),
            12 to (B to "Money loss, many obstacles, health dips and rivals.")
        ),
        "Ketu" to mapOf(
            1 to (B to "Health dips, money loss, anxiety and a sense of danger."),
            2 to (B to "Money loss, worry, rivals and eye strain."),
            3 to (B to "Friction with siblings, money loss, anxiety and rivals."),
            4 to (B to "Unhappiness at home, money loss, health dips and rivals."),
            5 to (B to "Money loss, worry, concern over children's health and obstacles."),
            6 to (G to "Good health, wins over rivals, money and happiness."),
            7 to (B to "Rivals, money loss, health dips and anxiety."),
            8 to (B to "A fearful time with illness, losses and many obstacles."),
            9 to (B to "Friction with superiors, loss of position, worry and obstacles."),
            10 to (B to "Loss of position, worry, rivals and obstacles."),
            11 to (G to "Money, happiness, success, recognition and prosperity."),
            12 to (B to "Money loss, many obstacles, health dips and rivals.")
        )
    )
}
