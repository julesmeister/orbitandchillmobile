package com.julesmeister.orbitandchill.service.career

internal object CareerWorkStyleConstants {

    val WORK_STYLES = mapOf(
        "Initiator" to WorkStyle(
            description = "You excel at starting projects, taking risks, and inspiring others to action. Fast-paced environments where you can lead and create energize you.",
            idealRoles = listOf("Founder", "Director", "Sales Lead", "Project Initiator", "Team Captain")
        ),
        "Builder" to WorkStyle(
            description = "You thrive when creating tangible results through steady effort. Reliable, patient, and methodical, you're the foundation others depend on.",
            idealRoles = listOf("Operations Manager", "Financial Analyst", "Engineer", "Quality Assurance", "Project Manager")
        ),
        "Thinker" to WorkStyle(
            description = "Your mind is your greatest asset. You need intellectual stimulation, variety, and opportunities to solve complex problems through analysis.",
            idealRoles = listOf("Strategist", "Consultant", "Developer", "Writer", "Researcher")
        ),
        "Nurturer" to WorkStyle(
            description = "You work best when emotionally connected to your purpose. Creating meaning, supporting others, and working with depth fulfills you.",
            idealRoles = listOf("Counselor", "HR Specialist", "Caregiver", "Artist", "Healer")
        ),
        "Adapter" to WorkStyle(
            description = "You adapt your style to the situation, drawing on multiple strengths as needed.",
            idealRoles = listOf("Generalist", "Coordinator", "Facilitator")
        )
    )

    data class WorkStyle(
        val description: String,
        val idealRoles: List<String>
    )

