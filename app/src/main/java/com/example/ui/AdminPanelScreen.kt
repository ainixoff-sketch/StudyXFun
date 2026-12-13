package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Publish
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.DifficultyLevel
import com.example.data.model.PaperCategory
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.WarningAmber
import com.example.util.bi
import com.example.viewmodel.StudyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val isAdmin by viewModel.isAdminUser.collectAsStateWithLifecycle()
    val subjects by viewModel.subjects.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    val papers by viewModel.samplePapers.collectAsStateWithLifecycle()
    val tests by viewModel.onlineTests.collectAsStateWithLifecycle()
    val notes by viewModel.studyNotes.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        bi(medium, "Subjects", "विषय"),
        bi(medium, "Chapters & PDFs", "अध्याय व PDF"),
        bi(medium, "Sample Papers", "सैंपल पेपर"),
        bi(medium, "Online Tests", "ऑनलाइन टेस्ट"),
        bi(medium, "Study Materials", "सामग्री")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Admin Panel", "एडमिन पैनल")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("admin_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Surface(
                color = if (isAdmin) SuccessEmerald.copy(alpha = 0.12f) else WarningAmber.copy(alpha = 0.14f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isAdmin) Icons.Rounded.VerifiedUser else Icons.Rounded.Lock,
                        contentDescription = null,
                        tint = if (isAdmin) SuccessEmerald else WarningAmber
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = if (isAdmin) {
                            bi(medium, "Owner / Admin Access Verified — Changes publish live to Firestore.", "एडमिन एक्सेस सत्यापित — आपके बदलाव लाइव प्रकाशित होंगे।")
                        } else {
                            bi(medium, "Read-Only Preview: Publishing requires the verified app owner Google account or /admins role.", "केवल पठन मोड: सामग्री प्रकाशित करने के लिए एडमिन खाता आवश्यक है।")
                        },
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            if (!isAdmin) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(bi(medium, "Live Curriculum Overview", "पाठ्यक्रम सारांश"), style = MaterialTheme.typography.titleMedium)
                                Text("• ${subjects.size} ${bi(medium, "Subjects active", "सक्रिय विषय")}")
                                Text("• ${chapters.size} ${bi(medium, "NCERT & Admin Chapters", "अध्याय")}")
                                Text("• ${papers.size} ${bi(medium, "Sample Papers", "सैंपल पेपर")}")
                                Text("• ${tests.size} ${bi(medium, "Online Tests", "ऑनलाइन टेस्ट")}")
                                Text("• ${notes.size} ${bi(medium, "Study Notes & Sheets", "नोट्स एवं शीट्स")}")
                            }
                        }
                    }
                }
                return@Column
            }

            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                tabs.forEachIndexed { index, label ->
                    Tab(selected = selectedTab == index, onClick = { selectedTab = index }, text = { Text(label) })
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (selectedTab) {
                    0 -> item { AdminSubjectForm(viewModel = viewModel) }
                    1 -> item { AdminChapterForm(viewModel = viewModel, subjectIds = subjects.map { it.id }) }
                    2 -> item { AdminSamplePaperForm(viewModel = viewModel, subjectIds = subjects.map { it.id }) }
                    3 -> item { AdminOnlineTestForm(viewModel = viewModel, subjectIds = subjects.map { it.id }) }
                    else -> item { AdminMaterialForm(viewModel = viewModel, subjectIds = subjects.map { it.id }) }
                }
            }
        }
    }
}

@Composable
private fun AdminSubjectForm(viewModel: StudyViewModel) {
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var descEn by remember { mutableStateOf("") }
    var syllabus by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Core") }

    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Add / Publish Subject", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Subject Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Subject Title (Hindi)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = descEn, onValueChange = { descEn = it }, label = { Text("Short Description / Book Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = syllabus, onValueChange = { syllabus = it }, label = { Text("2026-27 Syllabus Summary") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Core", "Elective").forEach { cat ->
                    FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(cat) })
                }
            }
            Button(
                onClick = {
                    viewModel.adminPublishSubject(titleEn, titleHi, descEn, syllabus, category)
                    titleEn = ""; titleHi = ""; descEn = ""; syllabus = ""
                },
                enabled = titleEn.isNotBlank() && syllabus.isNotBlank(),
                modifier = Modifier.fillMaxWidth().testTag("admin_publish_subject_btn")
            ) {
                Icon(Icons.Rounded.Publish, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Publish Subject")
            }
        }
    }
}

