package com.example

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.firebase.AiTeacherRepository
import com.example.data.firebase.StudyRepository
import com.example.data.firebase.configureAppCheck
import com.example.data.model.StudyMedium
import com.example.ui.AdminPanelScreen
import com.example.ui.AiTeacherScreen
import com.example.ui.AllSubjectsScreen
import com.example.ui.AuthScreen
import com.example.ui.ChapterDetailScreen
import com.example.ui.HomeDashboardScreen
import com.example.ui.MathsSpecialScreen
import com.example.ui.NotesHubScreen
import com.example.ui.OnlineTestScreen
import com.example.ui.PdfViewerScreen
import com.example.ui.ProfileSettingsScreen
import com.example.ui.ProgressTrackerScreen
import com.example.ui.SamplePapersScreen
import com.example.ui.ScienceSpecialScreen
import com.example.ui.SearchAndBookmarksScreen
import com.example.ui.SplashScreen
import com.example.ui.SstSpecialScreen
import com.example.ui.SubjectDetailScreen
import com.example.ui.theme.StudyXFunTheme
import com.example.util.bi
import com.example.viewmodel.AiTeacherViewModel
import com.example.viewmodel.OnlineTestViewModel
import com.example.viewmodel.StudyViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import kotlinx.coroutines.delay
import java.io.File

