package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.unit.dp
import com.example.data.model.Mood
import com.example.data.model.ScenarioItem
import com.example.ui.components.MoodPill
import com.example.ui.components.TalkDeckTopBar
import com.example.util.ShareAndNotificationHelper

@Composable
fun ScenariosScreen(
    scenarios: List<ScenarioItem>,
    onBack: () -> Unit,
    onAddScenario: (String, String, String, String, List<String>, List<String>, Mood) -> Unit,
    onDeleteScenario: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    var expandedId by remember { mutableStateOf<String?>(scenarios.firstOrNull()?.id) }
    var showCreate by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = "Real Scenarios",
                subtitle = "Talk through real life choices",
                onBack = onBack,
                actions = {
                    IconButton(onClick = { showCreate = true }) {
                        Icon(Icons.Rounded.Add, contentDescription = "Add scenario")
                    }
                }
            )
        }

        items(scenarios, key = { it.id }) { sc ->
            val expanded = expandedId == sc.id
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, if (expanded) sc.mood.accentColor.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { expandedId = if (expanded) null else sc.id }
                        .padding(18.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                MoodPill(sc.mood, compact = true)
                                Text(sc.area, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                if (sc.isCustom) {
                                    Text("· Mine", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                }
                            }
                            Text(sc.title, style = MaterialTheme.typography.titleLarge)
                        }
                        if (sc.isCustom) {
                            IconButton(onClick = { onDeleteScenario(sc.id) }) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                            }
                        }
                        Icon(
                            if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(sc.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            sc.mainQuestion,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    AnimatedVisibility(visible = expanded) {
                        Column(modifier = Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            if (sc.followUps.isNotEmpty()) {
                                Text("Follow-up questions", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                sc.followUps.forEach { f ->
                                    Text("• $f", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                            if (sc.perspectives.isNotEmpty()) {
                                Text("Other sides to think about", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                                sc.perspectives.forEach { p ->
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                                    ) {
                                        Text(
                                            p,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.fillMaxWidth().padding(10.dp)
                                        )
                                    }
                                }
                            }
                            TextButton(
                                onClick = {
                                    ShareAndNotificationHelper.shareText(
                                        context,
                                        "${sc.title}\n\n${sc.description}\n\nQuestion: ${sc.mainQuestion}"
                                    )
                                }
                            ) {
                                Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.size(6.dp))
                                Text("Share Scenario")
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCreate) {
        var title by remember { mutableStateOf("") }
        var area by remember { mutableStateOf("Real Life") }
        var desc by remember { mutableStateOf("") }
        var mainQ by remember { mutableStateOf("") }
        var followUp by remember { mutableStateOf("") }
        var side by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showCreate = false },
            title = { Text("New Personal Scenario") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, singleLine = true)
                    OutlinedTextField(value = area, onValueChange = { area = it }, label = { Text("Area (e.g., Family)") }, singleLine = true)
                    OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Short story") }, minLines = 2)
                    OutlinedTextField(value = mainQ, onValueChange = { mainQ = it }, label = { Text("Main question") }, minLines = 2)
                    OutlinedTextField(value = followUp, onValueChange = { followUp = it }, label = { Text("Follow-up (optional)") }, singleLine = true)
                    OutlinedTextField(value = side, onValueChange = { side = it }, label = { Text("Another side (optional)") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(
                    enabled = title.isNotBlank() && mainQ.isNotBlank(),
                    onClick = {
                        onAddScenario(
                            title, area, desc, mainQ,
                            listOf(followUp).filter { it.isNotBlank() },
                            listOf(side).filter { it.isNotBlank() },
                            Mood.SERIOUS
                        )
                        showCreate = false
                    }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showCreate = false }) { Text("Cancel") }
            }
        )
    }
}
