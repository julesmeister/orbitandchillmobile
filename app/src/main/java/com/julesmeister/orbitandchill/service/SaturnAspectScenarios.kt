package com.julesmeister.orbitandchill.service

/**
 * Saturn Aspect Scenarios
 *
 * Contains real-world scenario examples for Saturn aspects with outer planets.
 * These scenarios illustrate how Saturn's structure meets innovation, transcendence, and transformation.
 *
 * Separated from AspectInterpretationService.kt to keep files manageable.
 */
object SaturnAspectScenarios {

    /**
     * Get all Saturn aspect scenarios organized by planet and aspect type
     */
    fun getSaturnScenarios(): Map<String, Map<String, String>> {
        return mapOf(
            "uranus" to saturnUranusScenarios,
            "neptune" to saturnNeptuneScenarios,
            "pluto" to saturnPlutoScenarios
        )
    }

    /**
     * Saturn-Uranus scenarios
     */
    private val saturnUranusScenarios = mapOf(
        "conjunction" to "Example: Structure and innovation merge in your life - you're building revolutionary systems or rebelling within traditional frameworks. You might be the corporate rebel, the systematic innovator, or someone whose career involves both stability and change. The shadow emerges as authoritarian rebellion or innovative rigidity - enforcing freedom, being inflexibly unconventional, or swinging between total control and complete chaos. You might fear both limitation AND freedom. Your challenge is integrating discipline with innovation, creating new structures rather than just destroying old ones or rigidly maintaining them.",
        "sextile" to "Example: When you actively combine discipline with innovation - building systems that allow freedom, creating structure for experimental work, or methodically implementing progressive changes - you discover remarkable capacity for sustainable revolution. The more you consciously blend stability with change, traditional wisdom with cutting-edge ideas, the more effective you become. Structure and innovation support each other beautifully through deliberate integration.",
        "square" to "Example: Your need for structure conflicts with disruptive innovation or demands for freedom. Perhaps you build something then it gets disrupted, or your desire for stability prevents necessary change. You might alternate between rigid control and chaotic rebellion. This develops authentic authority - learning to create flexible structures that accommodate change, to honor both stability and revolution, discovering that real maturity includes ability to adapt. The tension becomes your teacher of dynamic equilibrium.",
        "trine" to "Example: You naturally integrate structure with innovation. Building progressive systems comes easily - you can honor tradition while implementing change effortlessly. Stable revolution and systematic innovation flow together naturally. The ease can mean you don't push boundaries as hard because balanced change is comfortable, or you might not appreciate how hard it is for others to integrate stability with disruption.",
        "opposition" to "Example: Your established structures face revolutionary change and demands for complete freedom. Perhaps your career stability gets disrupted by technological change, or your need for discipline conflicts with circumstances requiring total flexibility. Over time, you integrate these poles - learning to build structures that include freedom, to be both disciplined and adaptable, honoring tradition while embracing innovation.",
        "quincunx" to "Example: Your structures keep requiring adjustment to innovative disruptions. Just when you establish stability, change forces adaptation. Constant recalibration between maintaining order and embracing chaos is required. This creates remarkable tactical flexibility - able to be structured or flexible as circumstances demand, though you're always adjusting between discipline and freedom in ways that can feel destabilizing."
    )

