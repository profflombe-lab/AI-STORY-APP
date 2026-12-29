package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.data.model.QuestionItem
import com.example.ui.components.DepthDots
import com.example.ui.components.MoodPill
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.TalkDeckSnapshot
import com.example.ui.viewmodel.TopicListState
import com.example.util.ShareAndNotificationHelper

@Composable
fun TopicQuestionsScreen(
    topicList: TopicListState,
    snapshot: TalkDeckSnapshot,
    onBack: () -> Unit,
    onOpenInDeck: (String?) -> Unit,
    onToggleSave: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    var filterText by remember { mutableStateOf("") }
    var expandedFollowUpIds by remember { mutableStateOf(setOf<String>()) }
    val filtered = remember(topicList.questions, filterText) {
        val query = filterText.trim().lowercase()
        if (query.isEmpty()) topicList.questions
        else topicList.questions.filter {
            it.text.lowercase().contains(query) ||
                it.topic.lowercase().contains(query) ||
                it.mood.label.lowercase().contains(query)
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
                subtitle = "${topicList.questions.size} questions",
                onBack = onBack
            )
        }

        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Browse the questions or play the whole topic as a swipe deck.",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { onOpenInDeck(null) },
                        modifier = Modifier
                            .height(46.dp)
                            .testTag("topic_list_open_deck_button"),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp)
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("Play")
                    }
                }
            }
        }

        if (topicList.questions.size > 10) {
            item {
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

        itemsIndexed(filtered, key = { index, question -> "${question.id}_$index" }) { index, question ->
            val number = topicList.questions.indexOfFirst { it.id == question.id } + 1
            val saved = snapshot.questionStates[question.id]?.isSaved == true
            val showFollowUp = question.id in expandedFollowUpIds
            TopicQuestionCard(
                question = question,
                number = number,
                saved = saved,
                showFollowUp = showFollowUp,
                onToggleSave = { onToggleSave(question.id) },
                onOpenInDeck = { onOpenInDeck(question.id) },
                onToggleFollowUp = {
                    expandedFollowUpIds = if (showFollowUp) {
                        expandedFollowUpIds - question.id
                    } else {
                        expandedFollowUpIds + question.id
                    }
                },
                onCopy = {
                    ShareAndNotificationHelper.copyText(context, question.text)
                    Toast.makeText(context, "Question copied!", Toast.LENGTH_SHORT).show()
                },
                onShare = {
                    ShareAndNotificationHelper.shareText(
                        context,
                        "$number. ${question.text}\nFollow-up: ${question.followUp}"
                    )
                }
            )
        }
    }
}

@Composable
private fun TopicQuestionCard(
    question: QuestionItem,
    number: Int,
    saved: Boolean,
    showFollowUp: Boolean,
    onToggleSave: () -> Unit,
    onOpenInDeck: () -> Unit,
    onToggleFollowUp: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(question.mood.accentColor.copy(alpha = 0.18f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$number",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = question.mood.accentColor
                    )
                }
                MoodPill(mood = question.mood)
                Spacer(modifier = Modifier.weight(1f))
                DepthDots(depth = question.depth)
                IconButton(onClick = onToggleSave) {
                    Icon(
                        imageVector = if (saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (saved) "Remove bookmark" else "Save question",
                        tint = if (saved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onOpenInDeck) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = "Open question in deck")
                }
            }

            Text(
                text = question.text,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenInDeck)
                    .testTag("topic_question_$number"),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (showFollowUp && question.followUp.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                ) {
                    Text(
                        text = question.followUp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                TextButton(onClick = onCopy, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)) {
                    Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Copy")
                }
                TextButton(onClick = onShare, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Share")
                }
                if (question.followUp.isNotBlank()) {
                    TextButton(onClick = onToggleFollowUp, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)) {
                        Icon(Icons.Rounded.Visibility, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (showFollowUp) "Hide follow-up" else "Follow-up")
                    }
                }
            }
        }
    }
}
