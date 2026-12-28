package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.data.model.ChallengeItem
import com.example.ui.components.SectionHeader
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.theme.GoldBadge
import com.example.ui.viewmodel.TalkDeckSnapshot

@Composable
fun ChallengesScreen(
    challenges: List<ChallengeItem>,
    snapshot: TalkDeckSnapshot,
    onCompleteStep: (String, Int, Int) -> Unit,
    onReset: (String) -> Unit,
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
                title = "Challenges",
                subtitle = "${snapshot.prefs.points} pts · ${snapshot.prefs.streakDays}d streak",
                onBack = onBack
            )
        }

        // Badges Strip
        item {
            SectionHeader(title = "Your Badges")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(snapshot.badges, key = { it.id }) { badge ->
                    Surface(
                        modifier = Modifier.width(150.dp),
                        shape = RoundedCornerShape(18.dp),
                        color = if (badge.isEarned) GoldBadge.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(
                            1.dp,
                            if (badge.isEarned) GoldBadge.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(
                                if (badge.isEarned) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = if (badge.isEarned) GoldBadge else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(badge.title, style = MaterialTheme.typography.titleSmall)
                            Text("${badge.pointsNeeded} pts", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        item { SectionHeader(title = "All Challenges") }

        items(challenges, key = { it.id }) { ch ->
            val prog = snapshot.challengeProgress[ch.id]
            val doneDays = prog?.completedDays ?: 0
            val finished = doneDays >= ch.totalDays
            val nextPrompt = ch.prompts.getOrNull(doneDays.coerceAtMost(ch.prompts.lastIndex)).orEmpty()

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, ch.accentColor.copy(alpha = if (finished) 0.7f else 0.35f))
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${ch.categoryLabel.uppercase()} · +${ch.pointsReward} PTS", style = MaterialTheme.typography.labelSmall, color = ch.accentColor)
                            Text(ch.title, style = MaterialTheme.typography.titleLarge)
                            Text(ch.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (finished) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = "Done", tint = ch.accentColor, modifier = Modifier.size(28.dp))
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LinearProgressIndicator(
                            progress = { doneDays.toFloat() / ch.totalDays.coerceAtLeast(1) },
                            modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(99.dp)),
                            color = ch.accentColor,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                        Text("$doneDays/${ch.totalDays}", style = MaterialTheme.typography.labelMedium)
                    }

                    if (!finished) {
                        Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                            Text(
                                nextPrompt,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.fillMaxWidth().padding(12.dp)
                            )
                        }
                        Button(
                            onClick = { onCompleteStep(ch.id, ch.totalDays, ch.pointsReward) },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ch.accentColor),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(if (ch.totalDays == 1) "Mark Done" else "Finish Day ${doneDays + 1}")
                        }
                    } else {
                        OutlinedButton(
                            onClick = { onReset(ch.id) },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Play Again (${ch.badgeName})")
                        }
                    }
                }
            }
        }
    }
}
