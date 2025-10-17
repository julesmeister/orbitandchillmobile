package com.julesmeister.orbitandchill.service

/**
 * Jupiter Aspect Scenarios
 *
 * Contains real-world scenario examples for Jupiter aspects with other planets.
 * These scenarios illustrate how Jupiter's aspects manifest in expansion, optimism, beliefs, and growth.
 *
 * Separated from AspectInterpretationService.kt to keep files manageable.
 */
object JupiterAspectScenarios {

    /**
     * Get all Jupiter aspect scenarios organized by planet and aspect type
     */
    fun getJupiterScenarios(): Map<String, Map<String, String>> {
        return mapOf(
            "saturn" to jupiterSaturnScenarios,
            "uranus" to jupiterUranusScenarios,
            "neptune" to jupiterNeptuneScenarios,
            "pluto" to jupiterPlutoScenarios
        )
    }

    /**
     * Jupiter-Saturn scenarios
     */
    private val jupiterSaturnScenarios = mapOf(
        "conjunction" to "Example: Your optimism meets discipline - you can dream big AND build it. You alternate between expansion and contraction, faith and doubt. The shadow manifests as conflicted beliefs about success - sometimes you're overconfident, other times pessimistic. You might swing between taking too many risks and being overly cautious. Or you have grand visions but fear prevents action. Your challenge is integrating faith with realism, learning that real success requires both vision and practical effort, that sustainable growth includes both expansion and consolidation.",
        "sextile" to "Example: When you actively combine optimism with practical planning - setting realistic goals with inspired vision, building structures that allow growth - your capacity for lasting success reveals itself. The more you balance faith with discipline, the more you achieve. You might find that long-term commitments entered optimistically or ambitious goals pursued patiently create your greatest achievements. Vision and structure support each other beautifully when you consciously develop both.",
        "square" to "Example: Your optimistic expansion conflicts with practical limitations and conservative restraint. Perhaps you overcommit then face harsh reality checks, or your dreams crash against walls. You might alternate between being too cautious and overly optimistic. This teaches wisdom through failure - learning to dream realistically, to expand within sustainable parameters, discovering that real growth respects limits. The tension between faith and fear, expansion and restriction, becomes your teacher of genuine success.",
        "trine" to "Example: You naturally balance optimism with realism. Sustainable growth and practical expansion flow effortlessly together. You can dream big while staying grounded, take risks while being responsible. The ease can mean you don't push boundaries as hard as you could because balanced growth is comfortable, or you might not appreciate how hard it is for others to integrate faith with practicality.",
        "opposition" to "Example: Your optimistic expansion faces practical limitations and conservative restraint externally. Perhaps your faith conflicts with others' pessimism, or your growth ambitions meet restrictive circumstances. Over time, you integrate these poles - learning to be both optimistic and realistic, to expand while respecting limits, honoring both faith in possibilities and acknowledgment of actual constraints, becoming wise through balancing vision with reality.",
        "quincunx" to "Example: Your optimism and your limitations never quite align. You might feel expansive when you need to be cautious, or restricted when opportunities require bold faith. Constant adjustment between growth and consolidation is required. This creates strategic flexibility - able to expand or contract as circumstances demand, though you're always recalibrating between too much faith and too much fear."
    )

    /**
     * Jupiter-Uranus scenarios
     */
    private val jupiterUranusScenarios = mapOf(
        "conjunction" to "Example: Your beliefs are progressive, revolutionary, and freedom-oriented. You're drawn to cutting-edge ideas, innovative philosophies, and sudden opportunities for growth. The shadow emerges as extremism - unrealistic beliefs about change, joining movements uncritically, or constant philosophical upheaval preventing any stable worldview. You might expect miraculous breakthroughs without doing the work, or your beliefs become so unconventional you alienate others. Your gift is visionary, progressive thinking; your challenge is grounding revolutionary ideas in achievable reality.",
        "sextile" to "Example: When you actively explore innovative philosophies - experimenting with progressive ideas, embracing technological or social change deliberately, or expanding consciousness through unconventional methods - your understanding of truth deepens remarkably. The more you're willing to question established beliefs and embrace new paradigms while maintaining some grounding, the wiser you become. Innovation and wisdom support each other through conscious exploration.",
        "square" to "Example: Your established beliefs conflict with revolutionary insights or need for complete freedom. Perhaps your faith in traditional wisdom gets disrupted by breakthrough understanding, or your desire for expansion conflicts with your need to rebel against all structure. This develops authentic beliefs - learning to integrate traditional wisdom with innovative truth, to grow in ways that honor both stability and revolution, discovering your genuine philosophy through disrupting and rebuilding your worldview repeatedly.",
        "trine" to "Example: You naturally embrace progressive, innovative beliefs. Revolutionary understanding and expansive growth align effortlessly - you can think both broadly and originally without internal conflict. Breakthrough insights and wisdom flow together naturally. The ease can mean you don't appreciate resistance others have to change, or you might not fully ground your innovations because visionary thinking is comfortable without practical application.",
        "opposition" to "Example: Your established beliefs face revolutionary insights and demands for complete philosophical freedom. Perhaps your traditional understanding conflicts with progressive ideas, or your desire for meaning meets constant disruption. Over time, you integrate these poles - learning to honor both wisdom and innovation, to expand understanding while staying open to revolutionary change, balancing stable beliefs with breakthrough insights.",
        "quincunx" to "Example: Your beliefs keep getting disrupted by innovative insights. Just when you understand truth one way, a breakthrough shifts everything. Constant adjustment between established philosophy and revolutionary understanding is required. This creates remarkable philosophical flexibility - able to hold traditional wisdom while embracing cutting-edge ideas, though your worldview never quite stabilizes before being revolutionized again."
    )

