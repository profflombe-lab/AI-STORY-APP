package com.example

import android.app.Application
import com.example.util.FirebaseBootstrap

/**
 * Ensures the default FirebaseApp is initialized as early as possible when the app process starts.
 * Note: Firebase App Check is intentionally configured in MainActivity.onCreate() so it can read
 * any launch Intent debug token extra before installing its provider factory.
 */
class TalkDeckApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseBootstrap.ensureInitialized(this)
    }
}