private data class TopLevelDestination(
    val route: String,
    val labelEn: String,
    val labelHi: String,
    val icon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()

        setContent {
            var showSplash by remember { mutableStateOf(true) }
            var currentUser by remember { mutableStateOf<FirebaseUser?>(Firebase.auth.currentUser) }

            LaunchedEffect(Unit) {
                delay(750L)
                showSplash = false
            }

            DisposableEffect(Unit) {
                val listener = FirebaseAuth.AuthStateListener { auth ->
                    currentUser = auth.currentUser
                }
                Firebase.auth.addAuthStateListener(listener)
                onDispose {
                    Firebase.auth.removeAuthStateListener(listener)
                }
            }

            if (showSplash) {
                StudyXFunTheme {
                    SplashScreen()
                }
            } else if (currentUser == null) {
                StudyXFunTheme {
                    AuthScreen(
                        onAuthSuccess = {
                            currentUser = Firebase.auth.currentUser
                        }
                    )
                }
            } else {
                val user = currentUser!!
                key(user.uid) {
                    AuthenticatedStudyApp(
                        uid = user.uid,
                        displayName = user.displayName ?: "Class 9 Scholar",
                        onSignedOut = {
                            currentUser = Firebase.auth.currentUser
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun AuthenticatedStudyApp(
    uid: String,
    displayName: String,
    onSignedOut: () -> Unit
) {
    val appContext = LocalContext.current.applicationContext
    val repository = remember(uid) { StudyRepository(appContext) }

    val studyViewModel: StudyViewModel = viewModel(
        key = "study_$uid",
        factory = viewModelFactory {
            initializer { StudyViewModel(repository, uid, displayName) }
        }
    )
    val testViewModel: OnlineTestViewModel = viewModel(
        key = "tests_$uid",
        factory = viewModelFactory {
            initializer { OnlineTestViewModel(repository) }
        }
    )
    val aiViewModel: AiTeacherViewModel = viewModel(
        key = "ai_$uid",
        factory = viewModelFactory {
            initializer { AiTeacherViewModel(AiTeacherRepository(appContext)) }
        }
    )

    val isDarkMode by studyViewModel.isDarkMode.collectAsStateWithLifecycle()
    val medium by studyViewModel.medium.collectAsStateWithLifecycle()
    val statusBanner by studyViewModel.statusBanner.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusBanner) {
        val msg = statusBanner
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            studyViewModel.clearBanner()
        }
    }

    StudyXFunTheme(darkTheme = isDarkMode) {
        val navController = rememberNavController()
        var activePdfFile by remember { mutableStateOf<File?>(null) }

        val topDestinations = remember {
            listOf(
                TopLevelDestination("home", "Home", "होम", Icons.Rounded.Home, "nav_home"),
                TopLevelDestination("subjects", "Subjects", "विषय", Icons.Rounded.MenuBook, "nav_subjects"),
                TopLevelDestination("tests", "Tests", "टेस्ट", Icons.Rounded.Quiz, "nav_tests"),
                TopLevelDestination("ai_teacher", "AI Guru", "AI शिक्षक", Icons.Rounded.AutoAwesome, "nav_ai"),
                TopLevelDestination("tracker", "Tracker", "प्रगति", Icons.Rounded.Analytics, "nav_tracker")
            )
        }

        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route ?: "home"
        val showPrimaryNav = currentRoute in setOf("home", "subjects", "tests", "ai_teacher", "tracker")

        val openPdf: (File) -> Unit = { file ->
            activePdfFile = file
            navController.navigate("pdf_viewer")
        }

        val navigateTopLevel: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (showPrimaryNav && !useRail) {
                        NavigationBar {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = { Icon(dest.icon, contentDescription = dest.labelEn) },
                                    label = { Text(bi(medium, dest.labelEn, dest.labelHi)) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (showPrimaryNav && useRail) {
                        NavigationRail {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = { Icon(dest.icon, contentDescription = dest.labelEn) },
                                    label = { Text(bi(medium, dest.labelEn, dest.labelHi)) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier.weight(1f).fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = "home",
                            modifier = Modifier.widthIn(max = 840.dp).fillMaxSize()
                        ) {
                            composable("home") {
                                HomeDashboardScreen(
                                    viewModel = studyViewModel,
                                    onOpenSubject = { subId -> navController.navigate("subject/$subId") },
                                    onOpenChapter = { chId -> navController.navigate("chapter/$chId") },
                                    onOpenSearch = { q -> navController.navigate("search?q=${Uri.encode(q)}") },
                                    onOpenSamplePapers = { navController.navigate("papers") },
                                    onOpenOnlineTests = { navigateTopLevel("tests") },
                                    onOpenAiTeacher = { navigateTopLevel("ai_teacher") },
                                    onOpenNotesHub = { navController.navigate("notes") },
                                    onOpenMathsSpecial = { navController.navigate("maths_special") },
                                    onOpenScienceSpecial = { navController.navigate("science_special") },
                                    onOpenSstSpecial = { navController.navigate("sst_special") },
                                    onOpenProgressTracker = { navigateTopLevel("tracker") },
                                    onOpenBookmarks = { navController.navigate("bookmarks") },
                                    onOpenProfile = { navController.navigate("profile") },
                                    onOpenAdminPanel = { navController.navigate("admin") }
                                )
                            }

                            composable("subjects") {
                                AllSubjectsScreen(
                                    viewModel = studyViewModel,
                                    onOpenSubject = { subId -> navController.navigate("subject/$subId") },
                                    onOpenMathsSpecial = { navController.navigate("maths_special") },
                                    onOpenScienceSpecial = { navController.navigate("science_special") },
                                    onOpenSstSpecial = { navController.navigate("sst_special") }
                                )
                            }

                            composable(
                                route = "subject/{subjectId}",
                                arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                            ) { entry ->
                                val subjectId = entry.arguments?.getString("subjectId") ?: "math"
                                SubjectDetailScreen(
                                    subjectId = subjectId,
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenChapter = { chId -> navController.navigate("chapter/$chId") },
                                    onStartSubjectTest = { subId -> navController.navigate("tests_subject/$subId") }
                                )
                            }

                            composable(
                                route = "chapter/{chapterId}",
                                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                            ) { entry ->
                                val chapterId = entry.arguments?.getString("chapterId") ?: "math_ch1"
                                ChapterDetailScreen(
                                    chapterId = chapterId,
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenPdf = openPdf,
                                    onAskAiTeacher = { prompt ->
                                        navController.navigate("ai_prompt/${Uri.encode(prompt)}")
                                    }
                                )
                            }

                            composable("tests") {
                                OnlineTestScreen(
                                    studyViewModel = studyViewModel,
                                    testViewModel = testViewModel,
                                    preselectedSubjectId = null,
                                    onBack = { navigateTopLevel("home") }
                                )
                            }

                            composable(
                                route = "tests_subject/{subjectId}",
                                arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                            ) { entry ->
                                val subId = entry.arguments?.getString("subjectId")
                                OnlineTestScreen(
                                    studyViewModel = studyViewModel,
                                    testViewModel = testViewModel,
                                    preselectedSubjectId = subId,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable("ai_teacher") {
                                AiTeacherScreen(
                                    studyViewModel = studyViewModel,
                                    aiViewModel = aiViewModel,
                                    initialPrompt = null,
                                    onBack = { navigateTopLevel("home") }
                                )
                            }

                            composable(
                                route = "ai_prompt/{prompt}",
                                arguments = listOf(navArgument("prompt") { type = NavType.StringType })
                            ) { entry ->
                                val prompt = entry.arguments?.getString("prompt")?.let { Uri.decode(it) }
                                AiTeacherScreen(
                                    studyViewModel = studyViewModel,
                                    aiViewModel = aiViewModel,
                                    initialPrompt = prompt,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable("papers") {
                                SamplePapersScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenPdf = openPdf
                                )
                            }

                            composable("notes") {
                                NotesHubScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenPdf = openPdf
                                )
                            }

                            composable("maths_special") {
                                MathsSpecialScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenChapter = { chId -> navController.navigate("chapter/$chId") },
                                    onStartMathsTest = { navController.navigate("tests_subject/math") }
                                )
                            }

                            composable("science_special") {
                                ScienceSpecialScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenChapter = { chId -> navController.navigate("chapter/$chId") },
                                    onStartScienceQuiz = { navController.navigate("tests_subject/science") }
                                )
                            }

                            composable("sst_special") {
                                SstSpecialScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenChapter = { chId -> navController.navigate("chapter/$chId") },
                                    onStartSstQuiz = { navController.navigate("tests_subject/sst") }
                                )
                            }

                            composable("tracker") {
                                ProgressTrackerScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navigateTopLevel("home") },
                                    onPracticeSubject = { subId -> navController.navigate("tests_subject/$subId") }
                                )
                            }

                            composable(
                                route = "search?q={q}",
                                arguments = listOf(navArgument("q") {
                                    type = NavType.StringType
                                    defaultValue = ""
                                })
                            ) { entry ->
                                val q = entry.arguments?.getString("q")?.let { Uri.decode(it) }.orEmpty()
                                SearchAndBookmarksScreen(
                                    viewModel = studyViewModel,
                                    initialQuery = q,
                                    startOnBookmarks = false,
                                    onBack = { navController.popBackStack() },
                                    onOpenChapter = { chId -> navController.navigate("chapter/$chId") },
                                    onOpenPapers = { navController.navigate("papers") },
                                    onOpenNotes = { navController.navigate("notes") }
                                )
                            }

                            composable("bookmarks") {
                                SearchAndBookmarksScreen(
                                    viewModel = studyViewModel,
                                    initialQuery = "",
                                    startOnBookmarks = true,
                                    onBack = { navController.popBackStack() },
                                    onOpenChapter = { chId -> navController.navigate("chapter/$chId") },
                                    onOpenPapers = { navController.navigate("papers") },
                                    onOpenNotes = { navController.navigate("notes") }
                                )
                            }

                            composable("profile") {
                                ProfileSettingsScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() },
                                    onOpenAdminPanel = { navController.navigate("admin") },
                                    onSignedOut = onSignedOut
                                )
                            }

                            composable("admin") {
                                AdminPanelScreen(
                                    viewModel = studyViewModel,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable("pdf_viewer") {
                                val file = activePdfFile
                                if (file != null) {
                                    PdfViewerScreen(
                                        pdfFile = file,
                                        onBack = { navController.popBackStack() }
                                    )
                                } else {
                                    LaunchedEffect(Unit) {
                                        navController.popBackStack()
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
