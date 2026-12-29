package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.Mood
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.AiUiState

private val progressiveMoods = listOf(
    Mood.FUNNY,
    Mood.NAUGHTY_RESPONSIBLE,
    Mood.DIRECT,
    Mood.RESPECTFUL_HARD,
    Mood.INTELLECTUAL,
    Mood.DEEP,
    Mood.ROMANTIC,
    Mood.CASUAL,
    Mood.CONTROVERSIAL
)

private val progressiveCounts = listOf(3, 5, 8, 10, 12, 15)

private val quickTopicIdeas = listOf(
    "Forgiveness & healing",
    "First date chemistry",
    "Money habits",
    "Funny work fails",
    "Teasing my best friend",
    "Christian prayer life"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CustomTopicAiScreen(
    aiState: AiUiState,
    defaultPartnerLabel: String,
    onGenerate: (topic: String, count: Int, mood: Mood) -> Unit,
    onOpenMoreAiTools: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    var step by remember { mutableIntStateOf(0) } // 0 = Topic, 1 = Mood, 2 = Count
    var topicText by remember { mutableStateOf("") }
    var selectedMood by remember { mutableStateOf(Mood.FUNNY) }
    var selectedCount by remember { mutableIntStateOf(5) }

    val handleBack: () -> Unit = {
        if (step > 0 && aiState !is AiUiState.Loading) step -= 1
        else onBack()
    }
    BackHandler(onBack = handleBack)

    val goNextFromTopic = {
        if (topicText.trim().isBlank()) {
            Toast.makeText(context, "Type a topic first!", Toast.LENGTH_SHORT).show()
        } else {
            focusManager.clearFocus()
            step = 1
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        TalkDeckTopBar(
            title = "Custom Topic",
            subtitle = "Step ${step + 1} of 3",
            onBack = handleBack,
            actions = {
                TextButton(onClick = onOpenMoreAiTools) {
                    Text("More Ideas")
                }
            }
        )

        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { (step + 1) / 3f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(99.dp))
        )

        Spacer(modifier = Modifier.height(20.dp))

        AnimatedContent(
            targetState = step,
            modifier = Modifier.weight(1f),
            transitionSpec = {
                if (targetState > initialState) {
                    (fadeIn() + slideInHorizontally { it / 4 }) togetherWith
                        (fadeOut() + slideOutHorizontally { -it / 4 })
                } else {
                    (fadeIn() + slideInHorizontally { -it / 4 }) togetherWith
                        (fadeOut() + slideOutHorizontally { it / 4 })
                }
            },
            label = "custom_topic_step"
        ) { currentStep ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                when (currentStep) {
                    // STEP 1: Only ask for the topic
                    0 -> {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.Lightbulb,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    "Talking with $defaultPartnerLabel",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "What topic do you want to talk about?",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Type anything below. Next, you'll pick the mood and how many questions.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        OutlinedTextField(
                            value = topicText,
                            onValueChange = { topicText = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("custom_topic_input"),
                            placeholder = { Text("e.g., marriage fights, funny secrets, faith") },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(18.dp),
                            trailingIcon = {
                                if (topicText.isNotEmpty()) {
                                    IconButton(onClick = { topicText = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear topic")
                                    }
                                }
                            },
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            keyboardActions = KeyboardActions(onNext = { goNextFromTopic() })
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Quick ideas",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                quickTopicIdeas.forEach { idea ->
                                    SuggestionChip(
                                        onClick = { topicText = idea },
                                        label = { Text(idea) }
                                    )
                                }
                            }
                        }
                    }

                    // STEP 2: Only ask for the mood
                    1 -> {
                        SummaryChip(
                            label = "Topic: ${topicText.trim()}",
                            onClick = { step = 0 }
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Pick the mood",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Choose the vibe you want for your questions.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            progressiveMoods.forEach { mood ->
                                val isSelected = selectedMood == mood
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(18.dp))
                                        .clickable { selectedMood = mood }
                                        .testTag("custom_topic_mood_${mood.name.lowercase()}"),
                                    shape = RoundedCornerShape(18.dp),
                                    color = if (isSelected) {
                                        mood.accentColor.copy(alpha = 0.16f)
                                    } else {
                                        MaterialTheme.colorScheme.surfaceContainer
                                    },
                                    border = BorderStroke(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) mood.accentColor else MaterialTheme.colorScheme.outlineVariant
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(12.dp)
                                                .clip(RoundedCornerShape(99.dp))
                                                .background(mood.accentColor)
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = mood.label,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = mood.shortTip,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        if (isSelected) {
                                            Icon(
                                                Icons.Rounded.Check,
                                                contentDescription = "Selected",
                                                tint = mood.accentColor
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // STEP 3: Only ask how many questions & Generate
                    else -> {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            SummaryChip(
                                label = topicText.trim(),
                                onClick = { if (aiState !is AiUiState.Loading) step = 0 }
                            )
                            SummaryChip(
                                label = selectedMood.label,
                                onClick = { if (aiState !is AiUiState.Loading) step = 1 }
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "How many questions?",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Your question ideas will open as a numbered list where you can copy, share, see answer ideas, or switch to the deck.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            progressiveCounts.forEach { count ->
                                val isSelected = selectedCount == count
                                Surface(
                                    modifier = Modifier
                                        .width(96.dp)
                                        .height(64.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .clickable(enabled = aiState !is AiUiState.Loading) {
                                            selectedCount = count
                                        }
                                        .testTag("custom_topic_count_$count"),
                                    shape = RoundedCornerShape(18.dp),
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.surfaceContainer
                                    },
                                    border = BorderStroke(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                    )
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "$count",
                                            style = MaterialTheme.typography.headlineSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) {
                                                MaterialTheme.colorScheme.onPrimaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.onSurface
                                            },
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }

                        if (aiState is AiUiState.Error) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.78f)
                            ) {
                                Text(
                                    text = aiState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        // Clean bottom navigation bar for the progressive steps
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (step > 0) {
                OutlinedButton(
                    onClick = handleBack,
                    enabled = aiState !is AiUiState.Loading,
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("custom_topic_back_step"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Back")
                }
            }

            Button(
                onClick = {
                    when (step) {
                        0 -> goNextFromTopic()
                        1 -> step = 2
                        else -> onGenerate(topicText.trim(), selectedCount, selectedMood)
                    }
                },
                enabled = aiState !is AiUiState.Loading,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag(if (step < 2) "custom_topic_next_step" else "custom_topic_generate_button"),
                shape = RoundedCornerShape(16.dp)
            ) {
                when {
                    step < 2 -> {
                        Text("Next")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                    aiState is AiUiState.Loading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.5.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Writing $selectedCount questions...")
                    }
                    else -> {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Generate $selectedCount Questions")
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryChip(label: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(99.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(99.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
        )
    }
}
