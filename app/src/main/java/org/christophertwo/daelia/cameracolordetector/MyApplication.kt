package org.christophertwo.daelia.cameracolordetector

import android.app.Application
import org.christophertwo.daelia.cameracolordetector.di.ViewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.component.KoinComponent
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.logger.Level

class MyApplication : Application(), KoinComponent {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            printLogger(Level.ERROR)
            modules(ViewModelModule)
        }
    }
}