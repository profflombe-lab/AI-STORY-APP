package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.GroupGamePrompt
import com.example.data.model.GroupGameType
import com.example.ui.components.BannerArtCard
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.theme.TealWave
import com.example.ui.viewmodel.TimerState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GroupGamesScreen(
    prompts: List<GroupGamePrompt>,
    playersCsv: String,
    timer: TimerState,
    onSavePlayers: (List<String>) -> Unit,
    onToggleTimer: () -> Unit,
    onResetTimer: () -> Unit,
    onSetTimer: (Int) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    var selectedGame by remember { mutableStateOf(GroupGameType.PASS_THE_PHONE) }
    val gamePrompts = remember(prompts, selectedGame) { prompts.filter { it.game == selectedGame } }
    var idx by remember(selectedGame) { mutableIntStateOf(0) }
    val players = remember(playersCsv) {
        playersCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }
    }
    var newPlayerName by remember { mutableStateOf("") }
    var pickedPlayer by remember { mutableStateOf<String?>(null) }

    val current = gamePrompts.getOrNull(idx % gamePrompts.size.coerceAtLeast(1))

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = "Group Games",
                subtitle = "100% offline party fun",
                onBack = onBack
            )
        }

        item {
            BannerArtCard(
                drawableRes = R.drawable.img_group_banner_1798499404042,
                eyebrow = "Play Together",
                title = selectedGame.label,
                subtitle = selectedGame.subtitle,
                accentColor = TealWave,
                onClick = {}
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(GroupGameType.entries) { g ->
                    FilterChip(
                        selected = selectedGame == g,
                        onClick = { selectedGame = g },
                        label = { Text(g.label) }
                    )
                }
            }
        }

        // Player Roster + Random Player Selector
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Players (${players.size})", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                        Button(
                            onClick = {
                                if (players.isNotEmpty()) {
                                    val pool = players.filter { it != pickedPlayer }.ifEmpty { players }
                                    pickedPlayer = pool.random()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                        ) {
                            Icon(Icons.Rounded.Casino, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Pick Player")
                        }
                    }

                    if (pickedPlayer != null) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = "Up next: $pickedPlayer!",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(12.dp)
                            )
                        }
                    }

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        players.forEach { name ->
                            InputChip(
                                selected = pickedPlayer == name,
                                onClick = { pickedPlayer = name },
                                label = { Text(name) },
                                trailingIcon = {
                                    IconButton(
                                        onClick = { onSavePlayers(players - name) }
                                    ) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Remove $name", modifier = Modifier.size(16.dp))
                                    }
                                }
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = newPlayerName,
                            onValueChange = { newPlayerName = it },
                            label = { Text("Add friend's name") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        Button(
                            enabled = newPlayerName.isNotBlank(),
                            onClick = {
                                onSavePlayers(players + newPlayerName.trim())
                                newPlayerName = ""
                            },
                            modifier = Modifier.height(52.dp)
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = "Add player")
                        }
                    }
                }
            }
        }

        // Game Card
        if (current != null) {
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.2.dp, selectedGame.accentColor.copy(alpha = 0.55f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        selectedGame.accentColor.copy(alpha = 0.16f),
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
                            Text(
                                "${selectedGame.label.uppercase()} · ${(idx % gamePrompts.size) + 1}/${gamePrompts.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = selectedGame.accentColor
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(
                                current.prompt,
                                style = MaterialTheme.typography.displaySmall,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    "Twist: ${current.twist}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = {
                            if (gamePrompts.size > 1) idx = (idx + 1) % gamePrompts.size
                            if (players.isNotEmpty()) pickedPlayer = players.random()
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Next + Pick")
                    }
                    Button(
                        onClick = { idx = (idx + 1) % gamePrompts.size },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = selectedGame.accentColor)
                    ) {
                        Text("Next Card")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                    }
                }
            }
        }

        // Group Discussion Timer
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.Timer, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        String.format("%02d:%02d", timer.remainingSeconds / 60, timer.remainingSeconds % 60),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    listOf(20 to "20s", 60 to "1m", 120 to "2m").forEach { (sec, lbl) ->
                        FilterChip(selected = timer.totalSeconds == sec, onClick = { onSetTimer(sec) }, label = { Text(lbl) })
                    }
                    IconButton(onClick = onToggleTimer) {
                        Icon(if (timer.isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = "Toggle timer")
                    }
                    IconButton(onClick = onResetTimer) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Reset timer")
                    }
                }
            }
        }
    }
}
