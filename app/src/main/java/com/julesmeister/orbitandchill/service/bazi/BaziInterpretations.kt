package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.*

object BaziInterpretations {

    fun getWesternMappingExplanation(): String {
        return "In Western astrology terms: Day Master = Sun sign (core identity), Year Pillar = North Node (ancestral legacy), Month Pillar = Moon sign (upbringing), Hour Pillar = Rising sign (how others perceive you)"
    }

    fun getDayMasterInterpretation(dayMaster: String, element: Element): String {
        val westernComparison = when (element) {
            Element.WOOD -> "Like Aries and Leo Fire signs, you shine with dynamic energy."
            Element.FIRE -> "Like Sagittarius and Leo, you're a natural performer and leader."
            Element.EARTH -> "Like Taurus and Virgo, you create stability and lasting value."
            Element.METAL -> "Like Capricorn and Aquarius, you're structured and goal-driven."
            Element.WATER -> "Like Cancer and Scorpio, you're emotionally intelligent and intuitive."
        }
        
        val base = when (element) {
            Element.WOOD -> "As a Wood Day Master ($dayMaster), you are growth-oriented, ambitious, and creative. You have strong leadership potential and thrive when pursuing new ventures."
            Element.FIRE -> "As a Fire Day Master ($dayMaster), you are enthusiastic, charismatic, and expressive. You naturally attract attention and inspire others."
            Element.EARTH -> "As an Earth Day Master ($dayMaster), you are stable, reliable, and nurturing. You provide solid ground for others and excel at building lasting structures."
            Element.METAL -> "As a Metal Day Master ($dayMaster), you are decisive, structured, and goal-oriented. You have a natural talent for organizing and refining systems."
            Element.WATER -> "As a Water Day Master ($dayMaster), you are adaptable, intuitive, and wise. You flow with circumstances while maintaining inner clarity."
        }
        
        return "$base $westernComparison"
    }

    fun getPillarWesternMapping(
        yearPillar: Pillar,
        monthPillar: Pillar,
        dayPillar: Pillar,
        hourPillar: Pillar
    ): String {
        val yearBranch = yearPillar.branch.name
        val monthBranch = monthPillar.branch.name
        val hourBranch = hourPillar.branch.name
        
        val yearWestern = when (yearBranch) {
            "ZI" -> "North Node (karmic direction), Dragon energy"
            "CHOU" -> "Saturn influence (structure, legacy), Ox reliability"
            "YIN" -> "North Node in Aries (pioneering spirit), Tiger drive"
            "MAO" -> "Venus/Taurus influence (values, Rabbit grace)"
            "CHEN" -> "Mars in Taurus (Dragon ambition, grounded power)"
            "SI" -> "Mercury in Virgo ( Snake precision, perfectionism)"
            "WU" -> "Jupiter in Sagittarius (Horse expansive energy)"
            "WEI" -> "Venus in Libra (Goat diplomacy, beauty)"
            "SHEN" -> "Mercury in Gemini (Monkey versatility)"
            "YOU" -> "Venus in Taurus (Rooster refined values)"
            "XU" -> "Jupiter in Sagittarius (Dog loyalty, truth)"
            "HAI" -> "Neptune/Pisces (Pig intuition, spirituality)"
            else -> "North Node influence"
        }
        
        val monthWestern = when (monthBranch) {
            "ZI" -> "Moon in Cancer (nurturing, family-oriented)"
            "CHOU" -> "Moon in Taurus (stable emotions, Ox steadiness)"
            "YIN" -> "Moon in Aries (quick reactions, Tiger energy)"
            "MAO" -> "Moon in Taurus (Rabbit comfort, aesthetic)"
            "CHEN" -> "Moon in Taurus (Dragon power, material focus)"
            "SI" -> "Moon in Virgo (critical, service-oriented)"
            "WU" -> "Moon in Sagittarius (Horse freedom, philosophy)"
            "WEI" -> "Moon in Libra (Goat harmony, relationships)"
            "SHEN" -> "Moon in Gemini (Monkey communication, dual)"
            "YOU" -> "Moon in Taurus (Rooster values, perfection)"
            "XU" -> "Moon in Sagittarius (Dog truth, travel)"
            "HAI" -> "Moon in Pisces (Pig dreams, compassion)"
            else -> "Moon in Cancer"
        }
        
        val hourWestern = when (hourBranch) {
            "ZI" -> "Rising in Cancer (caring first impression, Rat charm)"
            "CHOU" -> "Rising in Taurus (reliable appearance, Ox grounded)"
            "YIN" -> "Rising in Aries (bold first impression, Tiger energy)"
            "MAO" -> "Rising in Taurus (gentle appearance, Rabbit grace)"
            "CHEN" -> "Rising in Taurus (powerful presence, Dragon)"
            "SI" -> "Rising in Virgo (service-minded, Snake detail)"
            "WU" -> "Rising in Sagittarius (adventurous, Horse optimism)"
            "WEI" -> "Rising in Libra (diplomatic, Goat harmony)"
            "SHEN" -> "Rising in Gemini (versatile, Monkey communication)"
            "YOU" -> "Rising in Taurus (refined, Rooster elegance)"
            "XU" -> "Rising in Sagittarius (truth-seeking, Dog integrity)"
            "HAI" -> "Rising in Pisces (mysterious, Pig compassion)"
            else -> "Rising in Cancer"
        }
        
        return "Year (Ancestral): $yearWestern | Month (Family): $monthWestern | Hour (Public Face): $hourWestern"
    }

