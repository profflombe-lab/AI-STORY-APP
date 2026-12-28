package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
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
import com.example.data.model.QuestionItem
import com.example.ui.components.CompactQuestionCard
import com.example.ui.components.EmptyStateView
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.TalkDeckSnapshot

@Composable
fun SearchScreen(
    snapshot: TalkDeckSnapshot,
    onOpenDeck: (String, List<QuestionItem>, String?) -> Unit,
    onToggleSave: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    var query by remember { mutableStateOf("") }
    var selectedMood by remember { mutableStateOf<Mood?>(null) }
    var selectedDepth by remember { mutableStateOf<DepthLevel?>(null) }
    var selectedPartner by remember { mutableStateOf<Partner?>(null) }

    val catsMap = remember(snapshot.categories) { snapshot.categories.associateBy { it.id } }
    val results = remember(snapshot.questions, query, selectedMood, selectedDepth, selectedPartner) {
        val q = query.trim().lowercase()
        snapshot.questions.filter { item ->
            val catName = catsMap[item.categoryId]?.name.orEmpty().lowercase()
            val matchText = q.isEmpty() ||
                item.text.lowercase().contains(q) ||
                item.followUp.lowercase().contains(q) ||
                item.topic.lowercase().contains(q) ||
                item.subCategoryId.lowercase().contains(q) ||
                catName.contains(q) ||
                item.tags.any { it.lowercase().contains(q) }
            val matchMood = selectedMood == null || item.mood == selectedMood
            val matchDepth = selectedDepth == null || item.depth == selectedDepth
            val matchPartner = selectedPartner == null || item.partners.contains(selectedPartner) || item.partners.contains(Partner.ANYONE)
            matchText && matchMood && matchDepth && matchPartner
        }.sortedByDescending { it.popularity }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TalkDeckTopBar(title = "Search", subtitle = "${results.size} matches", onBack = onBack)
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Type a word, topic, or tag...") },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("search_input")
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(Mood.entries) { m ->
                FilterChip(
                    selected = selectedMood == m,
                    onClick = { selectedMood = if (selectedMood == m) null else m },
                    label = { Text(m.label) }
                )
            }
            items(DepthLevel.entries) { d ->
                FilterChip(
                    selected = selectedDepth == d,
                    onClick = { selectedDepth = if (selectedDepth == d) null else d },
                    label = { Text(d.label) }
                )
            }
            items(Partner.entries.filter { it != Partner.ANYONE }) { p ->
                FilterChip(
                    selected = selectedPartner == p,
                    onClick = { selectedPartner = if (selectedPartner == p) null else p },
                    label = { Text(p.label) }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (results.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Rounded.Search,
                        title = "No matching cards",
                        message = "Try a simpler word or clear one of your filters."
                    )
                }
            } else {
                items(results, key = { it.id }) { q ->
                    CompactQuestionCard(
                        question = q,
                        isSaved = snapshot.questionStates[q.id]?.isSaved == true,
                        isDiscussed = snapshot.questionStates[q.id]?.isDiscussed == true,
                        onClick = { onOpenDeck("Search Results", results, q.id) },
                        onSaveToggle = { onToggleSave(q.id) }
                    )
                }
            }
        }
    }
}
