package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.firebase.StudyRepository
import com.example.data.model.OnlineTestPack
import com.example.data.model.QuestionFormat
import com.example.data.model.TestQuestion
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class QuestionEvaluation(
    val question: TestQuestion,
    val userSelectedIndex: Int?,
    val userTextAnswer: String,
    val isCorrect: Boolean
)

data class TestResultSummary(
    val testPack: OnlineTestPack,
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val percentage: Int,
    val timeSpentSeconds: Int,
    val weakTopics: List<String>,
    val evaluations: List<QuestionEvaluation>
)

class OnlineTestViewModel(
    private val repository: StudyRepository
) : ViewModel() {

    private val _activeTest = MutableStateFlow<OnlineTestPack?>(null)
    val activeTest: StateFlow<OnlineTestPack?> = _activeTest.asStateFlow()

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex.asStateFlow()

    private val _selectedOptions = MutableStateFlow<Map<String, Int>>(emptyMap())
    val selectedOptions: StateFlow<Map<String, Int>> = _selectedOptions.asStateFlow()

    private val _textAnswers = MutableStateFlow<Map<String, String>>(emptyMap())
    val textAnswers: StateFlow<Map<String, String>> = _textAnswers.asStateFlow()

    private val _remainingSeconds = MutableStateFlow(0)
    val remainingSeconds: StateFlow<Int> = _remainingSeconds.asStateFlow()

    private val _resultSummary = MutableStateFlow<TestResultSummary?>(null)
    val resultSummary: StateFlow<TestResultSummary?> = _resultSummary.asStateFlow()

    private var timerJob: Job? = null
    private var totalDurationSeconds: Int = 0

    fun startTest(pack: OnlineTestPack) {
        timerJob?.cancel()
        _activeTest.value = pack
        _currentIndex.value = 0
        _selectedOptions.value = emptyMap()
        _textAnswers.value = emptyMap()
        _resultSummary.value = null
        totalDurationSeconds = pack.durationMinutes * 60
        _remainingSeconds.value = totalDurationSeconds

        timerJob = viewModelScope.launch {
            while (_remainingSeconds.value > 0 && _resultSummary.value == null) {
                delay(1000L)
                _remainingSeconds.value = _remainingSeconds.value - 1
            }
            if (_remainingSeconds.value == 0 && _resultSummary.value == null && _activeTest.value != null) {
                submitTest()
            }
        }
    }

    fun selectOption(questionId: String, optionIndex: Int) {
        _selectedOptions.value = _selectedOptions.value + (questionId to optionIndex)
    }

    fun setTextAnswer(questionId: String, answer: String) {
        _textAnswers.value = _textAnswers.value + (questionId to answer)
    }

    fun goToQuestion(index: Int) {
        val pack = _activeTest.value ?: return
        if (index in pack.questions.indices) {
            _currentIndex.value = index
        }
    }

    fun submitTest() {
        val pack = _activeTest.value ?: return
        timerJob?.cancel()

        val evaluations = pack.questions.map { q ->
            val selIdx = _selectedOptions.value[q.id]
            val txtAns = _textAnswers.value[q.id].orEmpty().trim()
            val correct = when (q.format) {
                QuestionFormat.MCQ, QuestionFormat.TRUE_FALSE, QuestionFormat.MATCH_FOLLOWING -> {
                    selIdx != null && selIdx == q.correctOptionIndex
                }
                QuestionFormat.FILL_BLANK, QuestionFormat.ONE_WORD -> {
                    txtAns.isNotBlank() && q.acceptedKeywords.any { kw ->
                        txtAns.equals(kw, ignoreCase = true) || txtAns.lowercase().contains(kw.lowercase())
                    }
                }
                QuestionFormat.SHORT_ANSWER -> {
                    txtAns.length >= 6 && q.acceptedKeywords.any { kw ->
                        txtAns.lowercase().contains(kw.lowercase())
                    }
                }
            }
            QuestionEvaluation(q, selIdx, txtAns, correct)
        }

        val total = evaluations.size.coerceAtLeast(1)
        val correctCount = evaluations.count { it.isCorrect }
        val wrongCount = total - correctCount
        val percent = ((correctCount * 100f) / total).toInt().coerceIn(0, 100)
        val spent = (totalDurationSeconds - _remainingSeconds.value).coerceAtLeast(1)
        val weakTopics = evaluations.filter { !it.isCorrect }.map { it.question.topicTag }.distinct().take(10)

        val summary = TestResultSummary(
            testPack = pack,
            totalQuestions = total,
            correctCount = correctCount,
            wrongCount = wrongCount,
            percentage = percent,
            timeSpentSeconds = spent,
            weakTopics = weakTopics,
            evaluations = evaluations
        )
        _resultSummary.value = summary

        viewModelScope.launch {
            repository.saveTestAttempt(
                testId = pack.id,
                testTitle = pack.title.en,
                subjectId = pack.subjectId,
                totalQuestions = total,
                correctCount = correctCount,
                wrongCount = wrongCount,
                scorePercent = percent,
                timeSpentSeconds = spent,
                weakTopics = weakTopics
            )
            val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
            repository.logStudyActivity(
                dateKey = today,
                addMinutes = (spent / 60).coerceAtLeast(5),
                addChapters = 0,
                addTests = 1,
                subjectId = pack.subjectId
            )
        }
    }

    fun exitTest() {
        timerJob?.cancel()
        _activeTest.value = null
        _resultSummary.value = null
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
