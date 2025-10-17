package com.julesmeister.orbitandchill.service

/**
 * Venus Aspect Scenarios
 *
 * Contains real-world scenario examples for Venus aspects with other planets.
 * These scenarios illustrate how Venus's aspects manifest in love, values, beauty, and relationships.
 *
 * Separated from AspectInterpretationService.kt to keep files manageable.
 */
object VenusAspectScenarios {

    /**
     * Get all Venus aspect scenarios organized by planet and aspect type
     */
    fun getVenusScenarios(): Map<String, Map<String, String>> {
        return mapOf(
            "mars" to venusMarsScenarios,
            "jupiter" to venusJupiterScenarios,
            "saturn" to venusSaturnScenarios,
            "uranus" to venusUranusScenarios,
            "neptune" to venusNeptuneScenarios,
            "pluto" to venusPlutoScenarios
        )
    }

    /**
     * Venus-Mars scenarios
     */
    private val venusMarsScenarios = mapOf(
        "conjunction" to "Example: You radiate sexual magnetism and passionate energy. Love and desire are inseparable for you - you can't have feelings without physical attraction, and physical attraction feels like love. This makes for intense, exciting romantic experiences but can create confusion between lust and genuine affection. You might jump into relationships based on chemistry, struggle with platonic friendships with attractive people, or need sexual expression to feel loved. Learning to discern between desire and deeper connection while honoring both is your work.",
        "sextile" to "Example: When you actively work on integrating tenderness with passion - perhaps through conscious relationship work or tantric practices - you discover you can balance romance with healthy sexuality. Developing assertiveness in relationships helps your affectionate side emerge. You might find that physical activity or martial arts makes you more graceful. The connection between love and desire strengthens beautifully when you consciously cultivate both.",
        "square" to "Example: Your need for harmony conflicts with aggressive or sexual energy. Perhaps you want gentle romance but keep attracting passionate, combative partners. Or you're sexually attracted to people you don't actually like, creating internal conflict. You might be passive-aggressive in relationships or suppress desire to maintain peace. This tension teaches mature love - learning that healthy relationships include both tenderness and passion, that conflict doesn't destroy love, integrating your gentle and assertive sides.",
        "trine" to "Example: You naturally balance tender affection with passionate expression. Sexual and romantic attraction align effortlessly for you. Relationships feel both loving and exciting without internal conflict. Assertiveness in love comes naturally - you pursue what you want romantically without aggression. The ease can mean you don't appreciate how hard it is for others to integrate these energies, or you might not develop depth because surface chemistry is sufficient.",
        "opposition" to "Example: Your values and desires face aggressive pressure or conflict. Perhaps your need for harmony attracts combative partners, or your gentle nature conflicts with sexual assertiveness. You're torn between being accommodating and fighting for what you want in relationships. Over time, you integrate these poles - learning to be both tender and assertive, to value peace while not avoiding necessary conflict, balancing receptivity with healthy self-assertion in love.",
        "quincunx" to "Example: Your affectionate expression and your sexual/assertive energy never quite match. You might feel romantic when you need to be passionate, or aggressive when tenderness would serve better. Constant adjustment between gentle and forceful approaches to love is required. This creates flexibility in relationships - able to adapt between soft and strong expressions of affection, though they never feel naturally integrated."
    )

    /**
     * Venus-Jupiter scenarios
     */
    private val venusJupiterScenarios = mapOf(
        "conjunction" to "Example: You're generous, optimistic, and abundant in love. People and pleasures flow easily to you. You might be artistically talented or simply radiate good fortune. The shadow emerges as excess - overindulging in food, spending, or relationships; being overly optimistic about partners and ignoring red flags; or expecting too much from love. You might gain weight easily or struggle with moderation in pleasures. Your gift is bringing joy and abundance to relationships; your challenge is learning when enough is enough.",
        "sextile" to "Example: When you actively expand your capacity for love - through generosity, travel, or spiritual practice - your relationships become more fulfilling. Sharing your resources and pursuing higher meaning in love reveals your romantic potential. You might find that teaching about relationships or learning about different cultural approaches to love enhances your own partnerships. Growth and affection support each other beautifully when you reach for both.",
        "square" to "Example: Your values conflict with excessive optimism or unrealistic expectations. Perhaps you over-idealize partners then face disappointment, or you indulge too much then face consequences. Your desire for beauty and pleasure conflicts with practical limitations. This teaches relationship wisdom - learning to love generously without losing yourself, to enjoy pleasures without excess, to have faith in love while seeing partners realistically. The failures teach you genuine abundance versus indulgence.",
        "trine" to "Example: You naturally attract abundance, generosity, and good fortune in love. Relationships tend to work out well for you. Optimism and affection flow effortlessly together. You're generous in love without thinking about it. The ease can mean you take blessings for granted, don't develop resilience for relationship challenges, or might be so lucky in love that you don't appreciate what others struggle with. You could also avoid growth because easy pleasure is always available.",
        "opposition" to "Example: Your personal values face excessive expansion or moral judgment. Perhaps you want simple love but attract philosophical or over-the-top partners. Your practical approach to relationships conflicts with idealism or excess. Over time, you integrate these poles - learning to be both grounded and optimistic in love, to enjoy abundance while appreciating simplicity, balancing realistic expectations with faith in relationships.",
        "quincunx" to "Example: Your values and your desire for expansion never quite align. You might be practical when you need to think big in relationships, or overly optimistic when realism would serve you. Constant adjustment between moderation and abundance in love is required. This creates adaptability - able to be generous or restrained as circumstances demand, though you're always recalibrating between too much and just enough."
    )

