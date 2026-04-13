package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.NatalInsightsService
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.Period
import kotlin.math.abs

/**
 * Life Story Service - Extended natal insights with timeline view
 *
 * Synthesizes chart data into a comprehensive life narrative with:
 * - Eclipse birth detection
 * - Day/Night chart sect analysis (most positive/most challenging planets)
 * - Life chapters based on planetary cycles
 * - Extended insights from NatalInsightsService
 */
object LifeStoryService {

    data class LifeStoryResult(
        val natalInsights: NatalInsightsService.NatalInsights,
        val eclipseBirth: EclipseBirthInfo?,
        val chartSect: ChartSectInfo,
        val lifeChapters: List<LifeChapter>,
        val narrativeSummary: String,
        val lifeRole: LifeRoleSynthesis.LifeRole,
        val synthesizedThemes: List<LifeRoleSynthesis.SynthesizedTheme>
    )

    data class EclipseBirthInfo(
        val isEclipseBirth: Boolean,
        val eclipseType: String, // "Solar", "Lunar", "None"
        val daysFromEclipse: Double,
        val interpretation: String
    )

    data class ChartSectInfo(
        val isDayChart: Boolean,
        val mostPositivePlanet: String,
        val mostChallengingPlanet: String,
        val sectLight: String, // "Sun" or "Moon"
        val interpretation: String
    )

    data class LifeChapter(
        val age: Int,
        val title: String,
        val subtitle: String,
        val description: String,
        val theme: String,
        val planet: String,
        val isPast: Boolean,
        val isCurrent: Boolean,
        val isUpcoming: Boolean
    )

    fun analyzeLifeStory(chartData: NatalChartData, person: Person): LifeStoryResult {
        val natalInsights = NatalInsightsService.generateInsights(chartData)
        val eclipseBirth = detectEclipseBirth(chartData, person)
        val chartSect = analyzeChartSect(chartData)
        val lifeChapters = calculateLifeChapters(person)
        val narrativeSummary = buildNarrativeSummary(natalInsights, chartSect, eclipseBirth)
        
        // Generate Life Role Synthesis
        val lifeRole = LifeRoleSynthesis.synthesizeLifeRole(chartData, natalInsights, chartSect)
        val synthesizedThemes = LifeRoleSynthesis.findSynthesizedThemes(chartData, natalInsights, chartSect)

        return LifeStoryResult(
            natalInsights = natalInsights,
            eclipseBirth = eclipseBirth,
            chartSect = chartSect,
            lifeChapters = lifeChapters,
            narrativeSummary = narrativeSummary,
            lifeRole = lifeRole,
            synthesizedThemes = synthesizedThemes
        )
    }

    /**
     * Detect if the person was born during or near an eclipse
     * Eclipses happen within 24 hours of a new moon (solar) or full moon (lunar)
     */
    private fun detectEclipseBirth(chartData: NatalChartData, person: Person): EclipseBirthInfo? {
        val sun = chartData.planets.find { it.name.lowercase() == "sun" } ?: return null
        val moon = chartData.planets.find { it.name.lowercase() == "moon" } ?: return null

        // Calculate angular separation between Sun and Moon
        val separation = calculateAngularSeparation(sun.longitude, moon.longitude)

        // Solar eclipse: Moon conjunct Sun (within ~2 degrees during eclipse season)
        // Lunar eclipse: Moon opposite Sun (within ~2 degrees during eclipse season)
        val isSolarEclipse = separation < 3.0
        val isLunarEclipse = abs(separation - 180.0) < 3.0

        return when {
            isSolarEclipse -> EclipseBirthInfo(
                isEclipseBirth = true,
                eclipseType = "Solar",
                daysFromEclipse = 0.0,
                interpretation = "You were born during a Solar Eclipse — a powerful reset point. Major life events tend to happen near eclipse seasons for you. Your life path involves significant beginnings and endings."
            )
            isLunarEclipse -> EclipseBirthInfo(
                isEclipseBirth = true,
                eclipseType = "Lunar",
                daysFromEclipse = 0.0,
                interpretation = "You were born during a Lunar Eclipse — relationships and emotions are heightened themes. Your life story involves dramatic completions and revelations, especially around eclipse times."
            )
            separation < 15.0 -> EclipseBirthInfo(
                isEclipseBirth = false,
                eclipseType = "Near Solar",
                daysFromEclipse = separation / 12.0, // Approximate
                interpretation = "Born near a New Moon — you carry the energy of fresh starts and new beginnings. Eclipse seasons still mark important transitions for you."
            )
            abs(separation - 180.0) < 15.0 -> EclipseBirthInfo(
                isEclipseBirth = false,
                eclipseType = "Near Lunar",
                daysFromEclipse = abs(separation - 180.0) / 12.0,
                interpretation = "Born near a Full Moon — relationships and culmination points are significant. You may feel the impact of eclipses more than most people."
            )
            else -> EclipseBirthInfo(
                isEclipseBirth = false,
                eclipseType = "None",
                daysFromEclipse = -1.0,
                interpretation = ""
            )
        }
    }

