package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Chart Ruler Service
 *
 * Identifies the chart ruler (the planet ruling the Ascendant sign)
 * and provides narrative interpretations based on its house placement.
 *
 * The chart ruler is THE most important planet in the chart — it steers
 * the person's entire life direction. Its house shows WHERE life energy is focused.
 */
object ChartRulerService {

    data class ChartRulerInfo(
        val rulerName: String,
        val rulerDisplayName: String,
        val ascendantSign: String,
        val rulerSign: String,
        val rulerHouse: Int,
        val isRetrograde: Boolean,
        val narrative: String,
        val lifeTheme: String,
        val advice: String
    )

    /** Traditional rulership mapping (sign → ruling planet) */
    private val traditionalRulerships = mapOf(
        "aries" to "mars",
        "taurus" to "venus",
        "gemini" to "mercury",
        "cancer" to "moon",
        "leo" to "sun",
        "virgo" to "mercury",
        "libra" to "venus",
        "scorpio" to "mars",
        "sagittarius" to "jupiter",
        "capricorn" to "saturn",
        "aquarius" to "saturn",
        "pisces" to "jupiter"
    )

    /** Modern rulership (for signs with modern co-rulers) */
    private val modernRulerships = mapOf(
        "scorpio" to "pluto",
        "aquarius" to "uranus",
        "pisces" to "neptune"
    )

    /** Convert ecliptic longitude to zodiac sign name */
    private fun getSignFromLongitude(longitude: Double): String {
        val signs = listOf("aries", "taurus", "gemini", "cancer", "leo", "virgo",
            "libra", "scorpio", "sagittarius", "capricorn", "aquarius", "pisces")
        val index = ((longitude % 360.0) / 30.0).toInt().coerceIn(0, 11)
        return signs[index]
    }

    /**
     * Identify the chart ruler and generate its narrative
     */
    fun getChartRuler(chartData: NatalChartData): ChartRulerInfo? {
        val ascSign = getSignFromLongitude(chartData.ascendant)

        // Use modern ruler if available, fall back to traditional
        val rulerName = modernRulerships[ascSign] ?: traditionalRulerships[ascSign] ?: return null
        val rulerPlanet = chartData.planets.find { it.name.lowercase() == rulerName } ?: return null

        val narrative = getHouseNarrative(rulerName, rulerPlanet.house)
        val lifeTheme = getLifeTheme(rulerName, rulerPlanet.house)
        val advice = getAdvice(rulerName, rulerPlanet.house, rulerPlanet.retrograde)

        val displayName = rulerName.replaceFirstChar { it.uppercase() }

        return ChartRulerInfo(
            rulerName = rulerName,
            rulerDisplayName = displayName,
            ascendantSign = ascSign,
            rulerSign = rulerPlanet.sign,
            rulerHouse = rulerPlanet.house,
            isRetrograde = rulerPlanet.retrograde,
            narrative = narrative,
            lifeTheme = lifeTheme,
            advice = advice
        )
    }

