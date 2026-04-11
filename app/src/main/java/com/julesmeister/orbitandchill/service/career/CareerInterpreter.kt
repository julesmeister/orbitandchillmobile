package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.service.CAREER_HOUSE_THEMES
import com.julesmeister.orbitandchill.service.HOUSE_THEMES
import com.julesmeister.orbitandchill.service.career.CareerConstants.CAREER_DESCRIPTIONS
import com.julesmeister.orbitandchill.service.career.CareerConstants.SIGN_FLAVORS
import com.julesmeister.orbitandchill.service.career.CareerConstants.SIGN_STRENGTHS
import com.julesmeister.orbitandchill.service.career.CareerConstants.SIGN_DEVELOPMENT
import com.julesmeister.orbitandchill.service.career.CareerWorkStyleConstants.WORK_STYLES
import com.julesmeister.orbitandchill.service.career.CareerConstants.PLANET_CAREER_KEYWORDS
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import kotlin.math.roundToInt

internal object CareerInterpreter {

    fun buildHouseInterpretation(
        houseNumber: Int,
        sign: String,
        element: String,
        planets: List<com.julesmeister.orbitandchill.data.PlanetPosition>
    ): String {
        val baseTheme = CAREER_HOUSE_THEMES[houseNumber] ?: "Unknown house"
        val signFlavor = SIGN_FLAVORS[sign] ?: "approached naturally"

        val planetInfluence = if (planets.isEmpty()) {
            "No planets here suggest this area flows without dramatic emphasis."
        } else {
            val planetNames = planets.joinToString(" and ") { it.name }
            val planetCount = if (planets.size == 1) "planet" else "planets"
            "With $planetNames in this house, there's significant energy here — these $planetCount actively shape your approach."
        }

        return "$baseTheme. This area is $signFlavor. $planetInfluence"
    }

    fun buildCareerRulerInterpretation(
        traditionalRuler: String,
        modernRuler: String,
        mcSign: String,
        rulerHouse: Int,
        rulerSign: String,
        rulerElement: String
    ): String {
        val houseTheme = HOUSE_THEMES.getOrNull(rulerHouse - 1) ?: "your life path"

        val rulerDescription = if (traditionalRuler == modernRuler) {
            "Your career ruler is $traditionalRuler (ruling $mcSign), placed in the ${rulerHouse}${getOrdinalSuffix(rulerHouse)} house of $houseTheme."
        } else {
            "Your career ruler is $traditionalRuler traditionally, $modernRuler modernly (ruling $mcSign), placed in the ${rulerHouse}${getOrdinalSuffix(rulerHouse)} house of $houseTheme."
        }

        val careerKeywords = PLANET_CAREER_KEYWORDS[modernRuler] ?: PLANET_CAREER_KEYWORDS[traditionalRuler]
        val keywordsText = careerKeywords?.let { "Career paths connected to $modernRuler include: ${it.joinToString(", ")}." } ?: ""

        return "$rulerDescription This brings $rulerElement energy to your public vocation. $keywordsText"
    }

    fun buildClusterDescription(house: Int, planets: List<String>): String {
        val houseFocus = when (house) {
            1 -> "personal identity"
            2 -> "financial and material resources"
            3 -> "communication and skills"
            4 -> "foundations and roots"
            5 -> "creativity and self-expression"
            6 -> "daily work and health"
            7 -> "partnerships"
            8 -> "transformation and resources"
            9 -> "higher learning and vision"
            10 -> "career and public status — this is highly significant"
            11 -> "community and networks"
            12 -> "behind-the-scenes and spiritual work"
            else -> "life experience"
        }

        val planetText = planets.joinToString(", ")
        return "A stellium with $planetText concentrated in the ${house}${getOrdinalSuffix(house)} house creates intense focus on $houseFocus. This concentration drives much of your professional energy."
    }

    fun getElementalCareerImplication(dominantElement: String): String {
        return when (dominantElement) {
            "Fire" -> "You thrive in dynamic, visible roles where initiative and leadership are valued. High energy, competitive environments suit you best."
            "Earth" -> "You excel in stable, results-oriented settings where tangible outcomes matter. Structured environments with clear goals are ideal."
            "Air" -> "You shine in intellectually stimulating roles with variety and social interaction. Communication, strategy, and networking are your strengths."
            "Water" -> "You need emotionally meaningful work that connects you to others. Roles involving care, creativity, or depth of understanding fulfill you."
            else -> "Balanced elemental energy gives you adaptability across various career types."
        }
    }

    fun getElementCareerSummary(element: String): String {
        return when (element) {
            "Fire" -> "roles offering visibility, challenge, and opportunities to lead"
            "Earth" -> "positions providing stability, tangible results, and steady growth"
            "Air" -> "careers involving communication, ideas, and intellectual exchange"
            "Water" -> "work that connects you emotionally and serves others deeply"
            else -> "diverse professional experiences"
        }
    }

