package org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase

import kotlinx.coroutines.flow.Flow
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorDetectionState
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.repository.CameraRepository

class ObserveCameraStateUseCase(
    private val cameraRepository: CameraRepository
) {
    operator fun invoke(): Flow<ColorDetectionState> = cameraRepository.observeState()
}
