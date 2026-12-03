package com.ahmed.englishzero

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var store: Store
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private lateinit var contentFrame: FrameLayout
    private var backAction: (() -> Unit)? = null
    private var currentTab = 0
    private lateinit var navButtons: List<TextView>
    private var pendingSpeakTarget: String = ""

    companion object { private const val REQ_SPEECH = 42 }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store = Store(this)
        tts = TextToSpeech(this, this)

        val root = FrameLayout(this).apply { background = Ui.glowBackground() }
        contentFrame = FrameLayout(this)
        root.addView(contentFrame, FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT))
        root.addView(buildBottomNav(), FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.BOTTOM).apply {
            setMargins(Ui.dp(this@MainActivity, 16), 0, Ui.dp(this@MainActivity, 16), Ui.dp(this@MainActivity, 14))
        })
        setContentView(root)
        showTab(0)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val r = tts?.setLanguage(Locale.US)
            ttsReady = r != TextToSpeech.LANG_MISSING_DATA && r != TextToSpeech.LANG_NOT_SUPPORTED
            if (!ttsReady) {
                val r2 = tts?.setLanguage(Locale.UK)
                ttsReady = r2 != TextToSpeech.LANG_MISSING_DATA && r2 != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    fun speak(text: String) {
        if (ttsReady) tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "ez")
        else Toast.makeText(this, "النطق الصوتي مش متاح على الجهاز ده دلوقتي", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        tts?.shutdown()
        super.onDestroy()
    }

    // ---------- navigation ----------
    private fun buildBottomNav(): View {
        val labels = listOf("الرئيسية", "المسار", "مراجعة", "فخاخ العرب", "تقدّمي")
        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            background = Ui.glassCard(this@MainActivity, 28)
            elevation = Ui.dp(this@MainActivity, 6).toFloat()
            setPadding(Ui.dp(this@MainActivity, 6), Ui.dp(this@MainActivity, 6), Ui.dp(this@MainActivity, 6), Ui.dp(this@MainActivity, 6))
        }
        navButtons = labels.mapIndexed { i, label ->
            TextView(this).apply {
                text = label
                textSize = 12.5f
                gravity = Gravity.CENTER
                setPadding(Ui.dp(this@MainActivity, 2), Ui.dp(this@MainActivity, 10), Ui.dp(this@MainActivity, 2), Ui.dp(this@MainActivity, 10))
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                setOnClickListener { showTab(i) }
            }
        }
        navButtons.forEach { bar.addView(it) }
        return bar
    }

    private fun styleNav() {
        navButtons.forEachIndexed { i, tv ->
            if (i == currentTab) {
                tv.background = Ui.chipBg(this, Ui.BLUE)
                tv.setTextColor(android.graphics.Color.WHITE)
                tv.setTypeface(tv.typeface, android.graphics.Typeface.BOLD)
            } else {
                tv.background = null
                tv.setTextColor(Ui.MUTED)
                tv.setTypeface(tv.typeface, android.graphics.Typeface.NORMAL)
            }
        }
    }

    private fun show(view: View, back: (() -> Unit)? = null) {
        backAction = back
        contentFrame.removeAllViews()
        contentFrame.addView(view)
        styleNav()
    }

    private fun showTab(i: Int) {
        currentTab = i
        when (i) {
            0 -> show(homeScreen())
            1 -> show(pathScreen())
            2 -> show(reviewScreen())
            3 -> show(trapsScreen())
            else -> show(progressScreen())
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val b = backAction
        if (b != null) b() else super.onBackPressed()
    }

    private fun toast(s: String) = Toast.makeText(this, s, Toast.LENGTH_LONG).show()

    // ---------- shared widgets ----------
    private fun optionButton(label: String, ltr: Boolean = false): Button = Button(this).apply {
        text = label
        textSize = 15.5f
        isAllCaps = false
        stateListAnimator = null
        setTextColor(Ui.TEXT)
        background = Ui.chipBg(this@MainActivity, Ui.CHIP)
        if (ltr) {
            layoutDirection = View.LAYOUT_DIRECTION_LTR
            textDirection = View.TEXT_DIRECTION_LTR
            gravity = Gravity.START or Gravity.CENTER_VERTICAL
        }
        layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT).apply {
            setMargins(0, Ui.dp(this@MainActivity, 4), 0, Ui.dp(this@MainActivity, 4))
        }
        setPadding(Ui.dp(this@MainActivity, 14), Ui.dp(this@MainActivity, 10), Ui.dp(this@MainActivity, 14), Ui.dp(this@MainActivity, 10))
    }

    /** A multiple-choice exercise with immediate Arabic "why" feedback. Calls onDone once. */
    private fun mcqView(q: Mcq, ltrOptions: Boolean = true, onDone: (Boolean) -> Unit): View {
        val card = Ui.card(this)
        card.addView(Ui.text(this, q.questionAr, 16f, Ui.TEXT, true))
        val feedback = Ui.text(this, "", 14.5f, Ui.MUTED)
        var done = false
        q.options.forEachIndexed { idx, opt ->
            val b = optionButton(opt, ltrOptions)
            b.setOnClickListener {
                if (done) return@setOnClickListener
                done = true
                val ok = idx == q.correct
                b.background = Ui.chipBg(this, if (ok) Ui.GREEN else Ui.RED)
                b.setTextColor(android.graphics.Color.WHITE)
                feedback.text = (if (ok) "✔ صح! " else "✘ مش دي. ") + q.whyAr
                feedback.setTextColor(if (ok) Ui.GREEN else Ui.RED)
                onDone(ok)
            }
            card.addView(b)
        }
        card.addView(feedback)
        return card
    }

    private fun speakRow(en: String, ar: String): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, Ui.dp(this@MainActivity, 6), 0, Ui.dp(this@MainActivity, 6))
        }
        val col = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        col.addView(Ui.enText(this, en, 17f, Ui.TEXT, true))
        col.addView(Ui.text(this, ar, 14f, Ui.MUTED))
        row.addView(col)
        val btn = Ui.chipButton(this, "🔊 اسمع") { speak(en) }
        row.addView(btn)
        return row
    }

    // ---------- HOME ----------
    private fun homeScreen(): View {
        val col = Ui.pageColumn(this)
        col.addView(Ui.largeTitle(this, "إنجليزي من الصفر"))
        col.addView(Ui.text(this, "منهج CEFR حقيقي + فخاخ العرب + مراجعة ذكية — كله أوفلاين ومن غير حساب.", 14.5f, Ui.MUTED))

        val stats = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        fun statChip(label: String): TextView = Ui.text(this@MainActivity, label, 14f, Ui.TEXT, true).apply {
            background = Ui.chipBg(this@MainActivity)
            setPadding(Ui.dp(this@MainActivity, 12), Ui.dp(this@MainActivity, 8), Ui.dp(this@MainActivity, 12), Ui.dp(this@MainActivity, 8))
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT).apply {
                setMargins(Ui.dp(this@MainActivity, 3), Ui.dp(this@MainActivity, 10), Ui.dp(this@MainActivity, 3), Ui.dp(this@MainActivity, 4))
            }
        }
        stats.addView(statChip("🔥 سلسلة: ${store.streak()} يوم"))
        stats.addView(statChip("📚 كلمات بدأت: ${store.seenWords().size}"))
        stats.addView(statChip("🎯 إتقان: ${store.masteryPercent()}%"))
        col.addView(stats)

        if (!store.placementDone()) {
            val c = Ui.card(this)
            c.addView(Ui.text(this, "ابدأ باختبار تحديد المستوى (12 سؤال)", 17f, Ui.TEXT, true))
            c.addView(Ui.text(this, "هيشخّص مستواك وفخاخك العربية (a/the، حذف is، نطق p/b) ويرشح لك تبدأ منين. تقدر تتخطاه وتبدأ من الصفر.", 14.5f, Ui.MUTED))
            c.addView(Ui.primaryButton(this, "ابدأ الاختبار") { show(placementScreen(), back = { showTab(0) }) })
            val skip = Ui.text(this, "تخطي — ابدأ من الصفر", 14f, Ui.BLUE, true).apply {
                gravity = Gravity.CENTER
                setPadding(0, Ui.dp(this@MainActivity, 8), 0, Ui.dp(this@MainActivity, 2))
                setOnClickListener {
                    store.savePlacement(Placement.LEVEL_PRE_A1, "pre-1", "")
                    showTab(0)
                }
            }
            c.addView(skip)
            col.addView(c)
        }

        // Today's 25-minute session, assembled from real progress
        val due = store.dueCards().size
        val next = store.nextLesson()
        val session = Ui.card(this)
        session.addView(Ui.text(this, "جلسة النهارده — 25 دقيقة", 18f, Ui.TEXT, true))
        session.addView(Ui.text(this, "الترتيب ده مبني على أبحاث التعلم: مراجعة الأول، بعدين جديد، بعدين نطق، بعدين استماع.", 13.5f, Ui.MUTED))
        session.addView(sessionRow("1) مراجعة SRS — 7 دقائق", if (due > 0) "عندك $due كارت مستحق النهارده" else if (store.seenWords().isEmpty()) "خلّص أول درس عشان تتولد كروتك" else "مفيش كروت مستحقة — ممتاز ✔", due == 0 && store.seenWords().isNotEmpty()) { showTab(2) })
        session.addView(sessionRow("2) درس جديد — 10 دقائق", next?.let { "التالي: ${it.titleAr}" } ?: "خلّصت كل دروس النسخة الحالية 🎉", next == null) { if (next != null) openLesson(next) else showTab(1) })
        val pair = Traps.pairs[(store.today() % Traps.pairs.size).toInt()]
        session.addView(sessionRow("3) نطق وتظليل — 5 دقائق", "زوج النهارده: ${pair.a} / ${pair.b} — اسمع وكرر بصوت عالٍ", false) { showTab(3) })
        session.addView(sessionRow("4) استماع — 3 دقائق", "اسمع جمل دروسك من صفحة المسار وراجع معناها", false) { showTab(1) })
        col.addView(session)

        val plan = Ui.card(this)
        plan.addView(Ui.text(this, "خطة الـ 90 يوم — بصراحة", 18f, Ui.TEXT, true))
        plan.addView(Ui.text(this,
            "أيام 1–14: الحروف والأصوات والتحيات و be (~120 كلمة)\n" +
            "أيام 15–30: بيتي وأكلي والوقت (~270 كلمة تراكمي)\n" +
            "أيام 31–50: يومي وروتيني وقدراتي (~450 كلمة)\n" +
            "أيام 51–70: برّه البيت والتسوق والماضي (~600 كلمة = هدف A1)\n" +
            "أيام 71–90: حكايات الماضي وخطط المستقبل وتجاربي (بداية A2)\n\n" +
            "بـ 25–30 دقيقة يوميًا الخطة دي بتغطي منهج A1 وبتبدأ A2. إتقان A1 الكامل بيحتاج 90–100 ساعة دراسة موجّهة (أرقام كامبريدج) فهيكمل بعد الـ 90 يوم بنفس الإيقاع — مفيش «طلاقة في 3 شهور».", 14.5f, Ui.TEXT))
        col.addView(plan)

        return Ui.pageScroll(this, col)
    }

    private fun sessionRow(title: String, sub: String, done: Boolean, action: () -> Unit): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, Ui.dp(this@MainActivity, 8), 0, Ui.dp(this@MainActivity, 8))
        }
        val col = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        col.addView(Ui.text(this, (if (done) "✔ " else "") + title, 15.5f, Ui.TEXT, true))
        col.addView(Ui.text(this, sub, 13.5f, Ui.MUTED))
        row.addView(col)
        row.addView(Ui.chipButton(this, "افتح") { action() })
        return row
    }

    // ---------- PLACEMENT ----------
    private fun placementScreen(): View {
        val col = Ui.pageColumn(this)
        col.addView(Ui.largeTitle(this, "اختبار تحديد المستوى"))
        val progress = Ui.text(this, "", 14f, Ui.MUTED)
        col.addView(progress)
        val holder = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        col.addView(holder)
        val answers = mutableListOf<Boolean>()
        fun render(idx: Int) {
            holder.removeAllViews()
            if (idx >= PlacementData.questions.size) {
                val res = Placement.score(
                    answers,
                    PlacementData.questions.map { it.trapTag },
                    PlacementData.questions.map { it.band }
                )
                val trapsCsv = res.trapHits.entries.joinToString(",") { "${it.key}:${it.value}" }
                store.savePlacement(res.level, res.startUnitId, trapsCsv)
                holder.addView(Ui.card(this).apply {
                    addView(Ui.text(this@MainActivity, "نتيجتك: ${Placement.levelNameAr(res.level)}", 19f, Ui.TEXT, true))
                    addView(Ui.text(this@MainActivity, "جاوبت ${res.correctCount} من ${res.total} صح. هنبدأ من وحدة «${Curriculum.units.firstOrNull { it.id == res.startUnitId }?.titleAr ?: ""}» — وتقدر تتحرك بحرية في المسار كله.", 15f, Ui.TEXT))
                    if (res.trapHits.isNotEmpty()) {
                        addView(Ui.text(this@MainActivity, "فخاخك اللي هنركز عليها:", 15.5f, Ui.TEXT, true))
                        res.trapHits.forEach { (tag, n) ->
                            addView(Ui.text(this@MainActivity, "• ${PlacementData.trapNamesAr[tag] ?: tag} (غلطت $n مرة) — درّبها في قسم «فخاخ العرب»", 14.5f, Ui.MUTED))
                        }
                    }
                })
                holder.addView(Ui.primaryButton(this, "ابدأ من هنا") { showTab(1) })
                return
            }
            val q = PlacementData.questions[idx]
            progress.text = "سؤال ${idx + 1} من ${PlacementData.questions.size}"
            holder.addView(mcqView(Mcq(q.questionAr, q.options, q.correct, ""), ltrOptions = true) { ok ->
                answers.add(ok)
                holder.postDelayed({ render(idx + 1) }, 650)
            })
        }
        render(0)
        return Ui.pageScroll(this, col)
    }

    // ---------- PATH ----------
    private fun pathScreen(): View {
        val col = Ui.pageColumn(this)
        col.addView(Ui.largeTitle(this, "مسار التعلم"))
        col.addView(Ui.text(this, "من الصفر (Pre-A1) لحد بداية A2 — بالترتيب اللي المناهج العالمية ماشية بيه.", 14.5f, Ui.MUTED))
        for (unit in Curriculum.units) {
            val done = store.unitDoneCount(unit)
            val c = Ui.card(this)
            val head = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
            val chip = Ui.text(this, unit.level, 13f, android.graphics.Color.WHITE, true).apply {
                background = Ui.chipBg(this@MainActivity, if (unit.level.startsWith("A2")) Ui.ORANGE else Ui.BLUE)
                setPadding(Ui.dp(this@MainActivity, 10), Ui.dp(this@MainActivity, 4), Ui.dp(this@MainActivity, 10), Ui.dp(this@MainActivity, 4))
            }
            head.addView(chip)
            head.addView(Ui.text(this, "  ${unit.titleAr}", 17f, Ui.TEXT, true))
            c.addView(head)
            c.addView(Ui.text(this, "أقدر: ${unit.canDoAr}", 14f, Ui.MUTED))
            c.addView(Ui.progressBar(this, if (unit.lessons.isEmpty()) 0 else done * 100 / unit.lessons.size, Ui.GREEN))
            c.addView(Ui.text(this, "$done من ${unit.lessons.size} دروس", 13f, Ui.MUTED))
            c.setOnClickListener { show(unitScreen(unit), back = { showTab(1) }) }
            col.addView(c)
        }
        return Ui.pageScroll(this, col)
    }

    private fun unitScreen(unit: CourseUnit): View {
        val col = Ui.pageColumn(this)
        col.addView(Ui.largeTitle(this, unit.titleAr))
        col.addView(Ui.text(this, "${unit.level} • أقدر: ${unit.canDoAr}", 14.5f, Ui.MUTED))
        for (lesson in unit.lessons) {
            val done = store.isLessonDone(lesson.id)
            val c = Ui.card(this)
            c.addView(Ui.text(this, (if (done) "✔ " else "") + lesson.titleAr, 16.5f, Ui.TEXT, true))
            c.addView(Ui.text(this, "${lesson.vocab.size} كلمات • ${lesson.mcqs.size + 3} تمارين", 13.5f, Ui.MUTED))
            c.setOnClickListener { openLesson(lesson) }
            col.addView(c)
        }
        val back = Ui.primaryButton(this, "رجوع للمسار", Ui.MUTED) { showTab(1) }
        col.addView(back)
        return Ui.pageScroll(this, col)
    }

    private fun openLesson(lesson: Lesson) {
        show(lessonScreen(lesson), back = {
            val u = store.unitOf(lesson.id)
            if (u != null) show(unitScreen(u), back = { showTab(1) }) else showTab(1)
        })
    }

    // ---------- LESSON PLAYER ----------
    private fun lessonScreen(lesson: Lesson): View {
        val col = Ui.pageColumn(this)
        val unit = store.unitOf(lesson.id)
        col.addView(Ui.largeTitle(this, lesson.titleAr))
        col.addView(Ui.text(this, "${unit?.level ?: ""} • ${unit?.titleAr ?: ""}", 13.5f, Ui.MUTED))

        val explain = Ui.card(this)
        explain.addView(Ui.text(this, "الشرح", 17f, Ui.TEXT, true))
        explain.addView(Ui.text(this, lesson.explainAr, 15.5f, Ui.TEXT))
        col.addView(explain)

        val vocabCard = Ui.card(this)
        vocabCard.addView(Ui.text(this, "كلمات الدرس — اسمع وكرر بصوت عالٍ", 17f, Ui.TEXT, true))
        for (w in lesson.vocab) {
            vocabCard.addView(speakRow(w.en, w.ar))
            vocabCard.addView(Ui.enText(this, "“${w.exampleEn}”", 14f, Ui.MUTED))
            vocabCard.addView(Ui.text(this, w.exampleAr, 13.5f, Ui.MUTED))
        }
        col.addView(vocabCard)

        val exCard = Ui.card(this)
        exCard.addView(Ui.text(this, "جمل أساسية", 17f, Ui.TEXT, true))
        for ((en, ar) in lesson.sentences) exCard.addView(speakRow(en, ar))
        col.addView(exCard)

        col.addView(Ui.sectionTitle(this, "التمارين — جاوب بنفسك قبل ما تشوف الحل"))
        val doneSet = mutableSetOf<Int>()
        val totalExercises = lesson.mcqs.size + 3
        var exIndex = 0
        fun markDone() { doneSet.add(exIndex++) }

        lesson.mcqs.forEach { q -> col.addView(mcqView(q) { markDone() }) }

        // Production: type the English word for the Arabic meaning
        run {
            val target = lesson.vocab.first()
            val card = Ui.card(this)
            card.addView(Ui.text(this, "اكتب بالإنجليزية: «${target.ar}»", 16f, Ui.TEXT, true))
            val input = EditText(this).apply {
                hint = "اكتب الكلمة هنا"
                layoutDirection = View.LAYOUT_DIRECTION_LTR
                textDirection = View.TEXT_DIRECTION_LTR
                textSize = 16f
            }
            card.addView(input)
            val fb = Ui.text(this, "", 14.5f, Ui.MUTED)
            var done = false
            card.addView(Ui.primaryButton(this, "تحقق") {
                if (done) return@primaryButton
                if (AnswerCheck.isCorrect(input.text.toString(), target.en)) {
                    done = true
                    fb.text = "✔ صح! ${target.en} — ${target.exampleEn}"
                    fb.setTextColor(Ui.GREEN)
                    speak(target.en)
                    markDone()
                } else {
                    fb.text = "✘ لسه. راجع الكلمة فوق وحاول تاني — المحاولة نفسها هي اللي بتعلّم."
                    fb.setTextColor(Ui.RED)
                }
            })
            card.addView(fb)
            col.addView(card)
        }

        // Word order building
        run {
            val sentence = lesson.sentences.map { it.first }.firstOrNull { it.split(" ").size in 3..6 } ?: lesson.sentences.first().first
            val tokens = sentence.replace(".", "").split(" ").filter { it.isNotEmpty() }
            val shuffled = tokens.shuffled(kotlin.random.Random(sentence.hashCode()))
            val card = Ui.card(this)
            card.addView(Ui.text(this, "رتّب الكلمات لتكوين الجملة الصحيحة:", 16f, Ui.TEXT, true))
            val built = mutableListOf<String>()
            val builtView = Ui.enText(this, "…", 17f, Ui.BLUE, true)
            val chipsRow = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            val chipButtons = mutableListOf<Button>()
            shuffled.forEach { tok ->
                val b = optionButton(tok, ltr = true)
                b.setOnClickListener {
                    if (tok in built && built.count { it == tok } >= tokens.count { it == tok }) return@setOnClickListener
                    built.add(tok)
                    b.isEnabled = false
                    b.alpha = 0.35f
                    builtView.text = built.joinToString(" ")
                }
                chipButtons.add(b)
                chipsRow.addView(b)
            }
            card.addView(chipsRow)
            card.addView(builtView)
            val fb = Ui.text(this, "", 14.5f, Ui.MUTED)
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            val checkBtn = Ui.chipButton(this, "تحقق من الترتيب") {
                if (AnswerCheck.orderCorrect(built, sentence)) {
                    fb.text = "✔ صح! الجملة: $sentence"
                    fb.setTextColor(Ui.GREEN)
                    speak(sentence)
                    markDone()
                } else {
                    fb.text = "✘ الترتيب مش مظبوط. فكّر: فاعل + فعل + بقية الجملة."
                    fb.setTextColor(Ui.RED)
                }
            }
            val resetBtn = Ui.chipButton(this, "ابدأ من جديد") {
                built.clear()
                builtView.text = "…"
                chipButtons.forEach { it.isEnabled = true; it.alpha = 1f }
            }
            row.addView(checkBtn); row.addView(resetBtn)
            card.addView(row)
            card.addView(fb)
            col.addView(card)
        }

        // Listen & choose
        run {
            val target = lesson.vocab[2 % lesson.vocab.size]
            val distractors = lesson.vocab.filter { it.en != target.en }.take(2)
            val options = (listOf(target) + distractors).shuffled(kotlin.random.Random(target.en.hashCode()))
            val card = Ui.card(this)
            card.addView(Ui.text(this, "اسمع الكلمة واختر معناها:", 16f, Ui.TEXT, true))
            card.addView(Ui.primaryButton(this, "🔊 اسمع الكلمة", Ui.ORANGE) { speak(target.en) })
            val fb = Ui.text(this, "", 14.5f, Ui.MUTED)
            var done = false
            options.forEach { opt ->
                val b = optionButton(opt.ar, ltr = false)
                b.setOnClickListener {
                    if (done) return@setOnClickListener
                    if (opt.en == target.en) {
                        done = true
                        b.background = Ui.chipBg(this, Ui.GREEN)
                        b.setTextColor(android.graphics.Color.WHITE)
                        fb.text = "✔ صح! ${target.en} = ${target.ar}"
                        fb.setTextColor(Ui.GREEN)
                        markDone()
                    } else {
                        b.background = Ui.chipBg(this, Ui.RED)
                        b.setTextColor(android.graphics.Color.WHITE)
                        fb.text = "✘ دي معنى كلمة تانية. اسمع تاني وركز."
                        fb.setTextColor(Ui.RED)
                    }
                }
                card.addView(b)
            }
            card.addView(fb)
            col.addView(card)
        }

        col.addView(Ui.primaryButton(this, "إنهاء الدرس وحفظ الكلمات في المراجعة", Ui.GREEN) {
            if (doneSet.size >= totalExercises) {
                val wasDone = store.isLessonDone(lesson.id)
                store.completeLesson(lesson)
                toast(if (wasDone) "الدرس خلص ✔ (كان مخلّص قبل كده)" else "أحسنت ✔ كلمات الدرس دخلت طابور المراجعة الذكية")
                val u = store.unitOf(lesson.id)
                if (u != null) show(unitScreen(u), back = { showTab(1) }) else showTab(1)
            } else {
                toast("كمّل كل التمارين الأول — فاضل ${totalExercises - doneSet.size}")
            }
        })
        return Ui.pageScroll(this, col)
    }

    // ---------- SRS REVIEW ----------
    private fun reviewScreen(): View {
        val col = Ui.pageColumn(this)
        col.addView(Ui.largeTitle(this, "مراجعة SRS"))
        val holder = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        col.addView(holder)

        fun render() {
            holder.removeAllViews()
            val due = store.dueCards()
            if (store.seenWords().isEmpty()) {
                holder.addView(Ui.card(this).apply {
                    addView(Ui.text(this@MainActivity, "لسه مفيش كروت", 17f, Ui.TEXT, true))
                    addView(Ui.text(this@MainActivity, "خلّص أي درس من المسار وكلماته هتدخل هنا تلقائيًا، وهنراجعها بتوقيتات 1-3-7-14-30 يوم — الطريقة اللي أبحاث الذاكرة بتقول إنها الأقوى للتثبيت.", 14.5f, Ui.MUTED))
                })
                holder.addView(Ui.primaryButton(this, "روح للمسار") { showTab(1) })
                return
            }
            if (due.isEmpty()) {
                holder.addView(Ui.card(this).apply {
                    addView(Ui.text(this@MainActivity, "✔ طابور النهارده فاضي", 17f, Ui.TEXT, true))
                    addView(Ui.text(this@MainActivity, "سلسلتك: ${store.streak()} يوم. كروت متقنة: ${store.masteredCount()} من ${store.seenWords().size}. ارجع بكرة أو خلّص درس جديد.", 14.5f, Ui.MUTED))
                })
                holder.addView(Ui.primaryButton(this, "درس جديد") { showTab(1) })
                return
            }
            val word = due.first()
            holder.addView(Ui.text(this, "مستحق النهارده: ${due.size} كارت • اكتب الكلمة من ذاكرتك قبل ما تبص", 14f, Ui.MUTED))
            val card = Ui.card(this)
            card.addView(Ui.text(this, word.ar, 24f, Ui.TEXT, true).apply { gravity = Gravity.CENTER })
            card.addView(Ui.text(this, "مثال للمساعدة: ${word.exampleAr}", 13.5f, Ui.MUTED).apply { gravity = Gravity.CENTER })
            val input = EditText(this).apply {
                hint = "اكتب الكلمة بالإنجليزية"
                layoutDirection = View.LAYOUT_DIRECTION_LTR
                textDirection = View.TEXT_DIRECTION_LTR
                textSize = 17f
            }
            card.addView(input)
            val fb = Ui.text(this, "", 14.5f, Ui.MUTED)
            card.addView(Ui.primaryButton(this, "تحقق") {
                val ok = AnswerCheck.isCorrect(input.text.toString(), word.en)
                if (ok) {
                    fb.text = "✔ صح! ${word.en}"
                    fb.setTextColor(Ui.GREEN)
                    speak(word.en)
                } else {
                    fb.text = "✘ الصح: ${word.en} — الكارت ده هيرجع بكرة."
                    fb.setTextColor(Ui.RED)
                }
                store.grade(word, ok)
                holder.postDelayed({ render() }, 1100)
            })
            card.addView(Ui.chipButton(this, "مش فاكرها — ورّيني الإجابة") {
                fb.text = "الإجابة: ${word.en} — ${word.exampleEn}"
                fb.setTextColor(Ui.MUTED)
                speak(word.en)
                store.grade(word, false)
                holder.postDelayed({ render() }, 1400)
            })
            card.addView(fb)
            holder.addView(card)
        }
        render()
        return Ui.pageScroll(this, col)
    }

    // ---------- TRAPS ----------
    private var speakFeedback: TextView? = null

    private fun trapsScreen(): View {
        val col = Ui.pageColumn(this)
        col.addView(Ui.largeTitle(this, "فخاخ العرب"))
        col.addView(Ui.text(this, "أخطاء موثقة بحثيًا بيقع فيها العرب بالذات — درّبها لوحدها لحد ما الصح يبقى تلقائي.", 14.5f, Ui.MUTED))

        col.addView(Ui.sectionTitle(this, "فخاخ النطق — أزواج متقاربة"))
        col.addView(Ui.text(this, "اسمع الكلمتين وكرر بصوت عالٍ. الفرق سطر واحد تحت كل زوج.", 13.5f, Ui.MUTED))
        for (pair in Traps.pairs) {
            val c = Ui.card(this)
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            val b1 = Ui.chipButton(this, "🔊 ${pair.a}") { speak(pair.a) }
            val b2 = Ui.chipButton(this, "🔊 ${pair.b}") { speak(pair.b) }
            b1.layoutParams = LinearLayout.LayoutParams(0, Ui.dp(this, 48), 1f)
            b2.layoutParams = LinearLayout.LayoutParams(0, Ui.dp(this, 48), 1f)
            row.addView(b1); row.addView(b2)
            c.addView(row)
            c.addView(Ui.text(this, pair.tipAr, 14f, Ui.MUTED))
            col.addView(c)
        }

        val cluster = Ui.card(this)
        cluster.addView(Ui.text(this, "فخ التجميعات: كلمات بتبدأ بساكنين", 16.5f, Ui.TEXT, true))
        cluster.addView(Ui.text(this, "العربي بيحب يزود كسرة قبل الكلمة (street → «إستريت»). درّب لسانك يبدأ بالساكن على طول — اسمع وكرر:", 14f, Ui.MUTED))
        val crow = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        for (w in Traps.clusterWords) crow.addView(speakRow(w, ""))
        cluster.addView(crow)
        col.addView(cluster)

        col.addView(Ui.sectionTitle(this, "فخاخ القواعد — الغلط والصح"))
        for (t in Traps.grammar) {
            val c = Ui.card(this)
            c.addView(Ui.enText(this, "✘ ${t.wrong}", 15.5f, Ui.RED, true))
            c.addView(Ui.enText(this, "✔ ${t.right}", 15.5f, Ui.GREEN, true))
            c.addView(Ui.text(this, t.whyAr, 14f, Ui.MUTED))
            col.addView(c)
        }

        val speakCard = Ui.card(this)
        speakCard.addView(Ui.text(this, "اتدرب بصوتك", 16.5f, Ui.TEXT, true))
        pendingSpeakTarget = "I think this park is very big"
        speakCard.addView(Ui.enText(this, "Say: $pendingSpeakTarget", 16f, Ui.TEXT, true))
        speakCard.addView(Ui.text(this, "الجملة دي فيها th و p و v — التلات فخاخ الكبار. اضغط وقولها بصوتك.", 14f, Ui.MUTED))
        val sfb = Ui.text(this, "", 14.5f, Ui.MUTED)
        speakFeedback = sfb
        speakCard.addView(sfb)
        speakCard.addView(Ui.primaryButton(this, "🎤 سجّل وقارن", Ui.ORANGE) { startSpeechPractice() })
        col.addView(speakCard)

        return Ui.pageScroll(this, col)
    }

    private fun startSpeechPractice() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            speakFeedback?.text = "التعرف على الصوت مش متاح على الجهاز ده. البديل: اسمع الجملة من زر النطق في الدروس وكررها بصوت عالٍ وقارن بنفسك."
            toast("التعرف على الصوت غير متاح — استخدم التكرار الذاتي")
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            putExtra(RecognizerIntent.EXTRA_PROMPT, pendingSpeakTarget)
        }
        try {
            @Suppress("DEPRECATION")
            startActivityForResult(intent, REQ_SPEECH)
        } catch (e: Exception) {
            speakFeedback?.text = "معرفناش نشغّل الميكروفون. البديل: كرر الجملة بصوت عالٍ بعد سماعها — التكرار بصوتك هو أساس التظليل (Shadowing)."
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQ_SPEECH) {
            val heard = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
            if (heard == null) {
                speakFeedback?.text = "مسمعناش حاجة واضحة — قرّب من الميكروفون وحاول تاني."
                return
            }
            val norm = AnswerCheck.normalize(heard)
            val targetWords = listOf("think", "park", "very")
            val hit = targetWords.count { norm.contains(it) }
            speakFeedback?.text = "سمعناك بتقول: “$heard”\n" +
                if (hit >= 3) "✔ ممتاز — التلات كلمات الفخاخ طلعوا صح!" else "سمعنا $hit من 3 كلمات فخاخ (think / park / very). ركز على لسانك بين سنانك في think، ونفخة الهوا في park، واهتزاز very."
            speakFeedback?.setTextColor(if (hit >= 3) Ui.GREEN else Ui.ORANGE)
        }
    }

    // ---------- PROGRESS ----------
    private fun progressScreen(): View {
        val col = Ui.pageColumn(this)
        col.addView(Ui.largeTitle(this, "تقدّمي"))
        val seen = store.seenWords().size
        val doneLessons = store.completedLessonCount()
        val totalLessons = store.totalLessonCount()

        val head = Ui.card(this)
        head.addView(Ui.text(this, "🔥 سلسلة أيام إنهاء المراجعة: ${store.streak()}", 16.5f, Ui.TEXT, true))
        head.addView(Ui.text(this, "دروس مخلّصة: $doneLessons من $totalLessons • كلمات بدأت تعلمها: $seen • متقنة (مرحلة 3+): ${store.masteredCount()}", 14.5f, Ui.MUTED))
        col.addView(head)

        fun skill(label: String, pct: Int, note: String) {
            val c = Ui.card(this)
            c.addView(Ui.text(this, label, 16f, Ui.TEXT, true))
            c.addView(Ui.progressBar(this, pct, Ui.BLUE))
            c.addView(Ui.text(this, note, 13.5f, Ui.MUTED))
            col.addView(c)
        }
        skill("المفردات", (seen * 100 / 600).coerceAtMost(100), "$seen من ~600 كلمة هدف A1 (ترتيب الكلمات الأكثر استخدامًا)")
        skill("القواعد والجمل", if (totalLessons == 0) 0 else doneLessons * 100 / totalLessons, "$doneLessons درس مخلّص من $totalLessons")
        skill("ذاكرة المراجعة SRS", store.masteryPercent(), "نسبة الكروت اللي وصلت مرحلة إتقان 3+ من ${store.seenWords().size} كارت")
        skill("النطق (تدريب الفخاخ)", if (store.placementTrapsCsv().isEmpty()) 0 else 25, "أكمل تدريبك اليومي في قسم «فخاخ العرب» — زوج جديد كل يوم في جلسة النهارده")

        col.addView(Ui.sectionTitle(this, "تقدّم المستويات (CEFR)"))
        for (level in listOf("Pre-A1", "A1", "A2")) {
            val us = Curriculum.units.filter { it.level == level }
            val tot = us.sumOf { it.lessons.size }
            val dn = us.sumOf { store.unitDoneCount(it) }
            val c = Ui.card(this)
            c.addView(Ui.text(this, "$level — $dn من $tot درس", 15.5f, Ui.TEXT, true))
            c.addView(Ui.progressBar(this, if (tot == 0) 0 else dn * 100 / tot, Ui.GREEN))
            col.addView(c)
        }

        col.addView(Ui.sectionTitle(this, "جمل «أقدر» — اللي حققته فعلًا"))
        for (unit in Curriculum.units) {
            val all = store.unitDoneCount(unit) == unit.lessons.size && unit.lessons.isNotEmpty()
            col.addView(Ui.text(this, (if (all) "✔ " else "○ ") + "${unit.level}: ${unit.canDoAr}", 14.5f, if (all) Ui.GREEN else Ui.MUTED))
        }

        val csv = store.placementTrapsCsv()
        if (csv.isNotEmpty()) {
            col.addView(Ui.sectionTitle(this, "بروفايل فخاخك (من اختبار تحديد المستوى)"))
            csv.split(",").mapNotNull { part ->
                val kv = part.split(":")
                if (kv.size == 2) kv[0] to kv[1] else null
            }.forEach { (tag, n) ->
                col.addView(Ui.text(this, "• ${PlacementData.trapNamesAr[tag] ?: tag}: $n غلطة — درّبها في «فخاخ العرب»", 14.5f, Ui.TEXT))
            }
        }

        col.addView(Ui.primaryButton(this, "إعادة اختبار تحديد المستوى", Ui.ORANGE) {
            show(placementScreen(), back = { showTab(4) })
        })
        col.addView(Ui.text(this, "ملحوظة صادقة: مستويات CEFR هنا تقدير داخلي مبني على منهج التطبيق، مش شهادة رسمية. الشهادات الرسمية (كامبريدج/آيلتس) بتيجي من مراكز اختبار معتمدة.", 12.5f, Ui.MUTED))
        return Ui.pageScroll(this, col)
    }
}
