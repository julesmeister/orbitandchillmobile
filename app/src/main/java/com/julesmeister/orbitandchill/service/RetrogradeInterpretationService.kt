package com.julesmeister.orbitandchill.service

/**
 * Retrograde Interpretation Service
 *
 * Provides interpretations for retrograde planets in natal charts
 * Retrograde planets appear to move backward from Earth's perspective
 *
 * In natal charts, retrograde planets indicate:
 * - Internalized energy (turned inward rather than outward)
 * - Past-life themes or karmic lessons
 * - Non-traditional expression of planet's energy
 * - Need for deeper reflection in that planet's domain
 *
 * Ported from React project's retrogradeInterpretations.ts
 */
object RetrogradeInterpretationService {

    /**
     * Get retrograde interpretation for a planet
     * @param planet Planet name (lowercase: mercury, venus, mars, etc.)
     * @return Interpretation string or empty if planet can't be retrograde or no interpretation
     */
    fun getRetrogradeInterpretation(planet: String): String {
        return retrogradeInterpretations[planet.lowercase()] ?: ""
    }

    /**
     * Check if a planet can be retrograde
     * Sun and Moon never go retrograde
     */
    fun canBeRetrograde(planet: String): Boolean {
        val p = planet.lowercase()
        return p !in listOf("sun", "moon")
    }

