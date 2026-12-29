package org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase

import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.repository.CameraRepository

class UpdateLuminanceUseCase(
    private val cameraRepository: CameraRepository
) {
    operator fun invoke(luminance: Double) = cameraRepository.updateLuminance(luminance)
}
