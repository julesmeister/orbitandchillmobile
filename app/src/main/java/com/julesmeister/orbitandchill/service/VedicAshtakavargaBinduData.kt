package com.julesmeister.orbitandchill.service

/**
 * Ashtakavarga bindu meanings: each planet scores 0–8 support points.
 * Texts are plain-language summaries of the classical results.
 */
object VedicAshtakavargaBinduData {

    data class BinduResult(val bindu: Int, val description: String)

    /** What a planet's score speaks about. */
    val PLANET_AREAS = mapOf(
        "Sun" to "status and vitality",
        "Moon" to "emotional wellbeing",
        "Mars" to "energy and property",
        "Mercury" to "mind and business",
        "Jupiter" to "growth and wealth",
        "Venus" to "love and comfort",
        "Saturn" to "work and stability"
    )

    fun getDescription(planet: String, bindu: Int): String {
        return BINDU_DATA[planet]?.get(bindu) ?: ""
    }

    fun getResults(planet: String, bindu: Int): BinduResult {
        return BinduResult(bindu, getDescription(planet, bindu))
    }

    private val BINDU_DATA = mapOf(
        "Sun" to mapOf(
            8 to "Very strong: wealth, success and favour from people in power.",
            7 to "Strong: wellbeing, happiness and a sense of occasion.",
            6 to "Rising influence and growing confidence.",
            5 to "Good for earning money.",
            4 to "Balanced: good and bad in equal measure.",
            3 to "Tiring, with effort spent on travel or chasing things.",
            2 to "Weak: a pull toward poor choices.",
            1 to "Very weak: health and vitality need the most care.",
            0 to "No support: the hardest placement for status and vitality."
        ),
        "Moon" to mapOf(
            8 to "Very strong: happiness, prosperity and help from family.",
            7 to "Strong: comfort, good food and small pleasures.",
            6 to "Supports study, reflection and spiritual company.",
            5 to "Courage and a contented mind.",
            4 to "Below average: low mood and minor health dips.",
            3 to "Prone to quarrels with relatives.",
            2 to "Weak: tension at home and over money.",
            1 to "Very weak: losses are harder to recover from.",
            0 to "No support: worry and unease run high."
        ),
        "Mars" to mapOf(
            8 to "Very strong: land, money, a home and victories.",
            7 to "Strong: success with the help of siblings.",
            6 to "Favour from people in power.",
            5 to "Pleasant, energising experiences.",
            4 to "Balanced: good and bad in equal measure.",
            3 to "Distance from siblings or a partner.",
            2 to "Weak: quarrels over relationships and money.",
            1 to "Very weak: more prone to illness and inflammation.",
            0 to "No support: stomach trouble and exhaustion."
        ),
        "Mercury" to mapOf(
            8 to "Very strong: respect from people in authority.",
            7 to "Strong: wealth and learning grow.",
            6 to "Efforts tend to succeed.",
            5 to "Good for patching things up with relatives.",
            4 to "Below average: low motivation.",
            3 to "A busy, unsettled mind.",
            2 to "Weak: stress shows up in health.",
            1 to "Very weak: unexpected setbacks.",
            0 to "No support: sudden losses and lingering worry."
        ),
        "Jupiter" to mapOf(
            8 to "Very strong: authority, ownership and great prosperity.",
            7 to "Strong: wealth and happiness.",
            6 to "Gains like clothes, vehicles and gold.",
            5 to "Goals reached and rivals defeated.",
            4 to "Balanced: gains and losses in equal measure.",
            3 to "Below average: nervous strain.",
            2 to "Weak: disfavour from people in power.",
            1 to "Very weak: losses of money and support.",
            0 to "No support: mental strain and losses."
        ),
        "Venus" to mapOf(
            8 to "Very strong: comfort, beauty, romance and good food.",
            7 to "Strong: jewellery and valuable gifts.",
            6 to "Happiness with a partner.",
            5 to "Good times with friends.",
            4 to "Balanced: good and bad in equal measure.",
            3 to "Friction with neighbours and relatives.",
            2 to "Weak: health dips and job instability.",
            1 to "Very weak: more prone to accidents and illness.",
            0 to "No support: the hardest placement for love and comfort."
        ),
        "Saturn" to mapOf(
            8 to "Very strong: authority and control over large affairs.",
            7 to "Strong: reliable helpers and resources.",
            6 to "Popular with tough, practical people.",
            5 to "Steady material gains.",
            4 to "Balanced: good and bad in equal measure.",
            3 to "Losses of money, help and happiness.",
            2 to "Weak: restriction, fear and illness.",
            1 to "Very weak: a hard, worn-down stretch.",
            0 to "No support: bad luck in most things."
        )
    )
}
