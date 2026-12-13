package com.example.data.curriculum

import com.example.data.model.BilingualText
import com.example.data.model.ChapterContent
import com.example.data.model.FormulaItem
import com.example.data.model.QaItem
import com.example.data.model.QuestionTier
import com.example.data.model.ScienceExperiment

object NcertCurriculumPart1 {

    val mathChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "math_ch1",
            subjectId = "math",
            subStream = "Number System",
            chapterNumber = 1,
            title = BilingualText("Number Systems", "संख्या पद्धति"),
            intro = BilingualText(
                "Explore rational numbers, irrational numbers, real numbers on the number line, and laws of exponents.",
                "परिमेय संख्याएँ, अपरिमेय संख्याएँ, संख्या रेखा पर वास्तविक संख्याएँ और घातांकों के नियम समझें।"
            ),
            explanation = BilingualText(
                "Natural numbers (1, 2, 3...), Whole numbers (0, 1, 2...), Integers (...-2, -1, 0, 1, 2...) and Rational numbers (p/q where q ≠ 0) form the core number tree. Numbers that cannot be written as p/q, such as √2, √3, and π, are Irrational numbers whose decimal expansions are non-terminating and non-recurring. Together, rational and irrational numbers make Real Numbers.",
                "प्राकृत संख्याएँ (1, 2, 3...), पूर्ण संख्याएँ (0, 1, 2...), पूर्णांक और परिमेय संख्याएँ (p/q जहाँ q ≠ 0) संख्या वृक्ष बनाती हैं। वे संख्याएँ जिन्हें p/q के रूप में नहीं लिखा जा सकता (जैसे √2, √3, π) अपरिमेय संख्याएँ हैं जिनका दशमलव प्रसार अनवसानी अनावर्ती होता है। परिमेय और अपरिमेय संख्याएँ मिलकर वास्तविक संख्याएँ बनाती हैं।"
            ),
            definitions = listOf(
                BilingualText("Rational Number: A number r is rational if r = p/q where p, q are integers and q ≠ 0.", "परिमेय संख्या: वह संख्या जिसे p/q के रूप में लिखा जा सके जहाँ p, q पूर्णांक हैं और q ≠ 0 है।"),
                BilingualText("Irrational Number: Real number with non-terminating non-recurring decimal expansion.", "अपरिमेय संख्या: वह वास्तविक संख्या जिसका दशमलव प्रसार असांत और अनावर्ती हो।")
            ),
            keyPoints = listOf(
                BilingualText("Between any two distinct rational numbers, there are infinitely many rational numbers.", "किन्हीं दो परिमेय संख्याओं के बीच अपरिमित रूप से अनेक परिमेय संख्याएँ होती हैं।"),
                BilingualText("Rationalisation removes radical signs from denominators using conjugates like (a + √b)(a - √b) = a² - b.", "हर के परिमेयीकरण में संयुग्मी (a + √b)(a - √b) = a² - b का उपयोग किया जाता है।")
            ),
            summary = BilingualText(
                "Every real number corresponds to a unique point on the number line. Decimal expansions of rationals are either terminating or non-terminating recurring.",
                "प्रत्येक वास्तविक संख्या संख्या रेखा पर एक अद्वितीय बिंदु को दर्शाती है।"
            ),
            qaItems = listOf(
                QaItem(
                    id = "math_ch1_q1",
                    tier = QuestionTier.NCERT_TEXTBOOK,
                    officialNcertLabel = true,
                    question = BilingualText(
                        "NCERT Ex 1.1 Q1: Is zero a rational number? Can you write it in the form p/q, where p and q are integers and q ≠ 0?",
                        "NCERT प्रश्नावली 1.1 प्र.1: क्या शून्य एक परिमेय संख्या है? क्या आप इसे p/q के रूप में लिख सकते हैं, जहाँ p और q पूर्णांक हैं और q ≠ 0 है?"
                    ),
                    answer = BilingualText(
                        "Yes, zero is a rational number. It can be written as 0/1, 0/2, or 0/(-5), where p = 0 and q is any non-zero integer.",
                        "हाँ, शून्य एक परिमेय संख्या है। इसे 0/1, 0/2 आदि के रूप में लिखा जा सकता है, जहाँ p = 0 और q कोई भी शून्येतर पूर्णांक है।"
                    )
                ),
                QaItem(
                    id = "math_ch1_q2",
                    tier = QuestionTier.NCERT_TEXTBOOK,
                    officialNcertLabel = true,
                    question = BilingualText(
                        "NCERT Ex 1.1 Q2: Find six rational numbers between 3 and 4.",
                        "NCERT प्रश्नावली 1.1 प्र.2: 3 और 4 के बीच में छः परिमेय संख्याएँ ज्ञात कीजिए।"
                    ),
                    answer = BilingualText(
                        "Multiply numerator and denominator by 7: 3 = 21/7 and 4 = 28/7. Six rational numbers are 22/7, 23/7, 24/7, 25/7, 26/7, 27/7.",
                        "दोनों संख्याओं को 7 से गुणा-भाग करने पर 21/7 और 28/7 प्राप्त होते हैं। अतः छः परिमेय संख्याएँ: 22/7, 23/7, 24/7, 25/7, 26/7, 27/7।"
                    )
                ),
                QaItem(
                    id = "math_ch1_q3",
                    tier = QuestionTier.VERY_SHORT,
                    question = BilingualText("Simplify: (64)^(1/2)", "सरल कीजिए: (64)^(1/2)"),
                    answer = BilingualText("(8²)^(1/2) = 8.", "(8²)^(1/2) = 8।")
                ),
                QaItem(
                    id = "math_ch1_q4",
                    tier = QuestionTier.SHORT,
                    question = BilingualText("Rationalise the denominator of 1 / (√7 - √6).", "1 / (√7 - √6) के हर का परिमेयीकरण कीजिए।"),
                    answer = BilingualText("Multiply top & bottom by (√7 + √6): (√7 + √6) / (7 - 6) = √7 + √6.", "अंश व हर में (√7 + √6) से गुणा करने पर: (√7 + √6) / (7 - 6) = √7 + √6।")
                ),
                QaItem(
                    id = "math_ch1_q5",
                    tier = QuestionTier.LONG,
                    question = BilingualText("Express 0.4777... (0.4̄7) in the form p/q where p, q are integers and q ≠ 0.", "0.4777... को p/q के रूप में व्यक्त कीजिए।"),
                    answer = BilingualText("Let x = 0.4777... => 10x = 4.777... and 100x = 47.777... Subtracting: 90x = 43 => x = 43/90.", "माना x = 0.4777... तो 10x = 4.777... और 100x = 47.777...। घटाने पर 90x = 43 => x = 43/90।")
                )
            ),
            practiceExercise = listOf(
                BilingualText("1. Find five rational numbers between 3/5 and 4/5.", "1. 3/5 और 4/5 के बीच पाँच परिमेय संख्याएँ ज्ञात कीजिए।"),
                BilingualText("2. Evaluate (125)^(-1/3) and (16)^(3/4).", "2. (125)^(-1/3) और (16)^(3/4) का मान ज्ञात कीजिए।")
            )
        ),
        ChapterContent(
            id = "math_ch2",
            subjectId = "math",
            subStream = "Algebra",
            chapterNumber = 2,
            title = BilingualText("Polynomials", "बहुपद"),
            intro = BilingualText("Learn degree of polynomials, zeroes, Remainder Theorem, Factor Theorem, and algebraic identities.", "बहुपद की घात, शून्यक, शेषफल प्रमेय, गुणनखंड प्रमेय और बीजीय सर्वसमिकाएँ सीखें।"),
            explanation = BilingualText("A polynomial p(x) in one variable has non-negative integer exponents. Its degree is the highest power of x. By Factor Theorem, (x - a) is a factor of p(x) if and only if p(a) = 0.", "एक चर वाले बहुपद में चर के घातांक पूर्ण संख्या होते हैं। गुणनखंड प्रमेय के अनुसार यदि p(a) = 0 है तो (x - a), p(x) का एक गुणनखंड होता है।"),
            definitions = listOf(
                BilingualText("Zero of a Polynomial: A real number c such that p(c) = 0.", "बहुपद का शून्यक: वह वास्तविक संख्या c जिसके लिए p(c) = 0 हो।")
            ),
            keyPoints = listOf(
                BilingualText("(x + y + z)² = x² + y² + z² + 2xy + 2yz + 2zx", "(x + y + z)² = x² + y² + z² + 2xy + 2yz + 2zx"),
                BilingualText("If x + y + z = 0, then x³ + y³ + z³ = 3xyz", "यदि x + y + z = 0, तो x³ + y³ + z³ = 3xyz")
            ),
            summary = BilingualText("Master cubic identities and splitting the middle term for quadratic factorisation.", "द्विघात गुणनखंड और त्रिघाती सर्वसमिकाओं का अभ्यास करें।"),
            qaItems = listOf(
                QaItem(
                    id = "math_ch2_q1",
                    tier = QuestionTier.NCERT_TEXTBOOK,
                    officialNcertLabel = true,
                    question = BilingualText("NCERT Ex 2.2 Q1: Find the value of the polynomial 5x - 4x² + 3 at x = 0 and x = -1.", "NCERT प्रश्नावली 2.2 प्र.1: बहुपद 5x - 4x² + 3 का मान x = 0 और x = -1 पर ज्ञात कीजिए।"),
                    answer = BilingualText("At x = 0: p(0) = 3. At x = -1: p(-1) = 5(-1) - 4(1) + 3 = -6.", "x = 0 पर p(0) = 3 तथा x = -1 पर p(-1) = -5 - 4 + 3 = -6।")
                ),
                QaItem(
                    id = "math_ch2_q2",
                    tier = QuestionTier.SHORT,
                    question = BilingualText("Factorise 12x² - 7x + 1 using splitting the middle term.", "मध्य पद को विभक्त कर 12x² - 7x + 1 के गुणनखंड कीजिए।"),
                    answer = BilingualText("12x² - 4x - 3x + 1 = 4x(3x - 1) - 1(3x - 1) = (3x - 1)(4x - 1).", "12x² - 4x - 3x + 1 = (3x - 1)(4x - 1)।")
                )
            ),
            practiceExercise = listOf(
                BilingualText("Evaluate 105 × 106 without direct multiplication using algebraic identities.", "सीधे गुणा किए बिना सर्वसमिका से 105 × 106 का मान ज्ञात कीजिए।")
            )
        ),
        ChapterContent(
            id = "math_ch3", subjectId = "math", subStream = "Geometry", chapterNumber = 3,
            title = BilingualText("Coordinate Geometry", "निर्देशांक ज्यामिति"),
            intro = BilingualText("Plot points on the Cartesian plane using x-axis (abscissa) and y-axis (ordinate).", "कार्तीय तल पर भुज (x) और कोटि (y) की सहायता से बिंदु अंकित करना सीखें।"),
            explanation = BilingualText("Two perpendicular axes intersect at Origin (0,0) dividing the plane into 4 Quadrants: (+,+), (-,+), (-,-), (+,-).", "दो लंबवत अक्ष मूल बिंदु (0,0) पर मिलते हैं और तल को चार चतुर्थांशों में बाँटते हैं।"),
            definitions = listOf(BilingualText("Abscissa is x-coordinate; Ordinate is y-coordinate.", "भुज x-निर्देशांक है और कोटि y-निर्देशांक है।")),
            keyPoints = listOf(BilingualText("Any point on the x-axis has coordinates (x, 0).", "x-अक्ष पर स्थित किसी बिंदु के निर्देशांक (x, 0) होते हैं।")),
            summary = BilingualText("Sign conventions quickly identify quadrant locations.", "चिह्न परिपाटी से चतुर्थांश तुरंत पहचाने जा सकते हैं।"),
            qaItems = listOf(
                QaItem("math_ch3_q1", QuestionTier.VERY_SHORT, BilingualText("In which quadrant does (-3, 5) lie?", "बिंदु (-3, 5) किस चतुर्थांश में है?"), BilingualText("Second Quadrant (-, +).", "द्वितीय चतुर्थांश (-, +)।"))
            ),
            practiceExercise = listOf(BilingualText("Plot A(2,3), B(-2,3), C(-2,-3), D(2,-3) and identify the figure.", "A(2,3), B(-2,3), C(-2,-3), D(2,-3) आलेखित करें।"))
        ),
        ChapterContent(
            id = "math_ch4", subjectId = "math", subStream = "Algebra", chapterNumber = 4,
            title = BilingualText("Linear Equations in Two Variables", "दो चरों वाले रैखिक समीकरण"),
            intro = BilingualText("Represent ax + by + c = 0 and find infinitely many solutions.", "ax + by + c = 0 का मानक रूप और इसके अपरिमित हल समझें।"),
            explanation = BilingualText("A linear equation in two variables has infinitely many solutions, each representing a point on a straight line.", "दो चरों वाले रैखिक समीकरण के अपरिमित रूप से अनेक हल होते हैं।"),
            definitions = listOf(BilingualText("Standard Form: ax + by + c = 0 where a, b are not both zero.", "मानक रूप: ax + by + c = 0।")),
            keyPoints = listOf(BilingualText("x = 0 is the equation of the y-axis.", "x = 0, y-अक्ष का समीकरण है।")),
            summary = BilingualText("Substitute convenient values of x to compute corresponding y values.", "x के मान रखकर आसानी से हल ज्ञात करें।"),
            qaItems = listOf(
                QaItem("math_ch4_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex 4.1 Q1: The cost of a notebook is twice the cost of a pen. Write a linear equation in two variables.", "NCERT प्रश्नावली 4.1 प्र.1: एक नोटबुक की कीमत एक कलम की कीमत से दोगुनी है। इसे दो चरों वाले रैखिक समीकरण में लिखें।"), BilingualText("Let notebook cost = ₹x and pen = ₹y. Equation: x = 2y => x - 2y = 0.", "माना नोटबुक = ₹x और कलम = ₹y, तो x - 2y = 0।"), true)
            ),
            practiceExercise = listOf(BilingualText("Find 4 solutions for 2x + y = 7.", "2x + y = 7 के 4 हल ज्ञात कीजिए।"))
        ),
        ChapterContent(
            id = "math_ch5", subjectId = "math", subStream = "Geometry", chapterNumber = 5,
            title = BilingualText("Introduction to Euclid's Geometry", "यूक्लिड की ज्यामिति का परिचय"),
            intro = BilingualText("Understand axioms, postulates, and geometric theorems.", "अभिगृहीत, अभिधारणाएँ और ज्यामितीय प्रमेय समझें।"),
            explanation = BilingualText("Euclid compiled 5 postulates and 7 axioms such as 'Things which are equal to the same thing are equal to one another'.", "यूक्लिड ने 5 अभिधारणाएँ और अभिगृहीत प्रस्तुत किए।"),
            definitions = listOf(BilingualText("A line has breadthless length.", "एक रेखा चौड़ाई रहित लंबाई होती है।")),
            keyPoints = listOf(BilingualText("The whole is greater than the part.", "पूर्ण अपने भाग से बड़ा होता है।")),
            summary = BilingualText("Distinguish general axioms from geometry-specific postulates.", "अभिगृहीत और अभिधारणा में अंतर समझें।"),
            qaItems = listOf(
                QaItem("math_ch5_q1", QuestionTier.SHORT, BilingualText("If AC = BD, prove that AB = CD when points A, B, C, D lie on a line in order.", "यदि रेखा पर A, B, C, D क्रम में हैं और AC = BD, तो सिद्ध करें AB = CD।"), BilingualText("AC = AB + BC and BD = BC + CD. Subtracting BC from both sides gives AB = CD (Euclid's Axiom 3).", "दोनों पक्षों से BC घटाने पर AB = CD प्राप्त होता है।"))
            ),
            practiceExercise = listOf(BilingualText("State Euclid's Fifth Postulate in simple words.", "यूक्लिड की पाँचवीं अभिधारणा सरल शब्दों में लिखें।"))
        ),
        ChapterContent(
            id = "math_ch6", subjectId = "math", subStream = "Geometry", chapterNumber = 6,
            title = BilingualText("Lines and Angles", "रेखाएँ और कोण"),
            intro = BilingualText("Study linear pairs, vertically opposite angles, and parallel lines with transversals.", "रैखिक युग्म, शीर्षाभिमुख कोण और तिर्यक रेखा द्वारा बने कोण पढ़ें।"),
            explanation = BilingualText("When a transversal intersects two parallel lines, corresponding angles are equal, alternate interior angles are equal, and co-interior angles sum to 180°.", "दो समांतर रेखाओं को तिर्यक रेखा काटने पर संगत व एकांतर अंतः कोण बराबर होते हैं।"),
            definitions = listOf(BilingualText("Linear Pair: Adjacent angles on a straight line summing to 180°.", "रैखिक युग्म: सीधी रेखा पर बने आसन्न कोण जिनका योग 180° होता है।")),
            keyPoints = listOf(BilingualText("Vertically opposite angles are always equal.", "शीर्षाभिमुख कोण सदैव बराबर होते हैं।")),
            summary = BilingualText("Apply angle sum and parallel line theorems systematically.", "कोण योग और समांतर रेखा के गुण लागू करें।"),
            qaItems = listOf(
                QaItem("math_ch6_q1", QuestionTier.SHORT, BilingualText("Two complementary angles are in ratio 4:5. Find both angles.", "दो पूरक कोणों का अनुपात 4:5 है। दोनों कोण ज्ञात करें।"), BilingualText("4x + 5x = 90° => x = 10°. Angles are 40° and 50°.", "9x = 90° => x = 10°। कोण 40° और 50° हैं।"))
            ),
            practiceExercise = listOf(BilingualText("Prove that vertically opposite angles formed by two intersecting lines are equal.", "सिद्ध करें कि दो प्रतिच्छेदी रेखाओं से बने शीर्षाभिमुख कोण समान होते हैं।"))
        ),
        ChapterContent(
            id = "math_ch7", subjectId = "math", subStream = "Geometry", chapterNumber = 7,
            title = BilingualText("Triangles", "त्रिभुज"),
            intro = BilingualText("Congruence rules: SAS, ASA, AAS, SSS, RHS and properties of isosceles triangles.", "सर्वांगसमता नियम (SAS, ASA, SSS, RHS) और समद्विबाहु त्रिभुज के गुण।"),
            explanation = BilingualText("Two triangles are congruent if their sides and angles match under SAS, ASA, AAS, SSS, or RHS criteria. Angles opposite to equal sides of an isosceles triangle are equal.", "समान भुजाओं के सम्मुख कोण बराबर होते हैं।"),
            definitions = listOf(BilingualText("CPCT: Corresponding Parts of Congruent Triangles.", "CPCT: सर्वांगसम त्रिभुजों के संगत भाग बराबर होते हैं।")),
            keyPoints = listOf(BilingualText("Sum of any two sides of a triangle is greater than the third side.", "त्रिभुज की किन्हीं दो भुजाओं का योग तीसरी से बड़ा होता है।")),
            summary = BilingualText("Always state vertices in exact correspondence when writing congruence.", "सर्वांगसमता में शीर्षों का सही क्रम लिखें।"),
            qaItems = listOf(
                QaItem("math_ch7_q1", QuestionTier.SHORT, BilingualText("In ΔABC, AB = AC and ∠B = 50°. Find ∠A.", "ΔABC में AB = AC और ∠B = 50° है, तो ∠A ज्ञात करें।"), BilingualText("Since AB = AC, ∠C = ∠B = 50°. Thus ∠A = 180° - 100° = 80°.", "∠C = 50°, अतः ∠A = 180° - 100° = 80°।"))
            ),
            practiceExercise = listOf(BilingualText("Prove that angles opposite to equal sides of an isosceles triangle are equal.", "सिद्ध करें कि समद्विबाहु त्रिभुज की समान भुजाओं के सम्मुख कोण बराबर होते हैं।"))
        ),
        ChapterContent(
            id = "math_ch8", subjectId = "math", subStream = "Geometry", chapterNumber = 8,
            title = BilingualText("Quadrilaterals", "चतुर्भुज"),
            intro = BilingualText("Properties of parallelograms, rectangles, rhombuses, squares, and Mid-point Theorem.", "समांतर चतुर्भुज के प्रकार और मध्य-बिंदु प्रमेय।"),
            explanation = BilingualText("A diagonal divides a parallelogram into two congruent triangles. Mid-point Theorem: The line segment joining mid-points of two sides of a triangle is parallel to the third side and half its length.", "मध्य-बिंदु प्रमेय: किसी त्रिभुज की दो भुजाओं के मध्य-बिंदुओं को मिलाने वाला रेखाखंड तीसरी भुजा के समांतर और उसका आधा होता है।"),
            definitions = listOf(BilingualText("Rhombus: Parallelogram with all four sides equal and diagonals bisecting at 90°.", "समचतुर्भुज: जिसकी चारों भुजाएँ समान और विकर्ण लंब समद्विभाजक होते हैं।")),
            keyPoints = listOf(BilingualText("Diagonals of a rectangle are equal and bisect each other.", "आयत के विकर्ण बराबर होते हैं।")),
            summary = BilingualText("Mid-point Theorem is a favourite 4-mark proof in CBSE exams.", "मध्य-बिंदु प्रमेय परीक्षा के लिए अत्यंत महत्वपूर्ण है।"),
            qaItems = listOf(
                QaItem("math_ch8_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex 8.1 Q1: If the diagonals of a parallelogram are equal, then show that it is a rectangle.", "NCERT प्रश्नावली 8.1 प्र.1: यदि एक समांतर चतुर्भुज के विकर्ण बराबर हों, तो दर्शाइए कि वह एक आयत है।"), BilingualText("Prove ΔABC ≅ ΔBAD by SSS (AC=BD, BC=AD, AB=AB) => ∠A = ∠B. Since ∠A + ∠B = 180°, each is 90°, hence a rectangle.", "SSS द्वारा ΔABC ≅ ΔBAD सिद्ध करें, जिससे ∠A = ∠B = 90° होगा। अतः यह आयत है।"), true)
            ),
            practiceExercise = listOf(BilingualText("Angles of a quadrilateral are in ratio 3:5:9:13. Find all angles.", "चतुर्भुज के कोण 3:5:9:13 अनुपात में हैं; सभी कोण ज्ञात करें।"))
        ),
        ChapterContent(
            id = "math_ch9", subjectId = "math", subStream = "Geometry", chapterNumber = 9,
            title = BilingualText("Circles", "वृत्त"),
            intro = BilingualText("Chords, perpendicular from centre, cyclic quadrilaterals, and angle subtended by an arc.", "जीवाएँ, केंद्र से लंब, चक्रीय चतुर्भुज और चाप द्वारा अंतरित कोण।"),
            explanation = BilingualText("The angle subtended by an arc at the centre is double the angle subtended by it at any point on the remaining part of the circle. Opposite angles of a cyclic quadrilateral sum to 180°.", "केंद्र पर बना कोण शेष परिधि पर बने कोण का दोगुना होता है। चक्रीय चतुर्भुज के सम्मुख कोणों का योग 180° होता है।"),
            definitions = listOf(BilingualText("Cyclic Quadrilateral: All four vertices lie on a circle.", "चक्रीय चतुर्भुज: जिसके चारों शीर्ष वृत्त की परिधि पर हों।")),
            keyPoints = listOf(BilingualText("Angle in a semicircle is a right angle (90°).", "अर्धवृत्त में बना कोण समकोण (90°) होता है।")),
            summary = BilingualText("Use equal chords subtend equal angles at the centre for proofs.", "समान जीवाएँ केंद्र पर समान कोण अंतरित करती हैं।"),
            qaItems = listOf(
                QaItem("math_ch9_q1", QuestionTier.SHORT, BilingualText("If an arc subtends 110° at the centre, find the angle subtended on the remaining circle.", "यदि कोई चाप केंद्र पर 110° कोण बनाता है, तो परिधि पर बना कोण क्या होगा?"), BilingualText("Half of 110° = 55°.", "110° का आधा = 55°।"))
            ),
            practiceExercise = listOf(BilingualText("Prove that equal chords of a circle are equidistant from the centre.", "सिद्ध करें कि वृत्त की समान जीवाएँ केंद्र से समदूरस्थ होती हैं।"))
        ),
        ChapterContent(
            id = "math_ch10", subjectId = "math", subStream = "Mensuration", chapterNumber = 10,
            title = BilingualText("Heron's Formula", "हीरोन का सूत्र"),
            intro = BilingualText("Calculate the area of any triangle when all three sides are known.", "जब त्रिभुज की तीनों भुजाएँ ज्ञात हों तो क्षेत्रफल निकालें।"),
            explanation = BilingualText("Semi-perimeter s = (a + b + c)/2. Area = √[s(s - a)(s - b)(s - c)].", "अर्ध-परिमाप s = (a+b+c)/2, क्षेत्रफल = √[s(s-a)(s-b)(s-c)]।"),
            definitions = listOf(BilingualText("Semi-perimeter s = half of perimeter.", "अर्ध-परिमाप s = परिमाप का आधा।")),
            keyPoints = listOf(BilingualText("For equilateral triangle of side a, Area = (√3 / 4) a².", "समबाहु त्रिभुज का क्षेत्रफल = (√3 / 4) a²।")),
            summary = BilingualText("Factor inside the square root before multiplying huge numbers.", "वर्गमूल के अंदर पहले गुणनखंड करें।"),
            qaItems = listOf(
                QaItem("math_ch10_q1", QuestionTier.SHORT, BilingualText("Find the area of a triangle with sides 13 cm, 14 cm, and 15 cm.", "13 सेमी, 14 सेमी और 15 सेमी भुजाओं वाले त्रिभुज का क्षेत्रफल ज्ञात करें।"), BilingualText("s = (13+14+15)/2 = 21. Area = √(21×8×7×6) = √(7056) = 84 cm².", "s = 21, क्षेत्रफल = √(21×8×7×6) = 84 वर्ग सेमी।"))
            ),
            practiceExercise = listOf(BilingualText("Sides of a triangle are in ratio 12:17:25 and perimeter is 540 cm. Find its area.", "भुजाओं का अनुपात 12:17:25 और परिमाप 540 सेमी है। क्षेत्रफल ज्ञात करें।"))
        ),
        ChapterContent(
            id = "math_ch11", subjectId = "math", subStream = "Mensuration", chapterNumber = 11,
            title = BilingualText("Surface Areas and Volumes", "पृष्ठीय क्षेत्रफल और आयतन"),
            intro = BilingualText("CSA, TSA, and Volume of Right Circular Cones, Spheres, and Hemispheres.", "शंकु, गोले और अर्धगोले का पृष्ठीय क्षेत्रफल एवं आयतन।"),
            explanation = BilingualText("Cone: l² = r² + h², CSA = πrl, Volume = (1/3)πr²h. Sphere: SA = 4πr², Volume = (4/3)πr³.", "शंकु का वक्र पृष्ठ πrl, आयतन (1/3)πr²h तथा गोले का आयतन (4/3)πr³ होता है।"),
            definitions = listOf(BilingualText("Slant height l = √(r² + h²).", "तिर्यक ऊँचाई l = √(r² + h²) है।")),
            keyPoints = listOf(BilingualText("Hemisphere TSA = 3πr² while CSA = 2πr².", "अर्धगोले का कुल पृष्ठीय क्षेत्रफल 3πr² होता है।")),
            summary = BilingualText("Keep π = 22/7 unless π = 3.14 is stated.", "जब तक कहा न जाए, π = 22/7 लें।"),
            qaItems = listOf(
                QaItem("math_ch11_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex 11.1 Q1: Diameter of base of a cone is 10.5 cm and its slant height is 10 cm. Find its curved surface area.", "NCERT प्रश्नावली 11.1 प्र.1: एक शंकु के आधार का व्यास 10.5 सेमी और तिर्यक ऊँचाई 10 सेमी है। वक्र पृष्ठीय क्षेत्रफल ज्ञात करें।"), BilingualText("r = 10.5/2 = 5.25 cm, l = 10 cm. CSA = (22/7) × 5.25 × 10 = 165 cm².", "r = 5.25 सेमी, CSA = (22/7) × 5.25 × 10 = 165 वर्ग सेमी।"), true)
            ),
            practiceExercise = listOf(BilingualText("Find the volume of a sphere whose surface area is 154 cm².", "उस गोले का आयतन ज्ञात करें जिसका पृष्ठीय क्षेत्रफल 154 वर्ग सेमी है।"))
        ),
        ChapterContent(
            id = "math_ch12", subjectId = "math", subStream = "Statistics", chapterNumber = 12,
            title = BilingualText("Statistics", "सांख्यिकी"),
            intro = BilingualText("Graphical representation of data using Bar Graphs, Histograms (uniform & varying width), and Frequency Polygons.", "दंड आलेख, आयतचित्र और बारंबारता बहुभुज द्वारा आँकड़ों का निरूपण।"),
            explanation = BilingualText("When class widths vary in a histogram, adjust rectangle heights using Adjusted Frequency = (Minimum class size / Class size) × Frequency.", "असमान वर्ग अंतराल वाले आयतचित्र में समायोजित बारंबारता का उपयोग होता है।"),
            definitions = listOf(BilingualText("Class Mark = (Upper Limit + Lower Limit) / 2.", "वर्ग चिह्न = (ऊपरी सीमा + निचली सीमा) / 2।")),
            keyPoints = listOf(BilingualText("Use a kink (zig-zag) on axes when scale does not start from zero.", "यदि स्केल शून्य से शुरू न हो तो अक्ष पर किंक (जिग-जैग) लगाएँ।")),
            summary = BilingualText("Always label axes, scale, and units clearly.", "हमेशा अक्षों पर पैमाना और इकाई लिखें।"),
            qaItems = listOf(
                QaItem("math_ch12_q1", QuestionTier.VERY_SHORT, BilingualText("Find the class mark of interval 140 - 150.", "वर्ग अंतराल 140 - 150 का वर्ग चिह्न बताइए।"), BilingualText("(140 + 150)/2 = 145.", "(140 + 150)/2 = 145।"))
            ),
            practiceExercise = listOf(BilingualText("Draw a histogram and frequency polygon for daily wages of 40 workers.", "40 श्रमिकों की मजदूरी का आयतचित्र बनाएँ।"))
        )
    )

    val scienceChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "sci_ch1", subjectId = "science", subStream = "Chemistry", chapterNumber = 1,
            title = BilingualText("Matter in Our Surroundings", "हमारे आस-पास के पदार्थ"),
            intro = BilingualText("States of matter, particle characteristics, evaporation, and latent heat.", "पदार्थ की अवस्थाएँ, कणों के गुण, वाष्पीकरण और गुप्त ऊष्मा।"),
            explanation = BilingualText("Matter is made of tiny particles that have space between them, move continuously, and attract one another. Evaporation causes cooling because particles absorb latent heat of vaporisation from surroundings.", "पदार्थ सूक्ष्म कणों से बना है जिनमें रिक्त स्थान होता है और वे निरंतर गतिशील रहते हैं। वाष्पीकरण से शीतलता आती है।"),
            definitions = listOf(
                BilingualText("Sublimation: Direct change of solid to gas without passing through liquid state.", "ऊर्ध्वपातन: ठोस का बिना द्रव में बदले सीधे गैस में परिवर्तन।"),
                BilingualText("Latent Heat of Vaporisation: Heat required to change 1 kg liquid to gas at atmospheric pressure at boiling point.", "वाष्पीकरण की गुप्त ऊष्मा: 1 किग्रा द्रव को क्वथनांक पर गैस में बदलने हेतु आवश्यक ऊष्मा।")
            ),
            keyPoints = listOf(BilingualText("Kelvin = Celsius + 273.15 (approx + 273).", "केल्विन = सेल्सियस + 273।")),
            summary = BilingualText("Rate of evaporation increases with surface area, temperature, wind speed, and decreases with humidity.", "सतही क्षेत्रफल, तापमान व वायु गति बढ़ने पर वाष्पीकरण बढ़ता है।"),
            qaItems = listOf(
                QaItem("sci_ch1_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT In-text Q1: Convert the following temperatures to Celsius scale: (a) 300 K (b) 573 K.", "NCERT प्रश्न: निम्नलिखित तापमानों को सेल्सियस इकाई में बदलें: (a) 300 K (b) 573 K।"), BilingualText("(a) 300 - 273 = 27°C. (b) 573 - 273 = 300°C.", "(a) 300 - 273 = 27°C, (b) 573 - 273 = 300°C।"), true),
                QaItem("sci_ch1_q2", QuestionTier.SHORT, BilingualText("Why does a desert cooler cool better on a hot dry day?", "गर्म एवं शुष्क दिन में कूलर अधिक ठंडा क्यों करता है?"), BilingualText("High temperature and low humidity increase the rate of evaporation of water, absorbing more heat.", "उच्च तापमान और कम आर्द्रता से वाष्पीकरण तेजी से होता है।"))
            ),
            practiceExercise = listOf(BilingualText("Why do we wear cotton clothes in summer?", "गर्मियों में हम सूती कपड़े क्यों पहनते हैं?"))
        ),
        ChapterContent(
            id = "sci_ch2", subjectId = "science", subStream = "Chemistry", chapterNumber = 2,
            title = BilingualText("Is Matter Around Us Pure?", "क्या हमारे आस-पास के पदार्थ शुद्ध हैं?"),
            intro = BilingualText("Elements, compounds, homogeneous vs heterogeneous mixtures, colloids, and solutions.", "तत्व, यौगिक, समांगी व विषमांगी मिश्रण, कोलाइड और विलयन।"),
            explanation = BilingualText("Solutions are homogeneous (< 1 nm particles, no Tyndall effect). Colloids scatter light (Tyndall effect) and do not settle. Concentration % (m/m) = (Mass of solute / Mass of solution) × 100.", "विलयन समांगी होते हैं। कोलाइड टिंडल प्रभाव दर्शाते हैं।"),
            definitions = listOf(BilingualText("Tyndall Effect: Scattering of a beam of light by colloidal particles.", "टिंडल प्रभाव: कोलाइडी कणों द्वारा प्रकाश की किरण का प्रकीर्णन।")),
            keyPoints = listOf(BilingualText("Compounds have fixed composition; mixtures have variable composition.", "यौगिकों का संघटन निश्चित होता है।")),
            summary = BilingualText("Distinguish physical changes from chemical changes.", "भौतिक और रासायनिक परिवर्तनों में अंतर समझें।"),
            qaItems = listOf(
                QaItem("sci_ch2_q1", QuestionTier.SHORT, BilingualText("A solution contains 40 g common salt in 320 g water. Calculate concentration in terms of mass by mass %.", "320 ग्राम जल में 40 ग्राम नमक घुला है। द्रव्यमान प्रतिशत सांद्रता निकालें।"), BilingualText("Total mass = 40 + 320 = 360 g. Concentration = (40/360)×100 = 11.1%.", "कुल द्रव्यमान = 360 ग्राम। सांद्रता = (40/360)×100 = 11.1%।"))
            ),
            practiceExercise = listOf(BilingualText("Differentiate between true solution, suspension, and colloid.", "विलयन, निलंबन और कोलाइड में अंतर लिखें।"))
        ),
        ChapterContent(
            id = "sci_ch3", subjectId = "science", subStream = "Chemistry", chapterNumber = 3,
            title = BilingualText("Atoms and Molecules", "परमाणु एवं अणु"),
            intro = BilingualText("Laws of chemical combination, Dalton's atomic theory, valency, and molecular mass.", "रासायनिक संयोजन के नियम, डाल्टन सिद्धांत, संयोजकता और आण्विक द्रव्यमान।"),
            explanation = BilingualText("Law of Conservation of Mass: Mass can neither be created nor destroyed in a chemical reaction. Law of Constant Proportions: Elements combine in a fixed ratio by mass (e.g., H₂O is 1:8).", "द्रव्यमान संरक्षण के नियम के अनुसार रासायनिक अभिक्रिया में द्रव्यमान का न तो सृजन होता है और न विनाश।"),
            definitions = listOf(BilingualText("Atomicity: Number of atoms constituting a molecule (O₂ is diatomic).", "परमाणुकता: किसी अणु की संरचना में प्रयुक्त परमाणुओं की संख्या।")),
            keyPoints = listOf(BilingualText("Cross-over valencies to write chemical formulae like Al₂(SO₄)₃.", "रासायनिक सूत्र लिखने हेतु संयोजकताओं का क्रॉस-ओवर करें।")),
            summary = BilingualText("Calculate formula unit mass accurately using atomic masses.", "परमाणु द्रव्यमान से सूत्र इकाई द्रव्यमान ज्ञात करें।"),
            qaItems = listOf(
                QaItem("sci_ch3_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex Q4: Write the chemical formulae of: (a) Magnesium chloride (b) Calcium oxide (c) Aluminium chloride.", "NCERT अभ्यास प्र.4: रासायनिक सूत्र लिखें: (a) मैग्नीशियम क्लोराइड (b) कैल्सियम ऑक्साइड (c) ऐलुमिनियम क्लोराइड।"), BilingualText("(a) MgCl₂ (b) CaO (c) AlCl₃.", "(a) MgCl₂, (b) CaO, (c) AlCl₃।"), true)
            ),
            practiceExercise = listOf(BilingualText("Calculate molecular mass of HNO₃ (H=1, N=14, O=16).", "HNO₃ का आण्विक द्रव्यमान ज्ञात कीजिए।"))
        ),
        ChapterContent(
            id = "sci_ch4", subjectId = "science", subStream = "Chemistry", chapterNumber = 4,
            title = BilingualText("Structure of the Atom", "परमाणु की संरचना"),
            intro = BilingualText("Thomson, Rutherford, and Bohr models, isotopes, isobars, and electronic configuration.", "थॉमसन, रदरफोर्ड और बोर मॉडल, समस्थानिक, समभारिक और इलेक्ट्रॉनिक विन्यास।"),
            explanation = BilingualText("Bohr's orbits have discrete energy levels (K, L, M, N) with max electrons 2n². Atomic Number Z = protons; Mass Number A = protons + neutrons.", "बोर के कक्षों में अधिकतम 2n² इलेक्ट्रॉन हो सकते हैं। परमाणु संख्या प्रोटॉन के बराबर होती है।"),
            definitions = listOf(BilingualText("Isotopes: Same atomic number, different mass number (e.g., ¹²C and ¹⁴C).", "समस्थानिक: समान परमाणु संख्या परंतु भिन्न द्रव्यमान संख्या।")),
            keyPoints = listOf(BilingualText("Outermost shell cannot hold more than 8 electrons (octet rule).", "सबसे बाहरी कक्ष में अधिकतम 8 इलेक्ट्रॉन हो सकते हैं।")),
            summary = BilingualText("Valency depends on valence electrons in the outermost shell.", "संयोजकता बाह्यतम कक्ष के इलेक्ट्रॉनों पर निर्भर करती है।"),
            qaItems = listOf(
                QaItem("sci_ch4_q1", QuestionTier.SHORT, BilingualText("Write electronic configuration and valency of Chlorine (Z=17).", "क्लोरीन (Z=17) का इलेक्ट्रॉनिक विन्यास व संयोजकता लिखें।"), BilingualText("Configuration: 2, 8, 7. Needs 1 electron, so Valency = 1.", "विन्यास: 2, 8, 7। संयोजकता = 1।"))
            ),
            practiceExercise = listOf(BilingualText("List two applications of isotopes in medicine and energy.", "समस्थानिकों के दो अनुप्रयोग लिखें।"))
        ),
        ChapterContent(
            id = "sci_ch5", subjectId = "science", subStream = "Biology", chapterNumber = 5,
            title = BilingualText("The Fundamental Unit of Life", "जीवन की मौलिक इकाई"),
            intro = BilingualText("Cell theory, prokaryotic vs eukaryotic cells, and cell organelles.", "कोशिका सिद्धांत, प्रोकैरियोटिक व यूकैरियोटिक कोशिकाएँ और कोशिकांग।"),
            explanation = BilingualText("Plasma membrane is selectively permeable (osmosis & diffusion). Mitochondria produce ATP (powerhouse); Lysosomes are suicide bags; Plastids (chloroplasts) occur only in plant cells.", "माइटोकॉन्ड्रिया ATP बनाता है (बिजलीघर)। लाइसोसोम को आत्मघाती थैली कहते हैं।"),
            definitions = listOf(BilingualText("Osmosis: Movement of water molecules through a selectively permeable membrane from high to low water concentration.", "परासरण: वर्णात्मक पारगम्य झिल्ली से जल के अणुओं की गति।")),
            keyPoints = listOf(BilingualText("Plant cells have a rigid cellulose cell wall and a large central vacuole.", "पादप कोशिका में सेलुलोज की कोशिका भित्ति होती है।")),
            summary = BilingualText("Compare Mitosis (growth, 2 identical cells) and Meiosis (gametes, 4 haploid cells).", "समसूत्री व अर्धसूत्री विभाजन में अंतर समझें।"),
            qaItems = listOf(
                QaItem("sci_ch5_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex Q3: How does an Amoeba obtain its food?", "NCERT अभ्यास प्र.3: अमीबा अपना भोजन कैसे प्राप्त करता है?"), BilingualText("Through endocytosis (phagocytosis): flexible plasma membrane engulfs food particle into a food vacuole.", "एंडोसाइटोसिस प्रक्रिया द्वारा अमीबा लचीली झिल्ली से भोजन को निगल लेता है।"), true)
            ),
            practiceExercise = listOf(BilingualText("Draw and label Plant Cell vs Animal Cell.", "पादप और जंतु कोशिका का नामांकित चित्र बनाएँ।"))
        ),
        ChapterContent(
            id = "sci_ch6", subjectId = "science", subStream = "Biology", chapterNumber = 6,
            title = BilingualText("Tissues", "ऊतक"),
            intro = BilingualText("Meristematic & permanent plant tissues, and epithelial, connective, muscular, nervous animal tissues.", "पादप ऊतक (विभज्योतक व स्थायी) तथा जंतु ऊतक।"),
            explanation = BilingualText("Xylem transports water & minerals (unidirectional); Phloem transports food (bidirectional). Blood is a fluid connective tissue; Neurons transmit electrical impulses.", "जाइलम जल और खनिज का परिवहन करता है, जबकि फ्लोएम भोजन का।"),
            definitions = listOf(BilingualText("Meristematic Tissue: Actively dividing plant tissue located at growing tips.", "विभज्योतक ऊतक: पौधे के वृद्धि क्षेत्रों में सक्रिय रूप से विभाजित होने वाला ऊतक।")),
            keyPoints = listOf(BilingualText("Tendons connect muscle to bone; Ligaments connect bone to bone.", "कंडरा मांसपेशी को हड्डी से तथा स्नायु हड्डी को हड्डी से जोड़ता है।")),
            summary = BilingualText("Differentiate parenchyma, collenchyma, and sclerenchyma.", "पैरेन्काइमा, कॉलेन्काइमा और स्क्लेरेन्काइमा की तुलना करें।"),
            qaItems = listOf(
                QaItem("sci_ch6_q1", QuestionTier.SHORT, BilingualText("Give three features of cardiac muscles.", "हृदय पेशी की तीन विशेषताएँ लिखें।"), BilingualText("Cylindrical, branched, uninucleate, and involuntary (never fatigue).", "बेलनाकार, शाखित, एककेंद्रकीय और अनैच्छिक।"))
            ),
            practiceExercise = listOf(BilingualText("Draw a labelled diagram of a Neuron.", "न्यूरॉन का नामांकित चित्र बनाएँ।"))
        ),
        ChapterContent(
            id = "sci_ch7", subjectId = "science", subStream = "Physics", chapterNumber = 7,
            title = BilingualText("Motion", "गति"),
            intro = BilingualText("Distance, displacement, velocity, acceleration, graphical analysis, and equations of motion.", "दूरी, विस्थापन, वेग, त्वरण, ग्राफ और गति के समीकरण।"),
            explanation = BilingualText("Three equations for uniform acceleration: v = u + at, s = ut + ½at², v² - u² = 2as. Area under v-t graph equals displacement.", "समान त्वरण के लिए: v = u + at, s = ut + ½at², v² - u² = 2as।"),
            definitions = listOf(BilingualText("Acceleration: Rate of change of velocity, a = (v - u)/t, SI unit m/s².", "त्वरण: वेग परिवर्तन की दर, मात्रक m/s²।")),
            keyPoints = listOf(BilingualText("Uniform circular motion is accelerated motion because direction changes continuously.", "एकसमान वृत्तीय गति त्वरित गति होती है।")),
            summary = BilingualText("Convert km/h to m/s by multiplying by 5/18.", "किमी/घंटा को मी/से में बदलने हेतु 5/18 से गुणा करें।"),
            qaItems = listOf(
                QaItem("sci_ch7_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT In-text Q1: An object has moved through a distance. Can it have zero displacement? Support with an example.", "NCERT प्रश्न: एक वस्तु के द्वारा कुछ दूरी तय की गई। क्या इसका विस्थापन शून्य हो सकता है? उदाहरण दें।"), BilingualText("Yes. If an object travels along a circular path and returns to its starting point, distance = 2πr but displacement = 0.", "हाँ, यदि कोई वस्तु वृत्ताकार पथ पर चलकर प्रारंभिक बिंदु पर लौट आए तो विस्थापन शून्य होगा।"), true),
                QaItem("sci_ch7_q2", QuestionTier.SHORT, BilingualText("A bus accelerates uniformly from 18 km/h to 36 km/h in 5 s. Find acceleration.", "एक बस 5 सेकंड में 18 किमी/घंटा से 36 किमी/घंटा वेग प्राप्त करती है। त्वरण ज्ञात करें।"), BilingualText("u = 5 m/s, v = 10 m/s, t = 5 s => a = (10 - 5)/5 = 1 m/s².", "u = 5 मी/से, v = 10 मी/से => a = (10 - 5)/5 = 1 मी/से²।"))
            ),
            practiceExercise = listOf(BilingualText("Derive s = ut + ½at² graphically.", "ग्राफीय विधि से s = ut + ½at² व्युत्पन्न करें।"))
        ),
        ChapterContent(
            id = "sci_ch8", subjectId = "science", subStream = "Physics", chapterNumber = 8,
            title = BilingualText("Force and Laws of Motion", "बल तथा गति के नियम"),
            intro = BilingualText("Balanced/unbalanced forces, inertia, Newton's three laws, and momentum.", "संतुलित/असंतुलित बल, जड़त्व, न्यूटन के नियम और संवेग।"),
            explanation = BilingualText("1st Law defines inertia; 2nd Law gives F = ma (rate of change of momentum); 3rd Law states every action has an equal and opposite reaction on different bodies.", "न्यूटन के द्वितीय नियम से F = ma प्राप्त होता है।"),
            definitions = listOf(BilingualText("Momentum p = m × v, SI unit kg·m/s.", "संवेग p = m × v, मात्रक kg·m/s।")),
            keyPoints = listOf(BilingualText("Mass is the measure of inertia.", "द्रव्यमान जड़त्व की माप है।")),
            summary = BilingualText("Total momentum remains conserved when net external force is zero.", "बाह्य बल शून्य होने पर कुल संवेग संरक्षित रहता है।"),
            qaItems = listOf(
                QaItem("sci_ch8_q1", QuestionTier.SHORT, BilingualText("Why does a cricketer pull his hands back while catching a fast ball?", "तेज गेंद पकड़ते समय खिलाड़ी अपने हाथ पीछे क्यों खींचता है?"), BilingualText("To increase the time taken to stop the ball, reducing the rate of change of momentum and impact force.", "समय बढ़ाने से संवेग परिवर्तन की दर कम होती है और चोट नहीं लगती।"))
            ),
            practiceExercise = listOf(BilingualText("Calculate force needed to impart 2 m/s² acceleration to a 10 kg mass.", "10 किग्रा द्रव्यमान में 2 मी/से² त्वरण हेतु आवश्यक बल निकालें।"))
        ),
        ChapterContent(
            id = "sci_ch9", subjectId = "science", subStream = "Physics", chapterNumber = 9,
            title = BilingualText("Gravitation", "गुरुत्वाकर्षण"),
            intro = BilingualText("Universal law of gravitation, free fall, mass vs weight, thrust, pressure, and Archimedes' principle.", "सार्वत्रिक गुरुत्वाकर्षण नियम, मुक्त पतन, द्रव्यमान-भार, प्रणोद, दाब और आर्किमिडीज सिद्धांत।"),
            explanation = BilingualText("F = G(M×m)/d². On Earth, g = 9.8 m/s². Weight W = m × g (changes with g, 1/6th on Moon), while mass m is constant.", "F = GMm/d²। पृथ्वी पर g = 9.8 मी/से² और चंद्रमा पर भार 1/6 गुना होता है।"),
            definitions = listOf(BilingualText("Buoyancy: Upward force exerted by a fluid on an immersed object.", "उत्प्लावन बल: द्रव द्वारा डुबोई गई वस्तु पर ऊपर की ओर लगाया गया बल।")),
            keyPoints = listOf(BilingualText("Pressure = Thrust / Area, SI unit Pascal (N/m²).", "दाब = प्रणोद / क्षेत्रफल, मात्रक पास्कल।")),
            summary = BilingualText("Objects float if their density is less than the liquid's density.", "कम घनत्व वाली वस्तुएँ द्रव में तैरती हैं।"),
            qaItems = listOf(
                QaItem("sci_ch9_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex Q6: What happens to the gravitational force between two objects if the distance between them is doubled?", "NCERT अभ्यास प्र.6: दो वस्तुओं के बीच की दूरी दोगुनी करने पर गुरुत्वाकर्षण बल पर क्या प्रभाव पड़ेगा?"), BilingualText("Since F ∝ 1/d², doubling d reduces the force to one-fourth (1/4) of its original value.", "चूँकि F ∝ 1/d², दूरी दोगुनी होने पर बल एक-चौथाई (1/4) हो जाएगा।"), true)
            ),
            practiceExercise = listOf(BilingualText("A stone is dropped from 19.6 m height. Find final velocity before touching ground.", "19.6 मीटर ऊँचाई से गिरे पत्थर का अंतिम वेग ज्ञात करें।"))
        ),
        ChapterContent(
            id = "sci_ch10", subjectId = "science", subStream = "Physics", chapterNumber = 10,
            title = BilingualText("Work and Energy", "कार्य तथा ऊर्जा"),
            intro = BilingualText("Scientific work, kinetic & potential energy, conservation of energy, and commercial power.", "वैज्ञानिक कार्य, गतिज व स्थितिज ऊर्जा, ऊर्जा संरक्षण और शक्ति।"),
            explanation = BilingualText("Work W = F × s × cosθ (1 Joule = 1 N·m). KE = ½mv², PE = mgh. Power P = W/t (1 Watt = 1 J/s). 1 kWh = 3.6 × 10⁶ J.", "कार्य W = F × s। गतिज ऊर्जा = ½mv², स्थितिज ऊर्जा = mgh तथा 1 kWh = 3.6 × 10⁶ जूल।"),
            definitions = listOf(BilingualText("1 Kilowatt-hour (unit): Energy consumed at 1000 W for 1 hour = 3.6 × 10⁶ J.", "1 किलोवाट-घंटा = 3.6 × 10⁶ जूल।")),
            keyPoints = listOf(BilingualText("Work done is zero when force is perpendicular to displacement (e.g., carrying load horizontally).", "विस्थापन और बल लंबवत होने पर कार्य शून्य होता है।")),
            summary = BilingualText("Mechanical energy (KE + PE) stays constant during free fall.", "मुक्त पतन में कुल यांत्रिक ऊर्जा अचर रहती है।"),
            qaItems = listOf(
                QaItem("sci_ch10_q1", QuestionTier.SHORT, BilingualText("Find KE of a 15 kg object moving with uniform velocity 4 m/s.", "4 मी/से वेग से चल रही 15 किग्रा वस्तु की गतिज ऊर्जा निकालें।"), BilingualText("KE = ½ × 15 × 4² = ½ × 15 × 16 = 120 J.", "KE = ½ × 15 × 16 = 120 जूल।"))
            ),
            practiceExercise = listOf(BilingualText("A lamp consumes 1000 J in 10 s. Calculate its power.", "एक लैंप 10 सेकंड में 1000 J ऊर्जा व्यय करता है; शक्ति बताएँ।"))
        ),
        ChapterContent(
            id = "sci_ch11", subjectId = "science", subStream = "Physics", chapterNumber = 11,
            title = BilingualText("Sound", "ध्वनि"),
            intro = BilingualText("Longitudinal waves, wave characteristics (v = λν), echo, reverberation, and ultrasound.", "अनुदैर्ध्य तरंगें, तरंग के गुण (v = λν), प्रतिध्वनि, अनुरणन और पराध्वनि।"),
            explanation = BilingualText("Sound requires a material medium and travels fastest in solids. Audible range for humans: 20 Hz to 20,000 Hz. Minimum distance for distinct echo in air at 22°C ≈ 17.2 m.", "ध्वनि अनुदैर्ध्य तरंग है। मनुष्य की श्रव्य सीमा 20 Hz से 20,000 Hz है। स्पष्ट प्रतिध्वनि हेतु न्यूनतम दूरी 17.2 मी है।"),
            definitions = listOf(BilingualText("Reverberation: Persistence of sound due to repeated reflections.", "अनुरणन: बार-बार परावर्तन के कारण ध्वनि का बना रहना।")),
            keyPoints = listOf(BilingualText("Pitch depends on frequency; Loudness depends on amplitude.", "तारत्व आवृत्ति पर तथा प्रबलता आयाम पर निर्भर करती है।")),
            summary = BilingualText("Ultrasound is used in echocardiography, cleaning, and flaw detection.", "पराध्वनि चिकित्सा और उद्योग में उपयोगी है।"),
            qaItems = listOf(
                QaItem("sci_ch11_q1", QuestionTier.SHORT, BilingualText("A sound wave has frequency 2 kHz and wavelength 35 cm. How long will it take to travel 1.5 km?", "2 kHz आवृत्ति व 35 सेमी तरंगदैर्ध्य वाली ध्वनि तरंग 1.5 किमी दूरी तय करने में कितना समय लेगी?"), BilingualText("v = 2000 × 0.35 = 700 m/s. Time = 1500 / 700 = 2.14 s.", "v = 700 मी/से। समय = 1500/700 = 2.14 सेकंड।"))
            ),
            practiceExercise = listOf(BilingualText("Why are ceilings of concert halls curved?", "सभागारों की छतें वक्राकार क्यों बनाई जाती हैं?"))
        ),
        ChapterContent(
            id = "sci_ch12", subjectId = "science", subStream = "Biology", chapterNumber = 12,
            title = BilingualText("Improvement in Food Resources", "खाद्य संसाधनों में सुधार"),
            intro = BilingualText("Kharif & Rabi crops, manure vs fertilisers, irrigation, animal husbandry, and pisciculture.", "खरीफ व रबी फसलें, खाद व उर्वरक, सिंचाई, पशुपालन और मत्स्य पालन।"),
            explanation = BilingualText("Crop yield improves via variety improvement (hybridisation), nutrient management (macronutrients & micronutrients), mixed cropping, inter-cropping, and crop rotation.", "संकरण, फसल चक्र, अंतराफसलीकरण और सिंचाई से उत्पादन बढ़ता है।"),
            definitions = listOf(BilingualText("Kharif Crops: Monsoon crops (June–Oct), e.g., Paddy, Maize. Rabi Crops: Winter crops (Nov–April), e.g., Wheat, Gram.", "खरीफ फसलें: वर्षा ऋतु (धान, मक्का)। रबी फसलें: शीत ऋतु (गेहूँ, चना)।")),
            keyPoints = listOf(BilingualText("Macronutrients needed in large quantities: N, P, K, Ca, Mg, S.", "मुख्य वृहद पोषक तत्व: N, P, K, Ca, Mg, S।")),
            summary = BilingualText("Composite fish culture combines surface, middle, and bottom feeders without competition.", "मिश्रित मछली संवर्धन में विभिन्न स्तरों की मछलियाँ पाली जाती हैं।"),
            qaItems = listOf(
                QaItem("sci_ch12_q1", QuestionTier.SHORT, BilingualText("Differentiate between inter-cropping and mixed cropping.", "अंतराफसलीकरण और मिश्रित फसल में अंतर लिखें।"), BilingualText("Inter-cropping grows two or more crops simultaneously in a definite row pattern; mixed cropping mixes seeds without row pattern.", "अंतराफसलीकरण में फसलें निश्चित कतार पैटर्न में उगाई जाती हैं, जबकि मिश्रित फसल में बिना पैटर्न के।"))
            ),
            practiceExercise = listOf(BilingualText("Name one Italian bee variety used for commercial honey production.", "शहद उत्पादन हेतु इटालियन मधुमक्खी की एक किस्म का नाम लिखें।"))
        )
    )

    val allFormulas: List<FormulaItem> = listOf(
        FormulaItem("f1", "math", BilingualText("Number Systems", "संख्या पद्धति"), BilingualText("Laws of Exponents", "घातांक के नियम"), "a^m · a^n = a^(m+n)  |  (a^m)^n = a^(mn)  |  a^(m/n) = (ⁿ√a)^m", BilingualText("Valid for real a > 0", "वास्तविक संख्या a > 0 हेतु मान्य")),
        FormulaItem("f2", "math", BilingualText("Polynomials", "बहुपद"), BilingualText("Algebraic Identities", "बीजीय सर्वसमिकाएँ"), "(x+y)³ = x³+y³+3xy(x+y)  |  x³+y³+z³-3xyz = (x+y+z)(x²+y²+z²-xy-yz-zx)", BilingualText("Key for factorisation", "गुणनखंड के लिए मुख्य सूत्र")),
        FormulaItem("f3", "math", BilingualText("Heron's Formula", "हीरोन का सूत्र"), BilingualText("Area of Triangle", "त्रिभुज का क्षेत्रफल"), "s = (a + b + c) / 2   |   Area = √[s(s - a)(s - b)(s - c)]", BilingualText("Works for any scalene triangle", "विषमबाहु त्रिभुज हेतु उपयोगी")),
        FormulaItem("f4", "math", BilingualText("Surface Area & Volume", "पृष्ठीय क्षेत्रफल व आयतन"), BilingualText("Cone & Sphere", "शंकु व गोला"), "Cone V = (1/3)πr²h, CSA = πrl  |  Sphere V = (4/3)πr³, SA = 4πr²", BilingualText("l = √(r² + h²)", "तिर्यक ऊँचाई l = √(r² + h²)")),
        FormulaItem("f5", "science", BilingualText("Motion", "गति"), BilingualText("Equations of Motion", "गति के समीकरण"), "v = u + at  |  s = ut + ½at²  |  v² - u² = 2as", BilingualText("For uniform acceleration a", "एकसमान त्वरण हेतु")),
        FormulaItem("f6", "science", BilingualText("Force & Gravitation", "बल व गुरुत्वाकर्षण"), BilingualText("Newton & Gravity", "न्यूटन व गुरुत्व"), "F = ma  |  p = mv  |  F = G(Mm)/d²  |  W = mg", BilingualText("G = 6.67 × 10⁻¹¹ N·m²/kg²", "g = 9.8 मी/से² पृथ्वी पर")),
        FormulaItem("f7", "science", BilingualText("Work, Energy & Sound", "कार्य, ऊर्जा व ध्वनि"), BilingualText("Energy & Wave Speed", "ऊर्जा व तरंग वेग"), "KE = ½mv²  |  PE = mgh  |  P = W/t  |  v = λν", BilingualText("1 kWh = 3.6 × 10⁶ J", "1 किलोवाट-घंटा = 3.6 × 10⁶ जूल"))
    )

    val scienceExperiments: List<ScienceExperiment> = listOf(
        ScienceExperiment(
            id = "exp_1", stream = "Chemistry",
            title = BilingualText("Verification of Law of Conservation of Mass", "द्रव्यमान संरक्षण नियम का सत्यापन"),
            aim = BilingualText("To verify that total mass of reactants equals total mass of products in a precipitation reaction.", "अवक्षेपण अभिक्रिया में अभिकारकों व उत्पादों का कुल द्रव्यमान समान होना सिद्ध करना।"),
            procedure = BilingualText("Take BaCl₂ solution in a conical flask and Na₂SO₄ solution in an ignition tube suspended inside. Weigh the sealed flask, tilt to mix, wait for white BaSO₄ precipitate, and weigh again.", "शंक्वाकार फ्लास्क में BaCl₂ और छोटी नली में Na₂SO₄ लें। तौलने के बाद दोनों को मिलाएँ और पुनः तौलें।"),
            observation = BilingualText("Mass before mixing equals mass after chemical reaction (no mass lost in closed system).", "मिलाने से पहले और बाद का द्रव्यमान बिल्कुल बराबर रहता है।")
        ),
        ScienceExperiment(
            id = "exp_2", stream = "Biology",
            title = BilingualText("Temporary Mount of Onion Peel", "प्याज की झिल्ली की अस्थायी स्लाइड"),
            aim = BilingualText("To observe plant cell structure (cell wall, nucleus, cytoplasm) under a compound microscope.", "सूक्ष्मदर्शी से पादप कोशिका की संरचना (कोशिका भित्ति, केंद्रक) देखना।"),
            procedure = BilingualText("Peel thin transparent epidermis from onion scale leaf, place in water, stain with Safranin, mount in glycerine under coverslip without air bubbles.", "प्याज की पतली झिल्ली को पानी में रखकर सैफ्रानिन से अभिरंजित करें व ग्लिसरीन लगाकर कवरस्लिप से ढकें।"),
            observation = BilingualText("Rectangular cells arranged compactly like bricks with prominent dark-stained nucleus and rigid cell wall.", "ईंटों की भाँति सजी आयताकार कोशिकाएँ, स्पष्ट केंद्रक व कोशिका भित्ति दिखाई देती है।")
        ),
        ScienceExperiment(
            id = "exp_3", stream = "Physics",
            title = BilingualText("Verification of Archimedes' Principle", "आर्किमिडीज सिद्धांत का सत्यापन"),
            aim = BilingualText("To verify that loss in weight of a solid in water equals the weight of water displaced.", "सिद्ध करना कि द्रव में डूबने पर भार में कमी विस्थापित द्रव के भार के बराबर होती है।"),
            procedure = BilingualText("Weigh a metal block in air using a spring balance. Immerse it fully in an overflow can filled with water, note reduced weight, and weigh the displaced water.", "कमानीदार तुला से धातु के गुटके का भार हवा में और फिर जल में मापें तथा विस्थापित जल का भार तौलें।"),
            observation = BilingualText("Apparent loss in weight (W_air - W_water) equals weight of displaced water.", "भार में आभासी कमी विस्थापित जल के भार के बराबर होती है।")
        )
    )
}
