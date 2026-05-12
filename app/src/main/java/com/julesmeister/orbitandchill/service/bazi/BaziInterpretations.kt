package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.*

/**
 * Bazi Interpretation Service
 * Contains all interpretation methods for Bazi analysis
 */
object BaziInterpretations {

    fun getDayMasterInterpretation(dayMaster: String, element: Element): String {
        return when (element) {
            Element.WOOD -> "As a Wood Day Master ($dayMaster), you are growth-oriented, ambitious, and creative. You have strong leadership potential and thrive when pursuing new ventures."
            Element.FIRE -> "As a Fire Day Master ($dayMaster), you are enthusiastic, charismatic, and expressive. You naturally attract attention and inspire others."
            Element.EARTH -> "As an Earth Day Master ($dayMaster), you are stable, reliable, and nurturing. You provide solid ground for others and excel at building lasting structures."
            Element.METAL -> "As a Metal Day Master ($dayMaster), you are decisive, structured, and goal-oriented. You have a natural talent for organizing and refining systems."
            Element.WATER -> "As a Water Day Master ($dayMaster), you are adaptable, intuitive, and wise. You flow with circumstances while maintaining inner clarity."
        }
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
            Element.WOOD -> "Your purpose involves growth, leadership, and creating new paths. You are here to help others expand their potential."
            Element.FIRE -> "Your purpose is to illuminate, inspire, and bring warmth to others. You shine to show others the way."
            Element.EARTH -> "Your purpose centers on stability, nurturing, and building lasting foundations. You are here to create security for others."
            Element.METAL -> "Your purpose involves bringing order, justice, and clarity. You refine and improve systems."
            Element.WATER -> "Your purpose is to bring wisdom, flow, and adaptation. You help others navigate change."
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
}