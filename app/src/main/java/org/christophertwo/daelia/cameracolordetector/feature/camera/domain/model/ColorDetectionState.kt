package org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model

data class ColorDetectionState(
    val color: ColorSample = ColorSample(argb = 0xFF000000.toInt(), hex = "#000000"),
    val luminance: Double = 0.0
)
