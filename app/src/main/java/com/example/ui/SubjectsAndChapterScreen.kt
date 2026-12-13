package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ChapterContent
import com.example.data.model.StudentProfile
import com.example.data.model.StudyMedium
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.SuccessEmerald
import com.example.util.PdfGenerator
import com.example.util.bi
import com.example.viewmodel.StudyViewModel
import com.example.viewmodel.UiState
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    subjectId: String,
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onStartSubjectTest: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val subjects by viewModel.subjects.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val profile = (profileState as? UiState.Success)?.data ?: StudentProfile()

    val subject = subjects.find { it.id == subjectId }
    val subjectChapters = remember(chapters, subjectId) {
        chapters.filter { it.subjectId == subjectId }.sortedBy { it.chapterNumber }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(subject?.title?.get(medium) ?: subjectId.uppercase())
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("subject_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (subject != null) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = subject.subtitle.get(medium),
                                style = MaterialTheme.typography.titleMedium,
                                color = subject.accentColor
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = subject.syllabusSummary.get(medium),
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { onStartSubjectTest(subject.id) },
                                modifier = Modifier.testTag("subject_quick_test_btn")
                            ) {
                                Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(bi(medium, "Take ${subject.title.en} Mock Test", "${subject.title.hi} मॉक टेस्ट दें"))
                            }
                        }
                    }
                }
            }

            items(subjectChapters, key = { it.id }) { chapter ->
                val isDone = profile.completedChapterIds.contains(chapter.id)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenChapter(chapter.id) }
                        .testTag("chapter_item_${chapter.id}"),
                    shape = RoundedCornerShape(18.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isDone) SuccessEmerald.copy(alpha = 0.14f)
                                    else BrightBlue.copy(alpha = 0.12f)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${chapter.chapterNumber}",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isDone) SuccessEmerald else BrightBlue
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            if (chapter.subStream.isNotBlank()) {
                                Text(
                                    text = chapter.subStream,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricPurple
                                )
                            }
                            Text(
                                text = chapter.title.get(medium),
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = chapter.intro.get(medium),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                        }
                        IconButton(
                            onClick = { viewModel.toggleChapterCompleted(chapter.id, chapter.subjectId) },
                            modifier = Modifier.testTag("toggle_done_${chapter.id}")
                        ) {
                            Icon(
                                imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                contentDescription = "Toggle chapter completion",
                                tint = if (isDone) SuccessEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    chapterId: String,
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenPdf: (File) -> Unit,
    onAskAiTeacher: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val profile = (profileState as? UiState.Success)?.data ?: StudentProfile()

    val chapter = chapters.find { it.id == chapterId }
    var selectedTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(chapterId) {
        if (chapter != null) {
            viewModel.recordChapterOpened(chapter.id, chapter.subjectId)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(chapter?.title?.get(medium) ?: "Chapter") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("chapter_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (chapter != null) {
                        IconButton(
                            onClick = {
                                viewModel.addBookmark(
                                    itemType = "CHAPTER",
                                    subjectId = chapter.subjectId,
                                    chapterId = chapter.id,
                                    title = chapter.title.get(medium),
                                    content = chapter.summary.get(medium)
                                )
                            },
                            modifier = Modifier.testTag("chapter_bookmark_btn")
                        ) {
                            Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Bookmark Chapter")
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (chapter == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(bi(medium, "Chapter content is not available yet.", "यह अध्याय अभी उपलब्ध नहीं है।"))
            }
            return@Scaffold
        }

        val isDone = profile.completedChapterIds.contains(chapter.id)
        val tabs = listOf(
            bi(medium, "Explanation", "सरल व्याख्या"),
            bi(medium, "Definitions & Key Points", "परिभाषा व मुख्य बिंदु"),
            bi(medium, "Q & A", "प्रश्नोत्तर"),
            bi(medium, "Summary & Practice", "सारांश व अभ्यास")
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (selectedTab) {
                    0 -> {
                        item {
                            SectionBox(
                                title = bi(medium, "Chapter Introduction", "अध्याय परिचय"),
                                body = chapter.intro.get(medium)
                            )
                        }
                        item {
                            SectionBox(
                                title = bi(medium, "Easy Concept Explanation", "आसान भाषा में व्याख्या"),
                                body = chapter.explanation.get(medium)
                            )
                        }
                        if (chapter.pdfUrl.isNotBlank()) {
                            item {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = bi(medium, "Admin Reference PDF Link: ${chapter.pdfUrl}", "प्रशासक संदर्भ PDF लिंक: ${chapter.pdfUrl}"),
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                    1 -> {
                        if (chapter.definitions.isNotEmpty()) {
                            item {
                                Text(
                                    text = bi(medium, "Important Definitions", "महत्वपूर्ण परिभाषाएँ"),
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            items(chapter.definitions) { def ->
                                Card(shape = RoundedCornerShape(14.dp)) {
                                    Text(
                                        text = def.get(medium),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                        }
                        item {
                            Text(
                                text = bi(medium, "Key Exam Points", "परीक्षा हेतु मुख्य बिंदु"),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        items(chapter.keyPoints) { pt ->
                            Card(shape = RoundedCornerShape(14.dp)) {
                                Text(
                                    text = "• ${pt.get(medium)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    }
                    2 -> {
                        items(chapter.qaItems, key = { it.id }) { qa ->
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            color = if (qa.officialNcertLabel) BrightBlue.copy(alpha = 0.14f) else ElectricPurple.copy(alpha = 0.12f),
                                            shape = RoundedCornerShape(50.dp)
                                        ) {
                                            Text(
                                                text = if (qa.officialNcertLabel) qa.tier.getLabel(medium) else "${qa.tier.getLabel(medium)} • Practice",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (qa.officialNcertLabel) BrightBlue else ElectricPurple,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                viewModel.addBookmark(
                                                    itemType = "QUESTION",
                                                    subjectId = chapter.subjectId,
                                                    chapterId = chapter.id,
                                                    title = qa.question.get(medium),
                                                    content = qa.answer.get(medium)
                                                )
                                            },
                                            modifier = Modifier.testTag("bookmark_qa_${qa.id}")
                                        ) {
                                            Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Bookmark Question")
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = qa.question.get(medium),
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "${bi(medium, "Answer", "उत्तर")}: ${qa.answer.get(medium)}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                    else -> {
                        item {
                            SectionBox(
                                title = bi(medium, "Chapter Summary", "अध्याय का सारांश"),
                                body = chapter.summary.get(medium)
                            )
                        }
                        item {
                            Text(
                                text = bi(medium, "Practice Exercises", "अभ्यास प्रश्न"),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        items(chapter.practiceExercise) { ex ->
                            Card(shape = RoundedCornerShape(14.dp)) {
                                Text(
                                    text = ex.get(medium),
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Bottom Action Bar for Chapter
            Surface(tonalElevation = 4.dp, shadowElevation = 6.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val pdfFile = generateChapterPdf(context, chapter, medium)
                            viewModel.savePersonalNote(
                                subjectId = chapter.subjectId,
                                chapterId = chapter.id,
                                title = "${chapter.title.get(medium)} (PDF)",
                                body = chapter.summary.get(medium),
                                offlineDownloaded = true
                            )
                            onOpenPdf(pdfFile)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chapter_pdf_btn")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(bi(medium, "PDF", "PDF देखें"))
                    }
                    OutlinedButton(
                        onClick = {
                            onAskAiTeacher(
                                bi(
                                    medium,
                                    "Explain Class 9 NCERT chapter '${chapter.title.en}' in simple points with examples.",
                                    "कक्षा 9 NCERT अध्याय '${chapter.title.hi}' को उदाहरण सहित सरल बिंदुओं में समझाएँ।"
                                )
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chapter_ai_btn")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(bi(medium, "Ask AI", "AI से पूछें"))
                    }
                    Button(
                        onClick = { viewModel.toggleChapterCompleted(chapter.id, chapter.subjectId) },
                        modifier = Modifier
                            .weight(1.2f)
                            .testTag("chapter_complete_btn")
                    ) {
                        Text(
                            if (isDone) bi(medium, "Completed ✓", "पूर्ण ✓")
                            else bi(medium, "Mark Done", "पूर्ण करें")
                        )
                    }
                }
            }
        }
    }
}

private fun com.example.data.model.QuestionTier.getLabel(medium: StudyMedium): String =
    if (medium == StudyMedium.HINDI) labelHi else labelEn

@Composable
private fun SectionBox(title: String, body: String) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = body, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

private fun generateChapterPdf(
    context: android.content.Context,
    chapter: ChapterContent,
    medium: StudyMedium
): File {
    val sections = mutableListOf<Pair<String, String>>()
    sections += bi(medium, "Introduction", "परिचय") to chapter.intro.get(medium)
    sections += bi(medium, "Explanation", "व्याख्या") to chapter.explanation.get(medium)
    if (chapter.keyPoints.isNotEmpty()) {
        sections += bi(medium, "Key Points", "मुख्य बिंदु") to chapter.keyPoints.joinToString("\n") { "• ${it.get(medium)}" }
    }
    if (chapter.qaItems.isNotEmpty()) {
        sections += bi(medium, "Important Q&A", "महत्वपूर्ण प्रश्नोत्तर") to chapter.qaItems.joinToString("\n\n") {
            "Q: ${it.question.get(medium)}\nA: ${it.answer.get(medium)}"
        }
    }
    sections += bi(medium, "Summary", "सारांश") to chapter.summary.get(medium)

    return PdfGenerator.generateStudyPdf(
        context = context,
        fileNameSlug = "chapter_${chapter.id}_${medium.name.lowercase()}",
        title = "Ch ${chapter.chapterNumber}: ${chapter.title.get(medium)}",
        subtitle = "${chapter.subjectId.uppercase()} | ${medium.labelEn}",
        sections = sections
    )
}