@Composable
private fun AdminChapterForm(viewModel: StudyViewModel, subjectIds: List<String>) {
    var subjectId by remember { mutableStateOf(subjectIds.firstOrNull() ?: "math") }
    var chapterNum by remember { mutableStateOf("1") }
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var intro by remember { mutableStateOf("") }
    var explanation by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf("") }
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var pdfTitle by remember { mutableStateOf("") }
    var pdfUrl by remember { mutableStateOf("") }

    Card(shape = RoundedCornerShape(18.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Add Chapter, Q&A & PDF", style = MaterialTheme.typography.titleMedium)
            SubjectChipSelector(subjectIds = subjectIds, selected = subjectId, onSelect = { subjectId = it })
            OutlinedTextField(value = chapterNum, onValueChange = { chapterNum = it.filter(Char::isDigit) }, label = { Text("Chapter Number") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Chapter Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Chapter Title (Hindi)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = intro, onValueChange = { intro = it }, label = { Text("Introduction") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Easy Explanation") }, minLines = 3, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = summary, onValueChange = { summary = it }, label = { Text("Summary") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("Sample Question (Optional)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = answer, onValueChange = { answer = it }, label = { Text("Answer (Optional)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = pdfTitle, onValueChange = { pdfTitle = it }, label = { Text("PDF Title (Optional)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = pdfUrl, onValueChange = { pdfUrl = it }, label = { Text("PDF Link URL (Optional)") }, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    viewModel.adminPublishChapter(
                        subjectId, chapterNum.toIntOrNull() ?: 1, titleEn, titleHi, intro, explanation, summary, question, answer, pdfTitle, pdfUrl
                    )
                    titleEn = ""; titleHi = ""; intro = ""; explanation = ""; summary = ""; question = ""; answer = ""; pdfTitle = ""; pdfUrl = ""
                },
                enabled = titleEn.isNotBlank() && explanation.isNotBlank(),
                modifier = Modifier.fillMaxWidth().testTag("admin_publish_chapter_btn")
            ) {
                Icon(Icons.Rounded.Publish, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Publish Chapter")
            }
        }
    }
}

@Composable
private fun AdminSamplePaperForm(viewModel: StudyViewModel, subjectIds: List<String>) {
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var subjectId by remember { mutableStateOf(subjectIds.firstOrNull() ?: "math") }
    var category by remember { mutableStateOf(PaperCategory.CBSE_SAMPLE.name) }
    var difficulty by remember { mutableStateOf(DifficultyLevel.MEDIUM.name) }
    var duration by remember { mutableStateOf("180") }
    var marks by remember { mutableStateOf("80") }
    var questionsText by remember { mutableStateOf("") }
    var pdfUrl by remember { mutableStateOf("") }

    Card(shape = RoundedCornerShape(18.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Create Sample / Practice Paper", style = MaterialTheme.typography.titleMedium)
            SubjectChipSelector(subjectIds = subjectIds, selected = subjectId, onSelect = { subjectId = it })
            OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Paper Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Paper Title (Hindi)") }, modifier = Modifier.fillMaxWidth())
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(PaperCategory.entries) { cat ->
                    FilterChip(selected = category == cat.name, onClick = { category = cat.name }, label = { Text(cat.labelEn) })
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                DifficultyLevel.entries.forEach { d ->
                    FilterChip(selected = difficulty == d.name, onClick = { difficulty = d.name }, label = { Text(d.labelEn) })
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = duration, onValueChange = { duration = it.filter(Char::isDigit) }, label = { Text("Minutes") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = marks, onValueChange = { marks = it.filter(Char::isDigit) }, label = { Text("Max Marks") }, modifier = Modifier.weight(1f))
            }
            OutlinedTextField(value = questionsText, onValueChange = { questionsText = it }, label = { Text("Paper Sections & Questions") }, minLines = 4, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = pdfUrl, onValueChange = { pdfUrl = it }, label = { Text("PDF URL (Optional)") }, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    viewModel.adminPublishSamplePaper(
                        titleEn, titleHi, subjectId, category, difficulty,
                        duration.toIntOrNull() ?: 90, marks.toIntOrNull() ?: 80, questionsText, pdfUrl
                    )
                    titleEn = ""; titleHi = ""; questionsText = ""; pdfUrl = ""
                },
                enabled = titleEn.isNotBlank() && questionsText.isNotBlank(),
                modifier = Modifier.fillMaxWidth().testTag("admin_publish_paper_btn")
            ) {
                Text("Publish Sample Paper")
            }
        }
    }
}

@Composable
private fun AdminOnlineTestForm(viewModel: StudyViewModel, subjectIds: List<String>) {
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var subjectId by remember { mutableStateOf(subjectIds.firstOrNull() ?: "math") }
    var duration by remember { mutableStateOf("20") }
    var prompt by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var explanation by remember { mutableStateOf("") }

    Card(shape = RoundedCornerShape(18.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Add Online MCQ Test", style = MaterialTheme.typography.titleMedium)
            SubjectChipSelector(subjectIds = subjectIds, selected = subjectId, onSelect = { subjectId = it })
            OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Test Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Test Title (Hindi)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = duration, onValueChange = { duration = it.filter(Char::isDigit) }, label = { Text("Timer (Minutes)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = prompt, onValueChange = { prompt = it }, label = { Text("MCQ Question Prompt") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("A", "B", "C", "D").forEachIndexed { idx, label ->
                    FilterChip(selected = correctIdx == idx, onClick = { correctIdx = idx }, label = { Text("Ans: $label") })
                }
            }
            OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Answer Explanation") }, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    viewModel.adminPublishOnlineTest(
                        titleEn, titleHi, subjectId, duration.toIntOrNull() ?: 20,
                        prompt, optA, optB, optC, optD, correctIdx, explanation
                    )
                    titleEn = ""; titleHi = ""; prompt = ""; optA = ""; optB = ""; optC = ""; optD = ""; explanation = ""
                },
                enabled = titleEn.isNotBlank() && prompt.isNotBlank() && optA.isNotBlank() && optB.isNotBlank(),
                modifier = Modifier.fillMaxWidth().testTag("admin_publish_test_btn")
            ) {
                Text("Publish Online MCQ Test")
            }
        }
    }
}