    /**
     * Jupiter-Neptune scenarios
     */
    private val jupiterNeptuneScenarios = mapOf(
        "conjunction" to "Example: Your faith is vast, spiritual, and idealistic. You believe in divine possibility and universal love. You might be naturally religious, mystical, or inspired by transcendent visions. The shadow emerges as impractical idealism - believing in fantasy rather than real spirituality, having unrealistic expectations about what faith can accomplish, or being gullible to spiritual manipulation. You might escape into belief rather than face reality, or your compassion lacks boundaries. Your gift is genuine spiritual vision; your challenge is distinguishing between inspired faith and wishful thinking.",
        "sextile" to "Example: When you actively develop spiritual understanding - through compassionate service, artistic expression, or meditation - your capacity for genuine faith deepens beautifully. The more you consciously blend philosophical growth with spiritual practice, the more meaningful your beliefs become. You might find that helping others or creating beauty expands your understanding of truth. Wisdom and compassion support each other through deliberate cultivation.",
        "square" to "Example: Your optimistic beliefs conflict with idealistic confusion or spiritual escapism. Perhaps you have faith but it's based on fantasy, or you're disillusioned repeatedly by unrealistic spiritual expectations. You might confuse wishful thinking with genuine intuition about possibilities. This teaches discriminating faith - learning to distinguish between real spiritual inspiration and escapist fantasy, between genuine compassion and enabling, developing beliefs that inspire without being delusional. Disillusionment becomes your path to real wisdom.",
        "trine" to "Example: You naturally embody spiritual wisdom and compassionate faith. Optimism and idealism align effortlessly - you believe in both possibilities and divine love without being unrealistic. Philosophical growth and spiritual understanding flow together naturally. The ease can mean you don't develop sharp discernment or practical application because inspired faith is comfortable, or you might not appreciate how hard it is for others to maintain belief.",
        "opposition" to "Example: Your realistic optimism faces idealistic confusion or spiritual dissolution. Perhaps your practical faith conflicts with transcendent idealism, or your philosophical understanding gets lost in nebulous spirituality. Over time, you integrate these poles - learning to have both grounded faith and spiritual idealism, to expand understanding while remaining open to mystery, balancing philosophical certainty with transcendent unknowing.",
        "quincunx" to "Example: Your beliefs and your spiritual ideals never quite align. You might have practical faith when you need transcendent vision, or vague spirituality when grounded philosophy would serve better. Constant adjustment between realistic optimism and spiritual idealism is required. This creates philosophical flexibility - able to be practical or mystical as needed, though you're always recalibrating between earthly wisdom and divine faith."
    )

    /**
     * Jupiter-Pluto scenarios
     */
    private val jupiterPlutoScenarios = mapOf(
        "conjunction" to "Example: Your beliefs are intense, powerful, and transformative. You have absolute conviction and tremendous will to manifest your vision. When you believe in something, you pursue it relentlessly. The shadow emerges as fanaticism - dogmatic beliefs, compulsive need to convert others, or using philosophy to control and manipulate. You might believe your truth is THE truth and force it on others. Power and belief merge dangerously - you could become a cult leader or be manipulated by one. Your gift is transformative vision; your challenge is wielding belief to empower rather than dominate.",
        "sextile" to "Example: When you actively engage deep transformation of beliefs - questioning your philosophy, facing shadow aspects of your worldview, or deliberately using your convictions for regenerative purposes - your capacity for profound growth becomes remarkable. The more you're willing to let beliefs die and be reborn through psychological work, the more powerful and authentic your philosophy becomes. Depth and expansion support each other through conscious transformation.",
        "square" to "Example: Your optimistic beliefs conflict with deep psychological truths and power dynamics. Perhaps your faith crashes against dark realities, or your philosophy includes shadow aspects that contradict your optimism. You might experience power struggles around beliefs or face the destructive side of religion and ideology. This transforms your understanding - learning to integrate light and shadow in your worldview, to believe optimistically while acknowledging darkness, developing faith that has faced and included rather than denied difficult truths.",
        "trine" to "Example: You naturally hold powerful, transformative beliefs. Psychological depth and philosophical expansion align effortlessly - you can believe optimistically while understanding shadow dynamics. Profound conviction and wise growth flow together naturally. The ease can mean you don't fully appreciate how scary deep belief transformation is for others, or you might not explore the absolute darkest shadows because your natural depth is powerful without that extremity.",
        "opposition" to "Example: Your optimistic beliefs face intense transformation and psychological depth. Perhaps your faith is challenged by dark experiences, or your philosophy must include uncomfortable truths about power. Over time, you integrate these poles - learning to believe expansively while acknowledging shadow, to grow through transformation rather than despite it, honoring both light philosophy and dark psychological truth in your worldview.",
        "quincunx" to "Example: Your beliefs keep requiring adjustment to transformative experiences. Just when you establish a philosophy, psychological depth or power dynamics force revision. Constant recalibration between optimistic faith and acknowledgment of darkness is required. This creates profound philosophical flexibility - able to hold both light and shadow truths, though your worldview is always being transformed by encounters with power and depth that don't quite fit your current understanding."
    )
}
