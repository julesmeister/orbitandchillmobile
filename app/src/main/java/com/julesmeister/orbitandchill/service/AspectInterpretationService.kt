package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.ChartAspect

/**
 * Service for providing astrological aspect interpretations
 * Ported from React project's aspectInterpretations.ts
 */
object AspectInterpretationService {

    /**
     * Get interpretation for a given aspect
     */
    fun getAspectInterpretation(aspect: ChartAspect): String {
        val p1 = aspect.planet1.lowercase()
        val p2 = aspect.planet2.lowercase()
        val aspectType = aspect.aspect.lowercase()

        // Try both directions (planet1-planet2 and planet2-planet1)
        val aspectData =
            planetaryAspectCombinations[p1]?.get(p2)?.get(aspectType)
            ?: planetaryAspectCombinations[p2]?.get(p1)?.get(aspectType)

        // If found, check for scenario from external files or embedded data
        if (aspectData != null) {
            val interpretation = aspectData["interpretation"] ?: ""
            var scenario = aspectData["scenario"] ?: ""

            // If no scenario in main data, check external scenario files
            if (scenario.isEmpty()) {
                when {
                    p1 == "moon" -> scenario = MoonAspectScenarios.getMoonScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "moon" -> scenario = MoonAspectScenarios.getMoonScenarios()[p1]?.get(aspectType) ?: ""
                    p1 == "mercury" -> scenario = MercuryAspectScenarios.getMercuryScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "mercury" -> scenario = MercuryAspectScenarios.getMercuryScenarios()[p1]?.get(aspectType) ?: ""
                    p1 == "venus" -> scenario = VenusAspectScenarios.getVenusScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "venus" -> scenario = VenusAspectScenarios.getVenusScenarios()[p1]?.get(aspectType) ?: ""
                    p1 == "mars" -> scenario = MarsAspectScenarios.getMarsScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "mars" -> scenario = MarsAspectScenarios.getMarsScenarios()[p1]?.get(aspectType) ?: ""
                    p1 == "jupiter" -> scenario = JupiterAspectScenarios.getJupiterScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "jupiter" -> scenario = JupiterAspectScenarios.getJupiterScenarios()[p1]?.get(aspectType) ?: ""
                    p1 == "saturn" -> scenario = SaturnAspectScenarios.getSaturnScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "saturn" -> scenario = SaturnAspectScenarios.getSaturnScenarios()[p1]?.get(aspectType) ?: ""
                    p1 == "uranus" -> scenario = UranusAspectScenarios.getUranusScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "uranus" -> scenario = UranusAspectScenarios.getUranusScenarios()[p1]?.get(aspectType) ?: ""
                    p1 == "neptune" -> scenario = NeptuneAspectScenarios.getNeptuneScenarios()[p2]?.get(aspectType) ?: ""
                    p2 == "neptune" -> scenario = NeptuneAspectScenarios.getNeptuneScenarios()[p1]?.get(aspectType) ?: ""
                }
            }

            return if (scenario.isNotEmpty()) {
                "$interpretation\n\n$scenario"
            } else {
                interpretation
            }
        }

        // Fallback to generic interpretations
        return when (aspectType) {
            "conjunction" -> "These energies blend and intensify each other"
            "sextile" -> "These energies work together harmoniously and supportively"
            "square" -> "These energies create tension that drives growth and action"
            "trine" -> "These energies flow together naturally and easily"
            "opposition" -> "These energies create balance through conscious integration"
            "quincunx" -> "These energies require adjustment and conscious effort to integrate"
            "semisextile" -> "These energies support each other subtly and require minor adjustments"
            "semisquare" -> "These energies create mild friction that can be creatively channeled"
            "sesquisquare" -> "These energies create moderate tension requiring active integration"
            else -> "This aspect creates a unique dynamic between these planetary energies."
        }
    }

