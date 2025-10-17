package com.julesmeister.orbitandchill.service

/**
 * Mars Aspect Scenarios
 *
 * Contains real-world scenario examples for Mars aspects with other planets.
 * These scenarios illustrate how Mars's aspects manifest in action, assertion, desire, and conflict.
 *
 * Separated from AspectInterpretationService.kt to keep files manageable.
 */
object MarsAspectScenarios {

    /**
     * Get all Mars aspect scenarios organized by planet and aspect type
     */
    fun getMarsScenarios(): Map<String, Map<String, String>> {
        return mapOf(
            "jupiter" to marsJupiterScenarios,
            "saturn" to marsSaturnScenarios,
            "uranus" to marsUranusScenarios,
            "neptune" to marsNeptuneScenarios,
            "pluto" to marsPlutoScenarios
        )
    }

    /**
     * Mars-Jupiter scenarios
     */
    private val marsJupiterScenarios = mapOf(
        "conjunction" to "Example: You take bold, confident action and believe in your ability to succeed. When you want something, you go after it enthusiastically and expect to win. This makes you an excellent entrepreneur, athlete, or leader. The shadow emerges as overreach - taking on more than you can handle, acting without proper planning, or being overly aggressive in pursuit of goals. You might promise more than you can deliver action-wise, rush into battles you can't win, or burn out from doing too much. Your challenge is channeling enormous energy strategically rather than scattering it everywhere.",
        "sextile" to "Example: When you actively pursue opportunities with courage - taking calculated risks, betting on yourself, or expanding your capabilities through action - you discover your capacity for successful achievement. The more you act boldly toward growth, the more confident and effective you become. Strategic action and optimistic expansion support each other beautifully when you consciously develop both, creating a positive feedback loop of courage and success.",
        "square" to "Example: Your impulse to act conflicts with expansive judgment or overconfidence. Perhaps you rush into things that are too big, or your enthusiasm leads to reckless action. You might take unnecessary risks or be impatient with the time real growth requires. This teaches strategic wisdom - learning to balance bold action with realistic assessment, to channel enthusiasm into sustainable effort, developing the judgment to know which battles to fight and which opportunities are actually achievable.",
        "trine" to "Example: You naturally take confident, successful action. When you pursue goals, things tend to work out. Bold moves and good timing align effortlessly for you. Courage and optimism flow together naturally - you act and win without overthinking it. The ease can mean you don't develop patience or strategy because natural boldness is sufficient, or you might take success for granted and not push yourself as hard as you could.",
        "opposition" to "Example: Your personal drive and action face pressure to expand excessively or meet moral expectations. Perhaps you want to act decisively but get overwhelmed by too many opportunities, or your assertiveness conflicts with philosophical beliefs about how you should behave. Over time, you integrate these poles - learning to act boldly while maintaining broader perspective, to be both assertive and wise, balancing immediate action with long-term vision.",
        "quincunx" to "Example: Your drive to act and your expansive opportunities never quite match. You might want to move quickly when you need to think big, or have grand visions when simple action would serve better. Constant adjustment between bold moves and strategic expansion is required. This creates tactical flexibility - able to act decisively or think broadly as needed, though you're always recalibrating between doing and envisioning."
    )