    /**
     * Saturn-Neptune scenarios
     */
    private val saturnNeptuneScenarios = mapOf(
        "conjunction" to "Example: Structure and spirituality merge - you might manifest spiritual ideals practically, create disciplined mystical practice, or be the practical mystic. You could work in helping professions requiring both boundaries and compassion. The shadow emerges as rigid spirituality or dissolving structure - having harsh religious rules, spiritual bypassing of real problems, or your boundaries dissolving when you need them most. You might alternate between being overly structured and completely boundaryless. Your challenge is integrating discipline with transcendence, creating forms that serve spirit rather than constraining or escaping it.",
        "sextile" to "Example: When you actively combine discipline with spiritual practice - committing to regular meditation, building systems to serve compassion, or creating art through sustained effort - your capacity for manifestingideals becomes remarkable. The more you consciously blend practical structure with transcendent vision, the more you can bring spiritual ideals into reality. Discipline and inspiration support each other beautifully through deliberate practice.",
        "square" to "Example: Your practical structures conflict with spiritual idealism or dissolving boundaries. Perhaps your discipline prevents spiritual surrender, or your compassion undermines necessary boundaries. You might face disillusionment when ideals meet reality, or struggle between being structured and being flowing. This develops discernment - learning what requires firm boundaries versus compassionate flexibility, discovering how to be both practical and spiritual, integrating earthly responsibility with transcendent service.",
        "trine" to "Example: You naturally manifest spiritual ideals practically. Disciplined compassion and structured spirituality flow effortlessly together. You can be both grounded and transcendent without internal conflict. The ease can mean you don't fully appreciate how hard it is for others to integrate practicality with spirituality, or you might not push into the deepest spiritual realms because grounded mysticism is comfortable.",
        "opposition" to "Example: Your practical structures face spiritual dissolution or idealistic confusion. Perhaps your career demands discipline but you long for transcendence, or your boundaries keep dissolving when you need them. Over time, you integrate these poles - learning to be both structured and flowing, to maintain boundaries while serving something larger, honoring earthly responsibility while remaining open to spiritual mystery.",
        "quincunx" to "Example: Your structures keep dissolving through spiritual or imaginative influences. Just when you establish boundaries, compassion or idealism asks you to transcend them. Constant adjustment between discipline and surrender is required. This creates flexibility - able to be boundaried or boundaryless as circumstances demand, though you're always recalibrating between structure and spiritual flow."
    )

    /**
     * Saturn-Pluto scenarios
     */
    private val saturnPlutoScenarios = mapOf(
        "conjunction" to "Example: Structure and transformation merge intensely - you're either the transformer of systems or someone whose structures undergo profound metamorphosis. You might work with power in institutional settings, face crises that restructure your entire life, or have authority that requires psychological depth. The shadow emerges as oppressive control or destructive authority - using structure to dominate, having your structures destroyed by forces beyond control, or being crushed by authoritarian power. Your challenge is wielding structural power to transform and empower rather than to control and destroy.",
        "sextile" to "Example: When you actively engage transformation of structures - deliberately changing systems, doing deep psychological work around authority, or using discipline for regenerative purposes - your capacity for profound, lasting change becomes remarkable. The more you consciously apply sustained effort to transformation, the more powerful your ability to restructure becomes. Discipline and depth support each other through conscious application.",
        "square" to "Example: Your established structures conflict with deep transformative forces and power dynamics. Perhaps your career faces destruction, or your authority is challenged by intense psychological pressures. You might experience or witness the dark side of institutions. This transforms your relationship with power and structure - learning authentic authority through losing and regaining it, discovering that real structure must accommodate transformation, integrating discipline with acceptance of forces beyond control.",
        "trine" to "Example: You naturally transform structures effectively. Disciplined transformation and powerful authority flow effortlessly together. You can restructure systems or rebuild after destruction without excessive struggle. The ease can mean you don't fully appreciate how devastating transformation is for others, or you might not explore the absolute depths because your natural capacity for structured change is powerful enough.",
        "opposition" to "Example: Your structural authority faces intense transformative pressure and power dynamics from others or circumstances. Perhaps you build systems that get destroyed, or your discipline meets forces demanding complete transformation. Over time, you integrate these poles - learning to build structures that can transform, to wield authority while remaining open to deeper forces, honoring both stability and the necessity of periodic destruction and rebirth.",
        "quincunx" to "Example: Your structures keep requiring transformation in ways that don't quite align. You might need to maintain order when everything's being destroyed, or be ready to rebuild when structures should be maintained. Constant adjustment between preserving and transforming is required. This creates sophisticated understanding of power - able to know when to hold structures firm and when to let them transform, though you're always recalibrating this balance."
    )
}
