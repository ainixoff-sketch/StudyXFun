package com.example.data.curriculum

import com.example.data.model.BilingualText
import com.example.data.model.ChapterContent
import com.example.data.model.MapPoint
import com.example.data.model.QaItem
import com.example.data.model.QuestionTier
import com.example.data.model.SstTimelineItem
import com.example.data.model.StudyNote
import com.example.data.model.SubjectId
import com.example.data.model.SubjectInfo

object NcertCurriculumPart2 {

    val baseSubjects: List<SubjectInfo> = listOf(
        SubjectInfo(
            id = SubjectId.MATH.id,
            title = BilingualText(SubjectId.MATH.titleEn, SubjectId.MATH.titleHi),
            subtitle = BilingualText(SubjectId.MATH.bookEn, SubjectId.MATH.bookHi),
            syllabusSummary = BilingualText("12 NCERT Chapters: Number Systems, Polynomials, Geometry, Heron's Formula, Surface Areas & Volumes, Statistics.", "12 एनसीईआरटी अध्याय: संख्या पद्धति, बहुपद, ज्यामिति, हीरोन का सूत्र, पृष्ठीय क्षेत्रफल व आयतन, सांख्यिकी।"),
            accentColor = SubjectId.MATH.accentColor
        ),
        SubjectInfo(
            id = SubjectId.SCIENCE.id,
            title = BilingualText(SubjectId.SCIENCE.titleEn, SubjectId.SCIENCE.titleHi),
            subtitle = BilingualText(SubjectId.SCIENCE.bookEn, SubjectId.SCIENCE.bookHi),
            syllabusSummary = BilingualText("12 NCERT Chapters across Physics (Motion, Force, Gravitation, Work, Sound), Chemistry (Matter, Atoms) & Biology (Cell, Tissues, Food).", "12 एनसीईआरटी अध्याय: भौतिकी, रसायन विज्ञान और जीव विज्ञान।"),
            accentColor = SubjectId.SCIENCE.accentColor
        ),
        SubjectInfo(
            id = SubjectId.SST.id,
            title = BilingualText(SubjectId.SST.titleEn, SubjectId.SST.titleHi),
            subtitle = BilingualText(SubjectId.SST.bookEn, SubjectId.SST.bookHi),
            syllabusSummary = BilingualText("4 Books: India & Contemporary World-I (History), Contemporary India-I (Geography), Democratic Politics-I, Economics.", "4 पुस्तकें: इतिहास, भूगोल, लोकतांत्रिक राजनीति और अर्थशास्त्र।"),
            accentColor = SubjectId.SST.accentColor
        ),
        SubjectInfo(
            id = SubjectId.ENGLISH.id,
            title = BilingualText(SubjectId.ENGLISH.titleEn, SubjectId.ENGLISH.titleHi),
            subtitle = BilingualText(SubjectId.ENGLISH.bookEn, SubjectId.ENGLISH.bookHi),
            syllabusSummary = BilingualText("Beehive (Prose & Poetry), Moments (Supplementary), Grammar (Tenses, Modals, Determiners, Reported Speech) & Writing.", "बीहाइव, मोमेंट्स, व्याकरण (Tenses, Modals, Reported Speech) और लेखन।"),
            accentColor = SubjectId.ENGLISH.accentColor
        ),
        SubjectInfo(
            id = SubjectId.HINDI.id,
            title = BilingualText(SubjectId.HINDI.titleEn, SubjectId.HINDI.titleHi),
            subtitle = BilingualText(SubjectId.HINDI.bookEn, SubjectId.HINDI.bookHi),
            syllabusSummary = BilingualText("Kshitij Bhag-1, Kritika Bhag-1, Hindi Vyakaran (Upasarg-Pratyay, Samas, Alankar, Vakya Bhed) & Lekhan.", "क्षितिज भाग-1, कृतिका भाग-1, हिंदी व्याकरण (उपसर्ग-प्रत्यय, समास, अलंकार) व लेखन।"),
            accentColor = SubjectId.HINDI.accentColor
        ),
        SubjectInfo(
            id = SubjectId.SANSKRIT.id,
            title = BilingualText(SubjectId.SANSKRIT.titleEn, SubjectId.SANSKRIT.titleHi),
            subtitle = BilingualText(SubjectId.SANSKRIT.bookEn, SubjectId.SANSKRIT.bookHi),
            syllabusSummary = BilingualText("Shemushi Prathamo Bhagah, Sandhi, Shabd Roop, Dhatu Roop, Karak & Anuvad.", "शेमुषी प्रथमो भागः, संधि, शब्द रूप, धातु रूप, कारक एवं अनुवाद।"),
            accentColor = SubjectId.SANSKRIT.accentColor
        ),
        SubjectInfo(
            id = SubjectId.IT.id,
            title = BilingualText(SubjectId.IT.titleEn, SubjectId.IT.titleHi),
            subtitle = BilingualText(SubjectId.IT.bookEn, SubjectId.IT.bookHi),
            syllabusSummary = BilingualText("CBSE Code 402: Communication Skills, Self-Management, ICT Skills, Digital Documentation, Spreadsheet & Presentation.", "सीबीएसई कोड 402: संचार कौशल, आईसीटी, डिजिटल डॉक्यूमेंटेशन और स्प्रेडशीट।"),
            accentColor = SubjectId.IT.accentColor,
            isOptional = true
        )
    )

