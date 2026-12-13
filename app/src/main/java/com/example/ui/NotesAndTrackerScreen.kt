package com.example.ui

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DownloadDone
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.SavedNote
import com.example.data.model.StudentProfile
import com.example.data.model.StudyLog
import com.example.data.model.StudyMedium
import com.example.data.model.SubjectId
import com.example.data.model.TestAttempt
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.WarningAmber
import com.example.util.PdfGenerator
import com.example.util.bi
import com.example.viewmodel.StudyViewModel
import com.example.viewmodel.UiState
import java.io.File
import kotlin.math.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesHubScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenPdf: (File) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val notes by viewModel.studyNotes.collectAsStateWithLifecycle()
    val savedNotesState by viewModel.savedNotesState.collectAsStateWithLifecycle()
    val savedNotes = (savedNotesState as? UiState.Success)?.data ?: emptyList()

    var selectedFilter by remember { mutableStateOf("ALL") }
    var showCreateDialog by remember { mutableStateOf(false) }
    var refreshTrigger by remember { mutableIntStateOf(0) }
    val downloadedPdfs = remember(refreshTrigger) { PdfGenerator.getDownloadedPdfs(context) }

    val filters = listOf(
        "ALL" to bi(medium, "All", "सभी"),
        "HANDWRITTEN" to bi(medium, "Handwritten", "हस्तलिखित"),
        "REVISION" to bi(medium, "Revision", "रिवीजन"),
        "QUICK_SHEET" to bi(medium, "Quick Sheets", "त्वरित शीट"),
        "GRAMMAR" to bi(medium, "Grammar", "व्याकरण"),
        "VOCABULARY" to bi(medium, "Vocabulary", "शब्दावली"),
        "MY_NOTES" to bi(medium, "My Saved Notes", "मेरे नोट्स"),
        "OFFLINE_PDFS" to bi(medium, "Offline PDFs", "ऑफ़लाइन PDF")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Notes & Study Material", "नोट्स एवं अध्ययन सामग्री")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("notes_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showCreateDialog = true },
                containerColor = ElectricPurple,
                contentColor = CrispWhite,
                modifier = Modifier.testTag("create_personal_note_fab")
            ) {
                Icon(Icons.Rounded.Add, contentDescription = bi(medium, "New Note", "नया नोट"))
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filters) { (key, label) ->
                    FilterChip(
                        selected = selectedFilter == key,
                        onClick = { selectedFilter = key },
                        label = { Text(label) },
                        modifier = Modifier.testTag("notes_filter_$key")
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (selectedFilter == "MY_NOTES") {
                    if (savedNotes.isEmpty()) {
                        item {
                            EmptyStateCard(
                                title = bi(medium, "No Saved Notes Yet", "अभी कोई सहेजा गया नोट नहीं"),
                                subtitle = bi(
                                    medium,
                                    "Tap + to write your own Class 9 revision note or save replies from the AI Study Teacher.",
                                    "अपना खुद का नोट लिखने के लिए + बटन दबाएँ या AI शिक्षक के उत्तर सहेजें।"
                                )
                            )
                        }
                    } else {
                        items(savedNotes, key = { it.id }) { note ->
                            PersonalNoteCard(
                                note = note,
                                medium = medium,
                                onOpenPdf = {
                                    val f = PdfGenerator.generateStudyPdf(
                                        context = context,
                                        fileNameSlug = "note_${note.id}",
                                        title = note.title,
                                        subtitle = "My Saved Study Note • ${note.subjectId.uppercase()}",
                                        sections = listOf(note.title to note.body)
                                    )
                                    refreshTrigger++
                                    onOpenPdf(f)
                                },
                                onShare = {
                                    PdfGenerator.shareText(context, note.title, note.body, "Share Study Note")
                                },
                                onDelete = { viewModel.deletePersonalNote(note.id) }
                            )
                        }
                    }
                } else if (selectedFilter == "OFFLINE_PDFS") {
                    if (downloadedPdfs.isEmpty()) {
                        item {
                            EmptyStateCard(
                                title = bi(medium, "No Offline PDFs Yet", "अभी कोई ऑफ़लाइन PDF नहीं"),
                                subtitle = bi(
                                    medium,
                                    "Open or download any Chapter, Sample Paper, or Revision Note as PDF to read offline here.",
                                    "ऑफ़लाइन पढ़ने के लिए किसी भी अध्याय, सैंपल पेपर या नोट्स का PDF खोलें।"
                                )
                            )
                        }
                    } else {
                        items(downloadedPdfs, key = { it.absolutePath }) { file ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenPdf(file) },
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Rounded.DownloadDone, contentDescription = null, tint = SuccessEmerald)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(file.name, style = MaterialTheme.typography.titleSmall)
                                        Text(
                                            text = "${file.length() / 1024} KB • ${bi(medium, "Available Offline", "ऑफ़लाइन उपलब्ध")}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    IconButton(onClick = { PdfGenerator.sharePdf(context, file, "Share PDF") }) {
                                        Icon(Icons.Rounded.Share, contentDescription = "Share PDF")
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val visibleNotes = notes.filter { selectedFilter == "ALL" || it.category == selectedFilter }
                    items(visibleNotes, key = { it.id }) { item ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = BrightBlue.copy(alpha = 0.12f),
                                        shape = RoundedCornerShape(50.dp)
                                    ) {
                                        Text(
                                            text = "${item.category.replace("_", " ")} • ${item.subjectId.uppercase()}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BrightBlue,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            viewModel.addBookmark(
                                                itemType = "NOTE",
                                                subjectId = item.subjectId,
                                                chapterId = item.chapterId,
                                                title = item.title.get(medium),
                                                content = item.content.get(medium)
                                            )
                                        }
                                    ) {
                                        Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Bookmark Note")
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(item.title.get(medium), style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(item.content.get(medium), style = MaterialTheme.typography.bodyMedium)
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(
                                        onClick = {
                                            val f = PdfGenerator.generateStudyPdf(
                                                context = context,
                                                fileNameSlug = "study_note_${item.id}",
                                                title = item.title.get(medium),
                                                subtitle = "${item.category} • ${item.subjectId.uppercase()}",
                                                sections = listOf(item.title.get(medium) to item.content.get(medium))
                                            )
                                            refreshTrigger++
                                            onOpenPdf(f)
                                        }
                                    ) {
                                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(bi(medium, "Save / View PDF", "PDF देखें"))
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            PdfGenerator.shareText(
                                                context,
                                                item.title.get(medium),
                                                item.content.get(medium),
                                                "Share Study Note"
                                            )
                                        }
                                    ) {
                                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(bi(medium, "Share", "शेयर"))
                                    }
                                }
                                if (item.externalPdfUrl.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    TextButton(
                                        onClick = {
                                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(item.externalPdfUrl))
                                            context.startActivity(intent)
                                        }
                                    ) {
                                        Icon(Icons.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(bi(medium, "Open External PDF Link", "बाहरी PDF खोलें"))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCreateDialog) {
        CreatePersonalNoteDialog(
            medium = medium,
            onDismiss = { showCreateDialog = false },
            onSave = { subjectId, title, body ->
                viewModel.savePersonalNote(subjectId, "", title, body, offlineDownloaded = true)
                showCreateDialog = false
                selectedFilter = "MY_NOTES"
            }
        )
    }
}

@Composable
private fun PersonalNoteCard(
    note: SavedNote,
    medium: StudyMedium,
    onOpenPdf: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit
) {
    Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(note.subjectId.uppercase(), style = MaterialTheme.typography.labelSmall, color = ElectricPurple)
                IconButton(onClick = onDelete) {
                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete Note", tint = ErrorRose)
                }
            }
            Text(note.title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(note.body, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onOpenPdf) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("PDF")
                }
                OutlinedButton(onClick = onShare) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(bi(medium, "Share", "शेयर"))
                }
            }
        }
    }
}

