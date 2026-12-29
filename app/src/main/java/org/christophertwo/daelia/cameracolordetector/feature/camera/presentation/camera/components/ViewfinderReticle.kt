package org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun ViewfinderReticle(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(190.dp)) {
        val corner = 30.dp.toPx()
        val radius = 16.dp.toPx()
        val strokeWidth = 3.dp.toPx()
        val w = size.width
        val h = size.height
        val color = Color.White.copy(alpha = 0.88f)

        val path = Path().apply {
            moveTo(0f, corner)
            lineTo(0f, radius)
            quadraticTo(0f, 0f, radius, 0f)
            lineTo(corner, 0f)

            moveTo(w - corner, 0f)
            lineTo(w - radius, 0f)
            quadraticTo(w, 0f, w, radius)
            lineTo(w, corner)

            moveTo(w, h - corner)
            lineTo(w, h - radius)
            quadraticTo(w, h, w - radius, h)
            lineTo(w - corner, h)

            moveTo(corner, h)
            lineTo(radius, h)
            quadraticTo(0f, h, 0f, h - radius)
            lineTo(0f, h - corner)
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}
