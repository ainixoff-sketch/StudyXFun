package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class StudentProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Class 9 Scholar",
    val medium: String = StudyMedium.ENGLISH.name,
    val dailyGoalMinutes: Long = 45L,
    val streakDays: Long = 1L,
    val lastStudyDate: String = "",
    val examName: String = "CBSE Class 9 Annual Exam 2027",
    val examDateMillis: Long = 1799990000000L,
    val totalStudyMinutes: Long = 0L,
    val completedChapterIds: List<String> = emptyList(),
    val darkMode: Boolean = false,
    val reminderEnabled: Boolean = false,
    val reminderHour: Long = 18L,
    val reminderMinute: Long = 30L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toCreateMap(uid: String): Map<String, Any> = mapOf(
        "userId" to uid,
        "displayName" to displayName.take(80).ifBlank { "Class 9 Scholar" },
        "medium" to if (medium in listOf("ENGLISH", "HINDI")) medium else "ENGLISH",
        "dailyGoalMinutes" to dailyGoalMinutes.coerceIn(10L, 720L),
        "streakDays" to streakDays.coerceIn(0L, 3650L),
        "lastStudyDate" to lastStudyDate.take(32),
        "examName" to examName.take(100).ifBlank { "CBSE Class 9 Annual Exam" },
        "examDateMillis" to examDateMillis.coerceAtLeast(0L),
        "totalStudyMinutes" to totalStudyMinutes.coerceIn(0L, 1000000L),
        "completedChapterIds" to completedChapterIds.take(200),
        "darkMode" to darkMode,
        "reminderEnabled" to reminderEnabled,
        "reminderHour" to reminderHour.coerceIn(0L, 23L),
        "reminderMinute" to reminderMinute.coerceIn(0L, 59L),
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp()
    )
}

@Keep
@IgnoreExtraProperties
data class TestAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val testId: String = "",
    val testTitle: String = "",
    val subjectId: String = "",
    val totalQuestions: Long = 0L,
    val correctCount: Long = 0L,
    val wrongCount: Long = 0L,
    val scorePercent: Long = 0L,
    val timeSpentSeconds: Long = 0L,
    val weakTopics: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class BookmarkItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemType: String = "QUESTION",
    val subjectId: String = "math",
    val chapterId: String = "",
    val title: String = "",
    val content: String = "",
    val medium: String = "ENGLISH",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SavedNote(
    @DocumentId val id: String = "",
    val userId: String = "",
    val subjectId: String = "math",
    val chapterId: String = "",
    val title: String = "",
    val body: String = "",
    val tags: List<String> = emptyList(),
    val offlineDownloaded: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class StudyLog(
    @DocumentId val id: String = "",
    val userId: String = "",
    val dateKey: String = "",
    val minutesStudied: Long = 0L,
    val chaptersCompletedCount: Long = 0L,
    val testsTakenCount: Long = 0L,
    val subjectId: String = "math",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AdminSubjectDoc(
    @DocumentId val id: String = "",
    val titleEn: String = "",
    val titleHi: String = "",
    val descriptionEn: String = "",
    val descriptionHi: String = "",
    val syllabusSummary: String = "",
    val category: String = "Core",
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AdminChapterDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val chapterNumber: Long = 1L,
    val titleEn: String = "",
    val titleHi: String = "",
    val introEn: String = "",
    val introHi: String = "",
    val explanationEn: String = "",
    val explanationHi: String = "",
    val summaryEn: String = "",
    val summaryHi: String = "",
    val keyPoints: List<String> = emptyList(),
    val qaItems: List<Map<String, String>> = emptyList(),
    val pdfTitle: String = "",
    val pdfUrl: String = "",
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AdminSamplePaperDoc(
    @DocumentId val id: String = "",
    val titleEn: String = "",
    val titleHi: String = "",
    val subjectId: String = "",
    val paperCategory: String = "CBSE_SAMPLE",
    val difficulty: String = "MEDIUM",
    val durationMinutes: Long = 90L,
    val maxMarks: Long = 80L,
    val questionsText: String = "",
    val pdfUrl: String = "",
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AdminOnlineTestDoc(
    @DocumentId val id: String = "",
    val titleEn: String = "",
    val titleHi: String = "",
    val subjectId: String = "",
    val chapterId: String = "",
    val durationMinutes: Long = 20L,
    val questions: List<Map<String, Any>> = emptyList(),
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AdminStudyMaterialDoc(
    @DocumentId val id: String = "",
    val titleEn: String = "",
    val titleHi: String = "",
    val subjectId: String = "",
    val chapterId: String = "",
    val materialType: String = "REVISION",
    val contentEn: String = "",
    val contentHi: String = "",
    val pdfUrl: String = "",
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
