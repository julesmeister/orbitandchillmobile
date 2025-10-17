package com.julesmeister.orbitandchill.service

/**
 * Neptune Aspect Scenarios
 *
 * Contains real-world scenario examples for Neptune aspects with Pluto.
 * These scenarios illustrate how transcendence meets transformation in generational themes.
 *
 * Separated from AspectInterpretationService.kt to keep files manageable.
 */
object NeptuneAspectScenarios {

    /**
     * Get all Neptune aspect scenarios organized by planet and aspect type
     */
    fun getNeptuneScenarios(): Map<String, Map<String, String>> {
        return mapOf(
            "pluto" to neptunePlutoScenarios
        )
    }

    /**
     * Neptune-Pluto scenarios
     */
    private val neptunePlutoScenarios = mapOf(
        "conjunction" to "Example: Spiritual transformation and transcendent power merge in your generation (born roughly 1880s-1900s). Your cohort experienced collective spiritual regeneration, mystical movements gaining power, or dissolution of old power structures through transcendent ideals. On a personal level, you might experience spiritual transformation as deeply powerful, be drawn to mystical approaches to psychological depth, or find that surrender and power aren't opposites. The shadow emerges as spiritual manipulation - using transcendent ideals to control, cult dynamics, or confusing spiritual bypassing with real transformation. Your gift is transformative spirituality; your challenge is ensuring spiritual power serves love rather than control.",
        "sextile" to "Example: Your generation has opportunities to transform spiritually through conscious practice. Transcendent ideals and deep psychological change can support each other for your cohort when deliberately cultivated. On a personal level, when you actively engage spiritual transformation - deliberately surrendering to deep change, using meditation for psychological healing, or serving transformative purposes compassionately - your capacity for profound spiritual regeneration becomes remarkable. Transcendence and transformation support each other through dedicated practice.",
        "square" to "Example: Your generation experiences conflict between spiritual ideals and transformative power. Religious institutions face corruption, or idealistic movements reveal shadow aspects during your cohort's lifetime. On a personal level, you might face tension between spiritual surrender and psychological control, between compassion and power. This develops spiritual discernment - learning to distinguish genuine transcendence from spiritual manipulation, to honor both divine ideals and shadow truth, integrating compassionate surrender with acknowledgment of power dynamics.",
        "trine" to "Example: Your generation naturally integrates spiritual transcendence with transformative power. Mystical understanding and deep psychological change flow effortlessly together for your cohort. On a personal level, you might find that spiritual practice facilitates profound transformation naturally, or that psychological depth opens spiritual dimensions easily. The ease can mean your generation doesn't fully appreciate how scary deep spiritual transformation is, or might not push into the absolute extremes because natural integration is comfortable.",
        "opposition" to "Example: Your generation experiences polarity between spiritual transcendence and psychological power. Religious idealism conflicts with manipulative power structures during your lifetime. On a personal level, you might feel torn between spiritual surrender and psychological control, between compassion and power. Integration means learning to wield spiritual power compassionately, to transform through transcendence, honoring both divine surrender and deep psychological truth, becoming someone who can be both spiritually open and psychologically empowered.",
        "quincunx" to "Example: Your generation constantly adjusts between spiritual ideals and transformative power in ways that don't quite align. Perhaps mystical movements require unexpected engagement with power dynamics, or transformations happen through surprising spiritual means. On a personal level, you might find that spiritual practice and psychological depth require ongoing adjustment to each other. This creates sophisticated spiritual understanding - able to be transcendent or psychologically intense as circumstances demand, though synthesis between spirituality and power always feels provisional and requires continual recalibration."
    )
}
