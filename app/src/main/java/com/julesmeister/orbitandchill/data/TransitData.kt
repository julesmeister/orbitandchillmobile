package com.julesmeister.orbitandchill.data

import com.julesmeister.orbitandchill.data.transit.NorthNodeTransits
import com.julesmeister.orbitandchill.data.transit.SouthNodeTransits
import com.julesmeister.orbitandchill.data.transit.SunTransits
import com.julesmeister.orbitandchill.data.transit.MoonTransits
import com.julesmeister.orbitandchill.data.transit.MercuryTransits
import com.julesmeister.orbitandchill.data.transit.MarsTransits
import com.julesmeister.orbitandchill.data.transit.VenusTransits
import com.julesmeister.orbitandchill.data.transit.NeptuneTransits
import com.julesmeister.orbitandchill.data.transit.PlutoTransits
import com.julesmeister.orbitandchill.data.transit.ToLilithTransits
import com.julesmeister.orbitandchill.data.transit.ToChironTransits
import java.time.LocalDateTime

/**
 * Data models for planetary transits
 */

data class Transit(
    val planetName: String,
    val sign: String,
    val degree: Double,
    val retrograde: Boolean = false,
    val transitDateTime: LocalDateTime
)

data class TransitAspect(
    val transitingPlanet: String,
    val natalPlanet: String,  // For transit-to-transit, this will be another transit planet
    val aspectType: String,
    val orb: Double,
    val applying: Boolean,
    val transitDegree: Double,
    val natalDegree: Double,  // For transit-to-transit, this will be the other transit planet's degree
    val exactDate: LocalDateTime?,
    val transitingHouse: Int? = null,
    val natalHouse: Int? = null,
    val transitingSign: String? = null,
    val natalSign: String? = null,
    val isTransitToTransit: Boolean = false,  // NEW: true if this is a transit-to-transit aspect
    val duration: com.julesmeister.orbitandchill.service.TransitDurationService.TransitDuration? = null  // Duration and timing info
)

/**
 * Grouped transit aspects by transiting planet
 */
data class GroupedTransitAspects(
    val transitingPlanet: String,
    val transit: Transit,
    val aspects: List<TransitAspect>,
    val weightedSummary: String,
    val overallTone: AspectTone
)

/**
 * Overall tone/theme of transit aspects
 */
enum class AspectTone {
    HIGHLY_BENEFICIAL,  // Mostly trines and sextiles
    BENEFICIAL,         // Mix with more positive
    MIXED,              // Balanced
    CHALLENGING,        // Mix with more difficult
    HIGHLY_CHALLENGING  // Mostly squares and oppositions
}

/**
 * Transit aspect interpretations
 */
