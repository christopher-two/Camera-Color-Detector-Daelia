package org.christophertwo.daelia.cameracolordetector.di

import org.christophertwo.daelia.cameracolordetector.feature.camera.data.repository.CameraRepositoryImpl
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.repository.CameraRepository
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase.ObserveCameraStateUseCase
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase.UpdateDetectedColorUseCase
import org.christophertwo.daelia.cameracolordetector.feature.camera.domain.usecase.UpdateLuminanceUseCase
import org.christophertwo.daelia.cameracolordetector.feature.camera.presentation.camera.CameraViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val cameraModule = module {
    single<CameraRepository> { CameraRepositoryImpl() }

    factory { ObserveCameraStateUseCase(cameraRepository = get()) }
    factory { UpdateDetectedColorUseCase(cameraRepository = get()) }
    factory { UpdateLuminanceUseCase(cameraRepository = get()) }

    viewModelOf(::CameraViewModel)
}
