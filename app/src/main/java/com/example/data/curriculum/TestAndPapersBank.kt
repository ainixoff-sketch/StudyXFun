package com.example.data.curriculum

import com.example.data.model.BilingualText
import com.example.data.model.DifficultyLevel
import com.example.data.model.OnlineTestPack
import com.example.data.model.PaperCategory
import com.example.data.model.QuestionFormat
import com.example.data.model.SamplePaper
import com.example.data.model.TestQuestion

object TestAndPapersBank {

    val samplePapers: List<SamplePaper> = listOf(
        SamplePaper(
            id = "paper_cbse_math_2026",
            title = BilingualText("CBSE Class 9 Maths Official Pattern Sample Paper (2026–27)", "CBSE कक्षा 9 गणित सैंपल पेपर (2026–27)"),
            subjectId = "math",
            category = PaperCategory.CBSE_SAMPLE,
            difficulty = DifficultyLevel.MEDIUM,
            durationMinutes = 180,
            maxMarks = 80,
            instructions = BilingualText("5 Sections (A–E): 20 MCQs (1M), 5 VSA (2M), 6 SA (3M), 4 LA (5M), 3 Case-Based (4M).", "5 खंड (A–E): 20 MCQ, 5 अति लघु, 6 लघु, 4 दीर्घ और 3 केस-स्टडी प्रश्न।"),
            sections = listOf(
                BilingualText("Section A (1 Mark each): Q1. Rationalise 1/(√5+√2). Q2. Degree of zero polynomial is not defined. Q3. If x+2 is factor of x³+ax+6, find a.", "खंड अ: प्र.1. 1/(√5+√2) का परिमेयीकरण करें। प्र.2. शून्य बहुपद की घात अपरिभाषित है। प्र.3. यदि x+2, x³+ax+6 का गुणनखंड है तो a ज्ञात करें।"),
                BilingualText("Section B–D: Prove angles opposite to equal sides of a triangle are equal. Find surface area of cone r=7 cm, h=24 cm. Draw histogram for grouped marks.", "खंड ब–द: सिद्ध करें कि समान भुजाओं के सम्मुख कोण बराबर होते हैं। r=7 सेमी, h=24 सेमी वाले शंकु का वक्र पृष्ठ ज्ञात करें।"),
                BilingualText("Section E (Case Study): A triangular park has sides 120m, 80m, 50m. Find perimeter, semi-perimeter, and cost of fencing leaving 3m gate.", "खंड ई (केस स्टडी): 120m, 80m, 50m भुजाओं वाले त्रिभुजाकार पार्क का क्षेत्रफल व बाड़ लगाने का व्यय ज्ञात करें।")
            )
        ),
        SamplePaper(
            id = "paper_half_sci",
            title = BilingualText("Half-Yearly Science Examination Paper", "अर्धवार्षिक विज्ञान परीक्षा प्रश्नपत्र"),
            subjectId = "science",
            category = PaperCategory.HALF_YEARLY,
            difficulty = DifficultyLevel.MEDIUM,
            durationMinutes = 180,
            maxMarks = 80,
            instructions = BilingualText("Covers Ch 1–2 (Chemistry), Ch 5–6 (Biology), Ch 7–9 (Physics).", "अध्याय 1–2 (रसायन), 5–6 (जीवविज्ञान) और 7–9 (भौतिकी) पर आधारित।"),
            sections = listOf(
                BilingualText("1. State Newton's 2nd Law & derive F = ma. 2. Why are lysosomes called suicide bags? 3. Calculate concentration of 30g sugar in 270g water.", "1. न्यूटन के द्वितीय नियम से F=ma व्युत्पन्न करें। 2. लाइसोसोम को आत्मघाती थैली क्यों कहते हैं? 3. 270g जल में 30g चीनी की सांद्रता निकालें।")
            )
        ),
        SamplePaper(
            id = "paper_annual_sst",
            title = BilingualText("Annual Examination Social Science Full Paper", "वार्षिक परीक्षा सामाजिक विज्ञान पूर्ण प्रश्नपत्र"),
            subjectId = "sst",
            category = PaperCategory.ANNUAL,
            difficulty = DifficultyLevel.HARD,
            durationMinutes = 180,
            maxMarks = 80,
            instructions = BilingualText("Includes History, Geography, Civics, Economics & 5-mark Map Skill.", "इतिहास, भूगोल, राजनीति, अर्थशास्त्र एवं 5 अंक का मानचित्र कार्य।"),
            sections = listOf(
                BilingualText("1. Causes of 1789 French Revolution. 2. Compare Bhangar & Khadar. 3. Why is democracy better than dictatorship? 4. Map: Locate Tropic of Cancer & Chilika Lake.", "1. 1789 फ्रांसीसी क्रांति के कारण। 2. भांगर व खादर की तुलना। 3. लोकतंत्र श्रेष्ठ क्यों है? 4. मानचित्र: कर्क रेखा व चिल्का झील दर्शाएँ।")
            )
        ),
        SamplePaper(
            id = "paper_unit_math",
            title = BilingualText("Unit Test 1: Number Systems & Polynomials", "यूनिट टेस्ट 1: संख्या पद्धति एवं बहुपद"),
            subjectId = "math",
            category = PaperCategory.UNIT_TEST,
            difficulty = DifficultyLevel.EASY,
            durationMinutes = 45,
            maxMarks = 25,
            instructions = BilingualText("All questions compulsory. Show full steps.", "सभी प्रश्न अनिवार्य हैं। पूर्ण हल लिखें।"),
            sections = listOf(
                BilingualText("Q1. Represent √5 on number line. Q2. Express 0.3̄ in p/q. Q3. Factorise x³ - 2x² - x + 2.", "प्र.1. संख्या रेखा पर √5 दर्शाएँ। प्र.2. 0.3̄ को p/q रूप में लिखें। प्र.3. x³ - 2x² - x + 2 के गुणनखंड करें।")
            )
        ),
        SamplePaper(
            id = "paper_pt_eng",
            title = BilingualText("Periodic Test 2: English Language & Literature", "आवधिक परीक्षा 2: अंग्रेजी भाषा एवं साहित्य"),
            subjectId = "english",
            category = PaperCategory.PERIODIC_TEST,
            difficulty = DifficultyLevel.EASY,
            durationMinutes = 60,
            maxMarks = 40,
            instructions = BilingualText("Reading Unseen Passage, Diary Entry, Grammar Gap-Filling & Beehive Q&A.", "अपठित गद्यांश, डायरी लेखन, व्याकरण और पाठ्यपुस्तक प्रश्न।"),
            sections = listOf(
                BilingualText("Write a diary entry about helping a new classmate. Complete tense gap-fill. Answer Q from 'The Sound of Music'.", "नए सहपाठी की मदद पर डायरी लिखें। काल भरें तथा 'द साउंड ऑफ म्यूजिक' का उत्तर लिखें।")
            )
        ),
        SamplePaper(
            id = "paper_school_hin",
            title = BilingualText("School Practice Paper: Hindi Course A", "स्कूल अभ्यास पत्र: हिंदी कोर्स अ"),
            subjectId = "hindi",
            category = PaperCategory.SCHOOL_PRACTICE,
            difficulty = DifficultyLevel.MEDIUM,
            durationMinutes = 120,
            maxMarks = 60,
            instructions = BilingualText("अपठित बोध, व्याकरण (समास, अलंकार), क्षितिज व कृतिका के प्रश्न तथा पत्र लेखन।", "अपठित बोध, व्याकरण (समास, अलंकार), क्षितिज व कृतिका के प्रश्न तथा पत्र लेखन।"),
            sections = listOf(
                BilingualText("1. 'दो बैलों की कथा' का संदेश स्पष्ट करें। 2. उपसर्ग व प्रत्यय छाँटें। 3. विद्यालय में पुस्तकालय सुधार हेतु प्रधानाचार्य को पत्र लिखें।", "1. 'दो बैलों की कथा' का संदेश स्पष्ट करें। 2. उपसर्ग व प्रत्यय छाँटें। 3. प्रधानाचार्य को पत्र लिखें।")
            )
        ),
        SamplePaper(
            id = "paper_pyq_sci",
            title = BilingualText("Previous Year Board-Aligned Class 9 Science Paper", "पिछले वर्ष का कक्षा 9 विज्ञान प्रश्नपत्र"),
            subjectId = "science",
            category = PaperCategory.PREVIOUS_YEAR,
            difficulty = DifficultyLevel.HARD,
            durationMinutes = 180,
            maxMarks = 80,
            instructions = BilingualText("High-weightage numericals from Motion, Gravitation & Work-Energy.", "गति, गुरुत्वाकर्षण और कार्य-ऊर्जा के महत्वपूर्ण आंकिक प्रश्न।"),
            sections = listOf(
                BilingualText("1. Derive v² - u² = 2as. 2. A ball thrown up reaches 20 m; find initial velocity. 3. Why does ice float on water?", "1. v² - u² = 2as व्युत्पन्न करें। 2. 20m ऊपर फेंकी गई गेंद का प्रारंभिक वेग निकालें। 3. बर्फ पानी पर क्यों तैरती है?")
            )
        ),
        SamplePaper(
            id = "paper_chap_math_geo",
            title = BilingualText("Chapter-Wise Practice: Triangles & Quadrilaterals", "अध्याय-वार अभ्यास: त्रिभुज और चतुर्भुज"),
            subjectId = "math",
            category = PaperCategory.CHAPTER_PRACTICE,
            difficulty = DifficultyLevel.HARD,
            durationMinutes = 60,
            maxMarks = 30,
            instructions = BilingualText("Focus on congruence proofs and Mid-point Theorem.", "सर्वांगसमता प्रमाण और मध्य-बिंदु प्रमेय पर केंद्रित।"),
            sections = listOf(
                BilingualText("1. Prove diagonals of a rhombus bisect each other at 90°. 2. Show quadrilateral formed by joining mid-points of rectangle is a rhombus.", "1. सिद्ध करें समचतुर्भुज के विकर्ण 90° पर समद्विभाजित होते हैं।")
            )
        ),
        SamplePaper(
            id = "paper_imp_all",
            title = BilingualText("Most Important Class 9 Exam Questions (2026–27)", "कक्षा 9 परीक्षा के सर्वाधिक महत्वपूर्ण प्रश्न (2026–27)"),
            subjectId = "sst",
            category = PaperCategory.IMPORTANT_QUESTIONS,
            difficulty = DifficultyLevel.MEDIUM,
            durationMinutes = 90,
            maxMarks = 50,
            instructions = BilingualText("Curated high-frequency 3-mark and 5-mark exam questions across Science & SST.", "विज्ञान और सामाजिक विज्ञान के सर्वाधिक पूछे जाने वाले प्रश्न।"),
            sections = listOf(
                BilingualText("Top 15 Questions covering Archimedes' Principle, Bohr Model, French Revolution, Monsoon & Disguised Unemployment.", "आर्किमिडीज सिद्धांत, बोर मॉडल, फ्रांसीसी क्रांति और प्रच्छन्न बेरोजगारी पर 15 महत्वपूर्ण प्रश्न।")
            )
        )
    )

