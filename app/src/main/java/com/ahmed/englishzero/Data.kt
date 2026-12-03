package com.ahmed.englishzero

/**
 * Curriculum data — built from the research report
 * (~/workspace/research_notes/english-learning-app-arabs-research-20261203-1011/report.md
 * §1.3 grammar sequence, §2 Arab traps, §6 curriculum map).
 * All explanations, translations and example sentences are original text
 * written for this app; vocabulary follows the most-common-English (NGSL-style)
 * order. Nothing is copied from Oxford/Cambridge lists.
 */

data class Vocab(val en: String, val ar: String, val exampleEn: String, val exampleAr: String)
data class Mcq(val questionAr: String, val options: List<String>, val correct: Int, val whyAr: String)
data class Lesson(
    val id: String, val titleAr: String, val explainAr: String,
    val vocab: List<Vocab>, val sentences: List<Pair<String, String>>, val mcqs: List<Mcq>
)
data class CourseUnit(val id: String, val level: String, val titleAr: String, val canDoAr: String, val lessons: List<Lesson>)
data class TrapPair(val a: String, val b: String, val tipAr: String)
data class GrammarTrap(val wrong: String, val right: String, val whyAr: String)
data class PlacementQ(
    val questionAr: String, val options: List<String>, val correct: Int,
    val trapTag: String, val band: Int
)

internal fun v(en: String, ar: String, exEn: String, exAr: String) = Vocab(en, ar, exEn, exAr)
internal fun m(q: String, opts: List<String>, c: Int, why: String) = Mcq(q, opts, c, why)
internal fun l(id: String, t: String, ex: String, vocab: List<Vocab>, s: List<Pair<String, String>>, q: List<Mcq>) =
    Lesson(id, t, ex, vocab, s, q)
internal fun u(id: String, lvl: String, t: String, can: String, lessons: List<Lesson>) = CourseUnit(id, lvl, t, can, lessons)

object Curriculum {

    val units: List<CourseUnit> get() = part1 + curriculumPart2 + curriculumPart3

