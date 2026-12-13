package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.EnglishColor
import com.example.ui.theme.HindiColor
import com.example.ui.theme.ItColor
import com.example.ui.theme.MathColor
import com.example.ui.theme.SanskritColor
import com.example.ui.theme.ScienceColor
import com.example.ui.theme.SstColor

enum class StudyMedium(val labelEn: String, val labelHi: String) {
    ENGLISH("English Medium", "अंग्रेजी माध्यम"),
    HINDI("Hindi Medium", "हिंदी माध्यम");

    companion object {
        fun fromRaw(raw: String?): StudyMedium =
            entries.firstOrNull { it.name == raw } ?: ENGLISH
    }
}

enum class SubjectId(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val bookEn: String,
    val bookHi: String,
    val accentColor: Color
) {
    MATH("math", "Mathematics", "गणित", "NCERT Class 9 Maths", "एनसीईआरटी कक्षा 9 गणित", MathColor),
    SCIENCE("science", "Science", "विज्ञान", "NCERT Class 9 Science", "एनसीईआरटी कक्षा 9 विज्ञान", ScienceColor),
    SST("sst", "Social Science", "सामाजिक विज्ञान", "History, Geography, Civics, Eco", "इतिहास, भूगोल, राजनीति, अर्थशास्त्र", SstColor),
    ENGLISH("english", "English", "अंग्रेजी", "Beehive & Moments", "बीहाइव और मोमेंट्स", EnglishColor),
    HINDI("hindi", "Hindi", "हिंदी", "Kshitij & Kritika (Course A)", "क्षितिज और कृतिका (कोर्स अ)", HindiColor),
    SANSKRIT("sanskrit", "Sanskrit", "संस्कृत", "Shemushi Prathamo Bhagah", "शेमुषी प्रथमो भागः", SanskritColor),
    IT("it", "Information Tech", "सूचना प्रौद्योगिकी", "CBSE Code 402 (Optional)", "सीबीएसई कोड 402 (वैकल्पिक)", ItColor);

    companion object {
        fun fromId(id: String): SubjectId =
            entries.firstOrNull { it.id == id } ?: MATH
    }
}

enum class QuestionTier(val labelEn: String, val labelHi: String) {
    NCERT_TEXTBOOK("NCERT Textbook", "NCERT पाठ्यपुस्तक"),
    VERY_SHORT("Very Short (1 Mark)", "अति लघु उत्तरीय (1 अंक)"),
    SHORT("Short Answer (2-3 Marks)", "लघु उत्तरीय (2-3 अंक)"),
    LONG("Long Answer (4-5 Marks)", "दीर्घ उत्तरीय (4-5 अंक)")
}

enum class QuestionFormat(val labelEn: String, val labelHi: String) {
    MCQ("Multiple Choice", "बहुविकल्पीय (MCQ)"),
    TRUE_FALSE("True / False", "सत्य / असत्य"),
    FILL_BLANK("Fill in the Blank", "रिक्त स्थान भरें"),
    MATCH_FOLLOWING("Match the Following", "सही मिलान करें"),
    ONE_WORD("One-Word Answer", "एक शब्द में उत्तर"),
    SHORT_ANSWER("Short Answer", "संक्षिप्त उत्तर")
}

enum class DifficultyLevel(val labelEn: String, val labelHi: String) {
    EASY("Easy", "आसान"),
    MEDIUM("Medium", "मध्यम"),
    HARD("Hard", "कठिन");

    companion object {
        fun fromRaw(raw: String?): DifficultyLevel =
            entries.firstOrNull { it.name == raw } ?: MEDIUM
    }
}

