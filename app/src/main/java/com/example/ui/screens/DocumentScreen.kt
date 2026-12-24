package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.ZoomOutMap
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChanged
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.CourseModule
import com.example.data.DocumentSlideSummary
import com.example.data.MicrobiologyRepository
import com.example.ui.MicrobiologyUiState
import com.example.ui.SlideBookmark
import com.example.ui.components.ModuleSelectorBar
import kotlinx.coroutines.flow.StateFlow
import kotlin.math.abs

@Composable
fun DocumentScreen(
    uiState: MicrobiologyUiState,
    thumbnailBitmapsFlow: StateFlow<Map<Int, ImageBitmap>>,
    onSelectModule: (CourseModule) -> Unit,
    onNextModule: () -> Unit,
    onPreviousModule: () -> Unit,
    onSelectPage: (Int) -> Unit,
    onNextPage: () -> Unit,
    onPreviousPage: () -> Unit,
    onToggleBookmark: (Int) -> Unit,
    onOpenFullScreen: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState()
) {
    val pageOneBased = uiState.currentPageIndex + 1
    val activeSlide: DocumentSlideSummary? = uiState.slides.getOrNull(uiState.currentPageIndex)
    val isBookmarked = remember(uiState.bookmarks, uiState.selectedModule, pageOneBased) {
        uiState.bookmarks.any {
            it.module == uiState.selectedModule && it.pageNumber == pageOneBased
        }
    }
    val prevModule = remember(uiState.selectedModule) {
        MicrobiologyRepository.previousModule(uiState.selectedModule)
    }
    val nextModule = remember(uiState.selectedModule) {
        MicrobiologyRepository.nextModule(uiState.selectedModule)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "doc_module_selector", contentType = "module_selector") {
                ModuleSelectorBar(
                    selectedModule = uiState.selectedModule,
                    onSelectModule = onSelectModule
                )
            }

            item(key = "doc_header", contentType = "header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "PART ${uiState.selectedModule.order} • ${activeSlide?.category?.label?.uppercase() ?: "DOCUMENT"}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = activeSlide?.title ?: "Slide $pageOneBased",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { onToggleBookmark(pageOneBased) },
                            modifier = Modifier.testTag("bookmark_slide_button")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark slide",
                                tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        FilledTonalIconButton(
                            onClick = { onOpenFullScreen(true) },
                            modifier = Modifier.testTag("fullscreen_pdf_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Fullscreen,
                                contentDescription = "Open full-screen PDF reader"
                            )
                        }
                    }
                }
            }

            item(key = "doc_pdf_canvas", contentType = "pdf_canvas") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .background(Color.White)
                            .testTag("pdf_slide_canvas"),
                        contentAlignment = Alignment.Center
                    ) {
                        when {
                            uiState.pdfError != null -> {
                                Text(
                                    text = uiState.pdfError,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }

                            uiState.currentSlideBitmap != null -> {
                                ZoomablePdfBitmap(
                                    bitmap = uiState.currentSlideBitmap,
                                    pageKey = "${uiState.selectedModule.name}_${uiState.currentPageIndex}",
                                    contentDescription = "Part ${uiState.selectedModule.order} PDF Slide $pageOneBased of ${uiState.totalPages}",
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        if (uiState.isRenderingPage) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.White.copy(alpha = 0.6f)),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    color = MaterialTheme.colorScheme.primary,
                                    strokeWidth = 3.dp
                                )
                            }
                        }
                    }
                }
            }

            item(key = "doc_pager", contentType = "pager") {
                val canGoPrev = uiState.currentPageIndex > 0 || prevModule != null
                val canGoNext = uiState.currentPageIndex < uiState.totalPages - 1 || nextModule != null

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledTonalIconButton(
                        onClick = onPreviousPage,
                        enabled = canGoPrev,
                        modifier = Modifier.testTag("prev_slide_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = if (uiState.currentPageIndex == 0 && prevModule != null) {
                                "Previous document"
                            } else {
                                "Previous slide"
                            }
                        )
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "PART ${uiState.selectedModule.order} • SLIDE $pageOneBased / ${uiState.totalPages}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }

                    FilledTonalIconButton(
                        onClick = onNextPage,
                        enabled = canGoNext,
                        modifier = Modifier.testTag("next_slide_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = if (uiState.currentPageIndex >= uiState.totalPages - 1 && nextModule != null) {
                                "Next document"
                            } else {
                                "Next slide"
                            }
                        )
                    }
                }
            }

            if ((uiState.currentPageIndex == 0 && prevModule != null) ||
                (uiState.currentPageIndex >= uiState.totalPages - 1 && nextModule != null)
            ) {
                item(key = "doc_module_boundary", contentType = "module_boundary") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (uiState.currentPageIndex == 0 && prevModule != null) {
                            FilledTonalButton(
                                onClick = onPreviousModule,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Back to Part ${prevModule.order}")
                            }
                        }
                        if (uiState.currentPageIndex >= uiState.totalPages - 1 && nextModule != null) {
                            FilledTonalButton(
                                onClick = onNextModule,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("continue_next_module_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Continue to Part ${nextModule.order}: ${nextModule.shortTitle}")
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            item(key = "doc_filmstrip", contentType = "filmstrip") {
                ThumbnailFilmstrip(
                    selectedModule = uiState.selectedModule,
                    slides = uiState.slides,
                    totalPages = uiState.totalPages,
                    currentPageIndex = uiState.currentPageIndex,
                    bookmarks = uiState.bookmarks,
                    thumbnailBitmapsFlow = thumbnailBitmapsFlow,
                    onSelectPage = onSelectPage
                )
            }

            if (activeSlide != null && activeSlide.highlights.isNotEmpty()) {
                item(key = "doc_slide_notes", contentType = "slide_notes") {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Slide $pageOneBased Key Notes",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            activeSlide.highlights.forEach { bullet ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 7.dp)
                                            .size(6.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primary)
                                    )
                                    Text(
                                        text = bullet,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item(key = "doc_bottom_spacer", contentType = "spacer") {
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun ThumbnailFilmstrip(
    selectedModule: CourseModule,
    slides: List<DocumentSlideSummary>,
    totalPages: Int,
    currentPageIndex: Int,
    bookmarks: List<SlideBookmark>,
    thumbnailBitmapsFlow: StateFlow<Map<Int, ImageBitmap>>,
    onSelectPage: (Int) -> Unit
) {
    val thumbnailBitmaps by thumbnailBitmapsFlow.collectAsStateWithLifecycle()
    val filmstripState = rememberLazyListState()
    val bookmarkedPages = remember(bookmarks, selectedModule) {
        bookmarks.asSequence()
            .filter { it.module == selectedModule }
            .map { it.pageNumber }
            .toSet()
    }

    LaunchedEffect(selectedModule) {
        if (currentPageIndex in slides.indices) {
            filmstripState.scrollToItem(currentPageIndex)
        }
    }

    LaunchedEffect(currentPageIndex) {
        if (currentPageIndex in slides.indices) {
            val isVisible = filmstripState.layoutInfo.visibleItemsInfo.any { it.index == currentPageIndex }
            if (!isVisible) {
                filmstripState.animateScrollToItem(currentPageIndex)
            }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "All Slides • ${selectedModule.shortTitle} ($totalPages)",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyRow(
            state = filmstripState,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            itemsIndexed(
                items = slides,
                key = { _, slide -> "${selectedModule.name}_${slide.pageNumber}" },
                contentType = { _, _ -> "slide_thumb" }
            ) { index, slide ->
                val isSelected = index == currentPageIndex
                val thumbBitmap = thumbnailBitmaps[index]
                val thumbBookmarked = slide.pageNumber in bookmarkedPages
                val onClickSlide = remember(index, onSelectPage) { { onSelectPage(index) } }

                Column(
                    modifier = Modifier
                        .width(118.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            },
                            shape = RoundedCornerShape(12.dp)
                        )
                        .background(MaterialTheme.colorScheme.surface)
                        .clickable(onClick = onClickSlide)
                        .testTag("slide_thumb_${slide.pageNumber}")
                        .padding(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        if (thumbBitmap != null) {
                            Image(
                                bitmap = thumbBitmap,
                                contentDescription = "Thumbnail for Slide ${slide.pageNumber}",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Text(
                                text = "${slide.pageNumber}",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.Gray
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Slide ${slide.pageNumber}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                        if (thumbBookmarked) {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FullScreenPdfOverlay(
    uiState: MicrobiologyUiState,
    onClose: () -> Unit,
    onNextPage: () -> Unit,
    onPreviousPage: () -> Unit
) {
    BackHandler(onBack = onClose)

    val pageOneBased = uiState.currentPageIndex + 1
    val canGoPrev = uiState.currentPageIndex > 0 || MicrobiologyRepository.previousModule(uiState.selectedModule) != null
    val canGoNext = uiState.currentPageIndex < uiState.totalPages - 1 || MicrobiologyRepository.nextModule(uiState.selectedModule) != null

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050B0C))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 64.dp, horizontal = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            if (uiState.currentSlideBitmap != null) {
                ZoomablePdfBitmap(
                    bitmap = uiState.currentSlideBitmap,
                    pageKey = "${uiState.selectedModule.name}_${uiState.currentPageIndex}",
                    contentDescription = "Full-screen PDF Part ${uiState.selectedModule.order} Slide $pageOneBased",
                    modifier = Modifier.fillMaxSize()
                )
            }
            if (uiState.isRenderingPage) {
                CircularProgressIndicator(color = Color(0xFF5EEAD4))
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = Color(0x33FFFFFF),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "PART ${uiState.selectedModule.order} • SLIDE $pageOneBased / ${uiState.totalPages}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }

            IconButton(
                onClick = onClose,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color(0x33FFFFFF),
                    contentColor = Color.White
                ),
                modifier = Modifier.testTag("close_fullscreen_pdf_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close full-screen PDF"
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onPreviousPage,
                enabled = canGoPrev,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color(0x33FFFFFF),
                    contentColor = Color.White,
                    disabledContainerColor = Color(0x14FFFFFF),
                    disabledContentColor = Color(0x55FFFFFF)
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Previous slide"
                )
            }

            Text(
                text = "Pinch or double-tap to zoom",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF94A3B8)
            )

            IconButton(
                onClick = onNextPage,
                enabled = canGoNext,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color(0x33FFFFFF),
                    contentColor = Color.White,
                    disabledContainerColor = Color(0x14FFFFFF),
                    disabledContentColor = Color(0x55FFFFFF)
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Next slide"
                )
            }
        }
    }
}

@Composable
private fun ZoomablePdfBitmap(
    bitmap: ImageBitmap,
    pageKey: String,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    var scale by remember(pageKey) { mutableFloatStateOf(1f) }
    var offset by remember(pageKey) { mutableStateOf(Offset.Zero) }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .pointerInput(pageKey) {
                detectTapGestures(
                    onDoubleTap = {
                        if (scale > 1.1f) {
                            scale = 1f
                            offset = Offset.Zero
                        } else {
                            scale = 2f
                        }
                    }
                )
            }
            .pointerInput(pageKey) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    do {
                        val event = awaitPointerEvent()
                        val pointerCount = event.changes.count { it.pressed }
                        val isZoomingOrZoomed = pointerCount >= 2 || scale > 1.02f
                        if (isZoomingOrZoomed) {
                            val zoomChange = event.calculateZoom()
                            val panChange = event.calculatePan()
                            val newScale = (scale * zoomChange).coerceIn(1f, 3.5f)
                            scale = newScale
                            offset = if (newScale > 1.02f) {
                                Offset(
                                    x = (offset.x + panChange.x).coerceIn(-600f, 600f),
                                    y = (offset.y + panChange.y).coerceIn(-400f, 400f)
                                )
                            } else {
                                Offset.Zero
                            }
                            if (abs(zoomChange - 1f) > 0.001f || panChange != Offset.Zero) {
                                event.changes.forEach { change ->
                                    if (change.positionChanged()) {
                                        change.consume()
                                    }
                                }
                            }
                        }
                    } while (event.changes.any { it.pressed })
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            bitmap = bitmap,
            contentDescription = contentDescription,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offset.x
                    translationY = offset.y
                }
        )

        if (scale > 1.08f) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .clip(RoundedCornerShape(50))
                    .clickable {
                        scale = 1f
                        offset = Offset.Zero
                    },
                color = Color(0xCC0F172A)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ZoomOutMap,
                        contentDescription = "Reset zoom",
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${"%.1f".format(scale)}x",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
            }
        }
    }
}
