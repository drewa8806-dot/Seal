package com.junkfood.seal.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Laqta shape scale: sm 8, DEFAULT 12, md 16, lg 20, xl 28, full.
 */
val Shapes =
    Shapes(
        extraSmall = RoundedCornerShape(8.dp),
        small = RoundedCornerShape(12.dp),
        medium = RoundedCornerShape(16.dp),
        large = RoundedCornerShape(20.dp),
        extraLarge = RoundedCornerShape(28.dp),
    )

val LaqtaShapeDefault = RoundedCornerShape(12.dp)
val LaqtaShapeMd = RoundedCornerShape(16.dp)
val LaqtaShapeLg = RoundedCornerShape(20.dp)
val LaqtaShapeXl = RoundedCornerShape(28.dp)