    /**
     * Comprehensive planetary aspect interpretations
     * Each planet pair has interpretations for conjunction, sextile, square, trine, opposition, and quincunx
     * Each aspect contains "interpretation" and "scenario" fields
     */
    private val planetaryAspectCombinations: Map<String, Map<String, Map<String, Map<String, String>>>> = mapOf(
        "sun" to mapOf(
            "moon" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "The conscious will and unconscious instincts merge, creating a focused but potentially one-sided personality. This aspect brings internal unity but may lack the creative tension needed for growth and self-awareness.",
                    "scenario" to "Example: You feel most authentic when your emotions and intentions are perfectly aligned. When deciding on a career change, your gut feelings and rational thoughts naturally agree, making choices feel obvious. However, you might struggle to understand people who experience inner conflict or seem contradictory, as you rarely experience this split yourself."
                ),
                "sextile" to mapOf(
                    "interpretation" to "The conscious and unconscious minds work together harmoniously when effort is applied. This creates emotional stability and the ability to integrate different aspects of personality with some conscious work.",
                    "scenario" to "Example: When you're upset about something, you can consciously work through your emotions by journaling or talking it out. You might notice that when you set intentions during the new moon or work with your emotional cycles, you achieve better results in pursuing your goals. This harmony requires some conscious effort but feels rewarding when you engage with it."
                ),
                "square" to mapOf(
                    "interpretation" to "Internal conflict between conscious will and emotional needs creates dynamic tension. This aspect demands integration of opposing inner forces and can lead to powerful self-awareness through resolving internal contradictions.",
                    "scenario" to "Example: You might want to project confidence in a job interview (Sun), but your nervousness shows through your body language (Moon). Or you rationally know a relationship isn't right, but you can't let go emotionally. These contradictions force you to develop deep self-awareness, and once integrated, this tension becomes your greatest strength in understanding human complexity."
                ),
                "trine" to mapOf(
                    "interpretation" to "Conscious will and unconscious instincts flow together effortlessly. This creates natural self-confidence and emotional stability, though it may lack the motivation for deep personal growth.",
                    "scenario" to "Example: You wake up feeling emotionally centered and this naturally translates into confident action throughout the day. When you want something, you don't fight internal resistance - your emotions support your goals automatically. The challenge is that this ease can make you complacent, as you don't experience the productive struggle that drives others to grow and change."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Conscious will and unconscious needs pull in opposite directions. This creates awareness of internal contradictions and the need to balance rational thinking with emotional wisdom.",
                    "scenario" to "Example: You might pursue a prestigious career path (Sun) while secretly longing for the comfort and security of family life (Moon). Or you project independence and strength publicly, but need significant emotional support privately. The key is learning that these aren't contradictions to resolve, but polarities to balance - honoring both your public identity and your private emotional needs."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Conscious will and emotional needs operate at awkward angles requiring constant adjustment. This creates a need to continuously adapt self-expression to changing emotional circumstances.",
                    "scenario" to "Example: You plan a productive work day, but unexpected emotions derail your focus. Or you're in a social setting trying to network professionally, but your emotional state makes you want to retreat. You've learned to constantly check in with yourself and adjust your plans based on your emotional weather, becoming highly adaptable in the process."
                )
            ),
            "mercury" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "The mind and identity fuse, creating strong intellectual confidence and clear self-expression. However, this can lead to mental subjectivity where it's difficult to see beyond one's own perspective.",
                    "scenario" to "Example: You identify strongly with your ideas and intellectual abilities. When writing or speaking, you naturally express your authentic self through your words. The shadow side is that criticism of your ideas can feel like personal attacks, and you might assume others think the way you do, struggling to grasp perspectives that differ fundamentally from your mental framework."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Mental abilities and self-expression support each other through active engagement. This aspect brings clear communication skills and the ability to articulate personal vision when cultivated.",
                    "scenario" to "Example: When you consciously work on communication - through writing, public speaking, or even therapy - you find it easier to understand and express who you are. You might discover your authentic voice through blogging, or clarify your identity by teaching others. The key is actively using mental tools to explore and communicate your sense of self."
                ),
                "square" to mapOf(
                    "interpretation" to "Mental expression and personal identity clash, creating communication challenges. This tension can develop into strong analytical abilities and unique perspectives once the conflicting energies are balanced.",
                    "scenario" to "Example: You might feel misunderstood frequently, as if your words don't capture your true essence. Or you struggle between being perceived as intelligent versus being authentic. Perhaps you overthink social interactions, analyzing them to death rather than being spontaneous. Once you work through this, you develop a unique ability to articulate complex truths that others miss."
                ),
                "trine" to mapOf(
                    "interpretation" to "Mind and identity work in perfect harmony, creating natural communication abilities. This aspect brings intellectual confidence and clear self-expression without internal mental conflicts.",
                    "scenario" to "Example: Speaking and writing come naturally to you as authentic self-expression. In conversations, the right words flow effortlessly to convey exactly who you are. You're likely articulate from a young age, comfortable in interviews and presentations. The ease is so natural you might not recognize it as a gift, taking for granted what others struggle to achieve."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Identity and mental expression operate at cross-purposes. This aspect creates objectivity about oneself and the ability to see multiple perspectives once the opposition is integrated.",
                    "scenario" to "Example: You might feel torn between being yourself versus saying what's expected or logical. In relationships, you could project intelligence and rationality but feel like others don't see the real you. Over time, you develop remarkable objectivity about yourself, able to think about your own identity from outside perspectives, becoming an excellent self-editor or therapist."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Identity and thinking patterns require ongoing adjustment and adaptation. This creates the need to continuously modify how feelings are expressed and understood mentally.",
                    "scenario" to "Example: You constantly adjust how you communicate based on who you're with, tweaking your self-expression to fit the mental wavelength of different people. In one context you're the analytical thinker, in another the creative soul. This chameleon-like quality makes you versatile but can sometimes feel like you lack a consistent voice or identity."
                )
            ),
            "venus" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "Personal magnetism and creative self-expression flow naturally, bringing charm and artistic abilities. This aspect can create vanity or over-identification with beauty and pleasure-seeking behaviors.",
                    "scenario" to "Example: People are naturally drawn to you, and you express yourself through aesthetics - fashion, art, design, or music feels like an extension of who you are. You might build your identity around being attractive or creative. The shadow emerges when your self-worth becomes too dependent on external validation or physical appearance, or when you avoid challenges that don't feel beautiful or pleasurable."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Personal charm and creative abilities can be developed through conscious effort. This brings social grace and artistic talents that flourish when actively pursued.",
                    "scenario" to "Example: When you invest time in developing your artistic skills or social graces, your true self shines through. You might take a pottery class and discover it connects you to your authentic expression, or consciously work on diplomacy and find it enhances your leadership. The charm is there but needs cultivation to fully integrate with your identity."
                ),
                "square" to mapOf(
                    "interpretation" to "Personal values and self-expression conflict, creating relationship and creative tensions. This aspect challenges one to develop authentic self-worth and genuine artistic expression beyond superficial appearances.",
                    "scenario" to "Example: You might struggle between wanting to be seen as serious/competent versus being liked and attractive. Perhaps you downplay your intelligence to be more socially acceptable, or hide your artistic side in professional settings. Creative blocks might stem from trying to make art that's 'you' versus art that's 'beautiful'. Working through this leads to authentic creative expression that doesn't compromise who you are."
                ),
                "trine" to mapOf(
                    "interpretation" to "Personal magnetism and creative expression flow together naturally. This creates charm, artistic ability, and ease in relationships, though it may lead to taking these gifts for granted.",
                    "scenario" to "Example: You effortlessly create beauty and attract people without trying. Your natural style expresses your authentic self, and creative pursuits feel like breathing. Social situations are easy for you. The challenge is that you might coast on these natural gifts without developing deeper skills, or fail to appreciate how much effort others need to achieve what comes naturally to you."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Personal values and self-expression exist in tension with others' expectations. This creates awareness of relationship dynamics and the need to balance personal desires with social harmony.",
                    "scenario" to "Example: You feel pulled between being authentically yourself versus being what others find beautiful or acceptable. In relationships, you might lose yourself in pleasing partners, or rebel and become deliberately undiplomatic. Learning to balance these poles means you can be charming without being fake, authentic without being abrasive, expressing your true values while maintaining harmonious relationships."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Personal values and self-expression require constant adjustment to aesthetic values and relationship harmony. This develops flexibility in emotional expression and adaptability in love relationships.",
                    "scenario" to "Example: Your authentic self-expression feels slightly out of sync with current aesthetics or social expectations. You might dress in a way that feels 'you' but seems odd to others, or your natural personality doesn't quite match what's considered charming in your environment. You constantly fine-tune how you present yourself, becoming highly adaptable in the process, skilled at making small adjustments to fit different social contexts without losing yourself entirely."
                )
            ),
            "mars" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "Willpower and action unite to create dynamic leadership and strong initiative. This combination can manifest as aggression or impatience when the energies aren't channeled constructively.",
                    "scenario" to "Example: You're a natural go-getter who acts decisively on what you want. When you set a goal, you immediately take action without overthinking. This makes you an excellent athlete, entrepreneur, or leader. The shadow appears when you burn out others with your pace, become impatient with people who need time to process, or when assertiveness crosses into aggression. Channeling this energy into physical activity or competitive pursuits helps balance it."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Willpower and action support each other when properly directed. This creates leadership potential and the ability to assert oneself constructively through focused effort.",
                    "scenario" to "Example: When you actively engage your courage - signing up for martial arts, taking on leadership roles, or standing up for yourself - you discover your authentic power. You might find that physical challenges help you understand who you are, or that assertiveness training unlocks your true confidence. The courage is available when you reach for it, creating a positive feedback loop between action and identity."
                ),
                "square" to mapOf(
                    "interpretation" to "Will and action create friction, leading to impatience and potential conflict. This dynamic tension can be channeled into extraordinary achievement and leadership once the competitive energies are properly directed.",
                    "scenario" to "Example: You might feel angry or frustrated frequently, as if your actions and your sense of self are at odds. Perhaps you're naturally competitive but were raised to be collaborative, or you want to be seen as peaceful but keep getting into conflicts. Your anger might scare you. Once you channel this through competitive sports, activism, or entrepreneurship, this becomes your superpower - the internal friction drives extraordinary achievement."
                ),
                "trine" to mapOf(
                    "interpretation" to "Will and action unite smoothly, creating natural leadership and initiative. This aspect brings courage and the ability to assert oneself without aggression or internal conflict.",
                    "scenario" to "Example: Courage comes naturally to you. When you decide who you are, you act on it immediately without internal resistance. You're comfortable with competition and don't fear conflict when necessary. Physical activity feels like an authentic expression of self. The ease is so natural you might not realize others struggle with assertiveness or experience paralyzing fear when taking action."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Will and action exist in polarized tension, creating internal or external conflicts. This aspect develops diplomatic skills and the ability to balance assertion with cooperation.",
                    "scenario" to "Example: You're torn between being a warrior and being yourself, or between your identity and your anger. You might attract aggressive partners or competitors who force you to define yourself through conflict. Over time, you master the art of standing your ground while maintaining your authentic self, becoming skilled at asserting yourself diplomatically, fighting when necessary but never losing sight of who you are in the heat of battle."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Will and action require continuous recalibration and strategic adjustment. This develops tactical thinking and the ability to modify approach based on changing circumstances.",
                    "scenario" to "Example: Your authentic self and your drive to act don't quite align naturally. You constantly adjust your approach - being aggressive when you want to be gentle, passive when you want to fight, or taking action in areas that don't really express who you are. This creates excellent tactical thinking as you learn to navigate the gap between who you are and what needs to be done, becoming strategic about when and how to assert yourself."
                )
            ),
            "jupiter" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "Confidence and expansion merge to create natural optimism and leadership abilities. This aspect can lead to overconfidence, exaggeration, or taking on more than one can handle.",
                    "scenario" to "Example: You radiate confidence and inspire others naturally. Opportunities seem to find you, and you believe in your ability to succeed. You might pursue higher education, travel extensively, or become a teacher or entrepreneur. The shadow emerges when you overcommit, promise more than you can deliver, or your natural confidence tips into arrogance. Learning to distinguish between healthy optimism and overreach is your ongoing work."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Confidence and expansion work together when opportunities are actively pursued. This brings optimism and growth potential that manifest through taking appropriate risks.",
                    "scenario" to "Example: When you actively pursue growth opportunities - taking that course, traveling abroad, or betting on yourself - you discover your authentic confidence. You might find your true self through philosophical study or by teaching others. The more you expand your horizons, the more you connect with who you really are. Success comes when you reach beyond your comfort zone."
                ),
                "square" to mapOf(
                    "interpretation" to "Confidence and expansion create overextension and unrealistic expectations. This challenging aspect teaches proper judgment and realistic goal-setting through experiencing the consequences of overreach.",
                    "scenario" to "Example: You might alternate between grandiose confidence and deflating reality checks. Perhaps you start ambitious projects that collapse, overestimate your abilities, or struggle with moderation - too much faith, too much spending, too much everything. These failures teach you wisdom. Eventually you learn to channel your vision into realistic goals, becoming someone who thinks big but executes practically."
                ),
                "trine" to mapOf(
                    "interpretation" to "Confidence and expansion flow together, creating natural optimism and good fortune. This brings success and growth opportunities, though it may create overconfidence or lack of appreciation for blessings.",
                    "scenario" to "Example: You're naturally lucky and optimistic. Things tend to work out for you, and you don't stress much because you trust they will. Higher education, travel, or philosophical pursuits feel like authentic self-expression. The challenge is that this ease can make you complacent or fail to appreciate your privileges, or you might not develop the resilience that comes from facing real limitations."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Personal confidence conflicts with excessive expansion or moral certainty. This creates awareness of the need to balance optimism with realism and personal beliefs with others' perspectives.",
                    "scenario" to "Example: You're pulled between your personal identity and your beliefs or desire for growth. Perhaps you identify as practical but crave adventure, or your authentic self conflicts with religious or philosophical expectations. You might project your beliefs onto others or attract preachy partners. Integration means honoring both your grounded identity and your need for meaning, becoming someone who can be both realistic and visionary."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Personal confidence needs ongoing adjustment to avoid overextension or unrealistic expectations. This creates the ability to adapt beliefs and goals based on practical experience.",
                    "scenario" to "Example: Your sense of self and your optimistic vision don't quite match, requiring constant recalibration. You might set big goals that don't align with who you really are, or your authentic self feels too small for your aspirations. You're constantly adjusting - tempering enthusiasm here, boosting confidence there - learning to align your growth with your genuine identity rather than chasing expansion for its own sake."
                )
            ),
            "saturn" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "Identity formation occurs through discipline, responsibility, and facing limitations. This creates serious, methodical personalities but can manifest as pessimism or fear of self-expression.",
                    "scenario" to "Example: You came into yourself through hardship - perhaps a strict upbringing, early responsibilities, or repeated rejection. You take yourself seriously, maybe too seriously. Your authentic self is the responsible one, the builder, the elder. You excel in structured environments and build lasting achievements. The shadow is feeling you can't be spontaneous or playful without losing yourself, or that you must earn the right to exist through productivity."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Personal discipline and structure support identity development through consistent effort. This creates the ability to build lasting achievements and develop authentic authority over time.",
                    "scenario" to "Example: When you commit to long-term goals and disciplined practices, you discover who you really are. Building something substantial - a business, a skill, a body of work - connects you to your authentic self. You might find your identity through mastery, taking on responsibility, or persevering through challenges. The structure supports rather than constrains you, revealing your true character through sustained effort."
                ),
                "square" to mapOf(
                    "interpretation" to "Self-expression meets restriction and limitation, creating internal authority conflicts. This aspect builds character through overcoming obstacles and learning to balance freedom with responsibility.",
                    "scenario" to "Example: You feel blocked from being yourself - perhaps by circumstances, authority figures, or your own fear and self-doubt. Your authentic expression might clash with societal expectations or practical limitations. Every step forward feels like pushing through concrete. But this struggle builds incredible character. The obstacles you overcome define you, and eventually you become an authority figure who understands both freedom and responsibility deeply."
                ),
                "trine" to mapOf(
                    "interpretation" to "Personal authority and discipline work together harmoniously. This creates natural leadership abilities and the capacity for sustained achievement through methodical effort.",
                    "scenario" to "Example: You naturally embody mature authority. Being responsible, building structures, and working patiently toward goals feels authentic to you. You're likely taken seriously from a young age, comfortable with delayed gratification. This creates success but can make you seem older than your years, or you might miss out on carefree experiences because discipline comes so naturally you forget to just be."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Self-expression meets external limitations and authority conflicts. This develops maturity through learning to balance personal freedom with social responsibility and commitment.",
                    "scenario" to "Example: You're torn between being yourself and meeting external demands or obligations. Authority figures might restrict your expression, or you attract saturnian partners who limit you. Career demands might conflict with personal identity. Over time, you integrate these poles, becoming someone who can be authentically self-expressed within structures, or who brings personal authenticity to traditional roles."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Self-expression requires constant adjustment to limitations and responsibilities. This develops the ability to find creative ways to express authenticity within restrictive circumstances.",
                    "scenario" to "Example: Your authentic self and your responsibilities never quite align. You might take on duties that don't reflect who you are, or your real self emerges in ways that complicate your obligations. You're constantly negotiating between being true to yourself and meeting external demands, becoming skilled at finding creative ways to be authentic even in limiting circumstances, or expressing yourself through structure rather than against it."
                )
            ),
            "uranus" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "Individual expression seeks freedom and originality, creating innovative and rebellious personalities. This aspect can lead to erratic behavior or difficulty with consistent self-expression.",
                    "scenario" to "Example: You're a natural rebel, innovator, or eccentric. Being different is core to your identity - you can't help but stand out or go against the grain. You might invent things, pioneer new fields, or simply refuse to conform. The shadow emerges when you're contrary just to be contrary, when instability becomes your identity, or when you can't commit to anything because it feels too conventional. Channeling this into actual innovation rather than mere rebellion is key."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Individual expression and innovation support each other through conscious experimentation. This brings originality and progressive thinking that can be channeled into creative breakthroughs.",
                    "scenario" to "Example: When you experiment with new technologies, alternative lifestyles, or progressive ideas, you discover authentic aspects of yourself. You might find your identity through tech innovation, social reform, or simply by giving yourself permission to be weird. The originality is there when you reach for it, and embracing experimentation helps you understand who you really are beneath social conditioning."
                ),
                "square" to mapOf(
                    "interpretation" to "Individual expression conflicts with need for freedom and change. This creates unpredictable behavior and identity crises that ultimately lead to authentic self-discovery and innovation.",
                    "scenario" to "Example: You experience sudden identity shifts or rebellious periods that disrupt your life. Perhaps you radically change careers, leave stable situations impulsively, or your authentic self keeps erupting in ways that shock others. These crises are actually breakthroughs - each disruption strips away false identities until you discover your true, unconventional self. Eventually you learn to channel this revolutionary energy constructively."
                ),
                "trine" to mapOf(
                    "interpretation" to "Individual expression and innovation flow together naturally. This brings originality and progressive thinking without the disruption often associated with Uranian energy.",
                    "scenario" to "Example: You're naturally original without being deliberately contrary. Innovation and authenticity are the same thing for you. You easily adopt new technologies, adapt to change, and stay true to yourself simultaneously. The ease might mean you don't appreciate how hard conformity is for others, or you might not push boundaries as much as you could because your originality never required a fight."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Individual expression conflicts with need for complete freedom or rebellion. This creates awareness of the tension between personal authenticity and social acceptance or stability.",
                    "scenario" to "Example: You're torn between being yourself and being free, or between your identity and your need to break all rules. You might attract unpredictable partners who disrupt your sense of self, or swing between conformity and rebellion. Integration means learning that true authenticity includes freedom, that you can be consistently yourself while remaining open to change, honoring both stability and revolution."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Individual expression needs ongoing adaptation to changing need for freedom or innovation. This creates flexibility in self-expression and the ability to reinvent oneself as circumstances require.",
                    "scenario" to "Example: Your sense of self keeps getting disrupted by sudden insights or changes. Just when you think you know who you are, a breakthrough or life change requires reinvention. You're constantly adjusting your identity to accommodate new revelations or technological/social changes. This makes you highly adaptable and capable of self-reinvention, though it can feel destabilizing or like you never quite land on a solid identity."
                )
            ),
            "neptune" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "The ego seeks transcendence through imagination, spirituality, or creative expression. This can create confusion about identity or tendency toward escapism and unrealistic self-perception.",
                    "scenario" to "Example: Your identity is fluid, spiritual, or artistic. You might be a natural empath, artist, or mystic. Boundaries between self and other feel permeable. You express yourself through music, film, spirituality, or service. The shadow emerges as identity confusion - who am I when I'm everything? Escapism through substances, fantasy, or victim narratives can become your false self. Learning to channel this dissolution into art or spiritual practice rather than losing yourself entirely is crucial."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Ego and intuition work together when spiritual or creative practices are cultivated. This enhances imagination and compassion that can be developed through artistic or service-oriented pursuits.",
                    "scenario" to "Example: When you engage spiritual practices, create art, or serve others, you connect with your authentic self. Meditation, photography, music, or volunteering helps you understand who you really are. Your identity clarifies through transcendent experiences. The compassion and imagination are available when you actively cultivate them, revealing your true nature through dissolving ego boundaries in healthy ways."
                ),
                "square" to mapOf(
                    "interpretation" to "Ego clarity conflicts with spiritual dissolution and confusion. This challenging aspect can create identity issues but ultimately develops discernment between illusion and higher truth.",
                    "scenario" to "Example: You struggle with who you really are versus who you imagine yourself to be. Self-deception, victim narratives, or savior complexes might obscure your authentic self. Or your spiritual beliefs clash with your ego needs. Through repeated disillusionment, you learn to distinguish between true spirituality and escapism, between genuine identity and fantasy, developing profound discernment about truth versus illusion in yourself and others."
                ),
                "trine" to mapOf(
                    "interpretation" to "Ego and intuition work in harmony, creating natural spiritual or artistic gifts. This aspect enhances imagination and compassion without the confusion typically associated with Neptune.",
                    "scenario" to "Example: You naturally embody compassion and creativity. Being spiritual or artistic is simply who you are, with no identity confusion. You might be naturally psychic, a gifted artist, or have clear access to imagination and transcendence. The ease can mean you don't appreciate how hard it is for others to access these realms, or you might not push your gifts as far as you could because they come so naturally."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Clear ego identity conflicts with dissolution and spiritual surrender. This aspect develops discernment between healthy spirituality and escapism while integrating ego and transcendence.",
                    "scenario" to "Example: You're pulled between having a strong, clear identity and dissolving into something larger. Perhaps you identify as rational but crave spiritual merger, or you lose yourself in relationships and spiritual practices. You might attract nebulous partners or become the savior/victim. Integration means learning that you can have a solid sense of self while remaining open to transcendence, being both grounded in ego and capable of surrendering it."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Ego clarity requires constant adjustment to spiritual or imaginative influences. This develops the ability to adapt personal identity to serve higher purposes or creative inspiration.",
                    "scenario" to "Example: Your solid identity keeps getting dissolved by spiritual experiences, artistic inspiration, or compassionate urges. Just when you think you know who you are, a mystical experience or creative vision requires you to transcend your ego. You're constantly adjusting between being someone and being no one, between ego and transcendence. This creates flexibility in identity and the ability to serve something larger while maintaining enough self to function in the world."
                )
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf(
                    "interpretation" to "Personal will merges with transformative power, creating intense, magnetic personalities. This aspect can manifest as controlling behavior or compulsive need to transform oneself and others.",
                    "scenario" to "Example: You're magnetically intense, embodying power and transformation. Your identity is bound up with depth, crisis, and rebirth. You might be drawn to psychology, shamanism, or positions of power. People sense your intensity immediately. The shadow emerges as control issues - needing to dominate or transform others, fear of being controlled, or compulsive destruction and recreation of your identity. Learning to channel this into empowering others rather than controlling them is essential."
                ),
                "sextile" to mapOf(
                    "interpretation" to "Personal will and transformative power support each other through conscious inner work. This creates the ability to reinvent oneself and influence others positively when the energy is actively developed.",
                    "scenario" to "Example: When you do deep psychological work, face your shadow, or engage transformation consciously, you discover your authentic power. Therapy, depth psychology, or crisis situations reveal who you really are. You might find your identity through surviving something, or through helping others transform. The power is accessible when you're willing to go deep, and using it consciously helps you understand your true nature."
                ),
                "square" to mapOf(
                    "interpretation" to "Personal will clashes with transformative power, creating intense internal struggles. This aspect generates tremendous personal power through learning to transform rather than control oneself and others.",
                    "scenario" to "Example: You experience intense power struggles, control issues, or feel controlled by forces beyond you. Your identity might be destroyed and reborn through crises - betrayals, losses, or near-death experiences. These intense challenges force profound transformation. The control issues that plague you eventually become your teaching - you learn authentic power through losing and regaining it, becoming someone who understands both power and powerlessness deeply."
                ),
                "trine" to mapOf(
                    "interpretation" to "Personal will and transformative power flow together smoothly. This creates natural magnetism and the ability to influence others positively without manipulation or power struggles.",
                    "scenario" to "Example: You naturally embody intensity and power without becoming destructive. Transformation and authenticity are the same for you. You might effortlessly influence others, survive crises that would destroy others, or access depth psychology naturally. The ease can mean you don't appreciate how scary power is for others, or you might not push into the deepest shadows because your surface power is sufficient."
                ),
                "opposition" to mapOf(
                    "interpretation" to "Personal will faces intense transformative pressure from others or circumstances. This creates awareness of power dynamics and the need to balance personal control with surrender to deeper forces.",
                    "scenario" to "Example: You're torn between your personal will and transformative forces outside you. You might attract controlling partners, face intense crises externally, or feel your identity being dismantled by circumstances. Power struggles dominate relationships. Integration means learning that true power comes from surrendering control, that you can be authentically yourself while undergoing profound transformation, balancing personal will with accepting powerful external forces."
                ),
                "quincunx" to mapOf(
                    "interpretation" to "Personal will needs ongoing adjustment to transformative pressures and power dynamics. This creates the ability to adapt and evolve personal power in response to changing circumstances.",
                    "scenario" to "Example: Your sense of self and your experience of power never quite align. You might feel powerless when you want to be powerful, or your authentic self doesn't match your control needs. Constant adjustment is required as crises reshape you or power dynamics shift. This creates flexibility in how you embody power, and the ability to reinvent yourself through transformation rather than resisting it, though it can feel like you're always negotiating with forces that want to change you."
                )
            )
        ),
        "moon" to mapOf(
            "mercury" to mapOf(
                "conjunction" to mapOf("interpretation" to "Emotions and thoughts merge, creating intuitive thinking and empathetic communication. This aspect can lead to emotional thinking where feelings cloud rational judgment."),
                "sextile" to mapOf("interpretation" to "Emotions and thoughts support each other when consciously developed. This creates the ability to communicate feelings clearly and think with emotional intelligence."),
                "square" to mapOf("interpretation" to "Emotions and rational thinking create internal conflict and communication challenges. This aspect develops emotional intelligence through learning to balance feelings with logical analysis."),
                "trine" to mapOf("interpretation" to "Emotions and thoughts flow together harmoniously, creating natural empathy and intuitive communication. This aspect brings emotional intelligence and the ability to articulate feelings clearly."),
                "opposition" to mapOf("interpretation" to "Emotions and rational thinking exist in polarized tension. This creates objectivity about feelings and the ability to balance emotional expression with logical analysis."),
                "quincunx" to mapOf("interpretation" to "Emotions and thinking require ongoing adjustment and adaptation. This creates the need to continuously modify how feelings are expressed and understood mentally.")
            ),
            "venus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Emotional needs and aesthetic values unite, creating natural charm and artistic sensitivity. This combination can manifest as emotional dependency on beauty, comfort, or others' approval."),
                "sextile" to mapOf("interpretation" to "Emotional needs and aesthetic appreciation work together harmoniously. This brings natural grace, artistic ability, and the capacity for loving relationships when cultivated."),
                "square" to mapOf("interpretation" to "Emotional needs conflict with social values and relationship expectations. This creates tension between personal feelings and the desire for harmony that teaches authentic emotional expression."),
                "trine" to mapOf("interpretation" to "Emotional needs and aesthetic values work in perfect harmony. This creates natural charm, artistic sensitivity, and the ability to create beauty and comfort effortlessly."),
                "opposition" to mapOf("interpretation" to "Personal emotional needs conflict with social harmony and others' values. This develops awareness of relationship dynamics and the need to balance personal feelings with social expectations."),
                "quincunx" to mapOf("interpretation" to "Emotional needs require constant adjustment to aesthetic values and relationship harmony. This develops flexibility in emotional expression and adaptability in love relationships.")
            ),
            "mars" to mapOf(
                "conjunction" to mapOf("interpretation" to "Instincts and action fuse, creating quick emotional responses and protective instincts. This aspect can lead to mood swings, emotional outbursts, or impulsive reactions to perceived threats."),
                "sextile" to mapOf("interpretation" to "Instincts and action support each other through conscious effort. This creates protective abilities and emotional courage that can be developed through active engagement."),
                "square" to mapOf("interpretation" to "Instincts and aggressive impulses create emotional volatility and reactive patterns. This challenging aspect develops emotional courage and the ability to channel protective instincts constructively."),
                "trine" to mapOf("interpretation" to "Instincts and action flow together smoothly, creating emotional courage and protective abilities. This aspect brings natural ability to act on feelings and defend emotional boundaries."),
                "opposition" to mapOf("interpretation" to "Emotional instincts oppose aggressive or assertive impulses. This creates tension between receptivity and action that develops diplomatic skills and emotional strategy."),
                "quincunx" to mapOf("interpretation" to "Emotional instincts need ongoing adjustment to action and assertiveness. This creates the ability to modify emotional responses based on situational demands for action.")
            ),
            "jupiter" to mapOf(
                "conjunction" to mapOf("interpretation" to "Emotional expression expands naturally, creating generous and optimistic feelings. This can manifest as emotional excess, overeating, or unrealistic emotional expectations."),
                "sextile" to mapOf("interpretation" to "Emotional expansion and optimism support each other when opportunities are embraced. This brings emotional generosity and faith that grow through positive experiences."),
                "square" to mapOf("interpretation" to "Emotional expression conflicts with excessive optimism or moral expectations. This teaches emotional moderation and the ability to balance feelings with realistic perspectives."),
                "trine" to mapOf("interpretation" to "Emotional expression and expansion work together naturally. This creates emotional generosity, optimism, and the ability to find meaning in feelings and experiences."),
                "opposition" to mapOf("interpretation" to "Emotional expression conflicts with excessive optimism or philosophical beliefs. This develops the ability to balance feelings with broader perspectives and realistic expectations."),
                "quincunx" to mapOf("interpretation" to "Emotional expression requires adjustment to expansion and optimistic expectations. This develops the ability to adapt feelings to changing philosophical or cultural perspectives.")
            ),
            "saturn" to mapOf(
                "conjunction" to mapOf("interpretation" to "Emotional security seeks structure and control, creating serious and responsible feelings. This aspect can manifest as emotional restriction, depression, or fear of vulnerability."),
                "sextile" to mapOf("interpretation" to "Emotional security and structure work together through disciplined effort. This creates emotional stability and the ability to build lasting foundations for feelings."),
                "square" to mapOf("interpretation" to "Emotional needs clash with restrictions and fears, creating depression or emotional blocks. This aspect builds emotional resilience through learning to process difficult feelings without suppression."),
                "trine" to mapOf("interpretation" to "Emotional security and structure support each other effortlessly. This brings emotional stability, patience, and the ability to build lasting emotional foundations."),
                "opposition" to mapOf("interpretation" to "Emotional needs face restrictions, limitations, or authoritarian pressure. This creates awareness of the balance between emotional expression and social responsibility or maturity."),
                "quincunx" to mapOf("interpretation" to "Emotional needs require ongoing adaptation to limitations and responsibilities. This creates flexibility in emotional expression within restrictive or demanding circumstances.")
            ),
            "uranus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Emotional needs seek freedom and excitement, creating unpredictable moods and innovative intuition. This can lead to emotional instability or difficulty forming consistent emotional attachments."),
                "sextile" to mapOf("interpretation" to "Emotional innovation and intuitive insights support each other when explored. This brings emotional originality and psychic abilities that can be developed through experimentation."),
                "square" to mapOf("interpretation" to "Emotional security conflicts with need for freedom and change. This creates emotional instability that ultimately develops emotional independence and innovative intuitive abilities."),
                "trine" to mapOf("interpretation" to "Emotional innovation and intuitive insights flow together naturally. This creates original emotional expression and natural psychic abilities without disrupting emotional security."),
                "opposition" to mapOf("interpretation" to "Emotional security conflicts with need for freedom and revolutionary change. This develops awareness of the tension between emotional stability and personal independence."),
                "quincunx" to mapOf("interpretation" to "Emotional security needs constant adjustment to changing need for freedom. This develops emotional adaptability and the ability to modify attachment patterns as circumstances change.")
            ),
            "neptune" to mapOf(
                "conjunction" to mapOf("interpretation" to "Emotions seek transcendence through imagination or spirituality, creating psychic sensitivity. This aspect can create emotional confusion, escapism, or boundary issues with others."),
                "sextile" to mapOf("interpretation" to "Emotions and spiritual sensitivity enhance each other through conscious development. This creates compassion and imagination that can be channeled into healing or artistic pursuits."),
                "square" to mapOf("interpretation" to "Emotional clarity conflicts with confusion, illusion, or escapist tendencies. This challenging aspect develops emotional discernment and the ability to distinguish between intuition and wishful thinking."),
                "trine" to mapOf("interpretation" to "Emotions and spiritual sensitivity enhance each other harmoniously. This brings natural compassion, imagination, and psychic abilities that feel comfortable and accessible."),
                "opposition" to mapOf("interpretation" to "Emotional clarity faces dissolution, confusion, or spiritual surrender. This creates awareness of boundaries between self and others while developing spiritual sensitivity."),
                "quincunx" to mapOf("interpretation" to "Emotional clarity requires ongoing adjustment to spiritual or imaginative influences. This creates the ability to adapt emotional expression to serve higher purposes or creative inspiration.")
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Emotional depths merge with transformative power, creating intense and magnetic emotional expression. This can manifest as emotional manipulation, obsessive feelings, or compulsive emotional patterns."),
                "sextile" to mapOf("interpretation" to "Emotional depths and transformative power work together through inner exploration. This brings psychological insight and healing abilities that develop through conscious emotional work."),
                "square" to mapOf("interpretation" to "Emotional expression conflicts with deep psychological pressures and power struggles. This intense aspect transforms emotional patterns through facing the shadow side of feelings."),
                "trine" to mapOf("interpretation" to "Emotional depths and transformative power work together smoothly. This creates natural psychological insight and the ability to process deep emotions without being overwhelmed."),
                "opposition" to mapOf("interpretation" to "Emotional expression faces intense transformative pressure and power dynamics. This develops awareness of emotional manipulation and the need to balance emotional expression with psychological depth."),
                "quincunx" to mapOf("interpretation" to "Emotional patterns need continuous adjustment to transformative pressures. This develops the ability to adapt emotional responses to deep psychological changes and power dynamics.")
            )
        ),
        "mercury" to mapOf(
            "venus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Mind and aesthetic values merge, creating harmonious and attractive communication. This aspect can lead to intellectual vanity or thinking that prioritizes beauty over truth."),
                "sextile" to mapOf("interpretation" to "Mental abilities and aesthetic appreciation support each other through conscious effort. This creates the ability to think beautifully and communicate with charm when actively developed."),
                "square" to mapOf("interpretation" to "Mental analysis conflicts with aesthetic values and social harmony. This aspect develops critical thinking skills through learning to balance intellectual honesty with diplomatic communication."),
                "trine" to mapOf("interpretation" to "Thinking and aesthetic appreciation flow together harmoniously. This creates natural ability to think beautifully and communicate with grace and charm."),
                "opposition" to mapOf("interpretation" to "Analytical thinking faces aesthetic values and social expectations. This creates objectivity about personal values and the ability to balance intellectual honesty with social harmony."),
                "quincunx" to mapOf("interpretation" to "Thinking patterns require ongoing adjustment to aesthetic values and social harmony. This develops flexible communication and the ability to adapt mental expression to different social situations.")
            ),
            "mars" to mapOf(
                "conjunction" to mapOf("interpretation" to "Thinking and action unite, creating sharp, direct communication and quick mental responses. This combination can manifest as argumentative thinking or mental aggression."),
                "sextile" to mapOf("interpretation" to "Thinking and decisive action work together when properly directed. This brings mental courage and the ability to think strategically under pressure."),
                "square" to mapOf("interpretation" to "Thinking clashes with impulsive action, creating mental conflicts and argumentative tendencies. This develops strategic thinking through learning to balance mental analysis with decisive action."),
                "trine" to mapOf("interpretation" to "Mental processes and decisive action work together effortlessly. This brings quick thinking, mental courage, and the ability to communicate with confidence and directness."),
                "opposition" to mapOf("interpretation" to "Mental analysis conflicts with impulsive action and aggressive communication. This develops diplomatic thinking and the ability to balance mental consideration with decisive action."),
                "quincunx" to mapOf("interpretation" to "Mental processes need constant adjustment to action-oriented demands. This creates tactical thinking and the ability to modify mental approach based on situational requirements for quick action.")
            ),
            "jupiter" to mapOf(
                "conjunction" to mapOf("interpretation" to "Mind and expansion fuse, creating broad thinking and philosophical communication. This aspect can lead to mental overconfidence or tendency toward exaggeration in thinking."),
                "sextile" to mapOf("interpretation" to "Mental expansion and optimistic thinking support each other when opportunities are pursued. This creates philosophical thinking and the ability to see big-picture connections."),
                "square" to mapOf("interpretation" to "Detailed thinking conflicts with broad generalizations and optimistic assumptions. This teaches intellectual humility through learning to balance specific facts with philosophical perspectives."),
                "trine" to mapOf("interpretation" to "Detailed thinking and broad perspectives complement each other naturally. This creates philosophical intelligence and the ability to see both specific facts and universal principles."),
                "opposition" to mapOf("interpretation" to "Detailed thinking faces broad generalizations and philosophical beliefs. This creates intellectual objectivity and the ability to balance specific analysis with universal perspectives."),
                "quincunx" to mapOf("interpretation" to "Detailed thinking requires ongoing adaptation to expansive or philosophical perspectives. This develops the ability to adjust mental focus between specific facts and broad generalizations as needed.")
            ),
            "saturn" to mapOf(
                "conjunction" to mapOf("interpretation" to "Thinking becomes structured and disciplined, creating methodical mental processes. This can manifest as mental rigidity or pessimistic thinking patterns."),
                "sextile" to mapOf("interpretation" to "Disciplined thinking and mental structure work together through consistent effort. This builds practical intelligence and the ability to think methodically about complex problems."),
                "square" to mapOf("interpretation" to "Mental flexibility conflicts with rigid thinking and fear of mental mistakes. This develops intellectual discipline through overcoming mental blocks and self-criticism."),
                "trine" to mapOf("interpretation" to "Mental discipline and structured thinking support each other smoothly. This brings practical intelligence, methodical thinking, and the ability to concentrate for extended periods."),
                "opposition" to mapOf("interpretation" to "Mental flexibility faces rigid thinking and authoritarian mental structures. This develops intellectual independence through learning to balance open thinking with disciplined analysis."),
                "quincunx" to mapOf("interpretation" to "Mental flexibility needs continuous adjustment to structural limitations and responsibilities. This creates practical adaptability and the ability to think creatively within restrictive circumstances.")
            ),
            "uranus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Mind and innovation merge, creating original thinking and breakthrough insights. This aspect can lead to scattered thinking or difficulty with mental consistency."),
                "sextile" to mapOf("interpretation" to "Original thinking and innovative insights support each other when actively explored. This brings breakthrough thinking and the ability to solve problems creatively."),
                "square" to mapOf("interpretation" to "Logical thinking conflicts with innovative insights and mental rebellion. This creates intellectual breakthroughs through learning to integrate conventional and revolutionary thinking."),
                "trine" to mapOf("interpretation" to "Logical thinking and innovative insights enhance each other naturally. This creates original thinking abilities and natural capacity for breakthrough insights without mental instability."),
                "opposition" to mapOf("interpretation" to "Conventional thinking faces innovative insights and mental rebellion. This creates intellectual versatility and the ability to balance traditional and revolutionary thinking approaches."),
                "quincunx" to mapOf("interpretation" to "Conventional thinking requires ongoing adjustment to innovative insights and changing perspectives. This develops mental agility and the ability to adapt thinking patterns to new information.")
            ),
            "neptune" to mapOf(
                "conjunction" to mapOf("interpretation" to "Thinking blends with imagination, creating intuitive and inspired mental processes. This can manifest as confused thinking or difficulty distinguishing facts from fantasy."),
                "sextile" to mapOf("interpretation" to "Rational thinking and intuitive insights enhance each other through conscious development. This creates inspired thinking and the ability to communicate spiritual or artistic concepts."),
                "square" to mapOf("interpretation" to "Clear thinking conflicts with imagination, confusion, or deceptive information. This develops mental discernment through learning to distinguish between facts and illusions."),
                "trine" to mapOf("interpretation" to "Rational thinking and intuitive insights work together harmoniously. This brings inspired thinking, psychic abilities, and natural capacity to understand abstract or spiritual concepts."),
                "opposition" to mapOf("interpretation" to "Clear analytical thinking faces confusion, imagination, or deceptive information. This develops mental discernment and the ability to balance rational analysis with intuitive understanding."),
                "quincunx" to mapOf("interpretation" to "Clear thinking needs constant adjustment to imaginative or spiritual influences. This creates the ability to adapt rational analysis to serve intuitive insights and creative inspiration.")
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Mind merges with deep psychological insight, creating penetrating and transformative thinking. This aspect can lead to obsessive thinking or mental manipulation of others."),
                "sextile" to mapOf("interpretation" to "Analytical thinking and psychological depth work together through conscious exploration. This brings investigative abilities and the capacity for transformative insights."),
                "square" to mapOf("interpretation" to "Surface thinking conflicts with deep psychological insights and mental intensity. This transforms thinking patterns through confronting uncomfortable truths and mental obsessions."),
                "trine" to mapOf("interpretation" to "Analytical thinking and psychological depth complement each other effortlessly. This creates natural investigative abilities and capacity for profound insights without mental obsession."),
                "opposition" to mapOf("interpretation" to "Surface thinking faces deep psychological insights and mental transformation. This creates awareness of hidden mental patterns and the need to balance light conversation with profound communication."),
                "quincunx" to mapOf("interpretation" to "Surface thinking requires ongoing adjustment to deep psychological insights. This develops the ability to modify communication depth based on others' capacity for psychological truth.")
            )
        ),
        "venus" to mapOf(
            "mars" to mapOf(
                "conjunction" to mapOf("interpretation" to "Love and desire merge, creating passionate and attractive energy. This aspect can manifest as sexual compulsiveness or difficulty separating love from physical attraction."),
                "sextile" to mapOf("interpretation" to "Love and desire support each other when consciously balanced. This creates the ability to integrate romantic feelings with healthy sexuality through active relationship work."),
                "square" to mapOf("interpretation" to "Love and desire create tension between romantic ideals and sexual needs. This aspect develops mature love through learning to integrate tender affection with passionate physical expression."),
                "trine" to mapOf("interpretation" to "Love and desire flow together harmoniously, creating natural romantic and sexual magnetism. This aspect brings ease in balancing tender affection with passionate physical expression."),
                "opposition" to mapOf("interpretation" to "Romantic values face aggressive or sexual demands. This creates awareness of the balance between giving and receiving in love and the need to integrate tender and passionate expressions."),
                "quincunx" to mapOf("interpretation" to "Romantic expression requires ongoing adjustment to sexual or aggressive energies. This develops flexible approaches to love and the ability to adapt affectionate expression to partners' different needs.")
            ),
            "jupiter" to mapOf(
                "conjunction" to mapOf("interpretation" to "Love and expansion unite, creating generous and optimistic affection. This combination can lead to excessive indulgence or unrealistic expectations in relationships."),
                "sextile" to mapOf("interpretation" to "Affection and expansion work together when opportunities for love are pursued. This brings generous love and the ability to find joy in relationships through optimistic engagement."),
                "square" to mapOf("interpretation" to "Romantic values conflict with excessive indulgence or unrealistic expectations. This teaches relationship moderation through experiencing the consequences of over-idealizing love or partners."),
                "trine" to mapOf("interpretation" to "Affection and expansion complement each other naturally. This creates generous, optimistic love and natural ability to find joy and meaning in relationships."),
                "opposition" to mapOf("interpretation" to "Personal romantic values conflict with excessive expectations or moral judgments. This develops relationship wisdom through balancing personal desires with broader perspectives on love and partnership."),
                "quincunx" to mapOf("interpretation" to "Love values need constant adjustment to changing beliefs or excessive expectations. This creates adaptability in relationships and the ability to modify romantic expression based on spiritual growth.")
            ),
            "saturn" to mapOf(
                "conjunction" to mapOf("interpretation" to "Love seeks security and commitment, creating serious and lasting affections. This aspect can manifest as fear of love or tendency to restrict affectionate expression."),
                "sextile" to mapOf("interpretation" to "Love and commitment support each other through dedicated effort. This creates the ability to build lasting relationships and develop mature love through patience and loyalty."),
                "square" to mapOf("interpretation" to "Love needs conflict with fear, restriction, or commitment issues. This builds capacity for lasting love through overcoming emotional blocks and learning to balance freedom with dedication."),
                "trine" to mapOf("interpretation" to "Love and commitment work together effortlessly. This brings natural ability to create lasting relationships and express mature, reliable affection without sacrificing romantic feelings."),
                "opposition" to mapOf("interpretation" to "Love and affection face restrictions, fears, or commitment demands. This creates awareness of the balance between romantic freedom and relationship responsibility or security needs."),
                "quincunx" to mapOf("interpretation" to "Affectionate expression requires ongoing adaptation to limitations and responsibilities. This develops the ability to express love creatively within restrictive circumstances or demanding commitments.")
            ),
            "uranus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Love and freedom merge, creating exciting but unpredictable romantic expression. This can lead to relationship instability or fear of emotional commitment."),
                "sextile" to mapOf("interpretation" to "Romantic expression and freedom enhance each other when consciously balanced. This brings exciting love relationships that maintain independence through mutual respect for individuality."),
                "square" to mapOf("interpretation" to "Romantic stability conflicts with need for excitement and independence. This develops authentic love through learning to balance security with freedom in relationships."),
                "trine" to mapOf("interpretation" to "Romantic expression and freedom enhance each other naturally. This creates exciting relationships that maintain independence and bring innovative approaches to love and creativity."),
                "opposition" to mapOf("interpretation" to "Romantic stability faces need for excitement and independence. This develops awareness of the tension between security and freedom in love relationships."),
                "quincunx" to mapOf("interpretation" to "Romantic stability needs continuous adjustment to changing need for freedom or excitement. This creates flexibility in love relationships and ability to adapt to partners' evolving independence needs.")
            ),
            "neptune" to mapOf(
                "conjunction" to mapOf("interpretation" to "Love seeks transcendence and idealization, creating romantic and spiritual affection. This aspect can manifest as unrealistic romantic expectations or deceptive relationships."),
                "sextile" to mapOf("interpretation" to "Love and spiritual connection work together through conscious development. This creates compassionate love and artistic abilities that can be cultivated through spiritual or creative practices."),
                "square" to mapOf("interpretation" to "Clear romantic values conflict with illusion, idealization, or deception. This teaches discriminating love through learning to distinguish between genuine affection and fantasy or manipulation."),
                "trine" to mapOf("interpretation" to "Love and spiritual connection flow together smoothly. This brings natural compassion, romantic idealism that's grounded in reality, and artistic abilities that express divine love."),
                "opposition" to mapOf("interpretation" to "Clear romantic values face idealization, confusion, or deceptive influences. This creates awareness of the difference between genuine love and fantasy while developing spiritual approaches to relationship."),
                "quincunx" to mapOf("interpretation" to "Clear romantic values require ongoing adjustment to spiritual or imaginative influences. This develops the ability to adapt love expression to serve higher purposes or creative inspiration.")
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Love and transformation unite, creating intense and magnetic attraction. This combination can lead to obsessive relationships or manipulative use of charm and beauty."),
                "sextile" to mapOf("interpretation" to "Affection and transformation support each other through conscious emotional work. This brings the ability to deepen relationships and transform through love when psychological insights are actively pursued."),
                "square" to mapOf("interpretation" to "Surface affection conflicts with deep emotional and sexual intensity. This transforms love relationships through confronting jealousy, possessiveness, and power dynamics in love."),
                "trine" to mapOf("interpretation" to "Affection and transformation work together harmoniously. This creates naturally deep relationships and the ability to transform through love without manipulation or power struggles."),
                "opposition" to mapOf("interpretation" to "Surface affection faces deep transformation and power dynamics. This develops awareness of hidden relationship patterns and the need to balance surface harmony with psychological depth."),
                "quincunx" to mapOf("interpretation" to "Surface affection needs constant adjustment to deep transformation and power dynamics. This creates the ability to modify romantic expression based on psychological insights and changing power balances.")
            )
        ),
        "mars" to mapOf(
            "jupiter" to mapOf(
                "conjunction" to mapOf("interpretation" to "Action and expansion merge, creating enthusiastic and ambitious energy. This aspect can manifest as overconfidence in action or tendency to take on more than can be accomplished."),
                "sextile" to mapOf("interpretation" to "Action and expansion support each other when opportunities are actively pursued. This creates the ability to take confident action toward growth and adventure when courage is consciously applied."),
                "square" to mapOf("interpretation" to "Impulsive action conflicts with expansive judgment, creating overreach and poor timing. This aspect develops strategic wisdom through learning to balance enthusiasm with realistic assessment of capabilities."),
                "trine" to mapOf("interpretation" to "Action and expansion flow together naturally, creating confident and successful endeavors. This aspect brings natural ability to take bold action and achieve ambitious goals with good timing."),
                "opposition" to mapOf("interpretation" to "Personal action faces excessive expansion or moral judgment. This creates awareness of the balance between individual assertion and broader philosophical or cultural perspectives."),
                "quincunx" to mapOf("interpretation" to "Action requires ongoing adjustment to expanding opportunities or changing beliefs. This develops tactical flexibility and the ability to modify approach based on evolving philosophical understanding.")
            ),
            "saturn" to mapOf(
                "conjunction" to mapOf("interpretation" to "Action meets restriction, creating disciplined but potentially frustrated energy. This combination can lead to anger about limitations or overly controlling behavior."),
                "sextile" to mapOf("interpretation" to "Disciplined action and structure work together through consistent effort. This brings the ability to accomplish long-term goals through methodical action and sustained commitment."),
                "square" to mapOf("interpretation" to "Dynamic action conflicts with limitations and fear, creating frustration and blocked energy. This builds authentic power through learning to work within constraints while maintaining assertive energy."),
                "trine" to mapOf("interpretation" to "Dynamic action and discipline complement each other effortlessly. This creates natural ability to accomplish long-term goals through consistent, methodical action without losing enthusiasm."),
                "opposition" to mapOf("interpretation" to "Dynamic energy faces restrictions, limitations, or authoritarian control. This develops awareness of the balance between assertive action and respect for structure, tradition, or authority."),
                "quincunx" to mapOf("interpretation" to "Dynamic energy needs constant adjustment to limitations and responsibilities. This creates the ability to find creative ways to take action within restrictive circumstances.")
            ),
            "uranus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Action and innovation unite, creating explosive and unpredictable energy. This aspect can manifest as reckless behavior or inability to sustain consistent action."),
                "sextile" to mapOf("interpretation" to "Dynamic action and innovation enhance each other when consciously directed. This creates breakthrough abilities and the capacity for original action when experimental approaches are actively explored."),
                "square" to mapOf("interpretation" to "Consistent action conflicts with need for freedom and innovation. This develops authentic rebellion through learning to balance revolutionary energy with sustained constructive action."),
                "trine" to mapOf("interpretation" to "Purposeful action and innovation work together harmoniously. This brings natural ability to take original action and implement breakthrough ideas without disrupting overall stability."),
                "opposition" to mapOf("interpretation" to "Consistent action faces revolutionary change or need for complete freedom. This creates awareness of the tension between sustained effort and innovative breakthrough or independence."),
                "quincunx" to mapOf("interpretation" to "Consistent action requires ongoing adaptation to changing need for freedom or innovation. This develops flexible strategies and the ability to modify action based on new insights.")
            ),
            "neptune" to mapOf(
                "conjunction" to mapOf("interpretation" to "Action becomes inspired but potentially confused, creating spiritual warrior energy. This can lead to misdirected action or fighting for unclear or unrealistic causes."),
                "sextile" to mapOf("interpretation" to "Purposeful action and spiritual inspiration support each other through conscious alignment. This brings the ability to fight for idealistic causes and take inspired action when higher guidance is actively sought."),
                "square" to mapOf("interpretation" to "Clear action conflicts with confusion, idealism, or deceptive influences. This teaches discerning action through learning to distinguish between inspired action and escapist or misguided efforts."),
                "trine" to mapOf("interpretation" to "Clear action and spiritual inspiration enhance each other naturally. This creates ability to take inspired action and fight for idealistic causes with practical effectiveness."),
                "opposition" to mapOf("interpretation" to "Clear action faces confusion, idealism, or spiritual surrender. This develops awareness of the balance between assertive action and compassionate, selfless service."),
                "quincunx" to mapOf("interpretation" to "Clear action needs continuous adjustment to spiritual influences or imaginative inspiration. This creates the ability to adapt assertive energy to serve higher purposes or creative vision.")
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Action and transformation merge, creating intense and potentially destructive power. This combination can manifest as compulsive aggression or obsessive pursuit of goals."),
                "sextile" to mapOf("interpretation" to "Dynamic action and transformative power work together through conscious direction. This creates the ability to take powerful action for deep change when psychological insights are actively applied."),
                "square" to mapOf("interpretation" to "Personal action conflicts with deep transformative forces and power struggles. This develops authentic power through confronting manipulation and learning to channel intense energy constructively."),
                "trine" to mapOf("interpretation" to "Dynamic action and transformative power complement each other smoothly. This brings natural ability to take powerful action for deep change without manipulation or destructive force."),
                "opposition" to mapOf("interpretation" to "Personal action faces intense transformative pressure and power dynamics. This creates awareness of manipulation and the need to balance personal assertion with surrender to deeper forces."),
                "quincunx" to mapOf("interpretation" to "Personal action requires ongoing adjustment to transformative pressures and power dynamics. This develops the ability to modify assertive approach based on psychological insights and changing circumstances.")
            )
        ),
        "jupiter" to mapOf(
            "saturn" to mapOf(
                "conjunction" to mapOf("interpretation" to "Expansion and limitation merge, creating disciplined growth and structured optimism. This aspect can manifest as conflicted beliefs about success or alternating between excessive confidence and pessimism."),
                "sextile" to mapOf("interpretation" to "Optimistic expansion and practical structure support each other through conscious effort. This creates the ability to build lasting success and develop realistic optimism through disciplined growth."),
                "square" to mapOf("interpretation" to "Optimistic expansion conflicts with practical limitations and conservative restraint. This aspect teaches realistic optimism through learning to balance faith with practical consideration of actual circumstances."),
                "trine" to mapOf("interpretation" to "Expansion and structure work together harmoniously, creating successful and enduring growth. This aspect brings natural ability to balance optimism with realism and build lasting achievements."),
                "opposition" to mapOf("interpretation" to "Optimistic expansion faces practical limitations and conservative restraint. This creates awareness of the balance between faith and realism, growth and responsibility."),
                "quincunx" to mapOf("interpretation" to "Optimistic expansion requires ongoing adjustment to practical limitations and responsibilities. This develops realistic goal-setting and the ability to adapt growth plans to actual circumstances.")
            ),
            "uranus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Expansion and innovation unite, creating revolutionary beliefs and sudden opportunities. This combination can lead to unrealistic expectations about change or extremist philosophical positions."),
                "sextile" to mapOf("interpretation" to "Philosophical growth and innovative insights work together when actively explored. This brings progressive beliefs and the ability to expand consciousness through experimental approaches to truth."),
                "square" to mapOf("interpretation" to "Philosophical beliefs conflict with need for revolutionary change or complete freedom. This develops authentic beliefs through questioning established philosophies and integrating innovative insights."),
                "trine" to mapOf("interpretation" to "Philosophical expansion and innovation complement each other naturally. This creates progressive beliefs and natural ability to grow through experimental approaches to truth and freedom."),
                "opposition" to mapOf("interpretation" to "Established beliefs face revolutionary insights and need for complete philosophical freedom. This develops awareness of the tension between traditional wisdom and innovative truth."),
                "quincunx" to mapOf("interpretation" to "Established beliefs need constant adjustment to innovative insights and changing freedom needs. This creates philosophical flexibility and ability to modify worldview based on new revelations.")
            ),
            "neptune" to mapOf(
                "conjunction" to mapOf("interpretation" to "Expansion and transcendence merge, creating spiritual idealism and inspirational beliefs. This aspect can manifest as impractical spirituality or confusion between faith and wishful thinking."),
                "sextile" to mapOf("interpretation" to "Optimistic expansion and spiritual inspiration enhance each other through conscious development. This creates philosophical compassion and the ability to grow through service and spiritual practices."),
                "square" to mapOf("interpretation" to "Realistic optimism conflicts with idealistic confusion or escapist spirituality. This teaches discriminating faith through learning to distinguish between genuine inspiration and wishful thinking."),
                "trine" to mapOf("interpretation" to "Optimistic growth and spiritual inspiration flow together smoothly. This brings natural faith, compassionate philosophy, and ability to find meaning through service and transcendent experiences."),
                "opposition" to mapOf("interpretation" to "Realistic optimism faces idealistic confusion or escapist spirituality. This creates awareness of the difference between genuine faith and wishful thinking or spiritual bypassing."),
                "quincunx" to mapOf("interpretation" to "Realistic optimism requires ongoing adaptation to spiritual influences and imaginative inspiration. This develops the ability to adjust beliefs to serve higher purposes and creative vision.")
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Expansion and transformation unite, creating powerful beliefs and intense convictions. This combination can lead to fanatical beliefs or compulsive need to convert others to one's philosophy."),
                "sextile" to mapOf("interpretation" to "Growth-oriented beliefs and transformative insights support each other through conscious exploration. This brings the ability to expand through deep psychological work and regenerative experiences."),
                "square" to mapOf("interpretation" to "Optimistic beliefs conflict with deep psychological truths and power dynamics. This transforms philosophical understanding through confronting shadow aspects of beliefs and dogmatic thinking."),
                "trine" to mapOf("interpretation" to "Expansive beliefs and transformative power work together effortlessly. This creates natural ability to grow through deep psychological insights and regenerative life experiences."),
                "opposition" to mapOf("interpretation" to "Optimistic beliefs face intense transformation and psychological depth. This develops awareness of shadow aspects in philosophy and the need to balance surface optimism with deep truth."),
                "quincunx" to mapOf("interpretation" to "Expansive beliefs need continuous adjustment to transformative pressures and psychological insights. This creates the ability to modify philosophical understanding based on deep inner changes.")
            )
        ),
        "saturn" to mapOf(
            "uranus" to mapOf(
                "conjunction" to mapOf("interpretation" to "Structure and innovation merge, creating revolutionary discipline or restricted freedom. This aspect can manifest as authoritarian rebellion or innovative tradition-building."),
                "sextile" to mapOf("interpretation" to "Disciplined structure and innovation support each other through conscious effort. This creates the ability to build innovative systems and implement progressive changes through methodical approaches."),
                "square" to mapOf("interpretation" to "Structural limitation conflicts with need for innovation and freedom. This aspect develops authentic authority through learning to balance tradition with progressive change and stability with revolution."),
                "trine" to mapOf("interpretation" to "Structure and innovation work together harmoniously. This creates natural ability to implement progressive changes through methodical approaches and build innovative systems that endure."),
                "opposition" to mapOf("interpretation" to "Established structure faces revolutionary change and need for complete freedom. This creates awareness of the balance between stability and innovation, tradition and progress."),
                "quincunx" to mapOf("interpretation" to "Structured approach requires ongoing adjustment to innovative insights and changing freedom needs. This develops flexible discipline and ability to adapt systematic approaches to new revelations.")
            ),
            "neptune" to mapOf(
                "conjunction" to mapOf("interpretation" to "Structure and transcendence unite, creating spiritual discipline or crystallized illusions. This combination can lead to rigid spirituality or practical mysticism."),
                "sextile" to mapOf("interpretation" to "Practical structure and spiritual inspiration work together when consciously developed. This brings the ability to manifest spiritual ideals through disciplined practice and organized service."),
                "square" to mapOf("interpretation" to "Practical structure conflicts with spiritual idealism and imaginative confusion. This teaches discriminating discipline through learning to distinguish between practical spirituality and escapist fantasy."),
                "trine" to mapOf("interpretation" to "Practical discipline and spiritual inspiration complement each other naturally. This brings ability to manifest spiritual ideals through sustained practice and organized approaches to transcendence."),
                "opposition" to mapOf("interpretation" to "Practical discipline faces spiritual idealism and imaginative dissolution. This develops awareness of the balance between earthly responsibility and transcendent service."),
                "quincunx" to mapOf("interpretation" to "Practical structure needs constant adjustment to spiritual influences and imaginative inspiration. This creates the ability to adapt disciplined approaches to serve transcendent purposes.")
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Limitation and transformation merge, creating intense pressure for structured change. This aspect can manifest as oppressive control or transformative discipline."),
                "sextile" to mapOf("interpretation" to "Structured discipline and transformative power support each other through conscious application. This creates the ability to transform through sustained effort and systematic psychological work."),
                "square" to mapOf("interpretation" to "Established structure conflicts with deep transformative forces and power dynamics. This builds authentic power through confronting authoritarian tendencies and learning to transform rather than control."),
                "trine" to mapOf("interpretation" to "Structured approach and transformative power flow together smoothly. This creates natural ability to accomplish deep transformation through methodical psychological work and sustained regenerative effort."),
                "opposition" to mapOf("interpretation" to "Structural authority faces intense transformation and power dynamics. This creates awareness of the difference between authentic authority and controlling manipulation."),
                "quincunx" to mapOf("interpretation" to "Established structure requires ongoing adjustment to transformative pressures and power dynamics. This develops the ability to modify systematic approaches based on deep psychological insights.")
            )
        ),
        "uranus" to mapOf(
            "neptune" to mapOf(
                "conjunction" to mapOf("interpretation" to "Innovation and transcendence merge, creating spiritual revolution or confused idealism. This aspect can manifest as impractical spirituality or breakthrough mystical insights."),
                "sextile" to mapOf("interpretation" to "Innovation and spiritual inspiration support each other through conscious exploration. This creates the ability to revolutionize spiritual understanding and develop progressive approaches to transcendence."),
                "square" to mapOf("interpretation" to "Revolutionary change conflicts with spiritual idealism and imaginative confusion. This aspect develops authentic innovation through learning to distinguish between genuine breakthrough and escapist fantasy."),
                "trine" to mapOf("interpretation" to "Innovation and spiritual inspiration flow together harmoniously. This creates natural ability to revolutionize spiritual understanding and implement progressive approaches to transcendence without disruption."),
                "opposition" to mapOf("interpretation" to "Revolutionary change faces spiritual idealism and imaginative dissolution. This creates awareness of the balance between progressive innovation and transcendent service or spiritual surrender."),
                "quincunx" to mapOf("interpretation" to "Innovative insights require ongoing adjustment to spiritual influences and imaginative inspiration. This creates the ability to adapt revolutionary approaches to serve transcendent purposes.")
            ),
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Innovation and transformation unite, creating revolutionary change or destructive rebellion. This combination can lead to extreme upheaval or breakthrough regeneration."),
                "sextile" to mapOf("interpretation" to "Revolutionary change and transformative power work together when consciously directed. This brings the ability to transform through innovative approaches and implement breakthrough changes systematically."),
                "square" to mapOf("interpretation" to "Need for freedom conflicts with deep transformative pressures and power dynamics. This creates revolutionary transformation through confronting control issues and learning to liberate rather than rebel."),
                "trine" to mapOf("interpretation" to "Revolutionary energy and transformative power complement each other naturally. This brings ability to transform through innovation and implement breakthrough changes that regenerate rather than destroy."),
                "opposition" to mapOf("interpretation" to "Need for complete freedom faces intense transformation and power dynamics. This develops awareness of the difference between authentic liberation and destructive rebellion."),
                "quincunx" to mapOf("interpretation" to "Revolutionary energy needs constant adjustment to transformative pressures and power dynamics. This develops the ability to modify innovative approaches based on deep psychological insights.")
            )
        ),
        "neptune" to mapOf(
            "pluto" to mapOf(
                "conjunction" to mapOf("interpretation" to "Transcendence and transformation merge, creating spiritual regeneration or confused power dynamics. This rare generational aspect can manifest as spiritual transformation or idealistic manipulation."),
                "sextile" to mapOf("interpretation" to "Spiritual inspiration and transformative power support each other through conscious development. This long-term generational aspect creates the ability to transform through spiritual practice and serve regenerative purposes."),
                "square" to mapOf("interpretation" to "Spiritual idealism conflicts with deep transformative forces and power dynamics. This generational aspect develops authentic spirituality through confronting spiritual materialism and learning to transcend rather than escape."),
                "trine" to mapOf("interpretation" to "Spiritual inspiration and transformative power flow together harmoniously. This generational aspect brings natural ability to transform through spiritual understanding and serve regenerative purposes without manipulation."),
                "opposition" to mapOf("interpretation" to "Spiritual transcendence faces intense transformation and power dynamics. This rare generational aspect creates awareness of the balance between spiritual surrender and psychological empowerment."),
                "quincunx" to mapOf("interpretation" to "Spiritual influences require ongoing adjustment to transformative pressures and power dynamics. This creates the ability to adapt transcendent understanding to serve deep psychological transformation.")
            )
        )
    )
}