    fun getWorkStyleDescription(primaryStyle: String): String {
        return WORK_STYLES[primaryStyle]?.description
            ?: "You adapt your style to the situation, drawing on multiple strengths as needed."
    }

    fun getWorkStyleRoles(primaryStyle: String): List<String> {
        return WORK_STYLES[primaryStyle]?.idealRoles
            ?: listOf("Generalist", "Coordinator", "Facilitator")
    }

    fun buildSummary(
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile
    ): String {
        return "Your career path is shaped by ${house10.sign} energy in your 10th house. ${careerRuler.modernRuler}, your career ruler, is in ${careerRuler.rulerSign} (${careerRuler.rulerElement}), adding ${careerRuler.rulerElement} qualities to your public vocation. " +
               "As a ${elementalProfile.dominantElement}-dominant individual, you naturally gravitate toward ${getElementCareerSummary(elementalProfile.dominantElement)}. " +
               "Your public reputation builds through ${SIGN_STRENGTHS[house10.sign] ?: "natural talents"}."
    }

    fun buildStrengths(
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile,
        clusters: List<PlanetaryCluster>
    ): List<String> {
        val strengths = mutableListOf<String>()

        when (elementalProfile.dominantElement) {
            "Fire" -> {
                strengths.add("Natural confidence and ability to inspire others")
                strengths.add("High energy and enthusiasm for new challenges")
            }
            "Earth" -> {
                strengths.add("Reliability and ability to deliver consistent results")
                strengths.add("Practical wisdom and resource management skills")
            }
            "Air" -> {
                strengths.add("Intellectual agility and communication excellence")
                strengths.add("Networking abilities and strategic thinking")
            }
            "Water" -> {
                strengths.add("Emotional intelligence and deep empathy")
                strengths.add("Creative intuition and adaptive sensitivity")
            }
        }

        val rulerStrengths = when (careerRuler.modernRuler) {
            "Sun" -> listOf("Natural leadership presence", "Ability to shine in public roles")
            "Moon" -> listOf("Strong intuition about public needs", "Nurturing professional relationships")
            "Mercury" -> listOf("Excellent communication skills", "Versatility across different roles")
            "Venus" -> listOf("Artistic sensibility and diplomacy", "Creating harmony in work environments")
            "Mars" -> listOf("Drive to achieve ambitious goals", "Courage to take initiative")
            "Jupiter" -> listOf("Big-picture vision and optimism", "Ability to mentor and expand others")
            "Saturn" -> listOf("Exceptional discipline and work ethic", "Building lasting structures")
            "Uranus" -> listOf("Innovative problem-solving", "Embracing change and technology")
            "Neptune" -> listOf("Creative imagination", "Spiritual connection to work")
            "Pluto" -> listOf("Transformational impact", "Handling crisis and depth with skill")
            else -> emptyList()
        }
        strengths.addAll(rulerStrengths)

        clusters.firstOrNull()?.let { cluster ->
            strengths.add("Concentrated focus in ${cluster.house}${getOrdinalSuffix(cluster.house)} house matters")
        }

        return strengths.take(5)
    }

    fun buildChallenges(
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile
    ): List<String> {
        val challenges = mutableListOf<String>()

        when (elementalProfile.dominantElement) {
            "Fire" -> {
                challenges.add("May need to develop patience for long-term projects")
                challenges.add("Can come across as overly dominant or impulsive")
            }
            "Earth" -> {
                challenges.add("May resist necessary change or innovation")
                challenges.add("Can become overly focused on material security")
            }
            "Air" -> {
                challenges.add("May struggle with emotional aspects of leadership")
                challenges.add("Can become scattered across too many interests")
            }
            "Water" -> {
                challenges.add("May absorb workplace stress too deeply")
                challenges.add("Can struggle with boundaries in professional settings")
            }
        }

        val rulerChallenges = when (careerRuler.modernRuler) {
            "Sun" -> listOf("Need for recognition may create dependency on external validation")
            "Moon" -> listOf("Emotional sensitivity to professional criticism")
            "Mercury" -> listOf("Tendency to overthink or spread focus too thin")
            "Venus" -> listOf("May prioritize harmony over necessary difficult decisions")
            "Mars" -> listOf("Competitive drive could create workplace conflicts")
            "Jupiter" -> listOf("May overcommit or take on more than manageable")
            "Saturn" -> listOf("Tendency toward workaholism or excessive caution")
            "Uranus" -> listOf("Restlessness with routine may limit mastery")
            "Neptune" -> listOf("Difficulty with practical boundaries or financial clarity")
            "Pluto" -> listOf("May experience power struggles or intense professional transformations")
            else -> emptyList()
        }
        challenges.addAll(rulerChallenges.take(1))

        return challenges.take(3)
    }

