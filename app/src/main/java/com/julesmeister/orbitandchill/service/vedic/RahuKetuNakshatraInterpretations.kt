package com.julesmeister.orbitandchill.service.vedic

data class RahuKetuInterpretation(
    val node: String,
    val nakshatra: String,
    val nakshatraIndex: Int,
    val pad: Int,
    val description: String,
    val personality: String,
    val career: String,
    val relationships: String,
    val spiritual: String,
    val challenges: String,
    val remedies: String
)

object RahuKetuNakshatraInterpretations {

    private val rahuInterpretations = mapOf(
        0 to RahuKetuInterpretation("Rahu", "Ashwini", 0, 1,
            "Rahu in Ashwini brings a past-life of healing and pioneering energy. The native desires quick success, new beginnings, and healing abilities.",
            "Fast, fearless, and drawn to healing. They have natural medical intuition and entrepreneurial spirit.",
            "Medicine, surgery, emergency services, startups, technology, healing arts.",
            "They fall in love quickly and need partners who appreciate their speed and healing nature.",
            "The soul must learn patience and completion. Their spiritual path is through healing others while maintaining their own balance.",
            "Impatience, impulsiveness, and tendency to start but not finish projects.",
            "Chant Ashwini Kumaras mantra. Practice patience meditation. Help in emergency healthcare settings."
        ),
        1 to RahuKetuInterpretation("Rahu", "Bharani", 1, 1,
            "Rahu in Bharani brings a past-life of transformation and creative destruction. The native desires power, creativity, and the ability to transform others.",
            "Intense, creative, and drawn to transformation. They have powerful sexual energy and artistic talent.",
            "Art, music, sculpture, psychology, research, transformative work, crisis management.",
            "They love deeply and possessively. Their relationships go through profound transformations.",
            "The spiritual path involves learning to release attachment and embrace transformation without destruction.",
            "Jealousy, possessiveness, and tendency toward self-destructive behavior.",
            "Chant Bharani deity mantra. Practice creative expression as spiritual practice. Work with transforming negative situations."
        ),
        2 to RahuKetuInterpretation("Rahu", "Krittika", 2, 1,
            "Rahu in Krittika brings a past-life of fire and purification. The native desires sharp discernment, truth, and the ability to cut through illusion.",
            "Sharp, honest, and drawn to investigation. They have a natural ability to expose hidden truths.",
            "Law, journalism, research, surgery, metallurgy, fire-related industries, investigation.",
            "They demand honesty in relationships and have little patience for deception.",
            "The soul must learn that truth without compassion is cruelty. Their spiritual path is through compassionate truth-telling.",
            "Harshness, excessive criticism, and tendency to hurt others with truth.",
            "Chant Agni mantra. Practice speaking truth with kindness. Use fire ceremonies for purification."
        ),
        3 to RahuKetuInterpretation("Rahu", "Rohini", 3, 1,
            "Rahu in Rohini brings a past-life of beauty and abundance. The native desires luxury, creativity, and material comfort.",
            "Charming, creative, and drawn to beauty. They have a natural artistic sensibility and love for luxury.",
            "Art, music, fashion, interior design, agriculture, beauty industry, luxury goods.",
            "They are romantic and sensual partners who value beauty and comfort in relationships.",
            "The spiritual path involves learning that true beauty comes from within. They must balance material abundance with spiritual growth.",
            "Attachment to material pleasures, possessiveness, and overindulgence.",
            "Chant Rohini deity mantra. Practice generosity and detachment from material things. Create beauty for others."
        ),
        4 to RahuKetuInterpretation("Rahu", "Mrigashira", 4, 1,
            "Rahu in Mrigashira brings a past-life of searching and exploration. The native desires knowledge, travel, and constant exploration.",
            "Curious, gentle, and always seeking. They have a restless mind that constantly explores new ideas.",
            "Writing, poetry, research, travel, education, media, philosophy, exploration.",
            "They need intellectual stimulation and variety in their relationships. They are gentle but restless partners.",
            "The spiritual path involves learning to find peace in the seeking itself, not just in the finding.",
            "Indecisiveness, restlessness, and inability to settle down.",
            "Chant Soma mantra. Practice meditation to calm the restless mind. Travel with spiritual purpose."
        ),
        5 to RahuKetuInterpretation("Rahu", "Ardra", 5, 1,
            "Rahu in Ardra brings a past-life of storms and transformation. The native desires deep knowledge, transformation, and the ability to weather any storm.",
            "Intense, deep, and transformative. They have a brilliant mind that undergoes profound personal transformation.",
            "Research, investigation, science, technology, psychology, crisis management, deep analysis.",
            "They need partners who can weather their emotional storms and appreciate their profound nature.",
            "The spiritual path involves learning that destruction creates space for renewal. They must embrace their storms as catalysts for growth.",
            "Emotional instability, difficulty trusting others, and tendency toward self-destruction.",
            "Chant Rudra mantra. Practice emotional regulation. Help others through their crises."
        ),
        6 to RahuKetuInterpretation("Rahu", "Punarvasu", 6, 1,
            "Rahu in Punarvasu brings a past-life of renewal and return to light. The native desires optimism, second chances, and the ability to help others start again.",
            "Warm-hearted, optimistic, and forgiving. They have a natural ability to bounce back from any setback.",
            "Teaching, counseling, healing, spiritual guidance, education, social work, humanitarian causes.",
            "They are forgiving and supportive partners who always see the best in their loved ones.",
            "The soul's journey is one of perpetual renewal. They are here to teach others that it is never too late to start again.",
            "Over-optimism, naivety, and tendency to repeat past patterns.",
            "Chant Aditi mantra. Practice seeing the divine in every situation. Help others begin anew."
        ),
        7 to RahuKetuInterpretation("Rahu", "Pushya", 7, 1,
            "Rahu in Pushya brings a past-life of spiritual nourishment and devotion. The native desires spiritual growth, wisdom, and the ability to nurture others.",
            "Loving, wise, and deeply emotional. They are born nurturers who naturally care for others.",
            "Teaching, spiritual leadership, counseling, healthcare, social work, humanitarian service.",
            "They are devoted and nurturing partners who put their loved ones first.",
            "The soul is naturally inclined toward spiritual growth and service. Their path is through selfless devotion.",
            "Over-responsibility, emotional blocks, and tendency to neglect self while caring for others.",
            "Chant Brihaspati mantra. Practice self-care as spiritual practice. Nurture without losing yourself."
        ),
        8 to RahuKetuInterpretation("Rahu", "Ashlesha", 8, 1,
            "Rahu in Ashlesha brings a past-life of mysticism and serpent energy. The native desires hidden knowledge, hypnotic power, and kundalini awakening.",
            "Sharp-minded, strategic, and charming. They have a magnetic, almost hypnotic presence.",
            "Mysticism, occult studies, psychology, detective work, research, Ayurveda, kundalini yoga.",
            "They are intensely loyal and deeply bonded partners. Their love is consuming and transformative.",
            "The spiritual path involves awakening the kundalini energy. They must learn to use their serpent power wisely.",
            "Manipulation, jealousy, and tendency to use hidden knowledge for personal gain.",
            "Chant Naga mantra. Practice kundalini yoga safely. Use hidden knowledge for healing."
        ),
        9 to RahuKetuInterpretation("Rahu", "Magha", 9, 1,
            "Rahu in Magha brings a past-life of royal power and ancestral authority. The native desires recognition, tradition, and the power of lineage.",
            "Traditional, authoritative, and deeply connected to their lineage. They are natural leaders who command respect.",
            "Government, politics, leadership roles, heritage preservation, traditional arts, management.",
            "They are dignified and loyal partners who value tradition and family.",
            "The spiritual path involves honoring ancestors while creating one's own legacy.",
            "Arrogance, authoritarianism, and excessive attachment to tradition.",
            "Chant Pitri mantra. Honor ancestors through ritual. Lead with humility."
        ),
        10 to RahuKetuInterpretation("Rahu", "Purva Phalguni", 10, 1,
            "Rahu in Purva Phalguni brings a past-life of pleasure and artistic expression. The native desires romance, creativity, and the enjoyment of life's pleasures.",
            "Charming, creative, and pleasure-loving. They have a natural magnetism and love of beauty.",
            "Art, music, acting, hospitality, luxury industry, romance counseling, entertainment.",
            "They are romantic and passionate partners who bring warmth and creativity to love.",
            "The spiritual journey involves learning that true pleasure comes from serving others.",
            "Laziness, overindulgence, and difficulty with responsibility.",
            "Chant Bhaga mantra. Enjoy pleasures in moderation. Channel creative energy toward service."
        ),
        11 to RahuKetuInterpretation("Rahu", "Uttara Phalguni", 11, 1,
            "Rahu in Uttara Phalguni brings a past-life of friendship and patronage. The native desires social connections, generosity, and the ability to help others.",
            "Generous, friendly, and socially graceful. They have a gift for creating and maintaining friendships.",
            "Social work, diplomacy, counseling, human resources, community organizing, philanthropy.",
            "They are devoted and generous partners who value friendship as the foundation of love.",
            "The spiritual path is through service to community and building spiritual friendships.",
            "Over-commitment to others, difficulty saying no, and tendency to be taken advantage of.",
            "Chant Aryaman mantra. Practice healthy boundaries. Build communities of spiritual friendship."
        ),
        12 to RahuKetuInterpretation("Rahu", "Hasta", 12, 1,
            "Rahu in Hasta brings a past-life of craftsmanship and manual skill. The native desires dexterity, cleverness, and the ability to create with their hands.",
            "Skilled, clever, and resourceful. They have extraordinary manual dexterity and quick thinking.",
            "Crafts, surgery, healing, magic, engineering, mechanics, art, writing, teaching.",
            "They are caring and attentive partners who express love through acts of service.",
            "The spiritual path involves using their skilled hands for healing and service.",
            "Manipulation, trickery, and tendency to use skills for personal gain.",
            "Chant Savitar mantra. Practice craftsmanship as spiritual discipline. Use hands for healing."
        ),
        13 to RahuKetuInterpretation("Rahu", "Chitra", 13, 1,
            "Rahu in Chitra brings a past-life of artistic brilliance and design. The native desires visual beauty, creative vision, and architectural mastery.",
            "Artistic, brilliant, and attention-seeking. They have an extraordinary eye for beauty.",
            "Architecture, design, gem cutting, jewelry, visual arts, photography, fashion, film.",
            "They are attractive and creative partners who bring beauty to relationships.",
            "The spiritual path involves creating beauty in service of the divine.",
            "Vanity, superficiality, and excessive focus on appearance.",
            "Chant Vishvakarma mantra. Create beauty that serves the divine. Design with spiritual intention."
        ),
        14 to RahuKetuInterpretation("Rahu", "Swati", 14, 1,
            "Rahu in Swati brings a past-life of independence and self-reliance. The native desires freedom, flexibility, and the ability to grow independently.",
            "Independent, flexible, and self-reliant. They have a remarkable ability to adapt to any situation.",
            "Entrepreneurship, independent consulting, freelance work, outdoor careers, innovation.",
            "They are independent partners who value freedom and self-growth.",
            "The spiritual path involves learning true independence — not needing others to survive, but choosing to connect.",
            "Stubbornness disguised as independence, difficulty asking for help, and isolation.",
            "Chant Vayu mantra. Practice healthy interdependence. Grow while staying connected."
        ),
        15 to RahuKetuInterpretation("Rahu", "Vishakha", 15, 1,
            "Rahu in Vishakha brings a past-life of triumph and single-minded focus. The native desires achievement, ambition, and the ability to overcome any obstacle.",
            "Ambitious, determined, and single-minded. They have an extraordinary ability to focus on their goals.",
            "Business leadership, law, politics, military, sports, ambitious projects, management.",
            "They are determined and committed partners who bring focus and energy to relationships.",
            "The spiritual path involves learning that true triumph is not over others but over the ego.",
            "Rigidity, excessive focus on goals at expense of relationships, and obsession.",
            "Chant Indra-Agni mantra. Pursue goals with compassion. Triumph through service."
        ),
        16 to RahuKetuInterpretation("Rahu", "Anuradha", 16, 1,
            "Rahu in Anuradha brings a past-life of devotion and international success. The native desires friendship, loyalty, and success in foreign lands.",
            "Devoted, friendly, and capable of great achievement in foreign lands. They are natural travelers.",
            "International business, diplomacy, foreign affairs, travel industry, spiritual teaching.",
            "They are devoted and loyal partners who value friendship above all.",
            "The spiritual path involves devotion to a higher purpose and building a global spiritual community.",
            "Over-dependence on others, difficulty being alone, and tendency to lose self in relationships.",
            "Chant Mitra mantra. Practice devotion without losing yourself. Build international spiritual connections."
        ),
        17 to RahuKetuInterpretation("Rahu", "Jyeshtha", 17, 1,
            "Rahu in Jyeshtha brings a past-life of seniority and protective power. The native desires authority, resourcefulness, and the ability to protect others.",
            "Senior, powerful, and protective. They carry the weight of responsibility with fierce dedication.",
            "Leadership, crisis management, protection services, management consulting, detective work.",
            "They are protective and powerful partners who take their responsibilities seriously.",
            "The spiritual path involves learning that true power is service, not control.",
            "Jealousy, distrust, tendency to hoard power, and difficulty delegating.",
            "Chant Indra mantra. Lead with wisdom and protect without dominating. Share power."
        ),
        18 to RahuKetuInterpretation("Rahu", "Mula", 18, 1,
            "Rahu in Mula brings a past-life of investigation and getting to the root of problems. The native desires deep knowledge, research ability, and the courage to face darkness.",
            "Investigative, philosophical, and fearless. They have a natural ability to get to the bottom of any issue.",
            "Research, investigation, philosophy, surgery, occult studies, archaeology, detective work.",
            "They are intense partners who dig deep into relationships and value authenticity above all.",
            "The spiritual path involves uprooting ignorance and getting to the root of truth.",
            "Destructive tendencies, difficulty with endings, and excessive focus on negativity.",
            "Chant Nirriti mantra. Research with compassion. Destroy ignorance without destroying people."
        ),
        19 to RahuKetuInterpretation("Rahu", "Purva Ashadha", 19, 1,
            "Rahu in Purva Ashadha brings a past-life of invincibility and conquest. The native desires victory, charm, and the ability to overcome any obstacle.",
            "Invincible, charming, and pure. They have an unshakeable determination that cannot be defeated.",
            "Military, politics, sports, competitive fields, water-related industries, marketing.",
            "They are charming and invincible partners who bring confidence and excitement.",
            "The spiritual path involves understanding that true invincibility comes from surrender, not conquest.",
            "Overconfidence, arrogance, and difficulty accepting defeat.",
            "Chant Apas mantra. Conquer with grace. Be invincible through surrender."
        ),
        20 to RahuKetuInterpretation("Rahu", "Uttara Ashadha", 20, 1,
            "Rahu in Uttara Ashadha brings a past-life of universal victory and principled leadership. The native desires final victory, universal principles, and unstoppable determination.",
            "Universal, principled, and ultimately victorious. They embody universal truths and principles.",
            "Universal principles, law, government, spiritual leadership, international organizations.",
            "They are principled and victorious partners who bring moral clarity to relationships.",
            "The spiritual path is alignment with universal law. They must serve universal principles.",
            "Rigidity in principles, difficulty compromising, and excessive idealism.",
            "Chant Vishvadevas mantra. Align with universal law. Lead with principled compassion."
        ),
        21 to RahuKetuInterpretation("Rahu", "Shravana", 21, 1,
            "Rahu in Shravana brings a past-life of listening and learning. The native desires knowledge, connection, and the ability to hear the divine voice.",
            "Listening, learning, and deeply connected. They have extraordinary listening abilities.",
            "Teaching, media, journalism, music, public speaking, counseling, sound healing.",
            "They are attentive and listening partners who make their loved ones feel truly heard.",
            "The spiritual path is through listening to the divine voice within.",
            "Gossip, spreading unverified information, and difficulty keeping secrets.",
            "Chant Vishnu mantra. Listen with intention. Speak only what is true and helpful."
        ),
        22 to RahuKetuInterpretation("Rahu", "Dhanishtha", 22, 1,
            "Rahu in Dhanishtha brings a past-life of wealth and musical rhythm. The native desires abundance, fame, and the ability to create rhythm in life.",
            "Wealthy, musical, and adaptable. They have a natural rhythm and flow that attracts abundance.",
            "Music, performance, dance, wealth management, luxury goods, entertainment.",
            "They are rhythmic and generous partners who bring music and joy to relationships.",
            "The spiritual path involves understanding that true wealth is spiritual abundance.",
            "Materialism, restlessness, and tendency to use wealth for personal pleasure.",
            "Chant Vasu mantra. Create rhythm that serves the divine. Share abundance with others."
        ),
        23 to RahuKetuInterpretation("Rahu", "Shatabhisha", 23, 1,
            "Rahu in Shatabhisha brings a past-life of healing and hidden knowledge. The native desires mystical power, alternative medicine, and the ability to heal others.",
            "Mystical, secretive, and healing. They have a natural ability to work with hidden forces.",
            "Alternative medicine, healing, research, astrology, mystical studies, humanitarian work.",
            "They are private and healing partners who bring depth and mystery to relationships.",
            "The spiritual path involves healing through hidden knowledge while maintaining healthy boundaries.",
            "Isolation, secrecy that becomes hiding, and difficulty trusting others.",
            "Chant Varuna mantra. Heal with integrity. Share hidden knowledge responsibly."
        ),
        24 to RahuKetuInterpretation("Rahu", "Purva Bhadrapada", 24, 1,
            "Rahu in Purva Bhadrapada brings a past-life of fiery intensity and transformation. The native desires spiritual fire, dramatic change, and the ability to purify through intensity.",
            "Intense, transformative, and sometimes dual-natured. They carry a fiery intensity that purifies.",
            "Spiritual teaching, transformative healing, fire ceremonies, crisis management, philosophy.",
            "They are intense and transformative partners who bring fiery energy to relationships.",
            "The spiritual path involves mastering the dual nature and channeling fiery intensity toward transformation.",
            "Dual nature, destructive tendencies, and difficulty with consistency.",
            "Chant Aja Ekapada mantra. Channel fire toward purification. Transform without destroying."
        ),
        25 to RahuKetuInterpretation("Rahu", "Uttara Bhadrapada", 25, 1,
            "Rahu in Uttara Bhadrapada brings a past-life of deep wisdom and cosmic knowledge. The native desires spiritual depth, meditation ability, and cosmic understanding.",
            "Deep, wise, and spiritually profound. They have extraordinary spiritual depth and cosmic knowledge.",
            "Spiritual teaching, meditation, mysticism, cosmology, deep research, philosophy.",
            "They are deep and spiritually connected partners who bring profound wisdom to relationships.",
            "The spiritual path is the deepest meditation and cosmic exploration.",
            "Excessive withdrawal, difficulty with mundane life, and tendency toward escapism.",
            "Chant Ahir Budhnya mantra. Meditate deeply. Bring cosmic wisdom into practical service."
        ),
        26 to RahuKetuInterpretation("Rahu", "Revati", 26, 1,
            "Rahu in Revati brings a past-life of nurturing and completion. The native desires spiritual completion, healing, and the ability to guide others through life's journey.",
            "Kind, artistic, and protective. They carry a healing aura and love to support others.",
            "Healing, nurturing, art, music, travel guidance, spiritual completion, service.",
            "They are nurturing and protective partners who bring completion and healing to relationships.",
            "The spiritual path is completion of the cycle. They carry the wisdom of all nakshatras.",
            "Over-sacrifice, sensitivity, and difficulty with boundaries.",
            "Chant Pushan mantra. Nurture without losing yourself. Complete the cycle with grace."
        )
    )

