package com.julesmeister.orbitandchill.service

/**
 * Zodiac Ruler Service
 *
 * Provides planetary rulership information for zodiac signs
 */

object ZodiacRulerService {

    data class RulerInfo(
        val traditionalRuler: String,
        val modernRuler: String? = null,
        val element: String,
        val modality: String,
        val polarity: String,
        val symbol: String,
        val description: String
    )

    /**
     * Get ruler information for a zodiac sign
     * @param sign Sign name (case-insensitive: Aries, Taurus, etc.)
     * @return RulerInfo object with rulership details
     */
    fun getRulerInfo(sign: String): RulerInfo? {
        return rulerMap[sign.lowercase()]
    }

    private val rulerMap = mapOf(
        "aries" to RulerInfo(
            traditionalRuler = "Mars",
            modernRuler = null,
            element = "Fire",
            modality = "Cardinal",
            polarity = "Yang (Masculine)",
            symbol = "♈︎ The Ram",
            description = "Ruled by Mars, the warrior planet. Aries energy is pioneering, bold, and action-oriented."
        ),
        "taurus" to RulerInfo(
            traditionalRuler = "Venus",
            modernRuler = null,
            element = "Earth",
            modality = "Fixed",
            polarity = "Yin (Feminine)",
            symbol = "♉︎ The Bull",
            description = "Ruled by Venus, planet of beauty and values. Taurus energy is grounded, sensual, and steadfast."
        ),
        "gemini" to RulerInfo(
            traditionalRuler = "Mercury",
            modernRuler = null,
            element = "Air",
            modality = "Mutable",
            polarity = "Yang (Masculine)",
            symbol = "♊︎ The Twins",
            description = "Ruled by Mercury, the messenger. Gemini energy is curious, communicative, and adaptable."
        ),
        "cancer" to RulerInfo(
            traditionalRuler = "Moon",
            modernRuler = null,
            element = "Water",
            modality = "Cardinal",
            polarity = "Yin (Feminine)",
            symbol = "♋︎ The Crab",
            description = "Ruled by the Moon, the luminary of emotions. Cancer energy is nurturing, protective, and intuitive."
        ),
        "leo" to RulerInfo(
            traditionalRuler = "Sun",
            modernRuler = null,
            element = "Fire",
            modality = "Fixed",
            polarity = "Yang (Masculine)",
            symbol = "♌︎ The Lion",
            description = "Ruled by the Sun, the source of life. Leo energy is radiant, creative, and generous."
        ),
        "virgo" to RulerInfo(
            traditionalRuler = "Mercury",
            modernRuler = null,
            element = "Earth",
            modality = "Mutable",
            polarity = "Yin (Feminine)",
            symbol = "♍︎ The Virgin",
            description = "Ruled by Mercury, the analyzer. Virgo energy is precise, helpful, and discerning."
        ),
        "libra" to RulerInfo(
            traditionalRuler = "Venus",
            modernRuler = null,
            element = "Air",
            modality = "Cardinal",
            polarity = "Yang (Masculine)",
            symbol = "♎︎ The Scales",
            description = "Ruled by Venus, planet of harmony. Libra energy is balanced, diplomatic, and relationship-focused."
        ),
        "scorpio" to RulerInfo(
            traditionalRuler = "Mars",
            modernRuler = "Pluto",
            element = "Water",
            modality = "Fixed",
            polarity = "Yin (Feminine)",
            symbol = "♏︎ The Scorpion",
            description = "Traditionally ruled by Mars, modernly by Pluto. Scorpio energy is intense, transformative, and penetrating."
        ),
        "sagittarius" to RulerInfo(
            traditionalRuler = "Jupiter",
            modernRuler = null,
            element = "Fire",
            modality = "Mutable",
            polarity = "Yang (Masculine)",
            symbol = "♐︎ The Archer",
            description = "Ruled by Jupiter, the great benefic. Sagittarius energy is expansive, philosophical, and adventurous."
        ),
        "capricorn" to RulerInfo(
            traditionalRuler = "Saturn",
            modernRuler = null,
            element = "Earth",
            modality = "Cardinal",
            polarity = "Yin (Feminine)",
            symbol = "♑︎ The Goat",
            description = "Ruled by Saturn, the taskmaster. Capricorn energy is disciplined, ambitious, and structured."
        ),
        "aquarius" to RulerInfo(
            traditionalRuler = "Saturn",
            modernRuler = "Uranus",
            element = "Air",
            modality = "Fixed",
            polarity = "Yang (Masculine)",
            symbol = "♒︎ The Water Bearer",
            description = "Traditionally ruled by Saturn, modernly by Uranus. Aquarius energy is innovative, humanitarian, and unconventional."
        ),
        "pisces" to RulerInfo(
            traditionalRuler = "Jupiter",
            modernRuler = "Neptune",
            element = "Water",
            modality = "Mutable",
            polarity = "Yin (Feminine)",
            symbol = "♓︎ The Fishes",
            description = "Traditionally ruled by Jupiter, modernly by Neptune. Pisces energy is compassionate, mystical, and boundless."
        )
    )
}