    fun buildActionSteps(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis
    ): List<String> {
        return listOf(
            "Develop your ${house10.sign} strengths: ${SIGN_DEVELOPMENT[house10.sign] ?: "develop your natural talents"}",
            "Leverage ${careerRuler.modernRuler} energy through activities ruled by this planet",
            "Build financial foundations (2nd house in ${house2.sign}) to support career growth",
            "Refine daily routines (6th house in ${house6.sign}) for professional effectiveness",
            "Honor your ${elementalBalanceToAction(careerRuler.rulerElement)} nature in career choices"
        )
    }

    private fun elementalBalanceToAction(element: String): String {
        return when (element) {
            "Fire" -> "action-oriented, visible"
            "Earth" -> "steady, results-focused"
            "Air" -> "intellectually engaging"
            "Water" -> "emotionally meaningful"
            else -> "balanced"
        }
    }

    // NEW: Build Timing Layer interpretation - simplified, actionable language
    fun buildTimingSummary(saturnReturn: SaturnReturnStatus, jupiterReturn: JupiterReturnStatus): String {
        val phaseDescription = when (saturnReturn.careerPhase) {
            "Pre-Mastery" -> "Best career move right now: Try different jobs and build skills. Age 29 is when you'll want to pick a clear direction."
            "Mastery Building" -> "Best career move right now: Commit to one path and stick with it. You're building real expertise."
            "Established Authority" -> "Best career move right now: You're at peak career strength. Use your experience to level up or mentor others."
            "Legacy Phase" -> "Best career move right now: Focus on teaching what you know and building something that lasts."
            else -> "Best career move: Follow your natural growth cycle—explore early, commit later."
        }

        val jupiterText = if (jupiterReturn.yearsUntilNext < 2) {
            " Big opportunity window opening soon—watch for chances to expand."
        } else ""

        return "$phaseDescription$jupiterText"
    }

    fun buildSaturnReturnInterpretation(saturnReturn: SaturnReturnStatus): String {
        return if (saturnReturn.hasOccurred) {
            "By age 29, you went from figuring things out to knowing what you're doing. The hard stuff you dealt with early on? That's now what you're best at. Your next major growth phase hits at age ${saturnReturn.nextReturnAge}."
        } else {
            "Age 29 is your career checkpoint. Before then: explore different paths and try things out. After 29: pick your direction and go deep."
        }
    }

    fun buildJupiterReturnInterpretation(jupiterReturn: JupiterReturnStatus): String {
        return "Every 12 years brings a major career growth spurt. Your last one at age ${jupiterReturn.lastReturnAge} shaped where you are now. Your next big opportunity window opens at age ${jupiterReturn.nextReturnAge}."
    }

    // NEW: Build Moon Career interpretation - simplified, practical language
    fun buildMoonCareerInterpretation(moonCareer: MoonCareerAnalysis): String {
        val normalizedSign = moonCareer.moonSign.replaceFirstChar { it.uppercase() }
        val moonData = CareerAstrologyConstants.MOON_CAREER_INTERPRETATIONS[normalizedSign]
            ?: return "To stay happy at work, you need the right environment. Check the details below."

        return "What keeps you happy at work: ${moonData.emotionalNeeds} Look for jobs that offer ${moonData.workEnvironment.lowercase()}."
    }

    fun getMoonBurnoutRisks(moonSign: String): List<String> {
        val normalizedSign = moonSign.replaceFirstChar { it.uppercase() }
        return CareerAstrologyConstants.MOON_CAREER_INTERPRETATIONS[normalizedSign]?.burnoutRisks
            ?: listOf("Unmet emotional needs", "Lack of work-life balance")
    }

    fun getMoonIdealAtmosphere(moonSign: String): String {
        val normalizedSign = moonSign.replaceFirstChar { it.uppercase() }
        return CareerAstrologyConstants.MOON_CAREER_INTERPRETATIONS[normalizedSign]?.idealAtmosphere
            ?: "Balanced work environment"
    }

    // NEW: Build Saturn Analysis interpretation - simplified, actionable
    fun buildSaturnInterpretation(saturnAnalysis: SaturnAnalysis): String {
        val saturnData = CareerAstrologyConstants.SATURN_HOUSE_CAREER_THEMES[saturnAnalysis.saturnHouse]
            ?: return "The area where you struggled early in your career becomes what you're best at later."

        return "Your career strength pattern: Early on, you probably felt ${saturnData.earlyObstacle.lowercase()} But stick with it—by around age ${saturnData.ageOfMastery}, this becomes what you're known for being great at. ${saturnData.trajectory}"
    }

