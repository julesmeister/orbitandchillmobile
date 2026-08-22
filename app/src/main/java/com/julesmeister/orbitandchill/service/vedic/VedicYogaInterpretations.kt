package com.julesmeister.orbitandchill.service.vedic

data class VedicYogaInterpretation(
    val name: String,
    val sanskritName: String,
    val description: String,
    val formation: String,
    val effects: String,
    val strength: String,
    val activationPeriod: String
)

object VedicYogaInterpretations {

    private val yogas = mapOf(
        "Ruchaka" to VedicYogaInterpretation(
            name = "Ruchaka Yoga (Mars Mahapurusha)",
            sanskritName = "Ruchaka Mahapurusha Yoga",
            description = "One of the Pancha Mahapurusha Yogas. Mars in its own sign (Aries or Scorpio) or exaltation (Capricorn) in a kendra (1st, 4th, 7th, or 10th) from the Lagna.",
            formation = "Mars must be in Mesha (Aries), Vrishchika (Scorpio), or Makara (Capricorn - exaltation) in a kendra house. Both conditions must be simultaneously true.",
            effects = "The native becomes courageous, strong-willed, and possesses exceptional leadership qualities. They excel in fields requiring physical or mental strength such as military, sports, or entrepreneurship. They have a commanding presence, sharp features, and a muscular build. They are feared by enemies and respected by authorities.",
            strength = "Strong when Mars is not combust, not debilitated, and not hemmed between malefics. Most powerful during Mars Mahadasha.",
            activationPeriod = "Mars Mahadasha and Antardasha periods. Also activates during Mars transits through kendra houses."
        ),
        "Bhadra" to VedicYogaInterpretation(
            name = "Bhadra Yoga (Mercury Mahapurusha)",
            sanskritName = "Bhadra Mahapurusha Yoga",
            description = "One of the Pancha Mahapurusha Yogas. Mercury in its own sign (Gemini or Virgo) or exaltation (Virgo) in a kendra from the Lagna.",
            formation = "Mercury must be in Mithuna (Gemini), Kanya (Virgo), or in exaltation in a kendra house. Both conditions must be simultaneously true.",
            effects = "The native becomes eloquent, intellectually brilliant, and possesses a commanding voice. They excel in communication, writing, teaching, or research. They have a well-proportioned body, eloquent speech, and a sharp intellect. They are known for their wisdom and eloquence.",
            strength = "Strong when Mercury is not combust, not debilitated, and in good dignity. Most powerful during Mercury Mahadasha.",
            activationPeriod = "Mercury Mahadasha and Antardasha periods. Also activates during Mercury transits through kendra houses."
        ),
        "Hamsa" to VedicYogaInterpretation(
            name = "Hamsa Yoga (Jupiter Mahapurusha)",
            sanskritName = "Hamsa Mahapurusha Yoga",
            description = "One of the Pancha Mahapurusha Yogas. Jupiter in its own sign (Sagittarius or Pisces) or exaltation (Cancer) in a kendra from the Lagna.",
            formation = "Jupiter must be in Dhanu (Sagittarius), Meena (Pisces), or Karka (Cancer - exaltation) in a kendra house. Both conditions must be simultaneously true.",
            effects = "The native becomes wise, moral, and philosophical with a voice like a conch. They are pious, learned, and beloved of kings and women. They have a prominent nose, golden complexion, and a tall stature. They excel in teaching, counseling, philosophy, or spirituality.",
            strength = "Strong when Jupiter is not combust, not debilitated, and in good dignity. Most powerful during Jupiter Mahadasha.",
            activationPeriod = "Jupiter Mahadasha and Antardasha periods. Also activates during Jupiter transits through kendra houses."
        ),
        "Malavya" to VedicYogaInterpretation(
            name = "Malavya Yoga (Venus Mahapurusha)",
            sanskritName = "Malavya Mahapurusha Yoga",
            description = "One of the Pancha Mahapurusha Yogas. Venus in its own sign (Taurus or Libra) or exaltation (Pisces) in a kendra from the Lagna.",
            formation = "Venus must be in Vrishabha (Taurus), Tula (Libra), or Meena (Pisces - exaltation) in a kendra house. Both conditions must be simultaneously true.",
            effects = "The native becomes beautiful, charming, and artistically gifted. They have a beautiful spouse, luxury, and material comforts. They have a well-proportioned body, beautiful eyes, and a magnetic presence. They excel in art, music, fashion, or beauty-related fields.",
            strength = "Strong when Venus is not combust, not debilitated, and in good dignity. Most powerful during Venus Mahadasha.",
            activationPeriod = "Venus Mahadasha and Antardasha periods. Also activates during Venus transits through kendra houses."
        ),
        "Shasha" to VedicYogaInterpretation(
            name = "Shasha Yoga (Saturn Mahapurusha)",
            sanskritName = "Shasha Mahapurusha Yoga",
            description = "One of the Pancha Mahapurusha Yogas. Saturn in its own sign (Capricorn or Aquarius) or exaltation (Libra) in a kendra from the Lagna.",
            formation = "Saturn must be in Makara (Capricorn), Kumbha (Aquarius), or Tula (Libra - exaltation) in a kendra house. Both conditions must be simultaneously true.",
            effects = "The native becomes an administrator of masses, commanding many servants and large organizations. They succeed through discipline, hard work, and perseverance. They have a prominent appearance, Saturnine features, and a commanding presence. They may work in government, large corporations, or organizational leadership.",
            strength = "Strong when Saturn is not debilitated and in good dignity. Most powerful during Saturn Mahadasha. This yoga activates later in life.",
            activationPeriod = "Saturn Mahadasha and Antardasha periods. Also activates during Saturn transits through kendra houses."
        ),
        "GajaKesari" to VedicYogaInterpretation(
            name = "Gaja Kesari Yoga",
            sanskritName = "Gaja Kesari Yoga",
            description = "Jupiter in a kendra (1st, 4th, 7th, or 10th) from the natal Moon. Named after the elephant (gaja) and lion (kesari) — symbolizing strength and majesty.",
            formation = "Jupiter must be in a kendra from the Moon. The strongest form requires Jupiter in its own sign or exaltation, the Moon in bright fortnight (Shukla Paksha), and both planets free from malefic conjunction.",
            effects = "The native is a benefactor of good character, destroys enemies, and becomes famous. They possess wisdom, sustained respect, and benevolent intellectual capacity. They are known for their dignified disposition and attract recognition throughout life. The yoga produces fame, wisdom, and prosperity.",
            strength = "Strongest when Jupiter is exalted or in own sign in a kendra from Moon. Weakened by combustion, debilitation, or dark fortnight Moon.",
            activationPeriod = "Jupiter Mahadasha and during Jupiter transits forming kendra from natal Moon again."
        ),
        "Budhaditya" to VedicYogaInterpretation(
            name = "Budhaditya Yoga (Sun-Mercury Conjunction)",
            sanskritName = "Budhaditya Yoga",
            description = "Sun and Mercury in conjunction in a kendra or trikona from the Lagna. The Sun's brilliance illuminates Mercury's intellect.",
            formation = "Sun and Mercury must be conjunct in a kendra (1st, 4th, 7th, 10th) or trikona (1st, 5th, 9th) from the Lagna. The conjunction should not be combust.",
            effects = "The native becomes intellectually brilliant, eloquent, and successful in communication-related fields. They have a sharp mind, good memory, and excellent analytical abilities. They may succeed in education, writing, banking, or communication industries.",
            strength = "Strong when Mercury is not combust and both planets are in good dignity. Weakened when Mercury is combust or debilitated.",
            activationPeriod = "Sun and Mercury Mahadasha/Antardasha periods. Also during Mercury transits close to natal Sun."
        ),
        "ChandraMangala" to VedicYogaInterpretation(
            name = "Chandra Mangala Yoga",
            sanskritName = "Chandra Mangala Yoga",
            description = "Moon and Mars in conjunction or mutual aspect in a kendra or trikona. The Moon's emotions are energized by Mars' fire.",
            formation = "Moon and Mars must be conjunct or mutually aspecting each other in a kendra or trikona from the Lagna. Both planets should be well-placed.",
            effects = "The native becomes courageous, emotionally strong, and financially successful. They have a strong will, good health, and the ability to overcome obstacles. They may earn through land, property, or courage-related fields. The partnership axis is energized.",
            strength = "Strong when both planets are well-placed and not afflicted. Weakened when either planet is debilitated or hemmed between malefics.",
            activationPeriod = "Moon and Mars Mahadasha/Antardasha periods. Also during Mars transits close to natal Moon."
        ),
        "ViparitaRaja" to VedicYogaInterpretation(
            name = "Viparita Raja Yoga",
            sanskritName = "Viparita Raja Yoga",
            description = "Lords of the 6th, 8th, or 12th houses placed in other dusthana houses (6th, 8th, 12th). The lords of difficult houses exchange positions in difficult houses.",
            formation = "The lord of the 6th, 8th, or 12th house must be placed in the 6th, 8th, or 12th house. The yoga is strongest when there is exchange between these houses.",
            effects = "The native overcomes great obstacles, defeats enemies, and achieves success through adversity. They are resilient, resourceful, and often rise from humble beginnings. The more difficult the life circumstances, the more this yoga produces success.",
            strength = "Strongest when the exchange is between lord and house (parivartana). Weakened when the planets involved are debilitated.",
            activationPeriod = "During the dashas of the planets involved in the yoga. Also activates during transits through dusthana houses."
        ),
        "NeechaBhanga" to VedicYogaInterpretation(
            name = "Neecha Bhanga Raja Yoga",
            sanskritName = "Neecha Bhanga Raja Yoga",
            description = "Cancellation of debilitation — when a debilitated planet's debilitation is cancelled through specific conditions, producing results similar to a Raja Yoga.",
            formation = "Multiple cancellation conditions: (1) Lord of debilitated planet's sign is in Kendra from Moon, (2) Lord of exaltation sign is in Kendra from Lagna, (3) Debilitated planet is in Kendra from Lagna, (4) Lord of debilitated planet's sign is exalted, (5) Lord of exaltation sign is in Kendra from debilitated planet.",
            effects = "The native initially faces difficulties but then rises to great heights. The debilitation's negative effects are cancelled and the planet produces results similar to being in its exaltation sign. The native may face early life challenges but achieves remarkable success later.",
            strength = "Depends on the specific cancellation condition. Strongest when the debilitated planet is in Kendra from Lagna and the lord of its sign is exalted.",
            activationPeriod = "During the dashas of the debilitated planet and its cancellation lord. The results are often delayed but ultimately powerful."
        ),
        "DhanaYoga" to VedicYogaInterpretation(
            name = "Dhana Yoga (Wealth Yoga)",
            sanskritName = "Dhana Yoga",
            description = "Lords of the 2nd and 11th houses in conjunction, mutual aspect, or exchange. This is the primary wealth-producing yoga in Vedic astrology.",
            formation = "Lord of the 2nd house and lord of the 11th house must be in conjunction, mutual aspect, or sign exchange. The yoga is strengthened when these planets are in kendra or trikona houses.",
            effects = "The native is blessed with wealth, financial prosperity, and material abundance. They earn well, save well, and accumulate wealth throughout their life. The sources of income are multiple and the native often has a natural talent for making money.",
            strength = "Strongest when the planets involved are well-placed and not afflicted. Weakened when either planet is debilitated or in dusthana houses.",
            activationPeriod = "During the dashas of the 2nd and 11th house lords. Also activates during Jupiter transits through wealth houses."
        ),
        "RajaYoga" to VedicYogaInterpretation(
            name = "Raja Yoga (Royal Combination)",
            sanskritName = "Raja Yoga",
            description = "Conjunction or mutual aspect between lords of kendra (1st, 4th, 7th, 10th) and trikona (5th, 9th) houses. The most powerful combination for worldly success.",
            formation = "Lord of a kendra house must be in conjunction or mutual aspect with lord of a trikona house. The yoga is strongest when both planets are in kendra or trikona houses from the Lagna.",
            effects = "The native is destined for worldly success, authority, and recognition. They may hold positions of power, wealth, and influence. They have a commanding presence, leadership ability, and the capacity to make a significant impact on society.",
            strength = "Strongest when the planets involved are well-dignified, not combust, and not in dusthana houses. Weakened by debilitation or malefic aspects.",
            activationPeriod = "During the dashas of the yoga-forming planets. The results often manifest during prime working years."
        ),
        "Sunapha" to VedicYogaInterpretation(
            name = "Sunapha Yoga",
            sanskritName = "Sunapha Yoga",
            description = "A benefic planet (other than Moon) in the 2nd house from the Moon. This is one of the Chandrakalas yogas that produces specific results based on Moon's position.",
            formation = "A benefic planet (Jupiter, Venus, Mercury, or well-placed Mars) must be in the 2nd house from the natal Moon. The benefic should not be debilitated or combust.",
            effects = "The native is wealthy, learned, and famous. They have a beautiful appearance, good character, and earn through their own efforts. They are generous, intelligent, and blessed with material comforts.",
            strength = "Strongest when the planet in 2nd from Moon is in its own sign or exaltation. Weakened when the planet is debilitated or combust.",
            activationPeriod = "During the dashas of the planet in 2nd from Moon. Also activates during transits through the 2nd house from Moon."
        ),
        "Anapha" to VedicYogaInterpretation(
            name = "Anapha Yoga",
            sanskritName = "Anapha Yoga",
            description = "A benefic planet in the 12th house from the Moon. Another Chandrakalas yoga producing wealth and luxury.",
            formation = "A benefic planet (Jupiter, Venus, Mercury, or well-placed Mars) must be in the 12th house from the natal Moon. The benefic should not be debilitated or combust.",
            effects = "The native is wealthy, luxurious, and enjoys material comforts. They have a magnetic personality, good health, and success in foreign lands. They may earn through import-export, travel, or foreign connections.",
            strength = "Strongest when the planet in 12th from Moon is in its own sign or exaltation. Weakened when the planet is debilitated or combust.",
            activationPeriod = "During the dashas of the planet in 12th from Moon. Also activates during transits through the 12th house from Moon."
        ),
        "Durudhura" to VedicYogaInterpretation(
            name = "Durudhura Yoga",
            sanskritName = "Durudhura Yoga",
            description = "A benefic planet in both the 2nd and 12th houses from the Moon. A powerful combination for wealth and luxury.",
            formation = "Benefic planets must be present in both the 2nd and 12th houses from the natal Moon. Both planets should be well-placed.",
            effects = "The native is exceptionally wealthy, enjoys luxury, and has a magnetic personality. They are blessed with material comforts, good health, and success in multiple areas of life. They may hold positions of authority and influence.",
            strength = "Strongest when both planets are in their own signs or exaltation. Weakened when either planet is debilitated or combust.",
            activationPeriod = "During the dashas of the planets in 2nd and 12th from Moon. The results are often pronounced during Jupiter Mahadasha."
        ),
        "Kemadruma" to VedicYogaInterpretation(
            name = "Kemadruma Yoga",
            sanskritName = "Kemadruma Yoga",
            description = "No planet in the 2nd or 12th houses from the Moon. This is a challenging yoga that can indicate financial and emotional difficulties.",
            formation = "No planet (except the Sun) should be in the 2nd or 12th houses from the natal Moon. The yoga is strengthened when the Moon is also debilitated or afflicted.",
            effects = "The native may face financial difficulties, emotional instability, and lack of support. However, if other benefic yogas are present, the effects can be mitigated. The native may need to work harder for financial security.",
            strength = "Strongest when the Moon is also debilitated or afflicted. Weakened when benefic planets are in kendra from Moon.",
            activationPeriod = "During the Moon's Mahadasha or Antardasha. Also activates during Saturn's transits through the 2nd or 12th from Moon."
        ),
        "AmalaYoga" to VedicYogaInterpretation(
            name = "Amala Yoga (Good Fortune Yoga)",
            sanskritName = "Amala Yoga",
            description = "A benefic planet in the 10th house from the Lagna or Moon. This yoga produces lasting good fortune and charitable nature.",
            formation = "A benefic planet (Jupiter, Venus, Mercury, or well-placed Moon) must be in the 10th house from the Lagna or the Moon. The benefic should not be debilitated or combust.",
            effects = "The native is charitable, virtuous, and blessed with good fortune. They have a good reputation, success in their profession, and the ability to help others. They may be involved in charitable work or social service.",
            strength = "Strongest when the benefic is in its own sign or exaltation in the 10th. Weakened when the benefic is debilitated or combust.",
            activationPeriod = "During the dashas of the benefic in the 10th house. Also activates during Jupiter's transits through the 10th house."
        ),
        "SaraswatiYoga" to VedicYogaInterpretation(
            name = "Saraswati Yoga",
            sanskritName = "Saraswati Yoga",
            description = "Jupiter, Venus, and Mercury in kendra houses from the Lagna. Named after the goddess of knowledge, this yoga produces exceptional learning and artistic ability.",
            formation = "Jupiter, Venus, and Mercury must all be in kendra houses (1st, 4th, 7th, or 10th) from the Lagna. The planets should be well-placed and not combust.",
            effects = "The native is exceptionally learned, artistic, and eloquent. They may be a scholar, musician, writer, or teacher. They have a beautiful voice, sharp intellect, and the ability to express complex ideas clearly.",
            strength = "Strongest when all three planets are in their own signs or exaltation. Weakened when any planet is debilitated or combust.",
            activationPeriod = "During the dashas of Jupiter, Venus, or Mercury. The results are often pronounced during Jupiter-Venus or Jupiter-Mercury periods."
        )
    )

    fun getYogaInterpretation(yogaName: String): VedicYogaInterpretation? {
        return yogas[yogaName]
    }

    fun getAllYogas(): Map<String, VedicYogaInterpretation> = yogas.toMap()

    fun getPanchaMahapurushaYogas(): Map<String, VedicYogaInterpretation> {
        return yogas.filter { it.key in listOf("Ruchaka", "Bhadra", "Hamsa", "Malavya", "Shasha") }
    }
}
