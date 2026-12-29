package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.Partner
import com.example.data.model.QuestionType
import com.example.data.repository.GeneratedCard
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.AiToolMode
import com.example.ui.viewmodel.AiUiState
import com.example.ui.viewmodel.RewriteTone
import com.example.util.ShareAndNotificationHelper

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiAssistantScreen(
    uiState: AiUiState,
    defaultPartner: Partner,
    prefillQuestion: String,
    onConsumePrefill: () -> Unit,
    onGenerate: (AiToolMode, String, String, String, RewriteTone, Int) -> Unit,
    onSaveToMyCards: (String, String, Mood) -> Unit,
    onSaveAllToMyCards: (String, List<GeneratedCard>, Mood) -> Unit,
    onPlayAsDeck: (String, List<GeneratedCard>, Mood) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current

    var mode by remember { mutableStateOf(AiToolMode.GENERATE) }
    var input by remember { mutableStateOf("") }
    var questionCount by remember { mutableStateOf(5) }
    var selectedMood by remember { mutableStateOf(Mood.DEEP) }
    var selectedPartner by remember { mutableStateOf(defaultPartner) }
    var rewriteTone by remember { mutableStateOf(RewriteTone.DEEPER) }

    LaunchedEffect(prefillQuestion) {
        if (prefillQuestion.isNotBlank()) {
            mode = AiToolMode.ANSWERS_SIMILAR
            input = prefillQuestion
            onConsumePrefill()
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = "AI Talk Helper",
                subtitle = "Optional helper · Core decks work offline",
                onBack = onBack
            )
        }

        // Mode picker
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AiToolMode.entries) { m ->
                    FilterChip(
                        selected = mode == m,
                        onClick = { mode = m },
                        label = { Text(m.label) }
                    )
                }
            }
        }

        // Input Card
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(mode.shortDesc, style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        label = { Text(mode.hint) },
                        minLines = 2,
                        maxLines = 4,
                        modifier = Modifier.fillMaxWidth().testTag("ai_prompt_input")
                    )

                    if (mode == AiToolMode.GENERATE || mode == AiToolMode.FOLLOW_UPS || mode == AiToolMode.STARTERS) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                "How many questions? ($questionCount)",
                                style = MaterialTheme.typography.labelLarge
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(3, 5, 8, 10, 12, 15).forEach { count ->
                                    FilterChip(
                                        selected = questionCount == count,
                                        onClick = { questionCount = count },
                                        label = { Text("$count") },
                                        modifier = Modifier.testTag("ai_count_$count")
                                    )
                                }
                            }
                            Slider(
                                value = questionCount.toFloat(),
                                onValueChange = { questionCount = it.toInt().coerceIn(1, 15) },
                                valueRange = 1f..15f,
                                steps = 13,
                                modifier = Modifier.fillMaxWidth().testTag("ai_count_slider")
                            )
                        }
                    }

                    if (mode == AiToolMode.REWRITE) {
                        Text("Make it sound:", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            RewriteTone.entries.forEach { tone ->
                                FilterChip(
                                    selected = rewriteTone == tone,
                                    onClick = { rewriteTone = tone },
                                    label = { Text(tone.label) }
                                )
                            }
                        }
                    } else {
                        Text("Mood & Partner", style = MaterialTheme.typography.labelLarge)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(listOf(Mood.DEEP, Mood.FUNNY, Mood.ROMANTIC, Mood.DIRECT, Mood.CONTROVERSIAL, Mood.CHALLENGING, Mood.CASUAL)) { m ->
                                FilterChip(selected = selectedMood == m, onClick = { selectedMood = m }, label = { Text(m.label) })
                            }
                        }
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(Partner.entries.take(8)) { p ->
                                FilterChip(selected = selectedPartner == p, onClick = { selectedPartner = p }, label = { Text(p.label) })
                            }
                        }
                    }

                    Button(
                        enabled = uiState !is AiUiState.Loading,
                        onClick = {
                            onGenerate(mode, input, selectedPartner.label, selectedMood.label, rewriteTone, questionCount)
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("ai_generate_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        val btnLabel = when {
                            uiState is AiUiState.Loading -> "Thinking..."
                            mode == AiToolMode.GENERATE -> "Generate $questionCount Questions"
                            else -> "Ask AI Helper"
                        }
                        Text(btnLabel)
                    }
                }
            }
        }

        // Result States
        when (uiState) {
            AiUiState.Idle -> {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            "Tip: You can save any AI question directly into your personal My Cards library so you can use it offline later!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
            AiUiState.Loading -> {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Writing simple, thoughtful ideas...")
                    }
                }
            }
            is AiUiState.StreamingText, is AiUiState.TextResult -> {
                val text = when (uiState) {
                    is AiUiState.StreamingText -> uiState.text
                    is AiUiState.TextResult -> uiState.text
                    else -> ""
                }
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f))
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("AI Result", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary, modifier = Modifier.weight(1f))
                                IconButton(onClick = { ShareAndNotificationHelper.copyText(context, text) }) {
                                    Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy")
                                }
                                IconButton(onClick = { ShareAndNotificationHelper.shareText(context, text) }) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share")
                                }
                            }
                            Text(text, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
            is AiUiState.AnswersAndSimilarResult -> {
                item {
                    Text(
                        "Suggested Answers",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                items(uiState.data.suggestedAnswers) { ans ->
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    ans.style,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Text(ans.answer, style = MaterialTheme.typography.bodyLarge)
                            Row {
                                IconButton(onClick = { ShareAndNotificationHelper.copyText(context, ans.answer) }) {
                                    Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy answer")
                                }
                                IconButton(onClick = { ShareAndNotificationHelper.shareText(context, "${uiState.question}\n\nIdea (${ans.style}): ${ans.answer}") }) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share answer")
                                }
                            }
                        }
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        "Similar Questions",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                items(uiState.data.similarQuestions) { card ->
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(card.question, style = MaterialTheme.typography.titleMedium)
                            Text("Follow-up: ${card.followUp}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Tip: ${card.tip}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            Row {
                                IconButton(onClick = {
                                    onSaveToMyCards(card.question, card.followUp, selectedMood)
                                    Toast.makeText(context, "Saved to My Cards!", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(Icons.Rounded.Add, contentDescription = "Save to My Cards")
                                }
                                IconButton(onClick = { ShareAndNotificationHelper.copyText(context, card.question) }) {
                                    Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy question")
                                }
                                IconButton(onClick = { ShareAndNotificationHelper.shareText(context, "${card.question}\nFollow-up: ${card.followUp}") }) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share question")
                                }
                            }
                        }
                    }
                }
            }
            is AiUiState.CardsResult -> {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            "${uiState.cards.size} questions on \"${uiState.topicTitle}\"",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = {
                                    onPlayAsDeck(uiState.topicTitle, uiState.cards, selectedMood)
                                },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("ai_play_deck_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Play as Deck")
                            }
                            OutlinedButton(
                                onClick = {
                                    onSaveAllToMyCards(uiState.topicTitle, uiState.cards, selectedMood)
                                    Toast.makeText(context, "Saved all ${uiState.cards.size} to My Cards!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("ai_save_all_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Save All")
                            }
                        }
                    }
                }
                items(uiState.cards) { card ->
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(card.question, style = MaterialTheme.typography.titleMedium)
                            Text("Follow-up: ${card.followUp}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Tip: ${card.tip}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Row {
                                IconButton(onClick = {
                                    onSaveToMyCards(card.question, card.followUp, selectedMood)
                                    Toast.makeText(context, "Saved to My Cards!", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(Icons.Rounded.Add, contentDescription = "Save to My Cards")
                                }
                                IconButton(onClick = { ShareAndNotificationHelper.copyText(context, card.question) }) {
                                    Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy")
                                }
                                IconButton(onClick = { ShareAndNotificationHelper.shareText(context, "${card.question}\nFollow-up: ${card.followUp}") }) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share")
                                }
                            }
                        }
                    }
                }
            }
            is AiUiState.Error -> {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f))
                    ) {
                        Text(
                            uiState.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}
