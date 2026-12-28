package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.model.QuestionItem
import com.example.ui.components.CompactQuestionCard
import com.example.ui.components.EmptyStateView
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.TalkDeckSnapshot

@Composable
fun SavedScreen(
    snapshot: TalkDeckSnapshot,
    onOpenDeck: (String, List<QuestionItem>, String?) -> Unit,
    onToggleSave: (String) -> Unit,
    onToggleDiscussed: (String) -> Unit,
    onClearHistory: () -> Unit,
    onGoExplore: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = "Saved Cards",
                subtitle = "${snapshot.savedQuestions.size} saved · ${snapshot.discussedCount} discussed",
                onBack = onBack,
                actions = {
                    if (snapshot.history.isNotEmpty()) {
                        IconButton(onClick = onClearHistory) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Clear history")
                        }
                    }
                }
            )
        }

        if (snapshot.savedQuestions.isEmpty()) {
            item {
                EmptyStateView(
                    icon = Icons.Rounded.BookmarkBorder,
                    title = "No saved cards yet",
                    message = "Tap the bookmark icon on any question card to keep it here for later.",
                    buttonLabel = "Explore Decks",
                    onButton = onGoExplore
                )
            }
        } else {
            items(snapshot.savedQuestions, key = { it.id }) { q ->
                val st = snapshot.questionStates[q.id]
                CompactQuestionCard(
                    question = q,
                    isSaved = true,
                    isDiscussed = st?.isDiscussed == true,
                    onClick = { onOpenDeck("Saved Cards", snapshot.savedQuestions, q.id) },
                    onSaveToggle = { onToggleSave(q.id) },
                    onDiscussedToggle = { onToggleDiscussed(q.id) }
                )
            }
        }
    }
}
