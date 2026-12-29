package com.example.util

import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.BuildConfig
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.recaptcha.RecaptchaAppCheckProviderFactory

private const val TAG = "AppCheckInit"

private const val DEBUG_TOKEN_EXTRA = "FIREBASE_APPCHECK_DEBUG_TOKEN"
private const val DEBUG_STORE_PREFIX = "com.google.firebase.appcheck.debug.store."
private const val DEBUG_SECRET_KEY = "com.google.firebase.appcheck.debug.DEBUG_SECRET"

@Volatile
private var lastInstalledAppRef: java.lang.ref.WeakReference<FirebaseApp>? = null

@Volatile
private var lastInstalledDebugToken: String? = null

/**
 * Configures Firebase App Check using the launch [intent] before any Firebase AI operations.
 * Must be called from MainActivity.onCreate() (not Application.onCreate()) so launch extras are
 * available in debug builds.
 */
fun configureAppCheck(context: Context, intent: Intent?) {
    val appContext = context.applicationContext ?: context
    val firebaseApp: FirebaseApp = FirebaseBootstrap.ensureInitialized(appContext) ?: run {
        Log.e(
            TAG,
            "Skipping App Check setup because default FirebaseApp failed to initialize: " +
                (FirebaseBootstrap.getInitializationError() ?: "unknown error")
        )
        return
    }

    val alreadyInstalledForApp = lastInstalledAppRef?.get() === firebaseApp

    try {
        if (BuildConfig.DEBUG) {
            val debugToken = intent?.getStringExtra(DEBUG_TOKEN_EXTRA)
            val tokenChanged = !debugToken.isNullOrEmpty() && debugToken != lastInstalledDebugToken
            if (alreadyInstalledForApp && !tokenChanged) {
                return
            }

            if (!debugToken.isNullOrEmpty()) {
                val persistenceKey = firebaseApp.persistenceKey
                val prefs = appContext.getSharedPreferences(
                    "$DEBUG_STORE_PREFIX$persistenceKey",
                    Context.MODE_PRIVATE
                )
                // Synchronous commit() is required before DebugAppCheckProviderFactory initializes.
                prefs.edit()
                    .putString(DEBUG_SECRET_KEY, debugToken)
                    .commit()
                lastInstalledDebugToken = debugToken
                Log.d(TAG, "App Check debug secret configured successfully.")
            } else {
                Log.w(TAG, "No debug token found in Intent extra.")
            }

            FirebaseAppCheck.getInstance(firebaseApp).installAppCheckProviderFactory(
                DebugAppCheckProviderFactory.getInstance()
            )
            lastInstalledAppRef = java.lang.ref.WeakReference(firebaseApp)
            Log.d(TAG, "DebugAppCheckProviderFactory installed.")
        } else {
            if (alreadyInstalledForApp) {
                return
            }

            val resId = appContext.resources.getIdentifier(
                "recaptcha_site_key",
                "string",
                appContext.packageName
            )
            if (resId == 0) {
                Log.e(TAG, "recaptcha_site_key string resource not found in package.")
                return
            }
            val siteKey = appContext.getString(resId)
            if (siteKey.isNotBlank()) {
                FirebaseAppCheck.getInstance(firebaseApp).installAppCheckProviderFactory(
                    RecaptchaAppCheckProviderFactory.getInstance(siteKey)
                )
                lastInstalledAppRef = java.lang.ref.WeakReference(firebaseApp)
                Log.d(TAG, "RecaptchaAppCheckProviderFactory installed.")
            } else {
                Log.e(TAG, "recaptcha_site_key resource string is blank.")
            }
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to initialize Firebase App Check", e)
    }
}