    /**
     * Mars-Saturn scenarios
     */
    private val marsSaturnScenarios = mapOf(
        "conjunction" to "Example: Your drive meets discipline, creating controlled, methodical action. You're excellent at sustained effort and working within constraints. The shadow emerges as blocked energy - chronic frustration, suppressed anger, or fear of taking action. You might feel constantly restricted or exhausted from pushing against limitations. Authority figures may block you, or you might internalize harsh criticism that paralyzes your initiative. Your challenge is channeling disciplined action without suppressing your drive entirely, learning that structure can direct energy rather than just containing it.",
        "sextile" to "Example: When you commit to long-term goals with consistent action - building something methodically, maintaining disciplined practice, or working patiently toward achievements - your capacity for real accomplishment reveals itself. Structure supports rather than restricts your drive. You might find that martial arts, weightlifting, or disciplined athletic training develops both your body and character. Sustained effort and strategic action support each other beautifully when you consciously develop both.",
        "square" to "Example: Your impulse to act conflicts with restrictions, fears, or demands for discipline. Perhaps you feel blocked constantly, or your anger creates problems with authority. Impatience meets immovable obstacles. This builds authentic power through frustration - learning to work within limitations develops real strength, facing blocked energy teaches you to channel drive strategically, discovering that some obstacles require patient dismantling rather than forceful attack. The struggle becomes your foundation for lasting achievement.",
        "trine" to "Example: You naturally combine drive with discipline. Sustained, methodical action comes easily - you can work patiently toward long-term goals without losing enthusiasm. Controlled energy and strategic patience flow effortlessly together. The ease can make you overly cautious, avoiding spontaneous action because disciplined effort is comfortable, or you might not appreciate how hard it is for others to maintain consistent action over time.",
        "opposition" to "Example: Your drive and assertiveness face external restrictions, authority conflicts, or demands for patience. Perhaps you want to act boldly but circumstances require caution, or your energy meets harsh criticism that blocks you. Over time, you integrate these poles - learning to be both assertive and patient, to act powerfully within structures, balancing spontaneous drive with disciplined strategy, becoming someone who can both push and wait as circumstances require.",
        "quincunx" to "Example: Your impulse to act and your need for discipline never quite match. You might feel energized when you need to be patient, or blocked when action would serve you. Constant negotiation between bold moves and cautious strategy is required. This creates tactical awareness - able to shift between aggressive action and patient planning, though you're always adjusting between doing now and waiting for the right time."
    )

    /**
     * Mars-Uranus scenarios
     */
    private val marsUranusScenarios = mapOf(
        "conjunction" to "Example: Your actions are sudden, innovative, and unpredictable. You're brilliant at quick responses and original approaches. When you act, you're explosive and electric. The shadow emerges as recklessness - impulsive decisions, accidents from moving too fast, or inability to sustain consistent action. You might rebel for rebellion's sake, start things you don't finish, or your nervous system stays perpetually activated. You could be prone to sudden anger or erratic energy. Your gift is breakthrough action; your challenge is channeling lightning into sustainable achievement rather than just disruption.",
        "sextile" to "Example: When you actively experiment with innovative action - trying new approaches, taking original paths to goals, or breaking conventional patterns deliberately - your effectiveness increases dramatically. Giving yourself permission to act unconventionally reveals breakthrough possibilities. The more you honor your unique way of doing things while staying goal-oriented, the more successful your actions become. Innovation and effectiveness support each other through conscious experimentation.",
        "square" to "Example: Your drive conflicts with disruptive energy or need for complete freedom. Perhaps you start things impulsively then abandon them, or your actions create chaos. Accidents or sudden disruptions teach you to be more mindful. This develops authentic innovation - learning to channel revolutionary energy into constructive action, to break patterns strategically rather than randomly, integrating freedom with follow-through. Each disruption teaches you to harness rather than be controlled by lightning energy.",
        "trine" to "Example: You naturally take innovative, original action without being destructively reckless. Breakthrough moves and effective implementation happen simultaneously for you. You can act both uniquely and successfully effortlessly. The ease can mean you don't appreciate how scary unconventional action is for others, or you might not push your innovative potential fully because natural originality is sufficient without extreme experimentation.",
        "opposition" to "Example: Your drive and action face disruptive energy or demands for complete freedom. Perhaps you want consistent effort but keep getting interrupted by sudden changes, or your assertiveness conflicts with your need to be completely independent. Over time, you integrate these poles - learning to act both consistently and innovatively, to be assertive while adapting to sudden changes, balancing sustained effort with breakthrough moments.",
        "quincunx" to "Example: Your drive keeps getting disrupted by innovative insights or sudden changes. Just when you commit to a course of action, a breakthrough shifts everything. Constant adjustment between sustained effort and sudden pivots is required. This creates remarkable tactical flexibility - able to stick with plans or change instantly as needed, though your actions always feel slightly reactive to unpredictable circumstances."
    )

