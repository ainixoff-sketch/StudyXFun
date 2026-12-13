package com.example.data.firebase

import android.content.Context
import com.example.R
import com.example.data.model.AdminChapterDoc
import com.example.data.model.AdminOnlineTestDoc
import com.example.data.model.AdminSamplePaperDoc
import com.example.data.model.AdminStudyMaterialDoc
import com.example.data.model.AdminSubjectDoc
import com.example.data.model.BookmarkItem
import com.example.data.model.SavedNote
import com.example.data.model.StudentProfile
import com.example.data.model.StudyLog
import com.example.data.model.TestAttempt
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class StudyRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    companion object {
        const val ADMIN_EMAIL = "sanakhatun0870@gmail.com"
    }

    private fun requireUserId(): String {
        return auth.currentUser?.uid?.takeIf { it.isNotBlank() }
            ?: throw IllegalStateException("Please sign in with Google to continue.")
    }

    suspend fun checkIsAdmin(): Boolean {
        val user = auth.currentUser ?: return false
        if (user.isEmailVerified && user.email.equals(ADMIN_EMAIL, ignoreCase = true)) {
            return true
        }
        return try {
            val snap = db.collection("admins").document(user.uid).get().await()
            snap.exists()
        } catch (_: Exception) {
            false
        }
    }

    private fun <T> Flow<T>.wrapFirestoreFlowErrors(
        operationType: OperationType,
        path: String,
        uid: String?
    ): Flow<T> = catch { error ->
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && (uid == null || auth.currentUser?.uid == uid)) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
        throw error
    }

    fun observeStudentProfile(userId: String): Flow<StudentProfile?> = flow {
        require(userId.isNotBlank()) { "User ID must not be blank." }
        val docRef = db.collection("users").document(userId)
        emitAll(
            docRef.snapshots()
                .map { snap ->
                    if (snap.exists()) {
                        snap.toObject(StudentProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    } else null
                }
                .wrapFirestoreFlowErrors(OperationType.GET, docRef.path, userId)
        )
    }

    suspend fun ensureStudentProfile(defaultName: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docPath = "users/$uid"
        return try {
            val docRef = db.collection("users").document(uid)
            val snap = docRef.get().await()
            if (!snap.exists()) {
                val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                val profile = StudentProfile(
                    userId = uid,
                    displayName = defaultName.ifBlank { "Class 9 Scholar" }.take(80),
                    lastStudyDate = today
                )
                docRef.set(profile.toCreateMap(uid)).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateProfileFields(updates: Map<String, Any>): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docPath = "users/$uid"
        return try {
            val payload = updates.toMutableMap().apply {
                this["updatedAt"] = FieldValue.serverTimestamp()
            }
            db.collection("users").document(uid).update(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    fun observeTestAttempts(userId: String): Flow<List<TestAttempt>> = flow {
        require(userId.isNotBlank())
        val path = "users/$userId/test_attempts"
        emitAll(
            db.collection("users").document(userId).collection("test_attempts")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { it.toObjects(TestAttempt::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, path, userId)
        )
    }

    suspend fun saveTestAttempt(
        testId: String,
        testTitle: String,
        subjectId: String,
        totalQuestions: Int,
        correctCount: Int,
        wrongCount: Int,
        scorePercent: Int,
        timeSpentSeconds: Int,
        weakTopics: List<String>
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/test_attempts"
        return try {
            val docRef = db.collection("users").document(uid).collection("test_attempts").document()
            val payload = mapOf(
                "userId" to uid,
                "testId" to testId.take(128).ifBlank { "test_custom" },
                "testTitle" to testTitle.take(160).ifBlank { "Class 9 Test" },
                "subjectId" to subjectId.take(64).ifBlank { "all" },
                "totalQuestions" to totalQuestions.coerceIn(1, 100),
                "correctCount" to correctCount.coerceIn(0, totalQuestions),
                "wrongCount" to wrongCount.coerceIn(0, totalQuestions),
                "scorePercent" to scorePercent.coerceIn(0, 100),
                "timeSpentSeconds" to timeSpentSeconds.coerceIn(0, 18000),
                "weakTopics" to weakTopics.take(20),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    fun observeBookmarks(userId: String): Flow<List<BookmarkItem>> = flow {
        require(userId.isNotBlank())
        val path = "users/$userId/bookmarks"
        emitAll(
            db.collection("users").document(userId).collection("bookmarks")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { it.toObjects(BookmarkItem::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, path, userId)
        )
    }

    suspend fun addBookmark(
        itemType: String,
        subjectId: String,
        chapterId: String,
        title: String,
        content: String,
        medium: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/bookmarks"
        return try {
            val docRef = db.collection("users").document(uid).collection("bookmarks").document()
            val safeType = if (itemType in listOf("QUESTION", "NOTE", "CHAPTER", "FORMULA")) itemType else "QUESTION"
            val safeMedium = if (medium in listOf("ENGLISH", "HINDI")) medium else "ENGLISH"
            val payload = mapOf(
                "userId" to uid,
                "itemType" to safeType,
                "subjectId" to subjectId.take(64).ifBlank { "math" },
                "chapterId" to chapterId.take(128),
                "title" to title.take(200).ifBlank { "Bookmark" },
                "content" to content.take(4000).ifBlank { title.take(200) },
                "medium" to safeMedium,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun removeBookmark(bookmarkId: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/bookmarks/$bookmarkId"
        return try {
            require(bookmarkId.isNotBlank())
            db.collection("users").document(uid).collection("bookmarks").document(bookmarkId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    fun observeSavedNotes(userId: String): Flow<List<SavedNote>> = flow {
        require(userId.isNotBlank())
        val path = "users/$userId/saved_notes"
        emitAll(
            db.collection("users").document(userId).collection("saved_notes")
                .orderBy("updatedAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { it.toObjects(SavedNote::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, path, userId)
        )
    }

    suspend fun savePersonalNote(
        subjectId: String,
        chapterId: String,
        title: String,
        body: String,
        tags: List<String>,
        offlineDownloaded: Boolean = false
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/saved_notes"
        return try {
            val docRef = db.collection("users").document(uid).collection("saved_notes").document()
            val payload = mapOf(
                "userId" to uid,
                "subjectId" to subjectId.take(64).ifBlank { "math" },
                "chapterId" to chapterId.take(128),
                "title" to title.take(200).ifBlank { "Study Note" },
                "body" to body.take(10000).ifBlank { "Notes" },
                "tags" to tags.take(10),
                "offlineDownloaded" to offlineDownloaded,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun deletePersonalNote(noteId: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/saved_notes/$noteId"
        return try {
            db.collection("users").document(uid).collection("saved_notes").document(noteId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    fun observeStudyLogs(userId: String): Flow<List<StudyLog>> = flow {
        require(userId.isNotBlank())
        val path = "users/$userId/study_logs"
        emitAll(
            db.collection("users").document(userId).collection("study_logs")
                .snapshots()
                .map { it.toObjects(StudyLog::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, path, userId)
        )
    }

    suspend fun logStudyActivity(
        dateKey: String,
        addMinutes: Int,
        addChapters: Int,
        addTests: Int,
        subjectId: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docId = "log_${dateKey.replace("-", "_")}"
        val docPath = "users/$uid/study_logs/$docId"
        return try {
            val docRef = db.collection("users").document(uid).collection("study_logs").document(docId)
            val snap = docRef.get().await()
            if (snap.exists()) {
                val curMin = (snap.getLong("minutesStudied") ?: 0L).toInt()
                val curCh = (snap.getLong("chaptersCompletedCount") ?: 0L).toInt()
                val curTests = (snap.getLong("testsTakenCount") ?: 0L).toInt()
                docRef.update(
                    mapOf(
                        "minutesStudied" to (curMin + addMinutes).coerceIn(0, 1440),
                        "chaptersCompletedCount" to (curCh + addChapters).coerceIn(0, 100),
                        "testsTakenCount" to (curTests + addTests).coerceIn(0, 100),
                        "subjectId" to subjectId.take(64),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "dateKey" to dateKey.take(16),
                        "minutesStudied" to addMinutes.coerceIn(0, 1440),
                        "chaptersCompletedCount" to addChapters.coerceIn(0, 100),
                        "testsTakenCount" to addTests.coerceIn(0, 100),
                        "subjectId" to subjectId.take(64),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    // --- Published Curriculum Queries (always filter published == true for students!) ---
    fun observePublishedSubjects(): Flow<List<AdminSubjectDoc>> = flow {
        val uid = requireUserId()
        emitAll(
            db.collection("subjects")
                .whereEqualTo("published", true)
                .snapshots()
                .map { it.toObjects(AdminSubjectDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, "subjects", uid)
        )
    }

    fun observePublishedChapters(): Flow<List<AdminChapterDoc>> = flow {
        val uid = requireUserId()
        emitAll(
            db.collection("chapters")
                .whereEqualTo("published", true)
                .snapshots()
                .map { it.toObjects(AdminChapterDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, "chapters", uid)
        )
    }

    fun observePublishedSamplePapers(): Flow<List<AdminSamplePaperDoc>> = flow {
        val uid = requireUserId()
        emitAll(
            db.collection("sample_papers")
                .whereEqualTo("published", true)
                .snapshots()
                .map { it.toObjects(AdminSamplePaperDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, "sample_papers", uid)
        )
    }

    fun observePublishedOnlineTests(): Flow<List<AdminOnlineTestDoc>> = flow {
        val uid = requireUserId()
        emitAll(
            db.collection("online_tests")
                .whereEqualTo("published", true)
                .snapshots()
                .map { it.toObjects(AdminOnlineTestDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, "online_tests", uid)
        )
    }

    fun observePublishedStudyMaterials(): Flow<List<AdminStudyMaterialDoc>> = flow {
        val uid = requireUserId()
        emitAll(
            db.collection("study_materials")
                .whereEqualTo("published", true)
                .snapshots()
                .map { it.toObjects(AdminStudyMaterialDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .wrapFirestoreFlowErrors(OperationType.LIST, "study_materials", uid)
        )
    }

    // --- Admin Write Operations ---
    suspend fun adminSaveSubject(
        titleEn: String,
        titleHi: String,
        descEn: String,
        descHi: String,
        syllabusSummary: String,
        category: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            val docRef = db.collection("subjects").document()
            docRef.set(
                mapOf(
                    "titleEn" to titleEn.take(100),
                    "titleHi" to titleHi.ifBlank { titleEn }.take(100),
                    "descriptionEn" to descEn.take(500),
                    "descriptionHi" to descHi.ifBlank { descEn }.take(500),
                    "syllabusSummary" to syllabusSummary.take(3000),
                    "category" to category.take(64).ifBlank { "Core" },
                    "published" to true,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "subjects")
            Result.failure(e)
        }
    }

    suspend fun adminSaveChapter(
        subjectId: String,
        chapterNumber: Int,
        titleEn: String,
        titleHi: String,
        introEn: String,
        explanationEn: String,
        summaryEn: String,
        questionText: String,
        answerText: String,
        pdfTitle: String,
        pdfUrl: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            val docRef = db.collection("chapters").document()
            val qaList = if (questionText.isNotBlank()) {
                listOf(mapOf("question" to questionText.take(1000), "answer" to answerText.take(2000)))
            } else emptyList()
            docRef.set(
                mapOf(
                    "subjectId" to subjectId.take(64),
                    "chapterNumber" to chapterNumber.coerceIn(1, 100),
                    "titleEn" to titleEn.take(160),
                    "titleHi" to titleHi.ifBlank { titleEn }.take(160),
                    "introEn" to introEn.take(2000),
                    "introHi" to introEn.take(2000),
                    "explanationEn" to explanationEn.take(8000),
                    "explanationHi" to explanationEn.take(8000),
                    "summaryEn" to summaryEn.take(3000),
                    "summaryHi" to summaryEn.take(3000),
                    "keyPoints" to listOf(summaryEn.take(300)).filter { it.isNotBlank() },
                    "qaItems" to qaList,
                    "pdfTitle" to pdfTitle.take(160),
                    "pdfUrl" to pdfUrl.take(1000),
                    "published" to true,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "chapters")
            Result.failure(e)
        }
    }

    suspend fun adminSaveSamplePaper(
        titleEn: String,
        titleHi: String,
        subjectId: String,
        category: String,
        difficulty: String,
        durationMinutes: Int,
        maxMarks: Int,
        questionsText: String,
        pdfUrl: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            val docRef = db.collection("sample_papers").document()
            docRef.set(
                mapOf(
                    "titleEn" to titleEn.take(160),
                    "titleHi" to titleHi.ifBlank { titleEn }.take(160),
                    "subjectId" to subjectId.take(64),
                    "paperCategory" to category.take(64),
                    "difficulty" to if (difficulty in listOf("EASY", "MEDIUM", "HARD")) difficulty else "MEDIUM",
                    "durationMinutes" to durationMinutes.coerceIn(5, 300),
                    "maxMarks" to maxMarks.coerceIn(5, 200),
                    "questionsText" to questionsText.take(12000).ifBlank { titleEn },
                    "pdfUrl" to pdfUrl.take(1000),
                    "published" to true,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "sample_papers")
            Result.failure(e)
        }
    }

    suspend fun adminSaveOnlineTest(
        titleEn: String,
        titleHi: String,
        subjectId: String,
        durationMinutes: Int,
        questionPrompt: String,
        optionA: String,
        optionB: String,
        optionC: String,
        optionD: String,
        correctIndex: Int,
        explanation: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            val docRef = db.collection("online_tests").document()
            val qMap = mapOf(
                "prompt" to questionPrompt.take(500),
                "options" to listOf(optionA, optionB, optionC, optionD),
                "correctIndex" to correctIndex.coerceIn(0, 3),
                "explanation" to explanation.take(500)
            )
            docRef.set(
                mapOf(
                    "titleEn" to titleEn.take(160),
                    "titleHi" to titleHi.ifBlank { titleEn }.take(160),
                    "subjectId" to subjectId.take(64),
                    "chapterId" to "",
                    "durationMinutes" to durationMinutes.coerceIn(1, 180),
                    "questions" to listOf(qMap),
                    "published" to true,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "online_tests")
            Result.failure(e)
        }
    }

    suspend fun adminSaveStudyMaterial(
        titleEn: String,
        titleHi: String,
        subjectId: String,
        materialType: String,
        contentEn: String,
        contentHi: String,
        pdfUrl: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            val docRef = db.collection("study_materials").document()
            docRef.set(
                mapOf(
                    "titleEn" to titleEn.take(160),
                    "titleHi" to titleHi.ifBlank { titleEn }.take(160),
                    "subjectId" to subjectId.take(64),
                    "chapterId" to "",
                    "materialType" to materialType.take(64).ifBlank { "REVISION" },
                    "contentEn" to contentEn.take(12000).ifBlank { titleEn },
                    "contentHi" to contentHi.take(12000),
                    "pdfUrl" to pdfUrl.take(1000),
                    "published" to true,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "study_materials")
            Result.failure(e)
        }
    }

    suspend fun adminDeleteDocument(collection: String, docId: String): Result<Unit> {
        return try {
            require(collection in listOf("subjects", "chapters", "sample_papers", "online_tests", "study_materials"))
            db.collection(collection).document(docId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, "$collection/$docId")
            Result.failure(e)
        }
    }
}
