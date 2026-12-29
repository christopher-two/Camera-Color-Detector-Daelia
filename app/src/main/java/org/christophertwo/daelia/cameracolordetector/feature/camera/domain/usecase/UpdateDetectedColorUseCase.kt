package org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase

import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.model.ColorSample
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.repository.CameraRepository

class UpdateDetectedColorUseCase(
    private val cameraRepository: CameraRepository
) {
    operator fun invoke(color: ColorSample) = cameraRepository.updateDetectedColor(color)
}
