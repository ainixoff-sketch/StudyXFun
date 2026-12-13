package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.firebase.AiTeacherRepository
import com.example.data.model.StudyMedium
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

private const val TAG = "AiTeacherVM"

data class AiChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String
)

sealed interface AiTeacherUiState {
    data object Idle : AiTeacherUiState
    data object Loading : AiTeacherUiState
    data class Streaming(val partialText: String) : AiTeacherUiState
    data class Error(val message: String, val failedPrompt: String? = null) : AiTeacherUiState
}

class AiTeacherViewModel(
    private val aiRepository: AiTeacherRepository = AiTeacherRepository()
) : ViewModel() {

    private val _messages = MutableStateFlow<List<AiChatMessage>>(emptyList())
    val messages: StateFlow<List<AiChatMessage>> = _messages.asStateFlow()

    private val _uiState = MutableStateFlow<AiTeacherUiState>(AiTeacherUiState.Idle)
    val uiState: StateFlow<AiTeacherUiState> = _uiState.asStateFlow()

    private val _isOnline = MutableStateFlow(aiRepository.isOnline())
    val isOnline: StateFlow<Boolean> = _isOnline.asStateFlow()

    private var lastHandledInitialPrompt: String? = null

    fun refreshOnlineStatus() {
        _isOnline.value = aiRepository.isOnline()
    }

    fun handleInitialPrompt(prompt: String?, medium: StudyMedium) {
        val clean = prompt?.trim().orEmpty()
        if (clean.isNotBlank() && clean != lastHandledInitialPrompt) {
            lastHandledInitialPrompt = clean
            sendQuestion(clean, medium)
        }
    }

    fun sendQuestion(prompt: String, medium: StudyMedium, appendUserMessage: Boolean = true) {
        val clean = prompt.trim()
        if (clean.isBlank()) return
        if (_uiState.value is AiTeacherUiState.Loading || _uiState.value is AiTeacherUiState.Streaming) {
            return
        }

        _isOnline.value = aiRepository.isOnline()
        val priorMessages = _messages.value
        val historyForTurn: List<Content> = priorMessages.takeLast(10).map { msg ->
            content(role = if (msg.isUser) "user" else "model") {
                text(msg.text)
            }
        }

        if (appendUserMessage) {
            val userMsg = AiChatMessage(
                id = "u_${System.currentTimeMillis()}",
                isUser = true,
                text = clean
            )
            _messages.value = priorMessages + userMsg
        }
        _uiState.value = AiTeacherUiState.Loading

        viewModelScope.launch {
            try {
                var finalAnswer = ""
                aiRepository.askTeacherStream(clean, medium, historyForTurn).collect { partial ->
                    finalAnswer = partial
                    _uiState.value = AiTeacherUiState.Streaming(partial)
                }
                if (finalAnswer.isNotBlank()) {
                    _messages.value = _messages.value + AiChatMessage(
                        id = "ai_${System.currentTimeMillis()}",
                        isUser = false,
                        text = finalAnswer
                    )
                    _uiState.value = AiTeacherUiState.Idle
                } else {
                    _uiState.value = AiTeacherUiState.Error(
                        message = "No response received from Online AI.",
                        failedPrompt = clean
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Online AI timed out", e)
                _uiState.value = AiTeacherUiState.Error(
                    message = if (medium == StudyMedium.HINDI) {
                        "ऑनलाइन AI का समय समाप्त हो गया। कृपया पुनः प्रयास करें।"
                    } else {
                        "Online AI took too long to respond. Please try again."
                    },
                    failedPrompt = clean
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Online AI request failed", e)
                _uiState.value = AiTeacherUiState.Error(
                    message = e.localizedMessage ?: "Online AI could not connect right now. Please try again.",
                    failedPrompt = clean
                )
            }
        }
    }

    fun retryLastFailed(medium: StudyMedium) {
        val err = _uiState.value as? AiTeacherUiState.Error ?: return
        val prompt = err.failedPrompt ?: return
        sendQuestion(prompt = prompt, medium = medium, appendUserMessage = false)
    }

    fun clearChat() {
        _messages.value = emptyList()
        _uiState.value = AiTeacherUiState.Idle
        lastHandledInitialPrompt = null
    }
}
