package com.example.data.firebase

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.util.Log
import com.example.data.model.StudyMedium
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "AiTeacherRepo"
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
    "deadline exceeded",
)

class AiTeacherRepository(
    private val context: Context? = null
) {

    private val teacherSystemInstruction: Content by lazy {
        content {
            text(
                "You are StudyXFun Online AI Teacher, an expert, friendly CBSE & NCERT Class 9 tutor for Indian students (2026-27 academic session). " +
                    "Explain concepts clearly in simple steps. For Mathematics, show step-by-step formulas and calculations. " +
                    "For Science (Physics, Chemistry, Biology), include definitions, real-life examples, and SI units. " +
                    "For Social Science (History, Geography, Civics, Economics), provide crisp bullet points and key dates. " +
                    "Respond in Hindi (Devanagari script) when asked in Hindi or when Hindi Medium is selected, and in clear English for English Medium. " +
                    "Stay accurate to NCERT Class 9 syllabus and avoid inventing fake NCERT exercise numbers."
            )
        }
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = teacherSystemInstruction
        )

    private val primaryModel: GenerativeModel by lazy {
        // gemini-4-hydrogen requires ThinkingLevel.LOW or higher (MINIMAL throws HTTP 400).
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel: GenerativeModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    fun isOnline(): Boolean {
        val ctx = context ?: return true
        return try {
            val cm = ctx.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
                ?: return true
            val network = cm.activeNetwork ?: return false
            val caps = cm.getNetworkCapabilities(network) ?: return false
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
        } catch (_: Exception) {
            true
        }
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    fun askTeacherStream(
        prompt: String,
        medium: StudyMedium,
        history: List<Content> = emptyList()
    ): Flow<String> = flow {
        if (!isOnline()) {
            val offlineMsg = if (medium == StudyMedium.HINDI) {
                "ऑनलाइन AI के लिए इंटरनेट कनेक्शन आवश्यक है। कृपया इंटरनेट चालू करें और पुनः प्रयास करें।"
            } else {
                "Online AI requires an active internet connection. Please check your network and try again."
            }
            throw IllegalStateException(offlineMsg)
        }

        val mediumHint = if (medium == StudyMedium.HINDI) {
            "[Respond in simple Hindi / हिंदी माध्यम में सरल उत्तर दें] "
        } else {
            "[Respond in simple, clear English for Class 9 CBSE] "
        }
        val fullPrompt = "$mediumHint$prompt"

        suspend fun streamWithModel(model: GenerativeModel): String {
            val accumulated = StringBuilder()
            val chat = model.startChat(history = history)
            chat.sendMessageStream(fullPrompt).collect { chunk ->
                val piece = chunk.text
                if (!piece.isNullOrEmpty()) {
                    accumulated.append(piece)
                    emit(accumulated.toString())
                }
            }
            return accumulated.toString()
        }

        val finalOutput: String = try {
            withTimeout(PRIMARY_TIMEOUT_MS) { streamWithModel(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary Online AI model timed out; failing over to flash-lite", e)
            withTimeout(FALLBACK_TIMEOUT_MS) { streamWithModel(fallbackModel) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                Log.e(TAG, "Online AI request failed with non-transient error", e)
                throw e
            }
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary Online AI hit transient error; failing over to flash-lite", e)
            withTimeout(FALLBACK_TIMEOUT_MS) { streamWithModel(fallbackModel) }
        }

        if (finalOutput.isBlank()) {
            throw IllegalStateException("Online AI returned an empty response. Please try again.")
        }
    }
}