fun getTransitAspectInterpretation(
    transitPlanet: String,
    natalPlanet: String,
    aspectType: String
): String {
    val key = "${transitPlanet.lowercase()}_${aspectType.lowercase()}_${natalPlanet.lowercase()}"

    // Check modular interpretation files first
    NorthNodeTransits.interpretations[key]?.let { return it }
    SouthNodeTransits.interpretations[key]?.let { return it }
    SunTransits.interpretations[key]?.let { return it }
    MoonTransits.interpretations[key]?.let { return it }
    MercuryTransits.interpretations[key]?.let { return it }
    MarsTransits.interpretations[key]?.let { return it }
    VenusTransits.interpretations[key]?.let { return it }
    NeptuneTransits.interpretations[key]?.let { return it }
    PlutoTransits.interpretations[key]?.let { return it }
    ToLilithTransits.interpretations[key]?.let { return it }
    ToChironTransits.interpretations[key]?.let { return it }

    return when (key) {
        // ========================================
        // SUN TRANSITS - Vitality, Identity, Self-Expression (25 interpretations)
        // Duration: ~1 month per sign, aspects last 1-2 days
        // ========================================

        // Sun to Sun (5 aspects)
        "sun_conjunction_sun" -> "Solar return - your birthday season! Renewed vitality and sense of purpose. Year-long cycle begins. Excellent for setting intentions and starting new projects. Personal power is at peak. Celebrate your identity. This is your time to shine. New beginnings favored."
        "sun_opposition_sun" -> "Six months from birthday. Relationships and partnerships highlighted. See yourself through others' eyes. Balance personal needs with partnership demands. Relationship awareness peaks. Objectivity about your path. Harvest what you've been building. Partnership decisions clarified."
        "sun_square_sun" -> "Three or nine months from birthday. Quarter-year crisis of action. Challenges to ego and direction require adjustment. Overcome obstacles through self-awareness. Course corrections needed. Push through resistance. Character building through challenges. Pivot and adapt your goals."
        "sun_trine_sun" -> "Four or eight months from birthday. Harmonious energy flow and natural progress. Things come easily. Leadership and creativity favored. Confidence is well-placed. Express your authentic self. Opportunities align with who you are. Enjoy this smooth period."
        "sun_sextile_sun" -> "Two or ten months from birthday. Moderate opportunities for growth. Good time for networking and self-promotion. Small efforts yield good results. Express yourself with confidence. Minor but beneficial opportunities for advancement. Build on your strengths."

        // Sun to Moon (5 aspects)
        "sun_conjunction_moon" -> "Emotional clarity and inner alignment. Feelings and identity work together. Excellent for introspection and emotional understanding. New emotional beginnings. Women or home matters highlighted. Integrate emotions with goals. Good for domestic matters and self-care. Monthly renewal point."
        "sun_opposition_moon" -> "Emotional tensions with external demands. Home vs. career pull. Feelings oppose what you 'should' do. Seek balance between personal and public life. Full emotional awareness. Relationship and domestic matters come to fruition. Integration of opposing needs required."
        "sun_square_moon" -> "Emotional adjustments needed. Feelings don't match current path. Minor domestic or emotional challenges. Tension between security needs and goals. Temporary emotional discomfort. Adjust approach to nurturing needs. Small course corrections in personal life needed."
        "sun_trine_moon" -> "Emotional ease and contentment. Feelings support your goals naturally. Good for family activities and self-nurturing. Domestic harmony. Women are supportive. Emotions flow smoothly. Excellent day for home matters and personal comfort. Inner peace and confidence."
        "sun_sextile_moon" -> "Gentle emotional harmony. Good time for domestic activities and emotional expression. Feelings support goals mildly. Pleasant day for family and home. Minor emotional insights. Balance work with self-care easily. Comfortable, productive day."

        // Sun to Mercury (5 aspects)
        "sun_conjunction_mercury" -> "Mental clarity and important communications. Express ideas powerfully. Excellent for presentations, writing, important conversations. Identity and thinking align. Make decisions confidently. Sign contracts. Your words carry weight. Mental energy and focus peak. Speak your truth."
        "sun_opposition_mercury" -> "Important communications with others. Debates or negotiations highlighted. Others challenge your ideas constructively. Listen as much as speak. Balance your perspective with others' viewpoints. Partnership communications clarified. Important meetings or agreements with others."
        "sun_square_mercury" -> "Mental tension or communication challenges. Ideas face obstacles. Misunderstandings possible. Think before speaking. Adjust your message or plans. Mental stress or scattered thinking. Information may conflict with goals. Patience with communication issues. Edit and revise."
        "sun_trine_mercury" -> "Easy, effective communication. Writing and speaking flow naturally. Ideas are well-received. Excellent for presentations, teaching, learning. Mental clarity supports goals. Successful negotiations. Your message lands perfectly. Intellectual confidence and success. Enjoy productive mental work."
        "sun_sextile_mercury" -> "Good day for communication and mental work. Ideas flow moderately well. Helpful conversations and connections. Minor learning or teaching opportunities. Mental energy supports goals. Good for routine communications and planning. Productive thinking and writing."

        // Sun to Venus (5 aspects)
        "sun_conjunction_venus" -> "Charm, attractiveness, and social grace peak. Excellent for romance, socializing, creative pursuits. Love and pleasure highlighted. Good for aesthetic work and financial matters. You're attractive to others. Enjoy beauty and relationships. Indulge appropriately. Perfect day for dates or creative work."
        "sun_opposition_venus" -> "Relationship focus and social awareness. Romance through others. Partnership needs highlighted. Balance self-interest with relationship harmony. Others bring pleasure or social opportunities. Good for collaboration on creative or financial matters. Compromise in love brings rewards."
        "sun_square_venus" -> "Mild relationship or financial tensions. Desires don't quite align with current path. Minor social or romantic adjustments needed. Spending urges vs. budget. Temporary disharmony in relationships. Balance pleasure with responsibilities. Small course corrections in love or money."
        "sun_trine_venus" -> "Love, beauty, and pleasure flow naturally. Romance flourishes. Social success and popularity. Creative work succeeds beautifully. Financial opportunities. You're magnetic and attractive. Relationships are harmonious. Excellent for dates, parties, artistic pursuits. Enjoy this delightful energy."
        "sun_sextile_venus" -> "Pleasant social and romantic opportunities. Good day for relationships and creative work. Minor financial opportunities. Social activities are enjoyable. Express affection easily. Small indulgences are appropriate. Gentle charm and attractiveness. Nice day for beauty and pleasure."

        // Sun to Mars (5 aspects)
        "sun_conjunction_mars" -> "Peak energy and assertiveness. Excellent for taking initiative and starting projects. Drive and willpower unite. Physical energy high. Good for sports, competition, leadership. Assert yourself confidently but avoid aggression. Sexual energy strong. Courage and confidence peak. Take bold action."
        "sun_opposition_mars" -> "Confrontations or competitive situations with others. High energy in relationships. Assert yourself in partnerships. Others may challenge or energize you. Balance assertion with cooperation. Competitive dynamics highlighted. Channel energy into productive partnership activities. Manage conflicts constructively."
        "sun_square_mars" -> "Frustration or impatience. Energy feels blocked or misdirected. Minor conflicts or irritations. Avoid impulsive actions or arguments. Tension between desires and current situation. Channel frustration into productive work. Exercise helps. Temporary obstacles to action. Stay cool."
        "sun_trine_mars" -> "Confident, successful action. Energy and goals align perfectly. Excellent for physical activities, competition, starting projects. Courage is well-placed. Sexual confidence and vitality. Leadership comes naturally. Take bold initiatives—they succeed. Productive, energetic, successful day. Go for it!"
        "sun_sextile_mars" -> "Good energy and motivation. Moderate opportunities for action. Physical activities are productive. Minor competitive success. Assertion is supported. Good day for starting tasks or exercising. Steady progress toward goals. Manageable challenges. Productive action."

        // ========================================
        // MOON TRANSITS - Emotions, Instincts, Daily Rhythms (25 interpretations)
        // Duration: ~2.5 days per sign, aspects last 2-6 hours
        // ========================================

        // Moon to Sun (5 aspects)
        "moon_conjunction_sun" -> "Emotional renewal and new beginnings. Good for starting projects aligned with your feelings. Monthly reset. Emotions and identity unite. Fresh emotional perspective. Set intentions. Plant seeds for the month ahead. Your needs are clear. Act on authentic desires."
        "moon_opposition_sun" -> "Emotional peak and full moon energy. Feelings reach culmination. Relationship and emotional awareness highest. Tension between needs and duties. Objectivity about emotions. Bring emotional matters to completion. See situations clearly. Integration of opposing forces."
        "moon_square_sun" -> "Emotional tension and minor adjustments. Feelings don't quite match goals. Temporary emotional discomfort. Adapt to changing moods. Small obstacles or irritations. Crisis of action requiring emotional flexibility. Adjust course slightly. Temporary disharmony resolves quickly."
        "moon_trine_sun" -> "Emotional ease and harmony. Excellent day for anything important. Feelings support goals naturally. Confidence and comfort. Everything flows smoothly. Productive and pleasant. Trust your instincts. Good for meetings, decisions, important activities. Ideal emotional energy."
        "moon_sextile_sun" -> "Gentle emotional support. Pleasant, productive day. Minor opportunities feel right. Instincts guide you well. Comfortable progress. Good for routine activities and self-care. Mild emotional satisfaction. Steady, easy day. Small accomplishments feel good."

        // Moon to Moon (5 aspects)
        "moon_conjunction_moon" -> "Lunar return - monthly emotional reset. Heightened emotions and intuition. Your emotional needs are most clear. Good for starting new emotional patterns. Women and domestic matters highlighted. Listen to your feelings. Monthly introspection. Plant emotional seeds. Honor your needs."
        "moon_opposition_moon" -> "Emotional peak two weeks from lunar return. Feelings reach fullness. Relationship emotions highlighted. See your patterns objectively. Emotional situations come to fruition. Balance needs with others' needs. Emotional clarity and awareness. Culmination of emotional cycles."
        "moon_square_moon" -> "Quarter-moon emotional tension. Feelings are uncomfortable or changeable. Minor emotional adjustments needed. Moodiness or sensitivity. Temporary emotional discomfort. Don't make big decisions now. Nurture yourself. This passes quickly. Emotional course correction."
        "moon_trine_moon" -> "Perfect emotional ease and comfort. Excellent day for self-care and nurturing activities. Emotions flow smoothly. Trust your instincts completely. Domestic harmony. Good for family time, cooking, resting. Emotional contentment. Enjoy this comfortable, safe feeling. Ideal for home activities."
        "moon_sextile_moon" -> "Gentle emotional comfort. Good for routine domestic activities. Minor emotional satisfaction. Instincts are reliable. Pleasant interactions with women or family. Small nurturing activities feel good. Comfortable, stable emotions. Easy, pleasant day for personal matters."

        // Moon to Mercury (5 aspects)
        "moon_conjunction_mercury" -> "Emotions and thinking unite. Good for emotional conversations and journaling. Express feelings verbally. Instincts guide communications. Talk about your needs. Mental understanding of emotions. Good for therapy or meaningful talks. Emotional clarity through words. Share your feelings."
        "moon_opposition_mercury" -> "Emotional communications with others. Feelings vs. logic tension. Important talks about needs. Others may misunderstand emotions or vice versa. Balance feeling with thinking. Listen to emotional content beneath words. Relationship discussions. Emotional awareness through dialogue."
        "moon_square_mercury" -> "Minor emotional communication difficulties. Feelings cloud thinking or vice versa. Temporary moodiness affects conversations. Small misunderstandings. Don't send emotional emails. Think before speaking from feelings. This passes quickly. Emotional static in communication. Be patient."
        "moon_trine_mercury" -> "Easy emotional expression and communication. Talk about feelings naturally. Good for meaningful conversations and emotional writing. Thinking and feeling work together beautifully. Instincts guide words perfectly. Excellent for therapy, journaling, heart-to-hearts. Emotional intelligence peaks."
        "moon_sextile_mercury" -> "Gentle emotional communication. Good for casual conversations about feelings. Minor insights through talking. Comfortable expression of needs. Pleasant exchanges with others. Good for routine emotional check-ins. Small emotional clarity through words. Easy, productive communication."

        // Moon to Venus (5 aspects)
        "moon_conjunction_venus" -> "Emotional warmth and affection. Excellent for romance and social activities. Nurturing love and being loved. Good for beauty treatments and shopping. Emotional indulgence is okay. Express and receive affection easily. Home aesthetics. Cook or create beauty. Emotionally generous and receptive."
        "moon_opposition_venus" -> "Emotional relationship needs highlighted. Seek affection and harmony. Balance giving and receiving love. Others provide or require emotional nurturing. Financial emotions. Spending for comfort. Relationship emotions peak. Give and receive affection in balance. Emotional partnerships emphasized."
        "moon_square_venus" -> "Minor emotional or relationship tensions. Feelings about money or love are uncomfortable. Temporary emotional neediness or withdrawal. Small relationship adjustments. Spending to feel better. Indulgence vs. restraint. Brief discomfort in love. Self-soothe appropriately. This passes."
        "moon_trine_venus" -> "Perfect day for love, beauty, and comfort. Emotions are warm and generous. Excellent for romance, socializing, aesthetic activities. Emotional and romantic needs align. Feel beautiful and loving. Ideal for dates, parties, creative work. Indulge in pleasure. Emotional and social bliss."
        "moon_sextile_venus" -> "Gentle emotional pleasure and social ease. Good for casual socializing and small indulgences. Minor romantic or aesthetic satisfaction. Pleasant emotional exchanges. Comfortable affection. Good for light shopping or beauty activities. Mild emotional warmth. Nice, easy day."

        // Moon to Mars (5 aspects)
        "moon_conjunction_mars" -> "Emotional energy and assertiveness. Good for acting on feelings and defending needs. Emotional courage. Assert yourself about emotional matters. Passion and motivation from feelings. Good for physical work or exercise. Emotional directness. Take initiative from instinct. Channel emotion into action."
        "moon_opposition_mars" -> "Emotional confrontations or passionate connections. Others trigger emotional reactions. Anger or passion in relationships. Assert your emotional needs with others. Sexual or competitive emotional dynamics. Balance emotional assertion with listening. Strong feelings about others. Emotional honesty required."
        "moon_square_mars" -> "Emotional irritability or impatience. Feelings and desires clash. Minor anger or frustration. Impulsive emotional reactions possible. Temporary moodiness or conflict. Exercise helps. Avoid emotional outbursts. Channel frustration productively. This passes quickly. Emotional self-control needed."
        "moon_trine_mars" -> "Perfect emotional energy and motivation. Feelings and actions align beautifully. Excellent for physical work, exercise, asserting needs. Emotional courage and confidence. Productive action from clear feelings. Good for passionate activities. Channel emotions into achievement. Ideal energy and emotional alignment."
        "moon_sextile_mars" -> "Gentle emotional energy and motivation. Good for routine physical activities and small assertions. Minor emotional courage. Act on needs comfortably. Pleasant productivity. Good for exercise or light physical work. Steady emotional energy. Comfortable action from feelings."

        // ========================================
        // MERCURY TRANSITS - Communication, Thinking, Learning (25 interpretations)
        // Duration: ~3 weeks per sign (varies with retrogrades), aspects last 1-2 days
        // ========================================

        // Mercury to Sun (5 aspects)
        "mercury_conjunction_sun" -> "Mental clarity about identity and goals. Excellent for important communications and decisions. Your ideas are clear and authoritative. Good for presentations, writing, signing contracts. Think about your path. Make important plans. Your mind and purpose align. Speak your truth powerfully."
        "mercury_opposition_sun" -> "Important communications with others about your direction. Negotiations or debates about goals. Others challenge your thinking constructively. Listen to feedback. Balance your ideas with others' perspectives. Important meetings or agreements. Mental objectivity about your path through dialogue."
        "mercury_square_sun" -> "Mental tension about your direction. Ideas face obstacles or criticism. Communication challenges regarding goals. Information conflicts with path. Adjust thinking or plans. Temporary mental stress about identity. Revise and adapt. Obstacles to clear communication. Stay flexible."
        "mercury_trine_sun" -> "Easy mental clarity and successful communication about goals. Ideas align with purpose perfectly. Excellent for presentations, writing, teaching about your work. Your message is well-received. Mental confidence about direction. Express yourself clearly. Plan your path effectively. Ideal mental energy."
        "mercury_sextile_sun" -> "Good mental energy for planning and communication. Ideas support goals moderately. Helpful conversations about your direction. Minor learning or teaching opportunities. Mental clarity aids purpose. Good for routine communications and planning. Steady mental progress."

        // Mercury to Moon (5 aspects)
        "mercury_conjunction_moon" -> "Think about feelings and emotional needs. Excellent for therapy, journaling, emotional conversations. Mental understanding of emotions. Communicate feelings clearly. Good for domestic planning. Emotional intelligence peaks. Express needs verbally. Understand your emotional patterns through thinking."
        "mercury_opposition_moon" -> "Important emotional communications with others. Discuss feelings and needs. Others bring emotional information or feedback. Balance thinking with feeling in conversations. Listen to emotional content. Negotiations about domestic or emotional matters. Mental-emotional objectivity through dialogue."
        "mercury_square_moon" -> "Mental-emotional tension. Thinking and feeling don't align. Communication about emotions is difficult. Information upsets feelings. Temporary moodiness affects thinking. Small misunderstandings. Don't send emotional messages now. Let mental-emotional static pass. Adjust communication approach."
        "mercury_trine_moon" -> "Perfect integration of thinking and feeling. Excellent for emotional communication and domestic planning. Express feelings clearly. Emotional conversations flow beautifully. Good for therapy, journaling, heart-to-hearts. Mental understanding of emotions is easy. Trust your emotional intelligence."
        "mercury_sextile_moon" -> "Gentle mental-emotional harmony. Good for casual emotional conversations and domestic planning. Minor insights about feelings. Comfortable expression of emotional needs. Pleasant exchanges. Good for routine emotional check-ins. Small emotional clarity through thinking."

        // Mercury to Mercury (5 aspects)
        "mercury_conjunction_mercury" -> "Mental renewal and new thinking cycle begins. Excellent for learning, writing, starting mental projects. Your mind is sharp and clear. Make plans. Start studies. Sign contracts. Important communications. Mental energy peaks. Begin new intellectual pursuits. Three to four times yearly opportunity."
        "mercury_opposition_mercury" -> "Mental objectivity and important communications. Others bring valuable information or perspectives. Negotiations and agreements highlighted. See your thinking from outside. Balance your ideas with others' input. Important meetings or contracts. Mental awareness through dialogue. Collaborative thinking."
        "mercury_square_mercury" -> "Mental challenges and communication obstacles. Information conflicts or misunderstandings. Ideas face criticism or blocks. Temporary mental stress or confusion. Adjust your thinking or message. Communication delays or difficulties. Revise plans. Mental course correction needed. Stay patient."
        "mercury_trine_mercury" -> "Perfect mental clarity and easy communication. Excellent for all mental work, writing, teaching, learning. Ideas flow smoothly. Conversations are productive. Contracts go well. Your thinking is sharp and effective. Mental ease and success. Ideal for intellectual pursuits. Enjoy this mental flow."
        "mercury_sextile_mercury" -> "Good mental energy and communication. Ideas flow moderately well. Helpful conversations and connections. Minor learning opportunities. Mental work is productive. Good for routine communications and planning. Steady mental progress. Comfortable intellectual work."

        // Mercury to Venus (5 aspects)
        "mercury_conjunction_venus" -> "Charming, diplomatic communication. Excellent for relationship talks, negotiations, artistic writing. Express affection verbally. Good for aesthetic planning and financial discussions. Your words are pleasing. Creative thinking. Sign contracts about art or partnerships. Beautiful, harmonious communication."
        "mercury_opposition_venus" -> "Important relationship or financial communications. Discuss love, money, or aesthetics with others. Negotiations about partnerships or contracts. Others bring pleasant information or feedback. Balance your desires with others' in conversation. Diplomatic dialogue. Collaborative aesthetic or financial planning."
        "mercury_square_venus" -> "Minor communication difficulties in relationships or about money. Conversations about love or finances are uncomfortable. Small disagreements or misunderstandings. Adjust your message about desires. Temporary tension in relationship communications. Avoid difficult financial or romantic talks now. Brief disharmony."
        "mercury_trine_venus" -> "Perfect communication in relationships. Excellent for love letters, relationship talks, financial discussions, artistic writing. Express affection beautifully. Negotiations go smoothly. Creative thinking flows. Your words create harmony and pleasure. Ideal for romantic or aesthetic communications."
        "mercury_sextile_venus" -> "Pleasant, harmonious communication. Good for casual relationship talks and minor financial discussions. Gentle charm in words. Small aesthetic or creative thinking. Comfortable expression of affection. Nice conversations. Good for routine relationship or financial communications."

        // Mercury to Mars (5 aspects)
        "mercury_conjunction_mars" -> "Sharp, assertive thinking and communication. Excellent for debates, decisive communication, competitive thinking. Mental energy and quickness peak. Good for strategy and planning action. Assert your ideas confidently. Make bold decisions. Direct, powerful communication. Think and act decisively."
        "mercury_opposition_mars" -> "Debates or arguments with others. Sharp exchanges or competitive thinking. Others challenge your ideas directly. Assert your perspective but listen too. Balance mental assertion with cooperation. Negotiations may be tense but productive. Direct communication with others required. Mental sparring."
        "mercury_square_mars" -> "Mental frustration or argumentative thinking. Ideas face resistance. Communication may be too sharp or defensive. Impulsive speech. Temporary mental impatience or anger. Avoid arguments. Think before speaking sharply. Channel mental energy into productive work, not conflict. Mental course correction."
        "mercury_trine_mars" -> "Confident, effective thinking and communication. Mental energy is sharp and productive. Excellent for debates, strategic planning, decisive communication. Assert ideas successfully. Quick, clear thinking. Good for competitive or bold communications. Mental and verbal confidence. Productive mental work."
        "mercury_sextile_mars" -> "Good mental energy and assertive communication. Ideas are clear and direct. Minor opportunities for decisive thinking. Productive mental work. Comfortable assertion of ideas. Good for routine strategy or planning. Steady mental and verbal energy."

        // ========================================
        // VENUS TRANSITS - Love, Beauty, Values, Money (25 interpretations)
        // Duration: ~4 weeks per sign (varies with retrogrades), aspects last 1-2 days
        // ========================================

        // Venus to Sun (5 aspects)
        "venus_conjunction_sun" -> "Peak charm, attractiveness, and social grace. Excellent for romance, socializing, creative pursuits, financial matters. You radiate beauty and magnetism. Good for important social events or relationship talks. Indulge appropriately. Perfect day for dates, parties, aesthetic work. Enjoy love and pleasure."
        "venus_opposition_sun" -> "Relationship focus and romantic opportunities through others. Partners bring love or pleasure. Balance self-interest with relationship harmony. Social awareness peaks. Good for collaborative creative or financial work. Others find you attractive. Compromise in partnerships brings benefits. Relationship-centered day."
        "venus_square_sun" -> "Mild tensions between desires and goals. Pleasure vs. duty. Relationship or financial adjustments needed. Spending urges vs. budget. Social obligations vs. personal goals. Temporary disharmony in love or money. Balance indulgence with responsibilities. Small course corrections. Brief discomfort."
        "venus_trine_sun" -> "Perfect day for love, beauty, and pleasure. Romance and creativity flourish naturally. Social success guaranteed. Financial opportunities align with goals. You're irresistibly attractive. Relationships are harmonious. Excellent for dates, parties, creative work, financial matters. Enjoy this beautiful energy fully."
        "venus_sextile_sun" -> "Pleasant social and romantic opportunities. Good for relationships, creative work, financial matters. Minor opportunities for pleasure or money. Social activities are enjoyable. Express yourself attractively. Small indulgences feel right. Gentle charm supports goals. Nice, pleasant day."

        // Venus to Moon (5 aspects)
        "venus_conjunction_moon" -> "Emotional warmth, affection, and comfort. Excellent for nurturing relationships and domestic beauty. Love and emotional needs unite. Good for shopping, decorating, cooking. Emotional generosity and receptivity. Express and receive affection naturally. Home comforts and pleasures. Emotional indulgence feels right."
        "venus_opposition_moon" -> "Emotional relationship needs and social connections. Seek affection and comfort through others. Balance giving and receiving nurturing. Partnership emotions highlighted. Others provide emotional pleasure. Financial or aesthetic decisions affect home. Emotional-social awareness. Share comfort and affection."
        "venus_square_moon" -> "Minor emotional-social tensions. Feelings about relationships or money are uncomfortable. Temporary emotional neediness or social withdrawal. Small relationship adjustments. Spending for emotional comfort. Indulgence vs. emotional needs. Brief discomfort in love or home. Self-soothe wisely. This passes."
        "venus_trine_moon" -> "Perfect emotional-social harmony. Excellent for romance, family activities, domestic beauty. Love and emotional needs align beautifully. Home comforts flourish. Ideal for dates at home, cooking, decorating, family gatherings. Emotional and romantic bliss. Nurturing relationships feel wonderful. Complete emotional satisfaction."
        "venus_sextile_moon" -> "Gentle emotional pleasure and social ease. Good for casual socializing and domestic comforts. Minor romantic or home satisfaction. Pleasant emotional exchanges. Comfortable affection. Good for light shopping, cooking, family time. Mild emotional warmth. Easy, pleasant domestic or romantic day."

        // Venus to Mercury (5 aspects)
        "venus_conjunction_mercury" -> "Charming, diplomatic, aesthetically pleasing communication. Excellent for love letters, relationship talks, aesthetic writing, financial negotiations. Express affection verbally. Creative thinking flows. Beautiful words and ideas. Sign contracts about partnerships, art, or money. Harmonious, pleasant communication."
        "venus_opposition_mercury" -> "Important relationship or financial communications with others. Discuss love, money, or beauty. Negotiations are pleasant and productive. Others bring agreeable information. Balanced dialogue about desires and aesthetics. Good for contracts about partnerships, art, finance. Collaborative creative or financial planning."
        "venus_square_mercury" -> "Minor communication difficulties about relationships or finances. Conversations about love or money feel uncomfortable. Small disagreements about values or aesthetics. Adjust your message about desires. Temporary tension in relationship communications. Postpone difficult talks about love or money. Brief misunderstandings."
        "venus_trine_mercury" -> "Perfect harmony in relationship and financial communication. Excellent for love letters, romantic conversations, artistic writing, financial planning. Express affection beautifully. Creative ideas flow. Contracts and negotiations go smoothly. Your words create beauty and harmony. Ideal for any love, art, or money talks."
        "venus_sextile_mercury" -> "Pleasant, harmonious communication about relationships or finances. Good for casual love talks and minor financial discussions. Gentle charm in words. Small aesthetic or creative thinking. Comfortable expression of affection and values. Nice conversations. Good for routine relationship or financial communications."

        // Venus to Venus (5 aspects)
        "venus_conjunction_venus" -> "Venus return - yearly renewal of love and values. Excellent for romance, artistic endeavors, financial planning. Relationship and aesthetic energy peaks. Start new relationship patterns or creative projects. Your values are most clear. Social magnetism highest. Perfect for important romantic or creative events. Yearly love and beauty reset."
        "venus_opposition_venus" -> "Relationship awareness and social culmination. See your love patterns objectively. Partnership needs highlighted. Balance personal desires with relationship harmony. Social situations reach fullness. Others bring romantic or financial opportunities. Midpoint in yearly Venus cycle. Relationship objectivity and completion."
        "venus_square_venus" -> "Mild relationship or financial tensions. Values or desires need adjustment. Temporary social or romantic discomfort. Small conflicts about money or love. Spending vs. saving tensions. Course corrections in relationships or aesthetics. Brief disharmony in love or finance. Adjust and rebalance."
        "venus_trine_venus" -> "Perfect harmony in love, beauty, and finances. Romance and creativity flow naturally. Social success is effortless. Financial matters go smoothly. You're exceptionally attractive and magnetic. Relationships are blissful. Excellent for any romantic, social, creative, or financial activities. Pure pleasure and harmony."
        "venus_sextile_venus" -> "Gentle romantic, social, and financial opportunities. Good for relationships and creative work. Minor pleasures and financial gains. Social activities are enjoyable. Comfortable expression of affection. Small indulgences feel right. Mild charm and attractiveness. Pleasant, easy day for love and beauty."

        // Venus to Mars (5 aspects)
        "venus_conjunction_mars" -> "Passion, attraction, and creative energy unite. Excellent for romance, sexual expression, creative work, bold financial moves. Desire and action align. High sexual magnetism. Assertive affection. Good for pursuing romance or artistic projects. Passion drives creation. Take initiative in love. Dynamic, exciting energy."
        "venus_opposition_mars" -> "Passionate relationship dynamics. Sexual or creative tension with others. Attraction and conflict mix. Assert yourself in love or partnerships. Balance desire with cooperation. Dynamic, sometimes challenging romantic energy. Good for addressing relationship passion or conflicts. Energized partnerships. Assertive relating."
        "venus_square_mars" -> "Minor tensions between desire and action. What you want vs. what you do conflicts. Frustration in romance or creativity. Impulsive spending or sexual urges. Temporary relationship friction. Desires feel blocked. Balance passion with patience. Channel creative or sexual energy wisely. Brief romantic or financial tension."
        "venus_trine_mars" -> "Perfect harmony of desire and action. Excellent for romance, sexual expression, creative work, financial initiatives. Passion and harmony unite. Sexual confidence and magnetism. Creative energy flows productively. Take bold romantic or artistic action. Everything you desire comes easily. Ideal passionate, creative energy."
        "venus_sextile_mars" -> "Gentle romantic and creative energy. Good for moderate romantic initiatives and creative work. Minor sexual or passionate satisfaction. Comfortable expression of desires. Pleasant productivity in art or relationships. Small bold moves in love or finance. Steady creative or romantic energy."

        // ========================================
        // MARS TRANSITS - Energy, Action, Assertion, Passion (25 interpretations)
        // Duration: ~6 weeks per sign (varies with retrogrades), aspects last 2-3 days
        // ========================================

        // Mars to Sun (5 aspects)
        "mars_conjunction_sun" -> "Peak energy, drive, and assertiveness. Excellent for taking initiative on important goals. Courage and confidence unite. Perfect for leadership, starting projects, physical challenges. Assert yourself powerfully. Sexual vitality high. Take bold action on your path. Channel intense energy constructively. Dynamic, powerful period."
        "mars_opposition_sun" -> "Confrontations or competitions about goals. Others challenge or energize your path. Assert yourself with partners. Balance assertion with cooperation. Dynamic, sometimes contentious relationship energy. Channel competitive energy into productive partnerships. Direct communication required. Manage conflicts constructively about direction."
        "mars_square_sun" -> "Frustration or obstacles to goals. Energy feels blocked or misdirected. Conflicts about direction. Impatience with your path. Avoid rash actions or ego battles. Temporary friction regarding identity and goals. Channel frustration into productive work. Exercise helps. Manage anger. Course correction needed."
        "mars_trine_sun" -> "Perfect alignment of energy and goals. Excellent for bold action toward purpose. Courage and confidence peak naturally. Leadership succeeds. Physical challenges are conquered. Assert yourself effectively. Sexual confidence and success. Take decisive action—it succeeds. Ideal productive, energetic period for achievements."
        "mars_sextile_sun" -> "Good energy for pursuing goals. Moderate opportunities for assertive action. Physical activities support purpose. Minor competitive success. Comfortable assertion toward objectives. Good for starting projects or taking initiative. Steady, productive energy. Manageable challenges. Forward progress."

        // Mars to Moon (5 aspects)
        "mars_conjunction_moon" -> "Emotional energy and assertiveness. Good for defending emotional needs and acting on feelings. Passion from emotions. Assert your domestic or emotional desires. Emotional courage and directness. Good for physical work or exercise to process feelings. Channel emotional energy into action. Take initiative from instinct."
        "mars_opposition_moon" -> "Emotional confrontations or passionate dynamics. Others trigger strong emotional reactions. Assert emotional needs with partners. Anger or passion in intimate relationships. Balance emotional assertion with listening. Dynamic domestic or partnership energy. Emotional honesty and directness required. Passionate but potentially volatile."
        "mars_square_moon" -> "Emotional irritability and impulsive reactions. Feelings and desires clash. Anger or frustration from emotional triggers. Domestic conflicts or restlessness. Avoid emotional outbursts or rash decisions. Temporary moodiness or aggression. Exercise releases tension. Channel feelings productively. This passes. Emotional self-control crucial."
        "mars_trine_moon" -> "Perfect emotional courage and productive energy. Feelings and actions align beautifully. Excellent for asserting needs, domestic projects, physical work. Emotional confidence and clarity. Productive action from clear feelings. Good for passionate activities and emotional honesty. Ideal energy and emotional alignment. Act on authentic needs."
        "mars_sextile_moon" -> "Gentle emotional energy and motivation. Good for acting on feelings and domestic initiatives. Minor emotional courage. Comfortable assertion of needs. Pleasant productivity. Good for exercise, household projects, or emotional directness. Steady emotional energy. Manageable action from feelings."

        // Mars to Mercury (5 aspects)
        "mars_conjunction_mercury" -> "Sharp, quick thinking and assertive communication. Excellent for debates, strategic planning, decisive communication, mental work requiring energy. Mind and will unite. Good for bold decisions and direct conversations. Mental quickness peaks. Assert ideas powerfully. Think and act decisively. Dynamic mental energy."
        "mars_opposition_mercury" -> "Debates or arguments with others. Sharp, direct communication exchanges. Others challenge your thinking aggressively. Assert your ideas but avoid being combative. Balance mental assertion with listening. Productive but potentially contentious negotiations. Direct, honest communication required. Mental sparring with others."
        "mars_square_mercury" -> "Mental frustration and argumentative communication. Ideas face resistance or criticism. Impulsive or angry speech. Hasty decisions. Temporary mental impatience or combativeness. Avoid unnecessary arguments. Think before speaking sharply. Channel mental energy into work, not conflict. Mental-verbal course correction needed."
        "mars_trine_mercury" -> "Perfect mental energy and confident communication. Excellent for debates, strategic thinking, decisive planning, assertive writing. Ideas are sharp and effective. Mental and verbal courage. Take bold mental initiatives. Quick, clear, productive thinking. Assert ideas successfully. Ideal mental-action alignment."
        "mars_sextile_mercury" -> "Good mental energy and clear communication. Ideas flow with moderate assertiveness. Minor opportunities for decisive thinking or debates. Productive mental work. Comfortable assertion of ideas. Good for strategic planning and direct communication. Steady mental and verbal energy. Forward mental progress."

        // Mars to Venus (5 aspects)
        "mars_conjunction_venus" -> "Passion, attraction, and creative drive unite. Excellent for pursuing romance, sexual expression, passionate creative work, bold financial action. Desire and energy align perfectly. High sexual magnetism and initiative. Assert yourself in love. Take creative or financial risks. Dynamic, exciting romantic and creative energy."
        "mars_opposition_venus" -> "Passionate relationship dynamics and sexual tension. Attraction mixed with conflict. Assert desires in partnerships. Balance passion with harmony. Dynamic, sometimes challenging romantic or creative energy. Good for addressing relationship passion directly. Others bring excitement or friction. Energized, passionate partnerships."
        "mars_square_venus" -> "Frustration between desire and action. Sexual or romantic tensions. Impulsive spending or relationship moves. What you want feels blocked. Temporary passion-harmony conflict. Desires clash with circumstances. Avoid rash romantic or financial decisions. Channel sexual or creative energy wisely. Brief passionate tension."
        "mars_trine_venus" -> "Perfect harmony of passion and pleasure. Excellent for romance, sexual expression, passionate creative work, bold but wise financial action. Desire and action flow beautifully. Sexual confidence and satisfaction. Creative projects succeed dynamically. Pursue love and pleasure boldly. Ideal passionate, harmonious energy."
        "mars_sextile_venus" -> "Gentle passion and creative energy. Good for moderate romantic or creative initiatives. Minor sexual or passionate satisfaction. Comfortable pursuit of desires. Pleasant productivity in relationships or creativity. Small bold moves in love or finance feel right. Steady passionate energy."

        // Mars to Mars (5 aspects)
        "mars_conjunction_mars" -> "Mars return - two-year energy cycle begins. Peak physical energy and drive. Excellent for starting major projects, fitness programs, assertive initiatives. Your willpower is strongest. Take bold action. Start ambitious goals. Sexual vitality peaks. Channel enormous energy constructively. Two-year action cycle launches. Powerful new beginnings."
        "mars_opposition_mars" -> "Confrontations and competitive dynamics. One year from Mars return. Others challenge or oppose your actions. Assert yourself in conflicts or competitions. Balance aggression with strategy. Dynamic, contentious interactions. Channel competitive energy productively. Manage anger and choose battles wisely. Direct action through partnerships."
        "mars_square_mars" -> "Frustration and blocked energy. Quarter-cycle crisis of action. Obstacles test patience and strategy. Anger or impatience builds. Avoid rash actions or unnecessary conflicts. Temporary friction and resistance. Channel frustration into productive work. Exercise releases tension. Course corrections in action strategy. This passes."
        "mars_trine_mars" -> "Perfect energy flow and confident action. Excellent for all physical activities, competitions, ambitious projects, assertive initiatives. Courage and strength align naturally. Sexual confidence and vitality. Everything you do succeeds. Take bold action—energy is optimal. Ideal productive, energetic, successful period."
        "mars_sextile_mars" -> "Good energy and productive action. Moderate opportunities for assertion and physical activities. Minor competitive success. Comfortable initiative and drive. Pleasant productivity. Good for exercise, projects, or assertive moves. Steady energy and progress. Manageable challenges. Forward action."

        // ========================================
        // JUPITER TRANSITS - Expansion, Growth, Opportunity (30 interpretations)
        // Duration: ~1 year per sign, aspects last weeks to months
        // ========================================

        // Jupiter to Sun (5 aspects)
        "jupiter_conjunction_sun" -> "Major growth period. Opportunities expand. Confidence and optimism high. Take leadership roles. Start ambitious projects. Your visibility increases and success comes more easily. Beware of overconfidence or promising too much."
        "jupiter_opposition_sun" -> "Growth through relationships and partnerships. Others bring opportunities. Balance your needs with others' expectations. Expand horizons through collaboration. Legal matters favor you. Avoid overextending yourself in commitments."
        "jupiter_square_sun" -> "Opportunities require effort and adjustment. Tension between growth and current obligations. Avoid overconfidence or taking on too much. Success comes through moderate, realistic expansion. Learn to say no to some opportunities to focus on the best ones."
        "jupiter_trine_sun" -> "Easy, harmonious growth. Things fall into place naturally. Good fortune in career and personal goals. Confidence is well-placed. Excellent for travel, education, publishing, legal matters. Opportunities align with your authentic self. Take advantage of this lucky period."
        "jupiter_sextile_sun" -> "Moderate opportunities for growth. Positive attitude attracts beneficial connections. Good time for networking, learning, and taking calculated risks. Small expansions lead to bigger success. Optimism is justified but still requires some effort."

        // Jupiter to Moon (5 aspects)
        "jupiter_conjunction_moon" -> "Emotional expansion and generosity. Home and family matters flourish. Increased optimism about personal life. Good for real estate, moving, or expanding your living space. Nurturing relationships grow. You feel emotionally abundant and giving. Beware of emotional excess or overindulgence."
        "jupiter_opposition_moon" -> "Emotional growth through relationships. Partner's needs may seem large. Balance home life with public/career demands. Family expansion possible (marriage, children, moving). Generosity toward others but maintain boundaries. Your emotional needs expand."
        "jupiter_square_moon" -> "Emotional restlessness seeking expansion. Tension between security needs and growth urges. Home/family situations require adjustment. Avoid emotional excess or overreacting. Growth comes through addressing domestic challenges. Expand comfort zone gradually."
        "jupiter_trine_moon" -> "Emotional contentment and ease. Home and family life flourish naturally. Generous feelings and good fortune with domestic matters. Excellent for real estate, home improvements, family gatherings. Your emotional needs are easily met. Feel grateful and abundant."
        "jupiter_sextile_moon" -> "Gentle emotional growth and opportunity. Small improvements in home and family life. Good time to expand your living space or nurture relationships. Positive domestic changes. Your emotional wisdom increases. Minor lucky breaks in personal life."

        // Jupiter to Mercury (5 aspects)
        "jupiter_conjunction_mercury" -> "Mental expansion and learning opportunities. Excellent for education, writing, teaching, publishing. Ideas flow abundantly. Travel for learning favored. Legal or philosophical discussions. Contracts and agreements are fortunate. Optimistic thinking opens doors. Beware of overpromising or mental overload."
        "jupiter_opposition_mercury" -> "Mental growth through dialogue and debate. Others challenge your ideas positively. Contracts and agreements with partners. Legal communications favor you. Balance talking with listening. Your ideas reach wider audience through collaboration. Avoid intellectual arrogance."
        "jupiter_square_mercury" -> "Mental restlessness and scattered thinking. Too many ideas or opportunities to pursue. Communication challenges require adjustment. Beware of exaggeration or promising too much. Focus scattered interests. Growth through disciplining mental energy and being selective."
        "jupiter_trine_mercury" -> "Easy mental expansion and successful communication. Writing, teaching, studying flow naturally. Travel and learning bring joy. Contracts and legal matters go smoothly. Your ideas are well-received. Excellent for publishing, marketing, presentations. Opportunities through networking."
        "jupiter_sextile_mercury" -> "Positive mental opportunities. Good time for learning, short trips, or communication projects. Beneficial conversations and connections. Minor opportunities through siblings, neighbors, or local community. Your words carry more weight. Moderate success in intellectual pursuits."

        // Jupiter to Venus (5 aspects)
        "jupiter_conjunction_venus" -> "Love and abundance. Relationships flourish and expand. Financial benefits and good fortune. Romance is generous and optimistic. Excellent for weddings, partnerships, artistic projects. Social popularity increases. Luxury and pleasure are emphasized. Guard against overindulgence or superficial relationships."
        "jupiter_opposition_venus" -> "Relationship growth and partnership opportunities. Others bring love or financial benefits. Marriage or business partnership favored. Balance giving and receiving in relationships. Legal matters regarding partnerships are fortunate. Social expansion through others. Avoid dependency."
        "jupiter_square_venus" -> "Relationship or financial adjustments needed for growth. Tension between desires and resources. Love may feel excessive or unstable. Avoid overspending or overcommitting in relationships. Growth through moderating appetites and choosing quality over quantity."
        "jupiter_trine_venus" -> "Easy abundance in love and money. Relationships are joyful and generous. Financial good fortune. Artistic success and creative flow. Social life is rich and rewarding. Excellent for romance, parties, artistic pursuits. Lucky breaks in love or finance. Enjoy this fortunate period."
        "jupiter_sextile_venus" -> "Gentle opportunities in love and finance. Good time for socializing, dating, or creative projects. Moderate financial gains. Pleasant social connections. Artistic endeavors are supported. Romance has positive potential if you take initiative. Minor luxury or treats are appropriate."

        // Jupiter to Mars (5 aspects)
        "jupiter_conjunction_mars" -> "High energy and confident action. Excellent for starting ambitious projects or physical endeavors. Courage and enthusiasm are strong. Athletic or competitive success. Sexual energy is high. Take bold initiatives but avoid recklessness. Channel energy into productive achievement. Beware of overconfidence in risks."
        "jupiter_opposition_mars" -> "Action through partnership or competition. Others energize your ambitions. Balance assertion with cooperation. Legal or ethical conflicts possible. Channel competitive energy constructively. Success through collaboration if you manage ego. Avoid unnecessary battles or legal disputes."
        "jupiter_square_mars" -> "Excessive energy or impulsive action. Restlessness seeks outlet. Tension between desires and wise action. Avoid reckless risks or conflicts. Impatience with obstacles. Growth through disciplined, ethical action. Channel enthusiasm into productive work, not conflict or speculation."
        "jupiter_trine_mars" -> "Confident, successful action. Energy flows toward goals naturally. Physical and competitive endeavors succeed. Courage is well-placed. Excellent for sports, business ventures, entrepreneurship. Sexual confidence and vitality. Take bold action—risks pay off. Opportunities reward your initiative."
        "jupiter_sextile_mars" -> "Positive energy and moderate opportunities for action. Good time for starting projects or physical activities. Confidence is supported. Minor competitive success. Productive work yields good results. Take measured initiative. Opportunities reward reasonable risks."

        // ========================================
        // SATURN TRANSITS - Structure, Discipline, Maturity (30 interpretations)
        // Duration: ~2.5 years per sign, aspects last months
        // ========================================

        // Saturn to Sun (5 aspects)
        "saturn_conjunction_sun" -> "Major life restructuring period. Increased responsibility and maturity. Your identity is tested and refined. Important career or life direction decisions. Face your limitations honestly. Build solid foundations. Hard work now creates lasting success. This marks a significant turning point—embrace the lessons."
        "saturn_opposition_sun" -> "Relationship responsibilities and commitments. Others demand maturity and accountability. Balance personal goals with partnership obligations. Authority figures or partners test you. Face limitations in relationships squarely. Commitment or separation decisions. Build mature, realistic partnerships."
        "saturn_square_sun" -> "Major challenges to ego and goals. Hard work and perseverance required. Obstacles test your character and resolve. Let go of unrealistic ambitions. Rebuild on solid ground. This is character-building time—difficulties strengthen you. Success comes through patience and discipline."
        "saturn_trine_sun" -> "Stable progress and concrete achievements. Discipline pays off naturally. Career advancement through consistent effort. Authority and responsibility sit comfortably. Build lasting structures with confidence. Your hard work yields tangible results. Excellent for long-term planning and professional goals."
        "saturn_sextile_sun" -> "Moderate opportunities through discipline and maturity. Steady progress in career and goals. Authority figures support your efforts. Take on appropriate responsibilities. Build stable foundations for future success. Hard work is rewarded in practical ways. Good for professional development."

        // Saturn to Moon (5 aspects)
        "saturn_conjunction_moon" -> "Emotional maturity and restructuring. Face feelings honestly, no matter how difficult. Increased responsibility toward family or home. Emotional walls may need dismantling or building. Depression possible—seek support. Restructure emotional life and domestic situation. Let go of unhealthy emotional patterns."
        "saturn_opposition_moon" -> "Balance emotional needs with external demands. Career or public life restricts personal/family time. Others' needs feel burdensome. Maturity required in nurturing relationships. Set healthy boundaries between work and home. Make realistic commitments about caregiving. Build mature emotional partnerships."
        "saturn_square_moon" -> "Emotional challenges and restrictions. Security needs are tested. Home or family situations require difficult adjustments. Feelings of inadequacy or loneliness possible. Face emotional fears. Restructure approach to security and comfort. Growth through accepting emotional limitations and building healthier patterns."
        "saturn_trine_moon" -> "Emotional stability and domestic progress. Build solid home foundations naturally. Family responsibilities are manageable. Mature approach to feelings and security. Excellent for real estate, home improvements, long-term domestic planning. Your emotional discipline creates lasting security. Practical nurturing."
        "saturn_sextile_moon" -> "Moderate emotional maturity and domestic stability. Small but solid improvements in home life. Responsible approach to family matters. Manageable duties toward others. Build reliable emotional foundations gradually. Practical steps toward security yield results. Steady domestic progress."

        // Saturn to Mercury (5 aspects)
        "saturn_conjunction_mercury" -> "Mental discipline and serious thinking. Important decisions and commitments. Concentration improves but thinking may feel heavy. Excellent for detailed work, research, planning. Sign contracts after careful review. Educational commitments. Your words carry more weight—use them wisely. Beware of pessimism or mental rigidity."
        "saturn_opposition_mercury" -> "Mental challenges through others. Communication requires effort and patience. Contracts or agreements involve serious obligations. Others criticize your ideas—listen for valid points. Balance your thoughts with others' perspectives. Legal or educational matters demand maturity. Build realistic collaborative plans."
        "saturn_square_mercury" -> "Mental blocks or communication difficulties. Ideas face obstacles or criticism. Beware of negative thinking or self-doubt. Learning requires extra effort. Focus scattered interests into disciplined study. Growth through patient, careful thinking. Overcome communication fears. Restructure how you think and communicate."
        "saturn_trine_mercury" -> "Disciplined, productive thinking. Excellent for serious study, writing, or research. Communication is authoritative and respected. Contracts and agreements are solid. Long-term planning succeeds. Your ideas have practical value. Build lasting intellectual structures. Professional communications and teaching favored."
        "saturn_sextile_mercury" -> "Moderate mental discipline and focus. Good time for structured learning or detailed work. Communications are taken seriously. Minor contracts or commitments. Steady progress in intellectual pursuits. Practical thinking yields results. Gradual improvement in skills through patient practice."

        // Saturn to Venus (5 aspects)
        "saturn_conjunction_venus" -> "Relationship tests and restructuring. Commit deeper or end relationships that lack foundation. Love becomes more serious and mature. Financial discipline required. Artistic work requires more structure. Face relationship fears and insecurities. Build lasting partnerships through honesty. Guard against emotional coldness or excessive caution in love."
        "saturn_opposition_venus" -> "Relationship commitments through partnership. Others demand more security or commitment. Balance personal desires with relationship obligations. Marriage or business partnership decisions. Love requires work and maturity. Financial partnerships need clear agreements. Build realistic, mutual commitments."
        "saturn_square_venus" -> "Love and financial challenges. Relationships feel restricted or tested. Insecurities about worthiness surface. Difficulty expressing affection. Financial limitations. Avoid withdrawal or settling for less. Growth through facing relationship fears and building self-worth. Restructure approach to love and money."
        "saturn_trine_venus" -> "Stable, mature relationships and finances. Committed love deepens naturally. Financial discipline yields security. Artistic work gains structure and recognition. Older or more mature partners appeal. Loyal, reliable relationships. Excellent for marriage, business partnerships, financial planning. Love is steady and real."
        "saturn_sextile_venus" -> "Moderate relationship and financial stability. Responsible approach to love and money. Small financial gains through discipline. Relationships deepen through practical support. Good for formalizing partnerships or making modest financial commitments. Steady, reliable progress in relationships."

        // Saturn to Mars (5 aspects)
        "saturn_conjunction_mars" -> "Energy restricted and disciplined. Frustration with obstacles to action. Patience and strategic planning required. Build foundations for future action rather than rushing forward. Channel energy into structured work. Sexual energy may decrease or require more effort. Control anger and impulsiveness. Hard work now creates lasting achievements."
        "saturn_opposition_mars" -> "Action requires cooperation and compromise. Others block or challenge your initiatives. Legal or ethical conflicts possible. Balance assertion with mature cooperation. Control impatience and anger in partnerships. Channel competitive energy into disciplined work. Build mature, strategic approaches to conflict."
        "saturn_square_mars" -> "Frustration and blocked energy. Obstacles to action test your patience. Anger or resentment builds if not managed. Avoid reckless action or giving up. Channel frustration into disciplined, strategic work. Face fears about power and assertion. Growth through mature, controlled action. Build strength through adversity."
        "saturn_trine_mars" -> "Controlled, effective action. Discipline and energy work together naturally. Excellent for projects requiring sustained effort. Authority and initiative combine successfully. Physical endurance and strategic planning succeed. Professional ambitions advance through determined work. Build lasting achievements through patient, persistent action."
        "saturn_sextile_mars" -> "Moderate opportunities through disciplined action. Steady, strategic progress toward goals. Physical work yields solid results. Controlled energy and patience pay off. Good time for structured exercise or skill-building. Professional advancement through consistent effort. Manageable challenges build strength."

        // ========================================
        // URANUS TRANSITS - Change, Liberation, Awakening (30 interpretations)
        // Duration: ~7 years per sign, aspects last months to a year
        // ========================================

        // Uranus to Sun (5 aspects)
        "uranus_conjunction_sun" -> "Revolutionary period of identity transformation. Sudden changes to self-expression and life direction. Liberation from old patterns. Authentic self emerges. Sudden opportunities or disruptions. Need for freedom and independence intensifies. Break from conformity. Embrace your uniqueness. Expect the unexpected—this is awakening time."
        "uranus_opposition_sun" -> "Sudden relationship changes and disruptions. Others bring unexpected freedom or chaos. Partnerships require independence and flexibility. Conventional relationships feel restrictive. Attract unusual or unconventional people. Balance freedom with connection. Sudden separations or surprising new relationships possible."
        "uranus_square_sun" -> "Unexpected disruptions to identity and goals. Sudden changes challenge your path. Restlessness and need for freedom clash with current life. Break free from limitations—even if uncomfortable. Rebel against restrictions. Find balance between change and stability. Breakthroughs come through crisis. Embrace liberation."
        "uranus_trine_sun" -> "Easy, positive changes and breakthroughs. Innovation and originality flow naturally. Sudden opportunities align with your authentic self. Freedom and independence come without disruption. Express uniqueness confidently. Excellent for technology, innovation, original work. Embrace progressive changes—they benefit you. Exciting period of effortless evolution."
        "uranus_sextile_sun" -> "Moderate opportunities for positive change. Gentle awakening and innovation. Good time to try new approaches or embrace technology. Express individuality in manageable ways. Minor but beneficial disruptions. Networking with unconventional people. Gradual liberation from old patterns. Openness to change brings rewards."

        // Uranus to Moon (5 aspects)
        "uranus_conjunction_moon" -> "Emotional breakthroughs and liberation. Sudden changes in home, family, or emotional life. Need for domestic freedom. Unconventional living situations appeal. Break from family patterns. Emotional unpredictability. Sudden moves or housing changes. Free yourself from emotional dependencies. Expect unexpected domestic events. Authenticity in feelings emerges."
        "uranus_opposition_moon" -> "Sudden changes in relationships affect emotional security. Partners disrupt domestic life or bring exciting changes. Balance emotional needs with freedom. Home vs. career conflicts. Unexpected family developments. Others challenge your emotional patterns. Need space in relationships. Sudden domestic or partnership changes."
        "uranus_square_moon" -> "Emotional restlessness and sudden domestic disruptions. Security needs clash with need for freedom. Home or family situations change unexpectedly. Emotional breakthroughs through crisis. Let go of emotional dependencies. Beware of impulsive emotional reactions. Rebuild security on authentic foundations. Growth through embracing emotional freedom."
        "uranus_trine_moon" -> "Easy emotional liberation and positive domestic changes. Home life improves through innovation. Family situations evolve beneficially. Emotional breakthroughs bring freedom without chaos. Good for moving, renovating, or unconventional living. Express feelings authentically. Domestic changes feel exciting and right. Emotional independence grows naturally."
        "uranus_sextile_moon" -> "Gentle emotional awakening and domestic improvement. Small positive changes in home or family. Try new approaches to security and comfort. Minor but beneficial domestic innovations. Emotional patterns shift gradually. Good time for modest home changes or exploring new emotional territories. Openness brings growth."

        // Uranus to Mercury (5 aspects)
        "uranus_conjunction_mercury" -> "Mental breakthroughs and innovative thinking. Sudden insights and eureka moments. Excellent for technology, science, innovation. Communication becomes more original and direct. Learning unusual subjects. Sudden changes in education or communication. Mind works faster and more unconventionally. Beware of scattered thinking. Revolutionary ideas emerge."
        "uranus_opposition_mercury" -> "Sudden mental challenges through others. Debates with unconventional thinkers. Contracts or agreements face unexpected changes. Others bring surprising ideas or disruptive communications. Balance traditional thinking with innovation. Sudden changes in partnerships through ideas or communication. Listen to radical perspectives."
        "uranus_square_mercury" -> "Mental restlessness and communication disruptions. Scattered thinking or information overload. Sudden changes in plans or ideas. Difficulty focusing. Nervous tension. Revolutionary thinking meets practical obstacles. Beware of rash decisions or impulsive communication. Channel mental energy into innovative projects. Breakthroughs through crisis."
        "uranus_trine_mercury" -> "Brilliant insights and easy innovation. Mental breakthroughs flow naturally. Excellent for technology, writing, teaching unconventional subjects. Communication is original and well-received. Sudden positive opportunities through ideas. Networking with innovative thinkers. Learning new technologies easily. Mind is sharp, quick, inventive."
        "uranus_sextile_mercury" -> "Moderate mental innovation and fresh perspectives. Good time to learn new skills or technologies. Beneficial communications with unconventional people. Minor mental breakthroughs. Try new ways of thinking or communicating. Short trips or connections bring interesting surprises. Openness to new ideas rewards."

        // Uranus to Venus (5 aspects)
        "uranus_conjunction_venus" -> "Revolutionary changes in love and values. Sudden romantic attractions or relationship changes. Unconventional relationships appeal. Freedom in love becomes essential. Sudden financial changes—windfalls or losses. Artistic breakthroughs. Need for excitement in relationships. Conventional romance feels boring. Embrace authentic relating. Expect sudden romantic or financial events."
        "uranus_opposition_venus" -> "Sudden relationship changes through partners. Others bring excitement or disruption to love. Unconventional people attract you. Balance commitment with freedom. Partnership requires flexibility. Sudden engagements or breakups possible. Financial changes through others. Allow relationships space and independence. Traditional partnerships feel restrictive."
        "uranus_square_venus" -> "Relationship and financial disruptions. Love feels unstable or exciting. Tension between freedom and commitment. Sudden attractions or breakups. Financial unpredictability. Resist settling or clinging. Let relationships evolve authentically. Avoid impulsive financial decisions. Growth through embracing authentic desires. Liberation from unsatisfying relationships."
        "uranus_trine_venus" -> "Exciting, positive changes in love and money. Sudden romantic opportunities that feel right. Financial windfalls or innovations. Artistic breakthroughs. Unconventional relationships flourish. Freedom and love combine harmoniously. Social life becomes more interesting. Embrace romantic excitement—it benefits you. Creative and financial innovation flows."
        "uranus_sextile_venus" -> "Gentle romantic and financial opportunities. Small positive changes in relationships or money. Try new social activities or dating approaches. Moderate financial innovations. Good time to explore unconventional art or relationships. Openness to change in love brings pleasant surprises. Minor romantic excitement."

        // Uranus to Mars (5 aspects)
        "uranus_conjunction_mars" -> "Sudden bursts of energy and revolutionary action. Impulsive, courageous initiatives. Excellent for innovation, invention, entrepreneurship. Sexual experimentation. Sudden opportunities for bold action. Nervous energy high—need physical outlet. Beware of accidents through recklessness. Channel energy into original projects. Break free through decisive action. Expect unexpected events requiring quick response."
        "uranus_opposition_mars" -> "Sudden conflicts or energizing partnerships. Others provoke action or bring exciting opportunities. Unexpected competition or collaboration. Impulse to assert freedom clashes with relationships. Sexual tensions or excitement. Sudden confrontations. Channel competitive energy into innovation. Balance assertion with cooperation. Avoid unnecessary battles."
        "uranus_square_mars" -> "Impulsive action and sudden conflicts. Restless energy seeks outlet. Tension between desires and circumstances. Accident-prone—slow down. Angry outbursts possible. Avoid reckless risks. Channel frustration into innovative action. Break patterns through conscious choice, not impulse. Growth through managing erratic energy. Revolutionary but dangerous period."
        "uranus_trine_mars" -> "Confident, innovative action succeeds. Energy and originality combine perfectly. Excellent for entrepreneurship, sports, competition. Take bold, original initiatives—they pay off. Sexual confidence and experimentation. Physical and mental energy high. Quick, decisive action brings breakthroughs. Original projects succeed. Exciting, productive period."
        "uranus_sextile_mars" -> "Moderate opportunities for innovative action. Good energy for trying new approaches. Physical or competitive experimentation. Minor breakthroughs through initiative. Try new sports, exercises, or activities. Take measured risks in original directions. Productive innovation through action. Gentle excitement in physical or sexual life."

        // ========================================
        // NEPTUNE TRANSITS - Spirituality, Dissolution, Inspiration (30 interpretations)
        // Duration: ~14 years per sign, aspects last 1-2 years
        // ========================================

        // Neptune to Sun (5 aspects)
        "neptune_conjunction_sun" -> "Spiritual awakening and ego dissolution. Identity becomes more fluid and compassionate. Confusion about life direction possible. Seek meaning beyond material success. Creative and spiritual inspiration high. Beware of deception or self-deception. Boundaries weaken—set healthy limits. Escape through spirituality, art, not substances. Deep soul transformation. Your sense of self becomes more universal."
        "neptune_opposition_sun" -> "Relationship idealization or disillusionment. Attracted to spiritual or artistic partners. Others may deceive or inspire you. Boundaries with people unclear. Compassion for partners grows. Beware of martyrdom or victimhood in relationships. See people clearly, not through rose-colored glasses. Spiritual connection through relationships. Balance compassion with discernment."
        "neptune_square_sun" -> "Identity confusion and spiritual crisis. Who you thought you were dissolves. Reality vs. ideal clash painfully. Beware of deception, especially self-deception. Avoid escapism through substances or fantasy. Face confusion honestly. Spiritual seeking intensifies. Let go of ego attachments. Rebuild identity on spiritual foundations. This difficult period births authentic self."
        "neptune_trine_sun" -> "Creative and spiritual inspiration flows naturally. Identity expands to include compassion and artistry. Connection to divine feels easy. Excellent for creative work, healing, spirituality. Intuition is strong and trustworthy. Help others through natural compassion. Artistic success. Spiritual growth without confusion. Embrace your higher nature—it manifests beautifully."
        "neptune_sextile_sun" -> "Gentle spiritual and creative opportunities. Compassion and imagination increase moderately. Good time for artistic projects or spiritual practice. Intuition supports goals. Minor creative or spiritual breakthroughs. Connection to something beyond self grows. Incorporate spirituality or creativity into identity gradually. Beneficial mystical experiences."

        // Neptune to Moon (5 aspects)
        "neptune_conjunction_moon" -> "Enhanced intuition and emotional sensitivity. Deep emotional and spiritual connection. Psychic abilities increase. Boundaries dissolve—absorb others' feelings. Creative inspiration through emotions. Home life becomes more spiritual or confused. Beware of emotional escapism or victimhood. Family illusions surface. Channel sensitivity into art or healing. Profound emotional and spiritual transformation."
        "neptune_opposition_moon" -> "Emotional idealization in relationships. Partners seem more spiritual or deceptive. Confusion about emotional needs. Others drain emotional energy—set boundaries. Home vs. relationship confusion. Compassion for partners but maintain clarity. Spiritual connection through family or relationships. Beware of emotional martyrdom. See domestic situations clearly."
        "neptune_square_moon" -> "Emotional confusion and vulnerability. Security needs unclear or unrealistic. Home or family illusions shatter. Emotional boundaries weak—protect yourself. Beware of escapism through substances, food, fantasy. Depression or spiritual crisis possible. Let go of emotional illusions. Face feelings honestly. Rebuild emotional life on realistic spiritual foundations. Difficult but transformative period."
        "neptune_trine_moon" -> "Deep emotional and spiritual connection. Intuition and compassion flow naturally. Home becomes sanctuary. Family life is spiritually nourishing. Creative inspiration through emotions. Excellent for artistic work, healing, meditation. Psychic abilities develop beautifully. Emotional sensitivity is gift, not burden. Trust your intuition—it guides you well. Profound peace possible."
        "neptune_sextile_moon" -> "Gentle emotional and spiritual growth. Increased compassion and intuition. Good time for spiritual practice or creative projects. Home life benefits from more peace. Minor psychic or artistic experiences. Emotional boundaries soften healthily. Trust feelings and instincts. Subtle spiritual or emotional insights. Incorporate meditation or art into daily life."

        // Neptune to Mercury (5 aspects)
        "neptune_conjunction_mercury" -> "Enhanced imagination and intuitive thinking. Excellent for creative writing, poetry, music. Psychic impressions increase. Beware of scattered thinking or deception. Difficulty with facts, details, or logical thought. Communication may be unclear. Avoid important contracts—read fine print carefully. Channel mental energy into art or spirituality. Inspired ideas but difficulty manifesting them. Trust intuition over logic now."
        "neptune_opposition_mercury" -> "Communication confusion through relationships. Others may deceive or inspire you through words. Contracts require extra caution. Misunderstandings with partners likely. Balance intuitive knowing with clear facts. Spiritual or creative collaboration possible. Listen for truth beneath words. Beware of believing everything you hear. Seek clarity in all communications."
        "neptune_square_mercury" -> "Mental confusion and communication difficulties. Scattered thinking or information overload. Deception possible—trust your gut. Difficulty focusing on practical matters. Important decisions feel unclear. Beware of lies, including self-deception. Channel mental energy into creative or spiritual pursuits, not important contracts. Face mental fog honestly. Clarity returns eventually. Trust intuition but verify facts."
        "neptune_trine_mercury" -> "Inspired, imaginative thinking flows naturally. Excellent for creative writing, music, poetry, spirituality. Intuition and intellect work together beautifully. Communication is compassionate and inspiring. Teaching or learning spiritual subjects. Psychic insights are clear. Trust your imagination and intuition fully—they're unusually accurate now. Artistic and spiritual learning flourishes."
        "neptune_sextile_mercury" -> "Moderate creative and intuitive thinking. Good time for imaginative projects or spiritual study. Communications have more compassion. Minor psychic or creative insights. Incorporate meditation or creative practices into learning. Balance logic with intuition gently. Subtle spiritual understanding develops. Good for poetry, music, or mystical subjects."

        // Neptune to Venus (5 aspects)
        "neptune_conjunction_venus" -> "Romantic idealization and spiritual love. Unconditional love possible or painful disillusionment. Attracted to spiritual or artistic partners. Boundaries in love dissolve—may lose yourself in others. Creative and artistic inspiration peak. Financial confusion—avoid major money decisions. See partners clearly, not idealistically. Compassionate love vs. martyrdom. This transforms your capacity for love—handle carefully."
        "neptune_opposition_venus" -> "Partners idealized or deceiving. Others seem perfect then disappoint. Love requires spiritual connection. Financial matters through partnerships unclear. Balance romantic dreams with reality. Beware of being drained emotionally or financially by others. Compassion for partners but maintain boundaries. Spiritual or artistic collaboration. Set clear relationship expectations."
        "neptune_square_venus" -> "Romantic disillusionment and financial confusion. Relationships or money situations are unclear or deceptive. Love feels unrealistic or disappointing. Avoid major financial decisions or romantic commitments. See situations clearly. Beware of victimhood or sacrificing too much. Growth through releasing romantic illusions and building realistic, spiritual love. Painful but necessary dissolution."
        "neptune_trine_venus" -> "Spiritual, unconditional love flows naturally. Romantic ideals manifest beautifully. Artistic inspiration and success. Compassionate relationships. Financial intuition is accurate. Excellent for creative arts, music, healing work. Love feels transcendent yet real. Attract spiritual or artistic partners. Express love through creativity and compassion. Magical romantic and creative period."
        "neptune_sextile_venus" -> "Gentle romantic and creative inspiration. Increased compassion in relationships. Good time for artistic projects or spiritual partnership work. Minor romantic or creative fantasies manifest. Financial intuition helps in small ways. Incorporate art, music, or spirituality into relationships. Subtle but beautiful romantic or artistic experiences."

        // Neptune to Mars (5 aspects)
        "neptune_conjunction_mars" -> "Energy dissolves or becomes spiritualized. Drive unclear or redirected to spiritual/artistic goals. Sexual energy may decrease or become more spiritual/tantric. Beware of undermined willpower or passive-aggressive behavior. Avoid substances—extra vulnerable. Channel energy into creative, healing, or spiritual work. Physical boundaries weak—protect yourself. Confusion about what you want. Find spiritual warrior within."
        "neptune_opposition_mars" -> "Others undermine or spiritualize your energy. Partners seem passive or deceptive about their wants. Sexual confusion or spiritual connection. Conflicts lack clarity. Beware of passive-aggressive dynamics. Channel competitive energy into compassionate action. Spiritual or artistic collaboration. Assert boundaries clearly. See others' motivations realistically. Balance action with surrender."
        "neptune_square_mars" -> "Energy undermined and desires confused. Difficulty taking action or knowing what you want. Sexual confusion or disappointment. Anger may become passive-aggressive or dissolve into depression. Avoid escapism through substances or fantasy. Face lack of motivation honestly. Channel energy into creative or healing work. Beware of being deceived or victimized. Rebuild willpower on spiritual foundations."
        "neptune_trine_mars" -> "Energy flows into spiritual, creative, or healing action. Motivation aligns with compassion. Excellent for creative work, healing practices, spiritual pursuits. Sexual energy becomes more tantric or spiritual. Assert yourself with grace. Take inspired action. Energy and spirituality combine beautifully. Physical work has spiritual purpose. Productive, meaningful action flows naturally."
        "neptune_sextile_mars" -> "Gentle opportunities for spiritual or creative action. Moderate inspiration in physical pursuits. Good time for yoga, dance, healing arts. Sexual energy has more subtlety. Incorporate spirituality into action. Compassionate assertion. Minor opportunities to channel energy into art or healing. Gradual refinement of desires toward spiritual goals."

        // ========================================
        // PLUTO TRANSITS - Transformation, Power, Rebirth (30 interpretations)
        // Duration: ~20 years per sign, aspects last 2-3 years
        // ========================================

        // Pluto to Sun (5 aspects)
        "pluto_conjunction_sun" -> "Total transformation of identity and life direction. Death and rebirth of self. Intense psychological work and self-examination. Power struggles or empowerment. Face shadow self honestly. Old identity must die for authentic self to emerge. Crisis may force transformation. Obsessive focus on goals. Profound personal power develops. This is once-in-a-lifetime rebirth—embrace depth work."
        "pluto_opposition_sun" -> "Intense relationships and power dynamics. Others force you to transform. Partnerships involve control or empowerment. Face shadow through relationships. Deep psychological work through others. Obsessive or transformative relationships. Balance power—neither dominate nor submit. Relationship endings and beginnings are profound. Transform through partnerships or confrontation."
        "pluto_square_sun" -> "Forced transformation through crisis. Power struggles with authority or circumstances. Identity crisis requiring deep change. Let go of control. Old self dies painfully but necessarily. Face fears about power and survival. Obsessions or compulsions surface. Growth through surrendering and rebuilding from scratch. Psychological depth work essential. Phoenix rises from ashes."
        "pluto_trine_sun" -> "Empowering transformation flows naturally. Personal power increases without crisis. Deep self-understanding develops easily. Excellent for psychology, research, transformation work. Leadership through authentic power. Profound insights about self and life. Influence others through depth and authenticity. Regenerate naturally. Embrace your power—it manifests positively."
        "pluto_sextile_sun" -> "Moderate opportunities for transformation and empowerment. Gradual deepening of self-understanding. Good time for psychological work or power development. Minor but meaningful transformations. Subtle increase in personal power. Opportunities to face fears and shadows in manageable ways. Growth through depth work without crisis."

        // Pluto to Moon (5 aspects)
        "pluto_conjunction_moon" -> "Emotional transformation and psychological healing. Deep feelings and old wounds surface. Family or childhood patterns require facing. Intense emotional experiences. Home or family crises possible. Compulsive or obsessive feelings. Face emotional truth, however dark. Profound emotional healing and regeneration possible. Relationships become more intense. This transforms your emotional life at the deepest level."
        "pluto_opposition_moon" -> "Intense emotional experiences through relationships. Others trigger deep feelings and wounds. Partners demand emotional honesty and depth. Power struggles in intimate relationships. Face shadow through family or partners. Compulsive emotional patterns. Transform through intimate relationships. Balance emotional power. Deep healing through confronting relationship dynamics."
        "pluto_square_moon" -> "Emotional crisis and forced transformation. Security needs challenged profoundly. Home or family crises require deep change. Face emotional wounds and compulsions. Depression or intense feelings surface. Let go of emotional control. Rebuild emotional life from foundations. Growth through confronting deepest fears. Painful but ultimately healing period."
        "pluto_trine_moon" -> "Deep emotional healing flows naturally. Profound psychological insights. Excellent for therapy, emotional work, healing others. Face feelings with courage and truth. Family or domestic transformation is positive. Intense feelings are manageable and healing. Emotional power and wisdom increase. Trust your depth—it heals and transforms naturally."
        "pluto_sextile_moon" -> "Moderate opportunities for emotional healing. Gradual psychological deepening. Good time for therapy or self-examination. Minor but meaningful emotional transformations. Slowly face old wounds and patterns. Gentle increase in emotional power. Small steps toward profound healing. Manageable intensity in feelings and family."

        // Pluto to Mercury (5 aspects)
        "pluto_conjunction_mercury" -> "Intense, penetrating thinking and communication. Obsessive mental focus. Excellent for research, investigation, psychology. Uncover secrets or hidden information. Communication has more power and intensity. Face mental obsessions or compulsions. Words carry transformative weight. Beware of obsessive thinking or paranoia. Channel mental intensity into depth research. Thinking becomes psychological and transformative."
        "pluto_opposition_mercury" -> "Intense communications and mental power struggles. Others challenge your thinking powerfully. Debates or negotiations involve control. Face shadow through ideas and words. Contracts may involve power dynamics. Deep conversations transform. Balance mental power. Avoid manipulative communication. Learn from intense exchanges. Psychological insights through others."
        "pluto_square_mercury" -> "Mental intensity and communication crises. Obsessive thinking or paranoia possible. Ideas face profound challenges. Communication involves power struggles. Beware of manipulative words or thoughts. Face mental compulsions. Transform thinking patterns from foundations. Growth through brutal mental honesty. Penetrating insights emerge from crisis."
        "pluto_trine_mercury" -> "Powerful, transformative thinking and communication. Excellent for research, investigation, writing about depth topics. Words have natural power and influence. Psychological insights flow easily. Deep learning succeeds. Teaching or counseling is powerful. Mental focus is intense but productive. Trust your penetrating mind—it sees truth and transforms others."
        "pluto_sextile_mercury" -> "Moderate mental depth and power. Good time for research or psychological study. Communications have more impact. Minor investigative or transformative thinking. Gradual deepening of mental processes. Opportunities to explore taboo or deep subjects. Slowly develop penetrating mind. Manageable intensity in thinking."

        // Pluto to Venus (5 aspects)
        "pluto_conjunction_venus" -> "Total transformation of love, relationships, and values. Intense, obsessive romantic attractions. Power dynamics in relationships. Face relationship shadow and patterns. Old relationships may end; profound new ones begin. Financial transformation—major gains or losses. Artistic work becomes deeper and more powerful. Heal through facing relationship truth. Love becomes intense, sexual, transformative."
        "pluto_opposition_venus" -> "Intense partnerships and power struggles in love. Others bring transformation or control. Obsessive attractions or confrontations. Balance power in relationships. Face shadow through partners. Financial power dynamics with others. Deep, sexual, transformative relationships. Avoid manipulation or being manipulated. Partnership requires honesty and surrender."
        "pluto_square_venus" -> "Relationship and financial crises force transformation. Love involves power struggles or obsession. Relationship patterns must change profoundly. Face fears about worthiness and love. Financial loss or gain through crisis. Avoid controlling or being controlled in relationships. Growth through releasing old relationship patterns. Painful but necessary transformation of love."
        "pluto_trine_venus" -> "Powerful, transformative love flows naturally. Deep, sexual, intimate relationships. Financial power and gains. Artistic work has profound depth. Attract intense but positive relationships. Natural magnetism and charisma. Love heals and empowers. Excellent for committed partnerships, financial investments, depth artistic work. Trust your powerful attraction—it's genuine."
        "pluto_sextile_venus" -> "Moderate transformation in love and money. Gradual deepening of relationships. Good time for financial investments or intense artistic work. Minor but meaningful relationship or financial transformations. Slowly develop deeper capacity for intimacy. Small increases in financial power. Manageable intensity in love."

        // Pluto to Mars (5 aspects)
        "pluto_conjunction_mars" -> "Intense energy, willpower, and drive. Compulsive action and powerful motivation. Sexual energy extremely high. Excellent for achievement, ambition, transformation. Power struggles or empowerment. Face anger and aggression honestly. Obsessive pursuit of goals. Beware of ruthlessness or violence. Channel enormous energy into constructive transformation. This is warrior rebirth—use power wisely."
        "pluto_opposition_mars" -> "Power struggles and intense conflicts with others. Partners or competitors trigger aggressive energy. Sexual intensity or confrontations. Balance power in action. Face shadow through competition or conflict. Avoid violence or manipulation. Channel competitive energy into transformation. Deep sexual connections or struggles. Assert power without domination."
        "pluto_square_mars" -> "Forced transformation through conflict or crisis. Intense frustration and blocked energy. Power struggles or confrontations. Face anger, violence, and shadow aggression. Energy feels compulsive or destructive. Avoid rash action or violence. Channel intensity into constructive transformation. Growth through facing and integrating shadow power. Dangerous but potentially empowering period."
        "pluto_trine_mars" -> "Powerful, transformative action flows naturally. Enormous energy and effectiveness. Excellent for achievement, athletics, surgery, transformation work. Sexual magnetism and power. Natural leadership and influence. Take bold action—your power is real. Face challenges with courage and strength. Profound accomplishments through determined effort. Trust your power—it manifests constructively."
        "pluto_sextile_mars" -> "Moderate opportunities for powerful action. Gradual increase in energy and willpower. Good time for challenging projects or physical transformation. Minor but meaningful empowerment. Slowly develop deeper strength. Opportunities to assert power in appropriate ways. Manageable intensity in action and sexuality. Build power through focused effort."

        // ========================================
        // JUPITER TO OUTER PLANETS - Growth meets Evolution (25 interpretations)
        // Frequency: Every 12-83 years depending on planet
        // ========================================

        // Jupiter to Jupiter (5 aspects)
        "jupiter_conjunction_jupiter" -> "Jupiter return - 12-year cycle of growth and expansion. Major opportunities for advancement. Philosophy and worldview expand. Travel, education, or spiritual growth emphasized. Luck and fortune increase. Take calculated risks. Expand horizons confidently. This marks a significant growth milestone. Set ambitious but realistic goals for the next 12 years."
        "jupiter_opposition_jupiter" -> "Six years from Jupiter return. Growth awareness and philosophical maturity. See your expansion patterns objectively. Balance optimism with realism. Harvest growth from past six years. Relationship or collaborative expansion. Opportunities through others. Perspective on beliefs and growth patterns. Mid-cycle evaluation and adjustment."
        "jupiter_square_jupiter" -> "Three or nine years from Jupiter return. Growth challenges and expansion adjustments. Opportunities require effort or restraint. Tension between current beliefs and new philosophies. Moderate enthusiasm and expectations. Course corrections in expansion plans. Growth through realistic adjustment. Choose quality opportunities over quantity."
        "jupiter_trine_jupiter" -> "Four or eight years from Jupiter return. Easy, harmonious growth and expansion. Opportunities flow naturally. Philosophy and worldview mature gracefully. Education, travel, or spiritual pursuits succeed. Optimism is well-placed. Lucky breaks align with growth. Enjoy this fortunate, expansive period. Natural maturation of beliefs."
        "jupiter_sextile_jupiter" -> "Moderate growth opportunities and philosophical development. Gentle expansion through effort. Good time for education, travel, or belief exploration. Minor but beneficial opportunities. Optimism supported by realistic action. Gradual philosophical maturation. Small steps toward bigger growth. Network for future expansion."

        // Jupiter to Saturn (5 aspects)
        "jupiter_conjunction_saturn" -> "Expansion meets structure - the 20-year cycle begins. Balance optimism with discipline. Opportunities require hard work and commitment. Growth through realistic planning and effort. Major decisions about expansion and responsibility. Build solid foundations for growth. Ambitious goals need discipline. Mature, sustainable expansion. This marks significant life direction."
        "jupiter_opposition_saturn" -> "Growth vs. limitation tension. Optimism challenged by reality or authority. Balance expansion with responsibility. Others restrict or ground your enthusiasm. Choose between opportunity and duty. Freedom vs. commitment decisions. Growth requires managing limitations. Find middle ground between expansion and discipline. Mature through balancing opposites."
        "jupiter_square_saturn" -> "Growth obstacles and reality checks. Expansion blocked by circumstances or authority. Optimism meets harsh reality. Frustration between desires and limitations. Discipline your enthusiasm. Work harder for opportunities. Growth through accepting and working within limits. Course corrections through realistic assessment. Patience with expansion."
        "jupiter_trine_saturn" -> "Disciplined growth and stable expansion. Opportunities and structure work together naturally. Realistic optimism yields solid results. Excellent for career advancement and long-term planning. Authority supports growth. Hard work meets luck. Build lasting success through disciplined expansion. Mature, well-grounded opportunities. Sustainable growth."
        "jupiter_sextile_saturn" -> "Moderate opportunities through disciplined effort. Growth supported by structure. Good time for realistic expansion and responsible risk-taking. Minor advancement through hard work. Authority figures assist growth. Balance optimism with planning. Gradual, stable expansion. Small but solid opportunities."

        // Jupiter to Uranus (5 aspects)
        "jupiter_conjunction_uranus" -> "Expansion meets liberation - revolutionary growth begins. Sudden, exciting opportunities. Freedom and adventure emphasized. Break from conventional growth paths. Innovative expansion and original thinking. Excellent for entrepreneurship, technology, travel. Unexpected lucky breaks. Embrace change and originality. Growth through liberation. This brings exciting, unconventional opportunities."
        "jupiter_opposition_uranus" -> "Growth through sudden changes or disruptions. Others bring unexpected opportunities or chaos. Balance expansion with stability. Freedom needs vs. growth plans conflict. Sudden relationship or partnership opportunities. Exciting but unpredictable expansion. Growth requires flexibility. Change brings opportunity. Adapt growth plans to unexpected developments."
        "jupiter_square_uranus" -> "Restless expansion and impulsive opportunities. Sudden changes disrupt growth plans. Tension between freedom and wise expansion. Avoid reckless risks or overconfidence in unconventional paths. Unexpected obstacles or opportunities. Growth through managing change. Channel revolutionary energy into realistic innovation. Balance excitement with wisdom."
        "jupiter_trine_uranus" -> "Exciting, positive breakthroughs and expansion. Freedom and growth unite naturally. Sudden opportunities feel right and succeed. Excellent for innovative ventures, technology, travel. Original thinking brings luck. Growth through embracing change and uniqueness. Unexpected good fortune. This is exciting, fortunate, liberating expansion. Trust breakthroughs."
        "jupiter_sextile_uranus" -> "Moderate opportunities through innovation and change. Growth benefits from trying new approaches. Good time for experimental expansion or technological ventures. Minor but exciting opportunities. Gentle liberation supports growth. Openness to change brings benefits. Gradual innovative expansion. Network with unconventional people."

        // Jupiter to Neptune (5 aspects)
        "jupiter_conjunction_neptune" -> "Expansion meets spirituality - faith and inspiration unite. Spiritual growth and creative inspiration peak. Compassion and idealism expand. Excellent for artistic, spiritual, or charitable work. Beware of unrealistic optimism or deception. Dreams feel possible. Intuition guides growth. Faith expands consciousness. This is deeply spiritual, creative expansion. Trust but verify."
        "jupiter_opposition_neptune" -> "Idealism vs. realism in growth. Others bring spiritual opportunities or deception. Dreams challenged by reality. Balance faith with discernment. Expansion through compassion or confusion. Relationships may idealize or disappoint. Spiritual growth through others. See opportunities clearly. Practical mysticism. Avoid over-idealization."
        "jupiter_square_neptune" -> "Unrealistic optimism or spiritual confusion. Growth plans based on illusions. Beware of deception, get-rich-quick schemes, or over-idealization. Faith challenged by reality. Scattered spiritual or creative energy. Growth requires clarity and boundaries. Face illusions honestly. Realistic spiritual or creative expansion. Verify before expanding."
        "jupiter_trine_neptune" -> "Spiritual and creative growth flows naturally. Faith and expansion unite beautifully. Artistic or spiritual opportunities succeed. Compassion brings benefits. Intuition guides growth wisely. Excellent for creative work, spirituality, healing, charity. Dreams manifest gracefully. This is blessed, inspired expansion. Trust your vision—it's real."
        "jupiter_sextile_neptune" -> "Gentle spiritual or creative growth. Faith supports expansion moderately. Good time for artistic, spiritual, or charitable ventures. Minor inspired opportunities. Compassion and optimism combine. Intuition helps growth. Gradual spiritual or creative expansion. Small dreams can manifest. Trust intuition gently."

        // Jupiter to Pluto (5 aspects)
        "jupiter_conjunction_pluto" -> "Expansion meets transformation - power and growth unite. Major opportunities for deep change and empowerment. Ambitious goals backed by intense focus. Excellent for career advancement, financial growth, transformation work. Power and luck combine. Success through determined expansion. Beware of power struggles or ruthless ambition. This brings profound, empowering growth."
        "jupiter_opposition_pluto" -> "Growth through power dynamics or transformation. Others bring intense opportunities or control issues. Balance expansion with depth. Power struggles about growth direction. Transformation through partnerships. Deep opportunities require confronting shadow. Growth meets intensity. Avoid manipulation. Transform through collaborative expansion."
        "jupiter_square_pluto" -> "Growth challenges and power struggles. Expansion forced through crisis or obstacles. Ambitious goals meet resistance. Tension between optimism and compulsion. Avoid ruthless pursuit of success. Growth requires facing shadow. Transform through overcoming growth challenges. Forced evolution. Rebuild expansion on authentic power."
        "jupiter_trine_pluto" -> "Powerful, transformative growth flows naturally. Ambition and opportunity unite perfectly. Excellent for career success, financial growth, deep transformation work. Natural leadership and influence. Lucky breaks in power and resources. Growth empowers authentically. This brings profound, successful expansion. Trust your power and vision."
        "jupiter_sextile_pluto" -> "Moderate opportunities for powerful growth. Expansion supported by depth work. Good time for ambitious projects or financial ventures. Minor but meaningful empowerment. Gradual transformative growth. Opportunities through psychological or power development. Small but deep expansion. Strategic advancement."

        // ========================================
        // SATURN TO OUTER PLANETS - Structure meets Evolution (20 interpretations)
        // Frequency: Every 29-248 years depending on planet
        // ========================================

        // Saturn to Saturn (5 aspects)
        "saturn_conjunction_saturn" -> "Saturn return - 29-year cycle of maturity and responsibility. Major life restructuring and reality checks. Face limitations and build solid foundations. Career and life direction decisions. Maturity intensifies. Important commitments or endings. This is character-building, defining period. Embrace responsibility and authentic structure. Once-in-a-generation turning point."
        "saturn_opposition_saturn" -> "14-15 years from Saturn return. Responsibility awareness and life evaluation. See your structures and limitations objectively. Balance personal goals with external demands. Relationship or authority confrontations. Face consequences of past choices. Mid-life or mid-cycle evaluation. Maturity through balanced perspective. Commitment or restructuring decisions."
        "saturn_square_saturn" -> "7 or 21 years from Saturn return. Major challenges to structures and goals. Quarter-cycle crisis requiring discipline. Obstacles test commitment and maturity. Hard work and perseverance essential. Let go of unsustainable structures. Rebuild on stronger foundations. Character development through adversity. Course corrections through discipline."
        "saturn_trine_saturn" -> "Stable progress and mature achievements. Discipline and structure work harmoniously. Past efforts yield concrete results. Authority and responsibility feel natural. Excellent for career advancement and long-term planning. Build lasting success confidently. This is productive, stable, rewarding period. Maturity pays off beautifully."
        "saturn_sextile_saturn" -> "Moderate opportunities through discipline and maturity. Steady progress in responsibilities. Good time for taking on appropriate commitments. Authority supports your efforts. Minor but solid achievements. Gradual structural improvements. Build foundations patiently. Responsible advancement."

        // Saturn to Uranus (5 aspects)
        "saturn_conjunction_uranus" -> "Structure meets liberation - the 45-year cycle begins. Tension between tradition and innovation. Build new structures or break old ones. Revolutionary discipline or disciplined revolution. Change through patient innovation. Authority and freedom must balance. Restructure toward authenticity. This marks major paradigm shift. Sustainable revolution begins."
        "saturn_opposition_uranus" -> "Restriction vs. freedom crisis. Authority opposes change or independence. Balance structure with liberation. Sudden disruptions challenge established order. Others demand freedom or impose limits. Commitment vs. independence decisions. Growth through integrating opposites. Revolutionary responsibility. Find freedom within structure."
        "saturn_square_uranus" -> "Major tension between old and new. Structures face sudden disruptions. Authority clashes with rebellion. Frustration with limitations drives reckless change or fearful rigidity. Balance innovation with stability. Forced evolution through crisis. Revolutionary restructuring. Break patterns consciously, not compulsively. Disciplined change."
        "saturn_trine_uranus" -> "Innovative structure and stable change. Tradition and progress unite naturally. Build new, authentic structures successfully. Gradual liberation through discipline. Authority supports innovation. Responsible revolution succeeds. Excellent for sustainable change and original achievements. Freedom through mature, strategic action. Balanced evolution."
        "saturn_sextile_uranus" -> "Moderate opportunities for innovative structure. Change supported by discipline. Good time for gradual, responsible innovation. Authority open to new approaches. Minor but meaningful breakthroughs. Balance tradition with progress. Sustainable small changes. Strategic liberation."

        // Saturn to Neptune (5 aspects)
        "saturn_conjunction_neptune" -> "Structure meets spirituality - dreams require discipline. Manifest spiritual or creative visions through hard work. Practical mysticism. Build foundations for intuitive or artistic work. Beware of discouragement or rigid spirituality. Faith needs structure. Discipline imagination. Excellent for serious creative or spiritual practice. This grounds inspiration in reality."
        "saturn_opposition_neptune" -> "Reality vs. ideal confrontation. Dreams challenged by limitations. Spirituality vs. materialism tension. Others bring confusion or spiritual tests. Balance faith with practicality. Face illusions about structure or authority. Compassion needs boundaries. Spiritual maturity through realism. Ground dreams carefully."
        "saturn_square_neptune" -> "Spiritual or creative disillusionment. Dreams blocked by reality. Confusion about direction or authority. Depression or spiritual crisis possible. Face illusions about goals or structures. Beware of escapism from responsibilities. Growth through realistic spirituality. Rebuild faith on honest foundations. Disciplined imagination."
        "saturn_trine_neptune" -> "Practical spirituality and disciplined creativity. Dreams manifest through patient work. Excellent for serious artistic, spiritual, or healing practice. Structure supports intuition naturally. Faith and discipline unite. Build spiritual or creative careers. This grounds inspiration successfully. Trust manifestation through effort."
        "saturn_sextile_neptune" -> "Moderate spiritual or creative discipline. Dreams supported by structure. Good time for serious artistic or spiritual practice. Minor manifestation through effort. Boundaries support compassion. Gradual spiritual maturity. Realistic faith. Practical mysticism develops."

        // Saturn to Pluto (5 aspects)
        "saturn_conjunction_pluto" -> "Structure meets transformation - power and discipline unite. Major life restructuring through crisis or empowerment. Face shadow in authority and control. Deep karmic lessons and profound maturation. Excellent for ambitious projects requiring endurance. Demolish old structures to build authentic ones. This is intense, transformative responsibility. Profound rebuilding period."
        "saturn_opposition_pluto" -> "Power struggles with authority or structure. Others bring intense pressure or transformation. Control vs. surrender in responsibility. Balance discipline with letting go. Relationship or authority confrontations about power. Transform through facing structural shadow. Rebuild through confrontation. Deep maturity through power dynamics."
        "saturn_square_pluto" -> "Intense pressure and forced transformation. Structures face demolition or crisis. Power struggles with authority or circumstances. Extreme discipline or control issues. Face fears about power and survival. Let go of rigid control. Rebuild from foundations through intense work. Crisis forces profound maturation. Psychological restructuring."
        "saturn_trine_pluto" -> "Powerful discipline and transformative structure. Intense focus yields lasting achievements. Excellent for ambitious projects, career advancement, deep work. Authority and power combine naturally. Build profound, empowering structures. Transformation through disciplined effort. This brings deep, successful restructuring. Trust your determined power."
        "saturn_sextile_pluto" -> "Moderate opportunities for deep discipline. Structure supported by transformation. Good time for intensive work or ambitious projects. Minor but meaningful empowerment. Gradual profound maturation. Strategic powerful building. Steady transformative responsibility. Patient depth work."

        // ========================================
        // URANUS TO OUTER PLANETS - Liberation meets Evolution (15 interpretations)
        // Frequency: Every 84-248 years depending on planet
        // ========================================

        // Uranus to Uranus (5 aspects)
        "uranus_conjunction_uranus" -> "Uranus return - 84-year cycle of awakening (rare, ages 84+). Ultimate liberation and authenticity. Revolutionary self-expression. Life review and radical acceptance. Freedom from all conventions. Wisdom of age meets rebellious spirit. Embrace your complete uniqueness. This is full-life awakening. Authentic elder wisdom."
        "uranus_opposition_uranus" -> "Age 42 - mid-life awakening and crisis. Sudden changes to identity and direction. Break from conventions and expectations. Authenticity crisis demands liberation. Divorce, career changes, radical shifts common. Balance stability with freedom. This is classic mid-life transformation. Embrace authentic self despite disruption."
        "uranus_square_uranus" -> "Age 21 or 63 - quarter-life or elder awakening. Sudden disruptions to life path. Rebellion against restrictions. Young adult independence (21) or pre-retirement liberation (63). Unexpected changes challenge current life. Break patterns and embrace uniqueness. Revolutionary life adjustments. Awakening through crisis."
        "uranus_trine_uranus" -> "Age 28 or 56 - easy breakthroughs and positive change. Innovation flows naturally. Life evolves gracefully toward authenticity. Good for progressive changes and original achievements. Freedom comes without crisis. Express individuality successfully. This is smooth, exciting evolution. Embrace change—it benefits you."
        "uranus_sextile_uranus" -> "Moderate opportunities for positive change. Gentle awakening and innovation. Good time for trying new approaches. Minor but beneficial disruptions. Gradual liberation from patterns. Openness to change brings growth. Progressive adjustments. Authentic evolution."

        // Uranus to Neptune (5 aspects)
        "uranus_conjunction_neptune" -> "Liberation meets spirituality - 171-year cycle (generational). Collective spiritual awakening and innovation. Technology meets mysticism. Revolutionary compassion and idealism. Dreams of freedom for all. Spiritual rebellion or rebellious spirituality. This marks generational consciousness shifts. Personal impact depends on natal placement."
        "uranus_opposition_neptune" -> "Freedom vs. faith tension. Sudden disruptions to spiritual or creative life. Innovation challenges ideals. Authenticity vs. compassion conflict. Others bring confusing or liberating spiritual experiences. Balance change with faith. Revolutionary spirituality or confused rebellion. Awaken to realistic mysticism."
        "uranus_square_neptune" -> "Spiritual or creative disruptions. Dreams face sudden reality. Confusion about freedom or direction. Ideals shattered by unexpected change. Beware of deceptive rebellion or confused liberation. Faith in change challenged. Growth through authentic spiritual awakening. Revolutionary but grounded spirituality."
        "uranus_trine_neptune" -> "Spiritual awakening and creative breakthroughs flow naturally. Innovation and inspiration unite. Dreams of freedom manifest gracefully. Excellent for original artistic or spiritual work. Technology serves compassion. Revolutionary mysticism succeeds. This brings inspired, authentic liberation. Trust spiritual breakthroughs."
        "uranus_sextile_neptune" -> "Moderate spiritual or creative awakening. Innovation supports inspiration. Good time for original artistic or spiritual exploration. Minor but meaningful breakthroughs. Gentle spiritual rebellion. Creative freedom grows. Progressive mysticism. Authentic compassion develops."

        // Uranus to Pluto (5 aspects)
        "uranus_conjunction_pluto" -> "Liberation meets transformation - 141-year cycle (generational). Revolutionary upheaval and collective transformation. Death of old systems, birth of new paradigms. Extreme change and power shifts. Personal empowerment through radical change. This marks generational revolutionary transformation. Personal impact depends on natal placement."
        "uranus_opposition_pluto" -> "Freedom vs. power crisis. Sudden disruptions force transformation. Rebellion against control or transformation of rebellion. Others bring intense change or power struggles. Balance liberation with depth. Revolutionary transformation or transformative revolution. Awaken through intense confrontation."
        "uranus_square_pluto" -> "Intense revolutionary pressure. Sudden crises force profound change. Freedom and control clash violently. Destructive or liberating transformation. Beware of compulsive rebellion or ruthless change. Growth through conscious revolutionary transformation. This is dangerous but potentially empowering. Channel intensity wisely."
        "uranus_trine_pluto" -> "Empowering liberation and transformative breakthroughs. Change and depth unite naturally. Revolutionary transformation succeeds. Excellent for profound innovation and authentic power. Freedom empowers. Transformation liberates. This brings powerful, successful awakening. Trust revolutionary transformation."
        "uranus_sextile_pluto" -> "Moderate empowering change. Innovation supported by transformation. Good time for deep breakthrough work. Minor but meaningful revolutionary transformation. Gradual empowering liberation. Strategic profound change. Evolutionary awakening."

        // ========================================
        // NEPTUNE TO OUTER PLANETS - Spirituality meets Evolution (10 interpretations)
        // Frequency: Every 165-248 years depending on planet
        // ========================================

        // Neptune to Neptune (5 aspects)
        "neptune_conjunction_neptune" -> "Neptune return - 165-year cycle (extremely rare). Only for extreme longevity. Ultimate spiritual dissolution and compassion. Complete ego transcendence. Divine unity consciousness. If experienced, this is enlightenment or final surrender. Return to source."
        "neptune_opposition_neptune" -> "Age 82-83 - spiritual maturity and life review. Faith tested and refined. Ideals vs. reality of long life. Compassion for self and all beings. Forgiveness and acceptance. See through life's illusions clearly. This is elder spiritual wisdom. Peace through surrender to what was and is."
        "neptune_square_neptune" -> "Age 41-42 or 124 (mid-life spiritual crisis). Faith and meaning questioned. Dreams vs. reality clash. Spiritual disillusionment or breakthrough. Face illusions about life's meaning. Beware of escapism or spiritual bypassing. Growth through honest spiritual seeking. Rebuild faith on authentic experience."
        "neptune_trine_neptune" -> "Age 27-28 or 55 - spiritual grace and inspiration. Faith flows naturally. Creative and spiritual gifts mature. Compassion comes easily. Dreams align with reality gracefully. Excellent for artistic or spiritual practice. This is blessed, inspired period. Trust your spiritual nature."
        "neptune_sextile_neptune" -> "Gentle spiritual growth and creative development. Faith supported by experience. Good time for artistic or spiritual practice. Minor mystical experiences. Gradual compassion and inspiration. Subtle spiritual maturation. Gentle imagination."

        // Neptune to Pluto (5 aspects)
        "neptune_conjunction_pluto" -> "Spirituality meets transformation - 493-year cycle (generational). Collective spiritual transformation and death/rebirth. Mystical power and powerful mysticism. Dissolving and transforming simultaneously. This marks rare generational consciousness evolution. Personal impact depends on natal placement."
        "neptune_opposition_pluto" -> "Faith vs. power tension. Spiritual ideals challenged by transformation. Surrender vs. control conflict. Others bring confusing or transformative spiritual experiences. Compassion meets intensity. Transform through spiritual surrender or spiritualize through transformation. Deep mystical crisis or breakthrough."
        "neptune_square_pluto" -> "Spiritual crisis and transformative confusion. Faith dissolved by intense change. Power struggles about meaning. Beware of spiritual manipulation or deceptive transformation. Face shadow spirituality. Growth through honest spiritual transformation. Profound but difficult spiritual evolution. Surrender to deep change."
        "neptune_trine_pluto" -> "Spiritual transformation flows naturally. Compassion and depth unite. Mystical empowerment and powerful spirituality. Excellent for deep healing, spiritual practice, transformative art. Faith transforms. Power spiritualizes. This brings profound, graceful spiritual evolution. Trust deep mystical transformation."
        "neptune_sextile_pluto" -> "Moderate spiritual transformation. Compassion supported by depth. Good time for healing work or deep spiritual practice. Minor but meaningful mystical empowerment. Gradual profound spiritualization. Subtle transformative faith. Gentle mystical depth."

        // ========================================
        // PLUTO TO PLUTO - Ultimate Transformation (5 interpretations)
        // Frequency: 248-year cycle
        // ========================================

        // Pluto to Pluto (5 aspects)
        "pluto_conjunction_pluto" -> "Pluto return - 248-year cycle (impossible in human lifespan). Collective generational transformation. If humanity ever experiences this individually, it would be ultimate death/rebirth. Complete annihilation and resurrection. God-level transformation. Currently theoretical for individuals."
        "pluto_opposition_pluto" -> "Age 124 - transformation awareness (extremely rare). Life review through death/rebirth lens. See your power and shadow objectively. Face your ultimate transformation. If reached, this is profound elder wisdom. Balance creation and destruction. Witness your complete transformation."
        "pluto_square_pluto" -> "Age 62 or 186 - elder transformation crisis. Power and control issues resurface. Deep shadow work required. Face mortality and legacy. Let go of compulsive control. Profound psychological work. Transform through accepting life's depth. Intense elder initiation."
        "pluto_trine_pluto" -> "Age 41 or 83 - empowering transformation flows naturally. Deep wisdom and authentic power mature. Excellent for profound life work and legacy building. Psychological mastery. Shadow integration succeeds. This brings deep, successful transformation. Trust your profound power."
        "pluto_sextile_pluto" -> "Age 20-21, 41, or 62 - moderate transformative opportunities. Growth through depth work. Good time for psychological development or power building. Minor but meaningful empowerment. Gradual shadow integration. Strategic transformation. Steady profound growth."

        // ========================================
        // LILITH TRANSITS - Shadow Self, Raw Power, Repressed Desires (50 interpretations)
        // Black Moon Lilith represents the wild, untamed feminine and shadow integration
        // ========================================

        // Lilith to Personal Planets (25 interpretations)
        "lilith_conjunction_sun" -> "Shadow self meets conscious identity. Raw, authentic power emerges. Face rejected parts of yourself. Rebel against societal expectations of who you should be. Sexual and creative power intensifies. Embrace your wildness without shame. This activates deep, primal self-expression. Integrate shadow with light."
        "lilith_opposition_sun" -> "Shadow projections through relationships. Others embody your rejected qualities. Power struggles about authenticity. Face your dark side through partners. Sexual tensions or raw honesty required. Balance civilized self with wild nature. See your shadow in others. Reclaim projected power."
        "lilith_square_sun" -> "Identity crisis around shadow self. Tension between acceptable self and raw truth. Rebellion against who you're supposed to be. Sexual or creative power feels threatening. Face shame or rejection. Growth through integrating wildness. Uncomfortable but liberating self-discovery."
        "lilith_trine_sun" -> "Easy integration of shadow and light. Raw power flows naturally with identity. Sexual confidence and authentic self-expression. Embrace your wild nature without conflict. Creative and primal energies unite. This is natural, unapologetic authenticity. Own your full self proudly."
        "lilith_sextile_sun" -> "Moderate opportunities for shadow integration. Gentle reclaiming of rejected self. Good time to express taboo or wild aspects. Minor rebellion feels right. Sexual or creative confidence increases. Small steps toward full authenticity. Comfortable wildness emerges."

        "lilith_conjunction_moon" -> "Deep emotional shadow and primal feelings surface. Raw feminine power or maternal wounds activated. Face rejected emotions and instincts. Sexual and emotional wildness intensifies. Release shame about your needs. Embrace your dark goddess nature. Primal emotional truth emerges powerfully."
        "lilith_opposition_moon" -> "Emotional shadow through relationships. Others trigger deep wounds or wild feelings. Maternal conflicts or feminine power struggles. Balance emotional needs with raw truth. See your dark emotions in others. Reclaim rejected feminine power. Healing through facing shadow feelings."
        "lilith_square_moon" -> "Emotional crisis and shadow feelings. Security needs clash with wild nature. Shame about emotions or femininity surfaces. Face maternal wounds or rejection. Growth through embracing dark emotions. Uncomfortable but healing shadow work. Integrate primal instincts with nurturing."
        "lilith_trine_moon" -> "Easy emotional shadow integration. Dark goddess energy flows naturally. Raw feelings and instincts are honored. Sexual and emotional wildness feels safe. Maternal wounds heal gracefully. This is powerful, authentic emotional expression. Trust your primal instincts fully."
        "lilith_sextile_moon" -> "Gentle emotional shadow work. Minor reclaiming of wild feelings. Good time for exploring taboo emotions. Small steps toward emotional authenticity. Maternal healing opportunities. Comfortable expression of dark feelings. Trust primal instincts more."

        "lilith_conjunction_venus" -> "Shadow sexuality and relationship power activated. Raw feminine magnetism intensifies. Face shame about desire and pleasure. Taboo attractions or wild love emerges. Reject conventional relationship rules. Embrace your sexual power fully. This is magnetic, untamed attraction. Own your dark beauty."
        "lilith_opposition_venus" -> "Relationship power struggles and shadow desires. Others embody wild sexuality or rejection. Face your dark attraction patterns. Sexual taboos through partners. Balance civilized love with raw desire. See your shadow desires in others. Reclaim rejected feminine power."
        "lilith_square_venus" -> "Love and desire conflicts. Tension between acceptable relationships and wild attraction. Shame about sexuality or beauty surfaces. Face rejection in love or self-worth. Growth through embracing taboo desires. Uncomfortable but liberating sexual awakening. Integrate wild feminine with values."
        "lilith_trine_venus" -> "Easy sexual and relationship power. Wild feminine flows naturally with love. Magnetic, unapologetic attraction. Taboo desires feel right. Raw sexuality and beauty unite. This is powerful, authentic relating. Own your dark feminine magnetism confidently."
        "lilith_sextile_venus" -> "Moderate sexual and relationship empowerment. Gentle reclaiming of wild desire. Good time for exploring taboo attraction. Minor rebellion in love feels right. Sexual confidence increases. Small steps toward full feminine power. Comfortable sensuality emerges."

        "lilith_conjunction_mars" -> "Primal rage and sexual power explode. Raw aggressive and erotic energy intensifies. Face anger about rejection or suppression. Taboo desires and wild assertion emerge. Channel fury into empowerment. Sexual magnetism peaks dangerously. This is warrior goddess energy. Own your rage and power."
        "lilith_opposition_mars" -> "Power struggles and sexual conflicts. Others trigger rage or wild desire. Face your dark aggression through partners. Sexual tensions or angry confrontations. Balance civilized action with primal rage. See your shadow anger in others. Reclaim rejected power and fury."
        "lilith_square_mars" -> "Rage and desire crisis. Tension between controlled action and wild impulse. Shame about anger or sexuality surfaces. Face suppressed fury or taboo desires. Growth through embracing primal power. Dangerous but empowering shadow work. Integrate wildness with will."
        "lilith_trine_mars" -> "Easy primal power and sexual confidence. Wild energy flows naturally with action. Raw sexuality and aggression unite. Taboo desires feel powerful. Rage becomes strength. This is unapologetic warrior energy. Own your dark power fearlessly."
        "lilith_sextile_mars" -> "Moderate sexual and aggressive empowerment. Gentle reclaiming of wild power. Good time for expressing taboo desires or anger. Minor rebellion feels strong. Sexual and competitive confidence increases. Small steps toward full power. Comfortable fierceness emerges."

        "lilith_conjunction_mercury" -> "Shadow thoughts and taboo communication. Raw truth and forbidden knowledge emerge. Face shame about your voice or ideas. Express suppressed or controversial thoughts. Mental wildness intensifies. Speak your dark truth unapologetically. This is radical, uncensored thinking. Own your dangerous mind."
        "lilith_opposition_mercury" -> "Communication power struggles. Others speak taboo truths or trigger shadow thoughts. Face your dark ideas through debates. Controversial communications. Balance civilized speech with raw truth. See your shadow thoughts in others. Reclaim rejected knowledge and voice."
        "lilith_square_mercury" -> "Mental conflict and communication shame. Tension between acceptable thoughts and dark truth. Shame about your ideas or voice surfaces. Face suppressed knowledge or taboo subjects. Growth through speaking wildness. Uncomfortable but liberating expression. Integrate shadow with mind."
        "lilith_trine_mercury" -> "Easy taboo communication and shadow thinking. Dark truth flows naturally with mind. Raw, controversial ideas feel right. Express wildness through words. Mental rebellion succeeds. This is powerful, uncensored expression. Own your dangerous thoughts confidently."
        "lilith_sextile_mercury" -> "Moderate mental and communication empowerment. Gentle expression of taboo thoughts. Good time for exploring controversial ideas. Minor rebellious communication feels right. Intellectual confidence in darkness increases. Small steps toward full voice. Comfortable truth-telling emerges."

        // Lilith to Outer Planets (25 interpretations)
        "lilith_conjunction_jupiter" -> "Shadow expansion and wild philosophy. Rejected beliefs and taboo wisdom grow. Excessive feminine power or shameless expression. Travel or learning about your darkness. Spiritual rebellion intensifies. Embrace your wild goddess fully. This is unapologetic shadow expansion. Grow through your darkness."
        "lilith_opposition_jupiter" -> "Shadow vs. ideals through relationships. Others challenge your beliefs with wildness. Face judgment about your darkness. Philosophical conflicts about femininity or taboo. Balance growth with shadow truth. See your wild beliefs in others. Reclaim rejected philosophy."
        "lilith_square_jupiter" -> "Belief crisis and shadow expansion. Tension between ideals and dark truth. Shame about wild philosophy or excessive power. Face judgment or rejection for beliefs. Growth through embracing taboo wisdom. Uncomfortable but expansive shadow work. Integrate wildness with faith."
        "lilith_trine_jupiter" -> "Easy shadow expansion and wild wisdom. Dark goddess energy grows naturally. Taboo beliefs feel philosophical. Shameless expression succeeds. Spiritual rebellion is fortunate. This is powerful, unapologetic growth through darkness. Trust your wild philosophy fully."
        "lilith_sextile_jupiter" -> "Moderate shadow expansion. Gentle growth through darkness. Good time for exploring taboo beliefs. Minor rebellious philosophy feels right. Wild wisdom increases. Small steps toward shameless expression. Comfortable dark growth emerges."

        "lilith_conjunction_saturn" -> "Shadow meets structure. Face shame and rejection systematically. Karmic wounds about feminine power surface. Authority suppresses or liberates wildness. Build foundations for authentic power. Discipline your shadow work. This is mature, strategic reclamation. Own your dark authority."
        "lilith_opposition_saturn" -> "Shadow vs. authority through relationships. Others impose or challenge your darkness. Face societal judgment about wildness. Power struggles with structures. Balance rebellion with responsibility. See your shadow authority in others. Reclaim rejected maturity and power."
        "lilith_square_saturn" -> "Crisis of shame and limitation. Tension between wild self and societal rules. Authority blocks or punishes authenticity. Face deep rejection or suppression. Growth through systematic shadow work. Painful but necessary reclamation. Integrate wildness with discipline."
        "lilith_trine_saturn" -> "Easy shadow integration with structure. Dark power flows naturally with authority. Build authentic, wild foundations. Systematic reclamation succeeds. Mature rebellion is disciplined. This is powerful, strategic shadow work. Own your dark authority confidently."
        "lilith_sextile_saturn" -> "Moderate shadow and structure integration. Gentle systematic reclamation. Good time for disciplined shadow work. Minor mature rebellion feels right. Build stable wild power. Small steps toward authentic authority. Comfortable dark discipline emerges."

        "lilith_conjunction_uranus" -> "Wild liberation and sudden shadow awakening. Revolutionary feminine power explodes. Sudden release of suppressed rage or desire. Breakthrough understanding of rejection. Rebel against all shame. Freedom through wildness. This is radical, shocking reclamation. Awaken your dark goddess dramatically."
        "lilith_opposition_uranus" -> "Shadow vs. freedom through relationships. Others bring sudden wildness or liberation. Unexpected confrontations with darkness. Revolutionary power struggles. Balance rebellion with shadow truth. See your wild freedom in others. Reclaim sudden, authentic power."
        "lilith_square_uranus" -> "Crisis of wild liberation. Tension between freedom and shadow. Sudden shame or rejection surfaces. Chaotic reclamation of power. Beware reckless rebellion. Growth through conscious wild awakening. Dangerous but liberating shadow work. Integrate chaos with darkness."
        "lilith_trine_uranus" -> "Easy wild liberation and shadow awakening. Revolutionary feminine power flows naturally. Sudden authentic reclamation succeeds. Taboo freedom feels right. Rebellious darkness is electric. This is powerful, shocking authenticity. Own your wild revolution fearlessly."
        "lilith_sextile_uranus" -> "Moderate wild liberation. Gentle sudden reclamation. Good time for rebellious shadow work. Minor shocking authenticity feels right. Revolutionary feminine power increases. Small breakthroughs in wildness. Comfortable radical darkness emerges."

        "lilith_conjunction_neptune" -> "Shadow spirituality and mystical darkness. Intuitive understanding of rejection and wounds. Spiritual reclamation of feminine power. Dreams reveal your wildness. Compassion for your dark goddess. Dissolve shame through faith. This is mystical, profound shadow integration. Surrender to your wild divinity."
        "lilith_opposition_neptune" -> "Shadow vs. spirituality through relationships. Others bring mystical darkness or confusion. Idealization or victimization in wildness. Spiritual power struggles. Balance faith with shadow truth. See your dark mysticism in others. Reclaim rejected spiritual power."
        "lilith_square_neptune" -> "Crisis of shame and illusion. Confusion about wild self or spiritual darkness. Victimization or escapism from shadow. Face spiritual rejection or wounds. Growth through honest mystical work. Painful but necessary spiritual reclamation. Integrate wildness with faith."
        "lilith_trine_neptune" -> "Easy spiritual shadow integration. Dark goddess flows naturally with divine. Mystical reclamation succeeds gracefully. Taboo spirituality feels sacred. Wild compassion unites. This is powerful, sacred darkness. Trust your divine wild nature fully."
        "lilith_sextile_neptune" -> "Moderate spiritual shadow work. Gentle mystical reclamation. Good time for exploring taboo spirituality. Minor sacred wildness feels right. Intuitive feminine power increases. Small steps toward divine darkness. Comfortable mystical shadow emerges."

        "lilith_conjunction_pluto" -> "Ultimate shadow meets shadow. Profound transformation of rejected self. Death and rebirth of dark goddess. Intense power reclamation. Face deepest wounds and rage. Obsessive shadow work intensifies. This is total, ruthless reclamation. Own your absolute dark power."
        "lilith_opposition_pluto" -> "Shadow power struggles. Others force confrontation with darkness. Intense rejection or empowerment through partners. Transformative reclamation battles. Balance control with wild surrender. See your deepest shadow in others. Reclaim ultimate feminine power."
        "lilith_square_pluto" -> "Crisis of shadow and power. Intense tension between control and wildness. Deep shame or rage surfaces violently. Face ultimate rejection or wounds. Growth through brutal reclamation. Dangerous but transformative shadow work. Integrate chaos with depth."
        "lilith_trine_pluto" -> "Easy ultimate shadow integration. Dark goddess power flows naturally with transformation. Profound reclamation succeeds. Taboo depth feels empowering. Wild rebirth unites. This is powerful, absolute authenticity. Own your complete dark power fearlessly."
        "lilith_sextile_pluto" -> "Moderate shadow transformation. Gentle profound reclamation. Good time for deep shadow work. Minor powerful wildness feels right. Transformative feminine power increases. Small steps toward ultimate darkness. Comfortable deep reclamation emerges."

        // ========================================
        // CHIRON TRANSITS - Healing, Wounds, Teacher (50 interpretations)
        // Chiron represents the wounded healer archetype
        // ========================================

        // Chiron to Personal Planets (25 interpretations)
        "chiron_conjunction_sun" -> "Deep identity wound activated for healing. Core self feels vulnerable and broken. Face your fundamental inadequacy wound. This pain becomes your greatest teaching. Heal by helping others with similar wounds. Your brokenness is your power. Embrace the wounded healer journey. Transform suffering into wisdom."
        "chiron_opposition_sun" -> "Healing through relationships. Others trigger your identity wound. Partners need what you can teach from your pain. Face inadequacy through others. Balance your wound with your healing gift. See your pain mirrored. Teach what you most needed to learn. Heal through helping others."
        "chiron_square_sun" -> "Identity wound crisis. Pain about who you are intensifies. Face your core inadequacy directly. Growth through accepting your wound. Suffering teaches what wholeness cannot. This difficult period reveals your healing gift. Transform pain through consciousness. Teach from your scars."
        "chiron_trine_sun" -> "Easy access to healing wisdom. Identity wound teaches naturally. Help others from your experience. Pain has become medicine. Share your journey of healing. This is graceful wounded healer energy. Your brokenness inspires authentically. Teach your hard-won wisdom."
        "chiron_sextile_sun" -> "Moderate healing opportunities. Gentle access to wound wisdom. Good time for helping others heal. Minor teaching from experience. Identity wound becomes useful. Small healing through sharing pain. Comfortable wounded healer role."

        "chiron_conjunction_moon" -> "Deep emotional and maternal wound activated. Core feelings of unworthiness surface. Face your fundamental emotional pain. Family wounds intensify for healing. This suffering becomes emotional wisdom. Heal by nurturing wounded others. Your broken heart is your gift. Embrace emotional wound as teacher."
        "chiron_opposition_moon" -> "Healing through emotional relationships. Others trigger your heart wound. Partners need your emotional wisdom. Face unworthiness through intimacy. Balance your pain with your caring gift. See your wound mirrored emotionally. Teach emotional healing from experience. Nurture through your scars."
        "chiron_square_moon" -> "Emotional wound crisis. Feelings of unworthiness intensify. Family pain surfaces directly. Growth through accepting emotional wound. Suffering teaches what security cannot. This difficult period reveals nurturing gift. Transform pain through compassion. Teach emotional wisdom from hurt."
        "chiron_trine_moon" -> "Easy emotional healing wisdom. Heart wound teaches naturally. Nurture others from your experience. Pain has become emotional medicine. Share your healing journey. This is graceful emotional healer energy. Your broken heart inspires care. Teach emotional wisdom naturally."
        "chiron_sextile_moon" -> "Moderate emotional healing opportunities. Gentle access to heart wisdom. Good time for nurturing wounded others. Minor teaching from emotional pain. Wound becomes useful caring. Small healing through shared feelings. Comfortable emotional healer role."

        "chiron_conjunction_venus" -> "Deep love and worth wound activated. Feel fundamentally unlovable or unworthy. Face your core rejection pain. Relationship wounds intensify for healing. This suffering becomes love wisdom. Heal by teaching authentic relating. Your broken heart is magnetic. Embrace unworthiness as teacher."
        "chiron_opposition_venus" -> "Healing through love relationships. Partners trigger your worth wound. Others need your relationship wisdom. Face rejection through intimacy. Balance your pain with your love gift. See your wound mirrored in partnerships. Teach love from your scars. Heal through helping others relate."
        "chiron_square_venus" -> "Love wound crisis. Unworthiness and rejection intensify. Relationship pain surfaces directly. Growth through accepting your wound. Suffering teaches what love cannot. This difficult period reveals relating gift. Transform pain through self-acceptance. Teach worth from unworthiness."
        "chiron_trine_venus" -> "Easy love healing wisdom. Worth wound teaches naturally. Help others love from your experience. Pain has become relationship medicine. Share your healing journey. This is graceful love healer energy. Your broken heart attracts wounded souls. Teach authentic relating naturally."
        "chiron_sextile_venus" -> "Moderate love healing opportunities. Gentle access to worth wisdom. Good time for helping others in relationships. Minor teaching from rejection pain. Wound becomes useful relating. Small healing through shared love pain. Comfortable relationship healer role."

        "chiron_conjunction_mars" -> "Deep power and action wound activated. Feel fundamentally weak or powerless. Face your core inadequacy about strength. Anger and assertion wounds intensify. This suffering becomes empowerment wisdom. Heal by teaching authentic power. Your weakness is your strength. Embrace powerlessness as teacher."
        "chiron_opposition_mars" -> "Healing through power dynamics. Others trigger your weakness wound. Partners need your strength wisdom. Face powerlessness through assertion. Balance your pain with your courage gift. See your wound mirrored in action. Teach power from your scars. Heal through helping others act."
        "chiron_square_mars" -> "Power wound crisis. Weakness and inadequacy intensify. Action pain surfaces directly. Growth through accepting your wound. Suffering teaches what strength cannot. This difficult period reveals courage gift. Transform pain through authentic power. Teach strength from weakness."
        "chiron_trine_mars" -> "Easy power healing wisdom. Weakness wound teaches naturally. Help others act from your experience. Pain has become strength medicine. Share your empowerment journey. This is graceful warrior healer energy. Your powerlessness inspires courage. Teach authentic strength naturally."
        "chiron_sextile_mars" -> "Moderate power healing opportunities. Gentle access to strength wisdom. Good time for helping others find courage. Minor teaching from weakness pain. Wound becomes useful power. Small healing through shared action pain. Comfortable warrior healer role."

        "chiron_conjunction_mercury" -> "Deep mental and communication wound activated. Feel fundamentally stupid or unheard. Face your core inadequacy about intelligence. Learning and expression wounds intensify. This suffering becomes teaching wisdom. Heal by helping others learn. Your confusion is your clarity. Embrace mental wound as gift."
        "chiron_opposition_mercury" -> "Healing through communication. Others trigger your mental wound. Partners need your learning wisdom. Face stupidity through dialogue. Balance your pain with your teaching gift. See your wound mirrored in ideas. Teach from your learning struggles. Heal through helping others understand."
        "chiron_square_mercury" -> "Mental wound crisis. Stupidity and confusion intensify. Communication pain surfaces directly. Growth through accepting your wound. Suffering teaches what knowing cannot. This difficult period reveals teaching gift. Transform pain through authentic sharing. Teach wisdom from confusion."
        "chiron_trine_mercury" -> "Easy mental healing wisdom. Confusion wound teaches naturally. Help others learn from your experience. Pain has become teaching medicine. Share your understanding journey. This is graceful teacher healer energy. Your struggles inspire learning. Teach authentic wisdom naturally."
        "chiron_sextile_mercury" -> "Moderate mental healing opportunities. Gentle access to teaching wisdom. Good time for helping others learn. Minor teaching from confusion pain. Wound becomes useful knowledge. Small healing through shared understanding. Comfortable teacher healer role."

        // Chiron to Outer Planets (25 interpretations)
        "chiron_conjunction_jupiter" -> "Wound expansion and healing growth. Pain about meaning and faith intensifies. Face your core inadequacy about wisdom. This suffering becomes philosophical teaching. Heal by sharing your journey. Your broken faith is your truth. Embrace meaninglessness as path. Teach hope from despair."
        "chiron_opposition_jupiter" -> "Healing through faith relationships. Others trigger your meaning wound. Partners need your wisdom from pain. Face hopelessness through optimism. Balance wound with teaching gift. See your pain mirrored in beliefs. Teach faith from your dark night. Heal through sharing hope from despair."
        "chiron_square_jupiter" -> "Meaning wound crisis. Hopelessness and faith crisis intensify. Philosophical pain surfaces directly. Growth through accepting your wound. Suffering teaches what hope cannot. This difficult period reveals wisdom gift. Transform pain through authentic meaning. Teach truth from meaninglessness."
        "chiron_trine_jupiter" -> "Easy wisdom healing. Faith wound teaches naturally. Help others find meaning from your experience. Pain has become philosophical medicine. Share your journey from darkness. This is graceful wisdom healer energy. Your despair inspires hope. Teach authentic faith naturally."
        "chiron_sextile_jupiter" -> "Moderate wisdom healing opportunities. Gentle access to faith wisdom. Good time for helping others find meaning. Minor teaching from despair. Wound becomes useful philosophy. Small healing through shared hope. Comfortable wisdom healer role."

        "chiron_conjunction_saturn" -> "Karmic wound and authority pain activated. Feel fundamentally inadequate about responsibility. Face your core shame about maturity. This suffering becomes structural wisdom. Heal by teaching authentic authority. Your failure is your mastery. Embrace inadequacy as discipline. Teach responsibility from irresponsibility."
        "chiron_opposition_saturn" -> "Healing through authority relationships. Others trigger your inadequacy wound. Partners need your maturity wisdom. Face shame through structure. Balance wound with discipline gift. See your pain mirrored in authority. Teach responsibility from your failures. Heal through helping others mature."
        "chiron_square_saturn" -> "Authority wound crisis. Inadequacy and shame intensify. Responsibility pain surfaces directly. Growth through accepting your wound. Suffering teaches what success cannot. This difficult period reveals mastery gift. Transform pain through authentic maturity. Teach authority from failure."
        "chiron_trine_saturn" -> "Easy maturity healing wisdom. Inadequacy wound teaches naturally. Help others build from your experience. Pain has become discipline medicine. Share your journey from failure. This is graceful authority healer energy. Your shame inspires mastery. Teach authentic responsibility naturally."
        "chiron_sextile_saturn" -> "Moderate maturity healing opportunities. Gentle access to authority wisdom. Good time for helping others mature. Minor teaching from inadequacy. Wound becomes useful discipline. Small healing through shared responsibility. Comfortable authority healer role."

        "chiron_conjunction_uranus" -> "Sudden wound awakening and healing breakthrough. Revolutionary understanding of pain. Freedom through accepting brokenness. Unique healing gift emerges. Authentic wounded healer path reveals itself. This is radical wound work. Your difference is your medicine. Teach liberation from pain."
        "chiron_opposition_uranus" -> "Healing through revolutionary relationships. Others trigger sudden wound awakening. Partners need your unique healing gift. Face brokenness through freedom. Balance wound with authentic liberation. See your pain as gift. Teach freedom from your wound. Heal through radical authenticity."
        "chiron_square_uranus" -> "Wound breakthrough crisis. Sudden pain or healing disrupts. Authentic self clashes with wound. Growth through revolutionary acceptance. Suffering teaches what freedom cannot. This difficult period reveals unique gift. Transform pain through authentic rebellion. Teach liberation from struggle."
        "chiron_trine_uranus" -> "Easy revolutionary healing wisdom. Wound liberates naturally. Help others free themselves from pain. Brokenness becomes authentic medicine. Share your unique healing journey. This is graceful rebel healer energy. Your difference inspires freedom. Teach authentic liberation naturally."
        "chiron_sextile_uranus" -> "Moderate revolutionary healing opportunities. Gentle breakthrough in wound work. Good time for authentic healing. Minor teaching from uniqueness. Wound becomes liberating gift. Small healing through shared freedom. Comfortable rebel healer role."

        "chiron_conjunction_neptune" -> "Spiritual wound and mystical healing activated. Feel fundamentally flawed spiritually. Face your core inadequacy about divinity. This suffering becomes compassionate wisdom. Heal by embodying wounded mystic. Your brokenness is sacred. Embrace spiritual wound as path. Teach compassion from pain."
        "chiron_opposition_neptune" -> "Healing through spiritual relationships. Others trigger your divine wound. Partners need your mystical compassion. Face spiritual inadequacy through faith. Balance wound with healing grace. See your pain as sacred. Teach spirituality from your wound. Heal through compassionate presence."
        "chiron_square_neptune" -> "Spiritual wound crisis. Divine inadequacy and confusion intensify. Mystical pain surfaces directly. Growth through accepting sacred wound. Suffering teaches what faith cannot. This difficult period reveals compassion gift. Transform pain through spiritual surrender. Teach grace from brokenness."
        "chiron_trine_neptune" -> "Easy spiritual healing wisdom. Divine wound teaches naturally. Help others find grace from your experience. Pain has become sacred medicine. Share your mystical journey. This is graceful wounded mystic energy. Your brokenness inspires compassion. Teach spiritual wisdom naturally."
        "chiron_sextile_neptune" -> "Moderate spiritual healing opportunities. Gentle access to mystical wisdom. Good time for compassionate healing. Minor teaching from spiritual pain. Wound becomes sacred gift. Small healing through shared grace. Comfortable wounded mystic role."

        "chiron_conjunction_pluto" -> "Ultimate wound transformation. Death and rebirth of deepest pain. Profound healing through total breakdown. Face your absolute brokenness. This suffering becomes ultimate wisdom. Heal by embodying death-rebirth journey. Your annihilation is your power. Embrace total wound as initiation. Teach transformation from devastation."
        "chiron_opposition_pluto" -> "Healing through transformative relationships. Others trigger ultimate wound. Partners need your rebirth wisdom. Face total brokenness through depth. Balance wound with transformation gift. See your devastation as power. Teach rebirth from your death. Heal through sharing profound journey."
        "chiron_square_pluto" -> "Ultimate wound crisis. Total brokenness and devastation intensify. Death pain surfaces directly. Growth through accepting annihilation. Suffering teaches what power cannot. This difficult period reveals rebirth gift. Transform pain through death-rebirth. Teach phoenix wisdom from ashes."
        "chiron_trine_pluto" -> "Easy transformation healing wisdom. Ultimate wound teaches naturally. Help others transform from your experience. Pain has become rebirth medicine. Share your death-rebirth journey. This is graceful phoenix healer energy. Your devastation inspires transformation. Teach profound wisdom naturally."
        "chiron_sextile_pluto" -> "Moderate transformation healing opportunities. Gentle access to rebirth wisdom. Good time for deep healing work. Minor teaching from devastation. Wound becomes transformative gift. Small healing through shared death-rebirth. Comfortable phoenix healer role."

        // Default interpretations by aspect type
        else -> when (aspectType.lowercase()) {
            "conjunction" -> "${transitPlanet} merges with your natal ${natalPlanet}, intensifying its themes."
            "trine" -> "${transitPlanet} harmonizes with your natal ${natalPlanet}, bringing ease and flow."
            "square" -> "${transitPlanet} challenges your natal ${natalPlanet}, requiring growth and adjustment."
            "opposition" -> "${transitPlanet} opposes your natal ${natalPlanet}, bringing awareness and balance."
            "sextile" -> "${transitPlanet} supports your natal ${natalPlanet}, creating opportunities."
            else -> "Transit ${transitPlanet} ${aspectType} natal ${natalPlanet}."
        }
    }
}

