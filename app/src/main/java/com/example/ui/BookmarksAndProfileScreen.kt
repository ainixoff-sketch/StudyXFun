package com.example.ui

import android.Manifest
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.BookmarkRemove
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.auth.AuthManager
import com.example.data.model.StudentProfile
import com.example.data.model.StudyMedium
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.ErrorRose
import com.example.util.ReminderHelper
import com.example.util.bi
import com.example.viewmodel.StudyViewModel
import com.example.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllSubjectsScreen(
    viewModel: StudyViewModel,
    onOpenSubject: (String) -> Unit,
    onOpenMathsSpecial: () -> Unit,
    onOpenScienceSpecial: () -> Unit,
    onOpenSstSpecial: () -> Unit
) {
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val subjects by viewModel.subjects.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val profile = (profileState as? UiState.Success)?.data ?: StudentProfile()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = bi(medium, "CBSE Class 9 Subjects (2026–27)", "सीबीएसई कक्षा 9 विषय (2026–27)"),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = bi(medium, "Select any subject to browse NCERT chapters, Q&A, and exercises.", "एनसीईआरटी अध्याय, प्रश्न-उत्तर और अभ्यास देखने के लिए विषय चुनें।"),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(subjects, key = { it.id }) { subject ->
            val subChapters = chapters.filter { it.subjectId == subject.id }
            val done = subChapters.count { profile.completedChapterIds.contains(it.id) }
            val pct = if (subChapters.isNotEmpty()) done.toFloat() / subChapters.size.toFloat() else 0f

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenSubject(subject.id) }
                    .testTag("subjects_list_card_${subject.id}"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(subject.accentColor.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = subject.accentColor)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(subject.title.get(medium), style = MaterialTheme.typography.titleMedium)
                                Text(subject.subtitle.get(medium), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        if (subject.isOptional) {
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(50.dp)) {
                                Text(
                                    text = bi(medium, "Optional", "वैकल्पिक"),
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(subject.syllabusSummary.get(medium), style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { pct },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50.dp)),
                        color = subject.accentColor,
                        trackColor = subject.accentColor.copy(alpha = 0.16f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "$done / ${subChapters.size} ${bi(medium, "chapters completed", "अध्याय पूर्ण")}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            Text(bi(medium, "Subject Special Zones", "विषय विशेष अनुभाग"), style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = onOpenMathsSpecial, modifier = Modifier.weight(1f)) {
                    Text(bi(medium, "Maths Lab", "गणित"))
                }
                OutlinedButton(onClick = onOpenScienceSpecial, modifier = Modifier.weight(1f)) {
                    Text(bi(medium, "Science Lab", "विज्ञान"))
                }
                OutlinedButton(onClick = onOpenSstSpecial, modifier = Modifier.weight(1f)) {
                    Text(bi(medium, "SST Maps", "सामाजिक"))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchAndBookmarksScreen(
    viewModel: StudyViewModel,
    initialQuery: String,
    startOnBookmarks: Boolean,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenPapers: () -> Unit,
    onOpenNotes: () -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val bookmarksState by viewModel.bookmarksState.collectAsStateWithLifecycle()
    val bookmarks = (bookmarksState as? UiState.Success)?.data ?: emptyList()

    var query by remember { mutableStateOf(initialQuery) }
    var tab by remember { mutableIntStateOf(if (startOnBookmarks) 1 else 0) }
    val results = remember(query) { viewModel.searchAll(query) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (tab == 0) bi(medium, "Global Search", "खोजें")
                        else bi(medium, "Saved Bookmarks", "बुकमार्क")
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("search_back_btn")) {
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
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = tab == 0,
                    onClick = { tab = 0 },
                    label = { Text(bi(medium, "Search All", "सभी खोजें")) },
                    modifier = Modifier.testTag("tab_search_all")
                )
                FilterChip(
                    selected = tab == 1,
                    onClick = { tab = 1 },
                    label = { Text("${bi(medium, "Bookmarks", "बुकमार्क")} (${bookmarks.size})") },
                    modifier = Modifier.testTag("tab_bookmarks_list")
                )
            }

            if (tab == 0) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("global_search_field"),
                    placeholder = { Text(bi(medium, "Search chapters, questions, notes, papers...", "अध्याय, प्रश्न, नोट्स खोजें...")) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (query.isBlank()) {
                        item {
                            EmptyStateCard(
                                title = bi(medium, "Type to Search Curriculum", "खोजने के लिए टाइप करें"),
                                subtitle = bi(medium, "Try keywords like 'Euclid', 'Cell', 'French Revolution', 'Polynomial', or 'Tense'.", "'कोशिका', 'बहुपद', 'फ्रांसीसी क्रांति' जैसे शब्द खोजें।")
                            )
                        }
                    } else if (
                        results.chapters.isEmpty() &&
                        results.qaMatches.isEmpty() &&
                        results.notes.isEmpty() &&
                        results.papers.isEmpty()
                    ) {
                        item {
                            EmptyStateCard(
                                title = bi(medium, "No Matching Results", "कोई परिणाम नहीं मिला"),
                                subtitle = bi(medium, "No chapters, Q&A, notes, or papers matched \"$query\".", "\"$query\" के लिए कोई सामग्री नहीं मिली।")
                            )
                        }
                    } else {
                        if (results.chapters.isNotEmpty()) {
                            item { Text(bi(medium, "Chapters (${results.chapters.size})", "अध्याय"), style = MaterialTheme.typography.titleSmall, color = BrightBlue) }
                            items(results.chapters, key = { it.id }) { ch ->
                                Card(
                                    modifier = Modifier.fillMaxWidth().clickable { onOpenChapter(ch.id) },
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text("${ch.subjectId.uppercase()} • Ch ${ch.chapterNumber}", style = MaterialTheme.typography.labelSmall)
                                        Text(ch.title.get(medium), style = MaterialTheme.typography.titleSmall)
                                    }
                                }
                            }
                        }
                        if (results.qaMatches.isNotEmpty()) {
                            item { Text(bi(medium, "Questions & Answers (${results.qaMatches.size})", "प्रश्न-उत्तर"), style = MaterialTheme.typography.titleSmall, color = ElectricPurple) }
                            items(results.qaMatches.take(15)) { (ch, qa) ->
                                Card(
                                    modifier = Modifier.fillMaxWidth().clickable { onOpenChapter(ch.id) },
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(ch.title.get(medium), style = MaterialTheme.typography.labelSmall)
                                        Text(qa.question.get(medium), style = MaterialTheme.typography.titleSmall)
                                    }
                                }
                            }
                        }
                        if (results.notes.isNotEmpty()) {
                            item { Text(bi(medium, "Notes (${results.notes.size})", "नोट्स"), style = MaterialTheme.typography.titleSmall) }
                            items(results.notes, key = { it.id }) { note ->
                                Card(
                                    modifier = Modifier.fillMaxWidth().clickable { onOpenNotes() },
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(note.title.get(medium), style = MaterialTheme.typography.titleSmall)
                                        Text(note.category, style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                        if (results.papers.isNotEmpty()) {
                            item { Text(bi(medium, "Sample Papers (${results.papers.size})", "सैंपल पेपर"), style = MaterialTheme.typography.titleSmall) }
                            items(results.papers, key = { it.id }) { paper ->
                                Card(
                                    modifier = Modifier.fillMaxWidth().clickable { onOpenPapers() },
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(paper.title.get(medium), style = MaterialTheme.typography.titleSmall)
                                        Text("${paper.maxMarks} Marks • ${paper.difficulty.labelEn}", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (bookmarks.isEmpty()) {
                        item {
                            EmptyStateCard(
                                title = bi(medium, "No Bookmarks Yet", "कोई बुकमार्क नहीं"),
                                subtitle = bi(medium, "Tap the bookmark icon on any chapter, Q&A, note, or AI explanation to save it here.", "किसी भी अध्याय, प्रश्न-उत्तर या नोट पर बुकमार्क आइकन दबाएँ।")
                            )
                        }
                    } else {
                        items(bookmarks, key = { it.id }) { bm ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        if (bm.chapterId.isNotBlank()) onOpenChapter(bm.chapterId)
                                    },
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${bm.itemType} • ${bm.subjectId.uppercase()}", style = MaterialTheme.typography.labelSmall, color = ElectricPurple)
                                        Text(bm.title, style = MaterialTheme.typography.titleSmall)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(bm.content, style = MaterialTheme.typography.bodySmall, maxLines = 4)
                                    }
                                    IconButton(onClick = { viewModel.removeBookmark(bm.id) }) {
                                        Icon(Icons.Rounded.BookmarkRemove, contentDescription = "Remove Bookmark", tint = ErrorRose)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSettingsScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenAdminPanel: () -> Unit,
    onSignedOut: () -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }

    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val isDark by viewModel.isDarkMode.collectAsStateWithLifecycle()
    val isAdmin by viewModel.isAdminUser.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val profile = (profileState as? UiState.Success)?.data ?: StudentProfile()

    var displayName by remember(profile.displayName) { mutableStateOf(profile.displayName) }
    var dailyGoal by remember(profile.dailyGoalMinutes) { mutableStateOf(profile.dailyGoalMinutes.toString()) }
    var examName by remember(profile.examName) { mutableStateOf(profile.examName) }
    var examDays by remember(profile.examDateMillis) {
        val days = ((profile.examDateMillis - System.currentTimeMillis()) / (1000L * 60L * 60L * 24L)).coerceAtLeast(1L)
        mutableStateOf(days.toString())
    }
    var reminderHour by remember(profile.reminderHour) { mutableIntStateOf(profile.reminderHour.toInt()) }
    var reminderMinute by remember(profile.reminderMinute) { mutableIntStateOf(profile.reminderMinute.toInt()) }

    val notificationLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.updateReminder(true, reminderHour, reminderMinute)
            ReminderHelper.showReminderConfirmationNotification(
                context, reminderHour, reminderMinute, medium == StudyMedium.HINDI
            )
            viewModel.showMessage(bi(medium, "Daily study reminder enabled!", "दैनिक अध्ययन अनुस्मारक चालू!"))
        } else {
            viewModel.updateReminder(false, reminderHour, reminderMinute)
            viewModel.showMessage(bi(medium, "Notification permission denied. Enable it in Settings for reminders.", "सूचना अनुमति अस्वीकृत।"))
        }
    }

    LaunchedEffect(Unit) {
        ReminderHelper.ensureChannel(context)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Student Profile & Settings", "प्रोफ़ाइल और सेटिंग्स")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("profile_back_btn")) {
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
                Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(bi(medium, "Student Details & Exam Countdown", "छात्र विवरण एवं परीक्षा लक्ष्य"), style = MaterialTheme.typography.titleMedium)
                        OutlinedTextField(
                            value = displayName,
                            onValueChange = { displayName = it },
                            label = { Text(bi(medium, "Student Name", "विद्यार्थी का नाम")) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("profile_name_input")
                        )
                        OutlinedTextField(
                            value = dailyGoal,
                            onValueChange = { dailyGoal = it.filter(Char::isDigit) },
                            label = { Text(bi(medium, "Daily Study Goal (Minutes)", "दैनिक लक्ष्य (मिनट)")) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("profile_goal_input")
                        )
                        OutlinedTextField(
                            value = examName,
                            onValueChange = { examName = it },
                            label = { Text(bi(medium, "Target Exam Name", "लक्ष्य परीक्षा का नाम")) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = examDays,
                            onValueChange = { examDays = it.filter(Char::isDigit) },
                            label = { Text(bi(medium, "Days Until Exam", "परीक्षा में शेष दिन")) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = {
                                val goalInt = dailyGoal.toIntOrNull() ?: 45
                                val daysLong = (examDays.toLongOrNull() ?: 60L).coerceIn(1L, 730L)
                                val targetMillis = System.currentTimeMillis() + daysLong * 24L * 60L * 60L * 1000L
                                viewModel.updateProfileSettings(displayName, goalInt, examName, targetMillis)
                            },
                            modifier = Modifier.fillMaxWidth().testTag("save_profile_btn")
                        ) {
                            Text(bi(medium, "Save Profile Changes", "प्रोफ़ाइल सहेजें"))
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(bi(medium, "Language & Theme", "भाषा एवं थीम"), style = MaterialTheme.typography.titleMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = medium == StudyMedium.ENGLISH,
                                onClick = { viewModel.switchMedium(StudyMedium.ENGLISH) },
                                label = { Text("English Medium") }
                            )
                            FilterChip(
                                selected = medium == StudyMedium.HINDI,
                                onClick = { viewModel.switchMedium(StudyMedium.HINDI) },
                                label = { Text("हिंदी माध्यम") }
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.DarkMode, contentDescription = null)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(bi(medium, "Dark Mode", "डार्क मोड"), style = MaterialTheme.typography.bodyLarge)
                            }
                            Switch(
                                checked = isDark,
                                onCheckedChange = { viewModel.toggleDarkMode(it) },
                                modifier = Modifier.testTag("dark_mode_switch")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Icon(Icons.Rounded.NotificationsActive, contentDescription = null)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(bi(medium, "Daily Study Reminder", "दैनिक अध्ययन रिमाइंडर"), style = MaterialTheme.typography.bodyLarge)
                                    Text(
                                        text = String.format("%02d:%02d", reminderHour, reminderMinute),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = profile.reminderEnabled,
                                onCheckedChange = { enable ->
                                    if (enable) {
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !ReminderHelper.hasNotificationPermission(context)) {
                                            notificationLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                        } else {
                                            viewModel.updateReminder(true, reminderHour, reminderMinute)
                                            ReminderHelper.showReminderConfirmationNotification(
                                                context, reminderHour, reminderMinute, medium == StudyMedium.HINDI
                                            )
                                            viewModel.showMessage(bi(medium, "Daily study reminder scheduled!", "दैनिक रिमाइंडर सेट हो गया!"))
                                        }
                                    } else {
                                        viewModel.updateReminder(false, reminderHour, reminderMinute)
                                    }
                                },
                                modifier = Modifier.testTag("reminder_switch")
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(7 to 0, 17 to 30, 19 to 0, 21 to 0).forEach { (h, m) ->
                                FilterChip(
                                    selected = reminderHour == h && reminderMinute == m,
                                    onClick = {
                                        reminderHour = h
                                        reminderMinute = m
                                        if (profile.reminderEnabled) {
                                            viewModel.updateReminder(true, h, m)
                                        }
                                    },
                                    label = { Text(String.format("%02d:%02d", h, m)) }
                                )
                            }
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = onOpenAdminPanel,
                    modifier = Modifier.fillMaxWidth().testTag("open_admin_from_profile")
                ) {
                    Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        if (isAdmin) bi(medium, "Open Admin Panel (Owner)", "एडमिन पैनल खोलें")
                        else bi(medium, "Admin Content Dashboard", "एडमिन डैशबोर्ड")
                    )
                }
            }

            item {
                Button(
                    onClick = {
                        AuthManager.signOut(credentialManager, scope, onSignOutComplete = onSignedOut)
                    },
                    modifier = Modifier.fillMaxWidth().testTag("sign_out_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRose)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(bi(medium, "Sign Out", "साइन आउट करें"))
                }
            }
        }
    }
}
