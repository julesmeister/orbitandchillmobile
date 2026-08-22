package com.julesmeister.orbitandchill.service.vedic

data class SadeSatiPhase(
    val phase: Int,
    val phaseName: String,
    val saturnHouse: Int,
    val description: String,
    val effects: String,
    val remedies: String,
    val intensity: String
)

data class SadeSatiInterpretation(
    val moonSign: String,
    val phase1: SadeSatiPhase,
    val phase2: SadeSatiPhase,
    val phase3: SadeSatiPhase,
    val overallDescription: String,
    val commonEffects: String,
    val generalRemedies: String
)

object SadeSatiInterpretations {

    private val moonSigns = listOf(
        "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
        "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
    )

    private fun getSaturnHouseFromMoon(moonSignIndex: Int, saturnSignIndex: Int): Int {
        return ((saturnSignIndex - moonSignIndex + 12) % 12) + 1
    }

    fun getSadeSatiInterpretation(moonSignIndex: Int): SadeSatiInterpretation {
        val moonSign = moonSigns[moonSignIndex]
        val saturnIn12th = (moonSignIndex + 11) % 12
        val saturnInOwn = moonSignIndex
        val saturnIn2nd = (moonSignIndex + 1) % 12

        return SadeSatiInterpretation(
            moonSign = moonSign,
            phase1 = SadeSatiPhase(
                phase = 1,
                phaseName = "Rising Phase (Arohana)",
                saturnHouse = 12,
                description = "Saturn transits the 12th house from the Moon sign. This is the beginning of Sade Sati, where Saturn starts its slow approach toward the natal Moon.",
                effects = "The native may experience financial losses, expenditure on health, sleep disturbances, anxiety, and a sense of unease. There may be foreign travel or relocation. Expenses increase and savings decrease. The native may feel isolated or disconnected from their emotional foundation.",
                remedies = "Chant Hanuman Chalisa daily. Wear a blue sapphire (Neelam) after consulting an astrologer. Feed black sesame seeds to crows on Saturdays. Light a mustard oil lamp on Saturday evenings.",
                intensity = "Moderate"
            ),
            phase2 = SadeSatiPhase(
                phase = 2,
                phaseName = "Peak Phase (Madhya)",
                saturnHouse = 1,
                description = "Saturn transits the natal Moon sign itself. This is the most intense phase of Sade Sati, where Saturn directly impacts the mind and emotions.",
                effects = "The native may experience mental depression, emotional turmoil, health issues, relationship problems, and career challenges. The mind becomes heavy and negative thoughts dominate. However, this phase also brings deep introspection and spiritual growth. The native may face their deepest fears and emerge stronger.",
                remedies = "Visit Shani Shingnapur or any Saturn temple on Saturdays. Donate black cloth, iron, or mustard oil on Saturdays. Recite Shani Mantra 108 times daily. Practice meditation and yoga to calm the mind. Avoid alcohol and non-vegetarian food on Saturdays.",
                intensity = "High"
            ),
            phase3 = SadeSatiPhase(
                phase = 3,
                phaseName = "Setting Phase (Avarohana)",
                saturnHouse = 2,
                description = "Saturn transits the 2nd house from the Moon sign. This is the final phase of Sade Sati, where Saturn's influence begins to wane.",
                effects = "The native may experience financial recovery, family healing, and gradual improvement in health. The lessons learned during the peak phase begin to bear fruit. There may be some financial challenges still, but the overall trend is toward recovery and stability.",
                remedies = "Continue Saturn remedies from the peak phase. Practice gratitude and charity. Help the elderly and disabled. Visit Shani temples regularly. Maintain a disciplined lifestyle.",
                intensity = "Moderate to Low"
            ),
            overallDescription = "Sade Sati is Saturn's 7.5-year transit through the three signs centered on the natal Moon. It begins when Saturn enters the 12th house from Moon, peaks when Saturn transits the Moon sign, and ends when Saturn leaves the 2nd house from Moon. Despite its fearsome reputation, Sade Sati is ultimately a period of profound spiritual growth, maturity, and karmic reckoning. The challenges it brings are designed to strengthen the soul and prepare it for the next phase of life.",
            commonEffects = "Financial challenges, emotional intensity, health issues, career changes, relationship testing, spiritual growth, karmic lessons, maturity, and eventual wisdom. The effects vary greatly depending on Saturn's dignity, the native's karma, and other planetary influences in the chart.",
            generalRemedies = "Regular Saturn worship, charity to the needy, helping the elderly, wearing blue sapphire (after consultation), chanting Shani Mantra, visiting Saturn temples on Saturdays, and maintaining a disciplined and ethical lifestyle."
        )
    }

    fun getAllSadeSatiInterpretations(): Map<String, SadeSatiInterpretation> {
        return moonSigns.indices.associate { index ->
            moonSigns[index] to getSadeSatiInterpretation(index)
        }
    }

    fun isSaturnInSadeSatiRange(moonSignIndex: Int, saturnSignIndex: Int): Boolean {
        val house = getSaturnHouseFromMoon(moonSignIndex, saturnSignIndex)
        return house in 12..13 || house == 1 || house == 2
    }

    fun getCurrentSadeSatiPhase(moonSignIndex: Int, saturnSignIndex: Int): SadeSatiPhase? {
        val house = getSaturnHouseFromMoon(moonSignIndex, saturnSignIndex)
        return when (house) {
            12 -> getSadeSatiInterpretation(moonSignIndex).phase1
            1 -> getSadeSatiInterpretation(moonSignIndex).phase2
            2 -> getSadeSatiInterpretation(moonSignIndex).phase3
            else -> null
        }
    }
}
