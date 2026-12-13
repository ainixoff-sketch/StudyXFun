package com.example

import com.example.data.curriculum.NcertCurriculumPart2
import com.example.data.curriculum.TestAndPapersBank
import com.example.data.model.BilingualText
import com.example.data.model.StudyMedium
import com.example.util.bi
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun curriculum_hasAllSevenClass9Subjects() {
        assertEquals(7, NcertCurriculumPart2.baseSubjects.size)
        assertTrue(NcertCurriculumPart2.allChapters.size >= 15)
    }

    @Test
    fun testSeries_generatesExactQuestionCounts() {
        val pack20 = TestAndPapersBank.buildDynamicTestPack("t20", BilingualText("T20", "T20"), "math", null, 20, 25)
        val pack40 = TestAndPapersBank.buildDynamicTestPack("t40", BilingualText("T40", "T40"), null, null, 40, 45)
        val pack50 = TestAndPapersBank.buildDynamicTestPack("t50", BilingualText("T50", "T50"), null, null, 50, 60)
        assertEquals(20, pack20.questions.size)
        assertEquals(40, pack40.questions.size)
        assertEquals(50, pack50.questions.size)
    }

    @Test
    fun bilingualHelper_selectsCorrectLanguage() {
        assertEquals("English", bi(StudyMedium.ENGLISH, "English", "Hindi"))
        assertEquals("Hindi", bi(StudyMedium.HINDI, "English", "Hindi"))
    }
}
