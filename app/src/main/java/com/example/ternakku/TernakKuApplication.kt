package com.example.ternakku

import android.app.Application
import com.example.ternakku.di.ServiceLocator

class TernakKuApplication : Application() {
    /** Menjalankan fungsi onCreate untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    override fun onCreate() {
        super.onCreate()
        ServiceLocator.initialize(this)
    }
}

