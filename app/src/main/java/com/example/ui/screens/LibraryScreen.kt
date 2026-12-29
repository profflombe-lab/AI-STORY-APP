package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.FileDownload
import androidx.compose.material.icons.rounded.FileUpload
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.CollectionEntity
import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType
import com.example.ui.components.CompactQuestionCard
import com.example.ui.components.EmptyStateView
import com.example.ui.components.TalkDeckTopBar
import com.example.ui.viewmodel.TalkDeckSnapshot
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    snapshot: TalkDeckSnapshot,
    onOpenDeck: (String, List<QuestionItem>, String?) -> Unit,
    onToggleSave: (String) -> Unit,
    onCreateCollection: (String, String) -> Unit,
    onRenameCollection: (CollectionEntity, String, String) -> Unit,
    onDeleteCollection: (String) -> Unit,
    onSaveCustomCategory: (String?, String, String) -> Unit,
    onDeleteCustomCategory: (String) -> Unit,
    onSaveCustomQuestion: (String?, String, String, String, String, Mood, QuestionType, DepthLevel) -> Unit,
    onDeleteCustomQuestion: (String) -> Unit,
    onClearHistory: () -> Unit,
    onExportJson: suspend () -> String,
    onImportJson: suspend (String) -> Int,
    onOpenMenu: () -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var tabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Collections", "Saved", "My Cards", "History")

    var showNewColDialog by remember { mutableStateOf(false) }
    var editingCol by remember { mutableStateOf<CollectionEntity?>(null) }
    var showNewCardDialog by remember { mutableStateOf(false) }
    var editingCard by remember { mutableStateOf<QuestionItem?>(null) }
    var showNewCatDialog by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val json = onExportJson()
                    context.contentResolver.openOutputStream(uri)?.use { it.write(json.toByteArray()) }
                }.onSuccess {
                    Toast.makeText(context, "Backup saved!", Toast.LENGTH_SHORT).show()
                }.onFailure {
                    Toast.makeText(context, "Could not save backup.", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val text = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: ""
                    onImportJson(text)
                }.onSuccess { count ->
                    Toast.makeText(context, "Loaded $count items!", Toast.LENGTH_SHORT).show()
                }.onFailure {
                    Toast.makeText(context, "Backup file was not valid.", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TalkDeckTopBar(
            title = "My Library",
            subtitle = "Private on your phone · Export & import anytime",
            onMenu = onOpenMenu,
            actions = {
                IconButton(onClick = { exportLauncher.launch("talkdeck_backup.json") }) {
                    Icon(Icons.Rounded.FileUpload, contentDescription = "Export backup")
                }
                IconButton(onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) }) {
                    Icon(Icons.Rounded.FileDownload, contentDescription = "Import backup")
                }
            }
        )

        PrimaryTabRow(selectedTabIndex = tabIndex) {
            tabs.forEachIndexed { idx, title ->
                Tab(
                    selected = tabIndex == idx,
                    onClick = { tabIndex = idx },
                    text = { Text(title, maxLines = 1) }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when (tabIndex) {
                0 -> {
                    item {
                        Button(
                            onClick = { showNewColDialog = true },
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("new_collection_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("New Collection")
                        }
                    }
                    items(snapshot.collections, key = { it.id }) { col ->
                        val ids = snapshot.collectionItems.filter { it.collectionId == col.id }.map { it.questionId }.toSet()
                        val qs = snapshot.questions.filter { it.id in ids }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .clickable {
                                    if (qs.isNotEmpty()) onOpenDeck(col.name, qs, null)
                                    else Toast.makeText(context, "Save cards to this collection first!", Toast.LENGTH_SHORT).show()
                                },
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(Icons.Rounded.Folder, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(col.name, style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        "${qs.size} cards · ${col.description}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                }
                                if (!col.isBuiltIn) {
                                    IconButton(onClick = { editingCol = col }) {
                                        Icon(Icons.Rounded.Edit, contentDescription = "Edit collection")
                                    }
                                    IconButton(onClick = { onDeleteCollection(col.id) }) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete collection", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }
                1 -> {
                    if (snapshot.savedQuestions.isEmpty()) {
                        item {
                            EmptyStateView(
                                icon = Icons.Rounded.BookmarkBorder,
                                title = "Nothing saved yet",
                                message = "Tap Save on any question card to keep your favorites right here."
                            )
                        }
                    } else {
                        items(snapshot.savedQuestions, key = { it.id }) { q ->
                            CompactQuestionCard(
                                question = q,
                                isSaved = true,
                                isDiscussed = snapshot.questionStates[q.id]?.isDiscussed == true,
                                onClick = { onOpenDeck("Saved Cards", snapshot.savedQuestions, q.id) },
                                onSaveToggle = { onToggleSave(q.id) }
                            )
                        }
                    }
                }
                2 -> {
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { editingCard = null; showNewCardDialog = true },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("add_custom_card_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.Add, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Add Question")
                            }
                            OutlinedButton(
                                onClick = { showNewCatDialog = true },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Add Topic")
                            }
                        }
                    }
                    if (snapshot.customCategories.isNotEmpty()) {
                        item { Text("My Custom Topics", style = MaterialTheme.typography.titleSmall) }
                        items(snapshot.customCategories, key = { it.id }) { c ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(c.name, style = MaterialTheme.typography.titleSmall)
                                        Text(c.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    IconButton(onClick = { onDeleteCustomCategory(c.id) }) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete topic", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                    if (snapshot.customQuestions.isEmpty()) {
                        item {
                            EmptyStateView(
                                icon = Icons.Rounded.Add,
                                title = "Write your own cards",
                                message = "Your personal questions stay separate from built-in decks and work offline."
                            )
                        }
                    } else {
                        items(snapshot.customQuestions, key = { it.id }) { q ->
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f))
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(q.topic, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary, modifier = Modifier.weight(1f))
                                        IconButton(onClick = { editingCard = q; showNewCardDialog = true }) {
                                            Icon(Icons.Rounded.Edit, contentDescription = "Edit card")
                                        }
                                        IconButton(onClick = { onDeleteCustomQuestion(q.id) }) {
                                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete card", tint = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                    Text(
                                        q.text,
                                        style = MaterialTheme.typography.titleMedium,
                                        modifier = Modifier.clickable { onOpenDeck("My Cards", snapshot.customQuestions, q.id) }
                                    )
                                    Text("Follow-up: ${q.followUp}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
                3 -> {
                    if (snapshot.history.isEmpty()) {
                        item {
                            EmptyStateView(
                                icon = Icons.Rounded.History,
                                title = "No history yet",
                                message = "Cards you open will show up here."
                            )
                        }
                    } else {
                        item {
                            OutlinedButton(onClick = onClearHistory, modifier = Modifier.fillMaxWidth().height(48.dp)) {
                                Text("Clear History")
                            }
                        }
                        val qMap = snapshot.questions.associateBy { it.id }
                        items(snapshot.history.distinctBy { it.questionId }.take(30), key = { it.id }) { h ->
                            val q = qMap[h.questionId]
                            if (q != null) {
                                CompactQuestionCard(
                                    question = q,
                                    isSaved = snapshot.questionStates[q.id]?.isSaved == true,
                                    isDiscussed = snapshot.questionStates[q.id]?.isDiscussed == true,
                                    onClick = { onOpenDeck("Recent", listOf(q), q.id) },
                                    onSaveToggle = { onToggleSave(q.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showNewColDialog) {
        CollectionFormDialog(
            title = "New Collection",
            initName = "",
            initDesc = "",
            onConfirm = { n, d -> onCreateCollection(n, d); showNewColDialog = false },
            onDismiss = { showNewColDialog = false }
        )
    }

    editingCol?.let { col ->
        CollectionFormDialog(
            title = "Rename Collection",
            initName = col.name,
            initDesc = col.description,
            onConfirm = { n, d -> onRenameCollection(col, n, d); editingCol = null },
            onDismiss = { editingCol = null }
        )
    }

    if (showNewCatDialog) {
        CollectionFormDialog(
            title = "New Personal Topic",
            initName = "",
            initDesc = "",
            onConfirm = { n, d -> onSaveCustomCategory(null, n, d); showNewCatDialog = false },
            onDismiss = { showNewCatDialog = false }
        )
    }

    if (showNewCardDialog) {
        val card = editingCard
        var qText by remember { mutableStateOf(card?.text.orEmpty()) }
        var fText by remember { mutableStateOf(card?.followUp.orEmpty()) }
        var topic by remember { mutableStateOf(card?.topic.orEmpty()) }
        var selectedMood by remember { mutableStateOf(card?.mood ?: Mood.CASUAL) }
        var selectedCatId by remember { mutableStateOf(card?.categoryId ?: snapshot.categories.first().id) }
        var catMenuOpen by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showNewCardDialog = false },
            title = { Text(if (card == null) "Add My Question" else "Edit Question") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = qText, onValueChange = { qText = it }, label = { Text("Your question") }, minLines = 2)
                    OutlinedTextField(value = fText, onValueChange = { fText = it }, label = { Text("Follow-up question") }, singleLine = true)
                    OutlinedTextField(value = topic, onValueChange = { topic = it }, label = { Text("Short topic label") }, singleLine = true)
                    ExposedDropdownMenuBox(expanded = catMenuOpen, onExpandedChange = { catMenuOpen = it }) {
                        val activeCat = snapshot.categories.find { it.id == selectedCatId }
                        OutlinedTextField(
                            value = activeCat?.shortName ?: "Topic",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Category") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = catMenuOpen) },
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(expanded = catMenuOpen, onDismissRequest = { catMenuOpen = false }) {
                            snapshot.categories.forEach { cat ->
                                DropdownMenuItem(
                                    text = { Text(cat.name) },
                                    onClick = { selectedCatId = cat.id; catMenuOpen = false }
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    enabled = qText.isNotBlank(),
                    onClick = {
                        onSaveCustomQuestion(card?.id, qText, fText, selectedCatId, topic, selectedMood, QuestionType.OPEN, DepthLevel.MEDIUM)
                        showNewCardDialog = false
                    }
                ) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { showNewCardDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun CollectionFormDialog(
    title: String,
    initName: String,
    initDesc: String,
    onConfirm: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf(initName) }
    var desc by remember { mutableStateOf(initDesc) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, singleLine = true)
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Short description") }, singleLine = true)
            }
        },
        confirmButton = {
            Button(enabled = name.isNotBlank(), onClick = { onConfirm(name, desc) }) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
