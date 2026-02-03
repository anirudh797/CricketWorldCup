package com.example.worldt20

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import com.example.worldt20.di.matchModule

class WorldT20App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@WorldT20App)
            modules(matchModule)
        }
    }
}