@Composable
private fun CreatePersonalNoteDialog(
    medium: StudyMedium,
    onDismiss: () -> Unit,
    onSave: (subjectId: String, title: String, body: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var subjectId by remember { mutableStateOf("math") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(bi(medium, "Write Study Note", "नया अध्ययन नोट लिखें")) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(SubjectId.entries) { sub ->
                        FilterChip(
                            selected = subjectId == sub.id,
                            onClick = { subjectId = sub.id },
                            label = { Text(if (medium == StudyMedium.HINDI) sub.titleHi else sub.titleEn) }
                        )
                    }
                }
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(bi(medium, "Note Title", "शीर्षक")) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("new_note_title")
                )
                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text(bi(medium, "Note Details / Formulas", "नोट का विवरण")) },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth().testTag("new_note_body")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(subjectId, title, body) },
                enabled = title.isNotBlank() && body.isNotBlank(),
                modifier = Modifier.testTag("save_new_note_btn")
            ) {
                Text(bi(medium, "Save", "सहेजें"))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(bi(medium, "Cancel", "रद्द करें"))
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressTrackerScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onPracticeSubject: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val subjects by viewModel.subjects.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    val attemptsState by viewModel.testAttemptsState.collectAsStateWithLifecycle()
    val logsState by viewModel.studyLogsState.collectAsStateWithLifecycle()

    val profile = (profileState as? UiState.Success)?.data ?: StudentProfile()
    val attempts = (attemptsState as? UiState.Success)?.data ?: emptyList()
    val studyLogs = (logsState as? UiState.Success)?.data ?: emptyList()

    val completedCount = profile.completedChapterIds.count { id -> chapters.any { it.id == id } }
    val pendingCount = max(0, chapters.size - completedCount)
    val avgScore = if (attempts.isNotEmpty()) attempts.map { it.scorePercent }.average().toInt() else 0

    val weakAreas = remember(attempts, chapters, profile.completedChapterIds) {
        val fromTests = attempts.flatMap { it.weakTopics }.distinct()
        val lowSubjects = subjects.filter { sub ->
            val subCh = chapters.filter { it.subjectId == sub.id }
            subCh.isNotEmpty() && subCh.none { profile.completedChapterIds.contains(it.id) }
        }.map { it.title.get(medium) }
        (fromTests + lowSubjects).distinct().take(6)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Student Progress Tracker", "विद्यार्थी प्रगति ट्रैकर")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("tracker_back_btn")) {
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    TrackerMetricCard(
                        modifier = Modifier.weight(1f),
                        value = "$completedCount",
                        label = bi(medium, "Completed", "पूर्ण अध्याय"),
                        color = SuccessEmerald
                    )
                    TrackerMetricCard(
                        modifier = Modifier.weight(1f),
                        value = "$pendingCount",
                        label = bi(medium, "Pending", "शेष अध्याय"),
                        color = WarningAmber
                    )
                    TrackerMetricCard(
                        modifier = Modifier.weight(1f),
                        value = "$avgScore%",
                        label = bi(medium, "Avg Score", "औसत स्कोर"),
                        color = BrightBlue
                    )
                }
            }

            item {
                Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(bi(medium, "Weekly Study Activity (Minutes)", "साप्ताहिक अध्ययन समय (मिनट)"), style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "${profile.totalStudyMinutes}m ${bi(medium, "total", "कुल")}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricPurple
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        WeeklyActivityBarChart(logs = studyLogs)
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(bi(medium, "Subject-Wise Performance", "विषय-वार प्रदर्शन"), style = MaterialTheme.typography.titleMedium)
                        subjects.forEach { subject ->
                            val subCh = chapters.filter { it.subjectId == subject.id }
                            val done = subCh.count { profile.completedChapterIds.contains(it.id) }
                            val subPct = if (subCh.isNotEmpty()) done.toFloat() / subCh.size.toFloat() else 0f
                            val subAttempts = attempts.filter { it.subjectId == subject.id }
                            val subTestAvg = if (subAttempts.isNotEmpty()) "${subAttempts.map { it.scorePercent }.average().toInt()}% quiz avg" else bi(medium, "No quiz yet", "अभी कोई टेस्ट नहीं")
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(subject.title.get(medium), style = MaterialTheme.typography.titleSmall)
                                    Text("$done/${subCh.size} • $subTestAvg", style = MaterialTheme.typography.bodySmall)
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                LinearProgressIndicator(
                                    progress = { subPct },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(50.dp)),
                                    color = subject.accentColor,
                                    trackColor = subject.accentColor.copy(alpha = 0.16f)
                                )
                            }
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = WarningAmber)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(bi(medium, "Areas Needing Improvement", "सुधार की आवश्यकता वाले विषय"), style = MaterialTheme.typography.titleMedium)
                        }
                        if (weakAreas.isEmpty()) {
                            Text(
                                text = bi(medium, "Great work! Take online tests to uncover targeted revision topics.", "बहुत बढ़िया! सटीक विश्लेषण के लिए ऑनलाइन टेस्ट दें।"),
                                style = MaterialTheme.typography.bodySmall
                            )
                        } else {
                            weakAreas.forEach { topic ->
                                Text("• $topic", style = MaterialTheme.typography.bodyMedium)
                            }
                            Button(
                                onClick = { onPracticeSubject("math") },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(bi(medium, "Practice Weak Topics Now", "कमजोर विषयों का अभ्यास करें"))
                            }
                        }
                    }
                }
            }

            item {
                Text(bi(medium, "Recent Test Scores", "हाल के टेस्ट परिणाम"), style = MaterialTheme.typography.titleMedium)
            }

            if (attempts.isEmpty()) {
                item {
                    EmptyStateCard(
                        title = bi(medium, "No Test Attempts Yet", "अभी कोई टेस्ट नहीं दिया गया"),
                        subtitle = bi(medium, "Complete an Online Test Series quiz to track your scores and percentage here.", "अपना स्कोर देखने के लिए ऑनलाइन टेस्ट सीरीज़ का कोई टेस्ट पूरा करें।")
                    )
                }
            } else {
                items(attempts.take(12), key = { it.id }) { attempt ->
                    AttemptHistoryCard(attempt = attempt, medium = medium)
                }
            }
        }
    }
}

