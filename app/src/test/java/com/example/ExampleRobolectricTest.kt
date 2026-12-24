package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.CourseModule
import com.example.data.MicrobiologyRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Microbiology`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Microbiology", appName)
    }

    @Test
    fun `all 12 sequential modules and bundled pdf assets exist with matching slide counts`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val modules = MicrobiologyRepository.modules
        assertEquals(12, modules.size)
        assertEquals((1..12).toList(), modules.map { it.order })

        val assetFiles = context.assets.list("")?.toSet().orEmpty()
        modules.forEach { module ->
            assertTrue("Missing asset ${module.assetFileName}", module.assetFileName in assetFiles)
            val slides = MicrobiologyRepository.slidesFor(module)
            assertEquals("Slide count mismatch for ${module.name}", module.defaultSlideCount, slides.size)
            assertEquals((1..module.defaultSlideCount).toList(), slides.map { it.pageNumber })
            assertTrue("Missing objectives for ${module.name}", MicrobiologyRepository.objectivesFor(module).isNotEmpty())
            assertTrue("Missing key terms for ${module.name}", MicrobiologyRepository.keyTermsFor(module).isNotEmpty())
            assertTrue("Missing questions for ${module.name}", MicrobiologyRepository.questionsFor(module).isNotEmpty())
            assertTrue("Missing quiz items for ${module.name}", MicrobiologyRepository.quizItemsFor(module).isNotEmpty())
            if (module != CourseModule.INTRO_DISEASE) {
                assertTrue("Missing profiles for ${module.name}", MicrobiologyRepository.bacteriaFor(module).isNotEmpty())
            }
        }
    }
}
