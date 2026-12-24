package com.example.ui

import android.app.Application
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BacterialProfile
import com.example.data.CourseModule
import com.example.data.DocumentQuestion
import com.example.data.DocumentSlideSummary
import com.example.data.KeyTerm
import com.example.data.KochLimitation
import com.example.data.KochPostulate
import com.example.data.LabClassificationGroup
import com.example.data.MicrobiologyRepository
import com.example.data.PdfDocumentManager
import com.example.data.QuizItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.yield

enum class AppTab {
    OVERVIEW,
    DOCUMENT,
    POSTULATES,
    QUESTIONS
}

@Immutable
data class SlideBookmark(
    val module: CourseModule,
    val pageNumber: Int,
    val title: String
)

@Immutable
data class MicrobiologyUiState(
    val currentTab: AppTab = AppTab.OVERVIEW,
    val selectedModule: CourseModule = CourseModule.INTRO_DISEASE,
    val searchQuery: String = "",
    val slides: List<DocumentSlideSummary> = MicrobiologyRepository.slidesFor(CourseModule.INTRO_DISEASE),
    val objectives: List<String> = MicrobiologyRepository.objectivesFor(CourseModule.INTRO_DISEASE),
    val keyTerms: List<KeyTerm> = MicrobiologyRepository.keyTermsFor(CourseModule.INTRO_DISEASE),
    val classifications: List<LabClassificationGroup> = MicrobiologyRepository.classificationsFor(CourseModule.INTRO_DISEASE),
    val bacteriaProfiles: List<BacterialProfile> = MicrobiologyRepository.bacteriaFor(CourseModule.INTRO_DISEASE),
    val postulates: List<KochPostulate> = MicrobiologyRepository.kochPostulates,
    val limitations: List<KochLimitation> = MicrobiologyRepository.kochLimitations,
    val questionsFilterModule: CourseModule? = null,
    val questions: List<DocumentQuestion> = MicrobiologyRepository.allQuestions,
    val quizFilterModule: CourseModule? = null,
    val quizItems: List<QuizItem> = MicrobiologyRepository.allQuizItems,
    val totalPages: Int = CourseModule.INTRO_DISEASE.defaultSlideCount,
    val currentPageIndex: Int = 0, // 0-indexed for active module
    val modulePageIndices: Map<CourseModule, Int> = emptyMap(),
    val currentSlideBitmap: ImageBitmap? = null,
    val isRenderingPage: Boolean = true,
    val pdfError: String? = null,
    val isFullScreenPdfOpen: Boolean = false,
    val bookmarks: List<SlideBookmark> = emptyList(),
    val checkedPostulates: Set<Int> = setOf(1),
    val expandedQuestionIds: Set<String> = setOf("intro_q1"),
    val currentQuizIndex: Int = 0,
    val selectedQuizOption: Int? = null,
    val quizScore: Int = 0,
    val isQuizFinished: Boolean = false
)

class MicrobiologyViewModel(application: Application) : AndroidViewModel(application) {

    private val pdfManager = PdfDocumentManager(application.applicationContext)

    private val _uiState = MutableStateFlow(MicrobiologyUiState())
    val uiState: StateFlow<MicrobiologyUiState> = _uiState.asStateFlow()

    private val _thumbnailBitmaps = MutableStateFlow<Map<Int, ImageBitmap>>(emptyMap())
    val thumbnailBitmaps: StateFlow<Map<Int, ImageBitmap>> = _thumbnailBitmaps.asStateFlow()

    private var moduleLoadJob: Job? = null
    private var pageRenderJob: Job? = null
    private var thumbnailJob: Job? = null

