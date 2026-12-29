package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.repository.GeneratedCard
import com.example.ui.components.DepthDots
import com.example.ui.components.MoodPill
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.DeckAiPanel
import com.example.ui.viewmodel.DeckQuestionAiState
import com.example.ui.viewmodel.MoreQuestionsState
import com.example.ui.viewmodel.TalkDeckSnapshot
import com.example.ui.viewmodel.TopicListState
import com.example.util.ShareAndNotificationHelper

private val listMoreCounts = listOf(3, 5, 8, 10)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TopicQuestionsScreen(
    topicList: TopicListState,
    snapshot: TalkDeckSnapshot,
    questionAiStates: Map<String, DeckQuestionAiState>,
    moreQuestionsState: MoreQuestionsState,
    onBack: () -> Unit,
    onOpenInDeck: (startQuestionId: String?) -> Unit,
    onToggleSave: (String) -> Unit,
    onSaveAllAiQuestions: () -> Unit,
    onSuggestAnswers: (QuestionItem, Boolean) -> Unit,
    onShowRelatedQuestions: (QuestionItem, Boolean) -> Unit,
    onOpenAiRelated: (GeneratedCard, QuestionItem) -> Unit,
    onGenerateMore: (Int) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current

    var filterText by remember { mutableStateOf("") }
    var moreCount by remember { mutableIntStateOf(5) }
    var expandedFollowUpIds by remember { mutableStateOf(setOf<String>()) }

    val filtered = remember(topicList.questions, filterText) {
        val q = filterText.trim().lowercase()
        if (q.isEmpty()) topicList.questions
        else topicList.questions.filter {
            it.text.lowercase().contains(q) ||
                it.topic.lowercase().contains(q) ||
                it.mood.label.lowercase().contains(q)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = topicList.title,
                subtitle = if (topicList.isAiGenerated) {
                    "Custom topic · ${topicList.questions.size} numbered questions"
                } else {
                    "${topicList.questions.size} numbered questions"
                },
                onBack = onBack
            )
        }

        // Top Deck Decision & Actions Bar
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Browse numbered questions below, or open them in the swipe deck anytime.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onOpenInDeck(null) },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("topic_list_open_deck_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Open in Deck")
                        }
                        if (topicList.isAiGenerated) {
                            OutlinedButton(
                                onClick = {
                                    onSaveAllAiQuestions()
                                    Toast.makeText(
                                        context,
                                        "Saved ${topicList.questions.size} questions to My Cards!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("topic_list_save_all_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Save All")
                            }
                        }
                    }

                    if (topicList.questions.size > 10) {
                        OutlinedTextField(
                            value = filterText,
                            onValueChange = { filterText = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Filter inside this topic...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (filterText.isNotEmpty()) {
                                    IconButton(onClick = { filterText = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear filter")
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )
                    }
                }
            }
        }

        // Numbered Questions
        itemsIndexed(filtered, key = { idx, q -> "${q.id}_$idx" }) { index, q ->
            val displayNumber = topicList.questions.indexOfFirst { it.id == q.id }.takeIf { it >= 0 }?.plus(1) ?: (index + 1)
            val isSaved = snapshot.questionStates[q.id]?.isSaved == true
            val aiState = questionAiStates[q.id] ?: DeckQuestionAiState()
            val showFollowUp = q.id in expandedFollowUpIds
            val answersOpen = aiState.activePanel == DeckAiPanel.ANSWERS
            val relatedOpen = aiState.activePanel == DeckAiPanel.RELATED

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(
                    1.dp,
                    when {
                        answersOpen -> MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
                        relatedOpen -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Header: Number badge + Mood + Depth + Bookmark
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(q.mood.accentColor.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$displayNumber",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = q.mood.accentColor
                            )
                        }
                        MoodPill(mood = q.mood)
                        Spacer(modifier = Modifier.weight(1f))
                        DepthDots(depth = q.depth)
                        IconButton(onClick = { onToggleSave(q.id) }) {
                            Icon(
                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = if (isSaved) "Remove bookmark" else "Save question",
                                tint = if (isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Question text (tap to jump straight to this card in Deck)
                    Text(
                        text = q.text,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onOpenInDeck(q.id) }
                            .padding(vertical = 2.dp)
                    )

                    if (showFollowUp && q.followUp.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = "Follow-up: ${q.followUp}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp)
                            )
                        }
                    }

                    // Quick Action Row: Copy, Share, Follow-up, Open in Deck
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = {
                                ShareAndNotificationHelper.copyText(context, q.text)
                                Toast.makeText(context, "Question copied!", Toast.LENGTH_SHORT).show()
                            },
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Copy", style = MaterialTheme.typography.labelMedium)
                        }
                        TextButton(
                            onClick = {
                                ShareAndNotificationHelper.shareText(
                                    context,
                                    "$displayNumber. ${q.text}\nFollow-up: ${q.followUp}"
                                )
                            },
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Share", style = MaterialTheme.typography.labelMedium)
                        }
                        if (q.followUp.isNotBlank()) {
                            TextButton(
                                onClick = {
                                    expandedFollowUpIds = if (showFollowUp) {
                                        expandedFollowUpIds - q.id
                                    } else {
                                        expandedFollowUpIds + q.id
                                    }
                                },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    if (showFollowUp) "Hide Follow-up" else "Follow-up",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(onClick = { onOpenInDeck(q.id) }) {
                            Icon(
                                Icons.Rounded.PlayArrow,
                                contentDescription = "Open in deck from question $displayNumber",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // Two Separate AI Buttons: Suggest Answer OR Related Questions (never both at once!)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (answersOpen) {
                            FilledTonalButton(
                                onClick = { onSuggestAnswers(q, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("list_suggest_answer_${index}"),
                                shape = RoundedCornerShape(13.dp)
                            ) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(17.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Suggest Answer", maxLines = 1, style = MaterialTheme.typography.labelLarge)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { onSuggestAnswers(q, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("list_suggest_answer_${index}"),
                                shape = RoundedCornerShape(13.dp)
                            ) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(17.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Suggest Answer", maxLines = 1, style = MaterialTheme.typography.labelLarge)
                            }
                        }

                        if (relatedOpen) {
                            FilledTonalButton(
                                onClick = { onShowRelatedQuestions(q, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("list_related_${index}"),
                                shape = RoundedCornerShape(13.dp)
                            ) {
                                Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(17.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Related", maxLines = 1, style = MaterialTheme.typography.labelLarge)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { onShowRelatedQuestions(q, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("list_related_${index}"),
                                shape = RoundedCornerShape(13.dp)
                            ) {
                                Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(17.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Related", maxLines = 1, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }

                    // Expand ONLY Suggested Answers
                    AnimatedVisibility(visible = answersOpen) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        "Suggested Answers",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    TextButton(
                                        onClick = { onSuggestAnswers(q, true) },
                                        enabled = !aiState.answersLoading
                                    ) {
                                        Text("Refresh")
                                    }
                                }
                                when {
                                    aiState.answersLoading -> {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                            Text("Writing answer ideas...", style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                    aiState.answersError != null -> {
                                        Text(aiState.answersError, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                    }
                                    else -> {
                                        aiState.answers.forEach { idea ->
                                            Surface(
                                                shape = RoundedCornerShape(12.dp),
                                                color = MaterialTheme.colorScheme.surfaceContainer
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(start = 10.dp, top = 8.dp, bottom = 8.dp, end = 2.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Column(modifier = Modifier.weight(1f)) {
                                                        Text(
                                                            idea.style.uppercase(),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = MaterialTheme.colorScheme.primary
                                                        )
                                                        Text(
                                                            idea.answer,
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = MaterialTheme.colorScheme.onSurface
                                                        )
                                                    }
                                                    IconButton(
                                                        onClick = {
                                                            ShareAndNotificationHelper.copyText(context, idea.answer)
                                                            Toast.makeText(context, "Answer copied!", Toast.LENGTH_SHORT).show()
                                                        }
                                                    ) {
                                                        Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy answer", modifier = Modifier.size(16.dp))
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Expand ONLY Related Questions
                    AnimatedVisibility(visible = relatedOpen) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        "Related Questions",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    TextButton(
                                        onClick = { onShowRelatedQuestions(q, true) },
                                        enabled = !aiState.relatedLoading
                                    ) {
                                        Text("More Ideas")
                                    }
                                }
                                when {
                                    aiState.relatedLoading -> {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                            Text("Finding related questions...", style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                    aiState.relatedError != null -> {
                                        Text(aiState.relatedError, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                    }
                                    else -> {
                                        aiState.related.forEach { card ->
                                            Surface(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .clickable { onOpenAiRelated(card, q) },
                                                shape = RoundedCornerShape(12.dp),
                                                color = MaterialTheme.colorScheme.surfaceContainer
                                            ) {
                                                Column(
                                                    modifier = Modifier.padding(10.dp),
                                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                                ) {
                                                    Text(
                                                        text = card.question,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        fontWeight = FontWeight.Medium,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                    if (card.followUp.isNotBlank()) {
                                                        Text(
                                                            text = "Follow-up: ${card.followUp}",
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Bottom: Generate More Questions for this topic
        item {
            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = MaterialTheme.colorScheme.outlineVariant)
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Want even more questions on \"${topicList.title}\"?",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listMoreCounts.forEach { count ->
                            FilterChip(
                                selected = moreCount == count,
                                onClick = { moreCount = count },
                                label = { Text("$count") },
                                enabled = !moreQuestionsState.isLoading
                            )
                        }
                    }
                    if (moreQuestionsState.error != null) {
                        Text(
                            text = moreQuestionsState.error,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    Button(
                        onClick = { onGenerateMore(moreCount) },
                        enabled = !moreQuestionsState.isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("topic_list_generate_more_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        if (moreQuestionsState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Generating $moreCount more...")
                        } else {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Generate $moreCount More Questions")
                        }
                    }
                }
            }
        }
    }
}
