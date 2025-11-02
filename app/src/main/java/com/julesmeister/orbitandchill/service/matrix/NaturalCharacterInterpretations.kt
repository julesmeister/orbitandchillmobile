package com.julesmeister.orbitandchill.service.matrix

/**
 * Natural Character (Position A) - Day of Birth Energy
 * Your authentic self when no one's watching
 */
object NaturalCharacterInterpretations {

    fun getInterpretation(arcana: Int): String {
        return when (arcana) {
            1 -> "You're a natural-born leader who doesn't wait for permission. When everyone's overthinking, you're already taking action. Your vibe? 'I got this.' Just remember: not everyone moves at your speed, and that's okay."

            2 -> "You're the friend who remembers everyone's coffee order and somehow knows what people need before they do. Your superpower is reading the room and creating harmony. Just don't lose yourself trying to keep everyone happy."

            3 -> "You light up every room you enter. People are drawn to your creative energy and enthusiasm like moths to a flame. Life's your canvas, and you're here to paint it bright. Pro tip: finish what you start before jumping to the next exciting thing."

            4 -> "You're the rock everyone leans on. Stable, reliable, and secretly running the show from behind the scenes. You build empires one careful step at a time. Warning: being too responsible can be exhausting. Let loose sometimes!"

            5 -> "Change is your middle name. You're that person who's always trying new restaurants, learning new skills, and keeping life interesting. Boredom? Never heard of her. Just remember: some things are worth sticking with."

            6 -> "You're a love magnet. Whether it's romance, friendship, or that perfect aesthetically-pleasing latte, you appreciate beauty in all forms. Your heart is your compass. Challenge: learn when to choose yourself first."

            7 -> "You see what others miss. While everyone's focused on the surface, you're already three layers deep, asking the real questions. Your mind is your superpower. Just remember to come up for air and join the world sometimes."

            8 -> "Power player energy. You're not just playing the game—you're rewriting the rules. Ambitious, strategic, and unstoppable when you set your mind to something. Keep it real: true power includes knowing when to step back."

            9 -> "You're the wise soul everyone turns to for advice. Your perspective? Sky-high. You see the bigger picture when everyone else is stuck in the details. Remember: it's okay to care about the small stuff too."

            10 -> "Life's a wheel, and you know it. You adapt, evolve, and somehow always land on your feet. Change doesn't scare you—it excites you. Your vibe: 'Plot twist? Bring it on.' Just don't forget to enjoy the stability when it comes."

            11 -> "You play by your own rules and somehow make it work. Fairness and truth matter more to you than fitting in. You're the person who calls out the elephant in the room. Hero move: remember that diplomacy can be just as powerful as honesty."

            12 -> "You're the perspective-shifter. When everyone's running in circles, you pause, flip the script, and find the solution no one else saw. Your secret? You know that sometimes the answer is in the surrender, not the struggle."

            13 -> "Transformation is your jam. You're not afraid of endings because you know they're just beginnings in disguise. Other people fear change; you embrace it like an old friend. Remember: not everything needs to be revolutionized. Some things are good as they are."

            14 -> "Balance is your superpower. You mix work and play, logic and emotion, pizza and salad (okay, maybe mostly pizza). You know that life isn't either/or—it's both/and. Just don't get stuck in the middle trying to please everyone."

            15 -> "You're magnetic and you know it. There's something about you that draws people in, even when you're not trying. You understand desire, temptation, and the power of a really good story. Keep it real: make sure you're not selling your soul for the aesthetic."

            16 -> "You're the phoenix—built different. When life knocks you down, you come back stronger, wiser, and somehow even more yourself. Change doesn't break you; it reveals you. Pro tip: not everything needs to be burned to the ground. Sometimes a small edit works too."

            17 -> "Hope is your thing. Even when things look impossible, you can see the silver lining, the potential, the way forward. You inspire people just by being you. Reality check: it's okay to acknowledge when things actually suck before finding the lesson."

            18 -> "Your intuition is scary-good. You sense things before they happen, understand vibes instantly, and trust your gut even when logic says otherwise. Your dreams? Probably prophetic. Challenge: the real world matters too, not just the spiritual realm."

            19 -> "You're pure sunshine energy. Success, joy, and confidence just radiate from you. When you walk into a room, things brighten up. You're here to shine and help others do the same. Remember: even the sun sets sometimes, and that's okay."

            20 -> "You're the final boss of self-awareness. You've done the work, faced your shadows, and come out the other side knowing exactly who you are. Rebirth is your specialty. Keep growing: there's always another level to unlock."

            21 -> "You've got it all together—or at least you're really good at making it look that way. Success, achievement, and making dreams real? That's your everyday. You're proof that wishes can come true. Just make sure you're chasing YOUR dreams, not someone else's."

            22 -> "You're the wild card—unpredictable, spontaneous, and living life on your own terms. Some call it reckless; you call it freedom. You trust the universe has your back. Heads up: a little planning never hurt nobody. But keep that beautiful spontaneity alive."

            else -> "You bring a unique energy that's all your own. Trust your instincts—they know what's up."
        }
    }

    fun getKeywords(arcana: Int): List<String> {
        return when (arcana) {
            1 -> listOf("Born Leader", "Action Taker", "Confident AF", "Gets Stuff Done")
            2 -> listOf("The Peacemaker", "Intuitive", "Supportive Queen", "Emotional Intelligence")
            3 -> listOf("Creative Soul", "Life of the Party", "Expressive", "Joy Bringer")
            4 -> listOf("The Foundation", "Reliable", "Boss Energy", "Strategic Mind")
            5 -> listOf("Adventure Seeker", "Change Agent", "Freedom Lover", "Always Learning")
            6 -> listOf("Heart-Centered", "Relationship Expert", "Beauty Lover", "Harmonizer")
            7 -> listOf("Deep Thinker", "Truth Seeker", "Wisdom Keeper", "Spiritual Explorer")
            8 -> listOf("Power Player", "Ambitious", "Authority Figure", "Game Changer")
            9 -> listOf("The Sage", "Compassionate", "Big Picture Thinker", "Teacher Energy")
            10 -> listOf("Adaptable", "Lucky", "Change Master", "Destiny's Favorite")
            11 -> listOf("Truth Warrior", "Fair Player", "Rule Breaker", "Justice Seeker")
            12 -> listOf("Perspective Shifter", "Surrender Expert", "Patience Pro", "Wise Pause")
            13 -> listOf("Transformation Queen", "Phoenix Energy", "Change Catalyst", "Rebirth Expert")
            14 -> listOf("Balance Master", "Moderate Vibes", "Patient Soul", "Harmony Creator")
            15 -> listOf("Magnetic", "Passionate", "Temptation Boss", "Material World Queen")
            16 -> listOf("Breakthrough Energy", "Phoenix Rising", "Change Warrior", "Tower Moment Pro")
            17 -> listOf("Hope Dealer", "Dreamer", "Visionary", "Inspiring AF")
            18 -> listOf("Psychic Vibes", "Intuitive Queen", "Dream Interpreter", "Mystery Lover")
            19 -> listOf("Sunshine Energy", "Success Magnet", "Confidence King", "Joy Radiator")
            20 -> listOf("Awakened", "Reborn", "Self-Aware", "Evolution Expert")
            21 -> listOf("Achievement Unlocked", "Success Story", "Dream Manifestor", "Complete Package")
            22 -> listOf("Free Spirit", "Spontaneous", "Trust Fall Expert", "Wild Card")
            else -> listOf("Unique", "Authentic", "One of a Kind", "Special Energy")
        }
    }
}