/**
 * Get short transit description
 */
fun getTransitDescription(transit: Transit): String {
    return if (transit.retrograde) {
        "${transit.planetName} ℞ in ${transit.sign} ${String.format("%.1f", transit.degree)}°"
    } else {
        "${transit.planetName} in ${transit.sign} ${String.format("%.1f", transit.degree)}°"
    }
}

/**
 * Get aspect weight for prioritization
 * Higher weight = more significant aspect
 */
fun getAspectWeight(aspectType: String, orb: Double): Double {
    val baseWeight = when (aspectType.lowercase()) {
        "conjunction" -> 10.0
        "opposition" -> 9.0
        "square" -> 8.0
        "trine" -> 7.0
        "sextile" -> 5.0
        else -> 3.0
    }

    // Tighter orbs are more significant
    val orbMultiplier = 1.0 - (orb / 8.0).coerceIn(0.0, 1.0)

    return baseWeight * (0.5 + 0.5 * orbMultiplier)
}

/**
 * Determine overall tone of multiple aspects
 */
fun calculateAspectTone(aspects: List<TransitAspect>): AspectTone {
    if (aspects.isEmpty()) return AspectTone.MIXED

    var beneficScore = 0.0
    var challengingScore = 0.0

    for (aspect in aspects) {
        val weight = getAspectWeight(aspect.aspectType, aspect.orb)

        when (aspect.aspectType.lowercase()) {
            "trine", "sextile" -> beneficScore += weight
            "square", "opposition" -> challengingScore += weight
            "conjunction" -> {
                // Conjunctions are neutral but intense
                beneficScore += weight * 0.3
                challengingScore += weight * 0.3
            }
        }
    }

    val totalScore = beneficScore + challengingScore
    if (totalScore == 0.0) return AspectTone.MIXED

    val beneficRatio = beneficScore / totalScore

    return when {
        beneficRatio >= 0.75 -> AspectTone.HIGHLY_BENEFICIAL
        beneficRatio >= 0.60 -> AspectTone.BENEFICIAL
        beneficRatio >= 0.40 -> AspectTone.MIXED
        beneficRatio >= 0.25 -> AspectTone.CHALLENGING
        else -> AspectTone.HIGHLY_CHALLENGING
    }
}

