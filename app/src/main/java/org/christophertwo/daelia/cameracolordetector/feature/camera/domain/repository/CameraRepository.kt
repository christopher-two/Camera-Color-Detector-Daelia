package org.christophertwo.daelia.cameracolordetector.feature.camera.domain.repository

import kotlinx.coroutines.flow.Flow
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorDetectionState
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorSample

interface CameraRepository {
    fun observeState(): Flow<ColorDetectionState>
    fun updateDetectedColor(color: ColorSample)
    fun updateLuminance(luminance: Double)
}
