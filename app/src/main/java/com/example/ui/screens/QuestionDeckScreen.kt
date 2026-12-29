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
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.CreateNewFolder
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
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
import com.example.data.model.QuestionItem
import com.example.ui.components.CollectionPickerDialog
import com.example.ui.components.CompactQuestionCard
import com.example.ui.components.DepthDots
import com.example.ui.components.MoodPill
import com.example.ui.components.NoteEditorDialog
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.DeckState
import com.example.ui.viewmodel.TalkDeckSnapshot
import com.example.ui.viewmodel.TimerState
import com.example.util.AmbientSound
import com.example.util.ShareAndNotificationHelper
import kotlinx.coroutines.flow.StateFlow

@Composable
fun QuestionDeckScreen(
    deck: DeckState,
    snapshot: TalkDeckSnapshot,
    timer: TimerState,
    isSpeakingFlow: StateFlow<Boolean>,
    activeSoundFlow: StateFlow<AmbientSound>,
    relatedQuestions: List<QuestionItem>,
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
    onOpenRelated: (QuestionItem) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val isSpeaking by isSpeakingFlow.collectAsState()
    val activeSound by activeSoundFlow.collectAsState()
    val question = deck.currentQuestion ?: return
    val questionState = snapshot.questionStates[question.id]
    val isSaved = questionState?.isSaved == true
    val isDiscussed = questionState?.isDiscussed == true
    val note = questionState?.note.orEmpty()

    var showCollectionDialog by remember { mutableStateOf(false) }
    var showNoteDialog by remember { mutableStateOf(false) }
    var showAudioBar by remember { mutableStateOf(false) }
    var dragAccum by remember { mutableFloatStateOf(0f) }
    val selectedCollections = remember(snapshot.collectionItems, question.id) {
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
                            Icon(Icons.Rounded.Timer, contentDescription = "Audio and timer")
                        }
                    }
                }
            )
        }

        if (deck.isFinished) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().testTag("deck_finished_card"),
                    shape = RoundedCornerShape(30.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                    tonalElevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = "You finished this deck!",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "You explored all ${deck.questions.size} questions in ${deck.title}. Pick another topic or come back to these later.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onPrev,
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Last card")
                            }
                            OutlinedButton(
                                onClick = onRestartDeck,
                                modifier = Modifier.weight(1f).height(48.dp).testTag("deck_restart_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Start over")
                            }
                        }
                        TextButton(onClick = onBack) { Text("Back") }
                    }
                }
            }
        } else {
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
                                    style = MaterialTheme.typography.headlineSmall
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                listOf(30 to "30s", 60 to "1m", 180 to "3m").forEach { (seconds, label) ->
                                    FilterChip(
                                        selected = timer.totalSeconds == seconds,
                                        onClick = { onSetTimer(seconds) },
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

            item {
                AnimatedContent(
                    targetState = question,
                    transitionSpec = {
                        (fadeIn() + slideInHorizontally { it / 5 }) togetherWith
                            (fadeOut() + slideOutHorizontally { -it / 5 })
                    },
                    label = "question_card_anim"
                ) { current ->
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
                                    onHorizontalDrag = { _, amount -> dragAccum += amount }
                                )
                            }
                            .testTag("active_question_card"),
                        shape = RoundedCornerShape(30.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.2.dp, current.mood.accentColor.copy(alpha = 0.45f)),
                        tonalElevation = 4.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            current.mood.accentColor.copy(alpha = 0.14f),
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
                                    MoodPill(mood = current.mood)
                                    DepthDots(depth = current.depth)
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "${current.topic} · ${current.type.label}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(26.dp))
                                Text(
                                    text = current.text,
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(24.dp))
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
                                                text = current.followUp,
                                                style = MaterialTheme.typography.titleMedium,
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
                                    Text(if (deck.followUpRevealed) "Hide follow-up" else "Show follow-up")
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
                                    text = "Swipe left or right to move cards",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }
                }
            }

            if (relatedQuestions.isNotEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "More from your library",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            relatedQuestions.take(4).forEach { related ->
                                val state = snapshot.questionStates[related.id]
                                CompactQuestionCard(
                                    question = related,
                                    isSaved = state?.isSaved == true,
                                    isDiscussed = state?.isDiscussed == true,
                                    onClick = { onOpenRelated(related) },
                                    onSaveToggle = { onToggleSave(related.id) }
                                )
                            }
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPrev,
                        enabled = deck.currentIndex > 0,
                        modifier = Modifier.weight(1f).height(52.dp).testTag("deck_prev_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Back")
                    }
                    Surface(
                        modifier = Modifier.size(52.dp).clip(CircleShape).clickable(onClick = onRandom).testTag("deck_random_button"),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.Shuffle, contentDescription = "Random card")
                        }
                    }
                    Button(
                        onClick = onNext,
                        modifier = Modifier.weight(1f).height(52.dp).testTag("deck_next_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors()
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
                                active = selectedCollections.isNotEmpty(),
                                modifier = Modifier.weight(1f).testTag("deck_collect_button"),
                                onClick = { showCollectionDialog = true }
                            )
                            DeckIconAction(
                                icon = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                label = if (isSpeaking) "Stop" else "Listen",
                                active = isSpeaking,
                                modifier = Modifier.weight(1f).testTag("deck_listen_button"),
                                onClick = {
                                    val text = if (deck.followUpRevealed) {
                                        "${question.text} Follow up: ${question.followUp}"
                                    } else question.text
                                    onSpeak(text)
                                }
                            )
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            DeckIconAction(
                                icon = Icons.Rounded.ContentCopy,
                                label = "Copy",
                                modifier = Modifier.weight(1f).testTag("deck_copy_button"),
                                onClick = {
                                    ShareAndNotificationHelper.copyText(context, question.text)
                                    Toast.makeText(context, "Question copied!", Toast.LENGTH_SHORT).show()
                                }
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
                        }
                    }
                }
            }
        }
    }

    if (showCollectionDialog) {
        CollectionPickerDialog(
            collections = snapshot.collections,
            selectedCollectionIds = selectedCollections,
            onToggleCollection = { collectionId, add ->
                if (add) onAddToCollection(collectionId, question.id)
                else onRemoveFromCollection(collectionId, question.id)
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
