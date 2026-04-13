package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import java.time.LocalDate
import java.time.Period
import kotlin.math.abs

/**
 * Eclipse and Timing Analysis
 * Eclipse detection and life chapter calculations based on planetary cycles
 */

// ═════════════════════════════════════════════════════════════════════════════
// ECLIPSE ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object EclipseAnalyzer {

    fun detectEnhancedEclipseBirth(chartData: NatalChartData, person: Person): EnhancedEclipseInfo? {
        val sun = chartData.planets.find { it.name.lowercase() == "sun" } ?: return null
        val moon = chartData.planets.find { it.name.lowercase() == "moon" } ?: return null

        val separation = calculateAngularSeparation(sun.longitude, moon.longitude)

        val isSolarEclipse = separation < 3.0
        val isLunarEclipse = abs(separation - 180.0) < 3.0
        val isNearSolar = separation < 15.0
        val isNearLunar = abs(separation - 180.0) < 15.0

        return when {
            isSolarEclipse -> buildEnhancedEclipseInfo(
                isEclipseBirth = true,
                eclipseType = "Solar",
                daysFromEclipse = 0.0
            )
            isLunarEclipse -> buildEnhancedEclipseInfo(
                isEclipseBirth = true,
                eclipseType = "Lunar",
                daysFromEclipse = 0.0
            )
            isNearSolar -> buildEnhancedEclipseInfo(
                isEclipseBirth = false,
                eclipseType = "Near Solar",
                daysFromEclipse = separation / 12.0
            )
            isNearLunar -> buildEnhancedEclipseInfo(
                isEclipseBirth = false,
                eclipseType = "Near Lunar",
                daysFromEclipse = abs(separation - 180.0) / 12.0
            )
            else -> buildEnhancedEclipseInfo(
                isEclipseBirth = false,
                eclipseType = "None",
                daysFromEclipse = -1.0
            )
        }
    }

    private fun buildEnhancedEclipseInfo(
        isEclipseBirth: Boolean,
        eclipseType: String,
        daysFromEclipse: Double
    ): EnhancedEclipseInfo {
        val baseInterpretation = when {
            isEclipseBirth && eclipseType == "Solar" ->
                "You were born during a Solar Eclipse — a powerful reset point. Major life events tend to happen near eclipse seasons for you. Your life path involves significant beginnings and endings."
            isEclipseBirth && eclipseType == "Lunar" ->
                "You were born during a Lunar Eclipse — relationships and emotions are heightened themes. Your life story involves dramatic completions and revelations, especially around eclipse times."
            eclipseType.startsWith("Near Solar") ->
                "Born near a New Moon — you carry the energy of fresh starts and new beginnings. Eclipse seasons still mark important transitions for you."
            eclipseType.startsWith("Near Lunar") ->
                "Born near a Full Moon — relationships and culmination points are significant. You may feel the impact of eclipses more than most people."
            else -> ""
        }

        val eclipseGuidance = if (isEclipseBirth) {
            EclipseGuidance(
                significantTransits = listOf(
                    "Events cluster around eclipse seasons (every 6 months)",
                    "Major life changes often happen within 7 days of an eclipse",
                    "Eclipses in your natal houses trigger significant developments"
                ),
                lifeEventPattern = when (eclipseType) {
                    "Solar" -> "Your life has distinct chapters with clear beginnings. You experience sudden new starts and fresh opportunities during eclipse seasons."
                    "Lunar" -> "Your relationships and emotional life go through dramatic cycles. People enter and exit your life around eclipse times."
                    else -> "Eclipse seasons mark important turning points in your life story."
                },
                eclipseSeasonAdvice = "Pay special attention to 2 weeks before and after eclipses. These are your power periods for major decisions, but also when unexpected events unfold. Track which houses the eclipses fall in for you."
            )
        } else null

        return EnhancedEclipseInfo(
            isEclipseBirth = isEclipseBirth,
            eclipseType = eclipseType,
            daysFromEclipse = daysFromEclipse,
            interpretation = baseInterpretation,
            eclipseGuidance = eclipseGuidance
        )
    }

    fun calculateAngularSeparation(long1: Double, long2: Double): Double {
        var diff = abs(long1 - long2)
        if (diff > 180) diff = 360 - diff
        return diff
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// LIFE CHAPTERS CALCULATOR
// ═════════════════════════════════════════════════════════════════════════════

object LifeChaptersCalculator {

    fun calculateLifeChapters(person: Person): List<LifeChapter> {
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
}
