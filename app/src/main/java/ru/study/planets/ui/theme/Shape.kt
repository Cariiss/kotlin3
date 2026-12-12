package ru.study.planets.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val PlanetShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(topStart = 28.dp, topEnd = 8.dp, bottomEnd = 28.dp, bottomStart = 8.dp),
    large = RoundedCornerShape(32.dp)
)