    /**
     * Retrograde Interpretations for Natal Charts
     */
    private val retrogradeInterpretations = mapOf(
        "mercury" to """
Mercury Retrograde in your natal chart gives you an introspective, contemplative mind. You process information internally before expressing it, often reviewing and reconsidering thoughts multiple times. This creates depth of thinking but can manifest as hesitation in communication or difficulty with immediate verbal expression.

**Thinking Style:**
Your mental processes work differently from the linear, forward-moving Mercury direct pattern. You think in spirals, circles, and layers - revisiting ideas from new angles, finding connections others miss. This makes you excellent at research, investigation, and seeing beneath surface appearances. You question conventional wisdom naturally and may struggle with "thinking on your feet" but excel at careful, thorough analysis.

**Communication:**
You may experience delays, miscommunications, or need to clarify yourself frequently - not because you're unclear but because your depth of thought doesn't always translate easily into simple statements. You might be better at written communication where you can revise, or prefer one-on-one conversations where you have time to fully express nuanced ideas. Some with Mercury retrograde are late bloomers in communication skills.

**Learning:**
Traditional education may have been challenging if it demanded quick answers or linear thinking. You learn by going back over material, connecting it to what you already know, internalizing it deeply. Once you truly understand something, your grasp is profound - but the process is recursive rather than sequential.

**Gifts:**
Deep, original thinking; ability to see what others overlook; excellent research and investigation skills; capacity to reconsider and revise; less susceptible to mental programming or propaganda; unique perspective that can offer breakthrough insights when conventional thinking fails.

**Challenges:**
Difficulty with immediate verbal responses; tendency to overthink or second-guess; miscommunications or feeling misunderstood; struggles with quick decision-making; may be labeled "slow" when actually processing more deeply; can get stuck in analysis paralysis.

**Integration:**
Learn to trust your reflective process while developing strategies for times when quick communication is needed. Your depth is a gift - don't rush it. Create space for the revision and reconsideration your mind naturally needs. Write things down, take time before responding, and honor that your mental process is thorough rather than fast.
        """.trimIndent(),

        "venus" to """
Venus Retrograde in your natal chart indicates internalized values and a unique approach to love, beauty, and relationships. You develop your sense of worth, aesthetic preferences, and relationship patterns through deep internal reflection rather than social conditioning. This creates authenticity in love but can manifest as difficulty receiving affection or challenges with self-worth.

**Love & Relationships:**
Your approach to love is introspective and often unconventional. You may struggle with typical dating patterns, feel awkward with romantic gestures, or question whether you're "doing relationships right." Past relationship patterns may need conscious reworking. You're learning to love in your own way, which is often deeper and more authentic than Venus direct expressions, but the path involves releasing old patterns and discovering what love truly means to you.

**Self-Worth:**
Self-esteem is an internal journey for you, not easily bolstered by external validation. Compliments may feel uncomfortable or undeserved. You're developing worth from the inside out, which ultimately creates unshakeable self-value, but the process involves confronting deep questions about deserving love, pleasure, and beauty. Past experiences (this life or others) may have damaged natural self-love, requiring conscious healing.

**Values & Aesthetics:**
Your sense of beauty and value is uniquely yours, often at odds with mainstream preferences. You may have been told your taste is "weird" or "wrong" but you're developing authentic appreciation that doesn't depend on others' approval. Financial values may also be unconventional - you might struggle with receiving money or have unique ideas about worth and exchange.

**Pleasure & Enjoyment:**
Allowing yourself pleasure requires conscious permission. You may feel guilty enjoying beautiful things, doubt you deserve enjoyment, or struggle to relax into sensual experience. There's often a past pattern of denied pleasure that you're learning to reverse. Your capacity for pleasure, once accessed, can be profound.

**Gifts:**
Authentic, unique sense of beauty; depth in relationships once trust is established; ability to love unconventionally; development of true self-worth independent of others; artistic vision that doesn't follow trends; capacity to help others discover their own authentic values.

**Challenges:**
Difficulty receiving love and compliments; struggles with self-worth and deserving; feeling awkward in romance; questioning whether you love "correctly"; delayed or complicated relationship patterns; potential to reject pleasure or beauty; may attract partners who mirror self-worth issues.

**Integration:**
Consciously choose to receive love, even when it feels uncomfortable. Recognize that your unique approach to relationships is valid, not wrong. Work on self-worth from the inside out, without needing external validation. Allow yourself pleasure and beauty as a practice. Your depth in love, once accessed, is a profound gift.
        """.trimIndent(),

        "mars" to """
Mars Retrograde in your natal chart indicates internalized drive, desire, and assertion. Your will, anger, and sexual energy turn inward rather than expressing outwardly with ease. This creates potential for deep self-motivation and spiritual warrior energy, but can manifest as difficulty with direct action, assertion, or anger expression.

**Action & Drive:**
Your energy and initiative work differently from the straightforward Mars direct pattern. You may hesitate before acting, second-guess your impulses, or struggle with decisive action. This isn't weakness - it's a different rhythm. Your drive builds internally before expression, creating powerful but delayed action. You may be a "late starter" who becomes unstoppable once truly committed, or someone whose greatest achievements come after long internal preparation.

**Anger & Assertion:**
Direct anger expression may be difficult. You might swallow anger, turn it inward, or express it in passive-aggressive ways. Learning healthy assertion is a key life lesson. There's often a past pattern (this life or karmic) of being punished for anger or action, creating current hesitation. Your challenge is reclaiming your right to be angry, to say no, to assert boundaries - without guilt or fear.

**Sexuality & Desire:**
Sexual energy may be complex, internalized, or non-traditional. You might experience desire differently from conventional patterns, have blocks around sexual expression, or need to consciously work with sexual energy. Past sexual shame or trauma (personal or collective) may need healing. Your sexuality, once accessed authentically, can be profoundly transformative.

**Competition & Conflict:**
Direct competition may be uncomfortable. You might avoid conflict, win battles through strategy rather than confrontation, or excel at indirect approaches. Military strategy rather than direct combat. You can be a peaceful warrior - powerful in pursuit of causes you believe in, but not naturally combative for its own sake.

**Physical Energy:**
Energy levels may fluctuate or work in cycles rather than being consistently available. You might push too hard then collapse, or struggle to access energy on demand. Learning to work with your natural energy rhythms rather than forcing consistent output is important.

**Gifts:**
Strategic, thoughtful action; spiritual warrior energy; ability to motivate yourself without external pressure; depth of passion once fully committed; powerful action after thorough preparation; capacity to transmute anger into constructive force; potential for tantric or transformative approaches to sexuality.

**Challenges:**
Difficulty with direct action and assertion; struggles with anger expression; tendency toward passive-aggression; delayed or blocked sexual expression; problems with competition or conflict; energy that doesn't respond to will; may attract aggressive partners or situations that force confrontation with action issues.

**Integration:**
Practice direct assertion in small ways, building your capacity to act and express anger healthily. Recognize that your hesitation isn't cowardice - it's a different approach to will and desire. Work with your natural energy cycles rather than forcing constant output. Healing sexual shame and reclaiming healthy desire may be transformative. Your considered action, once taken, can be powerfully effective.
        """.trimIndent(),

        "jupiter" to """
Jupiter Retrograde in your natal chart indicates internalized faith, wisdom, and expansion. Your sense of meaning, optimism, and growth turn inward rather than expressing through external adventure or conventional religious/philosophical frameworks. This creates deep inner faith and wisdom, but can manifest as struggles with optimism, difficulty trusting life's abundance, or questioning traditional beliefs.

**Faith & Belief:**
Your relationship with faith is personal, questioning, and internally developed rather than adopted from external sources. You may struggle with organized religion, question optimistic platitudes, or doubt the "everything happens for a reason" mentality. This isn't pessimism - it's the development of authentic faith through personal experience rather than inherited belief. Your faith, once earned through your own spiritual journey, is unshakeable.

**Meaning & Philosophy:**
You develop your life philosophy through internal reflection rather than accepting traditional wisdom. Conventional success markers may feel meaningless. You're finding your own sense of purpose, which often emerges later in life or through crisis that strips away false meanings. Your philosophical understanding, when mature, has depth that transcends religious dogma.

**Growth & Expansion:**
Expansion happens internally rather than through external travel or acquisition. You might resist opportunities, doubt good fortune, or struggle to believe in possibilities that excite others. Past experiences of excess, overextension, or false promises may create current caution. You're learning to trust growth at your own pace, in your own way.

**Optimism & Abundance:**
Natural Jupiterian optimism may be difficult to access. You might expect disappointment, struggle to trust good things, or feel that abundance is for others but not you. This often stems from past experiences of having hope crushed or expansion leading to downfall. Rebuilding trust in life's benevolence is a key journey.

**Teaching & Wisdom:**
You may resist the teacher role or doubt your wisdom even when profound understanding exists. Your knowledge is internalized, integrated deeply before sharing. You might be a reluctant teacher who, when finally teaching, offers wisdom that transforms because it's lived rather than theoretical.

**Gifts:**
Deep, authentic faith developed through personal experience; wisdom that transcends dogma; philosophical understanding earned through questioning; ability to help others find their own meaning rather than imposing beliefs; growth that's sustainable because it's internally motivated; profound spiritual understanding once accessed.

**Challenges:**
Difficulty with optimism and trusting good fortune; struggles with conventional religion or philosophy; tendency to doubt possibilities or expect disappointment; resistance to expansion or opportunity; may self-sabotage when things go well; can be cynical about faith, hope, or meaning; potential to reject abundance or growth.

**Integration:**
Build your own philosophy through lived experience rather than adopted belief. Allow yourself to hope and expand at your own pace. Question everything until you find what's authentically true for you. Your hard-won wisdom is valuable precisely because it's tested and real. Trust that your internal sense of meaning, once found, is more reliable than any external philosophy could be.
        """.trimIndent(),

        "saturn" to """
Saturn Retrograde in your natal chart indicates internalized authority, discipline, and structure. Your relationship with responsibility, limitation, and mastery turns inward rather than being directed by external rules or authorities. This creates potential for authentic self-mastery and inner authority, but can manifest as harsh self-criticism, difficulty with external authority, or struggles with self-discipline.

**Authority & Rules:**
You have a complex relationship with external authority. You may resist being told what to do, question rules and structures, or struggle with bosses and authority figures. This isn't mere rebellion - it's the need to develop your own internal authority rather than submitting to external control. You're learning to be your own authority, which requires questioning all external authorities first.

**Self-Discipline:**
Discipline is internalized, which can manifest as either harsh self-criticism or difficulty maintaining structure. You might be incredibly hard on yourself, holding yourself to impossible standards, while simultaneously struggling with external commitments or deadlines. The work is developing healthy internal discipline that serves you rather than punishes you.

**Responsibility:**
You may take on too much responsibility, feeling everything is your fault, or swing to the opposite - avoiding responsibility and commitment. Past experiences of being overburdened, punished unfairly, or abandoned when needing support create current patterns. Learning where your responsibility truly lies, and where it doesn't, is crucial.

**Achievement & Success:**
Traditional achievement may feel empty or be approached with extreme seriousness. You might struggle to acknowledge your accomplishments or never feel "enough" no matter what you achieve. Success, when it comes, often arrives later in life after deep internal work on self-worth and realistic standards. Your achievements, once earned through genuine mastery, are lasting.

**Time & Limitation:**
Your relationship with time and limitation is internalized. You might feel you're "behind" others, that time is running out, or struggle with aging. Alternately, you might ignore practical limitations until reality forces confrontation. Learning to work wisely with time and limits, neither obsessing nor ignoring, is important.

**Fear & Restriction:**
Internalized Saturn can manifest as pervasive fear, depression, or feeling restricted by invisible barriers. The limitations may be more internal than external - the prison is in your mind. Recognizing which restrictions are real and which are self-imposed is transformative.

**Gifts:**
Authentic self-mastery developed from within; ability to be your own authority; wisdom about structure and limitation; capacity for sustained effort on self-chosen goals; profound understanding of responsibility; potential to achieve mastery through internal discipline; ability to help others develop self-authority.

**Challenges:**
Harsh self-criticism and impossible standards; difficulty with external authority; struggles with consistent self-discipline; tendency to take on too much responsibility or avoid it entirely; delayed success or difficulty acknowledging achievement; depression, fear, or sense of restriction; may attract controlling authority figures or situations forcing confrontation with structure.

**Integration:**
Develop internal authority that's wise and compassionate rather than harsh. Learn to be your own good parent - firm but fair, disciplined but not punishing. Question external authorities while building authentic self-mastery. Recognize that limitations can be workable constraints rather than prisons. Your capacity for self-directed achievement, once accessed healthily, is remarkable.
        """.trimIndent(),

        "uranus" to """
Uranus Retrograde in your natal chart indicates internalized rebellion, innovation, and awakening. Your need for freedom, originality, and breakthrough operates internally rather than through external revolution. This creates potential for profound inner awakening and unique genius, but can manifest as internal restlessness, difficulty expressing your uniqueness, or sudden internal upheavals.

**Rebellion & Freedom:**
Your rebellious, freedom-seeking energy turns inward. You may appear conventional on the surface while experiencing intense internal rebellion. The revolutionary impulse might be directed at your own limitations, beliefs, or patterns rather than external systems. You're breaking free from internal programming, which can be more radical than external revolution.

**Originality & Uniqueness:**
Your uniqueness is deeply internalized and may not be immediately visible to others. You might struggle to express or embody your originality, feeling "weird" inside while presenting a normal exterior. The work is bringing your internal uniqueness into external expression without fear of rejection. Your authentic self, when revealed, is truly original.

**Awakening & Insight:**
Breakthrough insights and awakenings happen internally, sometimes as sudden revelations that completely shift your perspective. These internal earthquakes can be disorienting - your entire worldview might change in a moment, but the external world doesn't reflect or validate the shift. Learning to trust and integrate sudden internal knowing is important.

**Change & Innovation:**
You may resist external change while experiencing constant internal revolution. Or you might create sudden external changes to match internal shifts. The pattern is often: long periods of internal transformation followed by sudden external manifestation. Your innovations come from deep internal experimentation.

**Technology & Progress:**
Relationship with technology and progress is internalized. You might use technology in unique ways, have insights about future developments before they're mainstream, or experience technological/scientific understanding as personal awakening rather than external knowledge.

**Groups & Community:**
Connection to groups, community, or collective consciousness is internalized. You might feel alienated from groups while being deeply attuned to collective currents. Your contribution to collective evolution is through internal shifts that ripple outward rather than external activism.

**Gifts:**
Profound capacity for internal awakening; unique insights from deep internal experimentation; ability to revolutionize yourself from within; original genius that emerges from internalized innovation; freedom that doesn't depend on external circumstances; potential to catalyze others' awakenings through your example of internal revolution.

**Challenges:**
Difficulty expressing uniqueness externally; internal restlessness or feeling "weird"; sudden internal upheavals that others don't see; struggle to find your tribe or feel belonging; may resist change externally while experiencing internal chaos; can experience awakenings as destabilizing without external support or validation.

**Integration:**
Honor your need for internal revolution while finding ways to express your uniqueness externally. Trust sudden insights and awakenings even without external validation. Your originality is valuable - don't hide it to fit in. Find others who appreciate authentic individuality. Your internal freedom, once stabilized, becomes unshakeable and can inspire others to liberate themselves.
        """.trimIndent(),

        "neptune" to """
Neptune Retrograde in your natal chart indicates internalized spirituality, imagination, and transcendence. Your connection to the divine, creative inspiration, and capacity for oneness turn inward rather than being directed outward through conventional spiritual or artistic channels. This creates potential for profound mystical experience and artistic vision, but can manifest as spiritual confusion, difficulty with boundaries, or internalized escapism.

**Spirituality & Faith:**
Your spiritual connection is deeply personal and internalized. You may struggle with organized religion, distrust spiritual teachers, or question mystical experiences. This isn't spiritual poverty - it's the development of direct, unmediated connection to the divine. Past experiences of spiritual deception, religious abuse, or false transcendence create current caution. Your mysticism, when accessed authentically, is pure.

**Imagination & Creativity:**
Creative and imaginative gifts are internalized and may not flow easily into external expression. You might have profound visions, dreams, or artistic insights that you struggle to manifest. The inspiration is there, deeply, but bringing it through into form requires conscious work. Your imagination can be so vivid that external reality feels disappointing by comparison.

**Boundaries & Reality:**
Distinguishing between reality and illusion is internalized work. You may have porous boundaries, struggle to know what's real, or experience confusion about where you end and others begin. Past experiences of boundary violation, gaslighting, or having your reality denied create current challenges with discernment. Learning to trust your perception while maintaining healthy boundaries is crucial.

**Compassion & Service:**
Your compassion and desire to serve may be internalized or confused. You might struggle with healthy helping - either over-giving to the point of martyrdom or withdrawing from service entirely. Finding the balance between compassion and boundaries, between helping and enabling, is a key journey.

**Escapism & Addiction:**
Tendencies toward escapism turn inward. Rather than external substances or behaviors, you might escape into fantasy, dissociation, or internal worlds. Or there may be struggles with actual addiction requiring recognition that external substances can't provide the transcendence you seek. True transcendence is found through healthy spiritual practice.

**Illusion & Deception:**
You may deceive yourself or struggle with others' deceptions. There's often a pattern of idealization followed by disillusionment - seeing things through rose-colored glasses then crashing when reality intrudes. Learning realistic perception that can hold both ideal and real is important.

**Gifts:**
Direct mystical connection without intermediaries; profound imagination and artistic vision once expressed; ability to access transcendent states through internal practice; compassion developed through understanding suffering; potential for healing through spiritual means; capacity to help others navigate illusion and find authentic spirituality.

**Challenges:**
Spiritual confusion or distrust of mystical experience; difficulty manifesting creative vision; struggles with boundaries and reality testing; tendency toward escapism or addiction; potential for self-deception or being deceived; may experience disillusionment in spirituality, creativity, or relationships; can feel lost between worlds.

**Integration:**
Develop direct spiritual practice that doesn't depend on external validation. Work consciously with boundaries - you can be compassionate and boundaried. Bring your visions and imagination into form through disciplined creative practice. Test reality while honoring mysticism. Your internalized Neptune, when expressed authentically, offers profound spiritual and creative gifts to the world.
        """.trimIndent(),

        "pluto" to """
Pluto Retrograde in your natal chart indicates internalized power, transformation, and depth. Your relationship with personal power, psychological intensity, and transformative processes turns inward rather than being directed outward. This creates potential for profound self-transformation and authentic power, but can manifest as power struggles with yourself, difficulty expressing intensity, or internalized control issues.

**Power & Control:**
Your relationship with power is deeply internalized. You may struggle with expressing power directly, fear your own intensity, or experience internal power struggles. Past experiences of powerlessness, abuse of power, or being controlled create current patterns. You're learning to own your power without dominating others or being dominated - to be powerful from within.

**Transformation & Death/Rebirth:**
Transformative processes happen primarily internally. You may go through complete psychological death and rebirth cycles that are invisible to others. These internal transformations are profound - your entire psyche can be restructured - but the external world may not reflect or recognize the magnitude of change. You're learning to trust and navigate deep transformation as an internal process.

**Intensity & Depth:**
Your emotional and psychological intensity turns inward. You may appear calm on the surface while experiencing volcanic emotions internally. Or you might fear your own depth, keeping it hidden. Learning to express and share your intensity in relationships without overwhelming others (or being overwhelmed) is important.

**Sexuality & Intimacy:**
Sexual and intimate power is internalized and complex. You may struggle with power dynamics in intimacy, experience sexuality as intensely psychological, or have fears around merging deeply with others. Past experiences of violation, manipulation, or power abuse in intimacy create current caution. Healing allows access to profound transformative sexuality.

**Obsession & Compulsion:**
Obsessive or compulsive patterns may be internalized. You might obsess over self-improvement, psychological analysis, or internal power. The deep Plutonian drive to penetrate to truth turns on yourself - this can be powerfully transformative or destructively self-destructive, depending on consciousness.

**Shadow & Darkness:**
Your relationship with shadow, darkness, and the taboo is deeply personal. You may be fascinated by psychology, the occult, or life's mysteries. Or you might fear your own darkness, repressing shadow material that then operates unconsciously. Integration requires facing and owning all of yourself, light and dark.

**Survival & Resources:**
Issues of survival, shared resources, and financial/emotional exchange are internalized. You may have deep fears about survival, struggle with trust in shared resources, or experience power struggles around money and exchange in relationships. Learning that you can be powerful and vulnerable, that you can share resources without losing power, is transformative.

**Gifts:**
Profound capacity for self-transformation; authentic power that doesn't need to dominate; psychological insight and depth; ability to navigate death/rebirth cycles; potential for deep healing of self and others; understanding of power dynamics; capacity to transform darkness into light through internal alchemy.

**Challenges:**
Internal power struggles and control issues; difficulty expressing intensity healthily; fear of own depth or power; tendency toward obsessive self-analysis; struggles with intimacy and trust; may repress shadow material until it explodes; can experience transformation as destructive rather than regenerative; potential to turn power against yourself.

**Integration:**
Own your power consciously - you're more powerful than you realize. Face your shadow and intensity without fear or repression. Allow transformation to happen in its own time, trusting the process. Your depth is a gift, not something to hide. Learning to be powerful without controlling, intimate without losing yourself, transforms your relationship with your own plutonian nature. Your capacity for regeneration, once accessed, is profound.
        """.trimIndent()
    )
}
