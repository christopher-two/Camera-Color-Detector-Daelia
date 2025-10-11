package org.christophertwo.daelia.cameracolordetector.core.common

import android.graphics.Bitmap
import android.graphics.Color.blue
import android.graphics.Color.green
import android.graphics.Color.red
import androidx.camera.core.ImageAnalysis.Analyzer
import androidx.camera.core.ImageProxy
import androidx.compose.ui.graphics.Color
import androidx.core.graphics.get
import androidx.palette.graphics.Palette

class ColorAnalyzer(
    private val onColorDetected: (Color, String) -> Unit,
    private val onLuminanceDetected: (Double) -> Unit,
    private val analyzeOnDemand: Boolean = false,
    private val shouldAnalyze: () -> Boolean = { true }
) : Analyzer {

    private var lastAnalysisTime = 0L
    private val analysisInterval = 500L // Medio segundo entre análisis

    override fun analyze(image: ImageProxy) {
        val currentTime = System.currentTimeMillis()

        // Si es bajo demanda, solo analiza cuando se solicite
        if (analyzeOnDemand) {
            if (shouldAnalyze()) {
                performAnalysis(image)
            }
        } else {
            // Modo continuo pero más lento
            if (currentTime - lastAnalysisTime >= analysisInterval) {
                performAnalysis(image)
                lastAnalysisTime = currentTime
            }
        }

        image.close()
    }

    private fun performAnalysis(image: ImageProxy) {
        val bitmap = image.toBitmap()
        var totalLuminance = 0.0

        calculate(bitmap) { luminance -> totalLuminance += luminance }

        val averageLuminance = totalLuminance / ((bitmap.width / 10) * (bitmap.height / 10))

        onLuminanceDetected(averageLuminance)

        colorDetected(bitmap)
    }

    private fun calculate(
        bitmap: Bitmap,
        totalLuminance: (Double) -> Unit
    ) {
        for (y in 0 until bitmap.height step 10) {
            for (x in 0 until bitmap.width step 10) {
                val pixel = bitmap[x, y]
                val r = red(pixel)
                val g = green(pixel)
                val b = blue(pixel)
                totalLuminance((0.299 * r + 0.587 * g + 0.114 * b))
            }
        }
    }

    private fun colorDetected(
        bitmap: Bitmap
    ) {
        Palette.from(bitmap).generate { palette ->
            val dominantSwatch = palette?.dominantSwatch
            dominantSwatch?.let {
                val color = Color(it.rgb)
                val hex = String.format("#%06X", (0xFFFFFF and it.rgb))
                onColorDetected(color, hex)
            }
        }
    }
}