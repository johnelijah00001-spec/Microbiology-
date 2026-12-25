package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.screens.DocumentScreen
import com.example.ui.screens.FullScreenPdfOverlay
import com.example.ui.screens.OverviewScreen
import com.example.ui.screens.PostulatesScreen
import com.example.ui.screens.QuestionsScreen
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.viewinterop.AndroidView
import com.startapp.sdk.ads.banner.Banner
private data class NavDestination(
    val tab: AppTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val destinations = listOf(
    NavDestination(
        tab = AppTab.OVERVIEW,
        labelRes = R.string.nav_overview,
        selectedIcon = Icons.Filled.Biotech,
        unselectedIcon = Icons.Outlined.Biotech,
        testTag = "nav_overview"
    ),
    NavDestination(
        tab = AppTab.DOCUMENT,
        labelRes = R.string.nav_document,
        selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
        unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
        testTag = "nav_document"
    ),
    NavDestination(
        tab = AppTab.POSTULATES,
        labelRes = R.string.nav_lab_guide,
        selectedIcon = Icons.Filled.Science,
        unselectedIcon = Icons.Outlined.Science,
        testTag = "nav_postulates"
    ),
    NavDestination(
        tab = AppTab.QUESTIONS,
        labelRes = R.string.nav_questions,
        selectedIcon = Icons.Filled.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTag = "nav_questions"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MicrobiologyApp(
    viewModel: MicrobiologyViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val overviewListState = rememberLazyListState()
    val documentListState = rememberLazyListState()
    val postulatesListState = rememberLazyListState()
    val questionsListState = rememberLazyListState()
    val quizListState = rememberLazyListState()

    if (!uiState.isFullScreenPdfOpen && uiState.currentTab != AppTab.OVERVIEW) {
        BackHandler {
            viewModel.selectTab(AppTab.OVERVIEW)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavigationRail = maxWidth >= 600.dp

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(
                                text = when (uiState.currentTab) {
                                    AppTab.OVERVIEW -> stringResource(R.string.app_name)
                                    AppTab.DOCUMENT -> uiState.selectedModule.chipLabel
                                    AppTab.POSTULATES -> stringResource(R.string.nav_lab_guide)
                                    AppTab.QUESTIONS -> stringResource(R.string.nav_questions)
                                },
                                style = MaterialTheme.typography.titleLarge
                            )
                        },
                        actions = {
                            IconButton(
                                onClick = {
                                    viewModel.openSlideInDocument(
                                        pageNumberOneBased = uiState.currentPageIndex + 1,
                                        fullScreen = true
                                    )
                                },
                                modifier = Modifier.testTag("topbar_pdf_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PictureAsPdf,
                                    contentDescription = stringResource(R.string.open_pdf_reader),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        },
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        )
                    )
                },
                bottomBar = {
            Column {
                        AndroidView(
            modifier = Modifier.fillMaxWidth().height(50.dp),
                    
                    factory = { context -> Banner(context) }
                )
                    if (!useNavigationRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            destinations.forEach { dest ->
                                val selected = uiState.currentTab == dest.tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = stringResource(dest.labelRes),
                                            modifier = Modifier.size(22.dp)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(dest.labelRes),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }}
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useNavigationRail) {
                        NavigationRail(
                            modifier = Modifier.fillMaxHeight(),
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            destinations.forEach { dest ->
                                val selected = uiState.currentTab == dest.tab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = stringResource(dest.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(dest.labelRes),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        when (uiState.currentTab) {
                            AppTab.OVERVIEW -> OverviewScreen(
                                uiState = uiState,
                                onSelectModule = viewModel::selectModule,
                                onSearchQueryChange = viewModel::updateSearchQuery,
                                onOpenModuleSlide = viewModel::openModuleSlide,
                                listState = overviewListState
                            )

                            AppTab.DOCUMENT -> DocumentScreen(
                                uiState = uiState,
                                thumbnailBitmapsFlow = viewModel.thumbnailBitmaps,
                                onSelectModule = viewModel::selectModule,
                                onNextModule = { viewModel.goToNextModule(startAtFirstSlide = true) },
                                onPreviousModule = { viewModel.goToPreviousModule(startAtLastSlide = false) },
                                onSelectPage = viewModel::loadPage,
                                onNextPage = viewModel::nextPage,
                                onPreviousPage = viewModel::previousPage,
                                onToggleBookmark = viewModel::toggleBookmark,
                                onOpenFullScreen = viewModel::setFullScreenPdf,
                                listState = documentListState
                            )

                            AppTab.POSTULATES -> PostulatesScreen(
                                uiState = uiState,
                                onSelectModule = viewModel::selectModule,
                                onTogglePostulate = viewModel::togglePostulateChecked,
                                onOpenSlide = { page -> viewModel.openSlideInDocument(page, false) },
                                listState = postulatesListState
                            )

                            AppTab.QUESTIONS -> QuestionsScreen(
                                uiState = uiState,
                                onQuestionsFilterChange = viewModel::setQuestionsFilter,
                                onQuizFilterChange = viewModel::setQuizFilter,
                                onToggleQuestion = viewModel::toggleQuestionExpanded,
                                onSelectQuizOption = viewModel::selectQuizAnswer,
                                onAdvanceQuiz = viewModel::advanceQuiz,
                                onRestartQuiz = viewModel::restartQuiz,
                                onOpenModuleSlide = { module, page ->
                                    viewModel.openModuleSlide(module, page, false)
                                },
                                questionsListState = questionsListState,
                                quizListState = quizListState
                            )
                        }
                    }
                }
            }
        }

        if (uiState.isFullScreenPdfOpen) {
            FullScreenPdfOverlay(
                uiState = uiState,
                onClose = { viewModel.setFullScreenPdf(false) },
                onNextPage = viewModel::nextPage,
                onPreviousPage = viewModel::previousPage
            )
        }
    }
}
