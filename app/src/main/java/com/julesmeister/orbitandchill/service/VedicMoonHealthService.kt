package com.julesmeister.orbitandchill.service

/**
 * Vedic Moon Health Interpretation Service
 *
 * Provides medical astrology interpretations based on the Moon's house placement
 * From Vedic Medical Astrology: The Moon as your body's sensitivity meter
 *
 * The Moon's house position indicates which tissue or organ system responds
 * most quickly to stress and emotional states.
 */
object VedicMoonHealthService {

    data class MoonHealthInterpretation(
        val house: Int,
        val bodyArea: String,
        val sensitivity: String,
        val symptoms: String,
        val healingApproach: String
    )

    /**
     * Get Vedic health interpretation for Moon in a specific house
     * @param house House number (1-12)
     * @return Health interpretation for Moon in that house
     */
    fun getMoonHealthInterpretation(house: Int): MoonHealthInterpretation? {
        return moonHealthByHouse[house]
    }

    private val moonHealthByHouse = mapOf(
        1 to MoonHealthInterpretation(
            house = 1,
            bodyArea = "Overall Constitution & Physical Body",
            sensitivity = "You have a highly sensitive constitution with strong mind-body connection. Your energy levels and vitality fluctuate with your emotional state and lunar cycles.",
            symptoms = "Weight fluctuations, water retention issues (especially under stress), variable energy levels throughout the day and month, physical manifestation of emotional states",
            healingApproach = "Mind-body practices like yoga, meditation, and breathwork. Pay attention to emotional triggers that affect your physical health. Honor your body's natural rhythms and need for rest."
        ),
        2 to MoonHealthInterpretation(
            house = 2,
            bodyArea = "Throat, Neck & Thyroid",
            sensitivity = "Your throat, voice, and thyroid are particularly sensitive to emotional states. There's a strong connection between what you're able to express and your physical health in this area.",
            symptoms = "Emotional eating patterns, throat issues or loss of voice during stress, thyroid imbalances, neck tension and stiffness, difficulty swallowing when anxious",
            healingApproach = "Practice healthy emotional expression through speaking, singing, or journaling. Be mindful of comfort eating patterns. Support thyroid health with proper nutrition and stress management."
        ),
        3 to MoonHealthInterpretation(
            house = 3,
            bodyArea = "Lungs, Upper Chest & Arms",
            sensitivity = "Your respiratory system and upper body are highly responsive to emotional states. Breathing patterns change significantly with stress and anxiety.",
            symptoms = "Stress-related breathing issues, asthma or breathlessness, upper chest tightness, shoulder and arm tension, anxiety manifesting as shallow breathing",
            healingApproach = "Deep breathing exercises, pranayama, upper body massage. Create outlets for communication and expression. Spend time with siblings or close friends for emotional support."
        ),
        4 to MoonHealthInterpretation(
            house = 4,
            bodyArea = "Stomach, Chest & Breasts",
            sensitivity = "Your digestive system and chest area are deeply connected to your emotional security. The stomach literally 'digests' both food and emotions.",
            symptoms = "Digestive sensitivity and stomach upset from worry, stomach ulcers from chronic stress, chest area sensitivity, breast health concerns, heartburn related to emotional distress",
            healingApproach = "Create emotional security through a nurturing home environment. Practice mindful eating. Address root causes of worry. Gentle stomach-soothing herbs like chamomile and ginger."
        ),
        5 to MoonHealthInterpretation(
            house = 5,
            bodyArea = "Heart, Reproductive System & Hormones",
            sensitivity = "Your cardiovascular system and hormonal balance are intimately connected to joy, creativity, and emotional fulfillment. The heart responds strongly to pleasure and stress.",
            symptoms = "Heart palpitations from stress or excitement, hormonal fluctuations, fertility challenges, irregular menstrual cycles, cardiovascular sensitivity to emotional states",
            healingApproach = "Engage in creative activities and play. Monitor cardiovascular health during stressful periods. Balance hormones through lifestyle and stress reduction. Follow your heart's joy."
        ),
        6 to MoonHealthInterpretation(
            house = 6,
            bodyArea = "Digestive System & Immune Function",
            sensitivity = "Your digestive system and immune response are highly reactive to daily stress and routine disruptions. There's a strong gut-emotion connection.",
            symptoms = "Food sensitivities and intolerances, fluctuating appetite, digestive disorders, chronic health issues, immune system susceptibility to stress, gut-brain axis imbalances",
            healingApproach = "Establish consistent daily routines. Practice stress management techniques. Be mindful of food-mood connections. Support gut health with probiotics and whole foods. Service to others can be healing."
        ),
        7 to MoonHealthInterpretation(
            house = 7,
            bodyArea = "Kidneys & Lower Back",
            sensitivity = "Your kidneys and lower back area are sensitive to relationship stress and emotional imbalance. This area processes both physical and emotional toxins.",
            symptoms = "Kidney issues or urinary tract sensitivity, lower back pain during emotional stress, water retention, hypertension from relationship conflict, adrenal fatigue",
            healingApproach = "Address relationship dynamics and seek balance in partnerships. Stay well-hydrated. Practice kidney-supportive yoga poses. Release emotional toxicity through healthy communication."
        ),
        8 to MoonHealthInterpretation(
            house = 8,
            bodyArea = "Reproductive Organs & Endocrine System",
            sensitivity = "Your reproductive system and deeper hormonal processes are affected by emotional intensity and transformation. Hidden or chronic health patterns may emerge.",
            symptoms = "Reproductive organ issues, endocrine imbalances, chronic or hard-to-diagnose conditions, psychosomatic illnesses, hormonal mood swings, mystery symptoms",
            healingApproach = "Explore deep emotional triggers and past trauma. Consider depth psychology or somatic healing. Pay attention to cyclical patterns in symptoms. Trust your intuition about your body's needs."
        ),
        9 to MoonHealthInterpretation(
            house = 9,
            bodyArea = "Hips, Upper Legs & Liver",
            sensitivity = "Your hips, upper thighs, and liver are connected to your sense of faith, optimism, and life philosophy. The liver, the body's processor, reflects how you process life experiences.",
            symptoms = "Hip and upper thigh issues, liver imbalances, sciatica, weight gain in hip/thigh area, symptoms worsening with pessimism or lack of meaning",
            healingApproach = "Cultivate optimism and faith. Engage in meaningful activities or spiritual practices. Support liver health with proper diet and detox. Travel or expand your horizons when possible."
        ),
        10 to MoonHealthInterpretation(
            house = 10,
            bodyArea = "Knees, Bones & Skeletal System",
            sensitivity = "Your knees, bones, and overall structural integrity are affected by career stress and the weight of responsibilities. This placement shows the toll of ambition on the body.",
            symptoms = "Knee problems, bone density issues, skeletal weakness, arthritis, stress fractures, physical exhaustion from overwork, burnout manifesting physically",
            healingApproach = "Balance work and rest. Don't let career ambitions override body needs. Ensure adequate vitamin D and calcium. Practice stress-reduction techniques. Set healthy boundaries around work."
        ),
        11 to MoonHealthInterpretation(
            house = 11,
            bodyArea = "Calves, Ankles & Circulatory System",
            sensitivity = "Your lower legs and circulatory system respond to social stress and group dynamics. Blood flow mirrors your connection to community.",
            symptoms = "Circulation issues, varicose veins, calf cramping, ankle weakness or swelling, edema in lower legs, blood sugar fluctuations affecting mood",
            healingApproach = "Maintain supportive friendships and community connections. Keep legs elevated when resting. Stay active to support circulation. Balance blood sugar through regular, balanced meals."
        ),
        12 to MoonHealthInterpretation(
            house = 12,
            bodyArea = "Feet, Lymphatic System & Sleep",
            sensitivity = "Your feet, lymphatic system, and sleep patterns are deeply affected by your subconscious and need for rest. This area governs elimination and release.",
            symptoms = "Sleep disturbances, insomnia, lymphatic sluggishness, foot problems, hard-to-diagnose or mystery illnesses, immune system depletion, exhaustion from lack of boundaries",
            healingApproach = "Prioritize rest, retreat, and alone time. Practice good sleep hygiene. Support lymphatic drainage through massage or movement. Engage in meditation, dreamwork, or spiritual practices. Learn to say no."
        )
    )

    /**
     * Get a brief summary of Moon health for a specific house
     * @param house House number (1-12)
     * @return Brief health summary
     */
    fun getBriefHealthSummary(house: Int): String {
        val interpretation = moonHealthByHouse[house] ?: return "Invalid house number"
        return "Your ${interpretation.bodyArea.lowercase()} is particularly sensitive to emotional states and stress."
    }
}