    /**
     * Mars-Neptune scenarios
     */
    private val marsNeptuneScenarios = mapOf(
        "conjunction" to "Example: Your actions are inspired but potentially confused or misdirected. You're the spiritual warrior, artist activist, or compassionate fighter. When you act, you're motivated by ideals, imagination, or transcendent purpose. The shadow emerges as misdirected energy - fighting for unclear causes, passive-aggressive behavior instead of direct action, or dissipating drive through escapism. You might struggle to assert yourself directly, feel your energy drains away mysteriously, or act based on fantasy rather than reality. Your gift is inspired action for higher purposes; your challenge is grounding idealism in effective strategy.",
        "sextile" to "Example: When you actively align your actions with spiritual ideals - fighting for compassionate causes, serving others practically, or expressing creativity through action - your drive becomes remarkably effective and inspired. Channeling energy into artistic or healing pursuits reveals your true power. The more you consciously direct action toward transcendent purposes while staying grounded, the more meaningful and successful your efforts become.",
        "square" to "Example: Your drive conflicts with confusion, idealism, or escapist tendencies. Perhaps you can't take direct action because compassion stops you, or you fight for fantasy causes rather than real ones. Passive-aggression or victim narratives might complicate your assertiveness. This teaches discerning action - learning to distinguish inspired action from escapist avoidance, to fight for real rather than imagined causes, integrating spiritual ideals with effective, grounded assertion. Disillusionment becomes your teacher.",
        "trine" to "Example: You naturally act on inspiration and idealistic causes effectively. Compassion and assertion align effortlessly - you can fight for others without losing effectiveness. Spiritual action and practical drive flow together naturally. The ease can mean you don't develop sharp boundaries or strategic aggression when needed, or you might avoid harsh realities because inspired action in service is more comfortable.",
        "opposition" to "Example: Your assertive drive faces spiritual idealism or confusing dissolution. Perhaps you want to act directly but compassion or confusion stops you, or your energy dissipates when you need it focused. Over time, you integrate these poles - learning to be both assertive and compassionate, to act powerfully in service of ideals, balancing direct action with spiritual surrender, becoming the warrior who fights for transcendent purposes with grounded effectiveness.",
        "quincunx" to "Example: Your drive and your spiritual ideals never quite align. You might feel energized for selfish purposes when you should serve, or passive when direct action would serve higher good. Constant adjustment between assertion and surrender is required. This creates flexibility - able to fight or flow as circumstances demand, though you're always recalibrating between directed action and spiritual receptivity."
    )

    /**
     * Mars-Pluto scenarios
     */
    private val marsPlutoScenarios = mapOf(
        "conjunction" to "Example: Your drive is intense, relentless, and powerfully transformative. When you commit to something, you pursue it with total force. You have extraordinary willpower and can push through anything. The shadow emerges as compulsive aggression - obsessive pursuit of goals, controlling behavior, or using force to dominate. You might experience or perpetrate power struggles, face intense anger that scares you, or push yourself and others too hard. Sexual compulsiveness or destructive uses of power can manifest. Your gift is unstoppable drive; your challenge is wielding power to empower rather than control or destroy.",
        "sextile" to "Example: When you actively engage deep psychological work around power - facing your anger, transforming compulsive patterns, or deliberately using your will for regenerative purposes - your capacity for powerful action becomes remarkably effective. The more you're willing to examine your relationship with control and channel intensity consciously, the more transformative and successful your actions become. Depth and effectiveness support each other through psychological work.",
        "square" to "Example: Your drive conflicts with deep transformative forces and power dynamics. Perhaps you're in constant power struggles, or your actions trigger intense reactions. Compulsive patterns or rage episodes disrupt your effectiveness. This transforms your relationship with power - learning authentic strength through facing your shadow, discovering that real power empowers rather than controls, integrating intense drive with wisdom about when to push and when to yield. The struggles teach you to wield rather than be wielded by power.",
        "trine" to "Example: You naturally wield intense power effectively. Transformative action and strong will align effortlessly - you can push powerfully without being destructive. Psychological depth and effective assertion flow together naturally. The ease can mean you don't fully appreciate how scary power is for others, or you might not explore the absolute depths of transformation because your natural intensity is powerful without that extremity.",
        "opposition" to "Example: Your personal drive faces intense transformative pressure and power dynamics from others or circumstances. Perhaps you want to act independently but keep encountering controlling forces, or your assertiveness triggers power struggles. Over time, you integrate these poles - learning to act powerfully without triggering unnecessary conflict, to wield personal will while respecting deeper forces, balancing assertion with strategic surrender to transformation.",
        "quincunx" to "Example: Your drive and your experience of deep power never quite match. You might feel weak when you need to be strong, or overwhelmingly forceful when gentleness would transform more effectively. Constant calibration between assertion and psychological depth is required. This creates tactical sophistication around power - able to adjust intensity based on circumstances, though you're always recalibrating between forceful action and transformative surrender."
    )
}
