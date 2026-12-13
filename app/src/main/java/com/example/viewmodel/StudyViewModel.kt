package com.example.viewmodel

import android.util.Log
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.NcertCurriculumPart2
import com.example.data.curriculum.TestAndPapersBank
import com.example.data.firebase.StudyRepository
import com.example.data.model.AdminChapterDoc
import com.example.data.model.AdminOnlineTestDoc
import com.example.data.model.AdminSamplePaperDoc
import com.example.data.model.AdminStudyMaterialDoc
import com.example.data.model.AdminSubjectDoc
import com.example.data.model.BilingualText
import com.example.data.model.BookmarkItem
import com.example.data.model.ChapterContent
import com.example.data.model.DifficultyLevel
import com.example.data.model.OnlineTestPack
import com.example.data.model.PaperCategory
import com.example.data.model.QaItem
import com.example.data.model.QuestionFormat
import com.example.data.model.QuestionTier
import com.example.data.model.SamplePaper
import com.example.data.model.SavedNote
import com.example.data.model.StudentProfile
import com.example.data.model.StudyLog
import com.example.data.model.StudyMedium
import com.example.data.model.StudyNote
import com.example.data.model.SubjectId
import com.example.data.model.SubjectInfo
import com.example.data.model.TestAttempt
import com.example.data.model.TestQuestion
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

data class SearchResults(
    val chapters: List<ChapterContent> = emptyList(),
    val qaMatches: List<Pair<ChapterContent, QaItem>> = emptyList(),
    val notes: List<StudyNote> = emptyList(),
    val papers: List<SamplePaper> = emptyList()
)

