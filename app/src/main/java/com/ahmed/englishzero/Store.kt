package com.ahmed.englishzero

import android.content.Context
import android.content.SharedPreferences

/** Local persistence (SharedPreferences) — progress, SRS cards, streak, placement. Fully offline. */
class Store(ctx: Context) {
    private val prefs: SharedPreferences = ctx.getSharedPreferences("english_zero_store", Context.MODE_PRIVATE)

    fun today(): Long = System.currentTimeMillis() / 86_400_000L

    // ---- lessons ----
    fun isLessonDone(id: String): Boolean = prefs.getBoolean("done_$id", false)

    fun completedLessonCount(): Int = Curriculum.units.sumOf { u -> u.lessons.count { isLessonDone(it.id) } }
    fun totalLessonCount(): Int = Curriculum.units.sumOf { it.lessons.size }

    fun unitDoneCount(unit: CourseUnit): Int = unit.lessons.count { isLessonDone(it.id) }

    /** Mark a lesson complete and introduce its vocabulary as new SRS cards (capped per day). */
    fun completeLesson(lesson: Lesson) {
        prefs.edit().putBoolean("done_${lesson.id}", true).apply()
        val t = today()
        var introduced = introducedToday()
        for (word in lesson.vocab) {
            if (cardState(word.en).seen) continue
            if (SrsEngine.newAllowance(introduced) <= 0) break
            val st = SrsEngine.newCard(t)
            saveCard(word.en, st)
            introduced++
        }
        prefs.edit().putInt("new_$t", introduced).apply()
    }

    fun introducedToday(): Int = prefs.getInt("new_${today()}", 0)

    // ---- SRS cards ----
    fun cardState(en: String): SrsEngine.CardState {
        val seen = prefs.getBoolean("srs_seen_$en", false)
        return SrsEngine.CardState(
            stage = prefs.getInt("srs_stage_$en", 0),
            dueDay = prefs.getLong("srs_due_$en", 0L),
            seen = seen
        )
    }

    private fun saveCard(en: String, st: SrsEngine.CardState) {
        prefs.edit()
            .putInt("srs_stage_$en", st.stage)
            .putLong("srs_due_$en", st.dueDay)
            .putBoolean("srs_seen_$en", st.seen)
            .apply()
    }

    fun allVocab(): List<Vocab> = Curriculum.units.flatMap { u -> u.lessons.flatMap { it.vocab } }.distinctBy { it.en }

    fun seenWords(): List<Vocab> = allVocab().filter { cardState(it.en).seen }

    fun dueCards(): List<Vocab> {
        val t = today()
        return seenWords().filter { SrsEngine.isDue(cardState(it.en), t) }
    }

    fun grade(word: Vocab, correct: Boolean) {
        val t = today()
        saveCard(word.en, SrsEngine.grade(cardState(word.en), correct, t))
        if (dueCards().isEmpty()) markQueueCleared()
    }

    fun masteredCount(): Int = seenWords().count { SrsEngine.isMastered(cardState(it.en)) }

    fun masteryPercent(): Int {
        val seen = seenWords()
        if (seen.isEmpty()) return 0
        return masteredCount() * 100 / seen.size
    }

    // ---- streak: tied to clearing today's SRS queue (report §7.5) ----
    fun markQueueCleared() {
        val t = today()
        if (prefs.getLong("queue_day", -1L) == t) return
        val last = prefs.getLong("queue_day", -1L)
        val streak = if (last == t - 1) prefs.getInt("streak", 0) + 1 else 1
        prefs.edit().putLong("queue_day", t).putInt("streak", streak).apply()
    }

    fun streak(): Int {
        val last = prefs.getLong("queue_day", -1L)
        val t = today()
        return if (last == t || last == t - 1) prefs.getInt("streak", 0) else 0
    }

    fun queueClearedToday(): Boolean = prefs.getLong("queue_day", -1L) == today()

    // ---- placement ----
    fun savePlacement(level: Int, startUnitId: String, trapsCsv: String) {
        prefs.edit()
            .putBoolean("placement_done", true)
            .putInt("placement_level", level)
            .putString("placement_start", startUnitId)
            .putString("placement_traps", trapsCsv)
            .apply()
    }

    fun placementDone(): Boolean = prefs.getBoolean("placement_done", false)
    fun placementStartUnit(): String = prefs.getString("placement_start", "pre-1") ?: "pre-1"
    fun placementTrapsCsv(): String = prefs.getString("placement_traps", "") ?: ""

    /** Next lesson to study: placement start unit first, then path order. */
    fun nextLesson(): Lesson? {
        val ordered = Curriculum.units
        val startIdx = ordered.indexOfFirst { it.id == placementStartUnit() }.let { if (it < 0) 0 else it }
        val rotated = ordered.drop(startIdx) + ordered.take(startIdx)
        for (u in rotated) for (les in u.lessons) if (!isLessonDone(les.id)) return les
        return null
    }

    fun unitOf(lessonId: String): CourseUnit? = Curriculum.units.firstOrNull { u -> u.lessons.any { it.id == lessonId } }
}