    init {
        loadModulePdf(CourseModule.INTRO_DISEASE, targetPageIndex = 0)
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectModule(module: CourseModule) {
        if (_uiState.value.selectedModule == module && _uiState.value.pdfError == null) return
        val savedIndex = _uiState.value.modulePageIndices[module] ?: 0
        loadModulePdf(module, targetPageIndex = savedIndex)
    }

    fun openModuleSlide(
        module: CourseModule,
        pageNumberOneBased: Int,
        fullScreen: Boolean = false
    ) {
        val targetIndex = (pageNumberOneBased - 1).coerceAtLeast(0)
        _uiState.update {
            it.copy(
                currentTab = AppTab.DOCUMENT,
                isFullScreenPdfOpen = fullScreen
            )
        }
        if (_uiState.value.selectedModule == module && _uiState.value.pdfError == null) {
            loadPage(targetIndex)
        } else {
            loadModulePdf(module, targetPageIndex = targetIndex)
        }
    }

    fun openSlideInDocument(pageNumberOneBased: Int, fullScreen: Boolean = false) {
        openModuleSlide(_uiState.value.selectedModule, pageNumberOneBased, fullScreen)
    }

    fun goToNextModule(startAtFirstSlide: Boolean = true) {
        val next = MicrobiologyRepository.nextModule(_uiState.value.selectedModule) ?: return
        val targetIndex = if (startAtFirstSlide) 0 else (_uiState.value.modulePageIndices[next] ?: 0)
        loadModulePdf(next, targetPageIndex = targetIndex)
    }

    fun goToPreviousModule(startAtLastSlide: Boolean = false) {
        val prev = MicrobiologyRepository.previousModule(_uiState.value.selectedModule) ?: return
        val targetIndex = if (startAtLastSlide) {
            (prev.defaultSlideCount - 1).coerceAtLeast(0)
        } else {
            _uiState.value.modulePageIndices[prev] ?: 0
        }
        loadModulePdf(prev, targetPageIndex = targetIndex)
    }

    fun setFullScreenPdf(open: Boolean) {
        _uiState.update { it.copy(isFullScreenPdfOpen = open) }
    }

    private fun loadModulePdf(module: CourseModule, targetPageIndex: Int) {
        moduleLoadJob?.cancel()
        pageRenderJob?.cancel()
        thumbnailJob?.cancel()

        val moduleSlides = MicrobiologyRepository.slidesFor(module)
        _thumbnailBitmaps.value = emptyMap()
        _uiState.update { state ->
            state.copy(
                selectedModule = module,
                slides = moduleSlides,
                objectives = MicrobiologyRepository.objectivesFor(module),
                keyTerms = MicrobiologyRepository.keyTermsFor(module),
                classifications = MicrobiologyRepository.classificationsFor(module),
                bacteriaProfiles = MicrobiologyRepository.bacteriaFor(module),
                totalPages = moduleSlides.size,
                currentPageIndex = targetPageIndex.coerceIn(0, (moduleSlides.size - 1).coerceAtLeast(0)),
                currentSlideBitmap = null,
                isRenderingPage = true,
                pdfError = null
            )
        }

        moduleLoadJob = viewModelScope.launch {
            try {
                val count = pdfManager.getPageCount(module.assetFileName)
                val clamped = targetPageIndex.coerceIn(0, (count - 1).coerceAtLeast(0))
                _uiState.update { state ->
                    state.copy(
                        totalPages = count,
                        currentPageIndex = clamped,
                        modulePageIndices = state.modulePageIndices + (module to clamped),
                        pdfError = null
                    )
                }
                loadPage(clamped)
                loadThumbnailsAround(module, count, clamped)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isRenderingPage = false,
                        pdfError = e.localizedMessage ?: "Unable to open ${module.shortTitle} PDF."
                    )
                }
            }
        }
    }

    fun loadPage(pageIndex: Int) {
        val state = _uiState.value
        val activeModule = state.selectedModule
        val maxIndex = (state.totalPages - 1).coerceAtLeast(0)
        val clamped = pageIndex.coerceIn(0, maxIndex)

        _uiState.update {
            it.copy(
                currentPageIndex = clamped,
                modulePageIndices = it.modulePageIndices + (activeModule to clamped),
                isRenderingPage = true
            )
        }

        pageRenderJob?.cancel()
        pageRenderJob = viewModelScope.launch {
            try {
                val bitmap = pdfManager.renderPage(
                    assetFileName = activeModule.assetFileName,
                    pageIndex = clamped,
                    targetWidthPx = 1560
                )
                val imageBitmap = withContext(Dispatchers.Default) {
                    bitmap?.asImageBitmap()
                }
                _uiState.update { current ->
                    if (current.selectedModule == activeModule && current.currentPageIndex == clamped) {
                        current.copy(currentSlideBitmap = imageBitmap, isRenderingPage = false, pdfError = null)
                    } else {
                        current
                    }
                }
            } catch (e: Exception) {
                _uiState.update { current ->
                    if (current.selectedModule == activeModule) {
                        current.copy(
                            isRenderingPage = false,
                            pdfError = e.localizedMessage ?: "Failed to render slide ${clamped + 1}"
                        )
                    } else {
                        current
                    }
                }
            }
        }
    }

    private fun loadThumbnailsAround(module: CourseModule, count: Int, anchorIndex: Int) {
        thumbnailJob?.cancel()
        thumbnailJob = viewModelScope.launch {
            val orderedIndices = buildList {
                for (offset in 0 until count) {
                    val forward = anchorIndex + offset
                    if (forward in 0 until count) add(forward)
                    if (offset > 0) {
                        val backward = anchorIndex - offset
                        if (backward in 0 until count) add(backward)
                    }
                }
            }

            val accumulated = LinkedHashMap<Int, ImageBitmap>(count)
            var sinceEmit = 0
            val batchSize = 5

            for (index in orderedIndices) {
                if (_uiState.value.selectedModule != module) break
                val thumb = pdfManager.renderPage(
                    assetFileName = module.assetFileName,
                    pageIndex = index,
                    targetWidthPx = 240
                )
                if (thumb != null && _uiState.value.selectedModule == module) {
                    val imageThumb = withContext(Dispatchers.Default) { thumb.asImageBitmap() }
                    accumulated[index] = imageThumb
                    sinceEmit++
                    if (sinceEmit >= batchSize || accumulated.size <= 3) {
                        _thumbnailBitmaps.value = accumulated.toMap()
                        sinceEmit = 0
                        delay(16L)
                    } else {
                        yield()
                    }
                }
            }

            if (sinceEmit > 0 && _uiState.value.selectedModule == module) {
                _thumbnailBitmaps.value = accumulated.toMap()
            }
        }
    }

    fun nextPage() {
        val state = _uiState.value
        val next = state.currentPageIndex + 1
        if (next < state.totalPages) {
            loadPage(next)
        } else {
            goToNextModule(startAtFirstSlide = true)
        }
    }

    fun previousPage() {
        val state = _uiState.value
        val prev = state.currentPageIndex - 1
        if (prev >= 0) {
            loadPage(prev)
        } else {
            goToPreviousModule(startAtLastSlide = true)
        }
    }

    fun toggleBookmark(pageNumberOneBased: Int) {
        _uiState.update { state ->
            val module = state.selectedModule
            val existing = state.bookmarks.any { it.module == module && it.pageNumber == pageNumberOneBased }
            val updated = if (existing) {
                state.bookmarks.filterNot { it.module == module && it.pageNumber == pageNumberOneBased }
            } else {
                val slideTitle = state.slides.getOrNull(pageNumberOneBased - 1)?.title
                    ?: "Slide $pageNumberOneBased"
                state.bookmarks + SlideBookmark(module, pageNumberOneBased, slideTitle)
            }
            state.copy(bookmarks = updated)
        }
    }

    fun togglePostulateChecked(number: Int) {
        _uiState.update { state ->
            val updated = if (number in state.checkedPostulates) {
                state.checkedPostulates - number
            } else {
                state.checkedPostulates + number
            }
            state.copy(checkedPostulates = updated)
        }
    }

    fun setQuestionsFilter(module: CourseModule?) {
        _uiState.update {
            it.copy(
                questionsFilterModule = module,
                questions = MicrobiologyRepository.questionsFor(module)
            )
        }
    }

    fun toggleQuestionExpanded(id: String) {
        _uiState.update { state ->
            val updated = if (id in state.expandedQuestionIds) {
                state.expandedQuestionIds - id
            } else {
                state.expandedQuestionIds + id
            }
            state.copy(expandedQuestionIds = updated)
        }
    }

    fun setQuizFilter(module: CourseModule?) {
        val items = MicrobiologyRepository.quizItemsFor(module)
        _uiState.update {
            it.copy(
                quizFilterModule = module,
                quizItems = items,
                currentQuizIndex = 0,
                selectedQuizOption = null,
                quizScore = 0,
                isQuizFinished = false
            )
        }
    }

    fun selectQuizAnswer(optionIndex: Int) {
        val current = _uiState.value
        if (current.selectedQuizOption != null || current.isQuizFinished) return
        val item = current.quizItems.getOrNull(current.currentQuizIndex) ?: return
        val isCorrect = optionIndex == item.correctIndex
        _uiState.update {
            it.copy(
                selectedQuizOption = optionIndex,
                quizScore = if (isCorrect) it.quizScore + 1 else it.quizScore
            )
        }
    }

    fun advanceQuiz() {
        val current = _uiState.value
        val nextIndex = current.currentQuizIndex + 1
        if (nextIndex >= current.quizItems.size) {
            _uiState.update { it.copy(isQuizFinished = true) }
        } else {
            _uiState.update {
                it.copy(
                    currentQuizIndex = nextIndex,
                    selectedQuizOption = null
                )
            }
        }
    }

    fun restartQuiz() {
        _uiState.update {
            it.copy(
                currentQuizIndex = 0,
                selectedQuizOption = null,
                quizScore = 0,
                isQuizFinished = false
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        pdfManager.close()
    }
}
