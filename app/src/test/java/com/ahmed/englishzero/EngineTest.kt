package com.ahmed.englishzero

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SrsEngineTest {
    @Test fun newCardDueTomorrow() {
        val c = SrsEngine.newCard(100)
        assertEquals(0, c.stage)
        assertEquals(101L, c.dueDay)
        assertTrue(c.seen)
    }

    @Test fun correctClimbsIntervals() {
        var c = SrsEngine.newCard(0) // stage 0, due 1
        c = SrsEngine.grade(c, true, 1)
        assertEquals(1, c.stage); assertEquals(1L + 3, c.dueDay)
        c = SrsEngine.grade(c, true, 4)
        assertEquals(2, c.stage); assertEquals(4L + 7, c.dueDay)
        c = SrsEngine.grade(c, true, 11)
        assertEquals(3, c.stage); assertEquals(11L + 14, c.dueDay)
        c = SrsEngine.grade(c, true, 25)
        assertEquals(4, c.stage); assertEquals(25L + 30, c.dueDay)
        // stays capped at max stage
        c = SrsEngine.grade(c, true, 55)
        assertEquals(4, c.stage); assertEquals(55L + 30, c.dueDay)
    }

    @Test fun wrongResetsToStageZero() {
        var c = SrsEngine.newCard(0)
        c = SrsEngine.grade(c, true, 1)
        c = SrsEngine.grade(c, true, 4)
        assertEquals(2, c.stage)
        c = SrsEngine.grade(c, false, 11)
        assertEquals(0, c.stage)
        assertEquals(12L, c.dueDay)
    }

    @Test fun dueAndMastery() {
        val c = SrsEngine.newCard(10)
        assertFalse(SrsEngine.isDue(c, 10))
        assertTrue(SrsEngine.isDue(c, 11))
        assertFalse(SrsEngine.isMastered(c))
        assertTrue(SrsEngine.isMastered(SrsEngine.CardState(3, 99, true)))
        assertFalse(SrsEngine.isMastered(SrsEngine.CardState(3, 99, false)))
    }

    @Test fun newAllowanceCap() {
        assertEquals(SrsEngine.MAX_NEW_PER_DAY, SrsEngine.newAllowance(0))
        assertEquals(0, SrsEngine.newAllowance(SrsEngine.MAX_NEW_PER_DAY))
        assertEquals(0, SrsEngine.newAllowance(SrsEngine.MAX_NEW_PER_DAY + 5))
    }
}

class AnswerCheckTest {
    @Test fun normalizeIgnoresCaseAndPunctuation() {
        assertEquals("he is a doctor", AnswerCheck.normalize("  He is a Doctor. "))
        assertEquals("dont", AnswerCheck.normalize("don't").replace("'", ""))
    }

    @Test fun typedProductionAccepted() {
        assertTrue(AnswerCheck.isCorrect("Book", "book"))
        assertTrue(AnswerCheck.isCorrect(" book ", "book"))
        assertFalse(AnswerCheck.isCorrect("bok", "book"))
        assertFalse(AnswerCheck.isCorrect("", "book"))
    }

    @Test fun orderCheck() {
        assertTrue(AnswerCheck.orderCorrect(listOf("I", "am", "a", "student"), "I am a student."))
        assertFalse(AnswerCheck.orderCorrect(listOf("student", "a", "am", "I"), "I am a student."))
        assertFalse(AnswerCheck.orderCorrect(listOf("I", "am"), "I am a student."))
    }
}

class PlacementTest {
    private val tags = PlacementData.questions.map { it.trapTag }
    private val bands = PlacementData.questions.map { it.band }

    @Test fun allCorrectStartsAtA2() {
        val r = Placement.score(List(12) { true }, tags, bands)
        assertEquals(Placement.LEVEL_A2_START, r.level)
        assertEquals("a2-1", r.startUnitId)
        assertTrue(r.trapHits.isEmpty())
        assertEquals(12, r.correctCount)
    }

    @Test fun allWrongStartsAtZeroWithTrapProfile() {
        val r = Placement.score(List(12) { false }, tags, bands)
        assertEquals(Placement.LEVEL_PRE_A1, r.level)
        assertEquals("pre-1", r.startUnitId)
        assertEquals(1, r.trapHits["copula"])
        assertEquals(1, r.trapHits["articles"])
        assertEquals(1, r.trapHits["resumptive"])
    }

    @Test fun trapOnlyMissesDoNotCrushLevel() {
        // Miss only the trap-tagged items; level items all correct.
        val correct = PlacementData.questions.map { it.trapTag.isEmpty() }
        val r = Placement.score(correct, tags, bands)
        assertTrue("level should stay high, was ${r.level}", r.level >= Placement.LEVEL_A1_MID)
        assertTrue(r.trapHits.isNotEmpty())
    }

    @Test fun beginnerBandOnly() {
        val correct = PlacementData.questions.map { it.band == 0 }
        val r = Placement.score(correct, tags, bands)
        assertEquals(Placement.LEVEL_A1_EARLY, r.level)
        assertEquals("a1-1", r.startUnitId)
    }
}
