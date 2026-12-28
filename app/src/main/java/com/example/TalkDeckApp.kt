package com.example

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.model.DepthLevel
import com.example.data.model.QuestionType
import com.example.ui.navigation.Routes
import com.example.ui.screens.AiAssistantScreen
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.ChallengesScreen
import com.example.ui.screens.CouplesModeScreen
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
import com.example.ui.theme.TalkDeckTheme
import com.example.ui.viewmodel.AiAssistantViewModel
import com.example.ui.viewmodel.TalkDeckViewModel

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
    val timerState by viewModel.timerState.collectAsStateWithLifecycle()
    val aiState by aiViewModel.uiState.collectAsStateWithLifecycle()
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

        val navigateTab: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        val openDeck: (String, List<com.example.data.model.QuestionItem>, String?) -> Unit = { title, list, startId ->
            viewModel.openDeck(title, list, startId)
            navController.navigate(Routes.DECK) { launchSingleTop = true }
        }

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
                                onSaveToggle = viewModel::toggleSave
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
                                onSaveToggle = viewModel::toggleSave
                            )
                        }

                        composable(Routes.CATEGORIES) {
                            CategoriesScreen(
                                snapshot = snapshot,
                                onOpenDeck = openDeck,
                                onOpenSearch = { navController.navigate(Routes.SEARCH) }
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
                                onOpenWheel = { navController.navigate(Routes.WHEEL) }
                            )
                        }

                        composable(Routes.DECK) {
                            val currentQ = deckState.currentQuestion
                            val related = remember(currentQ?.id, snapshot.questions) {
                                currentQ?.let { viewModel.relatedQuestions(it) } ?: emptyList()
                            }
                            QuestionDeckScreen(
                                deck = deckState,
                                snapshot = snapshot,
                                timer = timerState,
                                isSpeakingFlow = viewModel.audioHelper.isSpeaking,
                                activeSoundFlow = viewModel.audioHelper.activeSound,
                                relatedQuestions = related,
                                onBack = { navController.popBackStack() },
                                onNext = viewModel::nextCard,
                                onPrev = viewModel::prevCard,
                                onRandom = viewModel::randomCardInDeck,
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
                                onImportJson = { json -> viewModel.importBackupJson(json) }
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
                                        topic = "AI Saved",
                                        mood = mood,
                                        type = QuestionType.OPEN,
                                        depth = DepthLevel.MEDIUM
                                    )
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
