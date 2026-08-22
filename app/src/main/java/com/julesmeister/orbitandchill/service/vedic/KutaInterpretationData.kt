package com.julesmeister.orbitandchill.service.vedic

data class KutaInterpretation(
    val name: String,
    val vedicName: String,
    val maxPoints: Int,
    val overview: String,
    val goodDescription: String,
    val badDescription: String,
    val neutralDescription: String = "",
    val detailedAnalysis: String,
    val remedies: String,
    val modernRelevance: String
) {
    fun resolve(n1: String, n2: String) = KutaInterpretation(
        name, vedicName, maxPoints,
        overview.replace("{n1}", n1).replace("{n2}", n2),
        goodDescription.replace("{n1}", n1).replace("{n2}", n2),
        badDescription.replace("{n1}", n1).replace("{n2}", n2),
        neutralDescription.replace("{n1}", n1).replace("{n2}", n2),
        detailedAnalysis.replace("{n1}", n1).replace("{n2}", n2),
        remedies.replace("{n1}", n1).replace("{n2}", n2),
        modernRelevance.replace("{n1}", n1).replace("{n2}", n2)
    )
}

object KutaInterpretationData {

    private val interpretations = mapOf(
        "Varna" to KutaInterpretation(
            name = "Varna",
            vedicName = "वर्ण कुटा",
            maxPoints = 1,
            overview = "Varna measures spiritual and ego compatibility between partners. It classifies each person into one of four varnas (spiritual castes): Brahmin (spiritual/intellectual), Kshatriya (warrior/administrative), Vaishya (merchant/business), or Shudra (service-oriented). {n1}'s varna should be equal to or higher than {n2}'s for harmony.",
            goodDescription = "{n1}'s varna is equal to or higher than {n2}'s. This creates natural spiritual harmony — the partner with higher varna naturally leads the spiritual and intellectual life of the household. There is mutual respect for each other's spiritual values and a shared sense of purpose.",
            badDescription = "{n2}'s varna is higher than {n1}'s. In traditional interpretation, this creates ego friction — the partner with higher spiritual development may feel held back. However, modern interpretation sees this as a growth opportunity where both partners can learn from each other's spiritual orientations.",
            neutralDescription = "Varna compatibility is moderate. The spiritual orientations of both partners are compatible but not deeply aligned. This requires conscious effort to understand each other's spiritual values.",
            detailedAnalysis = "Varna is based on the Moon sign's elemental nature: Fire signs (Aries, Leo, Sagittarius) = Kshatriya; Earth signs (Taurus, Virgo, Capricorn) = Vaishya; Air signs (Gemini, Libra, Aquarius) = Brahmin; Water signs (Cancer, Scorpio, Pisces) = Shudra. However, some traditions assign Brahmin to Cancer, Leo, and Virgo differently. The key insight is that Varna measures spiritual leadership potential — not social status. A Brahmin-varna partner naturally provides spiritual guidance, while a Kshatriya provides protection and structure.",
            remedies = "If Varna is mismatched, practice spiritual activities together — meditation, prayer, philosophical discussions. This builds the spiritual bridge that Varna compatibility provides naturally. Respect each other's spiritual path without trying to change it.",
            modernRelevance = "In modern relationships, Varna compatibility reflects how partners align on values, purpose, and spiritual growth. A mismatch doesn't doom a relationship — it simply means the couple needs to consciously create shared spiritual practices."
        ),
        "Vasya" to KutaInterpretation(
            name = "Vasya",
            vedicName = "वश्य कुटा",
            maxPoints = 2,
            overview = "Vasya measures the degree of mutual control and influence between partners. It determines which partner naturally leads and which follows, based on the zodiac signs of both Moons. The ideal is a complementary dynamic where both partners feel comfortable with their roles.",
            goodDescription = "There is a natural magnetic control dynamic — one partner influences the other in a way that feels harmonious. The relationship flows with a natural leader-follower rhythm that both partners accept. This creates stability and reduces power struggles.",
            badDescription = "Neither partner naturally controls the other, or both try to lead simultaneously. This creates power struggles and constant negotiation over who makes decisions. The relationship may feel like a battle of wills rather than a partnership.",
            detailedAnalysis = "Vasya groups are based on animal/nature classifications: Chatushpad (quadrupeds) = Taurus, Capricorn; Manav (human) = Aries, Libra, Virgo; Jalachara (water creatures) = Cancer, Scorpio, Pisces; Vanachara (wild animals) = Leo; Keet (insects) = Gemini. Partners in the same Vasya group understand each other's nature instinctively. Cross-group compatibility depends on natural predator-prey or complementary dynamics.",
            remedies = "If Vasya is weak, establish clear roles and responsibilities early in the relationship. Practice decision-making together — take turns leading in different areas (one leads finances, the other leads social life). This creates the complementary dynamic naturally.",
            modernRelevance = "Vasya reflects power dynamics in modern relationships. A strong Vasya means natural role complementarity. A weak Vasya requires conscious communication about leadership, decision-making, and personal space."
        ),
        "Dina" to KutaInterpretation(
            name = "Dina",
            vedicName = "दिन कुटा",
            maxPoints = 3,
            overview = "Dina (also called Tara) measures day-to-day living compatibility. It checks whether the nakshatras of both Moons create a harmonious daily rhythm. This is one of the most practical kutas — it determines whether you can actually live together happily.",
            goodDescription = "Your daily rhythms are naturally synchronized. You wake up, eat, work, and rest in compatible patterns. Small daily habits don't annoy each other. The relationship feels easy and comfortable in everyday life — you naturally fall into a harmonious routine together.",
            badDescription = "Your daily rhythms clash. One partner is early-to-bed while the other is a night owl. One is neat while the other is messy. One needs silence in the morning while the other wants conversation. These small frictions accumulate over time and create daily stress.",
            detailedAnalysis = "Dina is calculated by counting nakshatras from {n1}'s Moon to {n2}'s Moon and dividing by 9. Remainders of 2, 4, 6, 8, or 0 are favorable. The logic is based on Tara Bala (lunar star balance) — certain nakshatra distances create natural harmony in daily activities. This kuta is particularly important for long-term cohabitation.",
            remedies = "If Dina is weak, establish daily routines together. Create shared morning/evening rituals. Compromise on living habits — one partner adjusts their schedule slightly, the other adjusts their habits. The goal is finding a middle rhythm that works for both.",
            modernRelevance = "Dina compatibility directly predicts whether you'll argue about dishes, laundry, sleep schedules, and daily habits. In modern cohabitation, this is one of the most practically important kutas."
        ),
        "Yoni" to KutaInterpretation(
            name = "Yoni",
            vedicName = "योनि कुटा",
            maxPoints = 4,
            overview = "Yoni measures sexual and physical compatibility based on the animal symbol of each partner's birth nakshatra. Each nakshatra is assigned one of 14 animals (with male/female polarity), and the compatibility between these animals determines physical harmony.",
            goodDescription = "Your sexual energies are naturally compatible. There is an instinctive understanding of each other's physical needs and desires. Intimacy feels natural, satisfying, and deeply connecting. The physical aspect of your relationship enhances your emotional bond.",
            badDescription = "Your sexual energies clash. What one partner desires physically doesn't align with the other's needs. Intimacy may feel forced, awkward, or unsatisfying. This doesn't mean the relationship is doomed — it means you need to communicate more openly about physical needs.",
            detailedAnalysis = "The 14 Yoni animals are: Horse, Elephant, Sheep, Serpent (male/female), Dog, Cat, Rat (male/female), Cow, Buffalo (male/female), Tiger (male/female), Hare (male/female), Monkey (male/female), Mongoose, Lion (male/female). Same animal with opposite gender = perfect match (4 points). Friendly animals score 3, neutral score 2, unfriendly score 1, hostile score 0. The Yoni matrix is a 14x14 compatibility grid.",
            remedies = "If Yoni is weak, prioritize open communication about physical desires. Learn each other's love languages. Consider couples therapy focused on physical intimacy. The physical connection can be cultivated through patience, understanding, and experimentation.",
            modernRelevance = "Yoni compatibility is often the most accurate predictor of sexual satisfaction in Vedic synastry. In modern relationships where physical compatibility matters, this kuta provides valuable insight."
        ),
        "Graha Maitram" to KutaInterpretation(
            name = "Graha Maitram",
            vedicName = "ग्रह मैत्री कुटा",
            maxPoints = 5,
            overview = "Graha Maitram measures mental and psychological compatibility based on the friendship between the lords of both Moon signs. It determines whether your minds naturally think alike or whether you approach problems from fundamentally different angles.",
            goodDescription = "Your minds are naturally aligned. You think similarly, communicate effortlessly, and understand each other's mental processes. Arguments are rare because you naturally see things from compatible perspectives. Mental harmony creates emotional peace.",
            badDescription = "Your minds work differently. You approach problems from opposite angles, misunderstand each other's intentions, and may feel like you're speaking different mental languages. This requires extra effort in communication and patience in understanding.",
            detailedAnalysis = "Graha Maitram is calculated by checking the friendship between the lords of both Moon signs. If both lords are friends (mutual friendship), it scores 5/5. If one is friend and the other neutral, it still scores well. If the lords are enemies, it scores poorly. The planetary friendship table: Sun friends with Moon, Mars, Jupiter; Moon friends with Sun, Mercury; Mars friends with Sun, Moon, Jupiter; Mercury friends with Sun, Venus; Jupiter friends with Sun, Moon, Mars; Venus friends with Mercury, Saturn; Saturn friends with Mercury, Venus.",
            remedies = "If Graha Maitram is weak, practice active listening. Before responding, repeat back what your partner said to confirm understanding. Schedule regular mental check-ins where you discuss your thought processes. Read the same books or take courses together to align your mental frameworks.",
            modernRelevance = "Graha Maitram predicts communication compatibility. In modern relationships where mental connection matters as much as physical, this kuta determines whether you'll have effortless conversations or constant misunderstandings."
        ),
        "Guna" to KutaInterpretation(
            name = "Gana",
            vedicName = "गण कुटा",
            maxPoints = 6,
            overview = "Gana measures temperament compatibility based on the nakshatra of each Moon. Each nakshatra belongs to one of three ganas: Deva (god-like, spiritual, gentle), Manushya (human, balanced, practical), or Rakshasa (demon-like, intense, transformative). Same gana = best compatibility.",
            goodDescription = "You share the same temperament and approach to life. You laugh at the same things, find the same activities enjoyable, and have similar energy levels. The relationship feels natural and comfortable because you're temperamentally aligned.",
            badDescription = "Your temperaments clash. One partner is intense and transformative (Rakshasa) while the other is gentle and spiritual (Deva). What one finds exciting, the other finds overwhelming. This requires significant adjustment and tolerance.",
            detailedAnalysis = "Gana assignments: Deva nakshatras = Ashwini, Mrigashira, Punarvasu, Pushya, Hasta, Swati, Anuradha, Shravana, Revati. Manushya nakshatras = Bharani, Rohini, Ardra, Uttara Phalguni, Chitra, Vishakha, Uttara Ashadha, Dhanishtha, Purva Bhadrapada. Rakshasa nakshatras = Krittika, Ashlesha, Magha, Purva Phalguni, Jyeshtha, Mula, Purva Ashadha, Shatabhisha, Uttara Bhadrapada. Deva-Manushya is acceptable; Deva-Rakshasa and Manushya-Rakshasa are challenging.",
            remedies = "If Gana is mismatched, find activities that bridge your temperaments. A Deva-Rakshasa pair might bond through intense spiritual practices (meditation retreats, yoga). A Manushya-Rakshasa pair might find balance through structured adventure (hiking, travel). The key is finding the overlap zone.",
            modernRelevance = "Gana compatibility predicts lifestyle compatibility. Do you want the same pace of life? Same social energy? Same approach to conflict? In modern relationships, temperament mismatch is often the #1 cause of friction."
        ),
        "Rasi Kuta" to KutaInterpretation(
            name = "Rasi Kuta",
            vedicName = "राशि कुटा",
            maxPoints = 7,
            overview = "Rasi Kuta is the most important kuta, measuring the fundamental compatibility of both Moon signs. It determines the overall direction of the relationship — whether the Moon signs support each other or create tension. This kuta carries the highest weight in Vedic marriage compatibility.",
            goodDescription = "Your Moon signs are in a naturally supportive relationship. You feel emotionally safe with each other, understand each other's moods instinctively, and provide what the other needs. The relationship has a solid emotional foundation that can weather storms.",
            badDescription = "Your Moon signs are in tension. You may feel emotionally disconnected, misunderstood, or like your needs are fundamentally different. This doesn't mean the relationship is impossible — it means you need to work harder to create emotional understanding.",
            detailedAnalysis = "Rasi Kuta is favorable when: both Moon signs are the same (1-1); {n1}'s sign is 12th from {n2}'s (12-2 relationship); the signs are in mutual 7th (7-7); or the lords of both signs are friends. The 12-2 and 7-7 relationships are particularly strong for marriage. Same-sign couples have deep understanding but may lack growth. The 7-7 relationship creates completion — you complete each other.",
            remedies = "If Rasi Kuta is weak, focus on emotional communication. Share your feelings daily. Create emotional safety by being vulnerable. Consider couples counseling to build emotional intelligence. The Moon represents emotions — understanding each other's emotional language is key.",
            modernRelevance = "Rasi Kuta predicts emotional compatibility — the foundation of any lasting relationship. In modern psychology terms, it measures attachment style compatibility and emotional intelligence alignment."
        ),
        "Nadi Kuta" to KutaInterpretation(
            name = "Nadi",
            vedicName = "नाड़ी कुटा",
            maxPoints = 8,
            overview = "Nadi is the most heavily weighted kuta, measuring nervous system compatibility. Each nakshatra belongs to one of three nadis: Vata (air/nervous), Pitta (fire/bile), or Kapha (earth/phlegm). Same nadi = worst compatibility (0 points); different nadis = best (8 points).",
            goodDescription = "Your nervous systems are compatible. You have similar stress responses, energy levels, and physical rhythms. When one partner is stressed, the other naturally provides the right type of support. Physical health in the relationship is strong.",
            badDescription = "You share the same nadi, creating nervous system overload. When both partners are stressed, the stress amplifies rather than balancing. You may experience similar health issues simultaneously, and the relationship can become a stress amplifier rather than a buffer.",
            detailedAnalysis = "Nadi assignments: Vata nakshatras = Ashwini, Ardra, Punarvasu, Uttara Phalguni, Hasta, Mula, Purva Bhadrapada. Pitta nakshatras = Bharani, Krittika, Pushya, Uttara Ashadha, Chitra, Vishakha, Dhanishtha. Kapha nakshatras = Rohini, Mrigashira, Ashlesha, Magha, Purva Phalguni, Anuradha, Jyeshtha, Swati, Shravana, Revati, Shatabhisha. Same nadi creates health and nervous system issues for the couple and their children.",
            remedies = "If Nadi is the same, this is the most serious kuta concern. The primary remedy is Ayurvedic balance — if both partners are Vata-type, they need grounding activities together (earth meditation, gardening, cooking). If both Pitta, they need cooling activities (swimming, nature walks, moon gazing). If both Kapha, they need stimulating activities (exercise, travel, new experiences). Consulting an Ayurvedic practitioner together can help.",
            modernRelevance = "Nadi compatibility directly predicts health compatibility. In modern terms, it measures nervous system compatibility — how your bodies handle stress together. Same-nadi couples may notice they get sick together or amplify each other's anxiety."
        ),
        "Mahendra" to KutaInterpretation(
            name = "Mahendra",
            vedicName = "महेन्द्र कुटा",
            maxPoints = 0,
            overview = "Mahendra is a bonus kuta (no points) that measures well-being and longevity of the marriage. It's based on counting nakshatras from {n1}'s Moon to {n2}'s Moon. If the count divided by 3 leaves a remainder of 1, it's favorable.",
            goodDescription = "The relationship promotes well-being and increases longevity. Both partners feel healthier, more energetic, and more optimistic because of the relationship. The marriage itself is a source of vitality and life force.",
            badDescription = "The relationship doesn't naturally promote well-being. This doesn't mean it causes harm — it simply means the health benefits of the relationship are neutral rather than positive.",
            detailedAnalysis = "Mahendra is favorable when the count of nakshatras from {n1} to {n2}, when divided by 3, leaves a remainder of 1. This creates a 1-4-7-10-13-16-19-22-25 pattern. The logic is based on the Thrihut count — a sacred Vedic numbering system that aligns with the natural harmony of the nakshatras.",
            remedies = "If Mahendra is unfavorable, focus on shared health activities — exercise together, eat healthy together, practice wellness routines as a couple. This creates the health-promoting dynamic that Mahendra provides naturally.",
            modernRelevance = "Mahendra predicts whether the relationship enhances or diminishes both partners' vitality. In modern terms, it measures whether you make each other healthier or more stressed."
        ),
        "Stree Deergha" to KutaInterpretation(
            name = "Stree Deergha",
            vedicName = "स्त्री दीर्घ कुटा",
            maxPoints = 0,
            overview = "Stree Deergha is a bonus kuta (no points) that specifically measures the well-being, longevity, and prosperity of one partner. It's favorable when the nakshatra count from {n1}'s Moon to {n2}'s Moon is 9 or more.",
            goodDescription = "The relationship will enjoy good health, prosperity, and longevity. The partnership particularly benefits one partner, creating a supportive environment for growth and well-being.",
            badDescription = "The nakshatra count is less than 9, which may indicate challenges for one partner's well-being. However, this is a bonus kuta and its effects are considered secondary to the main scored kutas.",
            detailedAnalysis = "Stree Deergha is calculated by counting nakshatras from {n1}'s Moon to {n2}'s Moon. If the count is 9 or more, it's favorable. The name literally means 'woman's longevity' — it traditionally protects one partner's interests in the marriage.",
            remedies = "If Stree Deergha is unfavorable, the other partner should make extra effort to support their health, happiness, and prosperity. Regular health checkups, financial security, and emotional support are important remedies.",
            modernRelevance = "In modern terms, Stree Deergha measures whether the relationship supports one partner's well-being and independence. A favorable Stree Deergha means the relationship empowers rather than diminishes that partner."
        ),
        "Rajju" to KutaInterpretation(
            name = "Rajju",
            vedicName = "रज्जु कुटा",
            maxPoints = 0,
            overview = "Rajju is a bonus kuta (no points) that measures the strength and duration of married life. It's based on the Pada (foot), Kati (waist), Udara (stomach), Kanta (neck), and Sira (head) divisions of the nakshatras. Same body part = very unfavorable.",
            goodDescription = "The nakshatras fall in different body-part groups, meaning the couple has diverse karmic influences. This supports a long, stable marriage with varied experiences and growth opportunities.",
            badDescription = "The nakshatras fall in the same body-part group, creating karmic vulnerability. Different body parts have different negative outcomes: Pada = wandering; Kati = poverty; Udara = children may suffer; Kanta = a partner may face early end; Sira = a partner's death is likely. This is considered one of the most serious negative indicators.",
            detailedAnalysis = "Rajju groups: Pada (foot) = Ashwini, Ashlesha, Jyeshtha, Mula, Revati. Kati (waist) = Bharani, Pushya, Anuradha, Uttara Bhadrapada. Udara (stomach) = Krittika, Uttara Phalguni, Vishakha, Purva Ashadha. Kanta (neck) = Rohini, Hasta, Swati, Dhanishtha. Sira (head) = Mrigashira, Magha, Purva Phalguni, Chitra, Uttara Ashadha, Shravana, Shatabhisha, Purva Bhadrapada.",
            remedies = "If Rajju is unfavorable, this is a serious concern that requires specific remedies. Traditional remedies include: performing specific pujas, wearing gemstones, and following astrological advice. The couple should avoid travel in the direction indicated by their Rajju body part during the early years of marriage.",
            modernRelevance = "Rajju predicts the longevity and stability of the marriage. In modern terms, it measures whether the relationship has the karmic support to last through life's challenges."
        ),
        "Vedha" to KutaInterpretation(
            name = "Vedha",
            vedicName = "वेध कुटा",
            maxPoints = 0,
            overview = "Vedha is a bonus kuta (no points) that checks for obstructing nakshatra pairs. Certain nakshatra combinations create 'vedha' (obstruction) that can block the positive effects of other kutas. It's based on specific nakshatra pairs that are inherently hostile.",
            goodDescription = "No obstructing nakshatra pair is found. The relationship is free from this particular type of karmic obstruction. All other kuta benefits can flow freely without being blocked.",
            badDescription = "An obstructing nakshatra pair is found. This creates a specific type of karmic interference that can block the positive effects of other kutas. The relationship may face obstacles that seem to come from external forces.",
            detailedAnalysis = "Vedha pairs: Ashwini-Shatabhisha, Bharani-Revati, Krittika-Ashwini, Rohini-Bharani, Mrigashira-Krittika, Ardra-Rohini, Punarvasu-Mrigashira, Pushya-Ardra, Ashlesha-Punarvasu, Magha-Pushya, Purva Phalguni-Ashlesha, Uttara Phalguni-Magha, Hasta-Purva Phalguni, Chitra-Uttara Phalguni, Swati-Hasta, Vishakha-Chitra, Anuradha-Swati, Jyeshtha-Vishakha, Mula-Anuradha, Purva Ashadha-Jyeshtha, Uttara Ashadha-Mula, Shravana-Purva Ashadha, Dhanishtha-Uttara Ashadha, Shatabhisha-Shravana, Purva Bhadrapada-Dhanishtha, Uttara Bhadrapada-Shatabhisha, Revati-Purva Bhadrapada.",
            remedies = "If Vedha is present, specific remedies include performing Rudra Abhishek puja, wearing the appropriate gemstone for the obstructing planet, and following the advice of a qualified Vedic astrologer. The obstruction can be weakened through spiritual practices and charitable acts.",
            modernRelevance = "Vedha represents external obstacles to the relationship — in-laws, career demands, health issues, or life circumstances that interfere with the marriage. Awareness of vedha helps couples prepare for and navigate external challenges."
        ),
        "Kuja Dosa" to KutaInterpretation(
            name = "Kuja Dosa",
            vedicName = "कुज दोष",
            maxPoints = 0,
            overview = "Kuja Dosa (Mars affliction) checks whether Mars is positioned in the 1st, 2nd, 4th, 7th, 8th, or 12th house from the Lagna in either chart. If Mars afflicts one partner more than the other, it can create health, financial, or relationship issues. Equal dosha in both charts is acceptable.",
            goodDescription = "Mars dosha is balanced between both charts. Either both partners have equal dosha (canceling each other's effects) or neither has significant dosha. The relationship is free from Mars-related conflicts and health issues.",
            badDescription = "One partner has significantly more Mars dosha than the other. This can create health problems, financial losses, or relationship conflicts — particularly for the less-dosha partner. The traditional remedy is marrying someone with equal dosha.",
            detailedAnalysis = "Mars dosha is created by Mars in houses 1, 2, 4, 7, 8, or 12 from Lagna. Severity depends on Mars' sign dignity (debilitated = less dosha, exalted = more dosha) and house position (7th and 8th = most severe). Other dosha-creating planets include Saturn, Rahu, Ketu, and Sun in certain positions. The scoring system considers Mars' sign relationship to the house, with exalted Mars creating the most dosha.",
            remedies = "If one partner has more dosha, traditional remedies include: performing Kuja Dosha nivarana puja, wearing coral (moonga) gemstone, observing Mars-specific fasting, and performing charitable acts on Tuesdays. The couple should also avoid Mars-antardasha periods for major decisions.",
            modernRelevance = "Kuja Dosa predicts conflict potential in the relationship. In modern terms, it measures aggression, anger management, and health risks. Equal dosha means both partners have similar intensity — they can handle each other's fire."
        ),
        "Lagna & 7th House" to KutaInterpretation(
            name = "Lagna & 7th House",
            vedicName = "लग्न व सप्तम भाव कुटा",
            maxPoints = 0,
            overview = "This bonus kuta checks special combinations between the Lagna (Ascendant) and 7th house of both charts. It looks for favorable planetary exchanges or aspects that strengthen the partnership axis beyond what the Moon-based kutas measure.",
            goodDescription = "Special favorable combinations exist between the Lagna and 7th house of both charts. These create additional support for the marriage that goes beyond the standard kuta calculations. The relationship benefits from these cosmic blessings.",
            badDescription = "No special favorable combinations are found between the Lagna and 7th house. This is neutral — it doesn't indicate problems, just the absence of additional blessings.",
            detailedAnalysis = "This kuta checks for: mutual aspects between Lagna lords, Lagna lord in 7th house or vice versa, exchange between 1st and 7th house lords, benefic planets in 7th house from Lagna, and other special combinations described in BPHS chapters on marriage compatibility.",
            remedies = "If this kuta is unfavorable, focus on strengthening the partnership axis through couples practices: regular date nights, shared goals, and mutual respect for each other's individual identity (Lagna) and partnership needs (7th house).",
            modernRelevance = "In modern terms, this kuta measures whether the couple's fundamental identities (Lagna) and partnership styles (7th house) are compatible. It's about whether you respect each other's individuality while building a shared life."
        ),
        "Bad Constellations" to KutaInterpretation(
            name = "Bad Constellations",
            vedicName = "पाप नक्षत्र कुटा",
            maxPoints = 0,
            overview = "This bonus kuta checks whether either partner's Moon falls in a 'bad' nakshatra pada (quarter) that can cause specific harm to family members. Certain nakshatra-quarters are traditionally associated with causing death or harm to specific relatives.",
            goodDescription = "No evil nakshatra is found in either person's chart. The relationship is free from these specific karmic afflictions that could harm family members.",
            badDescription = "An evil nakshatra pada is present. Depending on the specific nakshatra and quarter, it can cause harm to a parent-in-law, a partner's mother, a partner's elder sibling, or a partner's younger sibling. This requires specific remedies.",
            detailedAnalysis = "Bad constellation assignments: Moola 1st pada = danger to a parent-in-law; Ashlesha 1st pada = danger to a partner's mother; Jyeshta 1st pada = danger to a partner's elder sibling; Vishakha 4th pada = danger to a partner's younger sibling. These are based on the nakshatra's deity associations and karmic patterns.",
            remedies = "If bad constellations are present, specific pujas and rituals should be performed before marriage. The couple should visit the specific temple associated with the nakshatra deity and perform remedial ceremonies. Wearing the appropriate gemstone and performing charitable acts on the nakshatra's ruling planet day are also recommended.",
            modernRelevance = "In modern interpretation, 'bad constellations' represent specific karmic patterns that can create health or safety concerns for family members. Awareness allows for preventive measures and conscious awareness."
        ),
        "Sex Energy" to KutaInterpretation(
            name = "Sex Energy",
            vedicName = "काम कुटा",
            maxPoints = 0,
            overview = "This bonus kuta checks whether the sexual energy levels of both partners are compatible. It's based on which planets occupy the 7th house — Mars and Venus create 'strong sex' energy, while Mercury and Jupiter create 'under-sexed' energy. Mismatched energy creates problems.",
            goodDescription = "Both partners have compatible sexual energy levels. Either both are strongly-sexed (Mars/Venus in 7th), both are moderately-sexed, or both are under-sexed. The key is matching energy levels, not high or low specifically.",
            badDescription = "Sexual energy levels are mismatched. One partner is strongly-sexed while the other is under-sexed. This creates frustration for the stronger partner and pressure for the weaker partner. Communication and compromise become essential.",
            detailedAnalysis = "Sex energy assessment: If Mars or Venus is in the 7th house = Strong Sex energy. If Mercury or Jupiter is in the 7th house = Under-Sexed energy. If both are present = neutral. The scoring: Strong-Strong = Good; Under-Under = Good; Strong-Under = Bad; Under-Strong = Bad; any other combination = Neutral.",
            remedies = "If sex energy is mismatched, open communication about physical needs is essential. Consider couples intimacy counseling. Understand that sexual compatibility can be cultivated through patience, understanding, and willingness to meet each other halfway. Focus on emotional intimacy as a bridge to physical harmony.",
            modernRelevance = "In modern relationships, sexual compatibility is important but not deterministic. Mismatched sex energy requires communication and compromise — skills that can be learned and strengthened over time."
        )
    )

    fun getInterpretation(criterionName: String): KutaInterpretation? {
        return interpretations[criterionName]
    }

    fun getAllInterpretations(): Map<String, KutaInterpretation> = interpretations.toMap()

    fun getDetailedAnalysis(criterionName: String): String {
        return interpretations[criterionName]?.detailedAnalysis ?: ""
    }

    fun getRemedies(criterionName: String): String {
        return interpretations[criterionName]?.remedies ?: ""
    }

    fun getModernRelevance(criterionName: String): String {
        return interpretations[criterionName]?.modernRelevance ?: ""
    }
}
