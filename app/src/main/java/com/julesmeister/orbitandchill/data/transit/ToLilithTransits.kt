package com.julesmeister.orbitandchill.data.transit

/**
 * Transits TO Natal Lilith (Black Moon Lilith)
 * When planets activate your natal shadow feminine power and rejection wounds
 * All 10 planets × 5 aspects = 50 interpretations
 */
object ToLilithTransits {

    val interpretations = mapOf(
        // Sun to Natal Lilith
        "sun_conjunction_lilith" to "Your identity illuminates shadow self. Conscious awareness of rejected parts. Face your wildness openly. Sexual and creative power visible to others. This yearly touchpoint activates authentic self-expression. Own your dark feminine boldly. Integrate shadow with ego. Express taboo aspects confidently.",
        "sun_opposition_lilith" to "Others mirror your shadow self. Relationships reflect rejected wildness. Partners embody your dark feminine. Balance civilized identity with raw truth. See your shadow externally. Sexual or creative projection. Reclaim power from others. Integrate what you've rejected.",
        "sun_square_lilith" to "Identity crisis about shadow self. Tension between ego and wildness. Face shame or rejection actively. Your dark feminine challenges current path. Quarterly confrontation with taboo parts. Growth through owning shadow. Uncomfortable but necessary integration. Express authentic power despite fear.",
        "sun_trine_lilith" to "Easy expression of shadow self. Identity harmonizes with wildness naturally. Sexual and creative power flows confidently. Dark feminine supports goals. This yearly blessing activates authentic power. Express taboo aspects gracefully. Shadow strengthens identity. Own your wildness easily.",
        "sun_sextile_lilith" to "Gentle shadow activation. Minor opportunities to express wildness. Identity supports dark feminine moderately. Small steps toward authentic power. Comfortable expression of rejected parts. Sexual or creative confidence increases slightly. Shadow accessible to ego. Gradual integration.",

        // Moon to Natal Lilith
        "moon_conjunction_lilith" to "Emotional shadow and primal feelings surface. Deep wounds about femininity activated. Instincts align with wildness. This monthly touchpoint awakens dark goddess. Feel your rejected emotions fully. Maternal wounds or raw feminine power emerges. Trust primal instincts. Honor shadow feelings.",
        "moon_opposition_lilith" to "Others trigger emotional shadow. Relationships reflect maternal wounds. Partners embody wild femininity. Balance emotional needs with dark truth. See your primal feelings externally. Projection of rejected emotions. Reclaim feminine power from others. Heal through facing shadow.",
        "moon_square_lilith" to "Emotional crisis about shadow. Feelings clash with wildness. Maternal wounds surface painfully. Security needs vs. dark feminine. Monthly challenge to emotional authenticity. Growth through feeling rejected parts. Uncomfortable but healing. Integrate primal emotions with needs.",
        "moon_trine_lilith" to "Easy emotional shadow expression. Feelings harmonize with wildness naturally. Maternal healing flows. Dark goddess energy comfortable. This monthly blessing activates primal feminine. Feel shadow emotions safely. Instincts support authenticity. Own your dark feelings easily.",
        "moon_sextile_lilith" to "Gentle emotional shadow work. Minor wound activation. Feelings support dark feminine moderately. Small healing opportunities. Comfortable expression of primal emotions. Maternal wounds accessible. Shadow feelings available. Gradual emotional integration.",

        // Mercury to Natal Lilith
        "mercury_conjunction_lilith" to "Think and speak about shadow. Mental awareness of rejected parts. Communication activates wildness. Express taboo thoughts clearly. This transit every few weeks illuminates dark truth. Voice your shadow self. Controversial ideas emerge. Speak your wild wisdom boldly.",
        "mercury_opposition_lilith" to "Others speak your shadow truth. Conversations reflect rejected thoughts. Partners voice wild ideas. Balance thinking with dark wisdom. See your taboo thoughts externally. Communication projection. Reclaim dangerous voice from others. Hear your shadow through dialogue.",
        "mercury_square_lilith" to "Mental conflict about shadow. Thinking clashes with wildness. Communication challenges about taboo. Ideas vs. dark truth. Tension in expressing rejected thoughts. Growth through speaking shadow. Uncomfortable but liberating. Voice your wildness despite resistance.",
        "mercury_trine_lilith" to "Easy shadow communication. Thinking harmonizes with wildness naturally. Taboo ideas flow clearly. Dark wisdom speaks smoothly. This transit activates authentic voice. Express controversial thoughts gracefully. Mind supports shadow. Own your dangerous ideas easily.",
        "mercury_sextile_lilith" to "Gentle shadow thinking. Minor opportunities to voice wildness. Ideas support dark truth moderately. Small steps toward taboo expression. Comfortable communication of shadow. Controversial thoughts accessible. Wild wisdom available. Gradual mental integration.",

        // Venus to Natal Lilith
        "venus_conjunction_lilith" to "Love and desire activate shadow sexuality. Relationships awaken dark feminine. Taboo attractions surface. Raw magnetism intensifies. This transit every few weeks illuminates wild beauty. Express shadow desires. Sexual power activated. Own your dark attraction confidently.",
        "venus_opposition_lilith" to "Others embody sexual shadow. Relationships reflect rejected desires. Partners mirror wild attraction. Balance love with dark feminine. See your taboo wants externally. Projection of raw sexuality. Reclaim magnetic power from others. Heal through facing shadow desires.",
        "venus_square_lilith" to "Relationship crisis about shadow. Desires clash with wildness. Love vs. dark feminine conflict. Sexual shame surfaces. Tension in expressing taboo attraction. Growth through owning shadow wants. Uncomfortable but freeing. Integrate wild sexuality with values.",
        "venus_trine_lilith" to "Easy shadow desire expression. Love harmonizes with wildness naturally. Taboo attraction flows. Dark feminine beauty comfortable. This transit activates magnetic power. Express sexual shadow gracefully. Relationships support authenticity. Own your wild desires easily.",
        "venus_sextile_lilith" to "Gentle sexual shadow work. Minor desire activation. Love supports dark feminine moderately. Small steps toward taboo expression. Comfortable shadow sexuality. Wild attraction accessible. Magnetic power available. Gradual relationship integration.",

        // Mars to Natal Lilith
        "mars_conjunction_lilith" to "Action activates primal rage and desire. Energy ignites shadow power. Sexual magnetism explodes. Warrior goddess awakens. This transit every couple months unleashes wild force. Channel fury into empowerment. Take aggressive action boldly. Own your dark power fiercely.",
        "mars_opposition_lilith" to "Others provoke shadow rage. Conflicts reflect rejected anger. Partners embody wild aggression. Balance assertion with dark feminine. See your fury externally. Projection of primal power. Reclaim fierce energy from others. Face your shadow through battle.",
        "mars_square_lilith" to "Action crisis about shadow. Energy clashes with wildness. Rage vs. control conflict. Sexual power feels dangerous. Tension in expressing primal force. Growth through owning fury. Uncomfortable but empowering. Integrate wild aggression with will.",
        "mars_trine_lilith" to "Easy shadow power expression. Action harmonizes with wildness naturally. Primal energy flows fiercely. Dark warrior comfortable. This transit activates authentic force. Channel rage gracefully. Assertion supports shadow. Own your wild power easily.",
        "mars_sextile_lilith" to "Gentle shadow activation. Minor opportunities for primal expression. Energy supports dark feminine moderately. Small steps toward wild action. Comfortable shadow aggression. Fierce power accessible. Warrior goddess available. Gradual energy integration.",

        // Jupiter to Natal Lilith
        "jupiter_conjunction_lilith" to "Expand into shadow self. Growth activates wildness. Opportunities through dark feminine. Shameless expression blessed. This yearly transit magnifies authentic power. Grow through owning rejected parts. Philosophical embrace of shadow. Expand your wild wisdom boldly.",
        "jupiter_opposition_lilith" to "Others bring shadow expansion. Growth reflects rejected wildness. Partners offer dark opportunities. Balance beliefs with shadow truth. See your wildness magnified externally. Expansion through facing taboo. Reclaim wild philosophy from others. Grow through shadow integration.",
        "jupiter_square_lilith" to "Growth crisis about shadow. Expansion clashes with wildness. Beliefs vs. dark feminine conflict. Shame about authentic power. Tension in shameless expression. Growth through owning taboo wisdom. Uncomfortable but expansive. Integrate wildness with faith.",
        "jupiter_trine_lilith" to "Easy shadow expansion. Growth harmonizes with wildness naturally. Dark feminine brings luck. Shameless expression succeeds. This yearly blessing magnifies authentic power. Expand wild wisdom gracefully. Beliefs support shadow. Own your dark philosophy easily.",
        "jupiter_sextile_lilith" to "Gentle shadow growth. Minor expansion opportunities. Beliefs support dark feminine moderately. Small steps toward shameless expression. Comfortable wild wisdom. Taboo philosophy accessible. Shadow growth available. Gradual expansion.",

        // Saturn to Natal Lilith
        "saturn_conjunction_lilith" to "Structure shadow self systematically. Discipline integrates wildness. Authority acknowledges dark feminine. Karmic reckoning with rejection. This 29-year transit demands authentic power. Build on shadow foundations. Mature wild wisdom. Own your darkness responsibly.",
        "saturn_opposition_lilith" to "Others impose shadow structure. Authority reflects rejected wildness. Partners demand dark maturity. Balance discipline with shadow truth. See your wildness tested externally. Responsibility for taboo parts. Reclaim wild authority from others. Mature through shadow confrontation.",
        "saturn_square_lilith" to "Structure crisis about shadow. Discipline clashes with wildness. Authority vs. dark feminine conflict. Shame crystallizes. Limitation of authentic power. Growth through systematic shadow work. Painful but necessary. Integrate wildness with responsibility maturely.",
        "saturn_trine_lilith" to "Easy shadow discipline. Structure harmonizes with wildness naturally. Dark feminine gains authority. Karmic gifts through shadow. This rare transit builds authentic power. Discipline wild wisdom gracefully. Responsibility supports shadow. Own your darkness with maturity easily.",
        "saturn_sextile_lilith" to "Gentle shadow structuring. Minor discipline opportunities. Authority supports dark feminine moderately. Small steps toward mature wildness. Comfortable shadow responsibility. Wild authority accessible. Karmic shadow work available. Gradual structural integration.",

        // Uranus to Natal Lilith
        "uranus_conjunction_lilith" to "Sudden shadow awakening. Revolutionary wildness erupts. Freedom through dark feminine. Authentic power liberated. This 84-year transit breaks all taboos. Awaken to your shadow dramatically. Rebel with wild wisdom. Own your darkness revolutionarily.",
        "uranus_opposition_lilith" to "Others trigger shadow revolution. Freedom reflects rejected wildness. Partners bring sudden awakening. Balance liberation with shadow truth. See your wildness disrupted externally. Sudden shadow breakthrough. Reclaim wild freedom from others. Awaken through confrontation.",
        "uranus_square_lilith" to "Revolutionary crisis about shadow. Freedom clashes with wildness. Rebellion vs. dark feminine conflict. Chaos activates authentic power. Sudden shame or liberation. Growth through radical shadow work. Explosive but freeing. Integrate wildness with revolution courageously.",
        "uranus_trine_lilith" to "Easy shadow liberation. Revolution harmonizes with wildness naturally. Dark feminine breaks free. Authentic awakening flows. This rare transit unleashes wild wisdom. Rebel with shadow gracefully. Freedom supports dark truth. Own your wildness revolutionarily with ease.",
        "uranus_sextile_lilith" to "Gentle shadow awakening. Minor revolutionary opportunities. Freedom supports dark feminine moderately. Small breakthroughs in wildness. Comfortable shadow rebellion. Wild freedom accessible. Authentic power available. Gradual liberation.",

        // Neptune to Natal Lilith
        "neptune_conjunction_lilith" to "Spiritual shadow integration. Mystical wildness dissolves shame. Compassion for dark feminine. Dreams reveal rejected parts. This 165-year transit spiritualizes authentic power. Surrender to your shadow. Mystical wild wisdom. Own your darkness divinely.",
        "neptune_opposition_lilith" to "Others bring spiritual shadow. Mysticism reflects rejected wildness. Partners embody divine darkness. Balance faith with shadow truth. See your wildness spiritualized externally. Compassion for taboo. Reclaim wild divinity from others. Heal through mystical integration.",
        "neptune_square_lilith" to "Spiritual crisis about shadow. Faith clashes with wildness. Confusion vs. dark feminine conflict. Shame dissolves or intensifies. Illusions about authentic power. Growth through mystical shadow work. Confusing but healing. Integrate wildness with spirituality gently.",
        "neptune_trine_lilith" to "Easy shadow spiritualization. Faith harmonizes with wildness naturally. Dark feminine feels divine. Mystical acceptance flows. This rare transit blesses authentic power. Surrender to shadow gracefully. Spirituality supports wild truth. Own your darkness with compassion easily.",
        "neptune_sextile_lilith" to "Gentle spiritual shadow work. Minor mystical opportunities. Faith supports dark feminine moderately. Small steps toward sacred wildness. Comfortable shadow spirituality. Wild divinity accessible. Mystical power available. Gradual spiritual integration.",

        // Pluto to Natal Lilith
        "pluto_conjunction_lilith" to "Ultimate shadow transformation. Death and rebirth of dark feminine. Total power reclamation. Profound rejection healing. This 248-year transit devastates and empowers. Transform shadow completely. Destroy shame utterly. Own your absolute darkness powerfully.",
        "pluto_opposition_lilith" to "Others force shadow transformation. Power reflects ultimate wildness. Partners demand deep reckoning. Balance control with shadow truth. See your darkness transforming externally. Intense reclamation. Reclaim profound power from others. Rebirth through shadow confrontation.",
        "pluto_square_lilith" to "Transformation crisis about shadow. Power clashes with wildness violently. Death vs. dark feminine conflict. Ultimate shame surfaces. Crisis of authentic power. Growth through brutal shadow work. Devastating but empowering. Integrate wildness with transformation courageously.",
        "pluto_trine_lilith" to "Easy shadow transformation. Power harmonizes with wildness naturally. Dark feminine transforms profoundly. Ultimate reclamation flows. This rare transit empowers authentic darkness. Transform shadow gracefully. Depth supports wild truth. Own your complete power easily and absolutely.",
        "pluto_sextile_lilith" to "Gentle shadow transformation. Minor power opportunities. Depth supports dark feminine moderately. Small steps toward ultimate wildness. Comfortable shadow rebirth. Profound power accessible. Transformative darkness available. Gradual deep integration."
    )
}