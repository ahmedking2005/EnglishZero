package com.ahmed.englishzero

/** Curriculum part 3: A1 units 10–12 + A2 units 1–3, traps, placement. */
internal val curriculumPart3: List<CourseUnit> = listOf(
    u("a1-10", "A1", "التسوق والمقارنة", "أقدر أشتري وأقارن بين الحاجات", listOf(
        l("a1-10-1", "في المحل",
            "أسئلة المحلات الثابتة: How much is it? (بكام؟) للمفرد و How much are they? للجمع. وجرب: Can I try it? (ممكن أجرّبه؟).",
            listOf(
                v("shop", "محل", "The shop is open.", "المحل مفتوح."),
                v("buy", "يشتري", "I want to buy a shirt.", "عايز أشتري قميص."),
                v("price", "سعر", "The price is good.", "السعر كويس."),
                v("cheap", "رخيص", "This bag is cheap.", "الشنطة دي رخيصة."),
                v("expensive", "غالي", "That phone is expensive.", "التليفون دهاك غالي."),
                v("shirt", "قميص", "I like this shirt.", "عاجبني القميص ده.")
            ),
            listOf("How much is this shirt?" to "القميص ده بكام؟", "It's cheap. I want to buy it." to "ده رخيص. عايز أشتريه."),
            listOf(
                m("تسأل عن سعر حاجة واحدة:", listOf("How much is it?", "How much are it?", "How many is it?"), 0, "is للمفرد — و much للسعر، many للعدد."),
                m("«التليفون ده غالي»:", listOf("This phone expensive", "This phone is expensive", "Phone this is expensive"), 1, "is + الصفة قبل... لا، الصفة بعد is هنا لأنها خبر.")
            )
        ),
        l("a1-10-2", "أكبر وأحسن: المقارنة",
            "المقارنة: صفة قصيرة + er + than — bigger than. والطويلة: more + صفة + than. وشواذ مهمة: good → better، bad → worse. ومتنساش than.",
            listOf(
                v("bigger", "أكبر", "My house is bigger than yours.", "بيتي أكبر من بيتك."),
                v("smaller", "أصغر", "This bag is smaller.", "الشنطة دي أصغر."),
                v("better", "أحسن", "Tea is better than coffee.", "الشاي أحسن من القهوة."),
                v("faster", "أسرع", "The car is faster than the bus.", "العربية أسرع من الأتوبيس."),
                v("than", "من (للمقارنة)", "I am taller than my brother.", "أنا أطول من أخويا."),
                v("more", "أكتر", "This is more expensive.", "ده أغلى.")
            ),
            listOf("Cairo is bigger than my town." to "القاهرة أكبر من بلدي.", "He is faster than me." to "هو أسرع مني."),
            listOf(
                m("اختر الصح:", listOf("My car is more big than yours", "My car is bigger than yours", "My car is bigger yours"), 1, "صفة قصيرة → er + than، من غير more."),
                m("مقارنة good إيه؟", listOf("gooder", "more good", "better"), 2, "better شاذة وبتتقال كل يوم — احفظها.")
            )
        ),
        l("a1-10-3", "اللبس والألوان",
            "الألوان صفات بتيجي قبل الاسم: a red shirt. و«لابس» في الإنجليزية فعل مستمر: I am wearing... مش «أنا لابس» بجملة اسمية.",
            listOf(
                v("red", "أحمر", "I like the red shirt.", "عاجبني القميص الأحمر."),
                v("blue", "أزرق", "She is wearing a blue dress.", "هي لابسة فستان أزرق."),
                v("dress", "فستان", "That dress is beautiful.", "الفستان دهاك جميل."),
                v("shoes", "جزمة / أحذية", "My shoes are new.", "جزمتي جديدة."),
                v("wear", "يلبس", "He is wearing a black shirt.", "هو لابس قميص أسود."),
                v("black", "أسود", "I want the black bag.", "عايز الشنطة السودة.")
            ),
            listOf("She is wearing a beautiful red dress." to "هي لابسة فستان أحمر جميل."),
            listOf(
                m("اختر الصح: «قميص أحمر»", listOf("a shirt red", "a red shirt", "red a shirt"), 1, "الصفة قبل الاسم — عكس العربي تمامًا."),
                m("«هو لابس قميص أسود»:", listOf("He is wearing a black shirt.", "He wearing a black shirt.", "He is wear a black shirt."), 0, "is + wearing.")
            )
        )
    )),
    u("a1-11", "A1", "حوالين المدينة: الأوامر والاتجاهات", "أقدر أسأل عن الطريق وأدي اتجاهات", listOf(
        l("a1-11-1", "الأوامر والطلبات",
            "الأمر: الفعل لوحده — Open the door. والنفي: Don't... و«لازم/ممنوع» هناخدها بعدين. الأمر المباشر ممكن يبان قليل الذوق، فناعمه بـ please أو Can you.",
            listOf(
                v("stop", "يقف / قف", "Stop here, please.", "قف هنا، من فضلك."),
                v("turn", "يلف", "Turn left.", "لف شمال."),
                v("left", "شمال", "The bank is on the left.", "البنك على الشمال."),
                v("right", "يمين", "Turn right here.", "لف يمين هنا."),
                v("straight", "على طول / دغري", "Go straight.", "امشِ على طول."),
                v("near", "قريب", "The shop is near here.", "المحل قريب من هنا.")
            ),
            listOf("Go straight and turn left." to "امشِ على طول ولف شمال.", "Don't stop here." to "متقفش هنا."),
            listOf(
                m("أمر مؤدب:", listOf("Open window!", "Open the window, please.", "You open window!"), 1, "please بتخلي الأمر مؤدب."),
                m("نفي الأمر «متفتحش الباب»:", listOf("Not open the door", "Don't open the door", "No open the door"), 1, "Don't + فعل — هي صيغة نفي الأمر.")
            )
        ),
        l("a1-11-2", "أسأل عن مكان",
            "اسأل: Where is the...? والإجابة بـ it's + حرف جر. وكلمة excuse me قبل أي سؤال لحد غريب — «لو سمحت».",
            listOf(
                v("where", "فين", "Where is the bank?", "البنك فين؟"),
                v("bank", "بنك", "The bank is near the station.", "البنك جنب المحطة."),
                v("station", "محطة", "Where is the station?", "المحطة فين؟"),
                v("hospital", "مستشفى", "The hospital is on the right.", "المستشفى على اليمين."),
                v("street", "شارع", "This street is long.", "الشارع ده طويل."),
                v("far", "بعيد", "Is it far from here?", "هو بعيد من هنا؟")
            ),
            listOf("Excuse me, where is the station?" to "لو سمحت، المحطة فين؟", "It's near here, on the left." to "هي قريبة من هنا، على الشمال."),
            listOf(
                m("تسأل غريب عن البنك:", listOf("Where bank?", "Excuse me, where is the bank?", "Bank where is?"), 1, "Excuse me + جملة سؤال كاملة."),
                m("street بتتنطق إزاي؟", listOf("istireet — بحط كسرة قبلها", "street — ببدأ بالحروف الساكنة على طول", "sitreet"), 1, "فخ التجميعات: متزودش صوت قبل الكلمة — درّب لسانك يبدأ بـ str على طول.")
            )
        ),
        l("a1-11-3", "وسائل المواصلات",
            "بنركب بـ by: by bus, by car, by train — من غير the ومن غير حرف جر تاني. وبنمشي on foot (على رجلينا — استثناء).",
            listOf(
                v("bus", "أتوبيس", "I go to work by bus.", "بروح الشغل بالأوتوبيس."),
                v("train", "قطر", "The train is fast.", "القطر سريع."),
                v("taxi", "تاكسي", "I go by taxi.", "بروح بالتاكسي."),
                v("by", "بـ (وسيلة)", "She goes by car.", "هي بتروح بالعربية."),
                v("walk", "يمشي", "I walk to school.", "بمشي للمدرسة."),
                v("arrive", "يوصل", "We arrive at nine.", "بنوصل الساعة تسعة.")
            ),
            listOf("He goes to work by train." to "هو بيروح الشغل بالقطر."),
            listOf(
                m("اختر الصح:", listOf("I go by the bus", "I go by bus", "I go with bus"), 1, "by + وسيلة من غير the."),
                m("«بروح مشي»:", listOf("I go by foot", "I go on foot", "I go with foot"), 1, "on foot استثناء ثابت.")
            )
        )
    )),
    u("a1-12", "A1", "مراجعة A1 واختبار «أقدر»", "أقدر أجتاز اختبار A1 الأساسي", listOf(
        l("a1-12-1", "مراجعة be والأزمنة",
            "مراجعة سريعة: be للوصف والهوية، المضارع البسيط للعادات، والمستمر للحظة. التلاتة بيغطوا 80% من كلام المبتدئ اليومي.",
            listOf(
                v("review", "مراجعة", "I review my lessons.", "براجع دروسي."),
                v("remember", "يفتكر", "I remember the words.", "بفتكر الكلمات."),
                v("understand", "يفهم", "I understand now.", "أنا فاهم دلوقتي."),
                v("question", "سؤال", "I have a question.", "عندي سؤال."),
                v("answer", "إجابة / يجاوب", "I know the answer.", "أنا عارف الإجابة."),
                v("practice", "يتدرب", "I practice every day.", "بتدرب كل يوم.")
            ),
            listOf("I am a student. I study every day. Now I am practicing." to "أنا طالب. بذاكر كل يوم. ودلوقتي بتدرب."),
            listOf(
                m("أي جملة بتوصف عادة؟", listOf("I am studying now", "I study every Friday", "I am study now"), 1, "every Friday = عادة = مضارع بسيط."),
                m("أكمل: She ___ a doctor and she ___ in a hospital.", listOf("is / works", "is / work", "are / works"), 0, "is للوصف + works بـ s للعادة.")
            )
        ),
        l("a1-12-2", "اختبار أقدر A1",
            "ده درس الاختبار: أسئلة من كل وحدات A1. لو جاوبت أغلبها صح، إنت جاهز لـ A2. لو غلطت في نوع معين، ارجع لوحدته — التطبيق هيقولك فخاخك في صفحة التقدم.",
            listOf(
                v("test", "اختبار", "This is a test.", "ده اختبار."),
                v("ready", "جاهز", "I am ready.", "أنا جاهز."),
                v("finish", "يخلص", "I finish the lesson.", "بخلص الدرس."),
                v("start", "يبدأ", "We start now.", "هنبدأ دلوقتي."),
                v("learn", "يتعلم", "I learn English.", "بتعلم إنجليزي."),
                v("know", "يعرف", "I know this word.", "أنا عارف الكلمة دي.")
            ),
            listOf("I can speak about my family and my day." to "أقدر أتكلم عن عيلتي ويومي."),
            listOf(
                m("اختر الصح:", listOf("He don't like tea and he is drink coffee now", "He doesn't like tea and he is drinking coffee now", "He doesn't likes tea and he drinking coffee now"), 1, "doesn't + فعل أصلي، و is + drinking للحظة."),
                m("اختر الصح:", listOf("There are a book on the table", "There is a book on the table", "There is books on the table"), 1, "مفرد (a book) → there is.")
            )
        )
    )),
    // ================= A2 (first 3 units) =================
    u("a2-1", "A2", "حكايات الماضي: past simple", "أقدر أحكي اللي حصل امبارح وعن يومي اللي فات", listOf(
        l("a2-1-1", "was / were",
            "ماضي be: I/he/she/it was و you/we/they were. النفي wasn't/weren't. دي أول خطوة في الماضي وكانت مستخدمة في 50% من حكايات الماضي.",
            listOf(
                v("was", "كان (للمفرد)", "I was at home yesterday.", "كنت في البيت امبارح."),
                v("were", "كانوا / كنت", "They were happy.", "هما كانوا مبسوطين."),
                v("yesterday", "امبارح", "Yesterday was Friday.", "امبارح كان الجمعة."),
                v("last night", "الليلة اللي فاتت", "I was tired last night.", "كنت تعبان الليلة اللي فاتت."),
                v("ago", "من (مدة فاتت)", "I was there two days ago.", "كنت هناك من يومين."),
                v("born", "اتولد", "I was born in Cairo.", "اتولدت في القاهرة.")
            ),
            listOf("We were at the park yesterday." to "كنا في الحديقة امبارح.", "She wasn't at work last night." to "هي ماكانتش في الشغل الليلة اللي فاتت."),
            listOf(
                m("اختر الصح:", listOf("They was happy", "They were happy", "They are happy yesterday"), 1, "they + were في الماضي."),
                m("«كنت تعبان امبارح»:", listOf("I am tired yesterday", "I was tired yesterday", "I were tired yesterday"), 1, "I + was.")
            )
        ),
        l("a2-1-2", "الأفعال المنتظمة والشاذة",
            "الماضي المنتظم: فعل + ed (worked, watched, studied — لاحظ study → studied). والشاذ بيتعلم بالحفظ وأهمه: go→went, see→saw, eat→ate, have→had, come→came, take→took.",
            listOf(
                v("went", "راح (ماضي go)", "I went to work yesterday.", "روحت الشغل امبارح."),
                v("saw", "شاف (ماضي see)", "I saw a good film.", "شفت فيلم حلو."),
                v("ate", "أكل (ماضي eat)", "We ate fish.", "أكلنا سمك."),
                v("had", "كان عنده (ماضي have)", "I had a busy day.", "كان يومي مشغول."),
                v("worked", "اشتغل (ماضي)", "She worked yesterday.", "هي اشتغلت امبارح."),
                v("watched", "اتفرج (ماضي)", "We watched a film.", "اتفرجنا على فيلم.")
            ),
            listOf("Yesterday I went to the market and bought bread." to "امبارح روحت السوق واشتريت عيش."),
            listOf(
                m("ماضي go إيه؟", listOf("goed", "went", "gone to"), 1, "went شاذ — و«goed» غلطة مشهورة."),
                m("اختر الصح:", listOf("I saw a film yesterday", "I see a film yesterday", "I am saw a film yesterday"), 0, "yesterday = ماضي بسيط من غير مساعد.")
            )
        ),
        l("a2-1-3", "سؤال ونفي الماضي: did",
            "سؤال الماضي: Did you...? + فعل أصلي (مش ماضي!) — Did you go? مش Did you went. والنفي: didn't + فعل أصلي. الـ did شايلة الماضي لوحدها.",
            listOf(
                v("did", "فعل (مساعد الماضي)", "Did you sleep well?", "نمت كويس؟"),
                v("bought", "اشترى (ماضي buy)", "I bought a new phone.", "اشتريت تليفون جديد."),
                v("came", "جه (ماضي come)", "He came yesterday.", "هو جه امبارح."),
                v("took", "أخد (ماضي take)", "I took the bus.", "أخدت الأوتوبيس."),
                v("gave", "ادى (ماضي give)", "She gave me a book.", "هي ادتني كتاب."),
                v("met", "قابل (ماضي meet)", "We met our friends.", "قابلنا أصحابنا.")
            ),
            listOf("Did you watch the film? No, I didn't." to "اتفرجت على الفيلم؟ لا، متفرجتش."),
            listOf(
                m("اختر الصح:", listOf("Did you went home?", "Did you go home?", "Do you went home?"), 1, "بعد Did الفعل بيرجع أصلي — الماضي في did نفسها."),
                m("نفي: «أنا مشفتش الفيلم»", listOf("I didn't saw the film", "I didn't see the film", "I don't saw the film"), 1, "didn't + see أصلية.")
            )
        )
    )),
    u("a2-2", "A2", "خططي: going to و will", "أقدر أتكلم عن خططي وتنبؤاتي", listOf(
        l("a2-2-1", "going to للخطط",
            "خطة مقررة من قبل: am/is/are going to + فعل. I'm going to study tonight (ناوي أذاكر الليلة). دي للخطط الحقيقية مش الكلام العابر.",
            listOf(
                v("going to", "ناوي / هيـ (للمستقبل)", "I am going to travel.", "أنا ناوي أسافر."),
                v("travel", "يسافر", "We are going to travel in June.", "هنسافر في يونيو."),
                v("visit", "يزور", "She is going to visit her family.", "هي هتزور عيلتها."),
                v("plan", "خطة", "This is my plan.", "دي خطتي."),
                v("tomorrow", "بكرة", "I am going to work tomorrow.", "هشتغل بكرة."),
                v("next week", "الأسبوع الجاي", "We are going to start next week.", "هنبدأ الأسبوع الجاي.")
            ),
            listOf("I'm going to learn English this year." to "ناوي أتعلم إنجليزي السنة دي."),
            listOf(
                m("اختر الصح:", listOf("I going to study", "I am going to study", "I am going study"), 1, "going to محتاجة be قبلها."),
                m("«هما هيسافروا بكرة» (خطة):", listOf("They are going to travel tomorrow.", "They travels tomorrow.", "They going travel tomorrow."), 0, "are going to + فعل.")
            )
        ),
        l("a2-2-2", "will للقرار السريع والوعد",
            "will بتتقال لقرار اتاخد لحظة الكلام (I'll help you — هساعدك، لسه مقرر دلوقتي) وللوعود والتنبؤ العام. المختصر 'll. الفرق عن going to: دي لحظية، ودي مخططة.",
            listOf(
                v("will", "سوف / هـ", "I will help you.", "هساعدك."),
                v("help", "يساعد", "He will help us.", "هو هيساعدنا."),
                v("call", "يتصل / ينادي", "I will call you tomorrow.", "هتصل بيك بكرة."),
                v("promise", "وعد / يوعد", "I promise I will come.", "بوعدك إني هاجي."),
                v("maybe", "يمكن", "Maybe it will rain.", "يمكن تمطر."),
                v("hope", "يأمل / أتمنى", "I hope you will come.", "أتمنى تيجي.")
            ),
            listOf("Don't worry, I'll help you." to "متقلقش، هساعدك."),
            listOf(
                m("صاحبك شايل حاجات تقيلة، تقول فورًا:", listOf("I help you (قرار لحظي غلط صياغيًا)", "I'll help you.", "I am help you."), 1, "قرار لحظة الكلام → will / 'll."),
                m("اختر الصح:", listOf("I will to call you", "I will call you", "I will calling you"), 1, "بعد will الفعل أصلي من غير to.")
            )
        ),
        l("a2-2-3", "أسئلة المستقبل",
            "اسأل: Are you going to...? للخطط و Will you...? للطلبات والتنبؤ. واتكلم عن أسبوعك الجاي كله بجمل بسيطة.",
            listOf(
                v("future", "المستقبل", "I think about the future.", "بفكر في المستقبل."),
                v("soon", "قريب", "I will finish soon.", "هخلص قريب."),
                v("later", "بعدين", "See you later.", "أشوفك بعدين."),
                v("tonight", "الليلة", "We are going to watch a film tonight.", "هنتفرج على فيلم الليلة."),
                v("weekend", "الويك إند", "What are you going to do this weekend?", "هتعمل إيه الويك إند ده؟"),
                v("do", "يعمل", "What will you do?", "هتعمل إيه؟")
            ),
            listOf("Are you going to study tonight? Yes, I am." to "هتذاكر الليلة؟ أيوه، هذاكر."),
            listOf(
                m("سؤال عن خطة:", listOf("Are you going to come tomorrow?", "You are going to come tomorrow?", "Do you going to come tomorrow?"), 0, "Are + فاعل + going to."),
                m("اختر الصح:", listOf("Will you helps me?", "Will you help me?", "Will you to help me?"), 1, "Will you + فعل أصلي = طلب مؤدب.")
            )
        )
    )),
    u("a2-3", "A2", "تجاربي: present perfect بداية", "أقدر أتكلم عن تجارب عملتها في حياتي", listOf(
        l("a2-3-1", "have / has + التصريف التالت",
            "لتجربة في الحياة من غير وقت محدد: have/has + التصريف التالت (been, seen, eaten). I have been to Alexandria. لو قلت وقت محدد (yesterday) ارجع للماضي البسيط — ده الفرق اللي بيتلخبط فيه العرب لأن العربي مفيهوش الزمن ده أصلًا.",
            listOf(
                v("been", "كان / راح (تصريف been)", "I have been to Luxor.", "أنا روحت الأقصر (قبل كده)."),
                v("seen", "شاف (تصريف seen)", "I have seen this film.", "أنا شفت الفيلم ده قبل كده."),
                v("eaten", "أكل (تصريف eaten)", "I have eaten sushi.", "أنا أكلت سوشي قبل كده."),
                v("ever", "قبل كده / في حياتك", "Have you ever been to Aswan?", "روحت أسوان قبل كده في حياتك؟"),
                v("never", "عمري ما", "I have never seen snow.", "عمري ما شفت تلج."),
                v("already", "خلاص / بالفعل", "I have already finished.", "أنا خلصت خلاص.")
            ),
            listOf("Have you ever eaten Italian food?" to "أكلت أكل إيطالي قبل كده؟"),
            listOf(
                m("اختر الصح:", listOf("I have been to Alexandria yesterday", "I went to Alexandria yesterday", "I have go to Alexandria yesterday"), 1, "yesterday وقت محدد → ماضي بسيط. الـ perfect للتجارب من غير وقت."),
                m("«عمري ما شفت البحر»:", listOf("I never see the sea", "I have never seen the sea", "I am never seen the sea"), 1, "have never + تصريف تالت.")
            )
        ),
        l("a2-3-2", "just و yet ونتائج دلوقتي",
            "just = لسه حالًا (I have just finished). yet في السؤال والنفي عن حاجة متوقعة (Have you finished yet? / I haven't finished yet). الزمن ده بيربط الماضي بنتيجة في الحاضر.",
            listOf(
                v("just", "لسه حالًا", "I have just arrived.", "أنا وصلت لسه حالًا."),
                v("yet", "لسه (في السؤال والنفي)", "Have you eaten yet?", "أكلت ولا لسه؟"),
                v("finished", "خلّص", "I have finished my work.", "خلصت شغلي."),
                v("arrived", "وصل", "She has just arrived.", "هي وصلت لسه حالًا."),
                v("lost", "ضيّع / خسر", "I have lost my keys.", "ضيعت مفاتيحي (ولسه مش لاقيها)."),
                v("broken", "كسر / مكسور", "He has broken his phone.", "هو كسر تليفونه.")
            ),
            listOf("I have lost my keys. I can't open the door." to "ضيعت مفاتيحي. مش قادر أفتح الباب (نتيجة في الحاضر)."),
            listOf(
                m("اختر الصح:", listOf("I have just finish", "I have just finished", "I just have finish"), 1, "have + تصريف تالت finished."),
                m("«إنت خلصت ولا لسه؟»:", listOf("Have you finished yet?", "Did you finished yet?", "Have you finish yesterday?"), 0, "yet مع present perfect في السؤال.")
            )
        ),
        l("a2-3-3", "Perfect ولا Past؟",
            "القاعدة الذهبية: وقت محدد في الماضي (yesterday, last week, in 2020) → past simple. تجربة/نتيجة من غير وقت → present perfect. درّب نفسك على الزوج ده لحد ما يبقى تلقائي.",
            listOf(
                v("visited", "زار", "I visited Luxor in 2022.", "زورت الأقصر في 2022 (وقت محدد)."),
                v("lived", "عاش / سكن", "I have lived here for years.", "أنا ساكن هنا من سنين (ولسه ساكن)."),
                v("worked", "اشتغل", "She has worked here since 2020.", "هي شغالة هنا من 2020 (ولسه)."),
                v("since", "من (نقطة بداية)", "I have studied since Monday.", "بذاكر من يوم الاتنين."),
                v("for", "لمدة", "I have lived here for five years.", "ساكن هنا من خمس سنين (مدة)."),
                v("met", "قابل", "I have met him before.", "قابلته قبل كده.")
            ),
            listOf("I have lived in Cairo for ten years. I moved here in 2015." to "ساكن في القاهرة من عشر سنين (perfect). انتقلت هنا في 2015 (past — وقت محدد)."),
            listOf(
                m("اختر الصح:", listOf("I have seen him two days ago", "I saw him two days ago", "I have see him two days ago"), 1, "ago وقت محدد → past simple."),
                m("since ولا for؟ «___ 2020»", listOf("for", "since", "from"), 1, "since مع نقطة بداية، for مع مدة.")
            )
        )
    ))
)

