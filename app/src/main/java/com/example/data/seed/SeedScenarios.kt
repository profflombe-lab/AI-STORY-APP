package com.example.data.seed

import com.example.data.model.Mood
import com.example.data.model.ScenarioItem

object SeedScenarios {

    val scenarios: List<ScenarioItem> = listOf(
        ScenarioItem(
            id = "sc_01",
            title = "The Hidden Messages",
            area = "Cheating & Trust",
            description = "Your partner has started hiding their phone when you walk in. One night a sweet message pops up from someone they said was 'just a coworker'.",
            mainQuestion = "What would you say first—and how would you keep the talk honest instead of explosive?",
            followUps = listOf(
                "Would you ask to see the chat or ask them to explain in their own words?",
                "What answer would make you stay and work through it?",
                "At what point does secrecy count as betrayal?"
            ),
            perspectives = listOf(
                "Partner A feels hurt and tricked, not just by the text, but by the hiding.",
                "Partner B might feel scared of a fight and chose silence, which made things worse.",
                "A calm friend might say: judge the pattern and honesty, not one scary second."
            ),
            mood = Mood.RESPECTFUL_HARD
        ),
        ScenarioItem(
            id = "sc_02",
            title = "The Big Secret Purchase",
            area = "Money & Couples",
            description = "You and your partner agreed to save for a home. Then you find out they spent two months of savings on a new gadget or a trip without asking you.",
            mainQuestion = "How do you talk about money hurt without making your partner feel like a child?",
            followUps = listOf(
                "Should big spending always need two 'yes' votes?",
                "How much 'no-questions-asked' fun money should each person have?",
                "What is the real hurt here: the lost cash or the broken promise?"
            ),
            perspectives = listOf(
                "The saver feels alone in carrying the future plan.",
                "The spender might feel trapped by strict budgets and acted out to feel free.",
                "A smart fix is setting a clear spending limit where either side must check in first."
            ),
            mood = Mood.SERIOUS
        ),
        ScenarioItem(
            id = "sc_03",
            title = "The Bossy Relative",
            area = "Family Interference",
            description = "Every time you visit family, a parent or aunt keeps telling you and your partner how to live, spend money, or raise your kids. Your partner is tired of smiling politely.",
            mainQuestion = "Whose job is it to speak up, and how do you set a firm line with love?",
            followUps = listOf(
                "Should each person handle their own side of the family?",
                "What exact words sound respectful but clearly say 'stop'?",
                "How do you handle a relative who plays the victim when corrected?"
            ),
            perspectives = listOf(
                "The relative may think they are helping out of love and old habits.",
                "Your partner wants to feel like you are on their team first.",
                "Clear, calm rules protect the family bond better than quiet resentment."
            ),
            mood = Mood.DIRECT
        ),
        ScenarioItem(
            id = "sc_04",
            title = "The Unpaid Loan",
            area = "Friendship Conflict",
            description = "Six months ago you lent a close friend money for an emergency. They still have not paid you back, yet they just posted photos from a nice weekend trip.",
            mainQuestion = "Do you bring it up directly, write it off as a lesson, or end the friendship?",
            followUps = listOf(
                "How would you start that awkward text or call?",
                "Does asking for your own money back make you look petty?",
                "Will you ever lend to friends again?"
            ),
            perspectives = listOf(
                "You feel used and disrespected seeing them spend freely.",
                "Your friend might feel embarrassed and hope you forgot or wait to mention it.",
                "Next time, only lend money you can truly afford to gift."
            ),
            mood = Mood.CHALLENGING
        ),
        ScenarioItem(
            id = "sc_05",
            title = "Credit Stolen at Work",
            area = "Workplace",
            description = "You worked late all week on a smart idea. In the big team meeting, your coworker presents it as their own and the boss praises them loudly.",
            mainQuestion = "Do you speak up right there in the meeting, talk privately, or let it go?",
            followUps = listOf(
                "What calm sentence puts your name back on the work without sounding bitter?",
                "How do you protect your ideas next time without ruining teamwork?",
                "Would your answer change if that coworker was also your friend?"
            ),
            perspectives = listOf(
                "Speaking up loudly could look messy to a boss who dislikes drama.",
                "Staying quiet every time teaches others that taking credit works.",
                "A polite follow-up note showing the shared work protects your name with grace."
            ),
            mood = Mood.DIRECT
        ),
        ScenarioItem(
            id = "sc_06",
            title = "Different Parenting Rules",
            area = "Parenting",
            description = "One parent believes kids learn best with strict bedtimes, no screens on weekdays, and clear chores. The other wants a softer, relaxed home with fewer rules.",
            mainQuestion = "How can two loving parents meet in the middle so the child gets one clear message?",
            followUps = listOf(
                "Which rules truly matter for safety and growth, and which ones can bend?",
                "Why should parents avoid arguing about rules right in front of the child?",
                "How much did your own childhood shape your style?"
            ),
            perspectives = listOf(
                "The strict parent worries about spoiling and wants to build strong habits.",
                "The relaxed parent worries about stress and wants home to feel warm.",
                "Kids thrive best with steady rules wrapped in lots of warmth."
            ),
            mood = Mood.DEEP
        ),
        ScenarioItem(
            id = "sc_07",
            title = "The Friend Who Drinks Too Much",
            area = "Social Pressure",
            description = "Your favorite friend group plans fun nights out, but lately one close friend keeps getting dangerously drunk and pushing everyone else to keep up.",
            mainQuestion = "How do you show real care for your friend without sounding like a lecture?",
            followUps = listOf(
                "Should you speak one-on-one the next calm morning?",
                "What new hangouts could keep the group together without alcohol?",
                "When does patience turn into helping a bad habit grow?"
            ),
            perspectives = listOf(
                "The friend might be hiding stress behind jokes and late nights.",
                "The group feels torn between having fun and keeping everyone safe.",
                "Honest worry from a true friend can plant a seed that saves someone."
            ),
            mood = Mood.SERIOUS
        ),
        ScenarioItem(
            id = "sc_08",
            title = "The White Lie to the Boss",
            area = "Moral Choices",
            description = "Your work buddy asks you to cover for them while they leave early for a personal errand. If the boss asks you directly, covering means lying.",
            mainQuestion = "Do you cover for a friend who helped you before, or stay 100% honest?",
            followUps = listOf(
                "Does your risk of losing your own job change your answer?",
                "What if their errand was a family emergency vs a fun concert?",
                "How do you say no to a friend without breaking the bond?"
            ),
            perspectives = listOf(
                "Loyalty says have your friend's back when life happens.",
                "Honesty says never risk your name and trust for someone else's shortcut.",
                "Helping your friend tell the boss honestly often works better than lying."
            ),
            mood = Mood.CHALLENGING
        ),
        ScenarioItem(
            id = "sc_09",
            title = "The Forgotten Anniversary",
            area = "Relationship Disagreements",
            description = "Work has been wild all month, and you completely forgot a big date night your partner waited weeks for. Their face drops the moment they realize you forgot.",
            mainQuestion = "What do you do in the next 10 minutes—and the next week—to truly make it right?",
            followUps = listOf(
                "Is a fast excuse worse than a simple, honest 'I messed up'?",
                "Do gifts fix hurt feelings, or does focused time matter more?",
                "What small reminder habit keeps this from ever happening again?"
            ),
            perspectives = listOf(
                "The hurt partner doesn't really care about the date—they want to feel important.",
                "The forgetful partner feels awful and tempted to get defensive from guilt.",
                "Listening first before defending turns a fight into teamwork."
            ),
            mood = Mood.EMOTIONAL
        ),
        ScenarioItem(
            id = "sc_10",
            title = "The Viral Embarrassing Clip",
            area = "Social Pressure",
            description = "Someone records your friend tripping and spilling food at a party and wants to post it online 'because it's hilarious'. Your friend laughs awkwardly but looks crushed.",
            mainQuestion = "What do you say in front of the group to stand up for your friend?",
            followUps = listOf(
                "Why do people forget that online jokes can hurt for years?",
                "Would you delete the clip right away if someone felt bad?",
                "What does real friendship look like when everyone is holding a camera?"
            ),
            perspectives = listOf(
                "The person filming may just want quick likes and didn't think deeply.",
                "Your friend feels trapped—don't want to look 'sensitive', yet deeply embarrassed.",
                "One brave person saying 'nah, let's keep that off the internet' changes the room."
            ),
            mood = Mood.THOUGHT_PROVOKING
        )
    )
}