/**
 * Create weighted summary interpretation
 */
fun createWeightedSummary(
    transitingPlanet: String,
    aspects: List<TransitAspect>
): String {
    if (aspects.isEmpty()) return "No significant aspects."

    // Sort by weight
    val sortedAspects = aspects.sortedByDescending {
        getAspectWeight(it.aspectType, it.orb)
    }

    // Get the most significant aspect
    val primaryAspect = sortedAspects.first()

    // Build summary based on tone
    val tone = calculateAspectTone(aspects)

    val planetTheme = when (transitingPlanet.lowercase()) {
        "sun" -> "vitality and self-expression"
        "moon" -> "emotions and instincts"
        "mercury" -> "communication and thinking"
        "venus" -> "relationships and values"
        "mars" -> "energy and action"
        "jupiter" -> "growth and expansion"
        "saturn" -> "structure and responsibility"
        "uranus" -> "change and innovation"
        "neptune" -> "spirituality and dreams"
        "pluto" -> "transformation and power"
        else -> "life themes"
    }

    val tonePrefix = when (tone) {
        AspectTone.HIGHLY_BENEFICIAL -> "Excellent time for"
        AspectTone.BENEFICIAL -> "Favorable period for"
        AspectTone.MIXED -> "Complex influences on"
        AspectTone.CHALLENGING -> "Challenging period for"
        AspectTone.HIGHLY_CHALLENGING -> "Intense challenges to"
    }

    val aspectCount = aspects.size
    val aspectList = aspects.joinToString(", ") {
        "${it.aspectType} natal ${it.natalPlanet}"
    }

    return "$tonePrefix $planetTheme. ${transitingPlanet} forms $aspectCount aspect${if (aspectCount > 1) "s" else ""}: $aspectList."
}
