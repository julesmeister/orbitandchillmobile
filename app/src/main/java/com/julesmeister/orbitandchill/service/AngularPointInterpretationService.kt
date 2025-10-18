package com.julesmeister.orbitandchill.service

/**
 * Interpretation service for angular points (Ascendant, IC, DC, MC) in zodiac signs
 * Provides detailed interpretations for the four cardinal angles of the natal chart
 */
object AngularPointInterpretationService {

    data class AngularPointInterpretation(
        val point: String,
        val sign: String,
        val title: String,
        val interpretation: String,
        val keywords: List<String>
    )

    private val interpretations = mapOf(
        // ASCENDANT (Rising Sign) - Already handled by RisingSignInterpretationService
        // We'll use that service for Ascendant interpretations

        // IC (Imum Coeli) - Roots, Home, Private Self
        "IC-Aries" to AngularPointInterpretation(
            point = "IC",
            sign = "Aries",
            title = "IC in Aries: Dynamic Roots",
            interpretation = "Your emotional foundation is built on independence and self-reliance. You may come from a family that valued courage and initiative, or you learned early to stand on your own two feet. Your private self is bold and direct, though this may contrast with your public persona. You need a home environment that allows freedom of movement and spontaneous action. Creating your own traditions matters more than following inherited ones.",
            keywords = listOf("Independent roots", "Self-made foundation", "Pioneering spirit at home", "Emotional courage")
        ),
        "IC-Taurus" to AngularPointInterpretation(
            point = "IC",
            sign = "Taurus",
            title = "IC in Taurus: Stable Foundations",
            interpretation = "Your emotional security comes from stability, comfort, and material security. You likely value family traditions and may have inherited a practical, grounded approach to life. Your private self seeks peace, beauty, and sensory pleasures. You need a home that feels solid and aesthetically pleasing. Building lasting foundations—whether material, emotional, or relational—is central to your sense of well-being.",
            keywords = listOf("Material security", "Family traditions", "Comfort-seeking", "Stable roots")
        ),
        "IC-Gemini" to AngularPointInterpretation(
            point = "IC",
            sign = "Gemini",
            title = "IC in Gemini: Communicative Roots",
            interpretation = "Your emotional foundation is built on communication, learning, and mental stimulation. You may come from a family that valued education, conversation, or had diverse influences. Your private self is curious and versatile. You need a home environment that supports intellectual exploration and variety. You may have moved frequently in childhood or had a changeable family situation that taught you adaptability.",
            keywords = listOf("Intellectual roots", "Varied upbringing", "Communicative family", "Mental foundations")
        ),
        "IC-Cancer" to AngularPointInterpretation(
            point = "IC",
            sign = "Cancer",
            title = "IC in Cancer: Nurturing Foundations",
            interpretation = "Your emotional foundation is deeply connected to family, heritage, and emotional bonds. You have strong ties to your roots and may be very sensitive to family dynamics. Your private self is caring, protective, and emotionally attuned. You need a home that feels like a safe haven—a place of emotional nourishment and comfort. Family traditions and ancestral connections are important to your sense of identity.",
            keywords = listOf("Deep family ties", "Emotional roots", "Protective instincts", "Ancestral connection")
        ),
        "IC-Leo" to AngularPointInterpretation(
            point = "IC",
            sign = "Leo",
            title = "IC in Leo: Proud Heritage",
            interpretation = "Your emotional foundation is built on pride, creativity, and self-expression. You may come from a family with a strong sense of identity or creative talents. Your private self is warm, generous, and expressive. You need a home environment that celebrates individuality and allows creative self-expression. You take pride in your roots and may feel a responsibility to honor your family legacy.",
            keywords = listOf("Creative roots", "Proud heritage", "Expressive home life", "Warm foundations")
        ),
        "IC-Virgo" to AngularPointInterpretation(
            point = "IC",
            sign = "Virgo",
            title = "IC in Virgo: Practical Foundations",
            interpretation = "Your emotional foundation is built on service, practicality, and attention to detail. You may come from a family that valued hard work, health, or self-improvement. Your private self is analytical and helpful. You need a home environment that is organized, clean, and functional. You find emotional security through routines, useful activities, and taking care of practical matters.",
            keywords = listOf("Service-oriented roots", "Practical upbringing", "Health-conscious home", "Organized foundations")
        ),
        "IC-Libra" to AngularPointInterpretation(
            point = "IC",
            sign = "Libra",
            title = "IC in Libra: Harmonious Roots",
            interpretation = "Your emotional foundation is built on relationships, harmony, and fairness. You may come from a family that valued diplomacy, beauty, or social connections. Your private self seeks balance and peace. You need a home environment that is aesthetically pleasing and harmonious. Relationships within the family are central to your emotional well-being, and you may have learned early to mediate and keep the peace.",
            keywords = listOf("Relationship-focused roots", "Harmonious upbringing", "Aesthetic home", "Diplomatic foundations")
        ),
        "IC-Scorpio" to AngularPointInterpretation(
            point = "IC",
            sign = "Scorpio",
            title = "IC in Scorpio: Intense Foundations",
            interpretation = "Your emotional foundation is built on intensity, transformation, and emotional depth. You may come from a family with secrets, power dynamics, or profound experiences. Your private self is deeply emotional and perceptive. You need a home environment where you can be authentic and emotionally honest. You have the capacity to transform your family patterns and create deep emotional bonds.",
            keywords = listOf("Deep emotional roots", "Transformative upbringing", "Intense family dynamics", "Powerful foundations")
        ),
        "IC-Sagittarius" to AngularPointInterpretation(
            point = "IC",
            sign = "Sagittarius",
            title = "IC in Sagittarius: Expansive Roots",
            interpretation = "Your emotional foundation is built on freedom, exploration, and philosophical inquiry. You may come from a multicultural family or one that valued education and travel. Your private self is optimistic and adventurous. You need a home environment that allows freedom and supports your quest for meaning. You may have roots in multiple places or feel at home anywhere in the world.",
            keywords = listOf("Philosophical roots", "Multicultural upbringing", "Freedom-loving home", "Expansive foundations")
        ),
        "IC-Capricorn" to AngularPointInterpretation(
            point = "IC",
            sign = "Capricorn",
            title = "IC in Capricorn: Structured Foundations",
            interpretation = "Your emotional foundation is built on discipline, responsibility, and achievement. You may come from a family with high expectations or a strong work ethic. Your private self is serious and goal-oriented. You need a home environment that supports your ambitions and provides structure. You may have taken on adult responsibilities early, and now you're building the stable foundation you always wanted.",
            keywords = listOf("Disciplined roots", "Responsible upbringing", "Structured home", "Ambitious foundations")
        ),
        "IC-Aquarius" to AngularPointInterpretation(
            point = "IC",
            sign = "Aquarius",
            title = "IC in Aquarius: Unconventional Roots",
            interpretation = "Your emotional foundation is built on individuality, innovation, and intellectual freedom. You may come from an unconventional family or one that valued uniqueness and social progress. Your private self is independent and forward-thinking. You need a home environment that supports your individuality and allows for experimentation. You create your own sense of belonging rather than relying on traditional family structures.",
            keywords = listOf("Unconventional roots", "Progressive upbringing", "Independent home", "Innovative foundations")
        ),
        "IC-Pisces" to AngularPointInterpretation(
            point = "IC",
            sign = "Pisces",
            title = "IC in Pisces: Spiritual Foundations",
            interpretation = "Your emotional foundation is built on compassion, spirituality, and emotional sensitivity. You may come from a family with artistic, spiritual, or healing traditions. Your private self is deeply intuitive and empathetic. You need a home environment that feels peaceful and allows for imagination and spiritual connection. You may have absorbed family emotions deeply and need to establish healthy boundaries.",
            keywords = listOf("Spiritual roots", "Compassionate upbringing", "Intuitive home", "Sensitive foundations")
        ),

        // DESCENDANT (DC) - Relationships, Partnerships
        "DC-Aries" to AngularPointInterpretation(
            point = "DC",
            sign = "Aries",
            title = "Descendant in Aries: Dynamic Partnerships",
            interpretation = "You're attracted to partners who are independent, assertive, and courageous. You seek relationships that challenge you and bring excitement. Your ideal partner is direct, passionate, and unafraid to take the lead. In partnerships, you may need to balance your own cooperative nature (Libra Ascendant) with the need for a partner who asserts themselves. You grow through relationships that encourage you to be more bold and spontaneous.",
            keywords = listOf("Independent partners", "Dynamic relationships", "Assertive attractions", "Passionate connections")
        ),
        "DC-Taurus" to AngularPointInterpretation(
            point = "DC",
            sign = "Taurus",
            title = "Descendant in Taurus: Stable Partnerships",
            interpretation = "You're attracted to partners who are stable, reliable, and sensual. You seek relationships that provide security and comfort. Your ideal partner is patient, loyal, and values the material and physical aspects of life. In partnerships, you may need to balance your own adaptability (Scorpio Ascendant) with the need for a partner who provides grounding. You grow through relationships that teach you the value of steadiness and simple pleasures.",
            keywords = listOf("Stable partners", "Loyal relationships", "Sensual attractions", "Secure connections")
        ),
        "DC-Gemini" to AngularPointInterpretation(
            point = "DC",
            sign = "Gemini",
            title = "Descendant in Gemini: Communicative Partnerships",
            interpretation = "You're attracted to partners who are intelligent, communicative, and versatile. You seek relationships that stimulate your mind and offer variety. Your ideal partner is witty, curious, and keeps you mentally engaged. In partnerships, you may need to balance your own depth and intuition (Sagittarius Ascendant) with the need for a partner who brings lightness and intellectual exchange. You grow through relationships that enhance your communication skills.",
            keywords = listOf("Intellectual partners", "Communicative relationships", "Curious attractions", "Mental connections")
        ),
        "DC-Cancer" to AngularPointInterpretation(
            point = "DC",
            sign = "Cancer",
            title = "Descendant in Cancer: Nurturing Partnerships",
            interpretation = "You're attracted to partners who are nurturing, emotionally sensitive, and family-oriented. You seek relationships that provide emotional security and a sense of home. Your ideal partner is caring, intuitive, and values emotional intimacy. In partnerships, you may need to balance your own ambition and public focus (Capricorn Ascendant) with the need for a partner who tends to emotional and domestic needs. You grow through relationships that teach you emotional openness.",
            keywords = listOf("Nurturing partners", "Emotional relationships", "Caring attractions", "Family-oriented connections")
        ),
        "DC-Leo" to AngularPointInterpretation(
            point = "DC",
            sign = "Leo",
            title = "Descendant in Leo: Passionate Partnerships",
            interpretation = "You're attracted to partners who are confident, creative, and generous. You seek relationships that are warm, expressive, and filled with romance. Your ideal partner is proud, playful, and brings drama and excitement to your life. In partnerships, you may need to balance your own humanitarian ideals (Aquarius Ascendant) with the need for a partner who celebrates individual specialness. You grow through relationships that teach you warmth and self-expression.",
            keywords = listOf("Confident partners", "Romantic relationships", "Creative attractions", "Generous connections")
        ),
        "DC-Virgo" to AngularPointInterpretation(
            point = "DC",
            sign = "Virgo",
            title = "Descendant in Virgo: Practical Partnerships",
            interpretation = "You're attracted to partners who are practical, helpful, and detail-oriented. You seek relationships that improve your life and support your well-being. Your ideal partner is analytical, health-conscious, and values service and dedication. In partnerships, you may need to balance your own dreamy nature (Pisces Ascendant) with the need for a partner who brings order and practicality. You grow through relationships that teach you discernment and self-improvement.",
            keywords = listOf("Practical partners", "Helpful relationships", "Service-oriented attractions", "Dedicated connections")
        ),
        "DC-Libra" to AngularPointInterpretation(
            point = "DC",
            sign = "Libra",
            title = "Descendant in Libra: Harmonious Partnerships",
            interpretation = "You're attracted to partners who are diplomatic, fair, and aesthetically refined. You seek relationships that are balanced, harmonious, and socially graceful. Your ideal partner is charming, relationship-oriented, and values equality and beauty. In partnerships, you may need to balance your own assertiveness (Aries Ascendant) with the need for a partner who brings harmony and consideration. You grow through relationships that teach you cooperation and compromise.",
            keywords = listOf("Diplomatic partners", "Balanced relationships", "Harmonious attractions", "Refined connections")
        ),
        "DC-Scorpio" to AngularPointInterpretation(
            point = "DC",
            sign = "Scorpio",
            title = "Descendant in Scorpio: Intense Partnerships",
            interpretation = "You're attracted to partners who are deep, transformative, and emotionally powerful. You seek relationships that are intense, intimate, and transformational. Your ideal partner is passionate, perceptive, and unafraid of emotional depth and complexity. In partnerships, you may need to balance your own steadiness (Taurus Ascendant) with the need for a partner who brings intensity and change. You grow through relationships that teach you emotional depth and transformation.",
            keywords = listOf("Intense partners", "Transformative relationships", "Deep attractions", "Powerful connections")
        ),
        "DC-Sagittarius" to AngularPointInterpretation(
            point = "DC",
            sign = "Sagittarius",
            title = "Descendant in Sagittarius: Adventurous Partnerships",
            interpretation = "You're attracted to partners who are adventurous, philosophical, and free-spirited. You seek relationships that expand your horizons and offer growth. Your ideal partner is optimistic, honest, and shares your love of learning and exploration. In partnerships, you may need to balance your own attention to detail (Gemini Ascendant) with the need for a partner who brings vision and meaning. You grow through relationships that teach you faith and broader perspectives.",
            keywords = listOf("Adventurous partners", "Expansive relationships", "Philosophical attractions", "Free-spirited connections")
        ),
        "DC-Capricorn" to AngularPointInterpretation(
            point = "DC",
            sign = "Capricorn",
            title = "Descendant in Capricorn: Responsible Partnerships",
            interpretation = "You're attracted to partners who are mature, responsible, and ambitious. You seek relationships that are committed, stable, and support long-term goals. Your ideal partner is disciplined, reliable, and values achievement and status. In partnerships, you may need to balance your own emotional nature (Cancer Ascendant) with the need for a partner who brings structure and ambition. You grow through relationships that teach you discipline and long-term planning.",
            keywords = listOf("Mature partners", "Committed relationships", "Ambitious attractions", "Stable connections")
        ),
        "DC-Aquarius" to AngularPointInterpretation(
            point = "DC",
            sign = "Aquarius",
            title = "Descendant in Aquarius: Unconventional Partnerships",
            interpretation = "You're attracted to partners who are unique, innovative, and intellectually stimulating. You seek relationships that are unconventional, progressive, and allow freedom. Your ideal partner is independent, humanitarian, and values friendship within the relationship. In partnerships, you may need to balance your own need for attention (Leo Ascendant) with the need for a partner who brings detachment and progressive ideals. You grow through relationships that teach you objectivity and social consciousness.",
            keywords = listOf("Unique partners", "Progressive relationships", "Unconventional attractions", "Independent connections")
        ),
        "DC-Pisces" to AngularPointInterpretation(
            point = "DC",
            sign = "Pisces",
            title = "Descendant in Pisces: Spiritual Partnerships",
            interpretation = "You're attracted to partners who are compassionate, spiritual, and artistically sensitive. You seek relationships that are soulful, transcendent, and emotionally merged. Your ideal partner is empathetic, imaginative, and values spiritual and creative connection. In partnerships, you may need to balance your own practicality (Virgo Ascendant) with the need for a partner who brings romance and spiritual depth. You grow through relationships that teach you compassion and surrender.",
            keywords = listOf("Compassionate partners", "Spiritual relationships", "Artistic attractions", "Empathetic connections")
        ),

        // MIDHEAVEN (MC) - Career, Public Image, Life Direction
        "MC-Aries" to AngularPointInterpretation(
            point = "MC",
            sign = "Aries",
            title = "Midheaven in Aries: The Pioneer",
            interpretation = "Your public image is that of a trailblazer, leader, and independent achiever. You're drawn to careers that allow you to be first, take initiative, and work autonomously. Success comes through courage, innovation, and the willingness to take risks. You may be known for your direct approach, competitive spirit, and ability to start new ventures. Your ideal career path involves challenges that test your mettle and allow you to prove yourself.",
            keywords = listOf("Leadership roles", "Entrepreneurial spirit", "Independent career", "Pioneering achievements")
        ),
        "MC-Taurus" to AngularPointInterpretation(
            point = "MC",
            sign = "Taurus",
            title = "Midheaven in Taurus: The Builder",
            interpretation = "Your public image is that of someone reliable, practical, and successful in material terms. You're drawn to careers that offer financial security, stability, and tangible results. Success comes through patience, persistence, and building something of lasting value. You may be known for your good taste, business acumen, and ability to create wealth. Your ideal career path involves working with resources, beauty, or the earth.",
            keywords = listOf("Financial success", "Stable career", "Material achievements", "Practical reputation")
        ),
        "MC-Gemini" to AngularPointInterpretation(
            point = "MC",
            sign = "Gemini",
            title = "Midheaven in Gemini: The Communicator",
            interpretation = "Your public image is that of a versatile communicator, networker, and intellectual. You're drawn to careers involving writing, speaking, teaching, or connecting people and ideas. Success comes through adaptability, curiosity, and the ability to gather and share information. You may be known for your wit, diverse interests, and mental agility. Your ideal career path allows variety and keeps you mentally stimulated.",
            keywords = listOf("Communication careers", "Versatile reputation", "Intellectual achievements", "Networking success")
        ),
        "MC-Cancer" to AngularPointInterpretation(
            point = "MC",
            sign = "Cancer",
            title = "Midheaven in Cancer: The Nurturer",
            interpretation = "Your public image is that of a caring, protective, and emotionally attuned professional. You're drawn to careers involving caregiving, hospitality, real estate, or working with families and homes. Success comes through emotional intelligence, nurturing others, and creating a sense of belonging. You may be known for your empathy, protective instincts, and ability to make others feel safe. Your ideal career path allows you to care for and support others.",
            keywords = listOf("Caregiving careers", "Nurturing reputation", "Emotional achievements", "Protective leadership")
        ),
        "MC-Leo" to AngularPointInterpretation(
            point = "MC",
            sign = "Leo",
            title = "Midheaven in Leo: The Star",
            interpretation = "Your public image is that of a creative, confident, and charismatic leader. You're drawn to careers in entertainment, arts, leadership, or any field where you can shine. Success comes through self-expression, creativity, and the courage to stand in the spotlight. You may be known for your warmth, generosity, and dramatic flair. Your ideal career path allows you to express your unique talents and be recognized for them.",
            keywords = listOf("Creative careers", "Charismatic reputation", "Artistic achievements", "Leadership recognition")
        ),
        "MC-Virgo" to AngularPointInterpretation(
            point = "MC",
            sign = "Virgo",
            title = "Midheaven in Virgo: The Perfectionist",
            interpretation = "Your public image is that of a skilled, efficient, and detail-oriented professional. You're drawn to careers in health, service, analysis, or craftsmanship. Success comes through precision, dedication to improvement, and practical problem-solving. You may be known for your competence, reliability, and high standards. Your ideal career path involves being of service and refining your skills to excellence.",
            keywords = listOf("Service careers", "Skilled reputation", "Detail-oriented achievements", "Health professions")
        ),
        "MC-Libra" to AngularPointInterpretation(
            point = "MC",
            sign = "Libra",
            title = "Midheaven in Libra: The Diplomat",
            interpretation = "Your public image is that of a fair, gracious, and socially skilled professional. You're drawn to careers in law, diplomacy, arts, design, or relationship counseling. Success comes through your ability to create harmony, see multiple perspectives, and facilitate cooperation. You may be known for your charm, aesthetic sense, and ability to bring people together. Your ideal career path involves creating balance and beauty.",
            keywords = listOf("Diplomatic careers", "Balanced reputation", "Artistic achievements", "Relationship expertise")
        ),
        "MC-Scorpio" to AngularPointInterpretation(
            point = "MC",
            sign = "Scorpio",
            title = "Midheaven in Scorpio: The Transformer",
            interpretation = "Your public image is that of a powerful, intense, and transformative force. You're drawn to careers in psychology, research, finance, investigation, or healing. Success comes through your ability to dive deep, uncover hidden truths, and facilitate transformation. You may be known for your intensity, perceptiveness, and ability to handle crisis. Your ideal career path involves depth, power, and profound change.",
            keywords = listOf("Transformative careers", "Powerful reputation", "Deep achievements", "Investigative work")
        ),
        "MC-Sagittarius" to AngularPointInterpretation(
            point = "MC",
            sign = "Sagittarius",
            title = "Midheaven in Sagittarius: The Explorer",
            interpretation = "Your public image is that of an adventurer, teacher, and philosopher. You're drawn to careers in education, travel, publishing, law, or spirituality. Success comes through your ability to inspire, share knowledge, and expand horizons. You may be known for your optimism, wisdom, and international or multicultural perspective. Your ideal career path involves exploration, learning, and sharing truth.",
            keywords = listOf("Teaching careers", "Adventurous reputation", "Philosophical achievements", "International work")
        ),
        "MC-Capricorn" to AngularPointInterpretation(
            point = "MC",
            sign = "Capricorn",
            title = "Midheaven in Capricorn: The Achiever",
            interpretation = "Your public image is that of an ambitious, authoritative, and accomplished professional. You're drawn to careers in business, government, management, or any field with clear advancement. Success comes through discipline, long-term planning, and the willingness to work your way to the top. You may be known for your professionalism, integrity, and tangible achievements. Your ideal career path involves building a lasting legacy.",
            keywords = listOf("Executive careers", "Authoritative reputation", "Professional achievements", "Long-term success")
        ),
        "MC-Aquarius" to AngularPointInterpretation(
            point = "MC",
            sign = "Aquarius",
            title = "Midheaven in Aquarius: The Innovator",
            interpretation = "Your public image is that of an innovative, progressive, and humanitarian professional. You're drawn to careers in technology, social reform, science, or group work. Success comes through your ability to think outside the box, embrace change, and work toward collective progress. You may be known for your originality, objectivity, and contribution to social causes. Your ideal career path involves innovation and making the world a better place.",
            keywords = listOf("Innovative careers", "Progressive reputation", "Humanitarian achievements", "Technology work")
        ),
        "MC-Pisces" to AngularPointInterpretation(
            point = "MC",
            sign = "Pisces",
            title = "Midheaven in Pisces: The Mystic",
            interpretation = "Your public image is that of a compassionate, creative, and spiritually attuned professional. You're drawn to careers in the arts, healing, spirituality, or charitable work. Success comes through your ability to channel inspiration, serve selflessly, and connect with the transcendent. You may be known for your empathy, imagination, and ability to dissolve boundaries. Your ideal career path involves creativity, compassion, and spiritual service.",
            keywords = listOf("Creative careers", "Compassionate reputation", "Spiritual achievements", "Healing work")
        )
    )

    /**
     * Get interpretation for an angular point in a specific sign
     */
    fun getInterpretation(point: String, sign: String): AngularPointInterpretation? {
        val key = "$point-${sign.replaceFirstChar { it.uppercase() }}"
        return interpretations[key]
    }

    /**
     * Get all interpretations for a specific angular point
     */
    fun getInterpretationsForPoint(point: String): List<AngularPointInterpretation> {
        return interpretations.values.filter { it.point == point }
    }
}
