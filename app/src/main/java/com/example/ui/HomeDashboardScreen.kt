package com.example.ui

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.FolderOff
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.ChapterContent
import com.example.data.model.StudentProfile
import com.example.data.model.StudyMedium
import com.example.data.model.SubjectInfo
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.WarningAmber
import com.example.util.bi
import com.example.viewmodel.StudyViewModel
import com.example.viewmodel.UiState
import kotlin.math.max

@Composable
fun HomeDashboardScreen(
    viewModel: StudyViewModel,
    onOpenSubject: (String) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenSearch: (String) -> Unit,
    onOpenSamplePapers: () -> Unit,
    onOpenOnlineTests: () -> Unit,
    onOpenAiTeacher: () -> Unit,
    onOpenNotesHub: () -> Unit,
    onOpenMathsSpecial: () -> Unit,
    onOpenScienceSpecial: () -> Unit,
    onOpenSstSpecial: () -> Unit,
    onOpenProgressTracker: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAdminPanel: () -> Unit
) {
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val subjects by viewModel.subjects.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    val recentIds by viewModel.recentChapterIds.collectAsStateWithLifecycle()
    val isAdmin by viewModel.isAdminUser.collectAsStateWithLifecycle()

    val profile = (profileState as? UiState.Success)?.data ?: StudentProfile()
    var searchInput by remember { mutableStateOf("") }

    val totalChaptersCount = max(chapters.size, 1)
    val completedCount = profile.completedChapterIds.count { id -> chapters.any { it.id == id } }
    val overallProgress = (completedCount.toFloat() / totalChaptersCount.toFloat()).coerceIn(0f, 1f)

    val daysLeft = remember(profile.examDateMillis) {
        val diff = profile.examDateMillis - System.currentTimeMillis()
        max(0L, diff / (1000L * 60L * 60L * 24L))
    }

    val recentChapters = remember(recentIds, chapters) {
        recentIds.mapNotNull { id -> chapters.find { it.id == id } }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Header with Logo, Profile & Medium Selector
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_launcher_art_1796276621015),
                        contentDescription = "StudyXFun Logo",
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(14.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = bi(medium, "Namaste, ${profile.displayName.split(" ").firstOrNull() ?: "Scholar"}!", "नमस्ते, ${profile.displayName.split(" ").firstOrNull() ?: "विद्यार्थी"}!"),
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = bi(medium, "Class 9 • CBSE & NCERT 2026–27", "कक्षा 9 • सीबीएसई एवं एनसीईआरटी 2026–27"),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                IconButton(
                    onClick = onOpenBookmarks,
                    modifier = Modifier.testTag("home_bookmarks_btn")
                ) {
                    Icon(Icons.Rounded.Bookmark, contentDescription = "Bookmarks")
                }
                IconButton(
                    onClick = onOpenProfile,
                    modifier = Modifier.testTag("home_profile_btn")
                ) {
                    Icon(Icons.Rounded.Settings, contentDescription = "Profile & Settings")
                }
            }
        }

        // 2. Class & Medium Switch Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(50.dp)
                ) {
                    Text(
                        text = bi(medium, "Class 9", "कक्षा 9"),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
                FilterChip(
                    selected = medium == StudyMedium.ENGLISH,
                    onClick = { viewModel.switchMedium(StudyMedium.ENGLISH) },
                    label = { Text("English") },
                    modifier = Modifier.testTag("medium_english_chip"),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BrightBlue,
                        selectedLabelColor = CrispWhite
                    )
                )
                FilterChip(
                    selected = medium == StudyMedium.HINDI,
                    onClick = { viewModel.switchMedium(StudyMedium.HINDI) },
                    label = { Text("हिंदी माध्यम") },
                    modifier = Modifier.testTag("medium_hindi_chip"),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = ElectricPurple,
                        selectedLabelColor = CrispWhite
                    )
                )
            }
        }

        // 3. Global Search Bar
        item {
            OutlinedTextField(
                value = searchInput,
                onValueChange = { searchInput = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_search_input"),
                placeholder = {
                    Text(bi(medium, "Search chapters, NCERT Q&A, notes, papers...", "अध्याय, प्रश्न-उत्तर, नोट्स या पेपर खोजें..."))
                },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Search") },
                trailingIcon = {
                    if (searchInput.isNotBlank()) {
                        Surface(
                            color = BrightBlue,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .padding(end = 6.dp)
                                .clickable { onOpenSearch(searchInput) }
                                .testTag("home_search_go_btn")
                        ) {
                            Text(
                                text = bi(medium, "Go", "खोजें"),
                                color = CrispWhite,
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp)
            )
        }

        // 4. Hero Progress, Streak, Daily Goal & Exam Countdown Card
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(RoyalBlue, BrightBlue, ElectricPurple)))
                        .padding(18.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = bi(medium, "Overall Learning Progress", "कुल अध्ययन प्रगति"),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = CrispWhite
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = bi(
                                        medium,
                                        "$completedCount of $totalChaptersCount chapters mastered",
                                        "$totalChaptersCount में से $completedCount अध्याय पूर्ण"
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = CrispWhite.copy(alpha = 0.88f)
                                )
                            }
                            Box(contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(
                                    progress = { overallProgress },
                                    modifier = Modifier.size(62.dp),
                                    color = CrispWhite,
                                    trackColor = CrispWhite.copy(alpha = 0.24f),
                                    strokeWidth = 6.dp,
                                    strokeCap = StrokeCap.Round
                                )
                                Text(
                                    text = "${(overallProgress * 100).toInt()}%",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CrispWhite
                                )
                            }
                        }

                        // Stats Row: Streak, Daily Goal, Exam Countdown
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            DashboardStatPill(
                                modifier = Modifier.weight(1f),
                                icon = Icons.Rounded.LocalFireDepartment,
                                iconTint = Color(0xFFFBBF24),
                                title = "${profile.streakDays} ${bi(medium, "Days", "दिन")}",
                                subtitle = bi(medium, "Study Streak", "लगातार स्ट्रीक")
                            )
                            DashboardStatPill(
                                modifier = Modifier.weight(1f),
                                icon = Icons.Rounded.CalendarToday,
                                iconTint = Color(0xFF93C5FD),
                                title = "${daysLeft}d",
                                subtitle = bi(medium, "Exam Countdown", "परीक्षा शेष दिन")
                            )
                            DashboardStatPill(
                                modifier = Modifier.weight(1f),
                                icon = Icons.Rounded.Analytics,
                                iconTint = Color(0xFFA7F3D0),
                                title = "${profile.dailyGoalMinutes}m",
                                subtitle = bi(medium, "Daily Goal", "दैनिक लक्ष्य")
                            )
                        }

                        // Daily Goal Bar
                        val todayPercent = (profile.totalStudyMinutes.toFloat() / max(profile.dailyGoalMinutes, 1L).toFloat()).coerceIn(0f, 1f)
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = bi(medium, "Total Study Logged: ${profile.totalStudyMinutes} min", "कुल अध्ययन समय: ${profile.totalStudyMinutes} मिनट"),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CrispWhite.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = profile.examName,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CrispWhite.copy(alpha = 0.85f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { todayPercent },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(50.dp)),
                                color = Color(0xFF34D399),
                                trackColor = CrispWhite.copy(alpha = 0.25f)
                            )
                        }
                    }
                }
            }
        }

        // 5. Recently Studied Chapters
        if (recentChapters.isNotEmpty()) {
            item {
                Text(
                    text = bi(medium, "Recently Studied Chapters", "हाल ही में पढ़े गए अध्याय"),
                    style = MaterialTheme.typography.titleMedium
                )
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(recentChapters, key = { it.id }) { ch ->
                        RecentChapterCard(
                            chapter = ch,
                            medium = medium,
                            isDone = profile.completedChapterIds.contains(ch.id),
                            onClick = { onOpenChapter(ch.id) }
                        )
                    }
                }
            }
        }

        // 6. All Class 9 Subjects
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = bi(medium, "Class 9 Subjects (2026–27)", "कक्षा 9 के विषय (2026–27)"),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "${subjects.size} ${bi(medium, "Subjects", "विषय")}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        items(subjects.chunked(2)) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { subject ->
                    val subChapters = chapters.filter { it.subjectId == subject.id }
                    val subDone = subChapters.count { profile.completedChapterIds.contains(it.id) }
                    SubjectCard(
                        modifier = Modifier.weight(1f),
                        subject = subject,
                        medium = medium,
                        chapterCount = subChapters.size,
                        completedCount = subDone,
                        onClick = { onOpenSubject(subject.id) }
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        // 7. Special Zones & Exam Preparation Hubs
        item {
            Text(
                text = bi(medium, "Exam Prep, Special Zones & Tools", "परीक्षा तैयारी, विशेष अनुभाग एवं टूल्स"),
                style = MaterialTheme.typography.titleMedium
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_ai_teacher"),
                        title = bi(medium, "Online AI Teacher", "ऑनलाइन AI शिक्षक"),
                        subtitle = bi(medium, "Live 24×7 Cloud Tutor", "24×7 लाइव शंका समाधान"),
                        icon = Icons.Rounded.AutoAwesome,
                        color = ElectricPurple,
                        onClick = onOpenAiTeacher
                    )
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_online_tests"),
                        title = bi(medium, "Online Test Series", "ऑनलाइन टेस्ट सीरीज़"),
                        subtitle = bi(medium, "20/40/50 Qs + Timer", "20/40/50 प्रश्न + टाइमर"),
                        icon = Icons.Rounded.Quiz,
                        color = BrightBlue,
                        onClick = onOpenOnlineTests
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_sample_papers"),
                        title = bi(medium, "Sample Papers & PDFs", "सैंपल पेपर एवं PDF"),
                        subtitle = bi(medium, "9 Exam Categories", "9 परीक्षा श्रेणियाँ"),
                        icon = Icons.Rounded.Description,
                        color = Color(0xFF0D9488),
                        onClick = onOpenSamplePapers
                    )
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_notes_hub"),
                        title = bi(medium, "Notes & Formulas", "नोट्स एवं सूत्र"),
                        subtitle = bi(medium, "Revision & Offline PDF", "त्वरित रिवीजन शीट्स"),
                        icon = Icons.Rounded.MenuBook,
                        color = Color(0xFF4F46E5),
                        onClick = onOpenNotesHub
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_maths_special"),
                        title = bi(medium, "Maths Special", "गणित विशेष"),
                        subtitle = bi(medium, "Geometry & Formulas", "ज्यामिति व सूत्र"),
                        icon = Icons.Rounded.Calculate,
                        color = Color(0xFF2563EB),
                        onClick = onOpenMathsSpecial
                    )
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_science_special"),
                        title = bi(medium, "Science Special", "विज्ञान विशेष"),
                        subtitle = bi(medium, "Diagrams & Labs", "चित्र व प्रयोग"),
                        icon = Icons.Rounded.Science,
                        color = Color(0xFF9333EA),
                        onClick = onOpenScienceSpecial
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_sst_special"),
                        title = bi(medium, "SST Special & Maps", "सामाजिक विज्ञान व मानचित्र"),
                        subtitle = bi(medium, "Timeline & Map Lab", "तिथियाँ व मानचित्र अभ्यास"),
                        icon = Icons.Rounded.Public,
                        color = Color(0xFF0F766E),
                        onClick = onOpenSstSpecial
                    )
                    QuickToolCard(
                        modifier = Modifier.weight(1f).testTag("hub_progress_tracker"),
                        title = bi(medium, "Progress Tracker", "प्रगति ट्रैकर"),
                        subtitle = bi(medium, "Weekly Chart & Weak Areas", "साप्ताहिक ग्राफ व स्कोर"),
                        icon = Icons.Rounded.Analytics,
                        color = SuccessEmerald,
                        onClick = onOpenProgressTracker
                    )
                }
                QuickToolCard(
                    modifier = Modifier.fillMaxWidth().testTag("hub_admin_panel"),
                    title = if (isAdmin) bi(medium, "Admin Panel (Owner Access Active)", "एडमिन पैनल (सक्रिय)") else bi(medium, "Admin Content Dashboard", "एडमिन डैशबोर्ड"),
                    subtitle = bi(medium, "Manage Subjects, Chapters, PDFs, Sample Papers & MCQ Tests", "विषय, अध्याय, PDF, सैंपल पेपर और टेस्ट जोड़ें व संपादित करें"),
                    icon = Icons.Rounded.AdminPanelSettings,
                    color = WarningAmber,
                    onClick = onOpenAdminPanel
                )
            }
        }
    }
}