/** Pronunciation minimal pairs for «فخاخ العرب» (report §2.1). */
object Traps {
    val pairs: List<TrapPair> = listOf(
        TrapPair("park", "bark", "P نفخة هوا (ورقة قدام بقك هتطير)، B اهتزاز حنجرة من غير هوا."),
        TrapPair("pen", "Ben", "نفس الفرق: pen بـ P الهوائية، وBen بـ B المُهتزة."),
        TrapPair("very", "ferry", "V: سنانك العليا على شفتك السفلى + اهتزاز. F: نفس الوضع من غير اهتزاز."),
        TrapPair("van", "fan", "درّب: fan مروحة بـ F، van عربية نقل بـ V."),
        TrapPair("ship", "sheep", "ship قصيرة وسريعة (i)، sheep طويلة (ee) — الفرق في طول الصوت."),
        TrapPair("live", "leave", "live قصيرة، leave طويلة — نفس قاعدة ship/sheep."),
        TrapPair("think", "this", "الاتنين th ولسانك بين سنانك؛ think من غير اهتزاز، this باهتزاز."),
        TrapPair("sing", "sin", "sing بتنتهي بصوت ng من آخر الحلق — مش n عادية."),
        TrapPair("pat", "bat", "زوج تدريبي أخير لفرق P/B في أول الكلمة.")
    )

