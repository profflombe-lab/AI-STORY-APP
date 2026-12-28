package com.example.data.seed

import com.example.data.model.Category
import com.example.data.model.FeaturedCollectionDef
import com.example.data.model.SubCategory
import com.example.ui.theme.AmberSpark
import com.example.ui.theme.EmeraldGrowth
import com.example.ui.theme.GoldBadge
import com.example.ui.theme.LavenderMind
import com.example.ui.theme.RoseHeart
import com.example.ui.theme.SkyTech
import com.example.ui.theme.TealWave

object SeedCategoriesAndMeta {

    val categories: List<Category> = listOf(
        Category(
            id = "relationships",
            name = "Relationships & Romance",
            shortName = "Love",
            description = "Dating, trust, love, hard moments, and growing close.",
            iconKey = "favorite",
            accentColor = RoseHeart,
            subCategories = listOf(
                SubCategory("dating", "Dating", "Early sparks, first dates, and green flags"),
                SubCategory("marriage", "Marriage", "Building a long, happy life together"),
                SubCategory("intimacy", "Intimacy", "Feeling safe, wanted, and close"),
                SubCategory("trust", "Trust", "Honesty, loyalty, and keeping promises"),
                SubCategory("jealousy", "Jealousy", "Handling envy and fear of losing someone"),
                SubCategory("cheating", "Cheating", "Betrayal, boundaries, and healing"),
                SubCategory("breakups", "Breakups", "Letting go and starting fresh")
            )
        ),
        Category(
            id = "personal_growth",
            name = "Personal Development",
            shortName = "Growth",
            description = "Habits, fears, dreams, mistakes, and knowing yourself.",
            iconKey = "self_improvement",
            accentColor = LavenderMind,
            subCategories = listOf(
                SubCategory("self_awareness", "Self-Awareness", "Understanding how you think and feel"),
                SubCategory("mistakes", "Mistakes & Lessons", "What hard times taught you"),
                SubCategory("ambition", "Ambition", "Big dreams and where you want to go"),
                SubCategory("habits", "Habits & Peace", "Daily routines that help or hurt you"),
                SubCategory("fears", "Fears & Courage", "Facing what scares you")
            )
        ),
        Category(
            id = "friendship",
            name = "Friendship & Social Life",
            shortName = "Friends",
            description = "Real friends, loyalty, betrayal, and social moments.",
            iconKey = "groups",
            accentColor = TealWave,
            subCategories = listOf(
                SubCategory("real_friends", "Real Friendship", "What makes a friend feel like home"),
                SubCategory("betrayal", "Betrayal", "When a friend breaks your trust"),
                SubCategory("boundaries", "Boundaries", "Saying no and protecting your peace"),
                SubCategory("social_life", "Social Life", "Fitting in, making friends, and fun times")
            )
        ),
        Category(
            id = "money_career",
            name = "Money & Career",
            shortName = "Money",
            description = "Work, business, debt, saving, and smart choices.",
            iconKey = "payments",
            accentColor = EmeraldGrowth,
            subCategories = listOf(
                SubCategory("finances", "Finances", "Spending, saving, and money habits"),
                SubCategory("debt", "Debt & Stress", "Tough money seasons and recovery"),
                SubCategory("business", "Business", "Building ideas, risk, and leadership"),
                SubCategory("work_life", "Work & Purpose", "Jobs, bosses, and happiness at work")
            )
        ),
        Category(
            id = "family_society",
            name = "Family & Society",
            shortName = "Family",
            description = "Parents, kids, culture, fairness, and community.",
            iconKey = "family_restroom",
            accentColor = AmberSpark,
            subCategories = listOf(
                SubCategory("family_conflicts", "Family Conflicts", "Handling tension with people you love"),
                SubCategory("parenting", "Parenting", "Raising kids with love and limits"),
                SubCategory("culture", "Culture & Values", "Traditions, respect, and change"),
                SubCategory("moral_dilemmas", "Moral Choices", "Right vs wrong when life gets messy")
            )
        ),
        Category(
            id = "modern_tech",
            name = "Modern Life & Tech",
            shortName = "Modern",
            description = "AI, social media, phones, and how the world is changing.",
            iconKey = "devices",
            accentColor = SkyTech,
            subCategories = listOf(
                SubCategory("ai_future", "AI & Future", "Smart machines and human life"),
                SubCategory("social_media", "Social Media", "Likes, envy, and staying real online"),
                SubCategory("digital_habits", "Phone Habits", "Attention, rest, and real-world focus"),
                SubCategory("debates", "Big Debates", "Topics where smart people disagree")
            )
        ),
        Category(
            id = "fun_entertainment",
            name = "Fun & Entertainment",
            shortName = "Fun",
            description = "Funny stories, wild what-ifs, movies, food, and laughs.",
            iconKey = "celebration",
            accentColor = GoldBadge,
            subCategories = listOf(
                SubCategory("hypothetical", "What Ifs", "Silly and wild pretend choices"),
                SubCategory("funny_stories", "Funny Stories", "Moments that still make you laugh"),
                SubCategory("pop_culture", "Movies & Music", "Songs, shows, and favorite worlds"),
                SubCategory("food_travel", "Food & Travel", "Places, meals, and dream trips")
            )
        )
    )

    val starterCollections: List<FeaturedCollectionDef> = listOf(
        FeaturedCollectionDef("col_favourites", "My Favourites", "Questions you love and want close by."),
        FeaturedCollectionDef("col_tonight", "For Tonight", "Great picks for your next hangout or dinner."),
        FeaturedCollectionDef("col_relationship", "Relationship Questions", "Talks that bring partners closer."),
        FeaturedCollectionDef("col_weekend", "Weekend Conversations", "Slow, relaxed questions for free days."),
        FeaturedCollectionDef("col_group", "Group Discussions", "Fun and lively questions for friends."),
        FeaturedCollectionDef("col_deep", "Deep Conversations", "Real talk for quiet late nights."),
        FeaturedCollectionDef("col_later", "Questions to Ask Later", "Save these for the right moment.")
    )

    data class BadgeRule(val id: String, val title: String, val description: String, val pointsNeeded: Int)

    val badgeRules = listOf(
        BadgeRule("badge_spark", "First Spark", "Earned your first 20 points", 20),
        BadgeRule("badge_listener", "Good Listener", "Reached 75 points talking and reflecting", 75),
        BadgeRule("badge_connector", "Bridge Builder", "Hit 150 points across decks and challenges", 150),
        BadgeRule("badge_deep", "Deep Thinker", "Earned 300 points of great conversations", 300),
        BadgeRule("badge_host", "Table Host", "Reached 500 points — you keep every room alive!", 500)
    )

    fun categoryById(id: String): Category? = categories.find { it.id == id }
}
