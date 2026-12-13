package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.TestAndPapersBank
import com.example.data.model.BilingualText
import com.example.data.model.QuestionFormat
import com.example.data.model.StudyMedium
import com.example.data.model.SubjectId
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.SuccessEmerald
import com.example.util.PdfGenerator
import com.example.util.bi
import com.example.viewmodel.OnlineTestViewModel
import com.example.viewmodel.StudyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnlineTestScreen(
    studyViewModel: StudyViewModel,
    testViewModel: OnlineTestViewModel,
    preselectedSubjectId: String?,
    onBack: () -> Unit
) {
    BackHandler {
        if (testViewModel.activeTest.value != null) testViewModel.exitTest() else onBack()
    }
    val medium by studyViewModel.medium.collectAsStateWithLifecycle()
    val tests by studyViewModel.onlineTests.collectAsStateWithLifecycle()
    val activeTest by testViewModel.activeTest.collectAsStateWithLifecycle()
    val resultSummary by testViewModel.resultSummary.collectAsStateWithLifecycle()

    if (resultSummary != null) {
        TestResultScreen(
            summary = resultSummary!!,
            medium = medium,
            onDone = { testViewModel.exitTest() }
        )
        return
    }

    if (activeTest != null) {
        ActiveTestRunnerScreen(
            testViewModel = testViewModel,
            medium = medium,
            onExit = { testViewModel.exitTest() }
        )
        return
    }

    var selectedSubjectFilter by remember(preselectedSubjectId) { mutableStateOf(preselectedSubjectId) }
    var customCount by remember { mutableIntStateOf(20) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Online Test Series", "ऑनलाइन टेस्ट सीरीज़")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("tests_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(bi(medium, "Custom Practice Test Builder", "कस्टम टेस्ट बनाएँ"), style = MaterialTheme.typography.titleMedium)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedSubjectFilter == null,
                                    onClick = { selectedSubjectFilter = null },
                                    label = { Text(bi(medium, "Full Syllabus", "पूर्ण पाठ्यक्रम")) }
                                )
                            }
                            items(SubjectId.entries) { sub ->
                                FilterChip(
                                    selected = selectedSubjectFilter == sub.id,
                                    onClick = { selectedSubjectFilter = sub.id },
                                    label = { Text(if (medium == StudyMedium.HINDI) sub.titleHi else sub.titleEn) }
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(20, 40, 50).forEach { count ->
                                FilterChip(
                                    selected = customCount == count,
                                    onClick = { customCount = count },
                                    label = { Text("$count ${bi(medium, "Qs", "प्रश्न")}") },
                                    modifier = Modifier.testTag("test_count_$count")
                                )
                            }
                        }
                        Button(
                            onClick = {
                                val pack = TestAndPapersBank.buildDynamicTestPack(
                                    id = "dyn_${selectedSubjectFilter ?: "all"}_$customCount",
                                    title = BilingualText(
                                        "${selectedSubjectFilter?.uppercase() ?: "Full Syllabus"} ($customCount Qs)",
                                        "${selectedSubjectFilter?.uppercase() ?: "पूर्ण पाठ्यक्रम"} ($customCount प्रश्न)"
                                    ),
                                    subjectId = selectedSubjectFilter,
                                    chapterId = null,
                                    questionCount = customCount,
                                    durationMinutes = customCount + 5
                                )
                                testViewModel.startTest(pack)
                            },
                            modifier = Modifier.fillMaxWidth().testTag("start_custom_test_btn")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(bi(medium, "Start $customCount-Question Timed Test", "$customCount प्रश्नों की परीक्षा शुरू करें"))
                        }
                    }
                }
            }

            item {
                Text(bi(medium, "Recommended & Admin Tests", "प्रमुख मॉक टेस्ट"), style = MaterialTheme.typography.titleMedium)
            }

            val visibleTests = tests.filter { selectedSubjectFilter == null || it.subjectId == selectedSubjectFilter || it.isFullSyllabus }
            items(visibleTests, key = { it.id }) { pack ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().testTag("test_pack_${pack.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(pack.title.get(medium), style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = "${pack.questions.size} ${bi(medium, "Questions", "प्रश्न")} • ${pack.durationMinutes} ${bi(medium, "Mins", "मिनट")}",
                                style = MaterialTheme.typography.bodySmall,
                                color = ElectricPurple
                            )
                        }
                        Button(
                            onClick = { testViewModel.startTest(pack) },
                            modifier = Modifier.testTag("launch_test_${pack.id}")
                        ) {
                            Text(bi(medium, "Start", "शुरू करें"))
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ActiveTestRunnerScreen(
    testViewModel: OnlineTestViewModel,
    medium: StudyMedium,
    onExit: () -> Unit
) {
    val pack by testViewModel.activeTest.collectAsStateWithLifecycle()
    val currentIndex by testViewModel.currentIndex.collectAsStateWithLifecycle()
    val selectedOptions by testViewModel.selectedOptions.collectAsStateWithLifecycle()
    val textAnswers by testViewModel.textAnswers.collectAsStateWithLifecycle()
    val remainingSec by testViewModel.remainingSeconds.collectAsStateWithLifecycle()

    val active = pack ?: return
    val question = active.questions.getOrNull(currentIndex) ?: return

    val mins = remainingSec / 60
    val secs = remainingSec % 60
    val timerLabel = String.format("%02d:%02d", mins, secs)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Q ${currentIndex + 1}/${active.questions.size}") },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.Rounded.Close, contentDescription = "Exit Test")
                    }
                },
                actions = {
                    Surface(
                        color = if (remainingSec < 60) ErrorRose.copy(alpha = 0.15f) else BrightBlue.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(16.dp), tint = BrightBlue)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(timerLabel, style = MaterialTheme.typography.labelLarge, color = BrightBlue)
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / active.questions.size.toFloat() },
                modifier = Modifier.fillMaxWidth().height(6.dp)
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                itemsIndexed(active.questions) { idx, q ->
                    val answered = selectedOptions.containsKey(q.id) || !textAnswers[q.id].isNullOrBlank()
                    FilterChip(
                        selected = idx == currentIndex,
                        onClick = { testViewModel.goToQuestion(idx) },
                        label = { Text("${idx + 1}${if (answered) "✓" else ""}") }
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().weight(1f),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Surface(color = ElectricPurple.copy(alpha = 0.12f), shape = RoundedCornerShape(50.dp)) {
                            Text(
                                text = if (medium == StudyMedium.HINDI) question.format.labelHi else question.format.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricPurple,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(question.prompt.get(medium), style = MaterialTheme.typography.titleMedium)
                    }

                    if (question.matchPairs.isNotEmpty()) {
                        item {
                            Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(12.dp)) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    question.matchPairs.forEachIndexed { idx, (left, right) ->
                                        Text("${idx + 1}. $left   ↔   $right", style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }

                    when (question.format) {
                        QuestionFormat.MCQ, QuestionFormat.TRUE_FALSE, QuestionFormat.MATCH_FOLLOWING -> {
                            itemsIndexed(question.options) { optIdx, optText ->
                                val isSelected = selectedOptions[question.id] == optIdx
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { testViewModel.selectOption(question.id, optIdx) }
                                        .testTag("option_${question.id}_$optIdx"),
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) BrightBlue else MaterialTheme.colorScheme.outline
                                    ),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (isSelected) BrightBlue.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface
                                    )
                                ) {
                                    Text(
                                        text = "${('A' + optIdx)}. ${optText.get(medium)}",
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                        }
                        QuestionFormat.FILL_BLANK, QuestionFormat.ONE_WORD, QuestionFormat.SHORT_ANSWER -> {
                            item {
                                val currentText = textAnswers[question.id].orEmpty()
                                OutlinedTextField(
                                    value = currentText,
                                    onValueChange = { testViewModel.setTextAnswer(question.id, it) },
                                    label = { Text(bi(medium, "Type your answer here", "यहाँ उत्तर लिखें")) },
                                    modifier = Modifier.fillMaxWidth().testTag("text_answer_${question.id}"),
                                    minLines = if (question.format == QuestionFormat.SHORT_ANSWER) 3 else 1
                                )
                            }
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = { testViewModel.goToQuestion(currentIndex - 1) },
                    enabled = currentIndex > 0,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(bi(medium, "Previous", "पिछला"))
                }
                if (currentIndex < active.questions.lastIndex) {
                    Button(
                        onClick = { testViewModel.goToQuestion(currentIndex + 1) },
                        modifier = Modifier.weight(1f).testTag("next_question_btn")
                    ) {
                        Text(bi(medium, "Next", "अगला"))
                    }
                } else {
                    Button(
                        onClick = { testViewModel.submitTest() },
                        modifier = Modifier.weight(1f).testTag("submit_test_btn")
                    ) {
                        Text(bi(medium, "Submit Test", "सबमिट करें"))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TestResultScreen(
    summary: com.example.viewmodel.TestResultSummary,
    medium: StudyMedium,
    onDone: () -> Unit
) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Test Result & Analysis", "परीक्षा परिणाम एवं विश्लेषण")) },
                actions = {
                    IconButton(
                        onClick = {
                            val shareMsg = "StudyXFun Test Result\n${summary.testPack.title.get(medium)}\nScore: ${summary.correctCount}/${summary.totalQuestions} (${summary.percentage}%)"
                            PdfGenerator.shareText(context, "StudyXFun Test Score", shareMsg, "Share Result")
                        },
                        modifier = Modifier.testTag("share_test_result_btn")
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = "Share Result")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(
                                progress = { summary.percentage / 100f },
                                modifier = Modifier.size(76.dp),
                                color = if (summary.percentage >= 60) SuccessEmerald else ErrorRose,
                                strokeWidth = 7.dp,
                                strokeCap = StrokeCap.Round
                            )
                            Text("${summary.percentage}%", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(summary.testPack.title.get(medium), style = MaterialTheme.typography.titleSmall)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${bi(medium, "Correct", "सही")}: ${summary.correctCount}  •  ${bi(medium, "Wrong", "गलत")}: ${summary.wrongCount}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "${bi(medium, "Time", "समय")}: ${summary.timeSpentSeconds}s",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            if (summary.weakTopics.isNotEmpty()) {
                item {
                    Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(bi(medium, "Topics to Revise", "दोहराने योग्य विषय"), style = MaterialTheme.typography.titleSmall, color = ErrorRose)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(summary.weakTopics.joinToString(" • "), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            itemsIndexed(summary.evaluations) { idx, eval ->
                Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (eval.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                contentDescription = null,
                                tint = if (eval.isCorrect) SuccessEmerald else ErrorRose
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Q${idx + 1}: ${eval.question.prompt.get(medium)}", style = MaterialTheme.typography.titleSmall)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        val correctText = if (eval.question.options.isNotEmpty()) {
                            eval.question.options.getOrNull(eval.question.correctOptionIndex)?.get(medium).orEmpty()
                        } else {
                            eval.question.acceptedKeywords.firstOrNull().orEmpty()
                        }
                        Text("${bi(medium, "Correct Answer", "सही उत्तर")}: $correctText", style = MaterialTheme.typography.bodySmall, color = SuccessEmerald)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("${bi(medium, "Explanation", "व्याख्या")}: ${eval.question.explanation.get(medium)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            item {
                Button(onClick = onDone, modifier = Modifier.fillMaxWidth().testTag("result_done_btn")) {
                    Text(bi(medium, "Back to Test Series", "टेस्ट सीरीज़ पर लौटें"))
                }
            }
        }
    }
}
