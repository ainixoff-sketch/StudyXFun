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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.DifficultyLevel
import com.example.data.model.PaperCategory
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.WarningAmber
import com.example.util.PdfGenerator
import com.example.util.bi
import com.example.viewmodel.StudyViewModel
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SamplePapersScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenPdf: (File) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val papers by viewModel.samplePapers.collectAsStateWithLifecycle()

    var selectedCategory by remember { mutableStateOf<PaperCategory?>(null) }
    var selectedDifficulty by remember { mutableStateOf<DifficultyLevel?>(null) }

    val filtered = remember(papers, selectedCategory, selectedDifficulty) {
        papers.filter { paper ->
            (selectedCategory == null || paper.category == selectedCategory) &&
                (selectedDifficulty == null || paper.difficulty == selectedDifficulty)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Sample Papers & Exam Prep", "सैंपल पेपर एवं परीक्षा तैयारी")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("papers_back_btn")) {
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
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text(bi(medium, "All Categories", "सभी श्रेणियाँ")) }
                        )
                    }
                    items(PaperCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(if (medium.name == "HINDI") cat.labelHi else cat.labelEn) }
                        )
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = selectedDifficulty == null,
                        onClick = { selectedDifficulty = null },
                        label = { Text(bi(medium, "All Levels", "सभी स्तर")) }
                    )
                    DifficultyLevel.entries.forEach { diff ->
                        FilterChip(
                            selected = selectedDifficulty == diff,
                            onClick = { selectedDifficulty = diff },
                            label = { Text(if (medium.name == "HINDI") diff.labelHi else diff.labelEn) }
                        )
                    }
                }
            }

            if (filtered.isEmpty()) {
                item {
                    Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = bi(medium, "No papers match this filter yet. Try selecting 'All Levels'.", "इस फ़िल्टर के लिए कोई पेपर उपलब्ध नहीं है।"),
                            modifier = Modifier.padding(18.dp)
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { paper ->
                val diffColor = when (paper.difficulty) {
                    DifficultyLevel.EASY -> SuccessEmerald
                    DifficultyLevel.MEDIUM -> WarningAmber
                    DifficultyLevel.HARD -> ErrorRose
                }
                Card(
                    shape = RoundedCornerShape(18.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth().testTag("paper_card_${paper.id}")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = BrightBlue.copy(alpha = 0.12f), shape = RoundedCornerShape(50.dp)) {
                                Text(
                                    text = if (medium.name == "HINDI") paper.category.labelHi else paper.category.labelEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrightBlue,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Surface(color = diffColor.copy(alpha = 0.14f), shape = RoundedCornerShape(50.dp)) {
                                Text(
                                    text = if (medium.name == "HINDI") paper.difficulty.labelHi else paper.difficulty.labelEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = diffColor,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(paper.title.get(medium), style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${paper.maxMarks} ${bi(medium, "Marks", "अंक")} • ${paper.durationMinutes} ${bi(medium, "Mins", "मिनट")} • ${paper.subjectId.uppercase()}",
                            style = MaterialTheme.typography.labelMedium,
                            color = ElectricPurple
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(paper.instructions.get(medium), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(8.dp))
                        paper.sections.forEach { sec ->
                            Text("• ${sec.get(medium)}", style = MaterialTheme.typography.bodySmall)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    val pdf = PdfGenerator.generateStudyPdf(
                                        context = context,
                                        fileNameSlug = "paper_${paper.id}_${medium.name.lowercase()}",
                                        title = paper.title.get(medium),
                                        subtitle = "${paper.maxMarks} Marks • ${paper.durationMinutes} Mins",
                                        sections = listOf(
                                            bi(medium, "Instructions", "निर्देश") to paper.instructions.get(medium),
                                            bi(medium, "Questions", "प्रश्न") to paper.sections.joinToString("\n\n") { it.get(medium) }
                                        )
                                    )
                                    onOpenPdf(pdf)
                                },
                                modifier = Modifier.weight(1f).testTag("open_pdf_${paper.id}")
                            ) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(bi(medium, "View / Download PDF", "PDF देखें"))
                            }
                            OutlinedButton(
                                onClick = {
                                    val pdf = PdfGenerator.generateStudyPdf(
                                        context = context,
                                        fileNameSlug = "paper_${paper.id}_${medium.name.lowercase()}",
                                        title = paper.title.get(medium),
                                        subtitle = "${paper.maxMarks} Marks • ${paper.durationMinutes} Mins",
                                        sections = listOf(
                                            bi(medium, "Instructions", "निर्देश") to paper.instructions.get(medium),
                                            bi(medium, "Questions", "प्रश्न") to paper.sections.joinToString("\n\n") { it.get(medium) }
                                        )
                                    )
                                    PdfGenerator.sharePdf(context, pdf, "Share Sample Paper PDF")
                                },
                                modifier = Modifier.testTag("share_pdf_${paper.id}")
                            ) {
                                Icon(Icons.Rounded.Share, contentDescription = "Share PDF", modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
