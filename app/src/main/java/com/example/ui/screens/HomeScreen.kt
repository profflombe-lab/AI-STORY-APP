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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.WheelchairPickup
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.Category
import com.example.data.model.QuestionItem
import com.example.ui.components.BannerArtCard
import com.example.ui.components.CompactQuestionCard
import com.example.ui.components.MoodPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.categoryIcon
import com.example.ui.theme.AmberSpark
import com.example.ui.theme.GoldBadge
import com.example.ui.theme.RoseHeart
import com.example.ui.theme.TealWave
import com.example.ui.viewmodel.TalkDeckSnapshot
import java.util.Calendar

@Composable
fun HomeScreen(
    snapshot: TalkDeckSnapshot,
    qotd: QuestionItem,
    topicOfDay: Category,
    recommended: List<QuestionItem>,
    dailyChallengePrompt: String,
    dailyChallengeDone: Boolean,
    onOpenDeck: (String, List<QuestionItem>, String?) -> Unit,
    onRandomClick: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenSaved: () -> Unit,
    onOpenCategories: () -> Unit,
    onOpenCouples: () -> Unit,
    onOpenGames: () -> Unit,
    onOpenChallenges: () -> Unit,
    onOpenWheel: () -> Unit,
    onOpenAi: () -> Unit,
    onSaveToggle: (String) -> Unit,
    onOpenMenu: () -> Unit = {}
) {
    val greeting = remember {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        when {
            hour < 12 -> "Good morning"
            hour < 18 -> "Good afternoon"
            else -> "Good evening"
        }
    }
    val nameSuffix = if (snapshot.prefs.displayName.isNotBlank()) ", ${snapshot.prefs.displayName}" else ""
    val recentTopics = remember(snapshot.history) {
        snapshot.history.map { it.topic }.distinct().take(6)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Welcome Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onOpenMenu,
                    modifier = Modifier.testTag("home_menu_button")
                ) {
                    Icon(Icons.Rounded.Menu, contentDescription = "Open menu")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "$greeting$nameSuffix",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Talking with ${snapshot.prefs.defaultPartner.label} · ${snapshot.prefs.streakDays}d streak",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onOpenSearch,
                    modifier = Modifier.testTag("home_search_button")
                ) {
                    Icon(Icons.Rounded.Search, contentDescription = "Search questions")
                }
                IconButton(
                    onClick = onOpenSaved,
                    modifier = Modifier.testTag("home_saved_button")
                ) {
                    Icon(Icons.Rounded.Bookmark, contentDescription = "Saved questions")
                }
                IconButton(
                    onClick = onOpenSettings,
                    modifier = Modifier.testTag("home_settings_button")
                ) {
                    Icon(Icons.Rounded.Settings, contentDescription = "Settings")
                }
            }
        }

        // Daily Goal Progress Strip
        item {
            val done = snapshot.prefs.discussedTodayCount
            val goal = snapshot.prefs.dailyGoalCount.coerceAtLeast(1)
            val progress = (done.toFloat() / goal).coerceIn(0f, 1f)
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(AmberSpark.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = AmberSpark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Today's Goal: $done / $goal talks",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "${snapshot.prefs.points} pts",
                                style = MaterialTheme.typography.labelMedium,
                                color = GoldBadge
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(99.dp)),
                            color = AmberSpark,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }
                }
            }
        }

        // Question of the Day Hero Banner
        item {
            BannerArtCard(
                drawableRes = R.drawable.img_hero_deck_1798499403131,
                eyebrow = "Question of the Day",
                title = qotd.text,
                subtitle = "${qotd.mood.label} · Tap to open card & follow-up",
                accentColor = AmberSpark,
                modifier = Modifier.testTag("qotd_card"),
                onClick = { onOpenDeck("Question of the Day", listOf(qotd) + recommended, qotd.id) }
            )
        }

        // Quick Action Row (Random, Wheel, AI Helper)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onRandomClick,
                    modifier = Modifier
                        .weight(1.3f)
                        .height(50.dp)
                        .testTag("home_random_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(Icons.Rounded.Shuffle, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Random Card", maxLines = 1)
                }
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(onClick = onOpenWheel)
                        .testTag("home_wheel_button"),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Casino, contentDescription = null, tint = TealWave, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("Wheel", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSecondaryContainer)
                    }
                }
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(onClick = onOpenAi)
                        .testTag("home_ai_button"),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = RoseHeart, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("AI", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onTertiaryContainer)
                    }
                }
            }
        }

        // Topic of the Day
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable {
                        val list = snapshot.questions.filter { it.categoryId == topicOfDay.id }
                        onOpenDeck(topicOfDay.name, list, null)
                    },
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, topicOfDay.accentColor.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(topicOfDay.accentColor.copy(alpha = 0.18f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = categoryIcon(topicOfDay.iconKey),
                            contentDescription = null,
                            tint = topicOfDay.accentColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "TOPIC OF THE DAY",
                            style = MaterialTheme.typography.labelSmall,
                            color = topicOfDay.accentColor
                        )
                        Text(
                            text = topicOfDay.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = topicOfDay.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )
                    }
                }
            }
        }

        // Popular Categories horizontal row
        item {
            SectionHeader(title = "Popular Topics", actionLabel = "See All", onAction = onOpenCategories)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(snapshot.categories.take(7), key = { it.id }) { cat ->
                    val count = snapshot.questions.count { it.categoryId == cat.id }
                    Surface(
                        modifier = Modifier
                            .width(136.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .clickable {
                                val list = snapshot.questions.filter { it.categoryId == cat.id }
                                onOpenDeck(cat.name, list, null)
                            },
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, cat.accentColor.copy(alpha = 0.35f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(cat.accentColor.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    categoryIcon(cat.iconKey),
                                    contentDescription = null,
                                    tint = cat.accentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = cat.shortName,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                            Text(
                                text = "$count cards",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Couples & Group Feature Split Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(onClick = onOpenCouples),
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF281822),
                    border = BorderStroke(1.dp, RoseHeart.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Icon(Icons.Rounded.Favorite, contentDescription = null, tint = RoseHeart)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Couples Mode", style = MaterialTheme.typography.titleMedium, color = Color(0xFFF5F2EA))
                        Text("9 warm modes for two", style = MaterialTheme.typography.bodySmall, color = Color(0xFFCBB6BF))
                    }
                }
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(onClick = onOpenGames),
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF142429),
                    border = BorderStroke(1.dp, TealWave.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Icon(Icons.Rounded.Groups, contentDescription = null, tint = TealWave)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Group Games", style = MaterialTheme.typography.titleMedium, color = Color(0xFFF5F2EA))
                        Text("9 offline party games", style = MaterialTheme.typography.bodySmall, color = Color(0xFFB3CFD2))
                    }
                }
            }
        }

        // Daily Challenge card
        item {
            SectionHeader(title = "Daily Challenge", actionLabel = "All Plans", onAction = onOpenChallenges)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable(onClick = onOpenChallenges),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, GoldBadge.copy(alpha = 0.35f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = GoldBadge,
                        modifier = Modifier.size(28.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            if (dailyChallengeDone) "Done for today!" else "Try this today (+20 pts)",
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldBadge
                        )
                        Text(
                            dailyChallengePrompt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Recently explored topics
        if (recentTopics.isNotEmpty()) {
            item {
                SectionHeader(title = "Recently Explored")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(recentTopics) { topic ->
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .clickable {
                                    val list = snapshot.questions.filter { it.topic == topic }
                                    onOpenDeck(topic, list, null)
                                },
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = topic,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
        }

        // Saved Preview
        if (snapshot.savedQuestions.isNotEmpty()) {
            item {
                SectionHeader(title = "Your Saved Cards", actionLabel = "Open All", onAction = onOpenSaved)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(snapshot.savedQuestions.take(5), key = { it.id }) { q ->
                        Surface(
                            modifier = Modifier
                                .width(240.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { onOpenDeck("Saved Cards", snapshot.savedQuestions, q.id) },
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                MoodPill(q.mood, compact = true)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    q.text,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Recommended for You
        item {
            SectionHeader(
                title = "Picked for You",
                actionLabel = "Start Deck",
                onAction = { onOpenDeck("Picked for You", recommended, null) }
            )
        }
        items(recommended.take(4), key = { it.id }) { q ->
            val st = snapshot.questionStates[q.id]
            CompactQuestionCard(
                question = q,
                isSaved = st?.isSaved == true,
                isDiscussed = st?.isDiscussed == true,
                onClick = { onOpenDeck("Picked for You", recommended, q.id) },
                onSaveToggle = { onSaveToggle(q.id) }
            )
        }
    }
}