    /**
     * Venus-Saturn scenarios
     */
    private val venusSaturnScenarios = mapOf(
        "conjunction" to "Example: You take love seriously and build lasting, committed relationships. Beauty and value are found in endurance and quality for you. The shadow emerges as fear of love - difficulty expressing affection, feeling unworthy of love, or restricting yourself from pleasure. You might attract older partners, experience delays in romance, or build walls around your heart. You could be excessively practical about relationships, choosing partners for security rather than love. Your gift is loyal, mature love; your challenge is opening your heart despite fear.",
        "sextile" to "Example: When you commit to building lasting love - through patience, loyalty, and consistent effort - your relationships become deeply fulfilling. Taking responsibility in partnerships and working through challenges reveals your capacity for mature affection. You might find that structure in relationships (clear boundaries, commitments) helps you feel safe to love. Discipline and affection support each other when you consciously develop both.",
        "square" to "Example: Your need for love conflicts with fear, restriction, or commitment anxiety. Perhaps you want affection but can't express it, or you face rejection that creates emotional blocks. Relationships feel heavy with responsibility or limitation. This builds capacity for real love - overcoming fear teaches you genuine courage in vulnerability, facing rejection develops self-worth independent of others' approval, learning to love despite difficulty creates unshakeable commitment.",
        "trine" to "Example: You naturally build lasting, stable relationships. Commitment comes easily without feeling restrictive. You express affection in mature, grounded ways effortlessly. Loyalty and love align naturally for you. The ease can make relationships seem easier than they are for others, or you might be overly cautious in love because security is so comfortable that you avoid the risk of passionate, less stable connections.",
        "opposition" to "Example: Your need for love faces restrictions, fears, or demands for commitment. Perhaps you want freedom in relationships but attract saturnian partners who limit you, or your desire for affection conflicts with responsibility. Over time, you integrate these poles - learning to be both loving and responsible, to express affection within mature commitments, balancing romantic freedom with loyalty and dedication.",
        "quincunx" to "Example: Your affectionate expression and your fears or responsibilities never quite match. You might feel loving when commitment scares you, or ready to commit when affection feels blocked. Constant negotiation between opening your heart and protecting yourself is required. This creates emotional wisdom - able to be vulnerable or boundaried as appropriate, though you're always adjusting between love and self-protection."
    )

    /**
     * Venus-Uranus scenarios
     */
    private val venusUranusScenarios = mapOf(
        "conjunction" to "Example: You need freedom and excitement in love. Conventional relationships feel suffocating - you're attracted to unusual people, non-traditional relationship structures, or sudden, electric connections. The shadow emerges as instability - falling in love instantly and leaving just as fast, fear of commitment, or using excitement as a substitute for real intimacy. You might attract unpredictable partners or disrupt good relationships when they become too stable. Your gift is bringing innovation and authenticity to love; your challenge is sustaining connection while maintaining freedom.",
        "sextile" to "Example: When you actively honor your need for independence - exploring unconventional relationship styles, giving each other space, or keeping relationships exciting through experimentation - your connections become more authentic and fulfilling. Embracing your uniqueness in how you love reveals relationship possibilities others miss. Freedom and affection support each other beautifully when you consciously cultivate both.",
        "square" to "Example: Your desire for stable, harmonious love conflicts with your need for freedom and excitement. Perhaps you crave commitment but sabotage it when relationships become too secure, or you're attracted to stability but bored by it. Sudden disruptions in relationships force growth. This teaches authentic love - learning to create stability that doesn't feel restrictive, to honor freedom within commitment, integrating security with aliveness in relationships.",
        "trine" to "Example: You naturally maintain independence while loving deeply. Exciting, unconventional relationships come easily without instability. You're authentic in love effortlessly - attracted to unique people and innovative relationship approaches. The ease can mean you don't appreciate how scary freedom is in relationships for others, or you might not push into deep intimacy because independent connection is comfortable without vulnerability.",
        "opposition" to "Example: Your need for harmony in relationships faces disruption and demands for complete freedom. Perhaps you want stability but attract unpredictable partners, or your conventional values conflict with your attraction to unusual people. Over time, you integrate these poles - learning that real harmony includes freedom, that you can love deeply while remaining independent, balancing security with excitement in relationships.",
        "quincunx" to "Example: Your affectionate expression keeps getting disrupted by sudden needs for freedom. Just when you feel close to someone, you need space. Constant adjustment between intimacy and independence is required. This creates relationship flexibility - able to be close or free as needed, though you're always recalibrating between connection and autonomy in ways that can feel destabilizing to yourself and partners."
    )

