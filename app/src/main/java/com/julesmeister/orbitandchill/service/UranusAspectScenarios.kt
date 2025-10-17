package com.julesmeister.orbitandchill.service

/**
 * Uranus Aspect Scenarios
 *
 * Contains real-world scenario examples for Uranus aspects with outer planets.
 * These scenarios illustrate how innovation meets transcendence and transformation.
 *
 * Separated from AspectInterpretationService.kt to keep files manageable.
 */
object UranusAspectScenarios {

    /**
     * Get all Uranus aspect scenarios organized by planet and aspect type
     */
    fun getUranusScenarios(): Map<String, Map<String, String>> {
        return mapOf(
            "neptune" to uranusNeptuneScenarios,
            "pluto" to uranusPlutoScenarios
        )
    }

    /**
     * Uranus-Neptune scenarios
     */
    private val uranusNeptuneScenarios = mapOf(
        "conjunction" to "Example: Innovation and spirituality merge in your generation - you're part of a cohort that revolutionizes spiritual understanding, creates new mystical technologies, or brings transcendent ideals into reality through breakthrough methods. On a personal level, you might be drawn to progressive spirituality, technological mysticism, or sudden spiritual awakenings. The shadow emerges as spiritual delusion through innovation - believing technology will save us spiritually, following new age movements uncritically, or confusing breakthrough insights with genuine transcendence. Your gift is bringing spirit and innovation together; your challenge is grounding inspired revolution in reality.",
        "sextile" to "Example: When you actively combine innovative approaches with spiritual practice - using technology for meditation, exploring progressive mysticism, or bringing cutting-edge ideas to compassionate service - your understanding deepens remarkably. This generational aspect suggests opportunities to revolutionize spiritual understanding through conscious effort. The more you blend breakthrough thinking with transcendent practice, the more profound your insights become. Innovation and spirituality support each other through deliberate integration.",
        "square" to "Example: Your generation faces conflict between revolutionary change and spiritual idealism. Perhaps technological progress threatens spiritual values, or innovative ideas clash with religious traditions. On a personal level, you might experience tension between breakthrough thinking and transcendent surrender, between rebelling and surrendering. This develops discernment - learning which innovations serve spirit and which are merely disruptive, discovering how to be both revolutionary and compassionate, integrating sudden change with gradual transcendence.",
        "trine" to "Example: Your generation naturally integrates innovation with spiritual understanding. Progressive mysticism and inspired breakthroughs flow effortlessly together for your cohort. On a personal level, you might find that spiritual insights and innovative ideas support each other naturally. The ease can mean your generation doesn't fully appreciate resistance to change in spiritual matters, or might not push transformations fully because natural harmony between innovation and transcendence is comfortable.",
        "opposition" to "Example: Your generation experiences polarity between revolutionary change and spiritual dissolution. Perhaps social progress conflicts with religious values, or breakthrough thinking faces idealistic confusion. On a personal level, you might feel torn between being radically innovative and spiritually surrendered. Integration means learning to honor both revolution and transcendence, to innovate while serving something larger, balancing breakthrough change with compassionate idealism.",
        "quincunx" to "Example: Your generation constantly adjusts between innovation and spirituality in ways that don't quite align. Perhaps technological advances require spiritual recalibration, or mystical insights don't quite fit progressive frameworks. On a personal level, you might find that breakthroughs and spiritual understanding require ongoing adjustment. This creates flexibility - able to be revolutionary or transcendent as needed, though synthesis never feels complete."
    )

    /**
     * Uranus-Pluto scenarios
     */
    private val uranusPlutoScenarios = mapOf(
        "conjunction" to "Example: Revolutionary change and deep transformation merge in your generation - you're part of a cohort that completely overhauls power structures, transforms society through breakthrough changes, or experiences collective upheaval. Born in the 1960s, you witnessed (or will witness) radical societal transformation. On a personal level, you might experience sudden, total life changes, be drawn to revolutionary transformation, or have breakthrough insights about power. The shadow emerges as destructive revolution - tearing down without rebuilding, using innovation as an excuse for chaos, or compulsive disruption. Your gift is breakthrough transformation; your challenge is regenerating rather than just destroying.",
        "sextile" to "Example: Your generation has opportunities to transform through innovation when conscious effort is applied. Revolutionary change and deep psychological transformation can support each other for your cohort. On a personal level, when you actively engage breakthrough thinking about power dynamics - deliberately transforming through innovative approaches, or using psychological insights to fuel revolution - your capacity for profound change becomes remarkable. Innovation and transformation support each other through conscious application.",
        "square" to "Example: Your generation experiences intense conflict between revolutionary change and transformative power. Social upheaval and power struggles characterize your cohort's coming-of-age. On a personal level, you might face tension between wanting freedom and encountering deep forces demanding transformation. Perhaps sudden changes trigger psychological crises, or your breakthroughs threaten existing power structures. This develops authentic revolution - learning to transform systems rather than just disrupt them, to liberate rather than rebel, integrating freedom with depth.",
        "trine" to "Example: Your generation naturally integrates revolutionary change with deep transformation. Breakthrough innovations and profound societal shifts flow together effortlessly for your cohort. On a personal level, you might find that sudden insights facilitate deep change naturally. The ease can mean your generation doesn't fully appreciate how destabilizing transformation is, or might not push changes as deeply because natural integration of innovation and power is comfortable.",
        "opposition" to "Example: Your generation experiences polarity between revolutionary freedom and transformative power. Social liberation movements conflict with controlling forces during your lifetime. On a personal level, you might feel torn between wanting complete freedom and experiencing deep transformation that requires surrender. Integration means learning to revolutionize power structures, to liberate through transformation, honoring both breakthrough change and psychological depth.",
        "quincunx" to "Example: Your generation constantly adjusts between innovation and transformation in ways that don't quite align. Perhaps revolutionary changes require unexpected power recalibrations, or transformations happen through surprising innovations. On a personal level, you might find that breakthroughs and deep changes require ongoing adjustment to each other. This creates sophisticated understanding of change - able to be revolutionary or transformative as circumstances demand, though synthesis is always provisional."
    )
}
