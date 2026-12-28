package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.AiConversationRepository
import com.example.data.repository.AnswerAndSimilarResult
import com.example.data.repository.GeneratedCard
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

private const val TAG = "AiAssistantVM"

enum class AiToolMode(val label: String, val shortDesc: String, val hint: String) {
    ANSWERS_SIMILAR("Answers & Similar", "Sample replies plus related questions", "Paste any question for answer ideas"),
    GENERATE("New Cards", "Make fresh questions on any topic", "e.g., trust after a long-distance move"),
    FOLLOW_UPS("Follow-Ups", "Deeper next questions to keep going", "Paste a question you just asked"),
    STARTERS("Starters", "Easy warm openers for any hangout", "e.g., dinner with new coworkers"),
    RESCUE("Talk Rescue", "Save a quiet or awkward moment", "e.g., we ran out of things to say on a date"),
    REWRITE("Rewrite", "Change a question's mood in one tap", "Paste any question to reshape it"),
    EXPAND("Expand Topic", "Break one big topic into fun angles", "e.g., money habits in marriage"),
    SCENARIO("Scenario", "Create a real-life story to debate", "e.g., a friend won't pay back rent money"),
    CHALLENGE("Challenge", "Build a custom multi-day talk plan", "e.g., 5 days to reconnect with my brother")
}

enum class RewriteTone(val label: String) {
    FUNNIER("Funnier"),
    DEEPER("Deeper"),
    ROMANTIC("Romantic"),
    DIRECT("Direct"),
    CHALLENGING("Bolder")
}

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class StreamingText(val text: String) : AiUiState
    data class TextResult(val text: String) : AiUiState
    data class CardsResult(val cards: List<GeneratedCard>) : AiUiState
    data class AnswersAndSimilarResult(
        val question: String,
        val data: AnswerAndSimilarResult
    ) : AiUiState
    data class Error(val message: String) : AiUiState
}

class AiAssistantViewModel(
    private val aiRepo: AiConversationRepository = AiConversationRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val uiState: StateFlow<AiUiState> = _uiState.asStateFlow()

    fun runTool(
        mode: AiToolMode,
        input: String,
        partnerLabel: String,
        moodLabel: String,
        rewriteTone: RewriteTone
    ) {
        val cleanInput = input.trim().ifBlank {
            when (mode) {
                AiToolMode.ANSWERS_SIMILAR -> "What small thing makes you feel loved right away?"
                AiToolMode.GENERATE -> "meaningful weekend talks"
                AiToolMode.FOLLOW_UPS -> "What makes you feel truly happy lately?"
                AiToolMode.STARTERS -> "relaxed evening with friends"
                AiToolMode.RESCUE -> "quiet dinner with a new friend"
                AiToolMode.REWRITE -> "What do you want most from your future?"
                AiToolMode.EXPAND -> "trust and honesty"
                AiToolMode.SCENARIO -> "disagreement about spending money"
                AiToolMode.CHALLENGE -> "5-day closer talks"
            }
        }

        viewModelScope.launch {
            _uiState.value = AiUiState.Loading
            try {
                when (mode) {
                    AiToolMode.ANSWERS_SIMILAR -> {
                        val result = aiRepo.suggestAnswersAndSimilar(
                            question = cleanInput,
                            partnerLabel = partnerLabel,
                            moodLabel = moodLabel
                        )
                        if (result.suggestedAnswers.isEmpty() && result.similarQuestions.isEmpty()) {
                            _uiState.value = AiUiState.Error("No ideas came back. Please try again.")
                        } else {
                            _uiState.value = AiUiState.AnswersAndSimilarResult(cleanInput, result)
                        }
                    }
                    AiToolMode.GENERATE, AiToolMode.FOLLOW_UPS, AiToolMode.STARTERS -> {
                        val prompt = when (mode) {
                            AiToolMode.GENERATE ->
                                "Create 4 original, simple-English open questions about '$cleanInput' for $partnerLabel with a $moodLabel mood."
                            AiToolMode.FOLLOW_UPS ->
                                "Someone just asked: '$cleanInput'. Give 4 natural, warm follow-up questions in very simple English for $partnerLabel ($moodLabel mood)."
                            else ->
                                "Give 4 easy, warm conversation starters for '$cleanInput' with $partnerLabel ($moodLabel mood). Use simple English."
                        }
                        val cards = aiRepo.generateCards(prompt, count = 4)
                        if (cards.isEmpty()) {
                            _uiState.value = AiUiState.Error("No cards came back. Please try again.")
                        } else {
                            _uiState.value = AiUiState.CardsResult(cards)
                        }
                    }

                    AiToolMode.RESCUE, AiToolMode.REWRITE, AiToolMode.EXPAND, AiToolMode.SCENARIO, AiToolMode.CHALLENGE -> {
                        val prompt = when (mode) {
                            AiToolMode.RESCUE ->
                                "This talk feels awkward or stuck: '$cleanInput'. Partner: $partnerLabel. Give 3 short, friendly, natural lines in simplest English to restart the chat warmly."
                            AiToolMode.REWRITE ->
                                "Rewrite this question to sound ${rewriteTone.label}: '$cleanInput'. Show 3 short versions in simplest English, each with one short follow-up."
                            AiToolMode.EXPAND ->
                                "Break the topic '$cleanInput' into 4 simple sub-topics. Under each sub-topic, add 1 easy open question for $partnerLabel ($moodLabel mood)."
                            AiToolMode.SCENARIO ->
                                "Write one realistic, respectful life scenario about '$cleanInput' in simplest English. Include: 1) Short story (2-3 sentences), 2) Main Question, 3) 2 Follow-up questions, 4) 2 Different Sides."
                            AiToolMode.CHALLENGE ->
                                "Create a simple 5-day conversation challenge for '$cleanInput' with $partnerLabel. Give Day 1 to Day 5 with one easy action or question each day."
                            else -> cleanInput
                        }
                        val full = aiRepo.streamText(prompt) { chunk ->
                            _uiState.value = AiUiState.StreamingText(chunk)
                        }
                        if (full.isBlank()) {
                            _uiState.value = AiUiState.Error("AI returned an empty answer. Please try again.")
                        } else {
                            _uiState.value = AiUiState.TextResult(full)
                        }
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI request timed out", e)
                _uiState.value = AiUiState.Error("This took too long. Check your internet and try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI request failed", e)
                val msg = e.localizedMessage ?: "AI Helper could not connect right now."
                _uiState.value = AiUiState.Error("Could not reach AI Helper. Core TalkDeck decks still work offline!\n\nDetails: $msg")
            }
        }
    }

    fun clearResult() {
        _uiState.value = AiUiState.Idle
    }
}
