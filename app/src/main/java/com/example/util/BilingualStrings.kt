package com.example.util

import com.example.data.model.StudyMedium

fun bi(medium: StudyMedium, en: String, hi: String): String =
    if (medium == StudyMedium.HINDI) hi else en
