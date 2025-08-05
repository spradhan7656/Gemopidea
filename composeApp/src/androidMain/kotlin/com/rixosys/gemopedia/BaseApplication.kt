package com.rixosys.gemopedia

import android.app.Application
import com.rixosys.gemopedia.di.initKoin

class BaseApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}