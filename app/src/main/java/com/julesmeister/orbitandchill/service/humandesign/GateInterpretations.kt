package com.julesmeister.orbitandchill.service.humandesign

/**
 * Brief keyword/theme for each of the 64 Human Design gates.
 * Used to make the Planetary Imprint section beginner-friendly.
 */
object GateInterpretations {

    data class GateInfo(val name: String, val theme: String, val advice: String)

    fun getGateInfo(gate: Int): GateInfo = GATES[gate] ?: GateInfo("Gate $gate", "A unique energy in your design.", "Explore how this gate shows up in your daily life.")

    private val GATES = mapOf(
        1 to GateInfo("Self-Expression", "The creative power to express your unique identity.", "Trust your creative impulses — your originality inspires others when you share it authentically."),
        2 to GateInfo("Direction of Self", "An inner compass that knows the right direction.", "You don't need to figure out where to go — your body will pull you toward the right path when you relax."),
        3 to GateInfo("Ordering", "The energy to bring new things into form through trial and error.", "Embrace the messy beginning of new ventures. Innovation requires mutation — things won't be perfect at first."),
        4 to GateInfo("Formulization", "Mental answers seeking the right questions.", "Your logical mind constantly formulates answers — but wait for someone to ask before sharing your mental solutions."),
        5 to GateInfo("Fixed Rhythms", "A natural attunement to universal patterns and timing.", "Honor your natural rhythms. When you eat, sleep, and work in your own flow, everything falls into place."),
        6 to GateInfo("Friction", "Emotional depth that creates intimacy through vulnerability.", "Your emotional walls serve a purpose — they protect you until the right moment to open up. Trust your timing."),
        7 to GateInfo("The Role of the Self", "The energy of democratic leadership through example.", "You lead by showing the way, not by forcing direction. When invited, your guidance transforms groups."),
        8 to GateInfo("Contribution", "Making a creative contribution that inspires others.", "Your unique expression matters. When you contribute authentically, you naturally become a role model."),
        9 to GateInfo("Focus", "The power of concentrated attention on details.", "Your ability to focus deeply on small things builds mastery. Don't scatter your attention — depth is your gift."),
        10 to GateInfo("Treading", "Self-love and behavior that comes from knowing yourself.", "The more you accept yourself exactly as you are, the more naturally aligned your behavior becomes."),
        11 to GateInfo("Peace", "A stream of ideas and stimulating concepts.", "You're full of ideas — but they're meant to be shared as inspiration, not necessarily acted on by you personally."),
        12 to GateInfo("Caution", "The voice that carries deep emotional truth when the timing is right.", "Don't force your message. When your mood is right and the audience is receptive, your words land powerfully."),
        13 to GateInfo("The Listener", "The ability to hear and hold others' stories.", "You're a natural witness. People confide in you because you truly listen. Share their stories only when the time is right."),
        14 to GateInfo("Power Skills", "The fuel to empower yourself and others through resources.", "You have the energy to manage and direct resources. Your power lies in fueling what you truly love doing."),
        15 to GateInfo("Extremes", "Love of humanity expressed through natural rhythms.", "You swing between extremes — that's your design. Your diverse flow of energy connects you to all kinds of people."),
        16 to GateInfo("Skills", "Enthusiasm and selective mastery of skills.", "Your enthusiasm is contagious but selective. Master what genuinely excites you rather than spreading thin."),
        17 to GateInfo("Opinions", "Logical opinions that organize understanding.", "You see logical patterns others miss. Share your opinions when asked — unsolicited logic can feel like criticism."),
        18 to GateInfo("Correction", "The drive to improve and perfect patterns.", "Your eye for what's wrong is a gift when invited. Challenge authority constructively — your corrections heal systems."),
        19 to GateInfo("Wanting", "Sensitivity to the needs of the community.", "You feel what people and groups need before they express it. Use this sensitivity to advocate, not to people-please."),
        20 to GateInfo("The Now", "Present-moment awareness expressed through action.", "You're most powerful when you're fully in the now. Overthinking pulls you out of your natural existential awareness."),
        21 to GateInfo("Hunter/Huntress", "The willpower to control resources and environment.", "You need to be in charge of your own domain. When you control your material world, your willpower flows naturally."),
        22 to GateInfo("Openness", "Emotional grace that listens before speaking.", "Your social warmth opens doors — but only when your emotional wave is clear. In low moods, retreat rather than react."),
        23 to GateInfo("Assimilation", "Translating inner knowing into words others can understand.", "You have unique insights that can sound bizarre at first. Wait for the right moment — then your genius lands."),
        24 to GateInfo("Rationalization", "The mental process of returning to understand.", "Your mind circles back to ideas repeatedly. This isn't overthinking — it's your way of reaching deeper understanding."),
        25 to GateInfo("Innocence", "The spirit of universal love and acceptance.", "Your natural innocence and acceptance of life is healing to others. Don't let the world harden your open heart."),
        26 to GateInfo("The Taming Power", "The ability to sell, persuade, and transmit truth.", "You can convince anyone of anything — use this power for what's genuinely valuable, not just what sells."),
        27 to GateInfo("Nourishment", "The caring instinct to nurture and protect.", "You're driven to care for others. Make sure you're nourishing yourself first — empty cups can't pour."),
        28 to GateInfo("The Game Player", "The courage to risk everything for meaning.", "You need to feel that life is worth living. Without purpose, you struggle. With it, you're fearless."),
        29 to GateInfo("Saying Yes", "The commitment to see experiences through to the end.", "When your body says yes, you're all in. The challenge is waiting for the right thing to commit to."),
        30 to GateInfo("Feelings", "The fire of desire and emotional depth.", "Your intense feelings fuel new experiences. Don't suppress desire — it's your compass pointing toward growth."),
        31 to GateInfo("Influence", "Natural democratic leadership through earned authority.", "People naturally look to you for direction. Lead by influence and invitation, never by force."),
        32 to GateInfo("Continuity", "The instinct to recognize what will endure.", "You can sense what's sustainable and what will fail. Trust your instinctive nose for lasting value."),
        33 to GateInfo("Privacy", "The power of retreat and sharing wisdom from experience.", "You need time alone to process. When you re-emerge, you carry wisdom that only reflection can produce."),
        34 to GateInfo("Power", "Pure sacral power available in response.", "You have enormous energy — but only for what your gut responds to. Forced action drains you; response energizes you."),
        35 to GateInfo("Change", "The hunger for new experiences and adventures.", "You're meant to taste everything life offers. Boredom is your enemy — follow what creates emotional depth."),
        36 to GateInfo("Crisis", "Emotional inexperience seeking depth through new territory.", "You're drawn to situations you're not ready for — and that's the point. Growth happens at your emotional edge."),
        37 to GateInfo("Friendship", "The warmth of community and belonging.", "Your gift is creating family — biological or chosen. You thrive in environments where giving and receiving are balanced."),
        38 to GateInfo("The Fighter", "The stubborn drive to find individual purpose.", "You fight for what matters to you. This stubbornness is a feature, not a bug — it keeps you on your path."),
        39 to GateInfo("Provocation", "The spirit that provokes others into emotional truth.", "Your mere presence can stir people up. This isn't your problem — you're a catalyst for others' emotional honesty."),
        40 to GateInfo("Aloneness", "The need for solitude to restore willpower.", "You give a lot in community — but you absolutely need time alone to recharge. Protect your solitude fiercely."),
        41 to GateInfo("Decrease", "The imagination that starts new emotional cycles.", "You're a dreamer — every new desire begins a cycle. Not every fantasy needs to be acted on, but each one teaches you."),
        42 to GateInfo("Increase", "The energy to finish what was started and harvest results.", "You bring things to completion. Your satisfaction comes from seeing cycles through to their natural end."),
        43 to GateInfo("Insight", "Sudden inner knowing that breaks through old patterns.", "Your breakthroughs come as sudden flashes. They can sound crazy to others — wait for the right ears."),
        44 to GateInfo("Coming to Meet", "Pattern recognition rooted in memory and instinct.", "You sense whether something or someone will work out based on deep pattern memory. Trust that instinct."),
        45 to GateInfo("Gathering Together", "The natural authority to manage and distribute resources.", "You're the one people look to for material guidance. Your natural kingdom is wherever resources need managing."),
        46 to GateInfo("Determination", "Being in the right place at the right time through the body.", "Your body is your guide. When you follow physical sensations rather than mental plans, serendipity finds you."),
        47 to GateInfo("Realization", "The aha moment when abstract understanding becomes clear.", "Your realizations come in their own time — you can't force insight. When clarity arrives, it's profound."),
        48 to GateInfo("Depth", "The fear of inadequacy that drives deep mastery.", "You may never feel ready — but you know more than you think. Your depth is your gift when you trust it."),
        49 to GateInfo("Revolution", "The emotional power to accept or reject for the community.", "You sense when relationships and agreements need to change. Your revolutions are necessary, not destructive."),
        50 to GateInfo("Values", "The guardian of community values and responsibility.", "You carry a deep sense of right and wrong for the group. Your values protect what matters most."),
        51 to GateInfo("Shock", "The competitive spirit that awakens others through disruption.", "You're a lightning bolt — your presence shocks people into new awareness. Embrace your competitive edge."),
        52 to GateInfo("Stillness", "The ability to sit still and concentrate under pressure.", "Your superpower is focus under pressure. While others panic, you find clarity in stillness."),
        53 to GateInfo("Development", "The pressure to start new things and new cycles.", "You feel constant pressure to begin. Channel this into starting what your body responds to, not just anything."),
        54 to GateInfo("Ambition", "The drive to rise and transform through material achievement.", "Your ambition is fuel for transformation. Rise through genuine effort and the right connections."),
        55 to GateInfo("Spirit", "Emotional abundance and the creative muse.", "Your moods are your creative engine. In high spirits, you channel pure inspiration. Honor both your highs and lows."),
        56 to GateInfo("Stimulation", "The storyteller who makes ideas come alive.", "You bring concepts to life through narrative. Your stories stimulate and inspire — share them freely."),
        57 to GateInfo("Intuition", "Gentle intuitive clarity in the present moment.", "Your intuition whispers once and won't repeat. Learn to catch that first quiet knowing before your mind overrides it."),
        58 to GateInfo("Vitality", "The joyful drive to improve and perfect life.", "Your zest for life is contagious. You're here to make things better — and enjoy the process of improvement."),
        59 to GateInfo("Sexuality", "The power to break down barriers for intimacy and creation.", "You dissolve walls between people. This creative/sexual energy is powerful — use it consciously in your relationships."),
        60 to GateInfo("Limitation", "The acceptance of limitation as the seed of innovation.", "Constraints fuel your creativity. When you accept what you can't change, mutations and breakthroughs happen naturally."),
        61 to GateInfo("Mystery", "The pressure to know the unknowable.", "You're drawn to life's deepest mysteries. You won't find all the answers — but the seeking itself transforms you."),
        62 to GateInfo("Details", "The ability to name and articulate precise details.", "You turn concepts into words. Your precision with language helps others understand complex ideas."),
        63 to GateInfo("After Completion", "Logical doubt that questions whether something is true.", "Your doubt is healthy skepticism, not pessimism. Question everything — your logic serves truth."),
        64 to GateInfo("Before Completion", "The mental pressure to make sense of the past.", "Your mind replays memories seeking meaning. This isn't rumination — it's your way of finding patterns in experience.")
    )
}
