package com.example.listtheme.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.listtheme.R

/** Семейство шрифтов Fira Sans (Google Fonts), файлы лежат в res/font. */
val FiraSans = FontFamily(
    Font(R.font.firasans_regular, FontWeight.Normal),
    Font(R.font.firasans_medium, FontWeight.Medium),
    Font(R.font.firasans_bold, FontWeight.Bold)
)

private val defaultTypography = Typography()

/** Пользовательская типографика: все стили шкалы Material 3 используют Fira Sans. */
val AppTypography = Typography(
    displayLarge = defaultTypography.displayLarge.copy(fontFamily = FiraSans, fontWeight = FontWeight.Bold),
    displayMedium = defaultTypography.displayMedium.copy(fontFamily = FiraSans, fontWeight = FontWeight.Bold),
    displaySmall = defaultTypography.displaySmall.copy(fontFamily = FiraSans, fontWeight = FontWeight.Bold),
    headlineLarge = defaultTypography.headlineLarge.copy(fontFamily = FiraSans, fontWeight = FontWeight.Bold),
    headlineMedium = defaultTypography.headlineMedium.copy(fontFamily = FiraSans, fontWeight = FontWeight.Bold),
    headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = FiraSans, fontWeight = FontWeight.Medium),
    titleLarge = defaultTypography.titleLarge.copy(fontFamily = FiraSans, fontWeight = FontWeight.Medium),
    titleMedium = defaultTypography.titleMedium.copy(fontFamily = FiraSans, fontWeight = FontWeight.Bold),
    titleSmall = defaultTypography.titleSmall.copy(fontFamily = FiraSans, fontWeight = FontWeight.Medium),
    bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = FiraSans),
    bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = FiraSans),
    bodySmall = defaultTypography.bodySmall.copy(fontFamily = FiraSans),
    labelLarge = defaultTypography.labelLarge.copy(fontFamily = FiraSans, fontWeight = FontWeight.Medium),
    labelMedium = defaultTypography.labelMedium.copy(fontFamily = FiraSans, fontWeight = FontWeight.Medium),
    labelSmall = defaultTypography.labelSmall.copy(fontFamily = FiraSans, fontWeight = FontWeight.Medium)
)
