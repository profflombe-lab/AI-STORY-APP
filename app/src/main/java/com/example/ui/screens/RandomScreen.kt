package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.Partner
import com.example.data.model.QuestionType
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.TalkDeckSnapshot

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RandomScreen(
    snapshot: TalkDeckSnapshot,
    onGenerate: (String?, Mood?, Partner?, QuestionType?, DepthLevel?, String) -> Boolean,
    onOpenWheel: () -> Unit,
    onOpenMenu: () -> Unit = {}
) {
    var selectedCatId by remember { mutableStateOf<String?>(null) }
    var selectedMood by remember { mutableStateOf<Mood?>(null) }
    var selectedPartner by remember { mutableStateOf<Partner?>(snapshot.prefs.defaultPartner.takeIf { it != Partner.ANYONE }) }
    var selectedType by remember { mutableStateOf<QuestionType?>(null) }
    var selectedDepth by remember { mutableStateOf<DepthLevel?>(null) }
    var emptyNotice by remember { mutableStateOf(false) }

    val matchCount = remember(snapshot.questions, selectedCatId, selectedMood, selectedPartner, selectedType, selectedDepth) {
        snapshot.questions.count { q ->
            (selectedCatId == null || q.categoryId == selectedCatId) &&
                (selectedMood == null || q.mood == selectedMood) &&
                (selectedPartner == null || selectedPartner == Partner.ANYONE || q.partners.contains(selectedPartner) || q.partners.contains(Partner.ANYONE)) &&
                (selectedType == null || q.type == selectedType) &&
                (selectedDepth == null || q.depth == selectedDepth)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            TalkDeckTopBar(
                title = "Random Mix",
                subtitle = "Pick filters or go 100% surprise",
                onMenu = onOpenMenu
            )
        }

        // Big Actions Card
        item {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "$matchCount cards match right now",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (emptyNotice) {
                        Text(
                            text = "No cards match all those filters together. Clear one filter to keep going!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    Button(
                        onClick = {
                            emptyNotice = !onGenerate(
                                selectedCatId,
                                selectedMood,
                                selectedPartner,
                                selectedType,
                                selectedDepth,
                                "Custom Random Mix"
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("random_start_filtered_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Rounded.Shuffle, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Start Filtered Deck")
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = {
                                emptyNotice = false
                                onGenerate(null, null, null, null, null, "Total Surprise")
                            },
                            modifier = Modifier.weight(1f).height(48.dp).testTag("random_surprise_all_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Pure Surprise")
                        }
                        OutlinedButton(
                            onClick = onOpenWheel,
                            modifier = Modifier.weight(1f).height(48.dp).testTag("random_open_wheel_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.Casino, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Spin Wheel")
                        }
                    }
                }
            }
        }

        // Category Filter
        item {
            FilterSection("Topic") {
                FilterChip(selected = selectedCatId == null, onClick = { selectedCatId = null; emptyNotice = false }, label = { Text("Any") })
                snapshot.categories.forEach { cat ->
                    FilterChip(
                        selected = selectedCatId == cat.id,
                        onClick = { selectedCatId = if (selectedCatId == cat.id) null else cat.id; emptyNotice = false },
                        label = { Text(cat.shortName) }
                    )
                }
            }
        }

        // Mood Filter
        item {
            FilterSection("Mood") {
                FilterChip(selected = selectedMood == null, onClick = { selectedMood = null; emptyNotice = false }, label = { Text("Any") })
                Mood.entries.forEach { mood ->
                    FilterChip(
                        selected = selectedMood == mood,
                        onClick = { selectedMood = if (selectedMood == mood) null else mood; emptyNotice = false },
                        label = { Text(mood.label) }
                    )
                }
            }
        }

        // Partner Filter
        item {
            FilterSection("Who are you talking with?") {
                FilterChip(selected = selectedPartner == null, onClick = { selectedPartner = null; emptyNotice = false }, label = { Text("Anyone") })
                Partner.entries.filter { it != Partner.ANYONE }.forEach { partner ->
                    FilterChip(
                        selected = selectedPartner == partner,
                        onClick = { selectedPartner = if (selectedPartner == partner) null else partner; emptyNotice = false },
                        label = { Text(partner.label) }
                    )
                }
            }
        }

        // Depth & Type
        item {
            FilterSection("Depth") {
                FilterChip(selected = selectedDepth == null, onClick = { selectedDepth = null; emptyNotice = false }, label = { Text("Any") })
                DepthLevel.entries.forEach { depth ->
                    FilterChip(
                        selected = selectedDepth == depth,
                        onClick = { selectedDepth = if (selectedDepth == depth) null else depth; emptyNotice = false },
                        label = { Text(depth.label) }
                    )
                }
            }
        }

        item {
            FilterSection("Question Type") {
                FilterChip(selected = selectedType == null, onClick = { selectedType = null; emptyNotice = false }, label = { Text("Any") })
                QuestionType.entries.forEach { type ->
                    FilterChip(
                        selected = selectedType == type,
                        onClick = { selectedType = if (selectedType == type) null else type; emptyNotice = false },
                        label = { Text(type.label) }
                    )
                }
            }
        }

        item {
            OutlinedButton(
                onClick = {
                    selectedCatId = null
                    selectedMood = null
                    selectedPartner = null
                    selectedType = null
                    selectedDepth = null
                    emptyNotice = false
                },
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Clear All Filters")
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FilterSection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            content()
        }
    }
}