    val masterQuestionBank: List<TestQuestion> = listOf(
        // MCQ
        TestQuestion(
            id = "q_m1", subjectId = "math", chapterId = "math_ch1", topicTag = "Number Systems",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("Which of the following is an irrational number?", "निम्नलिखित में से कौन एक अपरिमेय संख्या है?"),
            options = listOf(
                BilingualText("√4", "√4"),
                BilingualText("0.25", "0.25"),
                BilingualText("√5", "√5"),
                BilingualText("22/7", "22/7")
            ),
            correctOptionIndex = 2,
            explanation = BilingualText("√5 cannot be expressed as p/q; its decimal expansion is non-terminating non-recurring.", "√5 को p/q के रूप में नहीं लिखा जा सकता, अतः यह अपरिमेय है।")
        ),
        TestQuestion(
            id = "q_m2", subjectId = "math", chapterId = "math_ch2", topicTag = "Polynomials",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("What is the degree of a non-zero constant polynomial like 7?", "7 जैसे शून्येतर अचर बहुपद की घात क्या होती है?"),
            options = listOf(
                BilingualText("1", "1"),
                BilingualText("0", "0"),
                BilingualText("7", "7"),
                BilingualText("Not defined", "अपरिभाषित")
            ),
            correctOptionIndex = 1,
            explanation = BilingualText("7 = 7·x⁰, so the highest power of x is 0.", "7 = 7·x⁰ होता है, इसलिए इसकी घात 0 है।")
        ),
        TestQuestion(
            id = "q_m3", subjectId = "math", chapterId = "math_ch3", topicTag = "Coordinate Geometry",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("Point (0, -6) lies on which axis?", "बिंदु (0, -6) किस अक्ष पर स्थित है?"),
            options = listOf(
                BilingualText("x-axis", "x-अक्ष"),
                BilingualText("y-axis", "y-अक्ष"),
                BilingualText("First quadrant", "प्रथम चतुर्थांश"),
                BilingualText("Third quadrant", "तृतीय चतुर्थांश")
            ),
            correctOptionIndex = 1,
            explanation = BilingualText("Since x-coordinate (abscissa) is 0, the point lies on the y-axis.", "चूँकि भुज x = 0 है, यह बिंदु y-अक्ष पर स्थित है।")
        ),
        TestQuestion(
            id = "q_m4", subjectId = "math", chapterId = "math_ch10", topicTag = "Heron's Formula",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("What is the semi-perimeter of a triangle with sides 6 cm, 8 cm, and 10 cm?", "6 सेमी, 8 सेमी और 10 सेमी भुजाओं वाले त्रिभुज का अर्ध-परिमाप क्या होगा?"),
            options = listOf(
                BilingualText("24 cm", "24 सेमी"),
                BilingualText("12 cm", "12 सेमी"),
                BilingualText("14 cm", "14 सेमी"),
                BilingualText("48 cm", "48 सेमी")
            ),
            correctOptionIndex = 1,
            explanation = BilingualText("s = (6 + 8 + 10)/2 = 24/2 = 12 cm.", "s = (6 + 8 + 10)/2 = 12 सेमी।")
        ),
        TestQuestion(
            id = "q_s1", subjectId = "science", chapterId = "sci_ch5", topicTag = "Cell Biology",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("Which organelle is known as the 'powerhouse of the cell'?", "किस कोशिकांग को 'कोशिका का बिजलीघर' कहा जाता है?"),
            options = listOf(
                BilingualText("Golgi Apparatus", "गॉल्जीकाय"),
                BilingualText("Mitochondria", "माइटोकॉन्ड्रिया"),
                BilingualText("Ribosome", "राइबोसोम"),
                BilingualText("Vacuole", "रसधानी")
            ),
            correctOptionIndex = 1,
            explanation = BilingualText("Mitochondria generate energy in the form of ATP.", "माइटोकॉन्ड्रिया ATP के रूप में ऊर्जा उत्पन्न करता है।")
        ),
        TestQuestion(
            id = "q_s2", subjectId = "science", chapterId = "sci_ch8", topicTag = "Force & Motion",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("What is the SI unit of momentum?", "संवेग का SI मात्रक क्या है?"),
            options = listOf(
                BilingualText("kg·m/s²", "kg·m/s²"),
                BilingualText("kg·m/s", "kg·m/s"),
                BilingualText("N·m", "N·m"),
                BilingualText("m/s²", "m/s²")
            ),
            correctOptionIndex = 1,
            explanation = BilingualText("Momentum p = mass × velocity, so unit is kg·m/s.", "संवेग p = द्रव्यमान × वेग, मात्रक kg·m/s है।")
        ),
        TestQuestion(
            id = "q_s3", subjectId = "science", chapterId = "sci_ch10", topicTag = "Work & Energy",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("1 kilowatt-hour (1 kWh) is equal to how many Joules?", "1 किलोवाट-घंटा (1 kWh) कितने जूल के बराबर होता है?"),
            options = listOf(
                BilingualText("3.6 × 10⁵ J", "3.6 × 10⁵ J"),
                BilingualText("3.6 × 10⁶ J", "3.6 × 10⁶ J"),
                BilingualText("3.6 × 10³ J", "3.6 × 10³ J"),
                BilingualText("1000 J", "1000 J")
            ),
            correctOptionIndex = 1,
            explanation = BilingualText("1000 W × 3600 s = 3,600,000 J = 3.6 × 10⁶ J.", "1000 W × 3600 s = 3.6 × 10⁶ जूल।")
        ),
        TestQuestion(
            id = "q_sst1", subjectId = "sst", chapterId = "sst_hist_1", topicTag = "French Revolution",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("On which date was the Bastille fortress stormed in France?", "फ्रांस में बास्तील के किले पर किस तिथि को आक्रमण हुआ था?"),
            options = listOf(
                BilingualText("14 July 1789", "14 जुलाई 1789"),
                BilingualText("26 January 1791", "26 जनवरी 1791"),
                BilingualText("5 May 1789", "5 मई 1789"),
                BilingualText("21 September 1792", "21 सितंबर 1792")
            ),
            correctOptionIndex = 0,
            explanation = BilingualText("14 July 1789 marked the outbreak of the French Revolution.", "14 जुलाई 1789 को बास्तील के पतन से क्रांति की शुरुआत हुई।")
        ),
        TestQuestion(
            id = "q_sst2", subjectId = "sst", chapterId = "sst_geo_1", topicTag = "India Location",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("Which longitude is selected as the Standard Meridian of India?", "भारत की मानक याम्योत्तर के रूप में किस देशांतर को चुना गया है?"),
            options = listOf(
                BilingualText("23°30'N", "23°30'उ."),
                BilingualText("82°30'E", "82°30'पू."),
                BilingualText("68°7'E", "68°7'पू."),
                BilingualText("97°25'E", "97°25'पू.")
            ),
            correctOptionIndex = 1,
            explanation = BilingualText("82°30'E passing near Mirzapur sets IST.", "82°30' पूर्वी देशांतर मिर्जापुर से गुजरता है।")
        ),
        TestQuestion(
            id = "q_eng1", subjectId = "english", chapterId = "eng_ch2", topicTag = "Beehive Literature",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("Who spotted Evelyn Glennie's potential and encouraged her to sense music through vibrations?", "एवलिन ग्लेनी की प्रतिभा को किसने पहचाना और कंपन से संगीत सुनने को प्रेरित किया?"),
            options = listOf(
                BilingualText("Ron Forbes", "रॉन फोर्ब्स"),
                BilingualText("Bismillah Khan", "बिस्मिल्लाह खाँ"),
                BilingualText("Isaac Asimov", "आइज़ैक असिमोव"),
                BilingualText("Tommy", "टॉमी")
            ),
            correctOptionIndex = 0,
            explanation = BilingualText("Percussionist Ron Forbes tuned two large drums to help her feel vibrations.", "तालवादक रॉन फोर्ब्स ने उनकी मदद की।")
        ),
        // True / False
        TestQuestion(
            id = "q_tf1", subjectId = "science", chapterId = "sci_ch11", topicTag = "Sound Waves",
            format = QuestionFormat.TRUE_FALSE,
            prompt = BilingualText("Sound waves can travel smoothly through vacuum.", "ध्वनि तरंगें निर्वात (vacuum) में आसानी से चल सकती हैं।"),
            options = listOf(BilingualText("True", "सत्य"), BilingualText("False", "असत्य")),
            correctOptionIndex = 1,
            explanation = BilingualText("False. Sound is a mechanical wave and needs a material medium to propagate.", "असत्य। ध्वनि यांत्रिक तरंग है जिसे माध्यम की आवश्यकता होती है।")
        ),
        TestQuestion(
            id = "q_tf2", subjectId = "math", chapterId = "math_ch9", topicTag = "Circles",
            format = QuestionFormat.TRUE_FALSE,
            prompt = BilingualText("The sum of opposite angles of a cyclic quadrilateral is 180°.", "चक्रीय चतुर्भुज के सम्मुख कोणों का योग 180° होता है।"),
            options = listOf(BilingualText("True", "सत्य"), BilingualText("False", "असत्य")),
            correctOptionIndex = 0,
            explanation = BilingualText("True. Opposite angles of any cyclic quadrilateral are supplementary (180°).", "सत्य। चक्रीय चतुर्भुज के सम्मुख कोण संपूरक होते हैं।")
        ),
        // Fill in the Blank
        TestQuestion(
            id = "q_fb1", subjectId = "science", chapterId = "sci_ch9", topicTag = "Gravitation",
            format = QuestionFormat.FILL_BLANK,
            prompt = BilingualText("The value of acceleration due to gravity (g) on Earth is approximately ____ m/s².", "पृथ्वी पर गुरुत्वीय त्वरण (g) का मान लगभग ____ मी/से² होता है।"),
            acceptedKeywords = listOf("9.8", "9.81", "10"),
            explanation = BilingualText("Standard value of g on Earth's surface is 9.8 m/s².", "पृथ्वी की सतह पर g = 9.8 मी/से² होता है।")
        ),
        TestQuestion(
            id = "q_fb2", subjectId = "hindi", chapterId = "hin_ch1", topicTag = "Hindi Literature",
            format = QuestionFormat.FILL_BLANK,
            prompt = BilingualText("'दो बैलों की कथा' के लेखक ____ हैं।", "'दो बैलों की कथा' के लेखक ____ हैं।"),
            acceptedKeywords = listOf("premchand", "प्रेमचंद", "munshi premchand", "मुंशी प्रेमचंद"),
            explanation = BilingualText("मुंशी प्रेमचंद इस प्रसिद्ध कथा के रचनाकार हैं।", "मुंशी प्रेमचंद इस प्रसिद्ध कथा के रचनाकार हैं।")
        ),
        // One-word answer
        TestQuestion(
            id = "q_ow1", subjectId = "science", chapterId = "sci_ch1", topicTag = "Matter",
            format = QuestionFormat.ONE_WORD,
            prompt = BilingualText("Name the process by which camphor changes directly from solid to gas.", "उस प्रक्रिया का नाम लिखें जिससे कपूर ठोस से सीधे गैस में बदलता है।"),
            acceptedKeywords = listOf("sublimation", "ऊर्ध्वपातन"),
            explanation = BilingualText("Sublimation (ऊर्ध्वपातन) is direct transition from solid to gas.", "इसे ऊर्ध्वपातन (Sublimation) कहते हैं।")
        ),
        TestQuestion(
            id = "q_ow2", subjectId = "it", chapterId = "it_ch2", topicTag = "Spreadsheets",
            format = QuestionFormat.ONE_WORD,
            prompt = BilingualText("Which spreadsheet function calculates the arithmetic mean of numbers in a range?", "स्प्रेडशीट में संख्याओं का औसत निकालने के लिए किस फ़ंक्शन का उपयोग होता है?"),
            acceptedKeywords = listOf("average", "avg"),
            explanation = BilingualText("=AVERAGE(range) computes the arithmetic mean in LibreOffice Calc.", "=AVERAGE() फ़ंक्शन औसत निकालता है।")
        ),
        // Match the Following
        TestQuestion(
            id = "q_mf1", subjectId = "science", chapterId = "sci_ch6", topicTag = "Plant & Animal Tissues",
            format = QuestionFormat.MATCH_FOLLOWING,
            prompt = BilingualText("Match the Tissue / Organelle with its primary function:", "ऊतक / कोशिकांग का उसके सही कार्य से मिलान करें:"),
            matchPairs = listOf(
                "Xylem" to "Water & Mineral Transport",
                "Phloem" to "Food Transport",
                "Lysosome" to "Intracellular Digestion",
                "Ligament" to "Bone to Bone Connection"
            ),
            options = listOf(
                BilingualText("1-Water, 2-Food, 3-Digestion, 4-Bone-to-Bone", "1-जल, 2-भोजन, 3-पाचन, 4-हड्डी से हड्डी"),
                BilingualText("1-Food, 2-Water, 3-Bone-to-Bone, 4-Digestion", "1-भोजन, 2-जल, 3-हड्डी से हड्डी, 4-पाचन"),
                BilingualText("1-Digestion, 2-Water, 3-Food, 4-Muscle-to-Bone", "1-पाचन, 2-जल, 3-भोजन, 4-मांसपेशी से हड्डी")
            ),
            correctOptionIndex = 0,
            explanation = BilingualText("Xylem conducts water, Phloem conducts food, Lysosome digests waste, and Ligament joins bone to bone.", "जाइलम जल, फ्लोएम भोजन, लाइसोसोम पाचन और स्नायु हड्डी को हड्डी से जोड़ता है।")
        ),
        // Short-answer question
        TestQuestion(
            id = "q_sa1", subjectId = "sst", chapterId = "sst_eco_1", topicTag = "Economics",
            format = QuestionFormat.SHORT_ANSWER,
            prompt = BilingualText("Briefly explain 'Disguised Unemployment' with an Indian agriculture example.", "भारतीय कृषि के उदाहरण से 'प्रच्छन्न बेरोजगारी' को संक्षेप में समझाएँ।"),
            acceptedKeywords = listOf("more", "required", "agriculture", "zero", "अधिक", "कृषि", "उत्पादन", "कम"),
            explanation = BilingualText("When 8 family members work on a small plot requiring only 5 workers, the extra 3 workers are disguisedly unemployed because removing them does not reduce crop output.", "जब किसी खेत में 5 की जगह 8 लोग काम करें तो अतिरिक्त 3 लोगों की उत्पादकता शून्य होती है; इसे प्रच्छन्न बेरोजगारी कहते हैं।")
        ),
        TestQuestion(
            id = "q_san1", subjectId = "sanskrit", chapterId = "san_ch1", topicTag = "Sanskrit Grammar",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("'विद्यालयः' शब्द में कौन-सी संधि है?", "'विद्यालयः' शब्द में कौन-सी संधि है?"),
            options = listOf(
                BilingualText("दीर्घ स्वर संधि", "दीर्घ स्वर संधि"),
                BilingualText("गुण संधि", "गुण संधि"),
                BilingualText("यण् संधि", "यण् संधि"),
                BilingualText("वृद्धि संधि", "वृद्धि संधि")
            ),
            correctOptionIndex = 0,
            explanation = BilingualText("विद्या + आलयः = विद्यालयः (आ + आ = आ), अतः दीर्घ संधि।", "विद्या + आलयः में दीर्घ स्वर संधि है।")
        ),
        TestQuestion(
            id = "q_it1", subjectId = "it", chapterId = "it_ch1", topicTag = "ICT Hardware",
            format = QuestionFormat.MCQ,
            prompt = BilingualText("Which of these is volatile primary memory in a computer?", "कंप्यूटर की अस्थायी प्राथमिक मेमोरी इनमें से कौन-सी है?"),
            options = listOf(
                BilingualText("ROM", "ROM"),
                BilingualText("Hard Disk", "हार्ड डिस्क"),
                BilingualText("RAM", "RAM"),
                BilingualText("SSD", "SSD")
            ),
            correctOptionIndex = 2,
            explanation = BilingualText("RAM loses its stored data when power is turned off.", "बिजली बंद होने पर RAM का डेटा मिट जाता है।")
        )
    )

