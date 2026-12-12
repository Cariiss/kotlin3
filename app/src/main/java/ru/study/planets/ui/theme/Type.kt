package ru.study.planets.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

import androidx.compose.ui.text.font.Font
import ru.study.planets.R

private val lora = FontFamily(Font(R.font.lora))

val AppTypography = Typography(
    headlineLarge = TextStyle(fontFamily = lora, fontSize = 34.sp, lineHeight = 42.sp),
    titleLarge = TextStyle(fontFamily = lora, fontSize = 23.sp, lineHeight = 30.sp),
    bodyMedium = TextStyle(fontFamily = lora, fontSize = 15.sp, lineHeight = 21.sp)
)
