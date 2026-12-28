package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.AmberSpark
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.EmeraldGrowth
import com.example.ui.theme.GoldBadge
import com.example.ui.theme.LavenderMind
import com.example.ui.theme.RoseHeart
import com.example.ui.theme.SkyTech
import com.example.ui.theme.TealWave

enum class Mood(val label: String, val shortTip: String, val accentColor: Color) {
    FUNNY("Funny", "Light laughs and fun stories", GoldBadge),
    ROMANTIC("Romantic", "Warm, sweet, and close", RoseHeart),
    DEEP("Deep", "Honest and thoughtful", LavenderMind),
    SERIOUS("Serious", "Real topics that matter", SkyTech),
    DIRECT("Direct", "Clear and straight to the point", CoralAlert),
    NAUGHTY_RESPONSIBLE("Playful & Bold", "Flirty, adult, and respectful", RoseHeart),
    EMOTIONAL("Emotional", "Feelings from the heart", AmberSpark),
    INTELLECTUAL("Smart", "Big ideas and curiosity", TealWave),
    CONTROVERSIAL("Debate", "Different strong opinions", CoralAlert),
    CHALLENGING("Challenging", "Hard to answer, worth trying", AmberSpark),
    CASUAL("Casual", "Easy everyday chat", EmeraldGrowth),
    THOUGHT_PROVOKING("Reflective", "Makes you stop and think", LavenderMind),
    PERSONAL("Personal", "Your own real life story", TealWave),
    RESPECTFUL_HARD("Uncomfortable", "Hard truths asked with care", SkyTech)
}

enum class Partner(val label: String, val groupHint: String) {
    ANYONE("Anyone", "Works with most people"),
    BOYFRIEND("Boyfriend", "Romantic partner"),
    GIRLFRIEND("Girlfriend", "Romantic partner"),
    HUSBAND("Husband", "Life partner"),
    WIFE("Wife", "Life partner"),
    MALE_FRIEND("Male Friend", "Casual or deep buddy talk"),
    FEMALE_FRIEND("Female Friend", "Warm friend chat"),
    BEST_FRIEND("Best Friend", "Honest close talk"),
    NEW_FRIEND("New Friend", "Get to know each other"),
    FAMILY("Family", "Parent, sibling, or relative"),
    COLLEAGUE("Colleague", "Safe work-friendly chat"),
    GROUP("Group", "Party, dinner, or road trip")
}

enum class QuestionType(val label: String) {
    OPEN("Open Question"),
    EXPERIENCE("Life Story"),
    BELIEF("What You Believe"),
    HYPOTHETICAL("What If"),
    DECISION("Hard Choice"),
    REFLECTION("Self Look"),
    WOULD_YOU_RATHER("Would You Rather"),
    DEBATE("Two Sides")
}

enum class DepthLevel(val label: String, val dots: Int) {
    LIGHT("Light", 1),
    MEDIUM("Medium", 2),
    DEEP("Deep", 3)
}

data class SubCategory(
    val id: String,
    val name: String,
    val description: String
)

data class Category(
    val id: String,
    val name: String,
    val shortName: String,
    val description: String,
    val iconKey: String,
    val accentColor: Color,
    val subCategories: List<SubCategory>,
    val isCustom: Boolean = false
)

data class QuestionItem(
    val id: String,
    val text: String,
    val followUp: String,
    val categoryId: String,
    val subCategoryId: String,
    val topic: String,
    val mood: Mood,
    val type: QuestionType,
    val depth: DepthLevel,
    val partners: List<Partner>,
    val tags: List<String> = emptyList(),
    val popularity: Int = 50,
    val isCustom: Boolean = false,
    val isNew: Boolean = false
)

data class ScenarioItem(
    val id: String,
    val title: String,
    val area: String,
    val description: String,
    val mainQuestion: String,
    val followUps: List<String>,
    val perspectives: List<String>,
    val mood: Mood,
    val isCustom: Boolean = false
)

enum class CouplesModeType(val label: String, val subtitle: String, val accentColor: Color) {
    KNOW_ME("How Well Do You Know Me", "Fun guesses about each other", RoseHeart),
    CHALLENGES("Couple Challenges", "Small sweet actions to try together", AmberSpark),
    CHECK_IN("Check-Ins", "Stay close and hear each other", TealWave),
    WOULD_YOU_RATHER("Would You Rather", "Pick a side and laugh", GoldBadge),
    TRUTH_OR_DARE("Truth or Dare", "Warm, playful, respectful", RoseHeart),
    MEMORY_LANE("Memory Lane", "Look back at your best days", LavenderMind),
    DATE_NIGHT("Date-Night Ideas", "Pick tonight's vibe", AmberSpark),
    COMPATIBILITY("Fit Check", "Talk about life goals together", SkyTech),
    HARD_TALKS("Hard Talks", "Speak honestly with kindness", CoralAlert)
}

data class CouplesPrompt(
    val id: String,
    val mode: CouplesModeType,
    val title: String,
    val prompt: String,
    val followUp: String
)

enum class GroupGameType(val label: String, val subtitle: String, val accentColor: Color, val minPlayers: Int) {
    PASS_THE_PHONE("Pass the Phone", "Hand it over and answer fast", AmberSpark, 2),
    MOST_LIKELY("Who Is Most Likely To", "Point at someone on 3!", TealWave, 3),
    GUESS_WHO("Guess Who", "Describe a mystery habit or story", LavenderMind, 3),
    NEVER_HAVE_I("Never Have I Ever", "Put a finger down if true", RoseHeart, 2),
    TWO_TRUTHS("Two Truths & a Lie", "Spot the fake story", GoldBadge, 2),
    HOT_SEAT("Hot Seat", "One person gets 5 fast questions", CoralAlert, 2),
    DEBATE_ARENA("Debate Arena", "Pick Team A or Team B", SkyTech, 2),
    TEAM_TALK("Team Discussions", "Solve fun group questions together", EmeraldGrowth, 4),
    PLAYER_PICKER("Player Selector", "Spin to choose who goes next", AmberSpark, 2)
}

data class GroupGamePrompt(
    val id: String,
    val game: GroupGameType,
    val prompt: String,
    val twist: String
)

data class QuizOption(
    val text: String,
    val traitKey: String
)

data class QuizQuestion(
    val question: String,
    val options: List<QuizOption>
)

data class QuizResultProfile(
    val traitKey: String,
    val title: String,
    val summary: String,
    val reflectionQuestion: String
)

data class SelfDiscoveryQuiz(
    val id: String,
    val title: String,
    val subtitle: String,
    val kind: String,
    val accentColor: Color,
    val questions: List<QuizQuestion>,
    val profiles: List<QuizResultProfile>
)

data class ChallengeItem(
    val id: String,
    val title: String,
    val description: String,
    val categoryLabel: String,
    val totalDays: Int,
    val pointsReward: Int,
    val badgeName: String,
    val accentColor: Color,
    val prompts: List<String>
)

data class FeaturedCollectionDef(
    val id: String,
    val name: String,
    val description: String,
    val isBuiltInStarter: Boolean = true
)

data class BadgeInfo(
    val id: String,
    val title: String,
    val description: String,
    val pointsNeeded: Int,
    val isEarned: Boolean
)