@Composable
private fun AdminMaterialForm(viewModel: StudyViewModel, subjectIds: List<String>) {
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var subjectId by remember { mutableStateOf(subjectIds.firstOrNull() ?: "math") }
    var materialType by remember { mutableStateOf("REVISION") }
    var contentEn by remember { mutableStateOf("") }
    var contentHi by remember { mutableStateOf("") }
    var pdfUrl by remember { mutableStateOf("") }

    Card(shape = RoundedCornerShape(18.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Manage Notes & Study Material", style = MaterialTheme.typography.titleMedium)
            SubjectChipSelector(subjectIds = subjectIds, selected = subjectId, onSelect = { subjectId = it })
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(listOf("HANDWRITTEN", "REVISION", "QUICK_SHEET", "FORMULA", "GRAMMAR", "VOCABULARY")) { t ->
                    FilterChip(selected = materialType == t, onClick = { materialType = t }, label = { Text(t) })
                }
            }
            OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Material Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Material Title (Hindi)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = contentEn, onValueChange = { contentEn = it }, label = { Text("Content (English)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = contentHi, onValueChange = { contentHi = it }, label = { Text("Content (Hindi)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = pdfUrl, onValueChange = { pdfUrl = it }, label = { Text("PDF URL (Optional)") }, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    viewModel.adminPublishMaterial(titleEn, titleHi, subjectId, materialType, contentEn, contentHi, pdfUrl)
                    titleEn = ""; titleHi = ""; contentEn = ""; contentHi = ""; pdfUrl = ""
                },
                enabled = titleEn.isNotBlank() && contentEn.isNotBlank(),
                modifier = Modifier.fillMaxWidth().testTag("admin_publish_material_btn")
            ) {
                Text("Publish Study Material")
            }
        }
    }
}

@Composable
private fun SubjectChipSelector(
    subjectIds: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        items(subjectIds) { id ->
            FilterChip(
                selected = selected == id,
                onClick = { onSelect(id) },
                label = { Text(id.uppercase()) }
            )
        }
    }
}
