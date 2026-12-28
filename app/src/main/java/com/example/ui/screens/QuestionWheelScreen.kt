package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.ui.components.MoodPill
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.theme.AmberSpark
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.EmeraldGrowth
import com.example.ui.theme.GoldBadge
import com.example.ui.theme.LavenderMind
import com.example.ui.theme.RoseHeart
import com.example.ui.theme.SkyTech
import com.example.ui.theme.TealWave
import com.example.ui.viewmodel.TalkDeckSnapshot
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun QuestionWheelScreen(
    snapshot: TalkDeckSnapshot,
    onPickRandom: (String?, Mood?, Set<String>) -> QuestionItem,
    onStartDeckFromResult: (QuestionItem, String?, Mood?) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val scope = rememberCoroutineScope()
    val rotation = remember { Animatable(0f) }

    var selectedCatId by remember { mutableStateOf<String?>(null) }
    var selectedMood by remember { mutableStateOf<Mood?>(null) }
    var isSpinning by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<QuestionItem?>(null) }
    var seenIds by remember { mutableStateOf(setOf<String>()) }

    val sliceColors = listOf(AmberSpark, TealWave, RoseHeart, LavenderMind, GoldBadge, EmeraldGrowth, SkyTech, CoralAlert)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = "Question Wheel",
                subtitle = "Spin and let luck pick your next talk",
                onBack = onBack
            )
        }

        // Category Filter Row
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedCatId == null,
                        onClick = { selectedCatId = null },
                        label = { Text("All Topics") }
                    )
                }
                items(snapshot.categories, key = { it.id }) { cat ->
                    FilterChip(
                        selected = selectedCatId == cat.id,
                        onClick = { selectedCatId = if (selectedCatId == cat.id) null else cat.id },
                        label = { Text(cat.shortName) }
                    )
                }
            }
        }

        // Mood Filter Row
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedMood == null,
                        onClick = { selectedMood = null },
                        label = { Text("Any Mood") }
                    )
                }
                items(Mood.entries.take(8)) { mood ->
                    FilterChip(
                        selected = selectedMood == mood,
                        onClick = { selectedMood = if (selectedMood == mood) null else mood },
                        label = { Text(mood.label) }
                    )
                }
            }
        }

        // Animated Wheel
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 310.dp)
                    .aspectRatio(1f)
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val diameter = size.minDimension
                    val radius = diameter / 2f
                    val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                    val sweep = 360f / sliceColors.size

                    rotate(degrees = rotation.value, pivot = center) {
                        sliceColors.forEachIndexed { idx, color ->
                            drawArc(
                                color = color,
                                startAngle = idx * sweep,
                                sweepAngle = sweep,
                                useCenter = true,
                                topLeft = topLeft,
                                size = Size(diameter, diameter)
                            )
                            drawArc(
                                color = Color(0xFF0E1117),
                                startAngle = idx * sweep,
                                sweepAngle = sweep,
                                useCenter = true,
                                topLeft = topLeft,
                                size = Size(diameter, diameter),
                                alpha = 0.08f
                            )
                        }
                        drawCircle(color = Color(0xFF161B26), radius = radius * 0.22f, center = center)
                        drawCircle(color = Color(0xFFF5F2EA), radius = radius * 0.14f, center = center)
                    }

                    // Pointer arrow at top
                    val arrow = Path().apply {
                        moveTo(center.x, topLeft.y + 22f)
                        lineTo(center.x - 20f, topLeft.y - 12f)
                        lineTo(center.x + 20f, topLeft.y - 12f)
                        close()
                    }
                    drawPath(arrow, color = Color(0xFFF5F2EA))
                }
            }
        }

        // Spin button
        item {
            Button(
                enabled = !isSpinning,
                onClick = {
                    isSpinning = true
                    scope.launch {
                        val spinAmount = 1440f + Random.nextFloat() * 1080f
                        rotation.animateTo(
                            targetValue = rotation.value + spinAmount,
                            animationSpec = tween(durationMillis = 2200, easing = CubicBezierEasing(0.16f, 1f, 0.3f, 1f))
                        )
                        val picked = onPickRandom(selectedCatId, selectedMood, seenIds)
                        result = picked
                        seenIds = (seenIds + picked.id).take(12).toSet()
                        isSpinning = false
                    }
                },
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .height(54.dp)
                    .testTag("wheel_spin_button"),
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.size(6.dp))
                Text(if (isSpinning) "Spinning..." else "Spin the Wheel!")
            }
        }

        // Result Card
        val res = result
        if (res != null) {
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.2.dp, res.mood.accentColor.copy(alpha = 0.55f))
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        MoodPill(res.mood)
                        Text(
                            res.text,
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            "Follow-up: ${res.followUp}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Button(
                            onClick = { onStartDeckFromResult(res, selectedCatId, selectedMood) },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Start Talking About This")
                        }
                    }
                }
            }
        }
    }
}