    val clusterWords: List<String> = listOf("street", "stop", "school", "speak", "start", "strong")

    val grammar: List<GrammarTrap> = listOf(
        GrammarTrap("He doctor.", "He is a doctor.", "لازم is + a — الجملة الإنجليزية مفيهاش جملة اسمية من غير فعل، والشغلانة المفردة بتاخد a."),
        GrammarTrap("I am agree.", "I agree.", "agree فعل مش صفة — مفيش am قبلها."),
        GrammarTrap("The life is beautiful.", "Life is beautiful.", "الكلام العام (الحياة عمومًا) من غير the — الـ the للحاجة المحددة المعروفة."),
        GrammarTrap("a car red", "a red car", "الصفة قبل الاسم في الإنجليزية — عكس ترتيب العربي."),
        GrammarTrap("I have 30 years.", "I am 30 years old.", "العمر مع فعل be مش have — ترجمة حرفية من العربي/الفرنساوي هي الفخ."),
        GrammarTrap("The man who I saw him is my teacher.", "The man who I saw is my teacher.", "مفيش ضمير راجع (him) بعد who — دي قاعدة عربية مش إنجليزية."),
        GrammarTrap("We discussed about the problem.", "We discussed the problem.", "discuss بتاخد مفعولها على طول من غير about."),
        GrammarTrap("She is married with a doctor.", "She is married to a doctor.", "married to — حروف الجر بتتحفظ مع الكلمة مش بتتترجم."),
        GrammarTrap("He is more taller than me.", "He is taller than me.", "المقارنة مرة واحدة: taller بس، من غير more."),
        GrammarTrap("I didn't went home.", "I didn't go home.", "بعد didn't الفعل بيرجع لأصله — الماضي شايلاه did.")
    )
}

