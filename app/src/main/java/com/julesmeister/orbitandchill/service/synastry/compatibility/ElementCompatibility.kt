package com.julesmeister.orbitandchill.service.synastry.compatibility

/**
 * Element Compatibility Interpretations
 *
 * Provides BALANCED interpretations for all elemental combinations in synastry.
 * Each combination includes both strengths (what works) and challenges (what doesn't).
 *
 * This addresses the issue where users see "65% compatible" but only read positive things,
 * wondering "where's the other 35%?" - now they get the full picture.
 */
object ElementCompatibility {

    data class ElementInterpretation(
        val element1: String,
        val element2: String,
        val score: Int,
        val summary: String,
        val strengths: String,
        val challenges: String,
        val advice: String
    )

    private val interpretations = listOf(
        // SAME ELEMENT (70/100 = 70%)
        ElementInterpretation(
            element1 = "Fire",
            element2 = "Fire",
            score = 70,
            summary = "Shared fiery energy - exciting but potentially combustible",
            strengths = "You understand each other's need for excitement, independence, and passion. Both crave adventure, spontaneity, and keeping things fresh. There's natural enthusiasm when you're together - you inspire each other to take action, pursue dreams, and live boldly. No one feels held back or bored. You 'get' each other's impulsiveness and need for freedom.",
            challenges = "Too much fire can burn out. When both are impulsive, who provides stability? Competing egos can clash - both want to lead, be right, have the spotlight. Arguments can escalate quickly into dramatic blowouts. You might enable each other's recklessness rather than providing grounding. Someone needs to slow down and think things through, but neither naturally does this. (This is your missing 30%)",
            advice = "Consciously practice patience and listening. Develop a 'cool down' protocol for conflicts. Celebrate each other's wins without competition. Consider having one practical Earth or Water friend you both trust for advice on big decisions."
        ),
        ElementInterpretation(
            element1 = "Earth",
            element2 = "Earth",
            score = 70,
            summary = "Shared grounded energy - stable but potentially stagnant",
            strengths = "You create rock-solid stability together. Both value security, practicality, building wealth, and tangible results. Shared work ethic, financial responsibility, and realistic expectations. No drama, no chaos - just reliable, consistent partnership. You respect each other's need for routine, material comfort, and slow, steady progress. Physical affection and sensuality are important to both.",
            challenges = "Too much earth can become rigid and stuck. Where's the excitement? The spontaneity? The emotional depth? You might get so focused on practical matters (money, schedules, chores) that you forget romance and fun. Change is difficult - you both resist it, leading to ruts. Can become overly cautious, missing opportunities because neither pushes the other out of comfort zones. (This is your missing 30%)",
            advice = "Schedule 'adventure time' where you deliberately do something new and unplanned. Don't let financial security become the only measure of relationship success. Practice emotional vulnerability - it's okay to not be practical all the time."
        ),
        ElementInterpretation(
            element1 = "Air",
            element2 = "Air",
            score = 70,
            summary = "Shared intellectual energy - stimulating but potentially detached",
            strengths = "Brilliant mental connection. You can talk for hours about ideas, theories, and possibilities. Both value independence, personal space, and intellectual growth. Neither is clingy or overly emotional, which feels refreshing. You understand each other's need for freedom, variety, and social engagement. Communication flows easily - you think similarly and appreciate each other's wit and perspective.",
            challenges = "Too much air can feel emotionally disconnected. Where's the depth? The raw feeling? You might intellectualize emotions instead of feeling them. When problems arise, you analyze and discuss but struggle with emotional intimacy and vulnerability. Can feel more like friends than passionate lovers. Commitment might feel like a loss of freedom to both. Tendency to overthink and talk in circles without reaching resolution. (This is your missing 30%)",
            advice = "Practice emotional presence - feel things before analyzing them. Schedule physical activities together to get out of your heads. Don't use 'needing space' as avoidance of intimacy. Make emotional connection as high a priority as intellectual connection."
        ),
        ElementInterpretation(
            element1 = "Water",
            element2 = "Water",
            score = 70,
            summary = "Shared emotional energy - deeply bonded but potentially overwhelming",
            strengths = "Profound emotional understanding and intimacy. You feel each other's moods intuitively, offer compassionate support naturally, and create a safe space for vulnerability. Both value emotional connection above all else. Deep empathy, unconditional support, and genuine care. You can communicate without words and heal each other's wounds. The emotional bond is what makes the relationship feel meaningful and sacred.",
            challenges = "Too much water can drown you both. Where's the objectivity? The logic? Emotions can become overwhelming - both are sensitive, both take things personally, both can spiral into moods together instead of one stabilizing the other. Boundaries can become blurred - you absorb each other's pain and lose individual identity. Codependency risk is high. You might avoid difficult practical decisions because they feel emotionally hard. Can become isolated in your emotional bubble, losing connection to the external world. (This is your missing 30%)",
            advice = "Maintain individual identities and friendships outside the relationship. Practice healthy boundaries - you can support without absorbing. Use logic sometimes too - not everything needs to be felt deeply. Get practical Earth energy around you (therapist, financial advisor) for grounded perspective."
        ),

        // COMPATIBLE ELEMENTS (65/100 = 65%)
        ElementInterpretation(
            element1 = "Fire",
            element2 = "Air",
            score = 65,
            summary = "Fire and Air feed each other - exciting and dynamic but can lack grounding",
            strengths = "Fire and Air are naturally compatible elements. Air fans Fire's flames - Air's ideas and social energy fuel Fire's action and passion. Fire warms Air - Fire's enthusiasm brings Air's mental concepts into reality. You inspire each other, keep things exciting, maintain independence, and share optimistic energy. Neither is overly emotional or clingy. You create a vibrant, active, social relationship that never feels stagnant.",
            challenges = "Neither element is grounded or practical. Who handles the boring but necessary stuff? Bills, routines, emotional depth, long-term planning? You might chase excitement and ideas together while ignoring practical realities. When things get emotionally heavy, both want to escape rather than process. Financial irresponsibility can occur - Fire spends impulsively, Air doesn't track details. Can burn through projects and relationships quickly without building lasting foundations. (This is your missing 35%)",
            advice = "Get help with practical matters from Earth energy people. Schedule 'adulting time' for boring necessities. Don't avoid emotional depth just because it's uncomfortable. Celebrate your strengths (excitement, ideas, passion) but acknowledge what you lack (follow-through, emotional processing, practical foundations) and build systems to compensate."
        ),
        ElementInterpretation(
            element1 = "Earth",
            element2 = "Water",
            score = 65,
            summary = "Earth and Water nourish each other - stable and nurturing but can lack excitement",
            strengths = "Earth and Water are naturally compatible elements. Water softens Earth - Water's emotional depth and intuition help Earth feel and connect beyond just practical matters. Earth grounds Water - Earth's stability and reliability give Water security to be vulnerable. Together you create both material security AND emotional depth. You build something lasting (Earth) filled with meaning (Water). Mutual nurturing, loyalty, and commitment to the relationship.",
            challenges = "Neither element is exciting, spontaneous, or intellectually adventurous. Where's the fun? The spark? The growth? You can become so comfortable you stagnate - same routines, same conversations, same life year after year. Social life might suffer - Water is private, Earth is practical, neither pushes for adventure. Risk of becoming isolated in your cozy bubble. Emotional heaviness (Water) plus resistance to change (Earth) can make the relationship feel stuck. Can be overly serious - forgetting play, romance, and joy. (This is your missing 35%)",
            advice = "Consciously inject novelty and adventure into your routine. Say yes to social invitations even when you'd rather stay home. Try new experiences together regularly. Don't let security become a prison. Remember that relationships need both roots (which you have) AND wings (which you lack). Celebrate your depth and stability while actively cultivating lightness and growth."
        ),

        // INCOMPATIBLE ELEMENTS (38-45/100 = 38-45%)
        ElementInterpretation(
            element1 = "Fire",
            element2 = "Water",
            score = 38,
            summary = "Fire and Water fundamentally oppose - one evaporates the other",
            strengths = "The attraction can be intense - Fire is drawn to Water's depth and mystery, Water is drawn to Fire's warmth and vitality. When balanced, Fire can warm Water's emotional coldness, bringing life and joy. Water can cool Fire's recklessness, adding emotional awareness and intuition. You offer each other what you lack. At best, this creates growth and balance - Fire learns feelings, Water learns action.",
            challenges = "Fire and Water are FUNDAMENTALLY INCOMPATIBLE elements. Fire needs freedom, independence, excitement - Water needs closeness, emotional security, deep connection. Fire's enthusiasm feels overwhelming to Water; Water's emotional needs feel suffocating to Fire. Fire wants to move forward fast; Water wants to process emotions slowly. Fire is optimistic and moves on; Water holds onto hurt and needs reassurance. Conflicts are brutal - Fire explodes, Water withdraws and holds grudges. Fire feels controlled and dampened; Water feels emotionally abandoned and unsafe. What one needs for happiness makes the other miserable. This is chronic, not occasional. (This explains 62% of your incompatibility)",
            advice = "This requires CONSTANT work and emotional maturity. Fire must learn to slow down, validate emotions, and provide security even when it feels restrictive. Water must give Fire space, not take things personally, and process emotions independently sometimes. Both need therapy individually to develop what they lack. Many couples with this combination eventually feel exhausted from constant emotional translation. Success requires both partners genuinely committed to growth, not just hoping the other will change."
        ),
        ElementInterpretation(
            element1 = "Air",
            element2 = "Water",
            score = 40,
            summary = "Air and Water create fog - confusion and misunderstanding",
            strengths = "Air can help Water articulate and understand emotions intellectually. Water can teach Air emotional depth and intuitive connection beyond just logic. When working well, Air provides perspective that prevents Water from drowning in emotions, while Water adds meaning and feeling to Air's abstract ideas. You balance head (Air) and heart (Water).",
            challenges = "Air and Water speak COMPLETELY DIFFERENT LANGUAGES. Air processes through talking and thinking; Water through feeling and intuiting. What Air considers 'rational discussion,' Water experiences as emotionally cold and dismissive. What Water considers 'emotional honesty,' Air experiences as overwhelming and irrational. Air needs space and logic; Water needs closeness and empathy. Air wants to 'solve' emotions logically; Water needs emotions to be felt and validated, not fixed. Water takes things personally that Air means impersonally. Air feels drained by Water's emotional intensity; Water feels abandoned by Air's detachment. You frustrate each other constantly because neither can operate in the other's native element. (This explains 60% of your incompatibility)",
            advice = "Learn each other's language like learning a foreign language. Air: practice listening to feelings without immediately offering logical solutions or intellectual perspective. Just validate: 'That sounds really hard.' Water: practice stating needs clearly with words, not just through emotional signals. Both: get a couples therapist to translate between your different processing styles. This combination requires enormous effort and patience, with both partners willing to operate outside their comfort zones regularly."
        ),
        ElementInterpretation(
            element1 = "Earth",
            element2 = "Air",
            score = 42,
            summary = "Earth and Air pull in opposite directions - grounded vs free",
            strengths = "Earth can ground Air's scattered energy and help turn ideas into reality. Air can bring fresh perspectives that prevent Earth from getting stuck in ruts. Earth provides stability and structure; Air provides innovation and flexibility. When balanced, you create both foundation (Earth) and growth (Air) - ideas become manifestation, routines evolve rather than stagnate.",
            challenges = "Earth and Air have FUNDAMENTALLY DIFFERENT PRIORITIES. Earth needs stability, routine, security, commitment - Air needs freedom, variety, flexibility, independence. Earth wants to plant roots and build; Air wants to keep options open and explore. What Earth calls 'responsible commitment,' Air calls 'restricting and boring.' What Air calls 'healthy independence,' Earth calls 'unreliable and flaky.' Earth feels anxious with Air's constant changes; Air feels suffocated by Earth's need for structure. Timing conflicts: Earth plans long-term, Air lives in the moment. Financial conflicts: Earth saves for security, Air spends on experiences. Social conflicts: Earth prefers intimate consistency, Air needs social variety. You make each other fundamentally uncomfortable. (This explains 58% of your incompatibility)",
            advice = "Earth must loosen control and embrace some flexibility - not everything needs to be planned and secure. Air must provide some consistency and follow-through - show up when you say you will, honor commitments. Create relationship structure WITH flexibility built in: 'We commit to X, but within that we allow freedom for Y.' Both need to accept that you'll never fully understand the other's needs - Earth will never REALLY get Air's need for freedom, Air will never REALLY get Earth's need for security. Can you respect and accommodate needs you don't share?"
        ),
        ElementInterpretation(
            element1 = "Fire",
            element2 = "Earth",
            score = 45,
            summary = "Fire and Earth create friction - reckless vs cautious",
            strengths = "Fire brings passion, excitement, and motivation to Earth's steady energy. Earth provides grounding, follow-through, and practical support for Fire's dreams. Together you can achieve great things - Fire provides vision and energy, Earth provides strategy and execution. Earth helps Fire finish what they start; Fire prevents Earth from overthinking and never starting. This combination can BUILD - taking Fire's inspiration and Earth's manifestation skills to create real results.",
            challenges = "Fire and Earth operate at FUNDAMENTALLY DIFFERENT SPEEDS and approaches. Fire is impulsive, optimistic, risk-taking; Earth is cautious, realistic, risk-averse. Fire wants to leap; Earth wants to plan. Fire sees Earth as boring, limiting, pessimistic; Earth sees Fire as reckless, irresponsible, immature. Fire feels controlled and dampened by Earth's caution; Earth feels stressed and endangered by Fire's impulsiveness. Conflicts over money (Fire spends, Earth saves), decisions (Fire acts now, Earth researches), lifestyle (Fire wants adventure, Earth wants stability). Fire's enthusiasm is met with Earth's 'but what about...' realism, which kills Fire's spark. Earth's careful planning is met with Fire's 'just do it!' which stresses Earth. You exhaust each other. (This explains 55% of your incompatibility)",
            advice = "Divide responsibilities by natural strengths: Fire handles inspiration/initiation, Earth handles execution/details. Fire: respect Earth's need for security and planning - it's not trying to control you, it's genuine care. Earth: respect Fire's need for excitement and risk - it's not irresponsible, it's how they stay alive. Set 'safe risk' boundaries: agree on an amount of money/time Fire can use for spontaneous adventures while Earth maintains security. This requires both partners truly valuing what the other brings rather than seeing it as a flaw to fix."
        ),
        ElementInterpretation(
            element1 = "Air",
            element2 = "Fire",
            score = 65,
            summary = "Air and Fire feed each other - exciting and dynamic but can lack grounding",
            strengths = "Fire and Air are naturally compatible elements. Air fans Fire's flames - Air's ideas and social energy fuel Fire's action and passion. Fire warms Air - Fire's enthusiasm brings Air's mental concepts into reality. You inspire each other, keep things exciting, maintain independence, and share optimistic energy. Neither is overly emotional or clingy. You create a vibrant, active, social relationship that never feels stagnant.",
            challenges = "Neither element is grounded or practical. Who handles the boring but necessary stuff? Bills, routines, emotional depth, long-term planning? You might chase excitement and ideas together while ignoring practical realities. When things get emotionally heavy, both want to escape rather than process. Financial irresponsibility can occur - Fire spends impulsively, Air doesn't track details. Can burn through projects and relationships quickly without building lasting foundations. (This is your missing 35%)",
            advice = "Get help with practical matters from Earth energy people. Schedule 'adulting time' for boring necessities. Don't avoid emotional depth just because it's uncomfortable. Celebrate your strengths (excitement, ideas, passion) but acknowledge what you lack (follow-through, emotional processing, practical foundations) and build systems to compensate."
        ),
        ElementInterpretation(
            element1 = "Water",
            element2 = "Earth",
            score = 65,
            summary = "Water and Earth nourish each other - stable and nurturing but can lack excitement",
            strengths = "Earth and Water are naturally compatible elements. Water softens Earth - Water's emotional depth and intuition help Earth feel and connect beyond just practical matters. Earth grounds Water - Earth's stability and reliability give Water security to be vulnerable. Together you create both material security AND emotional depth. You build something lasting (Earth) filled with meaning (Water). Mutual nurturing, loyalty, and commitment to the relationship.",
            challenges = "Neither element is exciting, spontaneous, or intellectually adventurous. Where's the fun? The spark? The growth? You can become so comfortable you stagnate - same routines, same conversations, same life year after year. Social life might suffer - Water is private, Earth is practical, neither pushes for adventure. Risk of becoming isolated in your cozy bubble. Emotional heaviness (Water) plus resistance to change (Earth) can make the relationship feel stuck. Can be overly serious - forgetting play, romance, and joy. (This is your missing 35%)",
            advice = "Consciously inject novelty and adventure into your routine. Say yes to social invitations even when you'd rather stay home. Try new experiences together regularly. Don't let security become a prison. Remember that relationships need both roots (which you have) AND wings (which you lack). Celebrate your depth and stability while actively cultivating lightness and growth."
        ),
        ElementInterpretation(
            element1 = "Water",
            element2 = "Fire",
            score = 38,
            summary = "Water and Fire fundamentally oppose - one evaporates the other",
            strengths = "The attraction can be intense - Fire is drawn to Water's depth and mystery, Water is drawn to Fire's warmth and vitality. When balanced, Fire can warm Water's emotional coldness, bringing life and joy. Water can cool Fire's recklessness, adding emotional awareness and intuition. You offer each other what you lack. At best, this creates growth and balance - Fire learns feelings, Water learns action.",
            challenges = "Fire and Water are FUNDAMENTALLY INCOMPATIBLE elements. Fire needs freedom, independence, excitement - Water needs closeness, emotional security, deep connection. Fire's enthusiasm feels overwhelming to Water; Water's emotional needs feel suffocating to Fire. Fire wants to move forward fast; Water wants to process emotions slowly. Fire is optimistic and moves on; Water holds onto hurt and needs reassurance. Conflicts are brutal - Fire explodes, Water withdraws and holds grudges. Fire feels controlled and dampened; Water feels emotionally abandoned and unsafe. What one needs for happiness makes the other miserable. This is chronic, not occasional. (This explains 62% of your incompatibility)",
            advice = "This requires CONSTANT work and emotional maturity. Fire must learn to slow down, validate emotions, and provide security even when it feels restrictive. Water must give Fire space, not take things personally, and process emotions independently sometimes. Both need therapy individually to develop what they lack. Many couples with this combination eventually feel exhausted from constant emotional translation. Success requires both partners genuinely committed to growth, not just hoping the other will change."
        ),
        ElementInterpretation(
            element1 = "Water",
            element2 = "Air",
            score = 40,
            summary = "Water and Air create fog - confusion and misunderstanding",
            strengths = "Air can help Water articulate and understand emotions intellectually. Water can teach Air emotional depth and intuitive connection beyond just logic. When working well, Air provides perspective that prevents Water from drowning in emotions, while Water adds meaning and feeling to Air's abstract ideas. You balance head (Air) and heart (Water).",
            challenges = "Air and Water speak COMPLETELY DIFFERENT LANGUAGES. Air processes through talking and thinking; Water through feeling and intuiting. What Air considers 'rational discussion,' Water experiences as emotionally cold and dismissive. What Water considers 'emotional honesty,' Air experiences as overwhelming and irrational. Air needs space and logic; Water needs closeness and empathy. Air wants to 'solve' emotions logically; Water needs emotions to be felt and validated, not fixed. Water takes things personally that Air means impersonally. Air feels drained by Water's emotional intensity; Water feels abandoned by Air's detachment. You frustrate each other constantly because neither can operate in the other's native element. (This explains 60% of your incompatibility)",
            advice = "Learn each other's language like learning a foreign language. Air: practice listening to feelings without immediately offering logical solutions or intellectual perspective. Just validate: 'That sounds really hard.' Water: practice stating needs clearly with words, not just through emotional signals. Both: get a couples therapist to translate between your different processing styles. This combination requires enormous effort and patience, with both partners willing to operate outside their comfort zones regularly."
        ),
        ElementInterpretation(
            element1 = "Air",
            element2 = "Earth",
            score = 42,
            summary = "Air and Earth pull in opposite directions - grounded vs free",
            strengths = "Earth can ground Air's scattered energy and help turn ideas into reality. Air can bring fresh perspectives that prevent Earth from getting stuck in ruts. Earth provides stability and structure; Air provides innovation and flexibility. When balanced, you create both foundation (Earth) and growth (Air) - ideas become manifestation, routines evolve rather than stagnate.",
            challenges = "Earth and Air have FUNDAMENTALLY DIFFERENT PRIORITIES. Earth needs stability, routine, security, commitment - Air needs freedom, variety, flexibility, independence. Earth wants to plant roots and build; Air wants to keep options open and explore. What Earth calls 'responsible commitment,' Air calls 'restricting and boring.' What Air calls 'healthy independence,' Earth calls 'unreliable and flaky.' Earth feels anxious with Air's constant changes; Air feels suffocated by Earth's need for structure. Timing conflicts: Earth plans long-term, Air lives in the moment. Financial conflicts: Earth saves for security, Air spends on experiences. Social conflicts: Earth prefers intimate consistency, Air needs social variety. You make each other fundamentally uncomfortable. (This explains 58% of your incompatibility)",
            advice = "Earth must loosen control and embrace some flexibility - not everything needs to be planned and secure. Air must provide some consistency and follow-through - show up when you say you will, honor commitments. Create relationship structure WITH flexibility built in: 'We commit to X, but within that we allow freedom for Y.' Both need to accept that you'll never fully understand the other's needs - Earth will never REALLY get Air's need for freedom, Air will never REALLY get Earth's need for security. Can you respect and accommodate needs you don't share?"
        ),
        ElementInterpretation(
            element1 = "Earth",
            element2 = "Fire",
            score = 45,
            summary = "Earth and Fire create friction - reckless vs cautious",
            strengths = "Fire brings passion, excitement, and motivation to Earth's steady energy. Earth provides grounding, follow-through, and practical support for Fire's dreams. Together you can achieve great things - Fire provides vision and energy, Earth provides strategy and execution. Earth helps Fire finish what they start; Fire prevents Earth from overthinking and never starting. This combination can BUILD - taking Fire's inspiration and Earth's manifestation skills to create real results.",
            challenges = "Fire and Earth operate at FUNDAMENTALLY DIFFERENT SPEEDS and approaches. Fire is impulsive, optimistic, risk-taking; Earth is cautious, realistic, risk-averse. Fire wants to leap; Earth wants to plan. Fire sees Earth as boring, limiting, pessimistic; Earth sees Fire as reckless, irresponsible, immature. Fire feels controlled and dampened by Earth's caution; Earth feels stressed and endangered by Fire's impulsiveness. Conflicts over money (Fire spends, Earth saves), decisions (Fire acts now, Earth researches), lifestyle (Fire wants adventure, Earth wants stability). Fire's enthusiasm is met with Earth's 'but what about...' realism, which kills Fire's spark. Earth's careful planning is met with Fire's 'just do it!' which stresses Earth. You exhaust each other. (This explains 55% of your incompatibility)",
            advice = "Divide responsibilities by natural strengths: Fire handles inspiration/initiation, Earth handles execution/details. Fire: respect Earth's need for security and planning - it's not trying to control you, it's genuine care. Earth: respect Fire's need for excitement and risk - it's not irresponsible, it's how they stay alive. Set 'safe risk' boundaries: agree on an amount of money/time Fire can use for spontaneous adventures while Earth maintains security. This requires both partners truly valuing what the other brings rather than seeing it as a flaw to fix."
        )
    )

    /**
     * Get element compatibility interpretation
     * Returns null if elements are unknown
     */
    fun getElementCompatibility(element1: String, element2: String): ElementInterpretation? {
        // Normalize to capitalized form
        val norm1 = element1.replaceFirstChar { it.uppercase() }
        val norm2 = element2.replaceFirstChar { it.uppercase() }

        // Try both orderings
        return interpretations.firstOrNull {
            (it.element1 == norm1 && it.element2 == norm2) ||
            (it.element1 == norm2 && it.element2 == norm1)
        }
    }

    /**
     * Get all element interpretations for reference
     */
    fun getAllInterpretations(): List<ElementInterpretation> = interpretations
}
