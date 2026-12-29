package com.example.data.repository

import android.content.Context
import android.util.Log
import com.example.util.FirebaseBootstrap
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerationConfig
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "AiConvRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

data class GeneratedCard(
    val question: String,
    val followUp: String,
    val tip: String
)

data class SuggestedAnswer(
    val style: String,
    val answer: String
)

data class AnswerAndSimilarResult(
    val suggestedAnswers: List<SuggestedAnswer>,
    val similarQuestions: List<GeneratedCard>
)

enum class AiErrorKind {
    NOT_INITIALIZED,
    EMPTY_RESPONSE
}

class AiServiceException(
    val kind: AiErrorKind,
    override val message: String,
    cause: Throwable? = null
) : RuntimeException(message, cause)

open class AiConversationRepository(
    appContext: Context? = null
) {
    private val context: Context? = appContext?.applicationContext ?: appContext

    private val systemPrompt = content {
        text(
            "You are TalkDeck Helper. Always write in crisp, clear, everyday English. " +
                "Match the exact tone the user asks for: funny, bold, direct, teasing, raw truth, romantic, spicy, or deep wisdom. " +
                "When asked for bold, teasing, or spicy intimacy topics, be direct and playful without beating around the bush or lecturing, " +
                "while keeping adult content consensual and non-explicit. Never encourage harm, abuse, or non-consensual behavior."
        )
    }

    private val cardListSchema = Schema.obj(
        properties = mapOf(
            "items" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "question" to Schema.string(description = "One clear open-ended question in simple English"),
                        "followUp" to Schema.string(description = "One natural follow-up question in simple English"),
                        "tip" to Schema.string(description = "Very short 4-8 word conversation tip")
                    )
                ),
                description = "List of conversation cards"
            )
        )
    )

    private fun textConfig(level: ThinkingLevel) = generationConfig {
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private fun jsonConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = cardListSchema
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    internal fun requireFirebaseApp(): FirebaseApp {
        context?.let { ctx ->
            val initialized = FirebaseBootstrap.ensureInitialized(ctx)
            if (initialized != null) return initialized
            val reason = FirebaseBootstrap.getInitializationError() ?: "Firebase configuration could not be loaded."
            throw AiServiceException(
                kind = AiErrorKind.NOT_INITIALIZED,
                message = "Firebase AI is not ready: $reason"
            )
        }
        return try {
            FirebaseApp.getInstance()
        } catch (e: IllegalStateException) {
            throw AiServiceException(
                kind = AiErrorKind.NOT_INITIALIZED,
                message = "Firebase AI is not initialized.",
                cause = e
            )
        }
    }

    private fun buildModel(
        app: FirebaseApp,
        modelName: String,
        config: GenerationConfig
    ): GenerativeModel {
        return Firebase.ai(app = app).generativeModel(
            modelName = modelName,
            generationConfig = config,
            systemInstruction = systemPrompt
        )
    }

    private val answerAndSimilarSchema = Schema.obj(
        properties = mapOf(
            "suggestedAnswers" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "style" to Schema.string(description = "Short tone label like Honest, Warm, or Playful"),
                        "answer" to Schema.string(description = "A natural sample reply in very simple English (1-2 short sentences)")
                    )
                ),
                description = "Sample answers to inspire the user"
            ),
            "similarQuestions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "question" to Schema.string(description = "A similar open-ended question in simple English"),
                        "followUp" to Schema.string(description = "One natural follow-up question in simple English"),
                        "tip" to Schema.string(description = "Very short 4-8 word conversation tip")
                    )
                ),
                description = "Related questions with a similar feel or topic"
            )
        )
    )

    private fun answersConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = answerAndSimilarSchema
        maxOutputTokens = 6144
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val answersOnlySchema = Schema.obj(
        properties = mapOf(
            "suggestedAnswers" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "style" to Schema.string(description = "Short tone label like Honest, Warm, or Playful"),
                        "answer" to Schema.string(description = "A natural sample reply in very simple English (1-2 short sentences)")
                    )
                ),
                description = "Sample answers to inspire the user"
            )
        )
    )

    private fun answersOnlyConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = answersOnlySchema
        maxOutputTokens = 2048
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { it in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primaryConfig: GenerationConfig,
        fallbackConfig: GenerationConfig,
        block: suspend (GenerativeModel) -> T
    ): T {
        val app = requireFirebaseApp()
        val primary = buildModel(app, "gemini-4-hydrogen", primaryConfig)
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; trying fallback", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; trying fallback", e)
        }
        val fallback = buildModel(app, "gemini-3.5-flash-lite", fallbackConfig)
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    open suspend fun generateCards(
        prompt: String,
        count: Int = 4
    ): List<GeneratedCard> {
        val fullPrompt = "$prompt\nReturn exactly $count items in JSON."
        val rawJson = runWithFallback(
            primaryConfig = jsonConfig(ThinkingLevel.LOW),
            fallbackConfig = jsonConfig(ThinkingLevel.MINIMAL)
        ) { model ->
            val sb = StringBuilder()
            model.generateContentStream(fullPrompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
        if (rawJson.isBlank()) {
            throw AiServiceException(AiErrorKind.EMPTY_RESPONSE, "AI returned an empty answer.")
        }
        val root = JSONObject(rawJson)
        val arr = root.getJSONArray("items")
        return buildList {
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                add(
                    GeneratedCard(
                        question = o.getString("question").trim(),
                        followUp = o.optString("followUp", "What makes you feel that way?").trim(),
                        tip = o.optString("tip", "Listen with curiosity").trim()
                    )
                )
            }
        }
    }

    open suspend fun suggestAnswersAndSimilar(
        question: String,
        partnerLabel: String,
        moodLabel: String
    ): AnswerAndSimilarResult {
        val fullPrompt = "For this conversation question: '$question' (talking with $partnerLabel, mood: $moodLabel):\n" +
            "1) Give exactly 3 natural sample answers in different styles (for example: Short & Honest, Warm & Deep, Light & Playful).\n" +
            "2) Give exactly 4 similar open-ended questions on the same feel or topic, each with a follow-up and short tip.\n" +
            "Use the simplest, clearest everyday English. Return JSON."
        val rawJson = runWithFallback(
            primaryConfig = answersConfig(ThinkingLevel.LOW),
            fallbackConfig = answersConfig(ThinkingLevel.MINIMAL)
        ) { model ->
            val sb = StringBuilder()
            model.generateContentStream(fullPrompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
        if (rawJson.isBlank()) {
            throw AiServiceException(AiErrorKind.EMPTY_RESPONSE, "AI returned an empty answer.")
        }
        val root = JSONObject(rawJson)
        val answersArr = root.getJSONArray("suggestedAnswers")
        val similarArr = root.getJSONArray("similarQuestions")
        val answers = buildList {
            for (i in 0 until answersArr.length()) {
                val o = answersArr.getJSONObject(i)
                add(
                    SuggestedAnswer(
                        style = o.optString("style", "Idea").trim(),
                        answer = o.getString("answer").trim()
                    )
                )
            }
        }
        val similar = buildList {
            for (i in 0 until similarArr.length()) {
                val o = similarArr.getJSONObject(i)
                add(
                    GeneratedCard(
                        question = o.getString("question").trim(),
                        followUp = o.optString("followUp", "What makes you feel that way?").trim(),
                        tip = o.optString("tip", "Listen with curiosity").trim()
                    )
                )
            }
        }
        return AnswerAndSimilarResult(suggestedAnswers = answers, similarQuestions = similar)
    }

    open suspend fun suggestAnswersOnly(
        question: String,
        partnerLabel: String,
        moodLabel: String
    ): List<SuggestedAnswer> {
        val fullPrompt = "For this conversation question: '$question' (talking with $partnerLabel, mood: $moodLabel):\n" +
            "Give exactly 3 natural sample answers in different styles (for example: Short & Honest, Warm & Deep, Light & Playful).\n" +
            "Use the simplest, clearest everyday English. Return JSON."
        val rawJson = runWithFallback(
            primaryConfig = answersOnlyConfig(ThinkingLevel.LOW),
            fallbackConfig = answersOnlyConfig(ThinkingLevel.MINIMAL)
        ) { model ->
            val sb = StringBuilder()
            model.generateContentStream(fullPrompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
        if (rawJson.isBlank()) {
            throw AiServiceException(AiErrorKind.EMPTY_RESPONSE, "AI returned an empty answer.")
        }
        val root = JSONObject(rawJson)
        val answersArr = root.getJSONArray("suggestedAnswers")
        return buildList {
            for (i in 0 until answersArr.length()) {
                val o = answersArr.getJSONObject(i)
                add(
                    SuggestedAnswer(
                        style = o.optString("style", "Idea").trim(),
                        answer = o.getString("answer").trim()
                    )
                )
            }
        }
    }

    open suspend fun generateRelatedQuestions(
        question: String,
        partnerLabel: String,
        moodLabel: String,
        count: Int = 4
    ): List<GeneratedCard> {
        val prompt = "Someone is looking at this question: '$question' (talking with $partnerLabel, mood: $moodLabel). " +
            "Create $count fresh, related open-ended questions on a similar theme or feeling in very simple English."
        return generateCards(prompt, count = count)
    }

    open suspend fun streamText(
        prompt: String,
        onChunk: (String) -> Unit
    ): String {
        return runWithFallback(
            primaryConfig = textConfig(ThinkingLevel.LOW),
            fallbackConfig = textConfig(ThinkingLevel.MINIMAL)
        ) { model ->
            val sb = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    sb.append(delta)
                    onChunk(sb.toString())
                }
            }
            sb.toString()
        }
    }
}
