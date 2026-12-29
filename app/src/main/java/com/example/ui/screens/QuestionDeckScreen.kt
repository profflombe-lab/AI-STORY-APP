package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.CreateNewFolder
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.repository.GeneratedCard
import com.example.ui.components.CollectionPickerDialog
import com.example.ui.components.CompactQuestionCard
import com.example.ui.components.DepthDots
import com.example.ui.components.MoodPill
import com.example.ui.components.NoteEditorDialog
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.DeckAiPanel
import com.example.ui.viewmodel.DeckQuestionAiState
import com.example.ui.viewmodel.DeckState
import com.example.ui.viewmodel.MoreQuestionsState
import com.example.ui.viewmodel.TalkDeckSnapshot
import com.example.ui.viewmodel.TimerState
import com.example.util.AmbientSound
import com.example.util.ShareAndNotificationHelper
import kotlinx.coroutines.flow.StateFlow

private val moreCounts = listOf(3, 5, 8, 10)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionDeckScreen(
    deck: DeckState,
    snapshot: TalkDeckSnapshot,
    timer: TimerState,
    isSpeakingFlow: StateFlow<Boolean>,
    activeSoundFlow: StateFlow<AmbientSound>,
    relatedQuestions: List<QuestionItem>,
    questionAiState: DeckQuestionAiState = DeckQuestionAiState(),
    moreQuestionsState: MoreQuestionsState = MoreQuestionsState(),
    onBack: () -> Unit,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onRandom: () -> Unit,
    onRestartDeck: () -> Unit = {},
    onToggleFollowUp: () -> Unit,
    onToggleSave: (String) -> Unit,
    onToggleDiscussed: (String) -> Unit,
    onSaveNote: (String, String) -> Unit,
    onAddToCollection: (String, String) -> Unit,
    onRemoveFromCollection: (String, String) -> Unit,
    onCreateCollection: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onAmbientSound: (AmbientSound) -> Unit,
    onSetTimer: (Int) -> Unit,
    onToggleTimer: () -> Unit,
    onResetTimer: () -> Unit,
    onOpenRelated: (QuestionItem) -> Unit,
    onOpenAiRelated: (GeneratedCard, Mood) -> Unit = { _, _ -> },
    onSuggestAnswers: (QuestionItem, Boolean) -> Unit = { _, _ -> },
    onShowRelatedQuestions: (QuestionItem, Boolean) -> Unit = { _, _ -> },
    onGenerateMoreQuestions: (Int) -> Unit = {},
    onSendToAi: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val isSpeaking by isSpeakingFlow.collectAsState()
    val activeSound by activeSoundFlow.collectAsState()

    val question = deck.currentQuestion ?: return
    val state = snapshot.questionStates[question.id]
    val isSaved = state?.isSaved == true
    val isDiscussed = state?.isDiscussed == true
    val note = state?.note.orEmpty()

    var showCollectionDialog by remember { mutableStateOf(false) }
    var showNoteDialog by remember { mutableStateOf(false) }
    var showAudioBar by remember { mutableStateOf(false) }
    var dragAccum by remember { mutableFloatStateOf(0f) }
    var moreCount by remember { mutableIntStateOf(5) }

    val selectedCols = remember(snapshot.collectionItems, question.id) {
        snapshot.collectionItems.filter { it.questionId == question.id }.map { it.collectionId }.toSet()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = deck.title,
                subtitle = if (deck.isFinished) {
                    "Finished · ${deck.questions.size} cards"
                } else {
                    "Card ${deck.currentIndex + 1} of ${deck.questions.size}"
                },
                onBack = onBack,
                actions = {
                    if (!deck.isFinished) {
                        IconButton(onClick = { showAudioBar = !showAudioBar }) {
                            Icon(
                                if (showAudioBar) Icons.Rounded.ExpandLess else Icons.Rounded.Timer,
                                contentDescription = "Audio and Timer"
                            )
                        }
                    }
                    IconButton(onClick = { onSendToAi(question.text) }) {
                        Icon(
                            Icons.Rounded.Lightbulb,
                            contentDescription = "More conversation ideas",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }

        // End-of-Deck View with Generate More Questions
        if (deck.isFinished) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("deck_finished_card"),
                    shape = RoundedCornerShape(30.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                    tonalElevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                        Text(
                            text = "You finished this deck!",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "You went through all ${deck.questions.size} questions in ${deck.title}. Want a few more questions to keep the talk going?",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "How many more questions?",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                moreCounts.forEach { count ->
                                    FilterChip(
                                        selected = moreCount == count,
                                        onClick = { moreCount = count },
                                        label = { Text("$count") },
                                        enabled = !moreQuestionsState.isLoading
                                    )
                                }
                            }
                        }

                        if (moreQuestionsState.error != null) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.75f)
                            ) {
                                Text(
                                    text = moreQuestionsState.error,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(12.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Button(
                            onClick = { onGenerateMoreQuestions(moreCount) },
                            enabled = !moreQuestionsState.isLoading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("deck_generate_more_button"),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            if (moreQuestionsState.isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    strokeWidth = 2.5.dp,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("Writing $moreCount new questions...")
                            } else {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Generate $moreCount More Questions")
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onPrev,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Last Card")
                            }
                            OutlinedButton(
                                onClick = onRestartDeck,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("deck_restart_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Start Over")
                            }
                        }

                        TextButton(onClick = onBack) {
                            Text("Back")
                        }
                    }
                }
            }
        } else {
            // Optional Audio + Timer + Relaxing Sound Drawer
            item {
                AnimatedVisibility(visible = showAudioBar) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.Timer, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text(
                                    text = String.format("%02d:%02d", timer.remainingSeconds / 60, timer.remainingSeconds % 60),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                listOf(30 to "30s", 60 to "1m", 180 to "3m").forEach { (sec, label) ->
                                    FilterChip(
                                        selected = timer.totalSeconds == sec,
                                        onClick = { onSetTimer(sec) },
                                        label = { Text(label) }
                                    )
                                }
                                IconButton(onClick = onToggleTimer) {
                                    Icon(
                                        if (timer.isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                        contentDescription = if (timer.isRunning) "Pause timer" else "Start timer"
                                    )
                                }
                                IconButton(onClick = onResetTimer) {
                                    Icon(Icons.Rounded.Refresh, contentDescription = "Reset timer")
                                }
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    items(AmbientSound.entries) { sound ->
                                        FilterChip(
                                            selected = activeSound == sound,
                                            onClick = { onAmbientSound(sound) },
                                            label = { Text(sound.label) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Main Swipeable Question Card
            item {
                AnimatedContent(
                    targetState = question,
                    transitionSpec = {
                        (fadeIn() + slideInHorizontally { it / 5 }) togetherWith
                            (fadeOut() + slideOutHorizontally { -it / 5 })
                    },
                    label = "question_card_anim"
                ) { q ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .pointerInput(deck.currentIndex) {
                                detectHorizontalDragGestures(
                                    onDragEnd = {
                                        if (dragAccum < -120f) onNext()
                                        else if (dragAccum > 120f) onPrev()
                                        dragAccum = 0f
                                    },
                                    onDragCancel = { dragAccum = 0f },
                                    onHorizontalDrag = { _, dragAmount -> dragAccum += dragAmount }
                                )
                            }
                            .testTag("active_question_card"),
                        shape = RoundedCornerShape(30.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.2.dp, q.mood.accentColor.copy(alpha = 0.45f)),
                        tonalElevation = 4.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            q.mood.accentColor.copy(alpha = 0.14f),
                                            MaterialTheme.colorScheme.surfaceContainer,
                                            MaterialTheme.colorScheme.surfaceContainer
                                        )
                                    )
                                )
                                .padding(24.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    MoodPill(mood = q.mood)
                                    DepthDots(depth = q.depth)
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "${q.topic} · ${q.type.label}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(26.dp))
                                Text(
                                    text = q.text,
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(24.dp))

                                // Follow-up Reveal
                                AnimatedVisibility(visible = deck.followUpRevealed) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(18.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(16.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = "FOLLOW-UP",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = q.followUp,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                TextButton(
                                    onClick = onToggleFollowUp,
                                    modifier = Modifier.testTag("reveal_followup_button")
                                ) {
                                    Icon(
                                        if (deck.followUpRevealed) Icons.Rounded.ExpandLess else Icons.Rounded.Visibility,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(if (deck.followUpRevealed) "Hide Follow-up" else "Show Follow-up")
                                }

                                if (note.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                                    ) {
                                        Text(
                                            text = "Note: $note",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Swipe left/right to move cards",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }
                }
            }

            // Per-Question AI Helper: TWO separate buttons (not everything at once!)
            item {
                val answersActive = questionAiState.activePanel == DeckAiPanel.ANSWERS
                val relatedActive = questionAiState.activePanel == DeckAiPanel.RELATED

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (answersActive) {
                            FilledTonalButton(
                                onClick = { onSuggestAnswers(question, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("deck_suggest_answer_button"),
                                shape = RoundedCornerShape(15.dp)
                            ) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Suggest Answer", maxLines = 1)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { onSuggestAnswers(question, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("deck_suggest_answer_button"),
                                shape = RoundedCornerShape(15.dp)
                            ) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Suggest Answer", maxLines = 1)
                            }
                        }

                        if (relatedActive) {
                            FilledTonalButton(
                                onClick = { onShowRelatedQuestions(question, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("deck_related_questions_button"),
                                shape = RoundedCornerShape(15.dp)
                            ) {
                                Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Related Questions", maxLines = 1)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { onShowRelatedQuestions(question, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("deck_related_questions_button"),
                                shape = RoundedCornerShape(15.dp)
                            ) {
                                Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Related Questions", maxLines = 1)
                            }
                        }
                    }

                    // Only show the ONE selected panel
                    AnimatedVisibility(visible = answersActive) {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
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
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.Lightbulb,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "Suggested Answers",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                    TextButton(
                                        onClick = { onSuggestAnswers(question, true) },
                                        enabled = !questionAiState.answersLoading
                                    ) {
                                        Text("Refresh")
                                    }
                                }

                                when {
                                    questionAiState.answersLoading -> {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                                            Text(
                                                "Thinking of answer ideas...",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    questionAiState.answersError != null -> {
                                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text(
                                                text = questionAiState.answersError,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.error
                                            )
                                            TextButton(onClick = { onSuggestAnswers(question, true) }) {
                                                Text("Retry")
                                            }
                                        }
                                    }

                                    else -> {
                                        questionAiState.answers.forEach { idea ->
                                            Surface(
                                                shape = RoundedCornerShape(14.dp),
                                                color = MaterialTheme.colorScheme.surfaceContainer,
                                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(start = 12.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Column(
                                                        modifier = Modifier.weight(1f),
                                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                                    ) {
                                                        Text(
                                                            text = idea.style.uppercase(),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = MaterialTheme.colorScheme.primary
                                                        )
                                                        Text(
                                                            text = idea.answer,
                                                            style = MaterialTheme.typography.bodyMedium,
                                                            color = MaterialTheme.colorScheme.onSurface
                                                        )
                                                    }
                                                    IconButton(
                                                        onClick = {
                                                            ShareAndNotificationHelper.copyText(context, idea.answer)
                                                            Toast.makeText(context, "Answer copied!", Toast.LENGTH_SHORT).show()
                                                        }
                                                    ) {
                                                        Icon(
                                                            Icons.Rounded.ContentCopy,
                                                            contentDescription = "Copy answer",
                                                            modifier = Modifier.size(18.dp)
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

                    AnimatedVisibility(visible = relatedActive) {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f))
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
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.Forum,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "Related Questions",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                    TextButton(
                                        onClick = { onShowRelatedQuestions(question, true) },
                                        enabled = !questionAiState.relatedLoading
                                    ) {
                                        Text("More Ideas")
                                    }
                                }

                                if (questionAiState.relatedLoading) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                                        Text(
                                            "Finding related questions...",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                if (questionAiState.relatedError != null) {
                                    Text(
                                        text = questionAiState.relatedError,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }

                                if (questionAiState.related.isNotEmpty()) {
                                    questionAiState.related.forEach { card ->
                                        Surface(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(14.dp))
                                                .clickable { onOpenAiRelated(card, question.mood) },
                                            shape = RoundedCornerShape(14.dp),
                                            color = MaterialTheme.colorScheme.surfaceContainer,
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(12.dp),
                                                verticalArrangement = Arrangement.spacedBy(3.dp)
                                            ) {
                                                Text(
                                                    text = "QUESTION IDEA",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.secondary
                                                )
                                                Text(
                                                    text = card.question,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }

                                if (relatedQuestions.isNotEmpty()) {
                                    if (questionAiState.related.isNotEmpty()) {
                                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                    }
                                    Text(
                                        text = "From your library",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    relatedQuestions.forEach { rq ->
                                        val rs = snapshot.questionStates[rq.id]
                                        CompactQuestionCard(
                                            question = rq,
                                            isSaved = rs?.isSaved == true,
                                            isDiscussed = rs?.isDiscussed == true,
                                            onClick = { onOpenRelated(rq) },
                                            onSaveToggle = { onToggleSave(rq.id) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Prev / Random / Next Navigation Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPrev,
                        enabled = deck.currentIndex > 0,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("deck_prev_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Back")
                    }
                    Surface(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onRandom)
                            .testTag("deck_random_button"),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Rounded.Shuffle,
                                contentDescription = "Random card",
                                tint = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                    Button(
                        onClick = onNext,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("deck_next_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text(if (deck.isLastCard) "Finish" else "Next")
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            if (deck.isLastCard) Icons.Rounded.CheckCircle else Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null
                        )
                    }
                }
            }

            // Utility Action Grid (Save, Discussed, Collect, Read Aloud, Copy, Share, Note, More Ideas)
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            DeckIconAction(
                                icon = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                label = if (isSaved) "Saved" else "Save",
                                active = isSaved,
                                modifier = Modifier.weight(1f).testTag("deck_save_button"),
                                onClick = { onToggleSave(question.id) }
                            )
                            DeckIconAction(
                                icon = if (isDiscussed) Icons.Rounded.CheckCircle else Icons.Rounded.CheckCircleOutline,
                                label = if (isDiscussed) "Done" else "Discussed",
                                active = isDiscussed,
                                modifier = Modifier.weight(1f).testTag("deck_discussed_button"),
                                onClick = { onToggleDiscussed(question.id) }
                            )
                            DeckIconAction(
                                icon = Icons.Rounded.CreateNewFolder,
                                label = "Collect",
                                active = selectedCols.isNotEmpty(),
                                modifier = Modifier.weight(1f).testTag("deck_collect_button"),
                                onClick = { showCollectionDialog = true }
                            )
                            DeckIconAction(
                                icon = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                label = if (isSpeaking) "Stop" else "Listen",
                                active = isSpeaking,
                                modifier = Modifier.weight(1f).testTag("deck_listen_button"),
                                onClick = {
                                    val textToRead = if (deck.followUpRevealed) {
                                        "${question.text} Follow up: ${question.followUp}"
                                    } else question.text
                                    onSpeak(textToRead)
                                }
                            )
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            DeckIconAction(
                                icon = Icons.Rounded.ContentCopy,
                                label = "Copy",
                                modifier = Modifier.weight(1f).testTag("deck_copy_button"),
                                onClick = { ShareAndNotificationHelper.copyText(context, question.text) }
                            )
                            DeckIconAction(
                                icon = Icons.Rounded.Share,
                                label = "Share",
                                modifier = Modifier.weight(1f).testTag("deck_share_button"),
                                onClick = {
                                    ShareAndNotificationHelper.shareText(
                                        context,
                                        "${question.text}\nFollow-up: ${question.followUp}"
                                    )
                                }
                            )
                            DeckIconAction(
                                icon = Icons.Rounded.EditNote,
                                label = "Note",
                                active = note.isNotBlank(),
                                modifier = Modifier.weight(1f),
                                onClick = { showNoteDialog = true }
                            )
                            DeckIconAction(
                                icon = Icons.Rounded.Lightbulb,
                                label = "More Ideas",
                                modifier = Modifier.weight(1f).testTag("deck_ai_help_button"),
                                onClick = { onSendToAi(question.text) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showCollectionDialog) {
        CollectionPickerDialog(
            collections = snapshot.collections,
            selectedCollectionIds = selectedCols,
            onToggleCollection = { colId, add ->
                if (add) onAddToCollection(colId, question.id)
                else onRemoveFromCollection(colId, question.id)
            },
            onCreateNew = onCreateCollection,
            onDismiss = { showCollectionDialog = false }
        )
    }

    if (showNoteDialog) {
        NoteEditorDialog(
            initialNote = note,
            onSave = { onSaveNote(question.id, it) },
            onDismiss = { showNoteDialog = false }
        )
    }
}

@Composable
private fun DeckIconAction(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    active: Boolean = false,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}
