package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.data.local.QuizResultEntity
import com.example.data.model.SelfDiscoveryQuiz
import com.example.ui.components.TalkDeckTopBar

@Composable
fun SelfDiscoveryScreen(
    quizzes: List<SelfDiscoveryQuiz>,
    savedResults: Map<String, QuizResultEntity>,
    onSaveResult: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var activeQuiz by remember { mutableStateOf<SelfDiscoveryQuiz?>(null) }
    val picks = remember { mutableStateListOf<String>() }

    BackHandler {
        if (activeQuiz != null) {
            activeQuiz = null
            picks.clear()
        } else {
            onBack()
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = activeQuiz?.title ?: "Self-Discovery",
                subtitle = activeQuiz?.kind ?: "Quizzes, values, and quiet reflection",
                onBack = {
                    if (activeQuiz != null) {
                        activeQuiz = null
                        picks.clear()
                    } else onBack()
                }
            )
        }

        // Clear disclaimer that these are informal & for reflection/fun
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        "Just for fun and self-reflection. These quizzes are not medical or professional tests.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        val quiz = activeQuiz
        if (quiz == null) {
            items(quizzes, key = { it.id }) { item ->
                val done = savedResults[item.id]
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable {
                            picks.clear()
                            activeQuiz = item
                        },
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, item.accentColor.copy(alpha = 0.45f))
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(item.kind.uppercase(), style = MaterialTheme.typography.labelSmall, color = item.accentColor)
                        Text(item.title, style = MaterialTheme.typography.titleLarge)
                        Text(item.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        if (done != null) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = item.accentColor)
                                Text("Last result: ${done.title}", style = MaterialTheme.typography.labelMedium, color = item.accentColor)
                            }
                        }
                    }
                }
            }
        } else {
            val step = picks.size
            if (step < quiz.questions.size) {
                val q = quiz.questions[step]
                item {
                    LinearProgressIndicator(
                        progress = { (step + 1).toFloat() / quiz.questions.size },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(99.dp)),
                        color = quiz.accentColor
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Question ${step + 1} of ${quiz.questions.size}", style = MaterialTheme.typography.labelMedium, color = quiz.accentColor)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(q.question, style = MaterialTheme.typography.displaySmall)
                }
                items(q.options) { opt ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable {
                                picks.add(opt.traitKey)
                                if (picks.size == quiz.questions.size) {
                                    val winnerKey = picks.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key
                                    val profile = quiz.profiles.find { it.traitKey == winnerKey } ?: quiz.profiles.first()
                                    onSaveResult(quiz.id, profile.traitKey, profile.title)
                                }
                            },
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Text(
                            opt.text,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(18.dp)
                        )
                    }
                }
            } else {
                val winnerKey = picks.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key
                val profile = quiz.profiles.find { it.traitKey == winnerKey } ?: quiz.profiles.first()
                item {
                    Surface(
                        shape = RoundedCornerShape(26.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.2.dp, quiz.accentColor.copy(alpha = 0.6f))
                    ) {
                        Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("YOUR RESULT (+15 pts)", style = MaterialTheme.typography.labelSmall, color = quiz.accentColor)
                            Text(profile.title, style = MaterialTheme.typography.displaySmall)
                            Text(profile.summary, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text("Think about this:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(profile.reflectionQuestion, style = MaterialTheme.typography.titleMedium)
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedButton(onClick = { picks.clear() }, modifier = Modifier.weight(1f).height(48.dp)) {
                                    Text("Retake")
                                }
                                Button(onClick = { activeQuiz = null; picks.clear() }, modifier = Modifier.weight(1f).height(48.dp)) {
                                    Text("All Quizzes")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
