package com.ahmed.englishzero

/** Curriculum part 2: A1 units 5–9. See Data.kt header for sourcing notes. */
internal val curriculumPart2: List<CourseUnit> = listOf(
    u("a1-5", "A1", "الأكل و a / an / some", "أقدر أطلب أكل وأتكلم عن الكميات", listOf(
        l("a1-5-1", "a و an",
            "قبل الاسم المفرد اللي بيتحسب بنحط a أو an:‏ a قبل صوت ساكن (a book, a car) و an قبل صوت متحرك (an apple, an egg). العربي مفيهوش الأداة دي، فأكبر غلطة للعرب نسيانها: He is doctor غلط، الصح He is a doctor.",
            listOf(
                v("bread", "عيش / خبز", "I eat bread.", "باكل عيش."),
                v("rice", "رز", "I like rice.", "بحب الرز."),
                v("tea", "شاي", "I drink tea.", "بشرب شاي."),
                v("coffee", "قهوة", "She drinks coffee.", "هي بتشرب قهوة."),
                v("cheese", "جبنة", "I eat cheese.", "باكل جبنة."),
                v("orange", "برتقالة / برتقالي", "I eat an orange.", "باكل برتقالة.")
            ),
            listOf("I eat an egg and an apple." to "باكل بيضة وتفاحة.", "He is a teacher and she is a doctor." to "هو مدرس وهي دكتورة."),
            listOf(
                m("أي واحدة صح؟", listOf("a egg", "an egg", "egg"), 1, "egg بتبدأ بصوت متحرك → an."),
                m("«هو مدرس»:", listOf("He is teacher", "He teacher", "He is a teacher"), 2, "a قبل الشغلانة المفردة — متنساهاش.")
            )
        ),
        l("a1-5-2", "some و any",
            "some بتتقال في الجمل المثبتة (I have some rice) و any في النفي والسؤال (I don't have any rice / Do you have any tea?). وبعض الأكلات مش بتتحسب (rice, bread, tea) فمبتاخدش a/an.",
            listOf(
                v("some", "شوية / بعض", "I have some money.", "معايا شوية فلوس."),
                v("any", "أي (في النفي والسؤال)", "Do you have any tea?", "عندك أي شاي؟"),
                v("water", "مية", "I drink water.", "بشرب مية."),
                v("milk", "لبن", "I have some milk.", "عندي شوية لبن."),
                v("sugar", "سكر", "I don't have any sugar.", "معنديش أي سكر."),
                v("hungry", "جعان", "I am hungry.", "أنا جعان.")
            ),
            listOf("I have some bread and some cheese." to "عندي شوية عيش وشوية جبنة.", "Do you have any water?" to "عندك أي مية؟"),
            listOf(
                m("جملة مثبتة: I have ___ rice.", listOf("any", "some", "a"), 1, "some في المثبت، any في النفي والسؤال."),
                m("سؤال: Do you have ___ money?", listOf("some", "any", "an"), 1, "في السؤال بنستخدم any.")
            )
        ),
        l("a1-5-3", "في المطعم",
            "جمل جاهزة للمطعم: I want... (أنا عايز)، و... please. وكلمة want من أهم الأفعال. ولاحظ: بنطلب بـ a لو الحاجة بتتحسب: a coffee هنا معناها «كوباية قهوة».",
            listOf(
                v("want", "عايز / يريد", "I want tea.", "أنا عايز شاي."),
                v("like", "يحب / يعجب", "I like coffee.", "بحب القهوة."),
                v("eat", "ياكل", "I eat fish.", "باكل سمك."),
                v("drink", "يشرب", "She drinks water.", "هي بتشرب مية."),
                v("fish", "سمك", "I like fish.", "بحب السمك."),
                v("chicken", "فراخ", "He eats chicken.", "هو بياكل فراخ.")
            ),
            listOf("I want a coffee, please." to "عايز قهوة، من فضلك.", "I like tea, but I don't like coffee." to "بحب الشاي، بس مبحبش القهوة."),
            listOf(
                m("تطلب شاي في مطعم:", listOf("I want a tea, please.", "Me tea please.", "Tea want I."), 0, "I want + الحاجة + please — جملة كاملة بفعل."),
                m("«هي بتشرب مية»:", listOf("She drink water", "She drinks water", "She is drink water"), 1, "مع he/she/it الفعل بياخد s: drinks.")
            )
        )
    )),
    u("a1-6", "A1", "بيتي: there is / there are", "أقدر أوصف بيتي واللي حواليا", listOf(
        l("a1-6-1", "فيه… (there is/are)",
            "عشان تقول «فيه» بنستخدم there is للمفرد و there are للجمع. العربي بيقول «فيه» للاتنين، الإنجليزية بتفرق. النفي: there isn't / there aren't، والسؤال: Is there...? / Are there...?",
            listOf(
                v("kitchen", "مطبخ", "There is a kitchen.", "فيه مطبخ."),
                v("bedroom", "أوضة نوم", "There are two bedrooms.", "فيه أوضتين نوم."),
                v("table", "ترابيزة / طاولة", "There is a table here.", "فيه ترابيزة هنا."),
                v("window", "شباك", "There is a window in my room.", "فيه شباك في أوضتي."),
                v("garden", "جنينة", "There is a garden.", "فيه جنينة."),
                v("bathroom", "حمام", "There is a bathroom.", "فيه حمام.")
            ),
            listOf("There is a big kitchen in my house." to "فيه مطبخ كبير في بيتي.", "There are three rooms." to "فيه تلات أوض."),
            listOf(
                m("«فيه كتابين على الترابيزة»:", listOf("There is two books on the table", "There are two books on the table", "There two books on the table"), 1, "جمع → there are."),
                m("سؤال «فيه حمام هنا؟»:", listOf("Is there a bathroom here?", "There is a bathroom here?", "Is a bathroom here?"), 0, "السؤال بيبدأ بـ Is there.")
            )
        ),
        l("a1-6-2", "فين؟ حروف جر المكان",
            "حروف جر المكان: in جوّه، on على (سطح)، under تحت، next to جنب، behind ورا، in front of قدّام. بتتحفظ مع أمثلتها مش لوحدها.",
            listOf(
                v("in", "في / جوّه", "The book is in the bag.", "الكتاب جوّه الشنطة."),
                v("on", "على", "The phone is on the table.", "التليفون على الترابيزة."),
                v("under", "تحت", "The cat is under the chair.", "القطة تحت الكرسي."),
                v("next to", "جنب", "The bank is next to the shop.", "البنك جنب المحل."),
                v("behind", "ورا", "The garden is behind the house.", "الجنينة ورا البيت."),
                v("between", "بين", "The shop is between the bank and the school.", "المحل بين البنك والمدرسة.")
            ),
            listOf("My keys are on the table." to "مفاتيحي على الترابيزة.", "The school is next to the park." to "المدرسة جنب الحديقة."),
            listOf(
                m("«الكتاب على الترابيزة»:", listOf("The book is in the table", "The book is on the table", "The book is under the table"), 1, "on للسطح — فوق حاجة وماسّها."),
                m("«المحل جنب البنك»:", listOf("The shop is behind the bank", "The shop is next to the bank", "The shop is under the bank"), 1, "next to = جنب بالظبط.")
            )
        ),
        l("a1-6-3", "أوصف بيتي",
            "هنركب: there is/are + حروف الجر + الصفات قبل الاسم. كده تقدر توصف أي مكان في 4-5 جمل.",
            listOf(
                v("living room", "أوضة المعيشة / الصالة", "The living room is big.", "الصالة كبيرة."),
                v("wall", "حيطة", "There is a picture on the wall.", "فيه صورة على الحيطة."),
                v("picture", "صورة", "This picture is beautiful.", "الصورة دي جميلة."),
                v("beautiful", "جميل", "My house is beautiful.", "بيتي جميل."),
                v("clean", "نضيف", "The kitchen is clean.", "المطبخ نضيف."),
                v("floor", "أرضية / دور", "My flat is on the third floor.", "شقتي في الدور التالت.")
            ),
            listOf("There is a beautiful garden behind my house." to "فيه جنينة جميلة ورا بيتي.", "My bedroom is small but clean." to "أوضة نومي صغيرة بس نضيفة."),
            listOf(
                m("اختر الصح:", listOf("There is a garden beautiful", "There is a beautiful garden", "There a beautiful garden is"), 1, "الصفة قبل الاسم + there is كاملة."),
                m("«الصالة كبيرة»:", listOf("The living room big", "The living room is big", "Living room is the big"), 1, "is لازم تظهر.")
            )
        )
    )),
    u("a1-7", "A1", "يومي: المضارع البسيط", "أقدر أتكلم عن روتيني وعاداتي", listOf(
        l("a1-7-1", "أفعال كل يوم",
            "المضارع البسيط للعادات والحقائق: I get up at seven. أهم فخ: مع he/she/it الفعل بياخد s — He gets up, She works. العربي مفيهوش العلامة دي فبتنسى كتير، وهي من أكتر الغلطات اللي بتلفت النظر.",
            listOf(
                v("get up", "يصحى / يقوم", "I get up at six.", "بصحى الساعة ستة."),
                v("work", "يشتغل / شغل", "She works in a bank.", "هي بتشتغل في بنك."),
                v("study", "يذاكر", "I study English every day.", "بذاكر إنجليزي كل يوم."),
                v("sleep", "ينام", "He sleeps at night.", "هو بينام بالليل."),
                v("watch", "يتفرج", "We watch TV.", "بنتفرج على التليفزيون."),
                v("play", "يلعب", "They play football.", "هما بيلعبوا كورة.")
            ),
            listOf("I get up early every day." to "بصحى بدري كل يوم.", "He works in Cairo." to "هو بيشتغل في القاهرة."),
            listOf(
                m("اختر الصح:", listOf("She work in a shop", "She works in a shop", "She working in a shop"), 1, "مع she الفعل لازم s: works."),
                m("«إحنا بنذاكر كل يوم»:", listOf("We study every day.", "We studies every day.", "We are study every day."), 0, "مع we مفيش s — الـ s للمفرد الغائب بس.")
            )
        ),
        l("a1-7-2", "do / does في السؤال والنفي",
            "النفي والسؤال في المضارع البسيط بيحتاجوا do/does: I don't work, He doesn't work (ولاحظ: بعد doesn't الفعل بيرجع من غير s!). والسؤال: Do you...? / Does she...?",
            listOf(
                v("don't", "لا (نفي)", "I don't drink coffee.", "مش بشرب قهوة."),
                v("doesn't", "لا (نفي للمفرد)", "He doesn't like tea.", "هو مبيحبش الشاي."),
                v("every day", "كل يوم", "I study every day.", "بذاكر كل يوم."),
                v("always", "دايمًا", "She always gets up early.", "هي دايمًا بتصحى بدري."),
                v("never", "أبدًا", "I never sleep late.", "عمري ما بنام متأخر."),
                v("usually", "عادةً", "We usually eat at home.", "عادةً بناكل في البيت.")
            ),
            listOf("Does he work here? No, he doesn't." to "هو بيشتغل هنا؟ لا، مش بيشتغل.", "I don't watch TV in the morning." to "مش بتفرج على التليفزيون الصبح."),
            listOf(
                m("النفي الصح:", listOf("He doesn't works", "He doesn't work", "He don't work"), 1, "بعد doesn't الـ s بتتشال من الفعل — الـ s راحت لـ does."),
                m("سؤال: «هي بتذاكر إنجليزي؟»", listOf("Does she study English?", "Does she studies English?", "Is she study English?"), 0, "Does + فاعل + فعل من غير s.")
            )
        ),
        l("a1-7-3", "أوقات اليوم والروتين",
            "حروف الجر مع الوقت: in the morning, in the afternoon, in the evening، بس at night. وترتيب الجملة: الفاعل + الفعل + وبعدين الوقت في الآخر غالبًا.",
            listOf(
                v("morning", "الصبح", "I work in the morning.", "بشتغل الصبح."),
                v("afternoon", "بعد الضهر", "I sleep in the afternoon.", "بنام بعد الضهر."),
                v("evening", "المسا", "We watch TV in the evening.", "بنتفرج على التليفزيون المسا."),
                v("breakfast", "فطار", "I eat breakfast at seven.", "بفطر الساعة سبعة."),
                v("lunch", "غدا", "She eats lunch at work.", "هي بتتغدا في الشغل."),
                v("home", "البيت", "I go home at five.", "بروح البيت الساعة خمسة.")
            ),
            listOf("He eats breakfast in the morning and sleeps at night." to "هو بيفطر الصبح وبينام بالليل."),
            listOf(
                m("أي واحدة صح؟", listOf("at the night", "in night", "at night"), 2, "night بتاخد at — استثناء بيتعلم بالحفظ."),
                m("«بذاكر المسا»:", listOf("I study in the evening.", "I study at the evening.", "I evening study."), 0, "in the evening + ترتيب فاعل-فعل-وقت.")
            )
        )
    )),
    u("a1-8", "A1", "أقدر: can / can't", "أقدر أتكلم عن قدراتي واللي بحبه", listOf(
        l("a1-8-1", "can و can't",
            "can للقدرة (أقدر/بعرف) و can't لعدمها. بعدها الفعل من غير أي إضافات ومن غير to: I can swim مش I can to swim. وبتتقال لكل الضمائر بنفس الشكل.",
            listOf(
                v("can", "يقدر / يعرف", "I can swim.", "بعرف أعوم."),
                v("swim", "يعوم", "She can swim very well.", "هي بتعرف تعوم كويس أوي."),
                v("drive", "يسوق", "He can drive.", "هو بيعرف يسوق."),
                v("speak", "يتكلم", "I can speak English.", "أقدر أتكلم إنجليزي."),
                v("read", "يقرا", "They can read Arabic.", "هما بيعرفوا يقروا عربي."),
                v("write", "يكتب", "I can write my name.", "أقدر أكتب اسمي.")
            ),
            listOf("Can you drive? Yes, I can." to "بتعرف تسوق؟ أيوه، بعرف.", "She can't swim." to "هي مبتعرفش تعوم."),
            listOf(
                m("اختر الصح:", listOf("I can to drive", "I can drive", "I can drives"), 1, "بعد can الفعل نضيف — من غير to ومن غير s."),
                m("سؤال عن القدرة:", listOf("Can she speaks English?", "Can she speak English?", "Does she can speak English?"), 1, "Can + فاعل + فعل أصلي.")
            )
        ),
        l("a1-8-2", "بحب ومبحبش",
            "like + فعل-ing أو اسم: I like swimming / I like tea. والنفي don't like. واسأل: Do you like...? دي طريقة سهلة تبدأ بيها أي كلام.",
            listOf(
                v("music", "موسيقى", "I like music.", "بحب الموسيقى."),
                v("football", "كورة", "He likes football.", "هو بيحب الكورة."),
                v("film", "فيلم", "We like films.", "بنحب الأفلام."),
                v("sport", "رياضة", "Do you like sport?", "بتحب الرياضة؟"),
                v("cook", "يطبخ", "She likes cooking.", "هي بتحب الطبخ."),
                v("dance", "يرقص", "They like dancing.", "هما بيحبوا الرقص.")
            ),
            listOf("I like reading and I like music." to "بحب القراءة وبحب الموسيقى.", "He doesn't like cooking." to "هو مبيحبش الطبخ."),
            listOf(
                m("«هي بتحب الطبخ»:", listOf("She likes cook", "She likes cooking", "She like cooking"), 1, "likes مع she + الفعل بـ ing بعد like."),
                m("نفي: «أنا مبحبش الكورة»", listOf("I don't like football.", "I not like football.", "I doesn't like football."), 0, "don't مع I — doesn't للمفرد الغائب بس.")
            )
        ),
        l("a1-8-3", "طلبات مؤدبة",
            "لما تطلب حاجة: Can I...? (ممكن أنا...؟) و Can you...? (ممكن إنت...؟) أأدب من الأمر المباشر. و would like = «عايز» بصيغة مؤدبة: I'd like a tea.",
            listOf(
                v("help", "يساعد / مساعدة", "Can you help me?", "ممكن تساعدني؟"),
                v("open", "يفتح", "Can you open the window?", "ممكن تفتح الشباك؟"),
                v("close", "يقفل", "Can I close the door?", "ممكن أقفل الباب؟"),
                v("come", "ييجي", "Can you come tomorrow?", "ممكن تيجي بكرة؟"),
                v("go", "يروح", "I want to go home.", "عايز أروح البيت."),
                v("see", "يشوف", "I can see the sea.", "أقدر أشوف البحر.")
            ),
            listOf("Can I have a coffee, please?" to "ممكن قهوة، من فضلك؟", "I'd like a tea, please." to "عايز شاي، من فضلك (بأدب)."),
            listOf(
                m("أأدب طريقة تطلب بيها قهوة:", listOf("Give me a coffee.", "I'd like a coffee, please.", "Coffee!"), 1, "I'd like + please هي الصيغة المؤدبة."),
                m("«ممكن تساعدني؟»:", listOf("Can you help me?", "You can help me?", "Help me can you?"), 0, "Can you...? للطلب المؤدب.")
            )
        )
    )),
    u("a1-9", "A1", "دلوقتي: المضارع المستمر", "أقدر أوصف اللي بيحصل دلوقتي وأفرق بينه وبين عاداتي", listOf(
        l("a1-9-1", "I am doing",
            "للي بيحصل دلوقتي حوالينا: am/is/are + فعل-ing. I am studying now. الفرق الجوهري: present simple للعادات (I study every day) وpresent continuous للحظة دي (I am studying now).",
            listOf(
                v("now", "دلوقتي", "I am working now.", "أنا شغال دلوقتي."),
                v("reading", "بيقرا", "She is reading now.", "هي بتقرا دلوقتي."),
                v("raining", "بتمطر", "It is raining.", "الدنيا بتمطر."),
                v("sitting", "قاعد", "We are sitting here.", "إحنا قاعدين هنا."),
                v("listening", "بيسمع", "He is listening to music.", "هو بيسمع موسيقى."),
                v("talking", "بيتكلم", "They are talking now.", "هما بيتكلموا دلوقتي.")
            ),
            listOf("Look! It is raining." to "بص! الدنيا بتمطر.", "I am studying English now." to "أنا بذاكر إنجليزي دلوقتي."),
            listOf(
                m("«هي بتقرا دلوقتي»:", listOf("She reads now", "She is reading now", "She reading now"), 1, "دلوقتي = is + فعل-ing."),
                m("listen بياخد حرف جر إيه؟", listOf("listen music", "listen to music", "listen in music"), 1, "listen to — حرف الجر بيتعلم مع الفعل (فخ ترجمة حرفية).")
            )
        ),
        l("a1-9-2", "عادة ولا لحظة؟",
            "قارن: He works every day (عادة) / He is working now (لحظة). كلمات مفتاحية: every day, usually → مضارع بسيط. now, today, look!, listen! → مستمر.",
            listOf(
                v("today", "النهارده", "I am working today.", "أنا شغال النهارده."),
                v("tonight", "الليلة", "We are watching a film tonight.", "هنتفرج على فيلم الليلة."),
                v("wearing", "لابس", "She is wearing a red dress.", "هي لابسة فستان أحمر."),
                v("waiting", "مستني", "I am waiting for you.", "أنا مستنيك."),
                v("running", "بيجري", "The children are running.", "الأولاد بيجروا."),
                v("sleeping", "نايم", "The baby is sleeping.", "البيبي نايم.")
            ),
            listOf("He usually walks, but today he is running." to "هو عادة بيمشي، بس النهارده بيجري."),
            listOf(
                m("اختر الصح:", listOf("I study English every day.", "I am study English every day.", "I studying English every day."), 0, "every day = عادة = مضارع بسيط."),
                m("«بص! هو بيجري»:", listOf("Look! He runs.", "Look! He is running.", "Look! He run."), 1, "Look! إشارة للحظة الحالية → مستمر.")
            )
        ),
        l("a1-9-3", "أسئلة المستمر",
            "السؤال: Is he...? / Are you...? + فعل-ing. والنفي: isn't/aren't + ing. واسأل عن الصور والمواقف: What is she doing?",
            listOf(
                v("doing", "بيعمل", "What are you doing?", "إنت بتعمل إيه؟"),
                v("going", "رايح", "Where are you going?", "إنت رايح فين؟"),
                v("crying", "بيعيط", "The baby is crying.", "البيبي بيعيط."),
                v("laughing", "بيضحك", "They are laughing.", "هما بيضحكوا."),
                v("cooking", "بيطبخ", "My mother is cooking.", "مامتي بتطبخ."),
                v("studying", "بيذاكر", "I am studying now.", "أنا بذاكر دلوقتي.")
            ),
            listOf("What is he doing? He is cooking." to "هو بيعمل إيه؟ بيطبخ."),
            listOf(
                m("سؤال صح:", listOf("Is she cooking?", "She is cooking?", "Does she cooking?"), 0, "Is + فاعل + فعل-ing."),
                m("«إنت بتعمل إيه؟»:", listOf("What you are doing?", "What are you doing?", "What do you doing?"), 1, "في سؤال المستمر are بتيجي قبل الفاعل.")
            )
        )
    ))
)
