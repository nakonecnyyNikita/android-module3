package com.example.listtheme.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/** Пользовательские формы компонентов: small, medium и large. */
val AppShapes = Shapes(
    small = RoundedCornerShape(50.dp),
    medium = RoundedCornerShape(
        topStart = 10.dp,
        topEnd = 40.dp,
        bottomStart = 40.dp,
        bottomEnd = 12.dp
    ),
    large = RoundedCornerShape(28.dp)
)
