package com.julesmeister.orbitandchill.ui.components.transit.themes

import com.julesmeister.orbitandchill.service.HouseThemesService

/**
 * Data class for actionable insights
 */
data class ActionableInsight(val icon: String, val text: String)

/**
 * Generate actionable insights based on theme activation
 */
fun getActionableInsights(activation: HouseThemesService.ThemeActivation): List<ActionableInsight> {
    if (activation.totalAspects == 0) return emptyList()

    val insights = mutableListOf<ActionableInsight>()
    val isPositive = activation.score > 0
    val isNegative = activation.score < 0

    when (activation.theme) {
        HouseThemesService.LifeTheme.IDENTITY -> {
            if (isPositive) {
                insights.add(ActionableInsight("✨", "Express your authentic self confidently"))
                insights.add(ActionableInsight("💫", "Your personal presence and charisma shine"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Reflect on self-image and identity"))
                insights.add(ActionableInsight("💭", "Be patient with self-discovery process"))
            }
        }
        HouseThemesService.LifeTheme.FINANCES -> {
            if (isPositive) {
                insights.add(ActionableInsight("💡", "Good time for financial planning and investments"))
                insights.add(ActionableInsight("💰", "Income opportunities and value alignment favored"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Review budgets and avoid major purchases"))
                insights.add(ActionableInsight("🔍", "Be mindful of spending habits"))
            }
        }
        HouseThemesService.LifeTheme.COMMUNICATION -> {
            if (isPositive) {
                insights.add(ActionableInsight("📖", "Excellent time for learning and communication"))
                insights.add(ActionableInsight("🗣️", "Mental clarity and expression are enhanced"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Double-check communications and agreements"))
                insights.add(ActionableInsight("🤔", "Be patient with misunderstandings"))
            }
        }
        HouseThemesService.LifeTheme.HOME_FAMILY -> {
            if (isPositive) {
                insights.add(ActionableInsight("🏡", "Great time for home improvements or family gatherings"))
                insights.add(ActionableInsight("💚", "Emotional security and domestic harmony favored"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Address family tensions with patience"))
                insights.add(ActionableInsight("🌱", "Focus on emotional security and boundaries"))
            }
        }
        HouseThemesService.LifeTheme.CREATIVITY_ROMANCE -> {
            if (isPositive) {
                insights.add(ActionableInsight("🎨", "Express yourself creatively - inspiration flows easily"))
                insights.add(ActionableInsight("💕", "Romance and joy are highlighted"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Be mindful in romantic situations"))
                insights.add(ActionableInsight("🎭", "Channel creative blocks into new perspectives"))
            }
        }
        HouseThemesService.LifeTheme.HEALTH_WORK -> {
            if (isPositive) {
                insights.add(ActionableInsight("💪", "Establish healthy routines and habits"))
                insights.add(ActionableInsight("⚙️", "Work productivity and efficiency are enhanced"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Prioritize self-care and stress management"))
                insights.add(ActionableInsight("🧘", "Balance work demands with rest"))
            }
        }
        HouseThemesService.LifeTheme.RELATIONSHIPS -> {
            if (isPositive) {
                insights.add(ActionableInsight("💑", "Strengthen partnerships through cooperation"))
                insights.add(ActionableInsight("🤝", "One-on-one connections and contracts are favored"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Work on compromise and communication"))
                insights.add(ActionableInsight("🔧", "Address partnership issues with honesty"))
            }
        }
        HouseThemesService.LifeTheme.TRANSFORMATION -> {
            if (isPositive) {
                insights.add(ActionableInsight("🦋", "Embrace deep personal transformation"))
                insights.add(ActionableInsight("🌟", "Release what no longer serves you"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Be gentle with yourself during intense changes"))
                insights.add(ActionableInsight("🙏", "Seek support for emotional healing"))
            }
        }
        HouseThemesService.LifeTheme.EXPANSION -> {
            if (isPositive) {
                insights.add(ActionableInsight("🚀", "Pursue growth opportunities and new horizons"))
                insights.add(ActionableInsight("✈️", "Travel and educational pursuits are favored"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Avoid overextending yourself"))
                insights.add(ActionableInsight("🎯", "Focus expansion efforts strategically"))
            }
        }
        HouseThemesService.LifeTheme.CAREER -> {
            if (isPositive) {
                insights.add(ActionableInsight("🏆", "Career advancement opportunities arise"))
                insights.add(ActionableInsight("👔", "Public recognition and achievement are favored"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Navigate professional challenges with patience"))
                insights.add(ActionableInsight("📊", "Reassess career goals and strategies"))
            }
        }
        HouseThemesService.LifeTheme.COMMUNITY -> {
            if (isPositive) {
                insights.add(ActionableInsight("🤝", "Community involvement brings rewards"))
                insights.add(ActionableInsight("🌟", "Friendships and social connections flourish"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Navigate group dynamics carefully"))
                insights.add(ActionableInsight("💭", "Reassess hopes and long-term goals"))
            }
        }
        HouseThemesService.LifeTheme.SPIRITUALITY -> {
            if (isPositive) {
                insights.add(ActionableInsight("🌙", "Deep spiritual insights and healing available"))
                insights.add(ActionableInsight("🧘", "Embrace solitude and inner work"))
            } else if (isNegative) {
                insights.add(ActionableInsight("⚠️", "Address hidden issues gently"))
                insights.add(ActionableInsight("🙏", "Seek guidance for subconscious patterns"))
            }
        }
    }

    return insights
}