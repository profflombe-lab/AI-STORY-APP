package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.TheaterComedy
import androidx.compose.material.icons.rounded.Whatshot
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.ui.components.BannerArtCard
import com.example.ui.components.CompactQuestionCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.theme.AmberSpark
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.GoldBadge
import com.example.ui.theme.LavenderMind
import com.example.ui.theme.RoseHeart
import com.example.ui.theme.SkyTech
import com.example.ui.theme.TealWave
import com.example.ui.viewmodel.TalkDeckSnapshot

@Composable
fun ExploreScreen(
    snapshot: TalkDeckSnapshot,
    onOpenDeck: (String, List<QuestionItem>, String?) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenScenarios: () -> Unit,
    onOpenCouples: () -> Unit,
    onOpenGames: () -> Unit,
    onOpenSelfDiscovery: () -> Unit,
    onOpenChallenges: () -> Unit,
    onOpenWheel: () -> Unit,
    onOpenAi: () -> Unit,
    onSaveToggle: (String) -> Unit,
    onOpenMenu: () -> Unit = {}
) {
    val popular = remember(snapshot.questions) { snapshot.questions.sortedByDescending { it.popularity }.take(6) }
    val newCards = remember(snapshot.questions) { snapshot.questions.filter { it.isNew || it.isCustom }.take(6) }
    val deepCards = remember(snapshot.questions) { snapshot.questions.filter { it.depth == DepthLevel.DEEP } }
    val funnyCards = remember(snapshot.questions) { snapshot.questions.filter { it.mood == Mood.FUNNY } }
    val debateCards = remember(snapshot.questions) { snapshot.questions.filter { it.mood == Mood.CONTROVERSIAL } }
    val loveCards = remember(snapshot.questions) { snapshot.questions.filter { it.categoryId == "relationships" } }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = "Explore",
                subtitle = "Modes, games, debates, and fresh decks",
                onMenu = onOpenMenu
            )
        }

        // Search Bar CTA
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = onOpenSearch)
                    .testTag("explore_search_bar"),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        "Search words, topics, moods, or partners...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Couples Feature Banner
        item {
            BannerArtCard(
                drawableRes = R.drawable.img_couples_banner_1798499403559,
                eyebrow = "For Two",
                title = "Couples Mode",
                subtitle = "Check-ins, Truth or Dare, Memory Lane, Date Night & more",
                accentColor = RoseHeart,
                modifier = Modifier.testTag("explore_couples_banner"),
                onClick = onOpenCouples
            )
        }

        // Group Games Banner
        item {
            BannerArtCard(
                drawableRes = R.drawable.img_group_banner_1798499404042,
                eyebrow = "Offline Party",
                title = "Group Games",
                subtitle = "Pass the Phone, Most Likely To, Debate Arena & Player Picker",
                accentColor = TealWave,
                modifier = Modifier.testTag("explore_games_banner"),
                onClick = onOpenGames
            )
        }

        // Experience Hub Grid
        item {
            SectionHeader(title = "Special Modes")
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ExploreTile(
                        icon = Icons.Rounded.TheaterComedy,
                        title = "Real Scenarios",
                        subtitle = "${snapshot.scenarios.size} stories to debate",
                        color = AmberSpark,
                        modifier = Modifier.weight(1f).testTag("explore_scenarios_tile"),
                        onClick = onOpenScenarios
                    )
                    ExploreTile(
                        icon = Icons.Rounded.Psychology,
                        title = "Self-Discovery",
                        subtitle = "Fun quizzes & values",
                        color = LavenderMind,
                        modifier = Modifier.weight(1f).testTag("explore_quiz_tile"),
                        onClick = onOpenSelfDiscovery
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ExploreTile(
                        icon = Icons.Rounded.EmojiEvents,
                        title = "Challenges",
                        subtitle = "Daily, 7-day & 30-day",
                        color = GoldBadge,
                        modifier = Modifier.weight(1f).testTag("explore_challenges_tile"),
                        onClick = onOpenChallenges
                    )
                    ExploreTile(
                        icon = Icons.Rounded.Casino,
                        title = "Question Wheel",
                        subtitle = "Spin for a surprise",
                        color = TealWave,
                        modifier = Modifier.weight(1f).testTag("explore_wheel_tile"),
                        onClick = onOpenWheel
                    )
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(onClick = onOpenAi)
                        .testTag("explore_ai_tile"),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.dp, AmberSpark.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = AmberSpark, modifier = Modifier.size(28.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("AI Talk Helper", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            Text("Create, rewrite, or rescue any talk (optional, needs internet)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f))
                        }
                    }
                }
            }
        }

        // Mood Quick Decks
        item {
            SectionHeader(title = "Browse by Vibe")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                item { QuickDeckPill("Deep Talks", "${deepCards.size} cards", LavenderMind) { onOpenDeck("Deep Talks", deepCards.shuffled(), null) } }
                item { QuickDeckPill("Love & Trust", "${loveCards.size} cards", RoseHeart) { onOpenDeck("Love & Trust", loveCards.shuffled(), null) } }
                item { QuickDeckPill("Funny Laughs", "${funnyCards.size} cards", GoldBadge) { onOpenDeck("Funny Laughs", funnyCards.shuffled(), null) } }
                item { QuickDeckPill("Hot Debates", "${debateCards.size} cards", CoralAlert) { onOpenDeck("Hot Debates", debateCards.shuffled(), null) } }
                item { QuickDeckPill("Fresh & New", "${newCards.size} cards", SkyTech) { onOpenDeck("Fresh & New", newCards, null) } }
            }
        }

        // Featured Collections
        item {
            SectionHeader(title = "Starter Collections")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(snapshot.collections.take(6), key = { it.id }) { col ->
                    val ids = snapshot.collectionItems.filter { it.collectionId == col.id }.map { it.questionId }.toSet()
                    val qs = snapshot.questions.filter { it.id in ids }
                    Surface(
                        modifier = Modifier
                            .width(170.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable {
                                if (qs.isNotEmpty()) onOpenDeck(col.name, qs, null)
                                else onOpenDeck(col.name, popular, null)
                            },
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(col.name, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                if (qs.isNotEmpty()) "${qs.size} saved cards" else "Tap to explore",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        // Popular Questions
        item {
            SectionHeader(
                title = "Popular Right Now",
                actionLabel = "Play All",
                onAction = { onOpenDeck("Popular Right Now", popular, null) }
            )
        }
        items(popular, key = { it.id }) { q ->
            val st = snapshot.questionStates[q.id]
            CompactQuestionCard(
                question = q,
                isSaved = st?.isSaved == true,
                isDiscussed = st?.isDiscussed == true,
                onClick = { onOpenDeck("Popular Right Now", popular, q.id) },
                onSaveToggle = { onSaveToggle(q.id) }
            )
        }
    }
}

@Composable
private fun ExploreTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, color.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(color.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(22.dp))
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}

@Composable
private fun QuickDeckPill(
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = color.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.4f))
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = color)
            Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