    private fun getHouseNarrative(ruler: String, house: Int): String {
        val rulerWord = ruler.replaceFirstChar { it.uppercase() }
        return when (house) {
            1 -> "With your chart ruler $rulerWord in the 1st house, your life revolves around self-discovery and personal identity. You are meant to lead with your presence — people notice you when you walk into a room. Your path is about becoming unapologetically yourself. Life keeps pushing you to define who you are, not who others want you to be."
            2 -> "Your chart ruler $rulerWord lands in the 2nd house, making money, resources, and self-worth the central themes of your life. You're here to learn what you truly value — and to build something tangible from it. Financial security isn't just comfort for you, it's a spiritual lesson about knowing your own worth."
            3 -> "With your chart ruler $rulerWord in the 3rd house, your life is steered by communication, learning, and connection with your immediate environment. You're meant to be a messenger — writing, teaching, speaking, or simply being the person who connects people and ideas. Your siblings or neighbors may play pivotal roles in your story."
            4 -> "Your chart ruler $rulerWord in the 4th house means your life is deeply rooted in home, family, and emotional foundations. Everything circles back to where you come from. Your relationship with your parents — especially your mother — profoundly shapes your path. Creating a true home (physical or emotional) is your life's work."
            5 -> "With your chart ruler $rulerWord in the 5th house, your life is driven by creative self-expression, romance, and joy. You're here to create — whether that's art, children, projects, or memorable experiences. Love affairs and creative pursuits aren't distractions from your purpose; they ARE your purpose."
            6 -> "Your chart ruler $rulerWord in the 6th house directs your life toward service, health, and daily routines. You find meaning through being useful and improving things. Your body is a key teacher — health issues often redirect you toward your true path. The quality of your daily habits literally shapes your destiny."
            7 -> "With your chart ruler $rulerWord in the 7th house, relationships are the central storyline of your life. You discover who you are through partnerships — romantic, business, or creative. Other people are your mirrors. Your most important life lessons come through the people you commit to."
            8 -> "Your chart ruler $rulerWord in the 8th house makes transformation, shared resources, and deep psychological work the engine of your life. You're drawn to what's hidden beneath the surface. You may experience profound losses that force reinvention. Intimacy, trust, and power dynamics are lifelong themes."
            9 -> "With your chart ruler $rulerWord in the 9th house, your life is oriented toward expansion — travel, higher education, philosophy, and the search for meaning. You feel most alive when exploring new territories (physical or intellectual). You may live abroad or find that foreign cultures shape who you become."
            10 -> "Your chart ruler $rulerWord in the 10th house places career, public reputation, and legacy at the center of your life. You're meant to be seen and to achieve something that the world recognizes. Your relationship with authority figures — especially your father — is a defining theme. What you build professionally IS your life story."
            11 -> "With your chart ruler $rulerWord in the 11th house, your life is steered by community, friendships, and collective vision. You find purpose through groups, networks, and shared ideals. Your friends aren't just social — they're destiny agents. The causes you champion and the communities you build define your path."
            12 -> "Your chart ruler $rulerWord in the 12th house means much of your life operates behind the scenes or in the realm of the unconscious. Solitude, spirituality, and inner work are central themes. You may feel like you're living a hidden life or that your most important growth happens internally. Dreams, intuition, and retreats from the world are where you find your power."
            else -> "Your chart ruler $rulerWord influences your life direction through its house placement."
        }
    }

    private fun getLifeTheme(ruler: String, house: Int): String {
        return when (house) {
            1 -> "Self-identity & personal reinvention"
            2 -> "Self-worth, finances & building tangible value"
            3 -> "Communication, learning & local connections"
            4 -> "Home, family roots & emotional security"
            5 -> "Creative expression, romance & joyful living"
            6 -> "Service, health & mastering daily life"
            7 -> "Partnerships & discovering self through others"
            8 -> "Transformation, shared power & deep intimacy"
            9 -> "Expansion, travel & the search for meaning"
            10 -> "Career, public legacy & authority"
            11 -> "Community, friendships & collective vision"
            12 -> "Spirituality, solitude & the unconscious"
            else -> "Personal growth"
        }
    }

    private fun getAdvice(ruler: String, house: Int, retrograde: Boolean): String {
        val retroNote = if (retrograde) {
            " Since your chart ruler is retrograde, this journey is deeply internal — you may feel like you're working against the current at times, but your power comes from going inward before acting outward."
        } else ""

        return when (house) {
            1 -> "Trust your instincts about who you're becoming. Stop asking for permission to be yourself.$retroNote"
            2 -> "Invest in yourself — literally and figuratively. Your financial choices reflect your self-esteem.$retroNote"
            3 -> "Share what you know. Your words carry more weight than you realize.$retroNote"
            4 -> "Heal your relationship with your roots. Until you make peace with where you came from, you can't fully arrive where you're going.$retroNote"
            5 -> "Follow what brings you joy, even when it feels irresponsible. Your happiness isn't optional — it's the GPS.$retroNote"
            6 -> "Build routines that honor your body and your craft. Your destiny unfolds through daily discipline, not dramatic leaps.$retroNote"
            7 -> "Choose your partners wisely — they literally steer your life. And learn to see yourself clearly through their eyes.$retroNote"
            8 -> "Don't fear the deep end. Your greatest growth comes from the experiences that scare you most.$retroNote"
            9 -> "Keep exploring. Comfort zones are where your dreams go to die.$retroNote"
            10 -> "Own your ambition. You're here to build something the world will remember.$retroNote"
            11 -> "Find your people. Your tribe is your destiny. Don't try to do it alone.$retroNote"
            12 -> "Make space for solitude and spiritual practice. Your answers come from within, not from the noise of the world.$retroNote"
            else -> "Follow the themes of your chart ruler's house placement.$retroNote"
        }
    }
}