    fun getRahuInterpretation(nakshatraIndex: Int): RahuKetuInterpretation? {
        return rahuInterpretations[nakshatraIndex]
    }

    fun getKetuInterpretation(nakshatraIndex: Int): RahuKetuInterpretation? {
        val rahu = rahuInterpretations[nakshatraIndex] ?: return null
        return rahu.copy(
            node = "Ketu",
            description = rahu.description.replace("Rahu in", "Ketu in").replace("past-life of", "past-life mastery of"),
            personality = "The native has mastered ${rahu.nakshatra.lowercase()} qualities from past lives and now seeks spiritual liberation through them.",
            challenges = "Detachment from worldly ${rahu.nakshatra.lowercase()} pursuits, spiritual longing, and difficulty finding meaning in material life.",
            remedies = "Focus on spiritual ${rahu.nakshatra.lowercase()} practices. Help others with their ${rahu.nakshatra.lowercase()} journey. Find peace in detachment."
        )
    }

    fun getAllRahuInterpretations(): Map<String, RahuKetuInterpretation> {
        return rahuInterpretations.values.associateBy { it.nakshatra }
    }

    fun getAllKetuInterpretations(): Map<String, RahuKetuInterpretation> {
        return rahuInterpretations.values.associateBy { it.nakshatra }.mapValues { (_, v) ->
            v.copy(
                node = "Ketu",
                description = v.description.replace("Rahu in", "Ketu in").replace("past-life of", "past-life mastery of"),
                personality = "The native has mastered ${v.nakshatra.lowercase()} qualities from past lives and now seeks spiritual liberation through them.",
                challenges = "Detachment from worldly ${v.nakshatra.lowercase()} pursuits, spiritual longing, and difficulty finding meaning in material life.",
                remedies = "Focus on spiritual ${v.nakshatra.lowercase()} practices. Help others with their ${v.nakshatra.lowercase()} journey. Find peace in detachment."
            )
        }
    }
}
