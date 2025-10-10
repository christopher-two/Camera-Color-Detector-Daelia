package org.christophertwo.daelia.cameracolordetector.di

import org.christophertwo.daelia.cameracolordetector.feature.camera.CameraViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val ViewModelModule: Module
    get() = module {
        viewModelOf(::CameraViewModel)
    }