    /**
     * Builds a 20, 40, or 50-question test dynamically from curated CBSE/NCERT questions,
     * generating arithmetic/algebra/science parameterised variations when >20 questions are requested
     * so 20, 40, and 50 question modes have distinct valid questions with exact answers & explanations.
     */
    fun buildDynamicTestPack(
        id: String,
        title: BilingualText,
        subjectId: String?,
        chapterId: String?,
        questionCount: Int,
        durationMinutes: Int
    ): OnlineTestPack {
        val filtered = masterQuestionBank.filter { q ->
            (subjectId == null || q.subjectId == subjectId) &&
                (chapterId == null || q.chapterId == chapterId)
        }.ifEmpty { masterQuestionBank }

        val result = mutableListOf<TestQuestion>()
        var idx = 0
        while (result.size < questionCount) {
            if (idx < filtered.size) {
                result.add(filtered[idx])
            } else {
                result.add(generatePracticeVariation(result.size + 1, subjectId))
            }
            idx++
        }
        return OnlineTestPack(
            id = id,
            title = title,
            subjectId = subjectId ?: "all",
            chapterId = chapterId ?: "",
            isFullSyllabus = subjectId == null,
            durationMinutes = durationMinutes,
            questions = result
        )
    }

    private fun generatePracticeVariation(seed: Int, subjectId: String?): TestQuestion {
        val a = 2 + (seed % 9)
        val b = 3 + ((seed * 3) % 8)
        return when (subjectId) {
            "science" -> {
                val mass = 2 + (seed % 10)
                val acc = 2 + (seed % 5)
                val force = mass * acc
                TestQuestion(
                    id = "gen_sci_$seed", subjectId = "science", chapterId = "sci_ch8", topicTag = "Laws of Motion Numericals",
                    format = QuestionFormat.MCQ,
                    prompt = BilingualText("Calculate the force required to accelerate a $mass kg mass at $acc m/s².", "$mass किग्रा द्रव्यमान को $acc मी/से² से त्वरित करने हेतु आवश्यक बल ज्ञात करें।"),
                    options = listOf(
                        BilingualText("${force} N", "${force} N"),
                        BilingualText("${force + 4} N", "${force + 4} N"),
                        BilingualText("${mass + acc} N", "${mass + acc} N"),
                        BilingualText("${force * 2} N", "${force * 2} N")
                    ),
                    correctOptionIndex = 0,
                    explanation = BilingualText("Using F = m × a = $mass × $acc = $force N.", "F = m × a = $mass × $acc = $force न्यूटन।")
                )
            }
            else -> {
                val pVal = (a * a) + b
                TestQuestion(
                    id = "gen_math_$seed", subjectId = subjectId ?: "math", chapterId = "math_ch2", topicTag = "Polynomials Practice",
                    format = QuestionFormat.MCQ,
                    prompt = BilingualText("If p(x) = x² + $b, find the value of p($a).", "यदि p(x) = x² + $b, तो p($a) का मान ज्ञात कीजिए।"),
                    options = listOf(
                        BilingualText("${pVal - 2}", "${pVal - 2}"),
                        BilingualText("$pVal", "$pVal"),
                        BilingualText("${pVal + 3}", "${pVal + 3}"),
                        BilingualText("${a + b}", "${a + b}")
                    ),
                    correctOptionIndex = 1,
                    explanation = BilingualText("p($a) = ($a)² + $b = ${a * a} + $b = $pVal.", "p($a) = $a² + $b = $pVal।")
                )
            }
        }
    }