/** 12-item placement test (report §7.6): level items + Arab-trap diagnostics. */
object PlacementData {
    val questions: List<PlacementQ> = listOf(
        PlacementQ("اختر الصح: «أنا طالب»", listOf("I student", "I am a student", "Am I a student"), 1, "copula", 0),
        PlacementQ("أي كلمة بتبدأ بصوت P؟", listOf("bark", "park", "very"), 1, "p-b", 0),
        PlacementQ("«هي مدرسة»:", listOf("She is a teacher", "She is teacher", "She teacher"), 0, "articles", 1),
        PlacementQ("أكمل: They ___ my friends.", listOf("is", "are", "am"), 1, "", 0),
        PlacementQ("«عمري 25 سنة»:", listOf("I have 25 years", "I am 25 years old", "I have 25 years old"), 1, "age-have", 1),
        PlacementQ("اختر الصح:", listOf("a car red", "a red car", "red a car"), 1, "adjective-order", 1),
        PlacementQ("أكمل: She ___ in a bank.", listOf("work", "works", "working"), 1, "", 1),
        PlacementQ("نفي: «هو مش بيشتغل هنا»", listOf("He doesn't work here", "He doesn't works here", "He not work here"), 0, "", 2),
        PlacementQ("«فيه كتاب على الترابيزة»:", listOf("There is a book on the table", "There are a book on the table", "Is there a book on the table"), 0, "", 2),
        PlacementQ("اختر الصح:", listOf("Did you went home?", "Did you go home?", "Do you went home?"), 1, "", 2),
        PlacementQ("«أنا روحت أسوان قبل كده (تجربة)»:", listOf("I have been to Aswan", "I have go to Aswan", "I am been to Aswan"), 0, "", 3),
        PlacementQ("«الراجل اللي شفته مدرسي»:", listOf("The man who I saw him is my teacher", "The man who I saw is my teacher", "The man who I saw he is my teacher"), 1, "resumptive", 3)
    )

    val trapNamesAr: Map<String, String> = mapOf(
        "copula" to "حذف فعل be (He doctor)",
        "p-b" to "نطق P و B",
        "articles" to "أدوات التعريف a / the",
        "age-have" to "العمر بـ have بدل be",
        "adjective-order" to "ترتيب الصفة والاسم",
        "resumptive" to "الضمير الراجع بعد who"
    )
}