    /**
     * Analyze chart sect (day vs night) - Hellenistic technique
     * Determines most positive and challenging planets based on chart type
     */
    private fun analyzeChartSect(chartData: NatalChartData): ChartSectInfo {
        val sun = chartData.planets.find { it.name.lowercase() == "sun" }
        val isDayChart = sun?.let { it.house in 7..12 } ?: true

        val sectLight = if (isDayChart) "Sun" else "Moon"

        // Traditional sect rulership:
        // Day chart: Jupiter is most positive, Mars is most challenging
        // Night chart: Venus is most positive, Saturn is most challenging
        val (mostPositive, mostChallenging) = if (isDayChart) {
            "Jupiter" to "Mars"
        } else {
            "Venus" to "Saturn"
        }

        val interpretation = if (isDayChart) {
            "Day Chart: The Sun is above the horizon. Jupiter becomes your greatest ally — " +
            "wherever Jupiter is placed, you find natural luck and growth. Mars is your challenge — " +
            "it shows where you may act impulsively or face conflicts."
        } else {
            "Night Chart: The Sun is below the horizon. Venus becomes your greatest ally — " +
            "wherever Venus is placed, you find harmony and attraction. Saturn is your challenge — " +
            "it shows where you face restrictions or need to build slowly."
        }

        return ChartSectInfo(
            isDayChart = isDayChart,
            mostPositivePlanet = mostPositive,
            mostChallengingPlanet = mostChallenging,
            sectLight = sectLight,
            interpretation = interpretation
        )
    }