    private val part1: List<CourseUnit> = listOf(

        // ================= Pre-A1 =================
        u("pre-1", "Pre-A1", "قبل ما نبدأ: الحروف والتحيات", "أقدر أقرأ الحروف وأحيّي وأعرّف بنفسي بجملة بسيطة", listOf(
            l("pre-1-1", "الحروف والأصوات",
                "الإنجليزية 26 حرف. المهم مش اسم الحرف، المهم صوته. العربي مفيهوش صوت P ولا V، فهنركز عليهم من أول يوم: حرف P بيطلع مع نفخة هوا (حط إيدك قدام بُقك وحس بالهوا)، وحرف B صوته بيهز الحنجرة من غير نفخة.",
                listOf(
                    v("apple", "تفاحة", "I eat an apple every day.", "باكل تفاحة كل يوم."),
                    v("book", "كتاب", "This is my book.", "ده كتابي."),
                    v("cat", "قطة", "The cat is small.", "القطة صغيرة."),
                    v("dog", "كلب", "I have a dog.", "عندي كلب."),
                    v("egg", "بيضة", "I eat an egg.", "باكل بيضة."),
                    v("pen", "قلم جاف", "I have a pen.", "معايا قلم جاف.")
                ),
                listOf("A B C D E F G" to "أول سبع حروف", "P is for pen." to "حرف P زي كلمة pen (قلم)", "B is for book." to "حرف B زي كلمة book (كتاب)"),
                listOf(
                    m("أي كلمة تبدأ بصوت P؟", listOf("book", "pen", "cat"), 1, "لأن pen بتبدأ بصوت P — نفخة هوا من غير اهتزاز حنجرة."),
                    m("حرف B صوته عامل إزاي؟", listOf("نفخة هوا بس", "اهتزاز في الحنجرة", "صوت صفارة"), 1, "صوت B بيهز الحنجرة — حط إيدك على رقبتك وقول B هتحس بالاهتزاز.")
                )
            ),
            l("pre-1-2", "التحيات والتعارف",
                "أهم جمل هتستخدمها كل يوم. لاحظ: في الإنجليزية لازم تقول الفعل is/am/are — مفيش جملة اسمية من غير فعل زي العربي. «أنا أحمد» بالعربي، لكن بالإنجليزية: I am Ahmed — كلمة am لازم تكون موجودة.",
                listOf(
                    v("hello", "أهلاً / السلام عليكم", "Hello, I am Sara.", "أهلاً، أنا سارة."),
                    v("goodbye", "مع السلامة", "Goodbye, see you tomorrow.", "مع السلامة، أشوفك بكرة."),
                    v("please", "من فضلك", "Water, please.", "مية، من فضلك."),
                    v("thank you", "شكرًا", "Thank you very much.", "شكرًا جدًا."),
                    v("sorry", "آسف", "Sorry, I am late.", "آسف، أنا متأخر."),
                    v("name", "اسم", "My name is Omar.", "اسمي عمر.")
                ),
                listOf("Hello! My name is Ahmed." to "أهلاً! اسمي أحمد.", "I am from Egypt." to "أنا من مصر.", "Nice to meet you." to "سعيد بمقابلتك."),
                listOf(
                    m("إزاي تقول «اسمي كريم»؟", listOf("My name Karim", "My name is Karim", "Name my is Karim"), 1, "لازم is — الإنجليزية مفيهاش جملة من غير فعل."),
                    m("حد ساعدك، تقول إيه؟", listOf("Sorry", "Please", "Thank you"), 2, "Thank you يعني شكرًا — please بتتقال قبل الطلب مش بعده.")
                )
            ),
            l("pre-1-3", "الأرقام والأيام",
                "الأرقام من 1 لـ 10 أساس كل حاجة: الأسعار، الساعة، رقم التليفون. وأيام الأسبوع بتبدأ بحرف كبير دايمًا (Monday) — الإنجليزية فيها حروف كبيرة والصغيرة، والعربي لأ، فخد بالك.",
                listOf(
                    v("one", "واحد", "I have one brother.", "عندي أخ واحد."),
                    v("two", "اتنين", "Two cups of tea, please.", "كوبايتين شاي، من فضلك."),
                    v("three", "تلاتة", "I have three sisters.", "عندي تلات أخوات بنات."),
                    v("five", "خمسة", "It is five pounds.", "ده بخمسة جنيه."),
                    v("ten", "عشرة", "The lesson is at ten.", "الدرس الساعة عشرة."),
                    v("today", "النهارده", "Today is Monday.", "النهارده الاتنين.")
                ),
                listOf("Today is Friday." to "النهارده الجمعة.", "I have two books." to "معايا كتابين.", "See you on Sunday." to "أشوفك يوم الحد."),
                listOf(
                    m("«النهارده التلات» بالإنجليزية؟", listOf("Today is Tuesday.", "Today Tuesday.", "Is today Tuesday."), 0, "لازم is + يوم الأسبوع بيبدأ بحرف كبير: Tuesday."),
                    m("أي رقم يعني «خمسة»؟", listOf("ten", "three", "five"), 2, "five = خمسة. ولاحظ صوت V في أولها — شفايفك العليا تلمس سنانك.")
                )
            ),
            l("pre-1-4", "أصوات بتتلخبط على العرب",
                "تلات أصوات هم أشهر فخاخ النطق للعرب: P بتتقال B (park تبقى bark)، وV بتتقال F (very تبقى ferry)، وصوت th مالوش مقابل في لهجات عربية كتير فبيتقال s أو t. التدريب: لسانك يطلع بين سنانك في th، وسنانك العليا تلمس شفتك السفلى في V.",
                listOf(
                    v("park", "يركن / حديقة", "I park the car here.", "باركن العربية هنا."),
                    v("bark", "ينبح (صوت الكلب)", "Dogs bark at night.", "الكلاب بتنبح بالليل."),
                    v("very", "جدًا", "I am very happy.", "أنا مبسوط جدًا."),
                    v("ferry", "عبّارة (مركب)", "The ferry is big.", "العبّارة كبيرة."),
                    v("think", "يفكر / يعتقد", "I think it is good.", "أعتقد إنه كويس."),
                    v("this", "ده / دي", "This is my phone.", "ده تليفوني.")
                ),
                listOf("I think this is very good." to "أعتقد إن ده كويس جدًا.", "The park is big." to "الحديقة كبيرة."),
                listOf(
                    m("أي كلمة معناها «جدًا»؟", listOf("ferry", "very", "bark"), 1, "very بصوت V — سنانك العليا على شفتك السفلى مع اهتزاز."),
                    m("صوت th في think بيطلع إزاي؟", listOf("لساني بين سناني", "شفايفي مقفولة", "من مناخيري"), 0, "طرف لسانك يطلع بين سنانك وهوا يعدي — مش صوت s خالص.")
                )
            )
        )),

        // ================= A1 =================
        u("a1-1", "A1", "أنا… — فعل الكينونة be", "أقدر أعرّف بنفسي وأوصف الناس والأشياء", listOf(
            l("a1-1-1", "I am / You are",
                "أهم قاعدة في الإنجليزية للعرب: الجملة لازم فيها فعل. «أنا طالب» غلط من غير am. الصيغة: I am, you are, we are, they are. والمختصر I'm و you're بيستخدم في الكلام اليومي أكتر.",
                listOf(
                    v("student", "طالب", "I am a student.", "أنا طالب."),
                    v("teacher", "مدرس", "You are my teacher.", "إنت مدرسي."),
                    v("happy", "سعيد / مبسوط", "We are happy today.", "إحنا مبسوطين النهارده."),
                    v("friend", "صاحب / صديق", "They are my friends.", "دول أصحابي."),
                    v("from", "من (بلد)", "I am from Egypt.", "أنا من مصر."),
                    v("here", "هنا", "You are here now.", "إنت هنا دلوقتي.")
                ),
                listOf("I am a student." to "أنا طالب.", "We are friends." to "إحنا أصحاب.", "Are you happy?" to "إنت مبسوط؟"),
                listOf(
                    m("اختر الصح: «أنا سعيد»", listOf("I happy", "I am happy", "Am I happy"), 1, "الفخ الأشهر: مفيش جملة من غير فعل — I am happy."),
                    m("«هما أصحابي» بالإنجليزية؟", listOf("They are my friends.", "They my friends.", "Are they my friends."), 0, "They are — الفعل are لازم يظهر.")
                )
            ),
            l("a1-1-2", "He is / She is / It is",
                "للمفرد الغائب: he is للراجل، she is للست، it is للحاجة والحيوان. لاحظ: لازم a قبل الشغلانة — He is a doctor مش He is doctor. العربي مفيهوش a، فده فخ متكرر.",
                listOf(
                    v("doctor", "دكتور", "He is a doctor.", "هو دكتور."),
                    v("driver", "سواق", "She is a driver.", "هي سواقة."),
                    v("big", "كبير", "It is a big house.", "ده بيت كبير."),
                    v("small", "صغير", "It is a small cat.", "دي قطة صغيرة."),
                    v("brother", "أخ", "He is my brother.", "هو أخويا."),
                    v("sister", "أخت", "She is my sister.", "هي أختي.")
                ),
                listOf("She is a teacher." to "هي مدرسة.", "It is a small book." to "ده كتاب صغير.", "Is he a doctor?" to "هو دكتور؟"),
                listOf(
                    m("اختر الصح: «هو دكتور»", listOf("He doctor", "He is doctor", "He is a doctor"), 2, "خطوتين: is + a قبل الشغلانة — He is a doctor."),
                    m("«دي عربية كبيرة» — أي ضمير؟", listOf("He is a big car", "It is a big car", "She is a big car"), 1, "الحاجات it — He للراجل وShe للست بس.")
                )
            ),
            l("a1-1-3", "النفي والسؤال مع be",
                "النفي: حط not بعد الفعل (I am not / he is not / they are not). السؤال: بدّل الأماكن — الفعل ييجي الأول: Are you...? / Is she...? والإجابة القصيرة: Yes, I am / No, he isn't.",
                listOf(
                    v("tired", "تعبان", "I am not tired.", "أنا مش تعبان."),
                    v("busy", "مشغول", "He is busy today.", "هو مشغول النهارده."),
                    v("ready", "جاهز", "Are you ready?", "إنت جاهز؟"),
                    v("late", "متأخر", "She is not late.", "هي مش متأخرة."),
                    v("open", "مفتوح", "Is the shop open?", "المحل مفتوح؟"),
                    v("closed", "مقفول", "The shop is closed.", "المحل مقفول.")
                ),
                listOf("I am not busy." to "أنا مش مشغول.", "Is she ready? Yes, she is." to "هي جاهزة؟ أيوه، جاهزة.", "Are they here? No, they aren't." to "هما هنا؟ لا، مش هنا."),
                listOf(
                    m("سؤال: «هي جاهزة؟»", listOf("She is ready?", "Is she ready?", "Ready is she?"), 1, "في السؤال الفعل بييجي قبل الفاعل: Is she ready?"),
                    m("النفي الصح:", listOf("He not is busy", "He is not busy", "He busy not"), 1, "not بتيجي بعد فعل be على طول.")
                )
            )
        )),
        u("a1-2", "A1", "الضمائر وملكيّتي", "أقدر أتكلم عن الحاجات بتاعتي وبتاعة غيري", listOf(
            l("a1-2-1", "ضمائر الفاعل",
                "الضمائر: I أنا، you إنت/إنتي، he هو، she هي، it للحاجة، we إحنا، they هما. وبعدها دايمًا فعل — الضمير لوحده مش جملة.",
                listOf(
                    v("and", "و", "You and I are friends.", "إنت وأنا أصحاب."),
                    v("we", "إحنا", "We are students.", "إحنا طلبة."),
                    v("they", "هما", "They are teachers.", "هما مدرسين."),
                    v("people", "ناس", "The people are happy.", "الناس مبسوطة."),
                    v("man", "راجل", "The man is a doctor.", "الراجل دكتور."),
                    v("woman", "ست", "The woman is a teacher.", "الست مدرسة.")
                ),
                listOf("He and she are friends." to "هو وهي أصحاب.", "We are from Egypt." to "إحنا من مصر."),
                listOf(
                    m("«هما مدرسين» — الضمير؟", listOf("We", "They", "It"), 1, "They للجمع الغائب — هما."),
                    m("أي جملة صح؟", listOf("It are a dog", "It is a dog", "It a dog"), 1, "It is — ولازم الفعل موجود.")
                )
            ),
            l("a1-2-2", "my / your / his / her",
                "صفات الملكية بتيجي قبل الاسم: my book كتابي، your phone تليفونك، his car عربيته (لراجل)، her bag شنطتها (لست). خلي بالك: his وher على حسب صاحب الحاجة مش الحاجة نفسها.",
                listOf(
                    v("phone", "تليفون", "This is my phone.", "ده تليفوني."),
                    v("car", "عربية", "His car is big.", "عربيته كبيرة."),
                    v("bag", "شنطة", "Her bag is small.", "شنطتها صغيرة."),
                    v("house", "بيت", "Our house is here.", "بيتنا هنا."),
                    v("mother", "أم / ماما", "My mother is a teacher.", "مامتي مدرسة."),
                    v("father", "أب / بابا", "His father is a doctor.", "باباه دكتور.")
                ),
                listOf("Your book is here." to "كتابك هنا.", "Her name is Mona." to "اسمها منى.", "Our teacher is happy." to "مدرسنا مبسوط."),
                listOf(
                    m("«عربيته» لو صاحبها راجل:", listOf("her car", "his car", "its car"), 1, "his لما الصاحب راجل، وher لما الصاحب ست."),
                    m("اختر الصح:", listOf("My is phone here", "My phone is here", "Phone my is here"), 1, "صفة الملكية قبل الاسم وبعدين الفعل: My phone is here.")
                )
            ),
            l("a1-2-3", "this / that",
                "this للحاجة القريبة منك (ده/دي)، that للبعيدة (دهاك/ديك). والجمع: these دول القريبين، those دولاك البعاد. في العربي بنقول «ده» للكل، في الإنجليزية المسافة بتفرق.",
                listOf(
                    v("this", "ده (قريب)", "This book is good.", "الكتاب ده كويس."),
                    v("that", "دهاك (بعيد)", "That car is fast.", "العربية ديك سريعة."),
                    v("chair", "كرسي", "This chair is small.", "الكرسي ده صغير."),
                    v("door", "باب", "That door is open.", "الباب دهاك مفتوح."),
                    v("good", "كويس", "This tea is good.", "الشاي ده كويس."),
                    v("new", "جديد", "That phone is new.", "التليفون دهاك جديد.")
                ),
                listOf("This is my chair." to "ده كرسيّ.", "That is her bag." to "ديك شنطتها."),
                listOf(
                    m("حاجة في إيدك، تقول:", listOf("That is my book", "This is my book", "Those is my book"), 1, "this للقريب منك."),
                    m("«دولاك كتبي» (بعاد عنك):", listOf("These are my books", "Those are my books", "That are my books"), 1, "those لجمع البعيد + are.")
                )
            )
        )),
        u("a1-3", "A1", "العيلة و's الملكية", "أقدر أعرّف بعيلتي وأقول الحاجة بتاعة مين", listOf(
            l("a1-3-1", "أفراد العيلة",
                "كلمات العيلة من أكتر الكلمات استخدامًا. لاحظ: brother أخ، sister أخت، parents الأب والأم، children الأولاد (جمع child).",
                listOf(
                    v("family", "عيلة", "My family is big.", "عيلتي كبيرة."),
                    v("child", "طفل", "The child is happy.", "الطفل مبسوط."),
                    v("children", "أطفال / أولاد", "The children are here.", "الأولاد هنا."),
                    v("wife", "زوجة / مرات", "His wife is a doctor.", "مراته دكتورة."),
                    v("husband", "زوج / جوز", "Her husband is a teacher.", "جوزها مدرس."),
                    v("baby", "بيبي / رضيع", "The baby is small.", "البيبي صغير.")
                ),
                listOf("I have two brothers and one sister." to "عندي أخوين وأخت واحدة.", "My family is from Cairo." to "عيلتي من القاهرة."),
                listOf(
                    m("جمع child إيه؟", listOf("childs", "children", "childes"), 1, "children جمع شاذ — بيتعلم بالحفظ."),
                    m("«مراته دكتورة»:", listOf("His wife is a doctor.", "Her wife is a doctor.", "His wife a doctor."), 0, "his لأن الصاحب راجل + is + a.")
                )
            ),
            l("a1-3-2", "‏'s بتاعة مين",
                "عشان تقول «كتاب أحمد» حط 's بعد اسم الصاحب: Ahmed's book. الترتيب عكس العربي: الصاحب الأول وبعده الحاجة. ولو الصاحب جمع بينتهي بـ s، حط فاصلة بس: my parents' house.",
                listOf(
                    v("room", "أوضة", "Ahmed's room is big.", "أوضة أحمد كبيرة."),
                    v("key", "مفتاح", "This is Sara's key.", "ده مفتاح سارة."),
                    v("friend's", "بتاع صاحبي", "My friend's car is new.", "عربية صاحبي جديدة."),
                    v("today's", "بتاع النهارده", "Today's lesson is easy.", "درس النهارده سهل."),
                    v("easy", "سهل", "This lesson is easy.", "الدرس ده سهل."),
                    v("difficult", "صعب", "That test is difficult.", "الامتحان دهاك صعب.")
                ),
                listOf("Mona's bag is here." to "شنطة منى هنا.", "My brother's phone is new." to "تليفون أخويا جديد."),
                listOf(
                    m("«قلم كريم» بالإنجليزية؟", listOf("Karim pen's", "Karim's pen", "Pen Karim's"), 1, "الصاحب + 's + الحاجة: Karim's pen — عكس ترتيب العربي."),
                    m("أي جملة صح؟", listOf("Sara bag is here", "Sara's bag is here", "Bag Sara's is here"), 1, "لازم 's على اسم الصاحب.")
                )
            ),
            l("a1-3-3", "وصف العيلة",
                "هنركب كل اللي فات: ضمائر + be + ملكية. الصفة في الإنجليزية بتيجي قبل الاسم: a big family مش family big — ده فخ ترتيب عربي مشهور.",
                listOf(
                    v("old", "كبير في السن / قديم", "My father is old.", "بابا كبير في السن."),
                    v("young", "شاب / صغير في السن", "Her sister is young.", "أختها شابة."),
                    v("kind", "طيب", "My mother is kind.", "مامتي طيبة."),
                    v("tall", "طويل", "He is a tall man.", "هو راجل طويل."),
                    v("short", "قصير", "She is a short woman.", "هي ست قصيرة."),
                    v("strong", "قوي", "My brother is strong.", "أخويا قوي.")
                ),
                listOf("He is a tall man." to "هو راجل طويل.", "She is a kind woman." to "هي ست طيبة."),
                listOf(
                    m("اختر الصح: «عربية حمرا كبيرة»", listOf("a car red big", "a big red car", "a red car big"), 1, "الصفة قبل الاسم دايمًا في الإنجليزية — عكس العربي."),
                    m("«أخويا قوي»:", listOf("My brother strong", "My brother is strong", "Brother my is strong"), 1, "is لازم تظهر + my قبل الاسم.")
                )
            )
        )),
        u("a1-4", "A1", "الأرقام الكبيرة والساعة", "أقدر أقول الساعة كام وأتعامل بالأرقام", listOf(
            l("a1-4-1", "من 11 لـ 100",
                "الأرقام الكبيرة سهلة: twenty عشرين، thirty تلاتين... والمئات hundred. خد بالك من الفرق بين thirteen (13) وthirty (30) — النطق والشدة بيفرقوا.",
                listOf(
                    v("twenty", "عشرين", "I am twenty years old.", "عمري عشرين سنة."),
                    v("thirty", "تلاتين", "He is thirty.", "هو عنده تلاتين سنة."),
                    v("fifty", "خمسين", "It is fifty pounds.", "ده بخمسين جنيه."),
                    v("hundred", "مية", "One hundred people are here.", "فيه مية شخص هنا."),
                    v("money", "فلوس", "I have money.", "معايا فلوس."),
                    v("pound", "جنيه", "It is ten pounds.", "ده بعشرة جنيه.")
                ),
                listOf("She is twenty-five years old." to "عمرها 25 سنة.", "The book is thirty pounds." to "الكتاب بتلاتين جنيه."),
                listOf(
                    m("العمر بيتقال إزاي؟", listOf("I have twenty years", "I am twenty years old", "I twenty years"), 1, "فخ عربي: العمر مع be مش have — I am twenty years old."),
                    m("«مية» بالإنجليزية؟", listOf("hundred", "thirty", "fifty"), 0, "hundred = 100.")
                )
            ),
            l("a1-4-2", "الساعة كام؟",
                "الساعة: It's + الرقم + o'clock للساعة بالظبط. ونص ساعة: half past. اسأل: What time is it? لاحظ It's = It is مختصرة.",
                listOf(
                    v("time", "وقت / الساعة", "What time is it?", "الساعة كام؟"),
                    v("o'clock", "بالظبط (للساعة)", "It is three o'clock.", "الساعة تلاتة بالظبط."),
                    v("morning", "الصبح", "I study in the morning.", "بذاكر الصبح."),
                    v("night", "الليل", "I sleep at night.", "بنام بالليل."),
                    v("now", "دلوقتي", "It is ten now.", "الساعة عشرة دلوقتي."),
                    v("day", "يوم", "It is a good day.", "ده يوم حلو.")
                ),
                listOf("What time is it? It is seven o'clock." to "الساعة كام؟ الساعة سبعة بالظبط.", "The lesson is at nine." to "الدرس الساعة تسعة."),
                listOf(
                    m("«الساعة أربعة بالظبط»:", listOf("It is four o'clock.", "It four o'clock.", "Is it four o'clock."), 0, "It is + الرقم + o'clock."),
                    m("تسأل عن الساعة إزاي؟", listOf("What is time?", "What time is it?", "How time is it?"), 1, "الصيغة الثابتة: What time is it?")
                )
            ),
            l("a1-4-3", "أيام الأسبوع والشهور",
                "أيام الأسبوع وشهور السنة بحرف كبير دايمًا، وقبل اليوم بنستخدم on: on Monday. وقبل الشهر in: in June. دي حروف جر ثابتة هتقابلك كتير.",
                listOf(
                    v("Monday", "الاتنين", "The lesson is on Monday.", "الدرس يوم الاتنين."),
                    v("Friday", "الجمعة", "We rest on Friday.", "بنريح يوم الجمعة."),
                    v("week", "أسبوع", "I study every week.", "بذاكر كل أسبوع."),
                    v("month", "شهر", "June is a hot month.", "يونيو شهر حر."),
                    v("year", "سنة", "This year is good.", "السنة دي كويسة."),
                    v("birthday", "عيد ميلاد", "My birthday is in May.", "عيد ميلادي في مايو.")
                ),
                listOf("See you on Wednesday." to "أشوفك يوم الأربع.", "My birthday is in January." to "عيد ميلادي في يناير."),
                listOf(
                    m("قبل اليوم بنقول:", listOf("in Monday", "on Monday", "at Monday"), 1, "on مع الأيام، in مع الشهور والسنين."),
                    m("أي واحدة بحرف كبير صح؟", listOf("on monday", "on Monday", "on MONDAY"), 1, "أيام الأسبوع والشهور بتبدأ بحرف كبير — بس مش كلها كبيرة.")
                )
            )
        ))
    )
}
