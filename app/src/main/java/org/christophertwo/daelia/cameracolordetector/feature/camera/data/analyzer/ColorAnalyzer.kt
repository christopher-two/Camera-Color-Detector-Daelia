package org.christophertwo.daelia.cameracolordetector.feature.camera.data.analyzer

import android.graphics.Bitmap
import android.graphics.Color.blue
import android.graphics.Color.green
import android.graphics.Color.red
import android.os.SystemClock
import androidx.camera.core.ImageAnalysis.Analyzer
import androidx.camera.core.ImageProxy
import androidx.core.graphics.get
import androidx.palette.graphics.Palette
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorSample

class ColorAnalyzer(
    private val onColorDetected: (ColorSample) -> Unit,
    private val onLuminanceDetected: (Double) -> Unit,
    private val analysisIntervalMs: Long = 800L
) : Analyzer {

    private var lastAnalysisTime = 0L

    override fun analyze(image: ImageProxy) {
        val currentTime = SystemClock.elapsedRealtime()

        if (currentTime - lastAnalysisTime >= analysisIntervalMs) {
            performAnalysis(image)
            lastAnalysisTime = currentTime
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

    private fun colorDetected(bitmap: Bitmap) {
        Palette.from(bitmap).generate().dominantSwatch?.let {
            val colorSample = ColorSample(
                argb = it.rgb,
                hex = String.format("#%06X", (0xFFFFFF and it.rgb))
            )
            onColorDetected(colorSample)
        }
    }
}