    fun getSaturnMasteryZone(saturnHouse: Int): String {
        return CareerAstrologyConstants.SATURN_HOUSE_CAREER_THEMES[saturnHouse]?.masteryZone
            ?: "Building expertise through disciplined effort"
    }

    // NEW: Build 11th House interpretation - simplified for modern careers
    fun buildHouse11Interpretation(house11: House11Analysis): String {
        val normalizedSign = house11.sign.replaceFirstChar { it.uppercase() }
        val house11Data = CareerAstrologyConstants.HOUSE11_CAREER_THEMES[normalizedSign]
            ?: return "Your audience and network play a big role in your career success."

        val planetsText = if (house11.planetsInHouse.isNotEmpty()) {
            " You have extra energy for connecting with people."
        } else ""

        return "Your natural crowd: ${house11Data.audience}$planetsText The best way to build your career is through ${house11Data.engagement.lowercase()}"
    }

    fun getHouse11Audience(sign: String): String {
        val normalizedSign = sign.replaceFirstChar { it.uppercase() }
        return CareerAstrologyConstants.HOUSE11_CAREER_THEMES[normalizedSign]?.audience
            ?: "Diverse community seeking your unique contribution"
    }

    fun getHouse11ModernRelevance(sign: String): String {
        val normalizedSign = sign.replaceFirstChar { it.uppercase() }
        return CareerAstrologyConstants.HOUSE11_CAREER_THEMES[normalizedSign]?.modernRelevance
            ?: "Applicable to modern career paths"
    }

    fun getHouse11Platform(sign: String): String {
        val normalizedSign = sign.replaceFirstChar { it.uppercase() }
        return CareerAstrologyConstants.HOUSE11_CAREER_THEMES[normalizedSign]?.platform
            ?: "Building authentic connections with your community"
    }

    fun getHouse11Engagement(sign: String): String {
        val normalizedSign = sign.replaceFirstChar { it.uppercase() }
        return CareerAstrologyConstants.HOUSE11_CAREER_THEMES[normalizedSign]?.engagement
            ?: "Genuine interaction that builds lasting relationships"
    }

    // NEW: Build Part of Fortune Career interpretation - simplified
    fun buildPartOfFortuneInterpretation(pof: PartOfFortuneCareer): String {
        val houseMeaning = CareerAstrologyConstants.PART_OF_FORTUNE_HOUSE_CAREER[pof.house]
            ?: "Your natural talents lead to career success"

        return "Where you'll find career success: $houseMeaning"
    }

    // NEW: Build Jupiter Career interpretation - Tier 2 (or Tier 1 if MC ruler)
    fun buildJupiterInterpretation(jupiter: JupiterCareerAnalysis): String {
        val tierText = if (jupiter.isCareerRuler) {
            "Jupiter is your Career Ruler (MC in Sagittarius or Pisces) - this makes it a Tier 1 priority. "
        } else {
            "Tier 2 indicator: Jupiter's house placement adds depth to your career analysis. "
        }

        val houseData = CareerAstrologyConstants.JUPITER_HOUSE_CAREER_THEMES[jupiter.jupiterHouse]
        val keyInsight = houseData?.keyInsight
            ?: "Jupiter brings growth and expansion to this area of your career"

        val timingText = if (jupiter.jupiterReturnStatus.yearsUntilNext < 2) {
            val yearsInt = jupiter.jupiterReturnStatus.yearsUntilNext.toInt()
            val yearsText = if (yearsInt == 1) "1 year" else "$yearsInt years"
            " Major career opportunity coming in $yearsText with your next Jupiter Return."
        } else ""

        return "$tierText${jupiter.houseInterpretation} $keyInsight$timingText"
    }

    fun getJupiterKeyInsight(jupiterHouse: Int): String {
        return CareerAstrologyConstants.JUPITER_HOUSE_CAREER_THEMES[jupiterHouse]?.keyInsight
            ?: "Growth comes through expansion and taking calculated risks"
    }

    fun getPartOfFortuneFortuneArea(house: Int): String {
        return when (house) {
            1 -> "self-directed leadership and personal branding"
            2 -> "financial management and building resources"
            3 -> "communication, teaching, and information sharing"
            4 -> "real estate, home-based work, and security"
            5 -> "creative expression, entertainment, and joy"
            6 -> "systematic work, health, and service"
            7 -> "partnerships and one-on-one relationships"
            8 -> "managing shared resources and transformation"
            9 -> "teaching, publishing, and international connections"
            10 -> "public career success and leadership"
            11 -> "networks, communities, and humanitarian goals"
            12 -> "behind-the-scenes work and spiritual service"
            else -> "your natural talents"
        }
    }
}