    // Sign Work Preferences - Signs that prefer flexible/non-traditional work vs structured/traditional
    val SIGN_WORK_PREFERENCES = mapOf(
        // Signs that HATE rigid 9-5, routine, micromanagement
        "Aries" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs freedom, hates routine"
        ),
        "Taurus" to SignWorkPreference(
            prefersFlexible = false,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs stability, predictability"
        ),
        "Gemini" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs variety, hates same routine"
        ),
        "Cancer" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs emotional connection, gentle environment"
        ),
        "Leo" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs creativity, recognition, hates being invisible"
        ),
        "Virgo" to SignWorkPreference(
            prefersFlexible = false,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs structure, clear expectations"
        ),
        "Libra" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs collaboration, balanced environment"
        ),
        "Scorpio" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs autonomy, depth, hates superficial work"
        ),
        "Sagittarius" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs freedom to explore, hates being trapped"
        ),
        "Capricorn" to SignWorkPreference(
            prefersFlexible = false,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs structure, hierarchy, clear advancement"
        ),
        "Aquarius" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs innovation, hates conformity and rigid rules"
        ),
        "Pisces" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = false,
            description = "needs creative freedom, hates harsh environments"
        )
    )

    data class SignWorkPreference(
        val prefersFlexible: Boolean,
        val prefersIndependence: Boolean,
        val hatesRoutine: Boolean,
        val hatesMicromanagement: Boolean,
        val description: String,
        val strugglesWithDetails: Boolean = false,
        val needsBigPicture: Boolean = false,
        val avoidsConflict: Boolean = false,
        val needsCooperation: Boolean = false,
        val dislikesCompetition: Boolean = false
    )

    // MERCURY Sign Work Preferences - How you think, communicate, process information
    val MERCURY_WORK_PREFERENCES = mapOf(
        "Aries" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "fast, decisive thinking—hates over-analysis",
            strugglesWithDetails = true, needsBigPicture = true
        ),
        "Taurus" to SignWorkPreference(
            prefersFlexible = false, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "slow, thorough thinking—needs time to process",
            strugglesWithDetails = false, needsBigPicture = false
        ),
        "Gemini" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = true, hatesMicromanagement = false,
            description = "quick, varied thinking—hates focusing on one thing",
            strugglesWithDetails = true, needsBigPicture = true
        ),
        "Cancer" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "intuitive, emotional thinking—connects dots via feeling",
            strugglesWithDetails = false, needsBigPicture = true
        ),
        "Leo" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "confident, creative thinking—hates being second-guessed",
            strugglesWithDetails = true, needsBigPicture = true
        ),
        "Virgo" to SignWorkPreference(
            prefersFlexible = false, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "analytical, detailed thinking—excels at precision",
            strugglesWithDetails = false, needsBigPicture = false
        ),
        "Libra" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "balanced, diplomatic thinking—hates rushed decisions",
            strugglesWithDetails = false, needsBigPicture = true
        ),
        "Scorpio" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "deep, investigative thinking—sees hidden patterns",
            strugglesWithDetails = false, needsBigPicture = true
        ),
        "Sagittarius" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = true, hatesMicromanagement = false,
            description = "broad, philosophical thinking—hates nitty-gritty details",
            strugglesWithDetails = true, needsBigPicture = true
        ),
        "Capricorn" to SignWorkPreference(
            prefersFlexible = false, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "structured, practical thinking—systematic approach",
            strugglesWithDetails = false, needsBigPicture = false
        ),
        "Aquarius" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = true, hatesMicromanagement = false,
            description = "innovative, unconventional thinking—connects unusual ideas",
            strugglesWithDetails = true, needsBigPicture = true
        ),
        "Pisces" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "imaginative, holistic thinking—sees the whole picture",
            strugglesWithDetails = true, needsBigPicture = true
        )
    )

    // MARS Sign Work Preferences - Drive, competitiveness, conflict style
    val MARS_WORK_PREFERENCES = mapOf(
        "Aries" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "competitive, direct drive—thrives on challenge",
            avoidsConflict = false, needsCooperation = false, dislikesCompetition = false
        ),
        "Taurus" to SignWorkPreference(
            prefersFlexible = false, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "steady, persistent drive—slow but unstoppable",
            avoidsConflict = true, needsCooperation = true, dislikesCompetition = true
        ),
        "Gemini" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = true, hatesMicromanagement = false,
            description = "versatile, scattered drive—many projects at once",
            avoidsConflict = true, needsCooperation = true, dislikesCompetition = false
        ),
        "Cancer" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "defensive, protective drive—indirect approach",
            avoidsConflict = true, needsCooperation = true, dislikesCompetition = true
        ),
        "Leo" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "confident, dramatic drive—wants to be best",
            avoidsConflict = false, needsCooperation = false, dislikesCompetition = false
        ),
        "Virgo" to SignWorkPreference(
            prefersFlexible = false, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "efficient, service-oriented drive—works behind scenes",
            avoidsConflict = true, needsCooperation = true, dislikesCompetition = true
        ),
        "Libra" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "diplomatic, balanced drive—hates confrontation",
            avoidsConflict = true, needsCooperation = true, dislikesCompetition = true
        ),
        "Scorpio" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "intense, strategic drive—plays to win",
            avoidsConflict = false, needsCooperation = false, dislikesCompetition = false
        ),
        "Sagittarius" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = true, hatesMicromanagement = false,
            description = "adventurous, expansive drive—hates restrictions",
            avoidsConflict = false, needsCooperation = false, dislikesCompetition = false
        ),
        "Capricorn" to SignWorkPreference(
            prefersFlexible = false, prefersIndependence = false, hatesRoutine = false, hatesMicromanagement = false,
            description = "ambitious, disciplined drive—plays the long game",
            avoidsConflict = true, needsCooperation = false, dislikesCompetition = false
        ),
        "Aquarius" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = true, hatesMicromanagement = false,
            description = "unconventional, idealistic drive—rebels against norms",
            avoidsConflict = false, needsCooperation = true, dislikesCompetition = false
        ),
        "Pisces" to SignWorkPreference(
            prefersFlexible = true, prefersIndependence = true, hatesRoutine = false, hatesMicromanagement = false,
            description = "gentle, indirect drive—avoids confrontation",
            avoidsConflict = true, needsCooperation = true, dislikesCompetition = true
        )
    )
}
