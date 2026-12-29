package com.example.data.seed.bulk

import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType

object BulkGrowthAndFriends {
    private fun pg(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "personal_growth", sub, topic, mood, type, depth, bulkAllPartners, text, followUp)

    private fun fr(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "friendship", sub, topic, mood, type, depth, bulkFriendPartners, text, followUp)

    val growthQuestions: List<QuestionItem> = listOf(
        pg("bp_01", "self_awareness", "Self-Awareness", Mood.DEEP, QuestionType.REFLECTION, DepthLevel.DEEP, "What emotion hits you fastest when you feel ignored?", "What do you usually do next?"),
        pg("bp_02", "self_awareness", "Self-Awareness", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What part of your personality gets stronger when you're tired or stressed?", "How do you warn people around you?"),
        pg("bp_03", "self_awareness", "Self-Awareness", Mood.THOUGHT_PROVOKING, QuestionType.REFLECTION, DepthLevel.MEDIUM, "Do you feel prouder when people praise your effort or your natural talent?", "Why does that difference matter?"),
        pg("bp_04", "self_awareness", "Self-Awareness", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What triggers instant peace in your chest after a noisy day?", "How often do you give yourself that?"),
        pg("bp_05", "self_awareness", "Self-Awareness", Mood.DIRECT, QuestionType.OPEN, DepthLevel.DEEP, "Where in your life are you giving way more energy than you're getting back?", "What keeps you stuck there?"),
        pg("bp_06", "self_awareness", "Self-Awareness", Mood.THOUGHT_PROVOKING, QuestionType.REFLECTION, DepthLevel.MEDIUM, "What story about yourself did you outgrow this year?", "What new story feels truer now?"),
        pg("bp_07", "self_awareness", "Self-Awareness", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.LIGHT, "Are you a morning thinker, an afternoon doer, or a midnight dreamer?", "When do your best choices happen?"),
        pg("bp_08", "self_awareness", "Self-Awareness", Mood.DEEP, QuestionType.REFLECTION, DepthLevel.DEEP, "When you feel empty even though life looks 'fine,' what is usually missing?", "What refills you fastest?"),
        pg("bp_09", "mistakes", "Mistakes", Mood.DIRECT, QuestionType.EXPERIENCE, DepthLevel.MEDIUM, "What expensive mistake taught you something no book ever could?", "Would you warn your younger self or let them learn?"),
        pg("bp_10", "mistakes", "Mistakes", Mood.PERSONAL, QuestionType.EXPERIENCE, DepthLevel.DEEP, "When did you trust the wrong person—and ignore the warning signs?", "What red flag do you spot instantly now?"),
        pg("bp_11", "mistakes", "Mistakes", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Why is forgiving yourself often harder than forgiving somebody else?", "What mistake are you still dragging around?"),
        pg("bp_12", "mistakes", "Mistakes", Mood.DIRECT, QuestionType.EXPERIENCE, DepthLevel.MEDIUM, "What bad habit did you swear you'd drop three years ago—that's still hanging on?", "What actually breaks it?"),
        pg("bp_13", "mistakes", "Mistakes", Mood.EMOTIONAL, QuestionType.EXPERIENCE, DepthLevel.DEEP, "When did failing at something actually protect you from a worse outcome?", "How long did it take to see that?"),
        pg("bp_14", "mistakes", "Mistakes", Mood.PERSONAL, QuestionType.EXPERIENCE, DepthLevel.MEDIUM, "What opportunity did you miss purely because you hesitated too long?", "Do you decide faster now?"),
        pg("bp_15", "mistakes", "Mistakes", Mood.DEEP, QuestionType.REFLECTION, DepthLevel.DEEP, "How do you bounce back after embarrassing yourself publicly?", "What helps you stop replaying it?"),
        pg("bp_16", "mistakes", "Mistakes", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Which apology do you still owe someone—or owe yourself?", "What's stopping you from saying it?"),
        pg("bp_17", "ambition", "Ambition", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What big goal secretly scares you enough that you don't tell everyone about it?", "What tiny step proves you're serious?"),
        pg("bp_18", "ambition", "Ambition", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "Are you chasing a dream you actually want, or one designed to impress people?", "How can you tell?"),
        pg("bp_19", "ambition", "Ambition", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What skill would change your whole life if you spent thirty minutes a day on it?", "When could you start?"),
        pg("bp_20", "ambition", "Ambition", Mood.CHALLENGING, QuestionType.OPEN, DepthLevel.MEDIUM, "What comfortable thing do you need to sacrifice to hit your next level?", "Are you actually willing?"),
        pg("bp_21", "ambition", "Ambition", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.DEEP, "Five years from now, what kind of ordinary day would make you say 'I made it'?", "What does your morning look like?"),
        pg("bp_22", "ambition", "Ambition", Mood.INTELLECTUAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Does talent beat obsession, or does showing up daily beat both?", "Where have you seen proof?"),
        pg("bp_23", "ambition", "Ambition", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Who pushes you higher just by how boldly they live?", "And who quietly makes you shrink?"),
        pg("bp_24", "ambition", "Ambition", Mood.DEEP, QuestionType.REFLECTION, DepthLevel.DEEP, "If money and applause vanished tomorrow, what project would you still build?", "Why does that excite you?"),
        pg("bp_25", "habits", "Habits", Mood.DIRECT, QuestionType.OPEN, DepthLevel.LIGHT, "What is the first habit that slips whenever your week gets chaotic?", "How do you get back on track fast?"),
        pg("bp_26", "habits", "Habits", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What tiny ten-minute habit improved your mood way more than you expected?", "Do you still stick to it?"),
        pg("bp_27", "habits", "Habits", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What productive thing do you pretend to be planning while actually wasting an hour?", "Classic stall tactic?"),
        pg("bp_28", "habits", "Habits", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "How does your physical room or desk reflect your headspace right now?", "Does cleaning reset your brain?"),
        pg("bp_29", "habits", "Habits", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "What drains your willpower faster than people realize?", "How do you guard your best hours?"),
        pg("bp_30", "habits", "Habits", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "What routine helps you stop overthinking at night?", "Does it work on hard weeks too?"),
        pg("bp_31", "habits", "Habits", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Who you spend Friday nights with: is it pushing you forward or pulling you back?", "What shift would help most?"),
        pg("bp_32", "habits", "Habits", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What book, podcast, or person changed one daily habit for good?", "What line stuck with you?"),
        pg("bp_33", "fears", "Fears", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "Are you more afraid of failing loudly or succeeding and changing?", "Which fear hides better?"),
        pg("bp_34", "fears", "Fears", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.DEEP, "What fear runs quietly underneath your perfectionism?", "What happens if you ship it messy?"),
        pg("bp_35", "fears", "Fears", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What hard phone call or conversation have you delayed out of pure fear?", "What's the worst realistic outcome?"),
        pg("bp_36", "fears", "Fears", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "When was the last time you felt truly brave—even with shaking hands?", "Who noticed?"),
        pg("bp_37", "fears", "Fears", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "What would you try tomorrow if you knew nobody would judge or mock you?", "What makes opinions feel so heavy?"),
        pg("bp_38", "fears", "Fears", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What childhood fear still shows up in an adult costume today?", "How do you calm it down?"),
        pg("bp_39", "fears", "Fears", Mood.CHALLENGING, QuestionType.OPEN, DepthLevel.DEEP, "Are you more scared of being completely alone or trapped with the wrong people?", "How do you avoid both?"),
        pg("bp_40", "fears", "Fears", Mood.DEEP, QuestionType.REFLECTION, DepthLevel.MEDIUM, "When did courage feel quieter than people think?", "What gave you strength?"),
        pg("bp_41", "self_awareness", "Self-Awareness", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What praise makes you awkward because you struggle to believe it?", "Why do you brush it off?"),
        pg("bp_42", "ambition", "Ambition", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "What version of peace are you protecting right now?", "Who threatens that peace most?")
    )

    val friendshipQuestions: List<QuestionItem> = listOf(
        fr("bf_01", "real_friends", "Friendship", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "What moment proves a friend is truly ride-or-die instead of just fun on weekends?", "Who has passed that test for you?"),
        fr("bf_02", "real_friends", "Friendship", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What friend can you go three months without texting and pick right back up with zero guilt?", "What makes that bond rare?"),
        fr("bf_03", "real_friends", "Friendship", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Who in your life celebrates your wins without a drop of envy?", "How do you show them the same?"),
        fr("bf_04", "real_friends", "Friendship", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What is the dumbest adventure you and a friend somehow survived?", "Would you do it again?"),
        fr("bf_05", "real_friends", "Friendship", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How many people can you honestly call at 2 AM during a crisis?", "Would they call you too?"),
        fr("bf_06", "real_friends", "Friendship", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What kind of friend are you when someone is grieving—fixer, listener, or comic relief?", "Which kind do you need yourself?"),
        fr("bf_07", "real_friends", "Friendship", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Can a friend outgrow you without anyone doing anything wrong?", "How do you let go with grace?"),
        fr("bf_08", "real_friends", "Friendship", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What inside joke makes you and your best friend crack up instantly?", "Can you even explain it to outsiders?"),
        fr("bf_09", "real_friends", "Friendship", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What do you secretly wish your friends understood better about your life right now?", "Have you tried telling them?"),
        fr("bf_10", "real_friends", "Friendship", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Are you better at making brand-new friends or keeping old ones alive?", "Which one feels harder right now?"),
        fr("bf_11", "betrayal", "Betrayal", Mood.DIRECT, QuestionType.EXPERIENCE, DepthLevel.DEEP, "What hurts worse: a partner cheating or a best friend stabbing you behind your back?", "Why does friend betrayal hit so hard?"),
        fr("bf_12", "betrayal", "Betrayal", Mood.RESPECTFUL_HARD, QuestionType.EXPERIENCE, DepthLevel.DEEP, "When did a friend tell a secret you trusted them with?", "Did they ever admit it?"),
        fr("bf_13", "betrayal", "Betrayal", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "If a friend stays silent when people trash-talk you in a room, are they still your friend?", "What do you expect them to do?"),
        fr("bf_14", "betrayal", "Betrayal", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.DEEP, "Can a friendship survive borrowing big money—or is lending always a trap?", "What rule protects both people?"),
        fr("bf_15", "betrayal", "Betrayal", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "What quiet sign tells you a friend secretly competes with you?", "Have you ever caught it mid-conversation?"),
        fr("bf_16", "betrayal", "Betrayal", Mood.DIRECT, QuestionType.DECISION, DepthLevel.MEDIUM, "If your friend dates your ex without asking, are they cut off forever?", "Does the time gap change it?"),
        fr("bf_17", "betrayal", "Betrayal", Mood.EMOTIONAL, QuestionType.EXPERIENCE, DepthLevel.DEEP, "What friendship ended in a way you still don't have closure on?", "What question would you ask them?"),
        fr("bf_18", "betrayal", "Betrayal", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Have you ever caught yourself gossiping about a friend you actually love?", "What made you stop—or not stop?"),
        fr("bf_19", "betrayal", "Betrayal", Mood.CHALLENGING, QuestionType.OPEN, DepthLevel.DEEP, "Should you confront a fake friend directly or just quietly shrink their access?", "Which brings more peace?"),
        fr("bf_20", "betrayal", "Betrayal", Mood.PERSONAL, QuestionType.REFLECTION, DepthLevel.MEDIUM, "When did you realize you were always the one texting first?", "What happened when you stopped?"),
        fr("bf_21", "boundaries", "Boundaries", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What habit from a friend drives you crazy—and you haven't said anything yet?", "How long before it blows up?"),
        fr("bf_22", "boundaries", "Boundaries", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you find it easy to say 'I don't have energy to hang out tonight' without inventing an excuse?", "Why do people feel guilty resting?"),
        fr("bf_23", "boundaries", "Boundaries", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "When does being a supportive friend quietly turn into being their unpaid therapist?", "How do you draw the line kindly?"),
        fr("bf_24", "boundaries", "Boundaries", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What topic or joke is permanently off-limits in your friendships?", "How do you handle someone who crosses it?"),
        fr("bf_25", "boundaries", "Boundaries", Mood.CHALLENGING, QuestionType.OPEN, DepthLevel.MEDIUM, "If a friend only calls when they need a favor or to vent, how long do you keep answering?", "Have you ever confronted one?"),
        fr("bf_26", "boundaries", "Boundaries", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Should close friends be blunt enough to tell you you're dating the wrong person?", "Would you actually listen?"),
        fr("bf_27", "boundaries", "Boundaries", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How much of your relationship problems should your best friends actually hear?", "Does venting poison how they see your partner?"),
        fr("bf_28", "boundaries", "Boundaries", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "Is it rude to leave a group chat that won't stop blowing up your phone?", "Do you mute silently or announce it?"),
        fr("bf_29", "boundaries", "Boundaries", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What makes a friend 'high maintenance' to you?", "Do you bring any high-maintenance habits yourself?"),
        fr("bf_30", "boundaries", "Boundaries", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "How do you stay friends with someone whose lifestyle is heading somewhere unhealthy?", "Where does loyalty stop?"),
        fr("bf_31", "social_life", "Social Life", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What's your role in the friend group—planner, driver, chaos starter, or quiet observer?", "Does the group fall apart without you?"),
        fr("bf_32", "social_life", "Social Life", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "How long can you last at a loud party before planning your escape?", "Do you say bye to everyone or vanish?"),
        fr("bf_33", "social_life", "Social Life", Mood.DIRECT, QuestionType.OPEN, DepthLevel.LIGHT, "What makes a stranger immediately likable in the first two minutes?", "And what puts you instantly on guard?"),
        fr("bf_34", "social_life", "Social Life", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What is the worst group trip disaster you've lived through?", "Are you all still friends?"),
        fr("bf_35", "social_life", "Social Life", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Why is making real friends after age twenty-five so weirdly hard?", "What actually worked for you?"),
        fr("bf_36", "social_life", "Social Life", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What's your ideal hangout—deep talk over coffee, wild game night, or doing nothing together?", "What food makes it complete?"),
        fr("bf_37", "social_life", "Social Life", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Have you ever kept a friend around mainly because you share history, not joy?", "How did it finally shift?"),
        fr("bf_38", "social_life", "Social Life", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Who in your circle takes the longest to reply—and still expects instant replies back?", "Be honest: is it you?"),
        fr("bf_39", "social_life", "Social Life", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "When do you feel loneliest—alone at home or sitting in a crowd that doesn't really know you?", "What cures that fastest?"),
        fr("bf_40", "social_life", "Social Life", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What compliment from a friend still warms you up months later?", "Did they know how much it mattered?"),
        fr("bf_41", "real_friends", "Friendship", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What truth would a true friend tell you even if it makes you mad for a week?", "Have you ever thanked them later?"),
        fr("bf_42", "social_life", "Social Life", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What's one rule every friend group should sign before splitting a dinner bill?", "Who always orders the steak and claims 'just a bite'?")
    )
}