    /**
     * Venus-Neptune scenarios
     */
    private val venusNeptuneScenarios = mapOf(
        "conjunction" to "Example: You experience love as transcendent, spiritual, and unconditional. Romance feels magical and idealistic for you. You might be artistically gifted or have a healing presence in relationships. The shadow emerges as idealization and deception - seeing partners as perfect then facing devastating disillusionment, attracting deceptive people or deceiving yourself about relationships, losing yourself completely in love, or using fantasy/substances to escape relationship reality. Your gift is divine love and artistic beauty; your challenge is maintaining boundaries and seeing partners clearly.",
        "sextile" to "Example: When you actively develop spiritual or artistic approaches to love - through compassionate practice, creative expression, or service - your relationships become more fulfilling and meaningful. Meditation or artistic pursuits enhance your capacity for affection. You might find that serving others or engaging your imagination deepens your ability to love. Transcendence and relationship support each other when you consciously cultivate both.",
        "square" to "Example: Your values and relationship expectations conflict with idealization, confusion, or deception. Perhaps you're repeatedly disappointed by partners who aren't who you thought, or you can't see red flags because you're blinded by fantasy. Escapism or victim narratives might complicate relationships. This teaches discriminating love - learning to distinguish between genuine spiritual connection and escapist fantasy, between compassion and enabling, seeing partners clearly while maintaining idealism about love itself.",
        "trine" to "Example: You naturally love unconditionally and see beauty in everyone. Spiritual or artistic connection in relationships flows effortlessly. Compassion and romance align naturally for you. Idealism in love doesn't usually lead to disappointment because you're genuinely attuned to transcendent qualities. The ease can mean you don't develop strong boundaries, or you might avoid relationships that require dealing with harsh realities because divine love is more comfortable.",
        "opposition" to "Example: Your clear relationship values face idealization, confusion, or spiritual dissolution. Perhaps you want practical love but keep getting swept into fantasy, or your boundaries dissolve when you fall in love. Over time, you integrate these poles - learning to maintain clear values while opening to transcendent love, to see partners realistically while believing in spiritual connection, balancing groundedness with divine romance.",
        "quincunx" to "Example: Your values keep getting dissolved by idealistic or spiritual influences. Just when you know what you want in relationships, compassion or fantasy shifts everything. Constant adjustment between practical relationship needs and spiritual or romantic ideals is required. This creates flexibility in love - able to be grounded or transcendent as needed, though you're always recalibrating between reality and ideal."
    )

    /**
     * Venus-Pluto scenarios
     */
    private val venusPlutoScenarios = mapOf(
        "conjunction" to "Example: You experience love as intense, transformative, and all-consuming. Relationships change you fundamentally. You're magnetically attractive and drawn to psychological depth in partnerships. The shadow emerges as obsession and control - possessive jealousy, power struggles, using beauty or charm to manipulate, or being unable to let go of relationships. You might attract toxic but magnetic partners or transform relationships through emotional intensity that overwhelms others. Your gift is profound, soul-deep love; your challenge is loving powerfully without controlling or being controlled.",
        "sextile" to "Example: When you actively engage emotional depth - through psychological work, facing relationship shadows, or allowing transformation - your capacity for love becomes remarkably powerful and healing. Deliberately exploring power dynamics and intimacy reveals your relationship strengths. The more you're willing to go emotionally deep, the more transformative and authentic your connections become. Depth and affection support each other beautifully through conscious work.",
        "square" to "Example: Your desire for harmony conflicts with intense emotional/sexual depth and power dynamics. Perhaps you want easy love but keep attracting intense, complicated relationships. Jealousy or control issues create conflict. You might suppress your intensity to maintain peace, then explode. This transforms your capacity for love - learning to honor depth without manipulation, to be vulnerable without losing power, integrating surface harmony with psychological intensity in relationships.",
        "trine" to "Example: You naturally love deeply and intensely without manipulation. Transformative relationships come easily - you facilitate profound change in partners without power struggles. Psychological depth and affection align effortlessly. The ease can mean you don't appreciate how scary emotional intensity is for others, or you might not push into the absolute deepest shadows because your natural depth is powerful without that extremity.",
        "opposition" to "Example: Your values and relationship needs face intense transformation and power dynamics. Perhaps you want simple love but attract controlling partners, or your need for harmony conflicts with psychological depth that demands honesty about darkness. Over time, you integrate these poles - learning to love both lightly and deeply, to maintain values while transforming, balancing surface beauty with profound psychological truth in relationships.",
        "quincunx" to "Example: Your affectionate expression and your emotional intensity never quite match. You might feel light and loving when depth is needed, or overwhelmingly intense when gentleness would serve better. Constant calibration between surface affection and psychological depth is required. This creates flexibility in love - able to be light or profound as circumstances demand, though you're always adjusting emotional intensity in ways that can feel mismatched to the moment."
    )
}