    val sstChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "sst_hist_1", subjectId = "sst", subStream = "History", chapterNumber = 1,
            title = BilingualText("The French Revolution", "फ्रांसीसी क्रांति"),
            intro = BilingualText("Causes of the 1789 revolution, Estates system, Reign of Terror, and legacy of liberty.", "1789 की क्रांति के कारण, तीन एस्टेट्स, आतंक का राज और स्वतंत्रता की विरासत।"),
            explanation = BilingualText("French society was divided into Clergy (1st Estate), Nobility (2nd Estate), and Peasants/Workers/Middle Class (3rd Estate), who alone paid taxes (Taille & Tithes). On 14 July 1789, people stormed the Bastille.", "फ्रांसीसी समाज तीन एस्टेट्स में बँटा था और सारा कर तृतीय एस्टेट चुकाता था। 14 जुलाई 1789 को बास्तील का पतन हुआ।"),
            definitions = listOf(BilingualText("Tithe: Tax levied by Church (1/10th of agricultural produce). Taille: Direct tax paid to the State.", "टाइद: चर्च द्वारा लिया जाने वाला कर। टाइल: सीधे राज्य को दिया जाने वाला कर।")),
            keyPoints = listOf(BilingualText("Rousseau wrote 'The Social Contract'; Montesquieu proposed separation of powers.", "रूसो ने 'द सोशल कॉन्ट्रैक्ट' लिखी और मॉन्टेस्क्यू ने शक्तियों के पृथक्करण का सिद्धांत दिया।")),
            summary = BilingualText("Abolition of monarchy in 1792 and Declaration of Rights of Man inspired democratic movements worldwide.", "1792 में राजतंत्र की समाप्ति ने विश्व भर में लोकतंत्र को प्रेरित किया।"),
            qaItems = listOf(
                QaItem("sst_h1_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex Q1: Describe the circumstances leading to the outbreak of revolutionary protest in France.", "NCERT अभ्यास प्र.1: फ्रांस में क्रांति की शुरुआत किन परिस्थितियों में हुई?"), BilingualText("1. Empty treasury due to wars and extravagant court. 2. Heavy tax burden solely on Third Estate. 3. Subsistence crisis (bread price rise). 4. Rise of middle class & philosophers' ideas.", "1. युद्धों से खाली राजकोष। 2. केवल तृतीय एस्टेट पर कर भार। 3. जीविका संकट। 4. मध्यम वर्ग और दार्शनिकों के विचार।"), true)
            ),
            practiceExercise = listOf(BilingualText("Explain the Reign of Terror under Maximilian Robespierre.", "मैक्सिमिलियन रोबेस्प्येर के 'आतंक के राज' को समझाइए।"))
        ),
        ChapterContent(
            id = "sst_hist_2", subjectId = "sst", subStream = "History", chapterNumber = 2,
            title = BilingualText("Socialism in Europe and the Russian Revolution", "यूरोप में समाजवाद एवं रूसी क्रांति"),
            intro = BilingualText("Liberals, Radicals, Conservatives, Karl Marx, 1917 February & October Revolutions.", "उदारवादी, रेडिकल, रूढ़िवादी, कार्ल मार्क्स और 1917 की रूसी क्रांति।"),
            explanation = BilingualText("Tsar Nicholas II abdicated in Feb 1917. Lenin led the Bolsheviks in the October Revolution guided by 'April Theses' (peace, land to peasants, nationalise banks).", "फरवरी 1917 में जार निकोलस II ने पद छोड़ा। लेनिन ने अक्टूबर क्रांति का नेतृत्व किया।"),
            definitions = listOf(BilingualText("Kulaks: Well-to-do peasants in Russia.", "कुलक: रूस के संपन्न किसान।")),
            keyPoints = listOf(BilingualText("Stalin introduced Collectivisation (Kolkhoz) in 1929.", "स्टालिन ने 1929 में सामूहिकीकरण (कोलखोज) लागू किया।")),
            summary = BilingualText("USSR emerged as a socialist state reshaping 20th-century geopolitics.", "सोवियत संघ एक प्रमुख समाजवादी शक्ति बना।"),
            qaItems = listOf(
                QaItem("sst_h2_q1", QuestionTier.SHORT, BilingualText("What were Lenin's three demands in the 'April Theses'?", "लेनिन की 'अप्रैल थीसिस' की तीन प्रमुख माँगें क्या थीं?"), BilingualText("1. End World War I. 2. Transfer land to peasants. 3. Nationalise banks.", "1. युद्ध समाप्त करना। 2. किसानों को भूमि देना। 3. बैंकों का राष्ट्रीयकरण।"))
            ),
            practiceExercise = listOf(BilingualText("Differentiate between Bolsheviks and Mensheviks.", "बोल्शेविक और मेन्शेविक में अंतर लिखें।"))
        ),
        ChapterContent(
            id = "sst_hist_3", subjectId = "sst", subStream = "History", chapterNumber = 3,
            title = BilingualText("Nazism and the Rise of Hitler", "नात्सीवाद और हिटलर का उदय"),
            intro = BilingualText("Weimar Republic, Treaty of Versailles, Great Depression, Nazi ideology, and Holocaust.", "वाइमर गणराज्य, वर्साय की संधि, महामंदी, नात्सी विचारधारा और महाध्वंस।"),
            explanation = BilingualText("Harsh terms of Treaty of Versailles and the 1929 Economic Depression crippled Germany. Hitler passed the Enabling Act (1933) establishing dictatorship and racial persecution.", "वर्साय की संधि व 1929 की मंदी से जर्मनी कमजोर हुआ। 1933 में हिटलर ने विशेषाधिकार अधिनियम से तानाशाही स्थापित की।"),
            definitions = listOf(BilingualText("Lebensraum: Hitler's geopolitical concept of 'living space' for Germans.", "लेबेंसरॉम: जर्मनों के लिए 'जीवन क्षेत्र' की नात्सी अवधारणा।")),
            keyPoints = listOf(BilingualText("Nuremberg Laws (1935) stripped Jews of German citizenship.", "1935 के न्यूरेमबर्ग कानूनों ने यहूदियों की नागरिकता छीन ली।")),
            summary = BilingualText("Propaganda and youth organisations indoctrinated children under Nazi rule.", "प्रचार तंत्र व युवा संगठनों का उपयोग नात्सी सोच फैलाने में हुआ।"),
            qaItems = listOf(
                QaItem("sst_h3_q1", QuestionTier.LONG, BilingualText("Describe the problems faced by the Weimar Republic.", "वाइमर गणराज्य के सामने क्या समस्याएँ थीं?"), BilingualText("Humiliating Treaty of Versailles, war guilt & reparations, hyperinflation in 1923, political instability via Article 48 & proportional representation, and Great Depression.", "वर्साय की अपमानजनक संधि, अति-मुद्रास्फीति, राजनीतिक अस्थिरता और 1929 की महामंदी।"))
            ),
            practiceExercise = listOf(BilingualText("How were schools transformed under Nazi rule?", "नात्सी शासन में विद्यालयों को कैसे बदला गया?"))
        ),
        ChapterContent(
            id = "sst_geo_1", subjectId = "sst", subStream = "Geography", chapterNumber = 1,
            title = BilingualText("India – Size and Location", "भारत – आकार और स्थिति"),
            intro = BilingualText("Latitudinal/longitudinal extent, Tropic of Cancer, IST (82°30'E), and neighbours.", "अक्षांशीय-देशांतरीय विस्तार, कर्क रेखा, भारतीय मानक समय (82°30'पू.) व पड़ोसी देश।"),
            explanation = BilingualText("India lies in the Northern & Eastern Hemispheres (8°4'N to 37°6'N, 68°7'E to 97°25'E). Area = 3.28 million sq km (7th largest). Tropic of Cancer (23°30'N) passes through 8 Indian states.", "भारत का क्षेत्रफल 32.8 लाख वर्ग किमी (विश्व में 7वाँ स्थान) है। कर्क रेखा 8 राज्यों से गुजरती है।"),
            definitions = listOf(BilingualText("Standard Meridian of India: 82°30'E passing through Mirzapur (UP).", "भारत की मानक याम्योत्तर: 82°30' पूर्वी देशांतर (मिर्जापुर, उ.प्र.)।")),
            keyPoints = listOf(BilingualText("Gujarat to Arunachal Pradesh has a 2-hour solar time lag, yet clocks show uniform IST.", "गुजरात से अरुणाचल प्रदेश के बीच 2 घंटे का समय अंतर है।")),
            summary = BilingualText("India's central location at the head of Indian Ocean boosts maritime trade.", "हिंद महासागर में भारत की केंद्रीय स्थिति व्यापार हेतु अत्यंत लाभकारी है।"),
            qaItems = listOf(
                QaItem("sst_g1_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Ex Q2(i): Name the group of islands lying in the Arabian Sea.", "NCERT अभ्यास प्र.2(i): अरब सागर में स्थित द्वीप समूह का नाम बताइए।"), BilingualText("Lakshadweep Islands.", "लक्षद्वीप द्वीप समूह।"), true)
            ),
            practiceExercise = listOf(BilingualText("Name the 8 Indian states through which the Tropic of Cancer passes.", "उन 8 भारतीय राज्यों के नाम लिखें जिनसे कर्क रेखा गुजरती है।"))
        ),
        ChapterContent(
            id = "sst_geo_2", subjectId = "sst", subStream = "Geography", chapterNumber = 2,
            title = BilingualText("Physical Features of India", "भारत का भौतिक स्वरूप"),
            intro = BilingualText("Himalayas, Northern Plains, Peninsular Plateau, Indian Desert, Coastal Plains & Islands.", "हिमालय, उत्तरी मैदान, प्रायद्वीपीय पठार, मरुस्थल, तटीय मैदान और द्वीप समूह।"),
            explanation = BilingualText("Himalayas consist of Himadri (Inner), Himachal (Lesser), and Shiwaliks (Outer). Northern Plains have Bhabar, Terai, Bhangar (old alluvium) and Khadar (new fertile alluvium).", "हिमालय के तीन भाग हैं: हिमाद्रि, हिमाचल और शिवालिक। खादर नवीन जलोढ़ मृदा है।"),
            definitions = listOf(BilingualText("Doab: Land between two rivers (e.g., Punjab = five waters).", "दोआब: दो नदियों के बीच का भाग।")),
            keyPoints = listOf(BilingualText("Western Ghats are higher and continuous; Eastern Ghats are discontinuous and dissected by rivers.", "पश्चिमी घाट ऊँचे व सतत हैं, पूर्वी घाट कटे-फटे हैं।")),
            summary = BilingualText("Each physiographic division complements India's economy and biodiversity.", "प्रत्येक भौतिक विभाग देश की अर्थव्यवस्था का आधार है।"),
            qaItems = listOf(
                QaItem("sst_g2_q1", QuestionTier.SHORT, BilingualText("Distinguish between Bhangar and Khadar.", "भांगर और खादर में अंतर स्पष्ट कीजिए।"), BilingualText("Bhangar is older alluvium with kankar nodules above floodplains; Khadar is younger, renewed every year, and very fertile.", "भांगर पुरानी जलोढ़ मिट्टी है जबकि खादर नई व अधिक उपजाऊ जलोढ़ मिट्टी है।"))
            ),
            practiceExercise = listOf(BilingualText("Compare Western Coastal Plains and Eastern Coastal Plains.", "पश्चिमी व पूर्वी तटीय मैदानों की तुलना करें।"))
        ),
        ChapterContent(
            id = "sst_pol_1", subjectId = "sst", subStream = "Political Science", chapterNumber = 1,
            title = BilingualText("What is Democracy? Why Democracy?", "लोकतंत्र क्या? लोकतंत्र क्यों?"),
            intro = BilingualText("Features of democracy, merits, demerits, and broader meanings.", "लोकतंत्र की विशेषताएँ, गुण, दोष और व्यापक अर्थ।"),
            explanation = BilingualText("Democracy is a form of government in which rulers are elected by the people through free and fair elections on the principle of one person, one vote, one value, respecting rule of law and citizen rights.", "लोकतंत्र में शासकों का चुनाव जनता द्वारा स्वतंत्र एवं निष्पक्ष चुनावों से होता है।"),
            definitions = listOf(BilingualText("Universal Adult Franchise: Every adult citizen has one vote of equal value.", "सार्वभौमिक वयस्क मताधिकार: प्रत्येक वयस्क नागरिक को समान मत का अधिकार।")),
            keyPoints = listOf(BilingualText("Democracy enhances dignity of citizens and allows correction of mistakes.", "लोकतंत्र नागरिकों का सम्मान बढ़ाता है और गलतियाँ सुधारने का अवसर देता है।")),
            summary = BilingualText("Free elections + rule of law + rights separate true democracies from sham regimes.", "स्वतंत्र चुनाव व कानून का शासन सच्चे लोकतंत्र की पहचान है।"),
            qaItems = listOf(
                QaItem("sst_p1_q1", QuestionTier.SHORT, BilingualText("State three arguments in favour of democracy.", "लोकतंत्र के पक्ष में तीन तर्क दीजिए।"), BilingualText("1. More accountable government. 2. Improves quality of decision-making via consultation. 3. Provides peaceful method to deal with differences.", "1. अधिक जवाबदेह सरकार। 2. बेहतर निर्णय। 3. मतभेदों का शांतिपूर्ण समाधान।"))
            ),
            practiceExercise = listOf(BilingualText("Why is Zimbabwe under ZANU-PF not considered a true democracy?", "ज़िम्बाब्वे में चुनाव होने के बावजूद उसे पूर्ण लोकतंत्र क्यों नहीं माना गया?"))
        ),
        ChapterContent(
            id = "sst_eco_1", subjectId = "sst", subStream = "Economics", chapterNumber = 2,
            title = BilingualText("People as Resource", "संसाधन के रूप में लोग"),
            intro = BilingualText("Human capital formation, economic vs non-economic activities, health, and unemployment.", "मानव पूँजी निर्माण, आर्थिक क्रियाएँ, शिक्षा-स्वास्थ्य और बेरोजगारी।"),
            explanation = BilingualText("Investment in education, training, and healthcare turns population into productive Human Capital. Disguised unemployment is common in agriculture when more people work than required.", "शिक्षा और स्वास्थ्य में निवेश से जनसंख्या मानव पूँजी बनती है। कृषि में प्रच्छन्न बेरोजगारी आम है।"),
            definitions = listOf(BilingualText("Disguised Unemployment: More workers engaged than needed; marginal productivity is zero.", "प्रच्छन्न बेरोजगारी: आवश्यकता से अधिक लोगों का कार्य में लगा होना।")),
            keyPoints = listOf(BilingualText("Primary (agriculture), Secondary (manufacturing), Tertiary (services) sectors.", "प्राथमिक, द्वितीयक और तृतीयक क्षेत्रक।")),
            summary = BilingualText("Quality of population determines a country's long-term growth rate.", "जनसंख्या की गुणवत्ता देश की विकास दर तय करती है।"),
            qaItems = listOf(
                QaItem("sst_e1_q1", QuestionTier.SHORT, BilingualText("Differentiate between seasonal and disguised unemployment.", "मौसमी और प्रच्छन्न बेरोजगारी में अंतर लिखें।"), BilingualText("Seasonal occurs during off-harvest months; disguised occurs when extra people appear employed without adding output.", "मौसमी बेरोजगारी वर्ष के कुछ महीनों में होती है जबकि प्रच्छन्न बेरोजगारी में अतिरिक्त लोग बिना उत्पादन बढ़ाए लगे रहते हैं।"))
            ),
            practiceExercise = listOf(BilingualText("How does education contribute to human capital formation?", "शिक्षा मानव पूँजी निर्माण में कैसे योगदान देती है?"))
        )
    )

    val englishChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "eng_ch1", subjectId = "english", subStream = "Beehive", chapterNumber = 1,
            title = BilingualText("The Fun They Had", "द फन दे हैड (भविष्य के स्कूल)"),
            intro = BilingualText("Isaac Asimov's sci-fi story comparing futuristic mechanical teachers with human schools.", "आइज़ैक असिमोव की कहानी जो भविष्य के रोबोटिक शिक्षकों और आज के स्कूलों की तुलना करती है।"),
            explanation = BilingualText("Set in 2157, Margie and Tommy find an old printed book. Margie dislikes her mechanical teacher and imagines the joy of old schools where children laughed and learned together.", "वर्ष 2157 में मार्गी और टॉमी को एक पुरानी छपी किताब मिलती है। मार्गी पुराने स्कूलों की मस्ती के बारे में सोचती है।"),
            definitions = listOf(BilingualText("Telebooks: Digital books displayed on a television screen.", "टेलीबुक्स: स्क्रीन पर पढ़ी जाने वाली डिजिटल किताबें।")),
            keyPoints = listOf(BilingualText("Theme: Value of human interaction, empathy, and peer learning in education.", "मुख्य भाव: शिक्षा में मानवीय संवाद और सहपाठियों का महत्व।")),
            summary = BilingualText("Technology assists learning, but cannot replace shared human classrooms.", "तकनीक सहायक है, पर मानवीय कक्षा का स्थान नहीं ले सकती।"),
            qaItems = listOf(
                QaItem("eng_ch1_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT Thinking about the Text Q1: What did Margie write in her diary?", "NCERT प्रश्न: मार्गी ने अपनी डायरी में क्या लिखा?"), BilingualText("On 17 May 2157, Margie wrote: 'Today Tommy found a real book!'", "17 मई 2157 को मार्गी ने लिखा: 'आज टॉमी को एक असली किताब मिली!'"), true)
            ),
            practiceExercise = listOf(BilingualText("Why did Margie's mother send for the County Inspector?", "मार्गी की माँ ने काउंटी इंस्पेक्टर को क्यों बुलाया?"))
        ),
        ChapterContent(
            id = "eng_ch2", subjectId = "english", subStream = "Beehive", chapterNumber = 2,
            title = BilingualText("The Sound of Music", "संगीत की ध्वनि"),
            intro = BilingualText("Inspiring journeys of Evelyn Glennie (deaf percussionist) and Ustad Bismillah Khan (Shehnai maestro).", "एवलिन ग्लेनी और उस्ताद बिस्मिल्लाह खाँ की प्रेरक जीवन गाथा।"),
            explanation = BilingualText("Despite losing hearing at age 11, Evelyn felt music vibrations through her body. Bismillah Khan brought the Shehnai onto the classical stage and loved Ganga's Benaras.", "एवलिन ने शरीर से संगीत की तरंगें महसूस कीं और बिस्मिल्लाह खाँ ने शहनाई को विश्व पहचान दिलाई।"),
            definitions = listOf(BilingualText("Percussionist: Musician who plays drums, xylophone, etc.", "तालवादक: तबला, ढोल, ज़ाइलोफोन आदि बजाने वाला कलाकार।")),
            keyPoints = listOf(BilingualText("Ustad Bismillah Khan received the Bharat Ratna in 2001.", "उस्ताद बिस्मिल्लाह खाँ को 2001 में भारत रत्न मिला।")),
            summary = BilingualText("Determination overcomes physical limitations and preserves cultural heritage.", "दृढ़ संकल्प हर बाधा को पार कर सकता है।"),
            qaItems = listOf(
                QaItem("eng_ch2_q1", QuestionTier.SHORT, BilingualText("How did Ron Forbes help Evelyn Glennie hear music?", "रॉन फोर्ब्स ने एवलिन की संगीत सुनने में मदद कैसे की?"), BilingualText("He tuned two large drums to different notes and encouraged her to sense vibrations through her body rather than ears.", "उन्होंने दो बड़े ढोल अलग-अलग सुरों में बजाकर शरीर से कंपन महसूस करने की प्रेरणा दी।"))
            ),
            practiceExercise = listOf(BilingualText("Write a short paragraph on Ustad Bismillah Khan's love for India.", "उस्ताद बिस्मिल्लाह खाँ के भारत प्रेम पर अनुच्छेद लिखें।"))
        ),
        ChapterContent(
            id = "eng_ch3", subjectId = "english", subStream = "Moments", chapterNumber = 3,
            title = BilingualText("The Lost Child", "खोया हुआ बच्चा (मोमेंट्स)"),
            intro = BilingualText("Mulk Raj Anand's story showing a child's deep attachment to his parents above all toys.", "मुल्क राज आनंद की कहानी जो माता-पिता के प्रति बच्चे के निश्छल प्रेम को दर्शाती है।"),
            explanation = BilingualText("At a village fair, a child wants sweets, garlands, and rides, yet when separated from his parents he refuses every gift from a kind stranger, crying only 'I want my mother, I want my father!'.", "मेले में खिलौने चाहने वाला बच्चा माता-पिता से बिछड़ने पर हर उपहार ठुकराकर केवल माता-पिता को माँगता है।"),
            definitions = listOf(BilingualText("Pathos: Emotional appeal evoking sympathy.", "करुणा भाव: सहानुभूति जगाने वाला भाव।")),
            keyPoints = listOf(BilingualText("Parents give emotional security that material attractions cannot replace.", "माता-पिता का स्नेह किसी भी वस्तु से बड़ा है।")),
            summary = BilingualText("True happiness lies in family bonds rather than objects.", "सच्ची खुशी वस्तुओं में नहीं, अपनों के साथ में है।"),
            qaItems = listOf(
                QaItem("eng_ch3_q1", QuestionTier.SHORT, BilingualText("Why did the lost child lose interest in the things he wanted earlier?", "खोए हुए बच्चे की उन चीज़ों में रुचि क्यों खत्म हो गई जो वह पहले चाहता था?"), BilingualText("Panic and fear of losing his parents overshadowed all attraction toward toys and sweets.", "माता-पिता से बिछड़ने के डर ने खिलौनों और मिठाइयों के आकर्षण को समाप्त कर दिया।"))
            ),
            practiceExercise = listOf(BilingualText("Describe the spring fair scene in 60 words.", "वसंत मेले का वर्णन 60 शब्दों में करें।"))
        )
    )

    val hindiChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "hin_ch1", subjectId = "hindi", subStream = "क्षितिज गद्य", chapterNumber = 1,
            title = BilingualText("Do Bailon Ki Katha (Premchand)", "दो बैलों की कथा (प्रेमचंद)"),
            intro = BilingualText("Story of Heera and Moti symbolizing loyalty, freedom, and resistance against oppression.", "हीरा और मोती की मित्रता, स्वाभिमान और स्वतंत्रता संघर्ष की अमर कहानी।"),
            explanation = BilingualText("Munshi Premchand depicts two oxen, Heera and Moti, who love their master Jhuri, escape cruel Gaya, face hardships in Kanji Haus, and win freedom through unity.", "प्रेमचंद ने हीरा-मोती के माध्यम से स्वतंत्रता के मूल्य और सच्ची मित्रता को दर्शाया है।"),
            definitions = listOf(BilingualText("काँजीहौस: लावारिस पशुओं को बंद करने का बाड़ा।", "काँजीहौस: लावारिस पशुओं को बंद करने का बाड़ा।")),
            keyPoints = listOf(BilingualText("आज़ादी सहज ही नहीं मिलती, उसके लिए संघर्ष करना पड़ता है।", "आज़ादी सहज ही नहीं मिलती, उसके लिए संघर्ष करना पड़ता है।")),
            summary = BilingualText("Heera and Moti teach courage, empathy, and non-violent protest.", "हीरा-मोती की कथा साहस और एकता की सीख देती है।"),
            qaItems = listOf(
                QaItem("hin_ch1_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT प्रश्न 1: काँजीहौस में कैद पशुओं की हाज़िरी क्यों ली जाती होगी?", "NCERT अभ्यास प्र.1: काँजीहौस में कैद पशुओं की हाज़िरी क्यों ली जाती होगी?"), BilingualText("पशुओं की संख्या जांचने और यह सुनिश्चित करने के लिए कि कोई पशु भाग न गया हो।", "पशुओं की संख्या जांचने और यह सुनिश्चित करने के लिए कि कोई पशु भाग न गया हो।"), true)
            ),
            practiceExercise = listOf(BilingualText("हीरा और मोती के स्वभाव की दो विशेषताएँ लिखिए।", "हीरा और मोती के स्वभाव की दो विशेषताएँ लिखिए।"))
        ),
        ChapterContent(
            id = "hin_ch2", subjectId = "hindi", subStream = "क्षितिज काव्य", chapterNumber = 2,
            title = BilingualText("Kabir Ki Sakhiyan evam Sabad", "कबीर की साखियाँ एवं सबद"),
            intro = BilingualText("Kabirdas's couplets emphasizing inner devotion, equality, and rejection of superstition.", "संत कबीर के दोहे जो आंतरिक भक्ति, समानता और आडंबर-विरोध का संदेश देते हैं।"),
            explanation = BilingualText("Kabir teaches that God resides inside every living heart ('Moko kahan dhoondhe re bande'), not in rituals or caste discrimination.", "कबीर कहते हैं कि ईश्वर मंदिर-मस्जिद या बाहरी आडंबर में नहीं, बल्कि प्रत्येक प्राणी की साँसों में बसते हैं।"),
            definitions = listOf(BilingualText("सधुक्कड़ी / पंचमेल खिचड़ी: कबीर की विभिन्न बोलियों से बनी भाषा।", "सधुक्कड़ी भाषा: ब्रज, अवधी, राजस्थानी व खड़ी बोली का मिश्रण।")),
            keyPoints = listOf(BilingualText("ज्ञान की आँधी से भ्रम और मोह नष्ट हो जाते हैं।", "ज्ञान की आँधी से भ्रम और मोह नष्ट हो जाते हैं।")),
            summary = BilingualText("True knowledge brings humility and universal brotherhood.", "सच्चा ज्ञान विनम्रता और मानव प्रेम लाता है।"),
            qaItems = listOf(
                QaItem("hin_ch2_q1", QuestionTier.SHORT, BilingualText("कबीर ने ईश्वर को 'सब स्वाँसों की स्वाँस में' क्यों कहा है?", "कबीर ने ईश्वर को 'सब स्वाँसों की स्वाँस में' क्यों कहा है?"), BilingualText("क्योंकि ईश्वर घट-घट व्यापी हैं और हर जीव के भीतर विद्यमान हैं।", "क्योंकि ईश्वर घट-घट व्यापी हैं और हर जीव के भीतर विद्यमान हैं।"))
            ),
            practiceExercise = listOf(BilingualText("मानसरोवर से कवि का क्या आशय है?", "मानसरोवर से कवि का क्या आशय है?"))
        ),
        ChapterContent(
            id = "hin_ch3", subjectId = "hindi", subStream = "कृतिका", chapterNumber = 3,
            title = BilingualText("Mere Sang Ki Auratein", "मेरे संग की औरतें (मृदुला गर्ग)"),
            intro = BilingualText("Memoir celebrating independent, progressive women in the author's family.", "लेखिका मृदुला गर्ग के परिवार की स्वतंत्रचेता और आदर्श महिलाओं का संस्मरण।"),
            explanation = BilingualText("The author recalls her maternal grandmother, mother, and sisters who broke rigid norms while upholding honesty and compassion.", "लेखिका अपनी नानी, माँ और बहनों के व्यक्तित्व से स्त्री-सशक्तिकरण का चित्रण करती हैं।"),
            definitions = listOf(BilingualText("संस्मरण: स्मृति के आधार पर लिखा गया गद्य।", "संस्मरण: स्मृति के आधार पर लिखा गया गद्य।")),
            keyPoints = listOf(BilingualText("माँ ने कभी झूठ नहीं बोला और गोपनीय बातें दूसरों पर प्रकट नहीं कीं।", "माँ की सत्यनिष्ठा और सरलता ने उन्हें सबका प्रिय बनाया।")),
            summary = BilingualText("Respecting individual freedom builds confident generations.", "व्यक्तिगत स्वतंत्रता का सम्मान आत्मविश्वासी पीढ़ी बनाता है।"),
            qaItems = listOf(
                QaItem("hin_ch3_q1", QuestionTier.SHORT, BilingualText("लेखिका की नानी की आज़ादी के आंदोलन में किस प्रकार भागीदारी रही?", "लेखिका की नानी की आज़ादी के आंदोलन में किस प्रकार भागीदारी रही?"), BilingualText("उन्होंने अपनी पुत्री का विवाह एक क्रांतिकारी से करवाकर स्वतंत्रता के प्रति अपना समर्पण दिखाया।", "उन्होंने अपनी पुत्री का विवाह क्रांतिकारी से तय कर देशप्रेम का परिचय दिया।"))
            ),
            practiceExercise = listOf(BilingualText("लेखिका की माँ के व्यक्तित्व की विशेषताएँ लिखें।", "लेखिका की माँ के व्यक्तित्व की विशेषताएँ लिखें।"))
        )
    )

    val sanskritChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "san_ch1", subjectId = "sanskrit", subStream = "शेमुषी", chapterNumber = 1,
            title = BilingualText("Bharati Vasantagiti", "भारतीवसन्तगीतिः"),
            intro = BilingualText("Pt. Janaki Vallabh Shastri's lyrical invocation to Goddess Saraswati in spring.", "पं. जानकीवल्लभ शास्त्री द्वारा वसंत ऋतु में माँ सरस्वती की वंदना।"),
            explanation = BilingualText("The poet prays to Vani (Saraswati) to play a new Veena inspiring sweet songs amidst blossoming mango trees and cool Yamuna breezes.", "कवि माँ सरस्वती से नवीन वीणा बजाने की प्रार्थना करते हैं जिससे प्रकृति और जन-मन में नवचेतना आए।"),
            definitions = listOf(BilingualText("निनादय = बजाओ (Play); मृदुम् = कोमल (Sweet).", "निनादय = बजाओ; मृदुम् = कोमल; समीरे = हवा में।")),
            keyPoints = listOf(BilingualText("प्रकृति के सुंदर उपमानों (रसालाः, अलीनाम्, कालिन्दात्मजा) का प्रयोग।", "प्रकृति के सुंदर उपमानों का प्रयोग।")),
            summary = BilingualText("Celebrate spring, music, and creative renewal.", "संगीत और प्रकृति की नूतन ऊर्जा का स्वागत।"),
            qaItems = listOf(
                QaItem("san_ch1_q1", QuestionTier.NCERT_TEXTBOOK, BilingualText("NCERT प्रश्न: कविः कां सम्बोधयति?", "NCERT प्रश्न: कविः कां सम्बोधयति?"), BilingualText("कविः वाणीं (सरस्वतीं) सम्बोधयति।", "कविः वाणीं (सरस्वतीं) सम्बोधयति।"), true)
            ),
            practiceExercise = listOf(BilingualText("प्रथम श्लोकस्य अन्वयं लिखत।", "प्रथम श्लोक का अन्वय लिखिए।"))
        ),
        ChapterContent(
            id = "san_ch2", subjectId = "sanskrit", subStream = "शेमुषी", chapterNumber = 2,
            title = BilingualText("Swarnakakah (The Golden Crow)", "स्वर्णकाकः"),
            intro = BilingualText("Folk tale teaching humility and contentment over greed.", "लोभ से दूर रहकर संतोष और विनम्रता की शिक्षा देने वाली लोककथा।"),
            explanation = BilingualText("A kind humble girl gets a golden casket for choosing simplicity, whereas a greedy girl receives a snake-filled box.", "विनम्र बालिका को स्वर्ण मंजूषा और लोभी बालिका को सर्पयुक्त पेटी मिलती है।"),
            definitions = listOf(BilingualText("तण्डुलान् = चावलों को; प्रसादात् = महल से।", "तण्डुलान् = चावल; दुहिता = पुत्री; लोभाविष्टा = लोभ से भरी।")),
            keyPoints = listOf(BilingualText("सन्तोषः परमं सुखम् — Contentment is supreme happiness.", "सन्तोषः परमं सुखम्।")),
            summary = BilingualText("Greed leads to downfall while humility brings reward.", "लोभ दुख का कारण है और विनम्रता सुख देती है।"),
            qaItems = listOf(
                QaItem("san_ch2_q1", QuestionTier.SHORT, BilingualText("निर्धनायाः वृद्धायाः दुहिता कीदृशी आसीत्?", "निर्धन वृद्धा की पुत्री कैसी थी?"), BilingualText("सा विनम्रा मनोहरा च आसीत्।", "सा विनम्रा मनोहरा च आसीत्।"))
            ),
            practiceExercise = listOf(BilingualText("'स्वर्णकाकः' पाठस्य शिक्षा लिखत।", "'स्वर्णकाकः' पाठ की शिक्षा लिखें।"))
        )
    )

    val itChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "it_ch1", subjectId = "it", subStream = "Code 402", chapterNumber = 1,
            title = BilingualText("Communication & ICT Skills", "संचार एवं आईसीटी कौशल"),
            intro = BilingualText("Verbal/non-verbal/visual communication, 7 Cs, computer hardware, OS, and internet safety.", "संचार के प्रकार, 7C सिद्धांत, कंप्यूटर हार्डवेयर, ऑपरेटिंग सिस्टम और इंटरनेट सुरक्षा।"),
            explanation = BilingualText("Effective communication follows the 7 Cs: Clear, Concise, Concrete, Correct, Coherent, Complete, Courteous. ICT skills cover CPU, RAM/ROM, file management, and cyber hygiene.", "प्रभावी संचार के 7 C सिद्धांत हैं। आईसीटी में हार्डवेयर, सॉफ्टवेयर व साइबर सुरक्षा शामिल हैं।"),
            definitions = listOf(BilingualText("RAM: Volatile primary memory; ROM: Non-volatile firmware memory.", "RAM अस्थायी मुख्य मेमोरी है; ROM स्थायी मेमोरी है।")),
            keyPoints = listOf(BilingualText("Use strong unique passwords and beware of phishing emails.", "मजबूत पासवर्ड अपनाएँ और फ़िशिंग से बचें।")),
            summary = BilingualText("Strong communication and digital literacy prepare students for modern careers.", "संचार और डिजिटल साक्षरता आधुनिक कौशल की नींव हैं।"),
            qaItems = listOf(
                QaItem("it_ch1_q1", QuestionTier.SHORT, BilingualText("List any four Cs of effective communication.", "प्रभावी संचार के कोई चार C लिखें।"), BilingualText("Clear, Concise, Correct, and Courteous.", "स्पष्ट (Clear), संक्षिप्त (Concise), सही (Correct), विनम्र (Courteous)।"))
            ),
            practiceExercise = listOf(BilingualText("Explain difference between Input and Output devices with 3 examples each.", "इनपुट और आउटपुट डिवाइस में 3-3 उदाहरण सहित अंतर लिखें।"))
        ),
        ChapterContent(
            id = "it_ch2", subjectId = "it", subStream = "Code 402", chapterNumber = 2,
            title = BilingualText("Digital Documentation & Electronic Spreadsheet", "डिजिटल डॉक्यूमेंटेशन और स्प्रेडशीट"),
            intro = BilingualText("LibreOffice Writer formatting, Mail Merge, and Calc formulas (SUM, AVERAGE, MAX, IF).", "लिब्रेऑफिस राइटर, मेल मर्ज और स्प्रेडशीट सूत्र (SUM, AVERAGE, MAX, IF)।"),
            explanation = BilingualText("Spreadsheets organize data in rows & columns. Formulas always begin with '=' such as =SUM(A1:A10) or =AVERAGE(B1:B5). Mail Merge automates personalized letters.", "स्प्रेडशीट में सूत्र '=' से शुरू होते हैं जैसे =SUM(A1:A10)। मेल मर्ज से एक साथ कई पत्र तैयार होते हैं।"),
            definitions = listOf(BilingualText("Cell Reference: Intersection of column letter and row number (e.g., B4).", "सेल संदर्भ: कॉलम और रो का संगम (जैसे B4)।")),
            keyPoints = listOf(BilingualText("Absolute cell reference uses '\$' sign (e.g., \$A\$1).", "निरपेक्ष संदर्भ में '\$' चिह्न लगता है (जैसे \$A\$1)।")),
            summary = BilingualText("Shortcuts like Ctrl+C, Ctrl+V, Ctrl+Z speed up document editing.", "शॉर्टकट कुंजियाँ कार्य को तेज बनाती हैं।"),
            qaItems = listOf(
                QaItem("it_ch2_q1", QuestionTier.VERY_SHORT, BilingualText("Which symbol must every spreadsheet formula start with?", "स्प्रेडशीट में प्रत्येक सूत्र किस चिह्न से शुरू होता है?"), BilingualText("Equals sign (=).", "बराबर चिह्न (=)।"))
            ),
            practiceExercise = listOf(BilingualText("Write formula to find maximum marks from cells C2 to C8.", "C2 से C8 में अधिकतम अंक निकालने का सूत्र लिखें।"))
        )
    )

    val allChapters: List<ChapterContent> =
        NcertCurriculumPart1.mathChapters +
            NcertCurriculumPart1.scienceChapters +
            sstChapters +
            englishChapters +
            hindiChapters +
            sanskritChapters +
            itChapters

    val sstTimeline: List<SstTimelineItem> = listOf(
        SstTimelineItem("1774", "History", BilingualText("Louis XVI becomes King of France.", "लुई XVI फ्रांस का राजा बना।")),
        SstTimelineItem("1789 (14 July)", "History", BilingualText("Storming of the Bastille; outbreak of French Revolution.", "बास्तील का पतन; फ्रांसीसी क्रांति की शुरुआत।")),
        SstTimelineItem("1791", "History", BilingualText("National Assembly completes French Constitution; Constitutional Monarchy.", "फ्रांस का पहला संविधान निर्मित; संवैधानिक राजतंत्र।")),
        SstTimelineItem("1793–1794", "History", BilingualText("Reign of Terror under Robespierre.", "रोबेस्प्येर का आतंक का राज।")),
        SstTimelineItem("1917 (Feb & Oct)", "History", BilingualText("Russian Revolutions; Bolsheviks take power under Lenin.", "रूसी क्रांतियाँ; लेनिन के नेतृत्व में बोल्शेविक शासन।")),
        SstTimelineItem("1919 (28 June)", "History", BilingualText("Treaty of Versailles signed after WWI.", "प्रथम विश्व युद्ध के बाद वर्साय की संधि।")),
        SstTimelineItem("1933 (30 Jan)", "History", BilingualText("Hitler appointed Chancellor of Germany; Enabling Act passed.", "हिटलर जर्मनी का चांसलर बना।")),
        SstTimelineItem("1947–1950", "Civics", BilingualText("Indian Constituent Assembly drafts Constitution (adopted 26 Nov 1949, enforced 26 Jan 1950).", "भारतीय संविधान सभा द्वारा संविधान निर्माण (26 जन. 1950 को लागू)।"))
    )

    val sstMapPoints: List<MapPoint> = listOf(
        MapPoint("map_tropic", BilingualText("Tropic of Cancer (23°30'N)", "कर्क रेखा (23°30'उ.)"), "INDIA", 0.45f, 0.50f, BilingualText("Passes through 8 Indian states including Gujarat, MP, and West Bengal.", "गुजरात, मध्य प्रदेश व पश्चिम बंगाल सहित 8 राज्यों से गुजरती है।")),
        MapPoint("map_ist", BilingualText("Standard Meridian (82°30'E) – Mirzapur", "मानक याम्योत्तर (82°30'पू.) – मिर्जापुर"), "INDIA", 0.56f, 0.44f, BilingualText("Sets Indian Standard Time (IST = GMT + 5:30).", "भारतीय मानक समय निर्धारित करती है।")),
        MapPoint("map_k2", BilingualText("Himalayan Ranges & Karakoram", "हिमालय और कराकोरम श्रेणी"), "INDIA", 0.42f, 0.16f, BilingualText("Young fold mountains protecting India's northern border.", "भारत की उत्तरी सीमा पर स्थित नवीन वलित पर्वत।")),
        MapPoint("map_wghats", BilingualText("Western Ghats (Sahyadri)", "पश्चिमी घाट (सह्याद्रि)"), "INDIA", 0.34f, 0.72f, BilingualText("Continuous mountain chain receiving heavy SW monsoon rainfall.", "दक्षिण-पश्चिम मानसून से भारी वर्षा प्राप्त करने वाली पर्वत श्रृंखला।")),
        MapPoint("map_chilika", BilingualText("Chilika Lake (Odisha)", "चिल्का झील (ओडिशा)"), "INDIA", 0.63f, 0.58f, BilingualText("Largest brackish water lagoon in India.", "भारत की सबसे बड़ी खारे पानी की झील।")),
        MapPoint("map_paris", BilingualText("Paris & Bastille (France)", "पेरिस व बास्तील (फ्रांस)"), "WORLD", 0.48f, 0.36f, BilingualText("Epicentre of the 1789 French Revolution.", "1789 की फ्रांसीसी क्रांति का मुख्य केंद्र।")),
        MapPoint("map_russia", BilingualText("Petrograd / Moscow (Russia)", "पेत्रोग्राद / मॉस्को (रूस)"), "WORLD", 0.62f, 0.25f, BilingualText("Centre of the 1917 Bolshevik Revolution.", "1917 की बोल्शेविक क्रांति का केंद्र।")),
        MapPoint("map_berlin", BilingualText("Berlin (Germany)", "बर्लिन (जर्मनी)"), "WORLD", 0.53f, 0.33f, BilingualText("Capital of Weimar Republic and Nazi Reichstag.", "वाइमर गणराज्य की राजधानी।"))
    )

    val builtInNotes: List<StudyNote> = listOf(
        StudyNote(
            id = "note_math_quick", subjectId = "math", chapterId = "math_ch2", category = "QUICK_SHEET",
            title = BilingualText("Class 9 Maths Complete Formula & Identity Sheet", "कक्षा 9 गणित संपूर्ण सूत्र एवं सर्वसमिका शीट"),
            content = BilingualText(
                "1. (a+b)² = a² + 2ab + b²\n2. (a-b)² = a² - 2ab + b²\n3. a² - b² = (a+b)(a-b)\n4. (x+a)(x+b) = x² + (a+b)x + ab\n5. (a+b+c)² = a²+b²+c²+2ab+2bc+2ca\n6. (a+b)³ = a³+b³+3ab(a+b)\n7. Heron: √[s(s-a)(s-b)(s-c)]\n8. Cone Vol: (1/3)πr²h | Sphere Vol: (4/3)πr³",
                "1. (a+b)² = a² + 2ab + b²\n2. (a-b)² = a² - 2ab + b²\n3. a² - b² = (a+b)(a-b)\n4. (x+a)(x+b) = x² + (a+b)x + ab\n5. (a+b+c)² = a²+b²+c²+2ab+2bc+2ca\n6. हीरोन सूत्र: √[s(s-a)(s-b)(s-c)]\n7. शंकु आयतन: (1/3)πr²h | गोला आयतन: (4/3)πr³"
            )
        ),
        StudyNote(
            id = "note_sci_handwritten", subjectId = "science", chapterId = "sci_ch5", category = "HANDWRITTEN",
            title = BilingualText("Cell & Motion Handwritten-Style Revision Note", "कोशिका एवं गति त्वरित रिवीजन नोट्स"),
            content = BilingualText(
                "• Powerhouse = Mitochondria (ATP)\n• Suicide Bag = Lysosome\n• Kitchen of Cell = Chloroplast\n• Plant Cell Wall = Cellulose\n• 1st Law = Inertia (F = 0 => v const)\n• 2nd Law = F = ma (1 N = 1 kg·m/s²)\n• 1 kWh = 3.6 × 10⁶ Joules\n• Audible Range = 20 Hz to 20,000 Hz",
                "• कोशिका का बिजलीघर = माइटोकॉन्ड्रिया (ATP)\n• आत्मघाती थैली = लाइसोसोम\n• कोशिका भित्ति = सेलुलोज\n• प्रथम नियम = जड़त्व का नियम\n• द्वितीय नियम = F = ma\n• 1 kWh = 3.6 × 10⁶ जूल\n• श्रव्य सीमा = 20 Hz से 20,000 Hz"
            )
        ),
        StudyNote(
            id = "note_eng_grammar", subjectId = "english", chapterId = "eng_ch1", category = "GRAMMAR",
            title = BilingualText("English Grammar: Tenses, Modals & Reported Speech", "अंग्रेजी व्याकरण: काल, मॉडल्स एवं प्रत्यक्ष-परोक्ष कथन"),
            content = BilingualText(
                "• Present Perfect: has/have + V3 (e.g., She has completed homework.)\n• Modals: Must (obligation), Should (advice), Can (ability), May (permission/possibility).\n• Determiners: Some (positive), Any (negative/questions), Much (uncountable), Many (countable).\n• Reported Speech: 'am/is' -> 'was', 'will' -> 'would', 'today' -> 'that day', 'tomorrow' -> 'the next day'.",
                "• Present Perfect: has/have + V3\n• Modals: Must (अनिवार्यता), Should (सलाह), Can (क्षमता), May (अनुमति)\n• Reported Speech: 'am/is' -> 'was', 'will' -> 'would', 'today' -> 'that day'।"
            )
        ),
        StudyNote(
            id = "note_hin_vyakaran", subjectId = "hindi", chapterId = "hin_ch1", category = "GRAMMAR",
            title = BilingualText("Hindi Vyakaran: Upasarg, Pratyay, Samas & Alankar", "हिंदी व्याकरण: उपसर्ग, प्रत्यय, समास एवं अलंकार"),
            content = BilingualText(
                "• उपसर्ग (Prefix): शब्द के आरंभ में जुड़कर अर्थ बदलते हैं (जैसे प्र + हार = प्रहार)।\n• प्रत्यय (Suffix): शब्द के अंत में जुड़ते हैं (जैसे लिख + आवट = लिखावट)।\n• समास: द्वंद्व (माता-पिता), द्विगु (चौराहा), कर्मधारय (नीलकमल), तत्पुरुष (राजपुत्र), बहुव्रीहि (दशानन)।\n• अलंकार: अनुप्रास (वर्ण आवृत्ति), यमक (शब्द आवृत्ति भिन्न अर्थ), श्लेष, उपमा, रूपक, मानवीकरण।",
                "• उपसर्ग: आरंभ में जुड़ने वाले शब्दांश (प्र + हार = प्रहार)।\n• प्रत्यय: अंत में जुड़ने वाले शब्दांश (पढ़ + आई = पढ़ाई)।\n• समास के 6 भेद: अव्ययीभाव, तत्पुरुष, कर्मधारय, द्विगु, द्वंद्व, बहुव्रीहि।\n• अलंकार: शब्दालंकार (अनुप्रास, यमक, श्लेष) और अर्थालंकार (उपमा, रूपक, उत्प्रेक्षा, मानवीकरण)।"
            )
        ),
        StudyNote(
            id = "note_vocab", subjectId = "english", chapterId = "eng_ch2", category = "VOCABULARY",
            title = BilingualText("Essential Class 9 Bilingual Vocabulary & Meanings", "कक्षा 9 महत्वपूर्ण शब्दकोश एवं अर्थ"),
            content = BilingualText(
                "• Crinkly = सिलवटों वाला (with many folds)\n• Lofty = उच्च / भव्य (tall and impressive)\n• Auspicious = शुभ (promising success)\n• Subsistence = जीविका (means of supporting life)\n• Prodigy = विलक्षण प्रतिभा (young person with extraordinary talent)\n• Osmosis = परासरण | Inertia = जड़त्व | Valency = संयोजकता",
                "• Crinkly = सिलवटों वाला\n• Auspicious = शुभ\n• Subsistence = जीविका\n• Prodigy = विलक्षण प्रतिभा\n• Osmosis = परासरण\n• Inertia = जड़त्व\n• Valency = संयोजकता"
            )
        )
    )
}
