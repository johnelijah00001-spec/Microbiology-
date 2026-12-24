package com.example.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.util.LruCache
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class PdfDocumentManager(private val context: Context) {

    private val mutex = Mutex()
    private var currentAssetName: String? = null
    private var fileDescriptor: ParcelFileDescriptor? = null
    private var pdfRenderer: PdfRenderer? = null

    private val maxCacheKb = ((Runtime.getRuntime().maxMemory() / 1024L) / 6L)
        .toInt()
        .coerceIn(16_384, 65_536)

    private val bitmapCache = object : LruCache<String, Bitmap>(maxCacheKb) {
        override fun sizeOf(key: String, value: Bitmap): Int {
            return (value.allocationByteCount / 1024).coerceAtLeast(1)
        }
    }

    suspend fun getPageCount(assetFileName: String): Int = withContext(Dispatchers.IO) {
        mutex.withLock {
            ensureRenderer(assetFileName).pageCount
        }
    }

    suspend fun renderPage(
        assetFileName: String,
        pageIndex: Int,
        targetWidthPx: Int = 1440
    ): Bitmap? = withContext(Dispatchers.IO) {
        val cacheKey = "${assetFileName}_${pageIndex}_$targetWidthPx"
        bitmapCache.get(cacheKey)?.let { cached ->
            if (!cached.isRecycled) return@withContext cached
        }

        mutex.withLock {
            val renderer = ensureRenderer(assetFileName)
            if (pageIndex < 0 || pageIndex >= renderer.pageCount) return@withContext null

            renderer.openPage(pageIndex).use { page ->
                val aspect = page.height.toFloat() / page.width.toFloat().coerceAtLeast(1f)
                val width = targetWidthPx.coerceIn(200, 2048)
                val height = (width * aspect).toInt().coerceAtLeast(1)

                val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bitmap)
                canvas.drawColor(Color.WHITE)

                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                bitmapCache.put(cacheKey, bitmap)
                bitmap
            }
        }
    }

    private fun ensureRenderer(assetFileName: String): PdfRenderer {
        if (currentAssetName == assetFileName) {
            pdfRenderer?.let { return it }
        }

        closeInternal()

        val cachedFile = File(context.cacheDir, assetFileName)
        if (!cachedFile.exists() || cachedFile.length() == 0L) {
            context.assets.open(assetFileName).use { input ->
                FileOutputStream(cachedFile).use { output ->
                    input.copyTo(output)
                }
            }
        }

        val pfd = ParcelFileDescriptor.open(cachedFile, ParcelFileDescriptor.MODE_READ_ONLY)
        fileDescriptor = pfd
        currentAssetName = assetFileName
        return PdfRenderer(pfd).also { pdfRenderer = it }
    }

    private fun closeInternal() {
        try {
            pdfRenderer?.close()
            fileDescriptor?.close()
        } catch (_: Exception) {
        } finally {
            pdfRenderer = null
            fileDescriptor = null
            currentAssetName = null
        }
    }

    fun close() {
        closeInternal()
        bitmapCache.evictAll()
    }
}
