package com.example

import com.example.data.CourseModule
import com.example.data.MicrobiologyRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class ExampleUnitTest {

    @Test
    fun allTwelveModulesHaveConsistentSlidesKeysAndAssets() {
        val modules = MicrobiologyRepository.modules
        assertEquals(12, modules.size)
        assertEquals((1..12).toList(), modules.map { it.order })

        val assetsDir = listOf(
            File("app/src/main/assets"),
            File("src/main/assets")
        ).firstOrNull { it.exists() && it.isDirectory }
        assertTrue("Assets directory should exist", assetsDir != null)

        val assetFiles = assetsDir!!.list()?.toSet().orEmpty()

        modules.forEach { module ->
            assertTrue("Missing asset ${module.assetFileName}", module.assetFileName in assetFiles)

            val slides = MicrobiologyRepository.slidesFor(module)
            assertEquals("Slide count mismatch for ${module.name}", module.defaultSlideCount, slides.size)
            assertEquals((1..module.defaultSlideCount).toList(), slides.map { it.pageNumber })

            assertTrue("Missing objectives for ${module.name}", MicrobiologyRepository.objectivesFor(module).isNotEmpty())

            val terms = MicrobiologyRepository.keyTermsFor(module)
            assertTrue("Missing key terms for ${module.name}", terms.isNotEmpty())
            terms.forEach { term ->
                assertTrue("Invalid slideRef ${term.slideRef} for ${term.id}", term.slideRef in 1..module.defaultSlideCount)
            }

            val questions = MicrobiologyRepository.questionsFor(module)
            assertTrue("Missing questions for ${module.name}", questions.isNotEmpty())
            questions.forEach { q ->
                assertTrue("Invalid slideRef ${q.slideRef} for ${q.id}", q.slideRef in 1..module.defaultSlideCount)
            }

            val quizItems = MicrobiologyRepository.quizItemsFor(module)
            assertTrue("Missing quiz items for ${module.name}", quizItems.isNotEmpty())
            quizItems.forEach { quiz ->
                assertTrue("Invalid slideRef ${quiz.slideRef} for ${quiz.id}", quiz.slideRef in 1..module.defaultSlideCount)
                assertTrue("Invalid correctIndex for ${quiz.id}", quiz.correctIndex in quiz.options.indices)
            }

            if (module != CourseModule.INTRO_DISEASE) {
                val profiles = MicrobiologyRepository.bacteriaFor(module)
                assertTrue("Missing profiles for ${module.name}", profiles.isNotEmpty())
                profiles.forEach { profile ->
                    assertTrue("Invalid slideRef ${profile.slideRef} for ${profile.id}", profile.slideRef in 1..module.defaultSlideCount)
                }
            }
        }

        val termIds = MicrobiologyRepository.allKeyTerms.map { it.id }
        assertEquals("Duplicate KeyTerm IDs found", termIds.size, termIds.toSet().size)

        val bacteriaIds = MicrobiologyRepository.allBacteria.map { it.id }
        assertEquals("Duplicate BacterialProfile IDs found", bacteriaIds.size, bacteriaIds.toSet().size)

        val questionIds = MicrobiologyRepository.allQuestions.map { it.id }
        assertEquals("Duplicate DocumentQuestion IDs found", questionIds.size, questionIds.toSet().size)

        val quizIds = MicrobiologyRepository.allQuizItems.map { it.id }
        assertEquals("Duplicate QuizItem IDs found", quizIds.size, quizIds.toSet().size)
    }
}
