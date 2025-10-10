package org.christophertwo.daelia.cameracolordetector.feature.camera

import androidx.compose.ui.graphics.Color

sealed interface CameraAction {
    data class SetDominantColor(val color: Color) : CameraAction
    data class SetDominantColorHex(val hex: String) : CameraAction
    data class SetLuminance(val luminance: Double) : CameraAction
}