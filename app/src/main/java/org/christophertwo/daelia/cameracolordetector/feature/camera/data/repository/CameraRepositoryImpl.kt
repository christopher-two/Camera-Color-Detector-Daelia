package org.christophertwo.daelia.cameracolordetector.feature.camera.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorDetectionState
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorSample
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.repository.CameraRepository

class CameraRepositoryImpl : CameraRepository {

    private val state = MutableStateFlow(ColorDetectionState())

    override fun observeState(): Flow<ColorDetectionState> = state.asStateFlow()

    override fun updateDetectedColor(color: ColorSample) {
        state.update { it.copy(color = color) }
    }

    override fun updateLuminance(luminance: Double) {
        state.update { it.copy(luminance = luminance) }
    }
}