    val presetTests: List<OnlineTestPack> = listOf(
        buildDynamicTestPack(
            id = "test_full_20",
            title = BilingualText("Full Syllabus Mixed Mock Test (20 Qs • All Formats)", "पूर्ण पाठ्यक्रम मॉक टेस्ट (20 प्रश्न • सभी प्रारूप)"),
            subjectId = null, chapterId = null, questionCount = 20, durationMinutes = 25
        ),
        buildDynamicTestPack(
            id = "test_full_40",
            title = BilingualText("Class 9 Mega Practice Test (40 Qs)", "कक्षा 9 मेगा अभ्यास परीक्षा (40 प्रश्न)"),
            subjectId = null, chapterId = null, questionCount = 40, durationMinutes = 45
        ),
        buildDynamicTestPack(
            id = "test_full_50",
            title = BilingualText("Annual Exam Grand Test Series (50 Qs)", "वार्षिक परीक्षा ग्रैंड टेस्ट सीरीज़ (50 प्रश्न)"),
            subjectId = null, chapterId = null, questionCount = 50, durationMinutes = 60
        ),
        buildDynamicTestPack(
            id = "test_math_20",
            title = BilingualText("Mathematics Chapter & Formula Test (20 Qs)", "गणित अध्याय एवं सूत्र टेस्ट (20 प्रश्न)"),
            subjectId = "math", chapterId = null, questionCount = 20, durationMinutes = 25
        ),
        buildDynamicTestPack(
            id = "test_sci_20",
            title = BilingualText("Science Physics-Chem-Bio Mock (20 Qs)", "विज्ञान भौतिकी-रसायन-जीवविज्ञान टेस्ट (20 प्रश्न)"),
            subjectId = "science", chapterId = null, questionCount = 20, durationMinutes = 25
        ),
        buildDynamicTestPack(
            id = "test_sst_20",
            title = BilingualText("Social Science Mastery Quiz (20 Qs)", "सामाजिक विज्ञान अभ्यास क्विज़ (20 प्रश्न)"),
            subjectId = "sst", chapterId = null, questionCount = 20, durationMinutes = 20
        )
    )
}
