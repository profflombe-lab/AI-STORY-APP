package com.example

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.TheaterComedy
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType
import com.example.data.repository.GeneratedCard
import com.example.ui.navigation.Routes
import com.example.ui.screens.AiAssistantScreen
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.ChallengesScreen
import com.example.ui.screens.CouplesModeScreen
import com.example.ui.screens.CustomTopicAiScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.GroupGamesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.QuestionDeckScreen
import com.example.ui.screens.QuestionWheelScreen
import com.example.ui.screens.RandomScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.ScenariosScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SelfDiscoveryScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TopicQuestionsScreen
import com.example.ui.theme.TalkDeckTheme
import com.example.ui.viewmodel.AiAssistantViewModel
import com.example.ui.viewmodel.AiToolMode
import com.example.ui.viewmodel.RewriteTone
import com.example.ui.viewmodel.TalkDeckViewModel
import kotlinx.coroutines.launch

private data class NavTabItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val phoneBottomTabs = listOf(
    NavTabItem(Routes.HOME, "Home", Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    NavTabItem(Routes.EXPLORE, "Explore", Icons.Rounded.Explore, Icons.Outlined.Explore, "nav_explore"),
    NavTabItem(Routes.CATEGORIES, "Topics", Icons.Rounded.Category, Icons.Outlined.Category, "nav_categories"),
    NavTabItem(Routes.RANDOM, "Random", Icons.Rounded.Shuffle, Icons.Outlined.Shuffle, "nav_random"),
    NavTabItem(Routes.LIBRARY, "Library", Icons.Rounded.Folder, Icons.Outlined.Folder, "nav_library")
)

private val expandedRailTabs = phoneBottomTabs + listOf(
    NavTabItem(Routes.SAVED, "Saved", Icons.Rounded.Bookmark, Icons.Outlined.BookmarkBorder, "nav_saved"),
    NavTabItem(Routes.SETTINGS, "Settings", Icons.Rounded.Settings, Icons.Outlined.Settings, "nav_settings")
)

private val topLevelRoutes = setOf(
    Routes.HOME, Routes.EXPLORE, Routes.CATEGORIES, Routes.RANDOM, Routes.LIBRARY
)

@Composable
fun TalkDeckApp(
    viewModel: TalkDeckViewModel,
    aiViewModel: AiAssistantViewModel
) {
    val snapshot by viewModel.snapshot.collectAsStateWithLifecycle()
    val deckState by viewModel.deckState.collectAsStateWithLifecycle()
    val topicListState by viewModel.topicListState.collectAsStateWithLifecycle()
    val timerState by viewModel.timerState.collectAsStateWithLifecycle()
    val aiState by aiViewModel.uiState.collectAsStateWithLifecycle()
    val pendingAutoDeck by aiViewModel.pendingAutoDeck.collectAsStateWithLifecycle()
    val deckQuestionAiStates by aiViewModel.deckQuestionAiStates.collectAsStateWithLifecycle()
    val moreQuestionsState by aiViewModel.moreQuestionsState.collectAsStateWithLifecycle()
    val aiPrefill by viewModel.aiPrefillQuestion.collectAsStateWithLifecycle()

    TalkDeckTheme(
        darkTheme = snapshot.prefs.darkMode,
        textSizeOption = snapshot.prefs.textSize
    ) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = backStackEntry?.destination
        val currentRoute = currentDestination?.route
        val showChrome = currentRoute in topLevelRoutes || currentRoute == Routes.SAVED || currentRoute == Routes.SETTINGS

        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val drawerScope = rememberCoroutineScope()

        val navigateTab: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        val drawerNavigate: (String, Boolean) -> Unit = { route, isTab ->
            drawerScope.launch { drawerState.close() }
            if (isTab) {
                navigateTab(route)
            } else {
                navController.navigate(route) { launchSingleTop = true }
            }
        }

        val openMenu: () -> Unit = {
            drawerScope.launch { drawerState.open() }
        }

        val openDeck: (String, List<QuestionItem>, String?) -> Unit = { title, list, startId ->
            viewModel.openDeck(title, list, startId)
            navController.navigate(Routes.DECK) { launchSingleTop = true }
        }

        val openTopicList: (String, List<QuestionItem>, Boolean) -> Unit = { title, list, isAi ->
            viewModel.openTopicList(title, list, isAi)
            navController.navigate(Routes.TOPIC_QUESTIONS) { launchSingleTop = true }
        }

        val saveGeneratedCards: (String, List<GeneratedCard>, Mood) -> Unit = { topicTitle, cards, mood ->
            cards.forEach { c ->
                viewModel.saveCustomQuestion(
                    id = null,
                    text = c.question,
                    followUp = c.followUp,
                    categoryId = "personal_growth",
                    topic = topicTitle.take(22).ifBlank { "Saved Ideas" },
                    mood = mood,
                    type = QuestionType.OPEN,
                    depth = DepthLevel.MEDIUM
                )
            }
        }

        val buildAiQuestionItems: (String, List<GeneratedCard>, Mood) -> List<QuestionItem> = { topicTitle, cards, mood ->
            val stamp = System.currentTimeMillis()
            cards.mapIndexed { idx, c ->
                QuestionItem(
                    id = "ai_temp_${stamp}_$idx",
                    text = c.question,
                    followUp = c.followUp,
                    categoryId = "personal_growth",
                    subCategoryId = "ai",
                    topic = topicTitle.take(22).ifBlank { "Custom Topic" },
                    mood = mood,
                    type = QuestionType.OPEN,
                    depth = DepthLevel.MEDIUM,
                    partners = listOf(snapshot.prefs.defaultPartner),
                    isCustom = false
                )
            }
        }

        val playGeneratedDeck: (String, List<GeneratedCard>, Mood) -> Unit = { topicTitle, cards, mood ->
            val tempDeck = buildAiQuestionItems(topicTitle, cards, mood)
            openDeck(topicTitle.ifBlank { "Custom Topic Deck" }, tempDeck, tempDeck.firstOrNull()?.id)
        }

        val openGeneratedTopicList: (String, List<GeneratedCard>, Mood) -> Unit = { topicTitle, cards, mood ->
            val items = buildAiQuestionItems(topicTitle, cards, mood)
            openTopicList(topicTitle.ifBlank { "Custom Topic" }, items, true)
        }

        LaunchedEffect(pendingAutoDeck?.id) {
            val pending = pendingAutoDeck ?: return@LaunchedEffect
            val mood = Mood.entries.firstOrNull { it.label.equals(pending.moodLabel, ignoreCase = true) } ?: Mood.DEEP
            openGeneratedTopicList(pending.topicTitle, pending.cards, mood)
            aiViewModel.consumePendingAutoDeck()
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = showChrome,
            drawerContent = {
                TalkDeckDrawerSheet(
                    currentRoute = currentRoute,
                    topicCount = snapshot.categories.size,
                    questionCount = snapshot.questions.size,
                    streakDays = snapshot.prefs.streakDays,
                    totalPoints = snapshot.prefs.points,
                    onNavigate = drawerNavigate
                )
            }
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 700.dp

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    bottomBar = {
                        if (!useRail && currentRoute in topLevelRoutes) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                windowInsets = WindowInsets.navigationBars
                            ) {
                                phoneBottomTabs.forEach { tab ->
                                    val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateTab(tab.route) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tab.label
                                            )
                                        },
                                        label = { Text(tab.label, maxLines = 1) },
                                        modifier = Modifier.testTag(tab.testTag)
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (useRail && showChrome) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                expandedRailTabs.forEach { tab ->
                                    val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { navigateTab(tab.route) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tab.label
                                            )
                                        },
                                        label = { Text(tab.label, maxLines = 1) },
                                        modifier = Modifier.testTag(tab.testTag)
                                    )
                                }
                            }
                        }

                        NavHost(
                            navController = navController,
                            startDestination = Routes.HOME,
                            modifier = Modifier.weight(1f)
                        ) {
                            composable(Routes.HOME) {
                                val qotd = remember(snapshot.questions) { viewModel.questionOfTheDay() }
                                val topic = remember { viewModel.topicOfTheDay() }
                                val recommended = remember(snapshot.questions, snapshot.prefs.defaultPartner, snapshot.questionStates) {
                                    viewModel.recommendedQuestions()
                                }
                                val dailyCh = viewModel.challenges.first()
                                val dailyDone = (snapshot.challengeProgress[dailyCh.id]?.completedDays ?: 0) >= dailyCh.totalDays

                                HomeScreen(
                                    snapshot = snapshot,
                                    qotd = qotd,
                                    topicOfDay = topic,
                                    recommended = recommended,
                                    dailyChallengePrompt = dailyCh.prompts.first(),
                                    dailyChallengeDone = dailyDone,
                                    onOpenDeck = openDeck,
                                    onRandomClick = {
                                        viewModel.openFilteredRandom(title = "Random Deck")
                                        navController.navigate(Routes.DECK) { launchSingleTop = true }
                                    },
                                    onOpenSearch = { navController.navigate(Routes.SEARCH) },
                                    onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                                    onOpenSaved = { navController.navigate(Routes.SAVED) },
                                    onOpenCategories = { navigateTab(Routes.CATEGORIES) },
                                    onOpenCouples = { navController.navigate(Routes.COUPLES) },
                                    onOpenGames = { navController.navigate(Routes.GROUP_GAMES) },
                                    onOpenChallenges = { navController.navigate(Routes.CHALLENGES) },
                                    onOpenWheel = { navController.navigate(Routes.WHEEL) },
                                    onOpenAi = { navController.navigate(Routes.AI_ASSISTANT) },
                                    onSaveToggle = viewModel::toggleSave,
                                    onOpenMenu = openMenu
                                )
                            }

                            composable(Routes.EXPLORE) {
                                ExploreScreen(
                                    snapshot = snapshot,
                                    onOpenDeck = openDeck,
                                    onOpenSearch = { navController.navigate(Routes.SEARCH) },
                                    onOpenScenarios = { navController.navigate(Routes.SCENARIOS) },
                                    onOpenCouples = { navController.navigate(Routes.COUPLES) },
                                    onOpenGames = { navController.navigate(Routes.GROUP_GAMES) },
                                    onOpenSelfDiscovery = { navController.navigate(Routes.SELF_DISCOVERY) },
                                    onOpenChallenges = { navController.navigate(Routes.CHALLENGES) },
                                    onOpenWheel = { navController.navigate(Routes.WHEEL) },
                                    onOpenAi = { navController.navigate(Routes.AI_ASSISTANT) },
                                    onSaveToggle = viewModel::toggleSave,
                                    onOpenMenu = openMenu
                                )
                            }

                            composable(Routes.CATEGORIES) {
                                CategoriesScreen(
                                    snapshot = snapshot,
                                    onMenu = openMenu,
                                    onOpenDeck = { title, list, _ ->
                                        openTopicList(title, list, false)
                                    },
                                    onOpenSearch = { navController.navigate(Routes.SEARCH) },
                                    onOpenCustomTopicAi = {
                                        aiViewModel.clearResult()
                                        navController.navigate(Routes.CUSTOM_TOPIC_AI) { launchSingleTop = true }
                                    }
                                )
                            }

                            composable(Routes.CUSTOM_TOPIC_AI) {
                                CustomTopicAiScreen(
                                    aiState = aiState,
                                    defaultPartnerLabel = snapshot.prefs.defaultPartner.label,
                                    onGenerate = { topic, count, mood ->
                                        aiViewModel.runTool(
                                            mode = AiToolMode.GENERATE,
                                            input = topic,
                                            partnerLabel = snapshot.prefs.defaultPartner.label,
                                            moodLabel = mood.label,
                                            rewriteTone = RewriteTone.DEEPER,
                                            questionCount = count
                                        )
                                    },
                                    onOpenMoreAiTools = { navController.navigate(Routes.AI_ASSISTANT) },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.TOPIC_QUESTIONS) {
                                TopicQuestionsScreen(
                                    topicList = topicListState,
                                    snapshot = snapshot,
                                    questionAiStates = deckQuestionAiStates,
                                    moreQuestionsState = moreQuestionsState,
                                    onBack = {
                                        aiViewModel.clearMoreQuestionsError()
                                        navController.popBackStack()
                                    },
                                    onOpenInDeck = { startId ->
                                        val start = startId ?: topicListState.questions.firstOrNull()?.id
                                        openDeck(topicListState.title, topicListState.questions, start)
                                    },
                                    onToggleSave = viewModel::toggleSave,
                                    onSaveAllAiQuestions = {
                                        topicListState.questions.forEach { q ->
                                            viewModel.saveCustomQuestion(
                                                id = null,
                                                text = q.text,
                                                followUp = q.followUp,
                                                categoryId = q.categoryId,
                                                topic = topicListState.title.take(22).ifBlank { "Saved Ideas" },
                                                mood = q.mood,
                                                type = q.type,
                                                depth = q.depth
                                            )
                                        }
                                    },
                                    onSuggestAnswers = { q, forceReload ->
                                        aiViewModel.toggleSuggestAnswers(
                                            questionId = q.id,
                                            questionText = q.text,
                                            partnerLabel = snapshot.prefs.defaultPartner.label,
                                            moodLabel = q.mood.label,
                                            forceReload = forceReload
                                        )
                                    },
                                    onShowRelatedQuestions = { q, forceReload ->
                                        aiViewModel.toggleRelatedQuestions(
                                            questionId = q.id,
                                            questionText = q.text,
                                            partnerLabel = snapshot.prefs.defaultPartner.label,
                                            moodLabel = q.mood.label,
                                            forceReload = forceReload
                                        )
                                    },
                                    onOpenAiRelated = { card, baseQ ->
                                        val newItem = QuestionItem(
                                            id = "ai_rel_${System.nanoTime()}",
                                            text = card.question,
                                            followUp = card.followUp,
                                            categoryId = baseQ.categoryId,
                                            subCategoryId = "ai",
                                            topic = baseQ.topic,
                                            mood = baseQ.mood,
                                            type = QuestionType.OPEN,
                                            depth = baseQ.depth,
                                            partners = listOf(snapshot.prefs.defaultPartner),
                                            isCustom = false
                                        )
                                        openDeck(baseQ.topic, listOf(newItem) + topicListState.questions, newItem.id)
                                    },
                                    onGenerateMore = { count ->
                                        val sampleQ = topicListState.questions.firstOrNull()
                                        val baseMood = sampleQ?.mood ?: Mood.DEEP
                                        val baseCat = sampleQ?.categoryId ?: "personal_growth"
                                        aiViewModel.generateMoreForDeck(
                                            deckTitle = topicListState.title,
                                            partnerLabel = snapshot.prefs.defaultPartner.label,
                                            moodLabel = baseMood.label,
                                            existingQuestions = topicListState.questions.map { it.text },
                                            count = count,
                                            onCardsReady = { cards ->
                                                val stamp = System.currentTimeMillis()
                                                val newItems = cards.mapIndexed { idx, c ->
                                                    QuestionItem(
                                                        id = "ai_list_more_${stamp}_$idx",
                                                        text = c.question,
                                                        followUp = c.followUp,
                                                        categoryId = baseCat,
                                                        subCategoryId = "ai",
                                                        topic = topicListState.title.take(22),
                                                        mood = baseMood,
                                                        type = QuestionType.OPEN,
                                                        depth = sampleQ?.depth ?: DepthLevel.MEDIUM,
                                                        partners = listOf(snapshot.prefs.defaultPartner),
                                                        isCustom = false
                                                    )
                                                }
                                                viewModel.appendQuestionsToTopicList(newItems)
                                            }
                                        )
                                    }
                                )
                            }

                            composable(Routes.RANDOM) {
                                RandomScreen(
                                    snapshot = snapshot,
                                    onGenerate = { cat, mood, partner, type, depth, title ->
                                        val ok = viewModel.openFilteredRandom(cat, mood, partner, type, depth, title)
                                        if (ok) navController.navigate(Routes.DECK) { launchSingleTop = true }
                                        ok
                                    },
                                    onOpenWheel = { navController.navigate(Routes.WHEEL) },
                                    onOpenMenu = openMenu
                                )
                            }

                            composable(Routes.DECK) {
                                val currentQ = deckState.currentQuestion
                                val related = remember(currentQ?.id, snapshot.questions) {
                                    currentQ?.let { viewModel.relatedQuestions(it) } ?: emptyList()
                                }
                                val currentAiState = currentQ?.let { deckQuestionAiStates[it.id] }
                                    ?: com.example.ui.viewmodel.DeckQuestionAiState()
                                QuestionDeckScreen(
                                    deck = deckState,
                                    snapshot = snapshot,
                                    timer = timerState,
                                    isSpeakingFlow = viewModel.audioHelper.isSpeaking,
                                    activeSoundFlow = viewModel.audioHelper.activeSound,
                                    relatedQuestions = related,
                                    questionAiState = currentAiState,
                                    moreQuestionsState = moreQuestionsState,
                                    onBack = {
                                        aiViewModel.clearMoreQuestionsError()
                                        navController.popBackStack()
                                    },
                                    onNext = viewModel::nextCard,
                                    onPrev = viewModel::prevCard,
                                    onRandom = viewModel::randomCardInDeck,
                                    onRestartDeck = viewModel::restartDeck,
                                    onToggleFollowUp = viewModel::toggleFollowUp,
                                    onToggleSave = viewModel::toggleSave,
                                    onToggleDiscussed = viewModel::toggleDiscussed,
                                    onSaveNote = viewModel::saveNote,
                                    onAddToCollection = { colId, qId -> viewModel.addToCollection(colId, qId) },
                                    onRemoveFromCollection = viewModel::removeFromCollection,
                                    onCreateCollection = { name -> viewModel.createCollection(name, "Personal collection") },
                                    onSpeak = viewModel::speakText,
                                    onAmbientSound = viewModel::setAmbientSound,
                                    onSetTimer = viewModel::setTimerDuration,
                                    onToggleTimer = viewModel::toggleTimer,
                                    onResetTimer = viewModel::resetTimer,
                                    onOpenRelated = { rq ->
                                        openDeck(rq.topic, listOf(rq) + related.filter { it.id != rq.id }, rq.id)
                                    },
                                    onOpenAiRelated = { card, mood ->
                                        val newItem = QuestionItem(
                                            id = "ai_rel_${System.nanoTime()}",
                                            text = card.question,
                                            followUp = card.followUp,
                                            categoryId = currentQ?.categoryId ?: "personal_growth",
                                            subCategoryId = "ai",
                                            topic = currentQ?.topic ?: "Related Ideas",
                                            mood = mood,
                                            type = QuestionType.OPEN,
                                            depth = currentQ?.depth ?: DepthLevel.MEDIUM,
                                            partners = listOf(snapshot.prefs.defaultPartner),
                                            isCustom = false
                                        )
                                        viewModel.appendQuestionsToDeck(listOf(newItem))
                                    },
                                    onSuggestAnswers = { q, forceReload ->
                                        aiViewModel.toggleSuggestAnswers(
                                            questionId = q.id,
                                            questionText = q.text,
                                            partnerLabel = snapshot.prefs.defaultPartner.label,
                                            moodLabel = q.mood.label,
                                            forceReload = forceReload
                                        )
                                    },
                                    onShowRelatedQuestions = { q, forceReload ->
                                        aiViewModel.toggleRelatedQuestions(
                                            questionId = q.id,
                                            questionText = q.text,
                                            partnerLabel = snapshot.prefs.defaultPartner.label,
                                            moodLabel = q.mood.label,
                                            forceReload = forceReload
                                        )
                                    },
                                    onGenerateMoreQuestions = { count ->
                                        val baseMood = currentQ?.mood ?: Mood.DEEP
                                        val baseCat = currentQ?.categoryId ?: "personal_growth"
                                        val baseTopic = currentQ?.topic ?: deckState.title.take(22)
                                        aiViewModel.generateMoreForDeck(
                                            deckTitle = deckState.title,
                                            partnerLabel = snapshot.prefs.defaultPartner.label,
                                            moodLabel = baseMood.label,
                                            existingQuestions = deckState.questions.map { it.text },
                                            count = count,
                                            onCardsReady = { cards ->
                                                val stamp = System.currentTimeMillis()
                                                val newItems = cards.mapIndexed { idx, c ->
                                                    QuestionItem(
                                                        id = "ai_more_${stamp}_$idx",
                                                        text = c.question,
                                                        followUp = c.followUp,
                                                        categoryId = baseCat,
                                                        subCategoryId = "ai",
                                                        topic = baseTopic,
                                                        mood = baseMood,
                                                        type = QuestionType.OPEN,
                                                        depth = currentQ?.depth ?: DepthLevel.MEDIUM,
                                                        partners = listOf(snapshot.prefs.defaultPartner),
                                                        isCustom = false
                                                    )
                                                }
                                                viewModel.appendQuestionsToDeck(newItems)
                                            }
                                        )
                                    },
                                    onSendToAi = { qText ->
                                        viewModel.sendQuestionToAi(qText)
                                        navController.navigate(Routes.AI_ASSISTANT)
                                    }
                                )
                            }

                            composable(Routes.LIBRARY) {
                                LibraryScreen(
                                    snapshot = snapshot,
                                    onOpenDeck = openDeck,
                                    onToggleSave = viewModel::toggleSave,
                                    onCreateCollection = viewModel::createCollection,
                                    onRenameCollection = viewModel::renameCollection,
                                    onDeleteCollection = viewModel::deleteCollection,
                                    onSaveCustomCategory = viewModel::saveCustomCategory,
                                    onDeleteCustomCategory = viewModel::deleteCustomCategory,
                                    onSaveCustomQuestion = viewModel::saveCustomQuestion,
                                    onDeleteCustomQuestion = viewModel::deleteCustomQuestion,
                                    onClearHistory = viewModel::clearHistory,
                                    onExportJson = { viewModel.exportBackupJson() },
                                    onImportJson = { json -> viewModel.importBackupJson(json) },
                                    onOpenMenu = openMenu
                                )
                            }

                            composable(Routes.SAVED) {
                                SavedScreen(
                                    snapshot = snapshot,
                                    onOpenDeck = openDeck,
                                    onToggleSave = viewModel::toggleSave,
                                    onToggleDiscussed = viewModel::toggleDiscussed,
                                    onClearHistory = viewModel::clearHistory,
                                    onGoExplore = { navigateTab(Routes.EXPLORE) },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.SETTINGS) {
                                SettingsScreen(
                                    prefs = snapshot.prefs,
                                    qotdText = viewModel.questionOfTheDay().text,
                                    onDarkMode = viewModel::setDarkMode,
                                    onTextSize = viewModel::setTextSize,
                                    onHaptics = viewModel::setHaptics,
                                    onDailyReminder = viewModel::setDailyReminder,
                                    onTtsSpeed = viewModel::setTtsSpeed,
                                    onDefaultPartner = viewModel::setDefaultPartner,
                                    onDisplayName = viewModel::setDisplayName,
                                    onDailyGoal = viewModel::setDailyGoal,
                                    onClearHistory = viewModel::clearHistory,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.SEARCH) {
                                SearchScreen(
                                    snapshot = snapshot,
                                    onOpenDeck = openDeck,
                                    onToggleSave = viewModel::toggleSave,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.SCENARIOS) {
                                ScenariosScreen(
                                    scenarios = snapshot.scenarios,
                                    onBack = { navController.popBackStack() },
                                    onAddScenario = { title, area, desc, mainQ, fUps, sides, mood ->
                                        viewModel.saveCustomScenario(null, title, area, desc, mainQ, fUps, sides, mood)
                                    },
                                    onDeleteScenario = viewModel::deleteCustomScenario
                                )
                            }

                            composable(Routes.COUPLES) {
                                CouplesModeScreen(
                                    prompts = viewModel.couplesPrompts,
                                    onBack = { navController.popBackStack() },
                                    onSpeak = viewModel::speakText
                                )
                            }

                            composable(Routes.GROUP_GAMES) {
                                GroupGamesScreen(
                                    prompts = viewModel.groupGamePrompts,
                                    playersCsv = snapshot.prefs.groupPlayersCsv,
                                    timer = timerState,
                                    onSavePlayers = viewModel::setGroupPlayers,
                                    onToggleTimer = viewModel::toggleTimer,
                                    onResetTimer = viewModel::resetTimer,
                                    onSetTimer = viewModel::setTimerDuration,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.SELF_DISCOVERY) {
                                SelfDiscoveryScreen(
                                    quizzes = viewModel.quizzes,
                                    savedResults = snapshot.quizResults,
                                    onSaveResult = viewModel::saveQuizResult,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.CHALLENGES) {
                                ChallengesScreen(
                                    challenges = viewModel.challenges,
                                    snapshot = snapshot,
                                    onCompleteStep = viewModel::completeChallengeStep,
                                    onReset = viewModel::resetChallenge,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.WHEEL) {
                                QuestionWheelScreen(
                                    snapshot = snapshot,
                                    onPickRandom = { catId, mood, seen ->
                                        viewModel.pickRandomQuestionNonRepeat(catId, mood, seen)
                                    },
                                    onStartDeckFromResult = { q, catId, mood ->
                                        val pool = viewModel.filterQuestions(categoryId = catId, mood = mood)
                                            .ifEmpty { snapshot.questions }
                                        openDeck("Wheel Spin", listOf(q) + pool.filter { it.id != q.id }.shuffled(), q.id)
                                    },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.AI_ASSISTANT) {
                                AiAssistantScreen(
                                    uiState = aiState,
                                    defaultPartner = snapshot.prefs.defaultPartner,
                                    prefillQuestion = aiPrefill,
                                    onConsumePrefill = viewModel::consumeAiPrefill,
                                    onGenerate = aiViewModel::runTool,
                                    onSaveToMyCards = { qText, fText, mood ->
                                        viewModel.saveCustomQuestion(
                                            id = null,
                                            text = qText,
                                            followUp = fText,
                                            categoryId = "personal_growth",
                                            topic = "Saved Ideas",
                                            mood = mood,
                                            type = QuestionType.OPEN,
                                            depth = DepthLevel.MEDIUM
                                        )
                                    },
                                    onSaveAllToMyCards = saveGeneratedCards,
                                    onPlayAsDeck = playGeneratedDeck,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TalkDeckDrawerSheet(
    currentRoute: String?,
    topicCount: Int,
    questionCount: Int,
    streakDays: Int,
    totalPoints: Int,
    onNavigate: (route: String, isTab: Boolean) -> Unit
) {
    ModalDrawerSheet(
        modifier = Modifier.widthIn(max = 312.dp),
        drawerContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Brand header
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "TalkDeck",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Better talks, closer people",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            shape = RoundedCornerShape(99.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "${streakDays}d streak",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(99.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = "$totalPoints pts",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            DrawerSectionLabel("Navigate")

            DrawerItemRow(
                label = "Home",
                icon = Icons.Rounded.Home,
                selected = currentRoute == Routes.HOME,
                testTag = "drawer_home",
                onClick = { onNavigate(Routes.HOME, true) }
            )
            DrawerItemRow(
                label = "Explore",
                icon = Icons.Rounded.Explore,
                selected = currentRoute == Routes.EXPLORE,
                testTag = "drawer_explore",
                onClick = { onNavigate(Routes.EXPLORE, true) }
            )
            DrawerItemRow(
                label = "Topics",
                icon = Icons.Rounded.Category,
                selected = currentRoute == Routes.CATEGORIES,
                badge = "$topicCount",
                testTag = "drawer_topics",
                onClick = { onNavigate(Routes.CATEGORIES, true) }
            )
            // Shortcut to the offline custom-topic question picker
            NavigationDrawerItem(
                label = {
                    Column {
                        Text("Create a Topic", fontWeight = FontWeight.SemiBold)
                        Text(
                            "Type any topic, get questions",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                    }
                },
                icon = { Icon(Icons.Rounded.Lightbulb, contentDescription = null) },
                selected = currentRoute == Routes.CUSTOM_TOPIC_AI,
                onClick = { onNavigate(Routes.CUSTOM_TOPIC_AI, false) },
                colors = NavigationDrawerItemDefaults.colors(
                    unselectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    unselectedIconColor = MaterialTheme.colorScheme.primary,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier
                    .padding(horizontal = 4.dp, vertical = 2.dp)
                    .testTag("drawer_custom_topic")
            )
            DrawerItemRow(
                label = "Random Mix",
                icon = Icons.Rounded.Shuffle,
                selected = currentRoute == Routes.RANDOM,
                testTag = "drawer_random",
                onClick = { onNavigate(Routes.RANDOM, true) }
            )
            DrawerItemRow(
                label = "Saved Cards",
                icon = Icons.Rounded.Bookmark,
                selected = currentRoute == Routes.SAVED,
                testTag = "drawer_saved",
                onClick = { onNavigate(Routes.SAVED, false) }
            )
            DrawerItemRow(
                label = "My Library",
                icon = Icons.Rounded.Folder,
                selected = currentRoute == Routes.LIBRARY,
                badge = "$questionCount",
                testTag = "drawer_library",
                onClick = { onNavigate(Routes.LIBRARY, true) }
            )

            HorizontalDivider(modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp))
            DrawerSectionLabel("Play & Grow")

            DrawerItemRow(
                label = "Couples Mode",
                icon = Icons.Rounded.Favorite,
                selected = currentRoute == Routes.COUPLES,
                testTag = "drawer_couples",
                onClick = { onNavigate(Routes.COUPLES, false) }
            )
            DrawerItemRow(
                label = "Group Games",
                icon = Icons.Rounded.Groups,
                selected = currentRoute == Routes.GROUP_GAMES,
                testTag = "drawer_games",
                onClick = { onNavigate(Routes.GROUP_GAMES, false) }
            )
            DrawerItemRow(
                label = "Real Scenarios",
                icon = Icons.Rounded.TheaterComedy,
                selected = currentRoute == Routes.SCENARIOS,
                testTag = "drawer_scenarios",
                onClick = { onNavigate(Routes.SCENARIOS, false) }
            )
            DrawerItemRow(
                label = "Self-Discovery",
                icon = Icons.Rounded.Psychology,
                selected = currentRoute == Routes.SELF_DISCOVERY,
                testTag = "drawer_self_discovery",
                onClick = { onNavigate(Routes.SELF_DISCOVERY, false) }
            )
            DrawerItemRow(
                label = "Challenges",
                icon = Icons.Rounded.EmojiEvents,
                selected = currentRoute == Routes.CHALLENGES,
                testTag = "drawer_challenges",
                onClick = { onNavigate(Routes.CHALLENGES, false) }
            )
            DrawerItemRow(
                label = "Question Wheel",
                icon = Icons.Rounded.Casino,
                selected = currentRoute == Routes.WHEEL,
                testTag = "drawer_wheel",
                onClick = { onNavigate(Routes.WHEEL, false) }
            )

            HorizontalDivider(modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp))
            DrawerSectionLabel("Tools")

            DrawerItemRow(
                label = "Search",
                icon = Icons.Rounded.Search,
                selected = currentRoute == Routes.SEARCH,
                testTag = "drawer_search",
                onClick = { onNavigate(Routes.SEARCH, false) }
            )
            DrawerItemRow(
                label = "Conversation Ideas",
                icon = Icons.Rounded.Lightbulb,
                selected = currentRoute == Routes.AI_ASSISTANT,
                testTag = "drawer_conversation_ideas",
                onClick = { onNavigate(Routes.AI_ASSISTANT, false) }
            )
            DrawerItemRow(
                label = "Settings",
                icon = Icons.Rounded.Settings,
                selected = currentRoute == Routes.SETTINGS,
                testTag = "drawer_settings",
                onClick = { onNavigate(Routes.SETTINGS, false) }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun DrawerSectionLabel(text: String) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
    )
}

@Composable
private fun DrawerItemRow(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    badge: String? = null,
    testTag: String,
    onClick: () -> Unit
) {
    NavigationDrawerItem(
        label = { Text(label, maxLines = 1) },
        icon = { Icon(icon, contentDescription = null) },
        badge = badge?.let {
            {
                Surface(
                    shape = RoundedCornerShape(99.dp),
                    color = if (selected) {
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    }
                ) {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        },
        selected = selected,
        onClick = onClick,
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .testTag(testTag)
    )
}