enum class PaperCategory(val labelEn: String, val labelHi: String) {
    CBSE_SAMPLE("CBSE Sample Papers", "CBSE सैंपल पेपर"),
    HALF_YEARLY("Half-Yearly Exam", "अर्धवार्षिक परीक्षा"),
    ANNUAL("Annual Examination", "वार्षिक परीक्षा"),
    UNIT_TEST("Unit Tests", "यूनिट टेस्ट"),
    PERIODIC_TEST("Periodic Tests", "आवधिक परीक्षा (PT)"),
    SCHOOL_PRACTICE("School Practice Papers", "स्कूल अभ्यास पत्र"),
    PREVIOUS_YEAR("Previous Year Papers", "पिछले वर्षों के प्रश्नपत्र"),
    CHAPTER_PRACTICE("Chapter-Wise Practice", "अध्याय-वार अभ्यास पत्र"),
    IMPORTANT_QUESTIONS("Important Exam Questions", "महत्वपूर्ण परीक्षा प्रश्न")
}

data class BilingualText(val en: String, val hi: String) {
    fun get(medium: StudyMedium): String = if (medium == StudyMedium.HINDI) hi else en
}

data class QaItem(
    val id: String,
    val tier: QuestionTier,
    val question: BilingualText,
    val answer: BilingualText,
    val officialNcertLabel: Boolean = false
)

data class ChapterContent(
    val id: String,
    val subjectId: String,
    val subStream: String = "",
    val chapterNumber: Int,
    val title: BilingualText,
    val intro: BilingualText,
    val explanation: BilingualText,
    val definitions: List<BilingualText>,
    val keyPoints: List<BilingualText>,
    val summary: BilingualText,
    val qaItems: List<QaItem>,
    val practiceExercise: List<BilingualText>,
    val fromAdmin: Boolean = false,
    val pdfUrl: String = ""
)

data class SubjectInfo(
    val id: String,
    val title: BilingualText,
    val subtitle: BilingualText,
    val syllabusSummary: BilingualText,
    val accentColor: Color,
    val isOptional: Boolean = false,
    val fromAdmin: Boolean = false
)

data class SamplePaper(
    val id: String,
    val title: BilingualText,
    val subjectId: String,
    val category: PaperCategory,
    val difficulty: DifficultyLevel,
    val durationMinutes: Int,
    val maxMarks: Int,
    val instructions: BilingualText,
    val sections: List<BilingualText>,
    val fromAdmin: Boolean = false,
    val externalPdfUrl: String = ""
)

data class TestQuestion(
    val id: String,
    val subjectId: String,
    val chapterId: String,
    val topicTag: String,
    val format: QuestionFormat,
    val prompt: BilingualText,
    val options: List<BilingualText> = emptyList(),
    val correctOptionIndex: Int = 0,
    val acceptedKeywords: List<String> = emptyList(),
    val matchPairs: List<Pair<String, String>> = emptyList(),
    val explanation: BilingualText
)

data class OnlineTestPack(
    val id: String,
    val title: BilingualText,
    val subjectId: String,
    val chapterId: String,
    val isFullSyllabus: Boolean,
    val durationMinutes: Int,
    val questions: List<TestQuestion>,
    val fromAdmin: Boolean = false
)

data class StudyNote(
    val id: String,
    val subjectId: String,
    val chapterId: String,
    val category: String, // "HANDWRITTEN", "REVISION", "QUICK_SHEET", "FORMULA", "GRAMMAR", "VOCABULARY"
    val title: BilingualText,
    val content: BilingualText,
    val fromAdmin: Boolean = false,
    val externalPdfUrl: String = ""
)

data class FormulaItem(
    val id: String,
    val subjectId: String,
    val chapterTitle: BilingualText,
    val name: BilingualText,
    val expression: String,
    val note: BilingualText
)

data class SstTimelineItem(
    val year: String,
    val stream: String,
    val event: BilingualText
)

data class MapPoint(
    val id: String,
    val label: BilingualText,
    val region: String, // "INDIA" or "WORLD"
    val xFraction: Float,
    val yFraction: Float,
    val hint: BilingualText
)

data class ScienceExperiment(
    val id: String,
    val stream: String, // Physics, Chemistry, Biology
    val title: BilingualText,
    val aim: BilingualText,
    val procedure: BilingualText,
    val observation: BilingualText
)
