package com.ahmed.englishzero

import kotlin.math.max
import kotlin.math.min

/**
 * Pure learning-engine logic (no Android dependencies) — unit tested.
 *
 * SRS: expanding intervals 1-3-7-14-30 days (research report §3: spaced
 * repetition + retrieval practice are the two "high utility" techniques).
 * A card the learner produces correctly climbs one stage; a miss drops it
 * back to stage 0 (due tomorrow). New cards per day are capped so the
 * review queue never snowballs.
 */
object SrsEngine {
    val INTERVALS_DAYS = listOf(1, 3, 7, 14, 30)
    const val MAX_NEW_PER_DAY = 12
    const val MAX_STAGE = 4 // index into INTERVALS_DAYS; stage 4 = mastered band

    data class CardState(val stage: Int, val dueDay: Long, val seen: Boolean)

    /** State for a brand-new card introduced today: due again tomorrow. */
    fun newCard(today: Long): CardState = CardState(stage = 0, dueDay = today + INTERVALS_DAYS[0], seen = true)

    /** Grade a review done on [today] (epoch day). Correct → next stage up; wrong → stage 0. */
    fun grade(card: CardState, correct: Boolean, today: Long): CardState {
        return if (correct) {
            val next = min(card.stage + 1, MAX_STAGE)
            CardState(stage = next, dueDay = today + INTERVALS_DAYS[next], seen = true)
        } else {
            CardState(stage = 0, dueDay = today + INTERVALS_DAYS[0], seen = true)
        }
    }

    fun isDue(card: CardState, today: Long): Boolean = card.seen && card.dueDay <= today

    fun isMastered(card: CardState): Boolean = card.seen && card.stage >= 3

    /** How many new cards may still be introduced today. */
    fun newAllowance(introducedToday: Int): Int = max(0, MAX_NEW_PER_DAY - introducedToday)
}

/** Answer checking for typed (production) exercises — tolerant of case/punctuation/spacing. */
object AnswerCheck {
    fun normalize(raw: String): String =
        raw.trim().lowercase()
            .replace(Regex("[.!?,;:'\"’]"), "")
            .replace(Regex("\\s+"), " ")

    fun isCorrect(answer: String, vararg accepted: String): Boolean {
        val a = normalize(answer)
        if (a.isEmpty()) return false
        return accepted.any { normalize(it) == a }
    }

    /** Word-order exercise: the built token list must equal the target sentence's tokens. */
    fun orderCorrect(built: List<String>, targetSentence: String): Boolean {
        val target = normalize(targetSentence).split(" ").filter { it.isNotEmpty() }
        val got = built.map { normalize(it) }
        return target == got
    }
}

/**
 * Placement scoring (report §7.6): 12 items tagged by skill area.
 * Output = recommended starting unit index + a per-trap hit profile.
 * A learner who misses ONLY Arab-trap items is not a beginner — traps are
 * reported separately from the level estimate.
 */
object Placement {
    const val LEVEL_PRE_A1 = 0
    const val LEVEL_A1_EARLY = 1
    const val LEVEL_A1_MID = 2
    const val LEVEL_A2_START = 3

    data class Result(
        val level: Int,
        val startUnitId: String,
        val trapHits: Map<String, Int>,
        val correctCount: Int,
        val total: Int
    )

    /**
     * @param correct[i] whether item i was answered correctly
     * @param trapTags[i] trap tag for item i ("" when the item is a plain level item)
     * @param levelBands[i] the level band the item probes (0..3)
     */
    fun score(correct: List<Boolean>, trapTags: List<String>, levelBands: List<Int>): Result {
        require(correct.size == trapTags.size && correct.size == levelBands.size)
        val traps = mutableMapOf<String, Int>()
        var levelScore = 0
        var levelTotal = 0
        var highestBandPassed = -1
        val bandCorrect = mutableMapOf<Int, Int>()
        val bandTotal = mutableMapOf<Int, Int>()
        for (i in correct.indices) {
            val tag = trapTags[i]
            if (tag.isNotEmpty() && !correct[i]) traps[tag] = (traps[tag] ?: 0) + 1
            if (tag.isEmpty()) {
                levelTotal++
                if (correct[i]) levelScore++
            }
            bandTotal[levelBands[i]] = (bandTotal[levelBands[i]] ?: 0) + 1
            if (correct[i]) bandCorrect[levelBands[i]] = (bandCorrect[levelBands[i]] ?: 0) + 1
        }
        for (band in 0..3) {
            val t = bandTotal[band] ?: 0
            val c = bandCorrect[band] ?: 0
            if (t > 0 && c * 2 >= t) highestBandPassed = band // ≥50% of the band right
        }
        val level = when {
            highestBandPassed >= 3 -> LEVEL_A2_START
            highestBandPassed == 2 -> LEVEL_A1_MID
            highestBandPassed >= 0 -> LEVEL_A1_EARLY
            levelTotal > 0 && levelScore * 2 >= levelTotal -> LEVEL_A1_EARLY
            else -> LEVEL_PRE_A1
        }
        val startUnit = when (level) {
            LEVEL_A2_START -> "a2-1"
            LEVEL_A1_MID -> "a1-7"
            LEVEL_A1_EARLY -> "a1-1"
            else -> "pre-1"
        }
        return Result(level, startUnit, traps, correct.count { it }, correct.size)
    }

    fun levelNameAr(level: Int): String = when (level) {
        LEVEL_A2_START -> "بداية A2 — أساسك قوي"
        LEVEL_A1_MID -> "منتصف A1"
        LEVEL_A1_EARLY -> "بداية A1"
        else -> "من الصفر (Pre-A1)"
    }
}