@Composable
private fun TrackerMetricCard(
    modifier: Modifier,
    value: String,
    label: String,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.12f))
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.headlineSmall, color = color, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun WeeklyActivityBarChart(logs: List<StudyLog>) {
    val recent = remember(logs) { logs.take(7).reversed() }
    val bars = if (recent.isEmpty()) listOf(15L, 25L, 10L, 40L, 30L, 20L, 35L) else recent.map { it.minutesStudied }
    val maxVal = max(bars.maxOrNull() ?: 60L, 30L).toFloat()

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
    ) {
        val count = bars.size
        val slotWidth = size.width / count
        val barWidth = slotWidth * 0.48f
        bars.forEachIndexed { idx, value ->
            val ratio = (value.toFloat() / maxVal).coerceIn(0.08f, 1f)
            val barH = size.height * ratio
            val x = idx * slotWidth + (slotWidth - barWidth) / 2f
            val y = size.height - barH
            drawRoundRect(
                color = if (idx == bars.lastIndex) ElectricPurple else BrightBlue,
                topLeft = Offset(x, y),
                size = Size(barWidth, barH),
                cornerRadius = CornerRadius(12f, 12f)
            )
        }
    }
}

@Composable
private fun AttemptHistoryCard(attempt: TestAttempt, medium: StudyMedium) {
    Card(shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(attempt.testTitle, style = MaterialTheme.typography.titleSmall)
                Text(
                    text = "${attempt.correctCount}/${attempt.totalQuestions} ${bi(medium, "correct", "सही")} • ${attempt.timeSpentSeconds}s",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Surface(
                color = if (attempt.scorePercent >= 60) SuccessEmerald.copy(alpha = 0.14f) else ErrorRose.copy(alpha = 0.14f),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    text = "${attempt.scorePercent}%",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (attempt.scorePercent >= 60) SuccessEmerald else ErrorRose,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun EmptyStateCard(title: String, subtitle: String) {
    Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(6.dp))
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
