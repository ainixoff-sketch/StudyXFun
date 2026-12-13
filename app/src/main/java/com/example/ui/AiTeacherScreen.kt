package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.NoteAdd
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.WarningAmber
import com.example.util.bi
import com.example.viewmodel.AiTeacherUiState
import com.example.viewmodel.AiTeacherViewModel
import com.example.viewmodel.StudyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiTeacherScreen(
    studyViewModel: StudyViewModel,
    aiViewModel: AiTeacherViewModel,
    initialPrompt: String?,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by studyViewModel.medium.collectAsStateWithLifecycle()
    val messages by aiViewModel.messages.collectAsStateWithLifecycle()
    val uiState by aiViewModel.uiState.collectAsStateWithLifecycle()
    val isOnline by aiViewModel.isOnline.collectAsStateWithLifecycle()
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(Unit) {
        aiViewModel.refreshOnlineStatus()
    }

    LaunchedEffect(initialPrompt) {
        aiViewModel.handleInitialPrompt(initialPrompt, medium)
    }

    LaunchedEffect(messages.size, uiState) {
        if (messages.isNotEmpty() || uiState !is AiTeacherUiState.Idle) {
            val lastIdx = (messages.size + if (uiState is AiTeacherUiState.Idle) 0 else 1) - 1
            if (lastIdx >= 0) {
                listState.animateScrollToItem(lastIdx)
            }
        }
    }

    val quickPrompts = listOf(
        bi(medium, "Explain Euclid's Axioms simply", "यूक्लिड के अभिगृहीत सरल भाषा में समझाएँ"),
        bi(medium, "Solve step-by-step: Factorise 2x² + 7x + 3", "चरणबद्ध हल करें: 2x² + 7x + 3 के गुणनखंड"),
        bi(medium, "Explain Newton's 3 Laws with examples", "न्यूटन के गति के तीन नियम उदाहरण सहित समझाएँ"),
        bi(medium, "Summarize French Revolution in 5 points", "फ्रांसीसी क्रांति का 5 बिंदुओं में सारांश दें"),
        bi(medium, "Generate 5 practice MCQs on Cell Biology", "कोशिका विज्ञान पर 5 अभ्यास MCQ बनाएँ"),
        bi(medium, "Quick revision sheet for Heron's Formula", "हीरोन के सूत्र की त्वरित रिवीजन शीट बनाएँ")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(bi(medium, "Online AI Study Teacher", "ऑनलाइन AI अध्ययन शिक्षक"))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(if (isOnline) SuccessEmerald else WarningAmber)
                            )
                            Text(
                                text = if (isOnline) {
                                    bi(medium, "Live Online • Gemini Cloud", "लाइव ऑनलाइन • Gemini क्लाउड")
                                } else {
                                    bi(medium, "Offline • Connect Internet for AI", "ऑफ़लाइन • AI के लिए इंटरनेट जोड़ें")
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isOnline) SuccessEmerald else WarningAmber,
                                modifier = Modifier.testTag("ai_online_status_badge")
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("ai_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { aiViewModel.clearChat() }, modifier = Modifier.testTag("ai_clear_btn")) {
                        Icon(Icons.Rounded.DeleteSweep, contentDescription = "Clear Chat")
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
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(quickPrompts) { prompt ->
                    AssistChip(
                        onClick = { aiViewModel.sendQuestion(prompt, medium) },
                        label = { Text(prompt, style = MaterialTheme.typography.labelMedium) }
                    )
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (messages.isEmpty() && uiState is AiTeacherUiState.Idle) {
                    item {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_ai_teacher_1796276621477),
                                    contentDescription = "Online AI Study Teacher Avatar",
                                    modifier = Modifier.size(96.dp).clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = bi(medium, "24×7 Online AI Tutor Ready!", "24×7 ऑनलाइन AI शिक्षक तैयार है!"),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = bi(
                                        medium,
                                        "Connected to live Gemini cloud AI for multi-turn follow-ups, step-by-step Maths, Science concepts, SST timelines, practice MCQs, and Hindi/English revision.",
                                        "लाइव ऑनलाइन AI के साथ गणित के चरणबद्ध हल, विज्ञान की अवधारणाएँ, सामाजिक विज्ञान और परीक्षा रिवीजन हिंदी या अंग्रेजी में पाएँ।"
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                items(messages, key = { it.id }) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (msg.isUser) BrightBlue else MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth(0.9f)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = msg.text,
                                    color = if (msg.isUser) CrispWhite else MaterialTheme.colorScheme.onSurface,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                if (!msg.isUser) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        IconButton(
                                            onClick = {
                                                studyViewModel.savePersonalNote(
                                                    subjectId = "ai_teacher",
                                                    chapterId = "",
                                                    title = bi(medium, "AI Teacher Note", "AI शिक्षक नोट"),
                                                    body = msg.text
                                                )
                                            }
                                        ) {
                                            Icon(Icons.Rounded.NoteAdd, contentDescription = "Save to Notes", tint = ElectricPurple)
                                        }
                                        IconButton(
                                            onClick = {
                                                studyViewModel.addBookmark(
                                                    itemType = "NOTE",
                                                    subjectId = "ai_teacher",
                                                    chapterId = "",
                                                    title = bi(medium, "AI Explanation", "AI व्याख्या"),
                                                    content = msg.text
                                                )
                                            }
                                        ) {
                                            Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Bookmark Answer", tint = BrightBlue)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                when (val st = uiState) {
                    is AiTeacherUiState.Loading -> {
                        item {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(bi(medium, "Online AI is thinking...", "ऑनलाइन AI सोच रहा है..."))
                            }
                        }
                    }
                    is AiTeacherUiState.Streaming -> {
                        item {
                            Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth(0.9f)) {
                                Text(
                                    text = st.partialText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    }
                    is AiTeacherUiState.Error -> {
                        item {
                            Surface(
                                color = MaterialTheme.colorScheme.error.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = st.message,
                                        color = MaterialTheme.colorScheme.error,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    if (st.failedPrompt != null) {
                                        Button(
                                            onClick = { aiViewModel.retryLastFailed(medium) },
                                            modifier = Modifier.testTag("ai_retry_btn")
                                        ) {
                                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(bi(medium, "Retry Online", "पुनः प्रयास करें"))
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else -> {}
                }
            }

            Surface(tonalElevation = 4.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = { Text(bi(medium, "Ask Online AI any Class 9 doubt...", "ऑनलाइन AI से कोई भी प्रश्न पूछें...")) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("ai_input_field"),
                        maxLines = 3,
                        shape = RoundedCornerShape(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (inputText.isNotBlank()) {
                                aiViewModel.sendQuestion(inputText, medium)
                                inputText = ""
                            }
                        },
                        enabled = uiState !is AiTeacherUiState.Loading && uiState !is AiTeacherUiState.Streaming,
                        modifier = Modifier.testTag("ai_send_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send Question", tint = BrightBlue)
                    }
                }
            }
        }
    }
}