    fun getElementBalanceInterpretation(elementCounts: Map<Element, Int>, dominant: Element?, weak: Element?): String {
        if (dominant == null || weak == null) return "Your elements are relatively balanced."
        
        val total = elementCounts.values.sum()
        val dominantCount = elementCounts[dominant] ?: 0
        val weakCount = elementCounts[weak] ?: 0
        val dominantPercent = (dominantCount * 100) / total
        val weakPercent = (weakCount * 100) / total
        
        return when {
            dominantPercent > 40 -> "Your ${dominant.name.lowercase()} energy is very strong ($dominantPercent%). ${
                when (dominant) {
                    Element.WOOD -> "You're a natural leader and initiator. Watch for impatience."
                    Element.FIRE -> "You shine brightly and inspire others. Guard against burnout."
                    Element.EARTH -> "You create stability and structure. Watch for rigidity."
                    Element.METAL -> "You bring order and justice. Watch for being too critical."
                    Element.WATER -> "You're wise and adaptable. Watch for becoming too passive."
                }
            }"
            weakPercent > 30 -> "Your ${weak.name.lowercase()} energy is notably weak ($weakPercent%). ${
                when (weak) {
                    Element.WOOD -> "Consider developing more flexibility and patience."
                    Element.FIRE -> "Work on expressing your emotions and enthusiasm."
                    Element.EARTH -> "Focus on building stability in your life."
                    Element.METAL -> "Work on decision-making and setting boundaries."
                    Element.WATER -> "Develop your intuition and emotional awareness."
                }
            }"
            else -> "Your elements are relatively balanced. You have the flexibility to adapt to different situations."
        }
    }

    fun getCareerInterpretation(element: Element, dominant: Element?, weak: Element?): String {
        val careerBase = when (element) {
            Element.WOOD -> "Leadership roles, entrepreneurship, creative industries, green businesses, development projects"
            Element.FIRE -> "Entertainment, hospitality, teaching, public speaking, anything with public visibility"
            Element.EARTH -> "Management, real estate, agriculture, construction, finance, admin roles"
            Element.METAL -> "Law, engineering, surgery, finance, military, government, quality control"
            Element.WATER -> "Counseling, research, diplomacy, trading, logistics, anything involving fluids"
        }
        
        val advice = when (dominant) {
            Element.WOOD -> " Use your natural leadership to advance. Start new projects rather than maintaining existing ones."
            Element.FIRE -> " Your charisma will help - focus on roles where you can shine publicly."
            Element.EARTH -> " Build long-term career stability. You excel when creating lasting structures."
            Element.METAL -> " Seek positions with clear structure and advancement potential."
            Element.WATER -> " Follow your intuition - it will guide you to the right career path."
            else -> " Focus on developing your natural talents."
        }
        
        return "Strong careers: $careerBase. $advice"
    }

    fun getRelationshipsInterpretation(element: Element): String {
        return when (element) {
            Element.WOOD -> "You need a partner who respects your independence and growth. You can be competitive in relationships - work on compromise."
            Element.FIRE -> "You bring warmth and passion to relationships. You thrive with partners who appreciate your expressiveness. Guard against being too demanding."
            Element.EARTH -> "You seek stability and loyalty in relationships. You naturally nurture and support your partner. Be careful not to become too controlling."
            Element.METAL -> "You value honesty and fairness in relationships. You set clear boundaries and expect the same. Your analytical nature helps you see patterns."
            Element.WATER -> "You adapt to your partner's needs while maintaining your own center. Your emotional intelligence is a strength. Guard against being too flexible."
        }
    }

    fun getHealthInterpretation(dominant: Element?, weak: Element?): String {
        val strongOrgans = when (dominant) {
            Element.WOOD -> "Liver and tendons - Your wood energy supports these areas."
            Element.FIRE -> "Heart and small intestine - Your fire energy strengthens circulation."
            Element.EARTH -> "Spleen and stomach - Your earth energy supports digestion."
            Element.METAL -> "Lungs and large intestine - Your metal energy strengthens respiration."
            Element.WATER -> "Kidneys and bladder - Your water energy supports filtration."
            else -> "General good health."
        }
        
        val weakAreas = when (weak) {
            Element.WOOD -> "Pay attention to liver health - avoid excess alcohol and fatty foods."
            Element.FIRE -> "Watch your heart health - manage stress and avoid overheating."
            Element.EARTH -> "Support your digestion - eat regular meals and avoid overwork."
            Element.METAL -> "Protect your lungs - avoid smoke and pollutants."
            Element.WATER -> "Support kidney function - stay hydrated and avoid excess salt."
            else -> "Maintain general healthy habits."
        }
        
        return "$strongOrgans $weakAreas"
    }

    fun getCharacterTraits(yearPillar: Pillar, monthPillar: Pillar, dayPillar: Pillar, hourPillar: Pillar): String {
        val yearTraits = when (yearPillar.branch) {
            Branch.ZI -> "Adapts quickly, opportunistic, innovative"
            Branch.CHOU -> "Reliable, practical, patient, detail-oriented"
            Branch.YIN -> "Confident, ambitious, risk-taking, leadership"
            Branch.MAO -> "Gentle, artistic, detail-focused, aesthetic"
            Branch.CHEN -> "Confident, ambitious, dramatic, authoritative"
            Branch.SI -> "Intelligent, elegant, critical, perfectionist"
            Branch.WU -> "Extroverted, enthusiastic, competitive, bold"
            Branch.WEI -> "Creative, nurturing, tradition-loving, protective"
            Branch.SHEN -> "Analytical, versatile, witty, eloquent"
            Branch.YOU -> "Perfectionist, detail-oriented, artistic, critical"
            Branch.XU -> "Reliable, honest, humorous, community-minded"
            Branch.HAI -> "Adaptable, intuitive, charitable, dreamy"
            else -> "Versatile and adaptable"
        }
        
        val hourTraits = when (hourPillar.branch) {
            Branch.ZI -> "Quick-witted, adaptable, works independently"
            Branch.CHOU -> "Persistent, conservative, prefers routine"
            Branch.YIN -> "Pioneering spirit, quick decisions, leadership"
            Branch.MAO -> "Artistic, gentle, prefers peaceful environments"
            Branch.CHEN -> "Ambitious, seeks recognition, dramatic"
            Branch.SI -> "Detail-oriented, analytical, critical mind"
            Branch.WU -> "Enthusiastic, enjoys attention, competitive"
            Branch.WEI -> "Nurturing, family-oriented, traditional"
            Branch.SHEN -> "Curious, communicative, enjoys travel"
            Branch.YOU -> "Detail-focused, artistic, self-critical"
            Branch.XU -> "Loyal, enjoys helping others, humorous"
            Branch.HAI -> "Compassionate, imaginative, spiritually inclined"
            else -> "Flexible and adaptive"
        }
        
        return "Year Branch (foundation): $yearTraits. Hour Branch (expression): $hourTraits."
    }

    fun getLifePurpose(dayMasterElement: Element, season: String): String {
        return when (dayMasterElement) {
            Element.WOOD -> "Your purpose involves growth, leadership, and creating new paths. You are here to help others expand their potential and bring new ideas into the world. Consider mentoring, entrepreneurship, or any role that involves starting things."
            Element.FIRE -> "Your purpose is to illuminate, inspire, and bring warmth to others. You shine to show others the way. Consider teaching, performing, leadership, or any role that puts you in the spotlight helping others find their light."
            Element.EARTH -> "Your purpose centers on stability, nurturing, and building lasting foundations. You are here to create security for yourself and others. Consider building businesses, caring for family, agriculture, or roles that provide stability."
            Element.METAL -> "Your purpose involves bringing order, justice, and clarity. You refine and improve systems. Consider law, engineering, medicine, management, or any role that requires precision and fairness."
            Element.WATER -> "Your purpose is to bring wisdom, flow, and adaptation. You help others navigate change. Consider counseling, research, diplomacy, spiritual teaching, or any role involving guidance through transitions."
        }
    }

    fun getTalentsGifts(dayPillar: Pillar, hourPillar: Pillar): String {
        val dayElement = dayPillar.stemElement
        val hourElement = hourPillar.stemElement
        
        val talents = mutableListOf<String>()
        
        talents.add(
            when (dayElement) {
                Element.WOOD -> "Natural leadership, entrepreneurship, creative vision, growth mindset"
                Element.FIRE -> "Charisma, communication, performance, teaching, motivation"
                Element.EARTH -> "Stability, management, nurturing, building, planning"
                Element.METAL -> "Organization, justice, precision, engineering, structure"
                Element.WATER -> "Wisdom, intuition, adaptation, counseling, research"
            }
        )
        
        talents.add(
            when (hourElement) {
                Element.WOOD -> "Quick learner, enjoys starting new projects, flexible thinking"
                Element.FIRE -> "Expressive, inspiring others, enjoys being center of attention"
                Element.EARTH -> "Reliable, practical problem-solving, creates lasting results"
                Element.METAL -> "Strategic planning, attention to quality, fair decision-making"
                Element.WATER -> "Emotional intelligence, intuitive understanding, creative solutions"
            }
        )
        
        return "Day Pillar (core): ${talents[0]}. Hour Pillar (hidden): ${talents[1]}."
    }

    fun getTenGodsRelationship(stemElement: Element, dayMasterElement: Element): String {
        val relationship = getTenGodsType(stemElement, dayMasterElement)
        return when (relationship) {
            "Direct" -> "You have Direct Resource support - this element helps you accomplish goals."
            "Indirect" -> "You have Indirect Resource support - subtle help from unexpected sources."
            "Output" -> "You are an Output type - you express yourself through this element."
            "Control" -> "You have Control energy - this element can challenge you to grow."
            "Consume" -> "This element consumes your energy - manage it carefully."
            "Wealth" -> "You have Wealth energy - this pillar relates to material success."
            else -> "This pillar interacts dynamically with your Day Master."
        }
    }
    
    private fun getTenGodsType(stem: Element, dayMaster: Element): String {
        val cycle = mapOf(
            Element.WOOD to listOf(Element.FIRE, Element.EARTH, Element.WATER, Element.METAL, Element.WOOD),
            Element.FIRE to listOf(Element.EARTH, Element.METAL, Element.WOOD, Element.WATER, Element.FIRE),
            Element.EARTH to listOf(Element.METAL, Element.WATER, Element.FIRE, Element.WOOD, Element.EARTH),
            Element.METAL to listOf(Element.WATER, Element.WOOD, Element.EARTH, Element.FIRE, Element.METAL),
            Element.WATER to listOf(Element.WOOD, Element.FIRE, Element.METAL, Element.EARTH, Element.WATER)
        )
        
        val dayMasterIndex = cycle.keys.toList().indexOf(dayMaster)
        val stemIndex = cycle.keys.toList().indexOf(stem)
        if (dayMasterIndex < 0 || stemIndex < 0) return "Dynamic"
        
        val cycleOrder = cycle[dayMaster] ?: return "Dynamic"
        val position = cycleOrder.indexOf(stem)
        
        return when (position) {
            0 -> "Direct"
            1 -> "Output"
            2 -> "Control"
            3 -> "Wealth"
            4 -> "Consume"
            else -> "Dynamic"
        }
    }

    fun getLifeStageGuidance(currentAge: Int, dayMasterElement: Element): String {
        val stage = when {
            currentAge < 17 -> "Foundational"
            currentAge < 33 -> "Building"
            currentAge < 49 -> "Peak"
            else -> "Wisdom"
        }
        
        val stageGuidance = when (stage) {
            "Foundational" -> when (dayMasterElement) {
                Element.WOOD -> "Focus on education and developing your natural leadership. Start your first projects but don't rush to commit. Build a foundation."
                Element.FIRE -> "Express yourself through creative activities. Join teams where you can shine. Build social confidence."
                Element.EARTH -> "Establish routines and stability. Focus on academics or practical skills. Create healthy habits."
                Element.METAL -> "Learn structure and discipline. Join organized activities. Start developing your analytical mind."
                Element.WATER -> "Develop emotional intelligence. Journal and reflect. Trust your intuition even when young."
            }
            "Building" -> when (dayMasterElement) {
                Element.WOOD -> "Start your own projects or advance in your career. Take leadership roles. Build your network."
                Element.FIRE -> "Find your public voice. Start teaching or performing. Build your personal brand."
                Element.EARTH -> "Build your career and relationships. Create stability. Focus on long-term investments."
                Element.METAL -> "Establish yourself professionally. Seek advancement. Build your reputation."
                Element.WATER -> "Find your calling through exploration. Trust gut feelings in career choices. Travel and learn."
            }
            "Peak" -> when (dayMasterElement) {
                Element.WOOD -> "Lead major initiatives. Mentor others. Leave your legacy. Your experience is valuable."
                Element.FIRE -> "Your wisdom shines. Write, teach, speak. Guide the next generation."
                Element.EARTH -> "Enjoy the stability you've built. Focus on legacy. Secure your future."
                Element.METAL -> "Refine your craft. Achieve mastery. Lead with wisdom and experience."
                Element.WATER -> "Share your deep knowledge. Guide others. Your intuition is most reliable now."
            }
            "Wisdom" -> when (dayMasterElement) {
                Element.WOOD -> "Focus on giving back. Write your story. Mentor the young. Let go of control."
                Element.FIRE -> "Share your light freely. Your experience lights the way for others."
                Element.EARTH -> "Enjoy family and roots. Your stability supports others. Be a rock for loved ones."
                Element.METAL -> "Offer wisdom to those who seek it. Your clarity helps others see clearly."
                Element.WATER -> "Trust your deep wisdom. Share insights from your journey. Your intuition is prophecy."
            }
            else -> "Focus on personal growth."
        }
        
        val ageRange = when (stage) {
            "Foundational" -> "0-16"
            "Building" -> "17-32"
            "Peak" -> "33-48"
            "Wisdom" -> "49+"
            else -> "all"
        }
        
        return "Life Stage: $stage (ages $ageRange). $stageGuidance"
    }

    fun getActionableAdvice(dayMasterElement: Element, dominant: Element?, weak: Element?): ActionableAdvice {
        val strengths = when (dayMasterElement) {
            Element.WOOD -> "START things - your energy is in initiation. Don't wait for perfect conditions."
            Element.FIRE -> "SHARE your light - speak up, perform, teach. Your energy is meant to be seen."
            Element.EARTH -> "BUILD things - create stable structures, relationships, investments. Think long-term."
            Element.METAL -> "DECIDE quickly - your energy supports clear choices. Don't hesitate or overthink."
            Element.WATER -> "TRUST your flow - adapt, pivot, go with the current. Don't force outcomes."
        }
        
        val avoidItems = when (dayMasterElement) {
            Element.WOOD -> listOf("Impatience", "Starting too many projects", "Burning out before finishing")
            Element.FIRE -> listOf("Burnout from overextending", "Oversharing", "Seeking too much external validation")
            Element.EARTH -> listOf("Being too rigid", "Resisting change", "Staying in bad situations too long")
            Element.METAL -> listOf("Being too critical", "Holding grudges", "Emotional detachment from loved ones")
            Element.WATER -> listOf("Being too passive", "Over-adapting to others", "Losing your center in relationships")
        }
        
        val development = when (weak) {
            Element.WOOD -> "Patience and follow-through. Start fewer things, finish more."
            Element.FIRE -> "Emotional depth and listening. Let others speak more."
            Element.EARTH -> "Flexibility and spontaneity. Add adventure to your routine."
            Element.METAL -> "Emotional warmth. Balance logic with feeling."
            Element.WATER -> "Boundaries and saying no. Protect your energy."
            else -> "Balance across all elements."
        }
        
        return ActionableAdvice(
            strength = strengths,
            avoidItems = avoidItems,
            develop = development
        )
    }
}