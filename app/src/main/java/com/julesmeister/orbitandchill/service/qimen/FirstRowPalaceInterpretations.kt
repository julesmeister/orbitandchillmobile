package com.julesmeister.orbitandchill.service.qimen

/**
 * First row of Nine Palaces (positions 1-3)
 * Kan (North), Kun (Southwest), Zhen (East)
 */
object FirstRowPalaceInterpretations {

    fun getKanPalaceInterpretation() = PalaceInterpretation(
        position = 1,
        name = "Kan Palace (坎宫)",
        direction = "North (子位)",
        trigram = "☵ Kan (Water)",
        element = "Water",
        lifeDomain = "Career, Public Reputation, Ambition",
        whatItMeans = """
            The Kan Palace represents your career path, how you're perceived publicly, and your 
            fundamental life direction. This is your "outer" identity - what you show to the world.

            When your Day Master or significant stems appear here, career is a central theme in your 
            life. You're likely driven to achieve recognition and may find yourself in leadership 
            positions or public roles.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: You may feel constantly judged by others' expectations. Success 
            feels tied to public recognition. You might experience pressure to perform or achieve 
            visible results.

            Your approach: You likely pursue goals that others can see and validate. Achievement 
            means something tangible - titles, positions, awards. This can drive you far but can 
            also create stress from external validation.

            Relationships: Others may perceive you as ambitious or career-focused. Your professional 
            reputation significantly impacts your personal life.
        """.trimIndent(),
        strengths = """
            Natural leadership ability, drive for achievement, resilience in the face of 
            public challenges. You have the stamina to pursue long-term goals and can handle 
            competitive environments. Your reputation matters to you, which motivates quality work.
        """.trimIndent(),
        challenges = """
            May tie your self-worth too closely to external validation. There can be 
            fear of public failure or criticism. Work-life balance may be challenging as 
            career demands often take priority. Others might perceive you as overly ambitious.
        """.trimIndent(),
        advice = """
            Remember: Your worth isn't determined by public perception. Develop inner validation 
            by setting personal goals beyond external recognition. Balance career drive with 
            present-moment enjoyment. Your reputation follows authentic achievement, not just 
            visible success.
        """.trimIndent()
    )

    fun getKunPalaceInterpretation() = PalaceInterpretation(
        position = 2,
        name = "Kun Palace (坤宫)",
        direction = "Southwest (申位)",
        trigram = "☷ Kun (Earth)",
        element = "Earth",
        lifeDomain = "Resources, Health, Mother, Foundations",
        whatItMeans = """
            The Kun Palace represents your material resources, physical health, your 
            relationship with your mother (or mother figure), and your foundational security. 
            This is your "ground" - what supports you in life.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: Financial matters, physical comfort, and health are significant 
            themes. You may be focused on building security through material means or be 
            deeply aware of your physical body's needs.

            Your approach: You likely value stability and may be cautious with resources. 
            Health and body awareness are important - perhaps naturally or because you've had 
            to address issues.

            Relationships: Your relationship with your mother significantly shaped you. You may 
            give and receive nurturing through practical means (food, shelter, care). Mother 
            issues often connect to money issues.
        """.trimIndent(),
        strengths = """
            Strong connection to physical reality, practical wisdom about resources and 
            health. You know how to build lasting foundations. You have natural nurturing 
            ability and are often the one others turn to for practical support.
        """.trimIndent(),
        challenges = """
            May become overly focused on material security at the expense of other areas. 
            Health issues can arise from neglect or excess. Money worries may dominate mental 
            space. Can struggle with letting go of resources or control over foundations.
        """.trimIndent(),
        advice = """
            Remember: True security comes from within, not just from external resources. 
            Nurture your body as your primary resource. Your relationship with your mother 
            is a template for how you relate to all nurturing - work to heal where needed.
        """.trimIndent()
    )

    fun getZhenPalaceInterpretation() = PalaceInterpretation(
        position = 3,
        name = "Zhen Palace (震宫)",
        direction = "East (卯位)",
        trigram = "☳ Zhen (Thunder)",
        element = "Wood",
        lifeDomain = "Firstborn, Movement, Conflicts, Legal Matters",
        whatItMeans = """
            The Zhen Palace represents your relationship with firstborns (or first-generation 
            energy), movement and change, conflicts and disputes, and legal matters. This is 
            your "action" energy - initiating movement in your life.
        """.trimIndent(),
        howItAffectsYou = """
            In your daily life: Change is a frequent theme - you may move often, change jobs, 
            or have restless energy that needs physical outlet. Conflicts may arise regularly, 
            or you might be drawn to competitive situations.

            Your approach: You likely don't shy away from confrontation and may even seek 
            it to test yourself. Legal matters may have featured in your life - either 
            positively (winning cases) or negatively (stress from disputes).

            Relationships: If you have children, your relationship with the firstborn is 
            significant. You may also experience tension with elder siblings or authority 
            figures.
        """.trimIndent(),
        strengths = """
            Natural courage, ability to take initiative, not afraid of conflict when justified. 
            You have pioneering energy and can start new projects. Legal aptitude - you 
            understand rules and how to work within systems.
        """.trimIndent(),
        challenges = """
            May create unnecessary conflicts or attract legal challenges. Restlessness can 
            prevent completing projects. Firstborn relationships (if applicable) may have 
            been difficult. Can be impulsive without considering consequences.
        """.trimIndent(),
        advice = """
            Channel your initiating energy carefully - not every battle is worth fighting. 
            Use your courage for worthy causes. Legal matters: don't sign without careful 
            review. Your firstborn relationship needs attention if there are wounds.
        """.trimIndent()
    )
}