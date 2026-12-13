package com.example.ui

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.NcertCurriculumPart1
import com.example.data.curriculum.NcertCurriculumPart2
import com.example.data.model.MapPoint
import com.example.ui.theme.BrightBlue
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.SuccessEmerald
import com.example.util.bi
import com.example.viewmodel.StudyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MathsSpecialScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onStartMathsTest: () -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    val mathChapters = remember(chapters) { chapters.filter { it.subjectId == "math" } }
    val mathFormulas = remember { NcertCurriculumPart1.allFormulas.filter { it.subjectId == "math" } }
    var tab by remember { mutableIntStateOf(0) }
    var diagramMode by remember { mutableIntStateOf(0) }

    val tabs = listOf(
        bi(medium, "Chapters & Solutions", "अध्याय व हल"),
        bi(medium, "Formulas", "सूत्र"),
        bi(medium, "Geometry Diagrams", "ज्यामिति चित्र"),
        bi(medium, "Topic Practice", "अभ्यास")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Maths Special Hub", "गणित विशेष अनुभाग")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("maths_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            ScrollableTabRow(selectedTabIndex = tab, edgePadding = 12.dp) {
                tabs.forEachIndexed { idx, t ->
                    Tab(selected = tab == idx, onClick = { tab = idx }, text = { Text(t) })
                }
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Button(
                        onClick = onStartMathsTest,
                        modifier = Modifier.fillMaxWidth().testTag("maths_special_test_btn")
                    ) {
                        Icon(Icons.Rounded.Quiz, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(bi(medium, "Launch Maths Mock Test & Chapter MCQs", "गणित मॉक टेस्ट व MCQ शुरू करें"))
                    }
                }
                when (tab) {
                    0 -> {
                        items(mathChapters, key = { it.id }) { ch ->
                            Card(
                                modifier = Modifier.fillMaxWidth().clickable { onOpenChapter(ch.id) },
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text("Ch ${ch.chapterNumber} • ${ch.subStream}", style = MaterialTheme.typography.labelSmall, color = BrightBlue)
                                    Text(ch.title.get(medium), style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    val firstQa = ch.qaItems.firstOrNull()
                                    if (firstQa != null) {
                                        Text(
                                            text = "${bi(medium, "Sample Step-by-Step", "उदाहरण हल")}: ${firstQa.answer.get(medium)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                    1 -> {
                        items(mathFormulas, key = { it.id }) { f ->
                            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(f.name.get(medium), style = MaterialTheme.typography.titleSmall, color = ElectricPurple)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Text(f.expression, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(10.dp))
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(f.note.get(medium), style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                    2 -> {
                        item {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(selected = diagramMode == 0, onClick = { diagramMode = 0 }, label = { Text("Parallel Lines") })
                                FilterChip(selected = diagramMode == 1, onClick = { diagramMode = 1 }, label = { Text("Circle Theorem") })
                                FilterChip(selected = diagramMode == 2, onClick = { diagramMode = 2 }, label = { Text("Right Cone") })
                            }
                        }
                        item {
                            Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    GeometryDiagramCanvas(mode = diagramMode)
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = when (diagramMode) {
                                            0 -> bi(medium, "Transversal cutting parallel lines: Alternate interior angles are equal (∠3 = ∠5).", "समांतर रेखाओं पर तिर्यक रेखा: एकांतर अंतः कोण बराबर होते हैं।")
                                            1 -> bi(medium, "Angle subtended by an arc at centre (2θ) is double the angle at circumference (θ).", "केंद्र पर बना कोण परिधि पर बने कोण का दोगुना होता है।")
                                            else -> bi(medium, "Right Circular Cone: Slant height l = √(r² + h²), CSA = πrl, Volume = (1/3)πr²h.", "लंब वृत्तीय शंकु: l = √(r² + h²), वक्र पृष्ठ = πrl।")
                                        },
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                    else -> {
                        val practiceAreas = listOf(
                            "Number System" to bi(medium, "Rationalise 1/(√5 - √3) = (√5 + √3)/2; (a^m)^n = a^(mn).", "1/(√5 - √3) का परिमेयीकरण = (√5 + √3)/2।"),
                            "Algebra" to bi(medium, "Factorise x² - 5x + 6 = (x - 2)(x - 3); Remainder when p(x) divided by (x - a) is p(a).", "x² - 5x + 6 = (x - 2)(x - 3); शेषफल प्रमेय से p(a) प्राप्त होता है।"),
                            "Statistics" to bi(medium, "Class Mark = (Upper + Lower)/2; Adjusted Frequency = (Min Width / Class Width) × Frequency.", "वर्ग चिह्न = (ऊपरी सीमा + निचली सीमा)/2।")
                        )
                        items(practiceAreas) { (head, body) ->
                            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(head, style = MaterialTheme.typography.titleMedium, color = BrightBlue)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(body, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GeometryDiagramCanvas(mode: Int) {
    val lineColor = BrightBlue
    val accent = ElectricPurple
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
    ) {
        val w = size.width
        val h = size.height
        when (mode) {
            0 -> {
                drawLine(lineColor, Offset(w * 0.12f, h * 0.30f), Offset(w * 0.88f, h * 0.30f), strokeWidth = 5f)
                drawLine(lineColor, Offset(w * 0.12f, h * 0.72f), Offset(w * 0.88f, h * 0.72f), strokeWidth = 5f)
                drawLine(accent, Offset(w * 0.25f, h * 0.10f), Offset(w * 0.75f, h * 0.90f), strokeWidth = 5f)
                drawCircle(accent.copy(alpha = 0.25f), radius = 26f, center = Offset(w * 0.375f, h * 0.30f))
                drawCircle(accent.copy(alpha = 0.25f), radius = 26f, center = Offset(w * 0.635f, h * 0.72f))
            }
            1 -> {
                val c = Offset(w / 2f, h / 2f)
                val r = h * 0.40f
                drawCircle(lineColor, radius = r, center = c, style = Stroke(width = 5f))
                val a = Offset(c.x - r * 0.75f, c.y + r * 0.65f)
                val b = Offset(c.x + r * 0.75f, c.y + r * 0.65f)
                val p = Offset(c.x - r * 0.15f, c.y - r * 0.98f)
                drawLine(accent, c, a, strokeWidth = 4f)
                drawLine(accent, c, b, strokeWidth = 4f)
                drawLine(SuccessEmerald, p, a, strokeWidth = 4f)
                drawLine(SuccessEmerald, p, b, strokeWidth = 4f)
                drawCircle(accent, radius = 8f, center = c)
            }
            else -> {
                val apex = Offset(w / 2f, h * 0.14f)
                val left = Offset(w * 0.30f, h * 0.78f)
                val right = Offset(w * 0.70f, h * 0.78f)
                val baseCenter = Offset(w / 2f, h * 0.78f)
                drawLine(lineColor, apex, left, strokeWidth = 5f)
                drawLine(lineColor, apex, right, strokeWidth = 5f)
                drawLine(accent, apex, baseCenter, strokeWidth = 4f)
                drawLine(SuccessEmerald, baseCenter, right, strokeWidth = 4f)
                drawOval(
                    color = lineColor,
                    topLeft = Offset(left.x, h * 0.72f),
                    size = androidx.compose.ui.geometry.Size(right.x - left.x, h * 0.12f),
                    style = Stroke(width = 4f)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScienceSpecialScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onStartScienceQuiz: () -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    var selectedStream by remember { mutableStateOf("All") }
    var diagramMode by remember { mutableIntStateOf(0) }

    val scienceChapters = remember(chapters, selectedStream) {
        chapters.filter {
            it.subjectId == "science" && (selectedStream == "All" || it.subStream.equals(selectedStream, ignoreCase = true))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Science Special Lab", "विज्ञान विशेष प्रयोगशाला")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("science_back_btn")) {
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
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("All", "Physics", "Chemistry", "Biology").forEach { stream ->
                        FilterChip(
                            selected = selectedStream == stream,
                            onClick = { selectedStream = stream },
                            label = { Text(stream) }
                        )
                    }
                }
            }
            item {
                Button(
                    onClick = onStartScienceQuiz,
                    modifier = Modifier.fillMaxWidth().testTag("science_quiz_btn")
                ) {
                    Icon(Icons.Rounded.Quiz, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(bi(medium, "Take Science Concept & Numerical Quiz", "विज्ञान प्रश्नोत्तरी शुरू करें"))
                }
            }
            item {
                Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(bi(medium, "Interactive Science Diagrams", "महत्वपूर्ण विज्ञान चित्र"), style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(selected = diagramMode == 0, onClick = { diagramMode = 0 }, label = { Text("Bohr Atom") })
                            FilterChip(selected = diagramMode == 1, onClick = { diagramMode = 1 }, label = { Text("Plant Cell") })
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        ScienceDiagramCanvas(mode = diagramMode)
                        Text(
                            text = if (diagramMode == 0) {
                                bi(medium, "Bohr's Atomic Model: Nucleus at centre (p⁺ + n⁰) surrounded by K(2), L(8), M(18) energy shells.", "बोर परमाणु मॉडल: केंद्र में नाभिक तथा चारों ओर K, L, M ऊर्जा कक्ष।")
                            } else {
                                bi(medium, "Plant Cell: Outer rigid Cellulose Cell Wall, Large Central Vacuole, Nucleus, Chloroplast & Mitochondria.", "पादप कोशिका: सेलुलोज कोशिका भित्ति, बड़ी रसधानी, केंद्रक एवं हरितलवक।")
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            item {
                Text(bi(medium, "Key NCERT Experiments", "महत्वपूर्ण प्रयोग"), style = MaterialTheme.typography.titleMedium)
            }
            items(NcertCurriculumPart1.scienceExperiments, key = { it.id }) { exp ->
                Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(exp.stream, style = MaterialTheme.typography.labelSmall, color = ElectricPurple)
                        Text(exp.title.get(medium), style = MaterialTheme.typography.titleSmall)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("${bi(medium, "Aim", "उद्देश्य")}: ${exp.aim.get(medium)}", style = MaterialTheme.typography.bodySmall)
                        Text("${bi(medium, "Observation", "प्रेक्षण")}: ${exp.observation.get(medium)}", style = MaterialTheme.typography.bodySmall, color = SuccessEmerald)
                    }
                }
            }
            item {
                Text(bi(medium, "Chapters & Summaries", "अध्याय एवं सारांश"), style = MaterialTheme.typography.titleMedium)
            }
            items(scienceChapters, key = { it.id }) { ch ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenChapter(ch.id) },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("${ch.subStream} • Ch ${ch.chapterNumber}", style = MaterialTheme.typography.labelSmall, color = ElectricPurple)
                        Text(ch.title.get(medium), style = MaterialTheme.typography.titleSmall)
                        Text(ch.summary.get(medium), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun ScienceDiagramCanvas(mode: Int) {
    Canvas(modifier = Modifier.fillMaxWidth().height(190.dp)) {
        val c = Offset(size.width / 2f, size.height / 2f)
        if (mode == 0) {
            drawCircle(ElectricPurple, radius = 16f, center = c)
            listOf(38f, 64f, 88f).forEach { r ->
                drawCircle(BrightBlue, radius = r, center = c, style = Stroke(width = 3f))
            }
            drawCircle(SuccessEmerald, radius = 6f, center = Offset(c.x + 38f, c.y))
            drawCircle(SuccessEmerald, radius = 6f, center = Offset(c.x - 38f, c.y))
            drawCircle(ElectricPurple, radius = 6f, center = Offset(c.x, c.y - 64f))
            drawCircle(ElectricPurple, radius = 6f, center = Offset(c.x, c.y + 64f))
            drawCircle(BrightBlue, radius = 6f, center = Offset(c.x + 88f, c.y))
        } else {
            val rectW = size.width * 0.64f
            val rectH = size.height * 0.78f
            val topLeft = Offset((size.width - rectW) / 2f, (size.height - rectH) / 2f)
            drawRoundRect(
                color = SuccessEmerald,
                topLeft = topLeft,
                size = androidx.compose.ui.geometry.Size(rectW, rectH),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(24f, 24f),
                style = Stroke(width = 7f)
            )
            // Vacuole
            drawOval(
                color = BrightBlue.copy(alpha = 0.25f),
                topLeft = Offset(topLeft.x + rectW * 0.16f, topLeft.y + rectH * 0.20f),
                size = androidx.compose.ui.geometry.Size(rectW * 0.48f, rectH * 0.56f)
            )
            // Nucleus
            drawCircle(
                color = ElectricPurple,
                radius = 22f,
                center = Offset(topLeft.x + rectW * 0.78f, topLeft.y + rectH * 0.45f)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SstSpecialScreen(
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onStartSstQuiz: () -> Unit
) {
    BackHandler(onBack = onBack)
    val medium by viewModel.medium.collectAsStateWithLifecycle()
    val chapters by viewModel.chapters.collectAsStateWithLifecycle()
    var tab by remember { mutableIntStateOf(0) }
    var selectedMapRegion by remember { mutableStateOf("INDIA") }
    var selectedMapPoint by remember { mutableStateOf<MapPoint?>(NcertCurriculumPart2.sstMapPoints.firstOrNull()) }

    val sstChapters = remember(chapters) { chapters.filter { it.subjectId == "sst" } }
    val tabs = listOf(
        bi(medium, "Chapters (4 Books)", "अध्याय (4 पुस्तकें)"),
        bi(medium, "Important Dates", "महत्वपूर्ण तिथियाँ"),
        bi(medium, "Map Practice Lab", "मानचित्र अभ्यास")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(bi(medium, "Social Science Special", "सामाजिक विज्ञान विशेष")) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("sst_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            ScrollableTabRow(selectedTabIndex = tab, edgePadding = 12.dp) {
                tabs.forEachIndexed { idx, t ->
                    Tab(selected = tab == idx, onClick = { tab = idx }, text = { Text(t) })
                }
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Button(
                        onClick = onStartSstQuiz,
                        modifier = Modifier.fillMaxWidth().testTag("sst_quiz_btn")
                    ) {
                        Icon(Icons.Rounded.Quiz, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(bi(medium, "Start SST Chapter-Wise Quiz", "सामाजिक विज्ञान क्विज़ शुरू करें"))
                    }
                }
                when (tab) {
                    0 -> {
                        items(sstChapters, key = { it.id }) { ch ->
                            Card(
                                modifier = Modifier.fillMaxWidth().clickable { onOpenChapter(ch.id) },
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(ch.subStream, style = MaterialTheme.typography.labelSmall, color = Color(0xFF0D9488))
                                    Text(ch.title.get(medium), style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(ch.intro.get(medium), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                    1 -> {
                        items(NcertCurriculumPart2.sstTimeline) { item ->
                            Card(shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(color = BrightBlue.copy(alpha = 0.14f), shape = RoundedCornerShape(10.dp)) {
                                        Text(
                                            text = item.year,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = BrightBlue,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(item.stream, style = MaterialTheme.typography.labelSmall, color = ElectricPurple)
                                        Text(item.event.get(medium), style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }
                    }
                    else -> {
                        item {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = selectedMapRegion == "INDIA",
                                    onClick = {
                                        selectedMapRegion = "INDIA"
                                        selectedMapPoint = NcertCurriculumPart2.sstMapPoints.firstOrNull { it.region == "INDIA" }
                                    },
                                    label = { Text(bi(medium, "India Map (Geo)", "भारत मानचित्र")) }
                                )
                                FilterChip(
                                    selected = selectedMapRegion == "WORLD",
                                    onClick = {
                                        selectedMapRegion = "WORLD"
                                        selectedMapPoint = NcertCurriculumPart2.sstMapPoints.firstOrNull { it.region == "WORLD" }
                                    },
                                    label = { Text(bi(medium, "World Map (History)", "विश्व मानचित्र")) }
                                )
                            }
                        }
                        item {
                            val points = NcertCurriculumPart2.sstMapPoints.filter { it.region == selectedMapRegion }
                            Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(220.dp)
                                    ) {
                                        MapOutlineCanvas(region = selectedMapRegion, points = points, active = selectedMapPoint)
                                        points.forEach { pt ->
                                            IconButton(
                                                onClick = { selectedMapPoint = pt },
                                                modifier = Modifier
                                                    .align(Alignment.TopStart)
                                                    .padding(
                                                        start = (pt.xFraction * 260).dp,
                                                        top = (pt.yFraction * 180).dp
                                                    )
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.LocationOn,
                                                    contentDescription = pt.label.get(medium),
                                                    tint = if (selectedMapPoint?.id == pt.id) ElectricPurple else BrightBlue,
                                                    modifier = Modifier.size(30.dp)
                                                )
                                            }
                                        }
                                    }
                                    if (selectedMapPoint != null) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp)) {
                                                Text(selectedMapPoint!!.label.get(medium), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                                Text(selectedMapPoint!!.hint.get(medium), style = MaterialTheme.typography.bodySmall)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        items(NcertCurriculumPart2.sstMapPoints.filter { it.region == selectedMapRegion }) { pt ->
                            Card(
                                modifier = Modifier.fillMaxWidth().clickable { selectedMapPoint = pt },
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = BrightBlue)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(pt.label.get(medium), style = MaterialTheme.typography.titleSmall)
                                        Text(pt.hint.get(medium), style = MaterialTheme.typography.bodySmall)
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

@Composable
private fun MapOutlineCanvas(region: String, points: List<MapPoint>, active: MapPoint?) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        drawRect(color = Color(0xFFE0F2FE))
        val path = Path()
        if (region == "INDIA") {
            path.moveTo(w * 0.42f, h * 0.08f)
            path.lineTo(w * 0.56f, h * 0.16f)
            path.lineTo(w * 0.72f, h * 0.34f)
            path.lineTo(w * 0.64f, h * 0.56f)
            path.lineTo(w * 0.48f, h * 0.90f)
            path.lineTo(w * 0.34f, h * 0.62f)
            path.lineTo(w * 0.25f, h * 0.42f)
            path.close()
        } else {
            path.moveTo(w * 0.35f, h * 0.25f)
            path.lineTo(w * 0.75f, h * 0.20f)
            path.lineTo(w * 0.80f, h * 0.65f)
            path.lineTo(w * 0.42f, h * 0.70f)
            path.close()
        }
        drawPath(path, color = Color(0xFFBFDBFE))
        drawPath(path, color = BrightBlue, style = Stroke(width = 3f))
    }
}