class StudyViewModel(
    private val repository: StudyRepository,
    val currentUserId: String,
    initialDisplayName: String
) : ViewModel() {

    private companion object {
        const val TAG = "StudyVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }

    private fun <T> Flow<T>.toSafeUiState(defaultMessage: String): StateFlow<UiState<T>> =
        map<T, UiState<T>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, defaultMessage, rootError)
                emit(UiState.Error(rootError.localizedMessage ?: defaultMessage))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val profileState: StateFlow<UiState<StudentProfile?>> =
        repository.observeStudentProfile(currentUserId)
            .toSafeUiState("Unable to load student profile")

    val testAttemptsState: StateFlow<UiState<List<TestAttempt>>> =
        repository.observeTestAttempts(currentUserId)
            .toSafeUiState("Unable to load test scores")

    val bookmarksState: StateFlow<UiState<List<BookmarkItem>>> =
        repository.observeBookmarks(currentUserId)
            .toSafeUiState("Unable to load bookmarks")

    val savedNotesState: StateFlow<UiState<List<SavedNote>>> =
        repository.observeSavedNotes(currentUserId)
            .toSafeUiState("Unable to load saved notes")

    val studyLogsState: StateFlow<UiState<List<StudyLog>>> =
        repository.observeStudyLogs(currentUserId)
            .toSafeUiState("Unable to load study activity")

    private val adminSubjectsFlow: Flow<List<AdminSubjectDoc>> =
        repository.observePublishedSubjects().catch { emit(emptyList()) }
    private val adminChaptersFlow: Flow<List<AdminChapterDoc>> =
        repository.observePublishedChapters().catch { emit(emptyList()) }
    private val adminPapersFlow: Flow<List<AdminSamplePaperDoc>> =
        repository.observePublishedSamplePapers().catch { emit(emptyList()) }
    private val adminTestsFlow: Flow<List<AdminOnlineTestDoc>> =
        repository.observePublishedOnlineTests().catch { emit(emptyList()) }
    private val adminMaterialsFlow: Flow<List<AdminStudyMaterialDoc>> =
        repository.observePublishedStudyMaterials().catch { emit(emptyList()) }

    val subjects: StateFlow<List<SubjectInfo>> = adminSubjectsFlow
        .map { adminDocs ->
            val custom = adminDocs.map { doc ->
                SubjectInfo(
                    id = doc.id,
                    title = BilingualText(doc.titleEn, doc.titleHi.ifBlank { doc.titleEn }),
                    subtitle = BilingualText(doc.descriptionEn, doc.descriptionHi.ifBlank { doc.descriptionEn }),
                    syllabusSummary = BilingualText(doc.syllabusSummary, doc.syllabusSummary),
                    accentColor = Color(0xFF6366F1),
                    isOptional = doc.category.equals("Elective", ignoreCase = true),
                    fromAdmin = true
                )
            }
            NcertCurriculumPart2.baseSubjects + custom
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), NcertCurriculumPart2.baseSubjects)

    val chapters: StateFlow<List<ChapterContent>> = adminChaptersFlow
        .map { adminDocs ->
            val custom = adminDocs.map { doc ->
                ChapterContent(
                    id = doc.id,
                    subjectId = doc.subjectId,
                    subStream = "Admin Added",
                    chapterNumber = doc.chapterNumber.toInt(),
                    title = BilingualText(doc.titleEn, doc.titleHi.ifBlank { doc.titleEn }),
                    intro = BilingualText(doc.introEn, doc.introHi.ifBlank { doc.introEn }),
                    explanation = BilingualText(doc.explanationEn, doc.explanationHi.ifBlank { doc.explanationEn }),
                    definitions = emptyList(),
                    keyPoints = doc.keyPoints.map { BilingualText(it, it) },
                    summary = BilingualText(doc.summaryEn, doc.summaryHi.ifBlank { doc.summaryEn }),
                    qaItems = doc.qaItems.mapIndexed { idx, qa ->
                        val q = qa["question"].orEmpty()
                        val a = qa["answer"].orEmpty()
                        QaItem(
                            id = "${doc.id}_qa_$idx",
                            tier = QuestionTier.SHORT,
                            question = BilingualText(q, q),
                            answer = BilingualText(a, a),
                            officialNcertLabel = false
                        )
                    },
                    practiceExercise = emptyList(),
                    fromAdmin = true,
                    pdfUrl = doc.pdfUrl
                )
            }
            NcertCurriculumPart2.allChapters + custom
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), NcertCurriculumPart2.allChapters)

    val samplePapers: StateFlow<List<SamplePaper>> = adminPapersFlow
        .map { adminDocs ->
            val custom = adminDocs.map { doc ->
                val cat = PaperCategory.entries.firstOrNull { it.name == doc.paperCategory } ?: PaperCategory.SCHOOL_PRACTICE
                SamplePaper(
                    id = doc.id,
                    title = BilingualText(doc.titleEn, doc.titleHi.ifBlank { doc.titleEn }),
                    subjectId = doc.subjectId,
                    category = cat,
                    difficulty = DifficultyLevel.fromRaw(doc.difficulty),
                    durationMinutes = doc.durationMinutes.toInt(),
                    maxMarks = doc.maxMarks.toInt(),
                    instructions = BilingualText("Admin Published Paper • ${doc.maxMarks} Marks", "प्रशासक द्वारा प्रकाशित प्रश्नपत्र • ${doc.maxMarks} अंक"),
                    sections = listOf(BilingualText(doc.questionsText, doc.questionsText)),
                    fromAdmin = true,
                    externalPdfUrl = doc.pdfUrl
                )
            }
            TestAndPapersBank.samplePapers + custom
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), TestAndPapersBank.samplePapers)

    val onlineTests: StateFlow<List<OnlineTestPack>> = adminTestsFlow
        .map { adminDocs ->
            val custom = adminDocs.mapNotNull { doc ->
                val parsedQuestions = doc.questions.mapIndexedNotNull { idx, map ->
                    val prompt = map["prompt"] as? String ?: return@mapIndexedNotNull null
                    val rawOpts = (map["options"] as? List<*>)?.mapNotNull { it as? String } ?: emptyList()
                    if (rawOpts.size < 2) return@mapIndexedNotNull null
                    val correctIdx = (map["correctIndex"] as? Number)?.toInt() ?: 0
                    val exp = map["explanation"] as? String ?: ""
                    TestQuestion(
                        id = "${doc.id}_q_$idx",
                        subjectId = doc.subjectId,
                        chapterId = doc.chapterId,
                        topicTag = doc.titleEn,
                        format = QuestionFormat.MCQ,
                        prompt = BilingualText(prompt, prompt),
                        options = rawOpts.map { BilingualText(it, it) },
                        correctOptionIndex = correctIdx.coerceIn(0, rawOpts.lastIndex),
                        explanation = BilingualText(exp, exp)
                    )
                }
                if (parsedQuestions.isEmpty()) return@mapNotNull null
                OnlineTestPack(
                    id = doc.id,
                    title = BilingualText(doc.titleEn, doc.titleHi.ifBlank { doc.titleEn }),
                    subjectId = doc.subjectId,
                    chapterId = doc.chapterId,
                    isFullSyllabus = false,
                    durationMinutes = doc.durationMinutes.toInt(),
                    questions = parsedQuestions,
                    fromAdmin = true
                )
            }
            custom + TestAndPapersBank.presetTests
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), TestAndPapersBank.presetTests)

    val studyNotes: StateFlow<List<StudyNote>> = adminMaterialsFlow
        .map { adminDocs ->
            val custom = adminDocs.map { doc ->
                StudyNote(
                    id = doc.id,
                    subjectId = doc.subjectId,
                    chapterId = doc.chapterId,
                    category = doc.materialType,
                    title = BilingualText(doc.titleEn, doc.titleHi.ifBlank { doc.titleEn }),
                    content = BilingualText(doc.contentEn, doc.contentHi.ifBlank { doc.contentEn }),
                    fromAdmin = true,
                    externalPdfUrl = doc.pdfUrl
                )
            }
            NcertCurriculumPart2.builtInNotes + custom
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), NcertCurriculumPart2.builtInNotes)

    private val _recentChapterIds = MutableStateFlow(listOf("math_ch1", "sci_ch5", "sst_hist_1"))
    val recentChapterIds: StateFlow<List<String>> = _recentChapterIds.asStateFlow()

    private val _isAdminUser = MutableStateFlow(false)
    val isAdminUser: StateFlow<Boolean> = _isAdminUser.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    val medium: StateFlow<StudyMedium> = profileState
        .map { state ->
            when (state) {
                is UiState.Success -> StudyMedium.fromRaw(state.data?.medium)
                else -> StudyMedium.ENGLISH
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), StudyMedium.ENGLISH)

    val isDarkMode: StateFlow<Boolean> = profileState
        .map { state ->
            when (state) {
                is UiState.Success -> state.data?.darkMode ?: false
                else -> false
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), false)

    init {
        viewModelScope.launch {
            repository.ensureStudentProfile(initialDisplayName)
            _isAdminUser.value = repository.checkIsAdmin()
        }
    }

    fun clearBanner() {
        _statusBanner.value = null
    }

    fun showMessage(msg: String) {
        _statusBanner.value = msg
    }

    fun recordChapterOpened(chapterId: String, subjectId: String) {
        _recentChapterIds.value = (listOf(chapterId) + _recentChapterIds.value.filter { it != chapterId }).take(6)
        viewModelScope.launch {
            val today = todayDateKey()
            repository.logStudyActivity(today, addMinutes = 10, addChapters = 0, addTests = 0, subjectId = subjectId)
            val current = (profileState.value as? UiState.Success)?.data ?: return@launch
            repository.updateProfileFields(
                mapOf(
                    "totalStudyMinutes" to current.totalStudyMinutes + 10L,
                    "lastStudyDate" to today
                )
            )
        }
    }

    fun toggleChapterCompleted(chapterId: String, subjectId: String) {
        viewModelScope.launch {
            val current = (profileState.value as? UiState.Success)?.data ?: return@launch
            val existing = current.completedChapterIds.toMutableList()
            val added: Boolean
            if (existing.contains(chapterId)) {
                existing.remove(chapterId)
                added = false
            } else {
                existing.add(chapterId)
                added = true
            }
            val today = todayDateKey()
            val newStreak = if (current.lastStudyDate == today) current.streakDays else current.streakDays + 1L
            val res = repository.updateProfileFields(
                mapOf(
                    "completedChapterIds" to existing.take(200),
                    "lastStudyDate" to today,
                    "streakDays" to newStreak
                )
            )
            if (added && res.isSuccess) {
                repository.logStudyActivity(today, addMinutes = 15, addChapters = 1, addTests = 0, subjectId = subjectId)
            }
        }
    }

    fun switchMedium(newMedium: StudyMedium) {
        viewModelScope.launch {
            repository.updateProfileFields(mapOf("medium" to newMedium.name))
        }
    }

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateProfileFields(mapOf("darkMode" to enabled))
        }
    }

    fun updateProfileSettings(displayName: String, dailyGoalMinutes: Int, examName: String, examDateMillis: Long) {
        viewModelScope.launch {
            val res = repository.updateProfileFields(
                mapOf(
                    "displayName" to displayName.trim().ifBlank { "Class 9 Scholar" }.take(80),
                    "dailyGoalMinutes" to dailyGoalMinutes.coerceIn(10, 720).toLong(),
                    "examName" to examName.trim().ifBlank { "Class 9 Annual Exam 2027" }.take(100),
                    "examDateMillis" to examDateMillis.coerceAtLeast(0L)
                )
            )
            _statusBanner.value = if (res.isSuccess) "Profile updated" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun updateReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            repository.updateProfileFields(
                mapOf(
                    "reminderEnabled" to enabled,
                    "reminderHour" to hour.coerceIn(0, 23).toLong(),
                    "reminderMinute" to minute.coerceIn(0, 59).toLong()
                )
            )
        }
    }

    fun addBookmark(itemType: String, subjectId: String, chapterId: String, title: String, content: String) {
        viewModelScope.launch {
            val res = repository.addBookmark(itemType, subjectId, chapterId, title, content, medium.value.name)
            _statusBanner.value = if (res.isSuccess) "Bookmarked!" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun removeBookmark(bookmarkId: String) {
        viewModelScope.launch {
            repository.removeBookmark(bookmarkId)
        }
    }

    fun savePersonalNote(subjectId: String, chapterId: String, title: String, body: String, offlineDownloaded: Boolean = false) {
        viewModelScope.launch {
            val res = repository.savePersonalNote(subjectId, chapterId, title, body, listOf(subjectId), offlineDownloaded)
            _statusBanner.value = if (res.isSuccess) "Note saved!" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun deletePersonalNote(noteId: String) {
        viewModelScope.launch {
            repository.deletePersonalNote(noteId)
        }
    }

    fun searchAll(query: String): SearchResults {
        val q = query.trim().lowercase()
        if (q.isBlank()) return SearchResults()
        val chMatches = chapters.value.filter {
            it.title.en.lowercase().contains(q) ||
                it.title.hi.lowercase().contains(q) ||
                it.intro.en.lowercase().contains(q) ||
                it.explanation.en.lowercase().contains(q)
        }
        val qaMatches = chapters.value.flatMap { ch ->
            ch.qaItems.filter { qa ->
                qa.question.en.lowercase().contains(q) ||
                    qa.question.hi.lowercase().contains(q) ||
                    qa.answer.en.lowercase().contains(q)
            }.map { qa -> ch to qa }
        }
        val noteMatches = studyNotes.value.filter {
            it.title.en.lowercase().contains(q) ||
                it.title.hi.lowercase().contains(q) ||
                it.content.en.lowercase().contains(q)
        }
        val paperMatches = samplePapers.value.filter {
            it.title.en.lowercase().contains(q) || it.title.hi.lowercase().contains(q)
        }
        return SearchResults(chMatches, qaMatches, noteMatches, paperMatches)
    }

    // --- Admin Actions ---
    fun adminPublishSubject(titleEn: String, titleHi: String, descEn: String, syllabus: String, category: String) {
        viewModelScope.launch {
            val res = repository.adminSaveSubject(titleEn, titleHi, descEn, descEn, syllabus, category)
            _statusBanner.value = if (res.isSuccess) "Subject published to curriculum!" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun adminPublishChapter(
        subjectId: String,
        chapterNumber: Int,
        titleEn: String,
        titleHi: String,
        intro: String,
        explanation: String,
        summary: String,
        question: String,
        answer: String,
        pdfTitle: String,
        pdfUrl: String
    ) {
        viewModelScope.launch {
            val res = repository.adminSaveChapter(
                subjectId, chapterNumber, titleEn, titleHi, intro, explanation, summary, question, answer, pdfTitle, pdfUrl
            )
            _statusBanner.value = if (res.isSuccess) "Chapter published!" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun adminPublishSamplePaper(
        titleEn: String,
        titleHi: String,
        subjectId: String,
        category: String,
        difficulty: String,
        durationMinutes: Int,
        maxMarks: Int,
        questionsText: String,
        pdfUrl: String
    ) {
        viewModelScope.launch {
            val res = repository.adminSaveSamplePaper(
                titleEn, titleHi, subjectId, category, difficulty, durationMinutes, maxMarks, questionsText, pdfUrl
            )
            _statusBanner.value = if (res.isSuccess) "Sample paper published!" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun adminPublishOnlineTest(
        titleEn: String,
        titleHi: String,
        subjectId: String,
        durationMinutes: Int,
        prompt: String,
        optA: String,
        optB: String,
        optC: String,
        optD: String,
        correctIdx: Int,
        explanation: String
    ) {
        viewModelScope.launch {
            val res = repository.adminSaveOnlineTest(
                titleEn, titleHi, subjectId, durationMinutes, prompt, optA, optB, optC, optD, correctIdx, explanation
            )
            _statusBanner.value = if (res.isSuccess) "Online test published!" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun adminPublishMaterial(
        titleEn: String,
        titleHi: String,
        subjectId: String,
        materialType: String,
        contentEn: String,
        contentHi: String,
        pdfUrl: String
    ) {
        viewModelScope.launch {
            val res = repository.adminSaveStudyMaterial(
                titleEn, titleHi, subjectId, materialType, contentEn, contentHi, pdfUrl
            )
            _statusBanner.value = if (res.isSuccess) "Study material published!" else res.exceptionOrNull()?.localizedMessage
        }
    }

    fun todayDateKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
}