@Composable
private fun DashboardStatPill(
    modifier: Modifier,
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String
) {
    Surface(
        modifier = modifier,
        color = CrispWhite.copy(alpha = 0.14f),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = title, style = MaterialTheme.typography.titleSmall, color = CrispWhite)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = CrispWhite.copy(alpha = 0.8f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun RecentChapterCard(
    chapter: ChapterContent,
    medium: StudyMedium,
    isDone: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(210.dp)
            .clickable(onClick = onClick)
            .testTag("recent_chapter_${chapter.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ch ${chapter.chapterNumber}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                if (isDone) {
                    Surface(
                        color = SuccessEmerald.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text(
                            text = bi(medium, "Done", "पूर्ण"),
                            style = MaterialTheme.typography.labelSmall,
                            color = SuccessEmerald,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = chapter.title.get(medium),
                style = MaterialTheme.typography.titleSmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = chapter.subStream.ifBlank { chapter.subjectId.uppercase() },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SubjectCard(
    modifier: Modifier,
    subject: SubjectInfo,
    medium: StudyMedium,
    chapterCount: Int,
    completedCount: Int,
    onClick: () -> Unit
) {
    val icon = when (subject.id) {
        "math" -> Icons.Rounded.Calculate
        "science" -> Icons.Rounded.Science
        "sst" -> Icons.Rounded.Public
        "english" -> Icons.Rounded.MenuBook
        "hindi" -> Icons.Rounded.HistoryEdu
        "sanskrit" -> Icons.Rounded.Translate
        "it" -> Icons.Rounded.Code
        else -> Icons.Rounded.MenuBook
    }
    Card(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag("subject_card_${subject.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(subject.accentColor.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = subject.accentColor)
                }
                if (subject.isOptional) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text(
                            text = bi(medium, "Optional", "वैकल्पिक"),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = subject.title.get(medium),
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subject.subtitle.get(medium),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))
            val pct = if (chapterCount > 0) completedCount.toFloat() / chapterCount.toFloat() else 0f
            LinearProgressIndicator(
                progress = { pct },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(50.dp)),
                color = subject.accentColor,
                trackColor = subject.accentColor.copy(alpha = 0.15f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$completedCount/$chapterCount ${bi(medium, "chapters", "अध्याय")}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun QuickToolCard(
    modifier: Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(color.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
