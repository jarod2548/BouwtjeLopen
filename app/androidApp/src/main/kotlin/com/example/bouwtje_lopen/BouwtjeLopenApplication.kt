package com.example.bouwtje_lopen

import android.app.Application
import com.example.bouwtje_lopen.di.platformModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class BouwtjeLopenApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@BouwtjeLopenApplication)
            modules(platformModule)
        }
    }
}