    /**
     * Calculate major life chapters based on planetary cycles
     */
    private fun calculateLifeChapters(person: Person): List<LifeChapter> {
        val birthDate = person.birthDateTime.toLocalDate()
        val today = LocalDate.now()
        val currentAge = Period.between(birthDate, today).years

        val chapters = mutableListOf<LifeChapter>()

        // Jupiter Return every 12 years
        val jupiterAges = listOf(12, 24, 36, 48, 60, 72, 84)
        jupiterAges.forEach { age ->
            chapters.add(createChapter(
                age = age,
                title = "Jupiter Return",
                subtitle = "Expansion & Growth",
                description = "Every 12 years, Jupiter returns to its birth position, bringing opportunities for growth, expansion, and new horizons.",
                theme = "New opportunities, wisdom gained, faith tested and renewed",
                planet = "Jupiter",
                currentAge = currentAge
            ))
        }

        // Saturn Return at 29-30 and 58-59
        chapters.add(createChapter(
            age = 29,
            title = "First Saturn Return",
            subtitle = "Becoming An Adult",
            description = "The most significant coming-of-age transit. You shed what no longer fits and step into authentic adulthood.",
            theme = "Maturity, responsibility, letting go of outdated structures",
            planet = "Saturn",
            currentAge = currentAge
        ))

        chapters.add(createChapter(
            age = 59,
            title = "Second Saturn Return",
            subtitle = "Legacy & Authority",
            description = "A time to assess what you've built and what wisdom you'll leave behind. Often a career or life direction shift.",
            theme = "Mastery, legacy, stepping into elder wisdom",
            planet = "Saturn",
            currentAge = currentAge
        ))

        // Uranus Opposition at 42-44
        chapters.add(createChapter(
            age = 42,
            title = "Uranus Opposition",
            subtitle = "The Midlife Awakening",
            description = "Uranus opposes its birth position, often bringing sudden changes, awakenings, and a desire for authenticity.",
            theme = "Breaking free, unexpected changes, reclaiming individuality",
            planet = "Uranus",
            currentAge = currentAge
        ))

        // Nodal Return at 18-19 and 37-38
        chapters.add(createChapter(
            age = 19,
            title = "Nodal Return",
            subtitle = "Finding Your Path",
            description = "The North Node returns to its birth position, highlighting your soul's purpose and life direction.",
            theme = "Purpose, destiny, stepping into your calling",
            planet = "Nodes",
            currentAge = currentAge
        ))

        chapters.add(createChapter(
            age = 38,
            title = "Nodal Return",
            subtitle = "Purpose Realignment",
            description = "A second nodal return often brings a deeper commitment to your life's true direction.",
            theme = "Deepening purpose, alignment with soul mission",
            planet = "Nodes",
            currentAge = currentAge
        ))

        // Chiron Return at 50-51
        chapters.add(createChapter(
            age = 50,
            title = "Chiron Return",
            subtitle = "The Wounded Healer",
            description = "Chiron returns to its birth position, offering the opportunity to heal core wounds and become a mentor to others.",
            theme = "Healing, wisdom from wounds, becoming the healer",
            planet = "Chiron",
            currentAge = currentAge
        ))

        return chapters.sortedBy { it.age }
    }

    private fun createChapter(
        age: Int,
        title: String,
        subtitle: String,
        description: String,
        theme: String,
        planet: String,
        currentAge: Int
    ): LifeChapter {
        val isPast = age < currentAge
        val isCurrent = when {
            // Consider "current" if within 2 years of the age
            planet == "Jupiter" -> abs(age - currentAge) <= 1
            planet == "Saturn" -> abs(age - currentAge) <= 2
            planet == "Uranus" -> abs(age - currentAge) <= 3
            else -> abs(age - currentAge) <= 1
        }
        val isUpcoming = age > currentAge && (age - currentAge) <= 5

        return LifeChapter(
            age = age,
            title = title,
            subtitle = subtitle,
            description = description,
            theme = theme,
            planet = planet,
            isPast = isPast,
            isCurrent = isCurrent,
            isUpcoming = isUpcoming
        )
    }

    private fun buildNarrativeSummary(
        insights: NatalInsightsService.NatalInsights,
        chartSect: ChartSectInfo,
        eclipseBirth: EclipseBirthInfo?
    ): String {
        val parts = mutableListOf<String>()

        // Chart ruler foundation
        insights.chartRuler?.let { ruler ->
            parts.add("Your life story is shaped by ${ruler.rulerDisplayName} as your chart ruler, placed in House ${ruler.rulerHouse}.")
        }

        // Sect influence
        parts.add(chartSect.interpretation)

        // Eclipse significance
        eclipseBirth?.let { eclipse ->
            if (eclipse.isEclipseBirth) {
                parts.add(eclipse.interpretation)
            }
        }

        // Dominant element
        val dominant = insights.elementBalance.dominant
        parts.add("With $dominant as your dominant element, you naturally express yourself through ${getElementMode(dominant)}.")

        return parts.joinToString(" ")
    }

    private fun getElementMode(element: String): String {
        return when (element) {
            "Fire" -> "passion, inspiration, and visible action"
            "Earth" -> "practical achievement, stability, and tangible results"
            "Air" -> "intellectual exploration, communication, and social connection"
            "Water" -> "emotional depth, intuition, and meaningful relationships"
            else -> "balanced adaptability"
        }
    }

    private fun calculateAngularSeparation(long1: Double, long2: Double): Double {
        var diff = abs(long1 - long2)
        if (diff > 180) diff = 360 - diff
        return diff
    }
}
