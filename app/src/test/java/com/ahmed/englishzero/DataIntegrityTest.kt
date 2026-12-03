package com.ahmed.englishzero

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DataIntegrityTest {

    @Test fun curriculumShape() {
        assertEquals(16, Curriculum.units.size) // Pre-A1 (1) + A1 (12) + A2 (3)
        assertEquals(12, Curriculum.units.count { it.level == "A1" })
        assertEquals(3, Curriculum.units.count { it.level == "A2" })
        assertEquals(1, Curriculum.units.count { it.level == "Pre-A1" })
        val unitIds = Curriculum.units.map { it.id }
        assertEquals(unitIds.size, unitIds.distinct().size)
        val lessonIds = Curriculum.units.flatMap { it.lessons }.map { it.id }
        assertEquals(lessonIds.size, lessonIds.distinct().size)
        assertTrue("expected >= 45 lessons, got ${lessonIds.size}", lessonIds.size >= 45)
    }

    @Test fun everyLessonComplete() {
        for (unit in Curriculum.units) {
            assertTrue("unit ${unit.id} has no lessons", unit.lessons.isNotEmpty())
            assertTrue("unit ${unit.id} missing can-do", unit.canDoAr.isNotBlank())
            for (lesson in unit.lessons) {
                assertTrue("${lesson.id}: explanation blank", lesson.explainAr.isNotBlank())
                assertTrue("${lesson.id}: title blank", lesson.titleAr.isNotBlank())
                assertTrue("${lesson.id}: vocab < 5", lesson.vocab.size >= 5)
                for (w in lesson.vocab) {
                    assertTrue("${lesson.id}/${w.en}: ar blank", w.ar.isNotBlank())
                    assertTrue("${lesson.id}/${w.en}: exampleEn blank", w.exampleEn.isNotBlank())
                    assertTrue("${lesson.id}/${w.en}: exampleAr blank", w.exampleAr.isNotBlank())
                }
                assertTrue("${lesson.id}: no sentences", lesson.sentences.isNotEmpty())
                for ((en, ar) in lesson.sentences) {
                    assertTrue("${lesson.id}: sentence en blank", en.isNotBlank())
                    assertTrue("${lesson.id}: sentence ar blank", ar.isNotBlank())
                }
                assertTrue("${lesson.id}: mcqs < 2", lesson.mcqs.size >= 2)
                for (q in lesson.mcqs) {
                    assertTrue("${lesson.id}: mcq options < 3", q.options.size >= 3)
                    assertTrue("${lesson.id}: mcq correct out of range", q.correct in q.options.indices)
                    assertTrue("${lesson.id}: mcq why blank", q.whyAr.isNotBlank())
                    assertTrue("${lesson.id}: mcq options not distinct", q.options.distinct().size == q.options.size)
                }
            }
        }
    }

    @Test fun placementShape() {
        assertEquals(12, PlacementData.questions.size)
        for (q in PlacementData.questions) {
            assertEquals(3, q.options.size)
            assertTrue(q.correct in q.options.indices)
            assertTrue(q.band in 0..3)
            if (q.trapTag.isNotEmpty()) {
                assertTrue("unknown trap tag ${q.trapTag}", PlacementData.trapNamesAr.containsKey(q.trapTag))
            }
        }
    }

    @Test fun trapsShape() {
        assertTrue(Traps.pairs.size >= 8)
        assertTrue(Traps.grammar.size >= 8)
        for (t in Traps.grammar) {
            assertTrue(t.wrong.isNotBlank() && t.right.isNotBlank() && t.whyAr.isNotBlank())
            assertTrue("trap wrong == right: ${t.wrong}", t.wrong != t.right)
        }
        assertTrue(Traps.clusterWords.contains("street"))
    }

    @Test fun vocabVolume() {
        val total = Curriculum.units.flatMap { it.lessons }.flatMap { it.vocab }.map { it.en }.distinct().size
        assertTrue("expected >= 250 distinct vocab words, got $total", total >= 250)
    }
}
