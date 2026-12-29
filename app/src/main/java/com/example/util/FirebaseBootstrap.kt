package com.example.util

import android.content.Context
import android.util.Log
import com.example.R
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions

private const val TAG = "FirebaseBootstrap"
private const val DEFAULT_APP_NAME = FirebaseApp.DEFAULT_APP_NAME

/**
 * Single source of truth for initializing the default [FirebaseApp].
 *
 * Firebase normally initializes via FirebaseInitProvider from google-services.json resources.
 * If that path returns null (for example when StringResourceValueReader fails to resolve the
 * resource package name on certain devices), this falls back to building [FirebaseOptions]
 * directly from the generated R.string resources.
 */
object FirebaseBootstrap {

    @Volatile
    private var lastInitError: String? = null

    fun getInitializationError(): String? = lastInitError

    fun isInitialized(context: Context): Boolean {
        val appContext = context.applicationContext ?: context
        return FirebaseApp.getApps(appContext).any { it.name == DEFAULT_APP_NAME }
    }

    @Synchronized
    fun ensureInitialized(context: Context): FirebaseApp? {
        val appContext = context.applicationContext ?: context

        return try {
            val existing = FirebaseApp.getApps(appContext)
                .firstOrNull { it.name == DEFAULT_APP_NAME }
            if (existing != null) {
                lastInitError = null
                return existing
            }

            // Primary path: standard Google Services resource initialization
            val autoInitialized = FirebaseApp.initializeApp(appContext)
            if (autoInitialized != null) {
                lastInitError = null
                Log.d(TAG, "Default FirebaseApp initialized via FirebaseOptions.fromResource.")
                return autoInitialized
            }

            // Fallback path: read generated R.string values directly from this app package
            val options = buildOptionsFromResources(appContext)
            if (options == null) {
                lastInitError = "Firebase configuration resources (google_app_id / google_api_key) are missing or empty."
                Log.e(TAG, lastInitError!!)
                return null
            }

            val initialized = FirebaseApp.initializeApp(appContext, options, DEFAULT_APP_NAME)
            lastInitError = null
            Log.d(TAG, "Default FirebaseApp initialized from generated Firebase resources.")
            initialized
        } catch (e: Exception) {
            lastInitError = e.message ?: e::class.java.simpleName
            Log.e(TAG, "Failed to initialize default FirebaseApp", e)
            null
        }
    }

    private fun buildOptionsFromResources(context: Context): FirebaseOptions? {
        val appId = readString(context, R.string.google_app_id)
        val apiKey = readString(context, R.string.google_api_key)
        if (appId.isNullOrBlank() || apiKey.isNullOrBlank()) {
            return null
        }

        val builder = FirebaseOptions.Builder()
            .setApplicationId(appId)
            .setApiKey(apiKey)

        readString(context, R.string.project_id)
            ?.takeIf { it.isNotBlank() }
            ?.let(builder::setProjectId)
        readString(context, R.string.gcm_defaultSenderId)
            ?.takeIf { it.isNotBlank() }
            ?.let(builder::setGcmSenderId)
        readString(context, R.string.google_storage_bucket)
            ?.takeIf { it.isNotBlank() }
            ?.let(builder::setStorageBucket)
        readString(context, R.string.recaptcha_site_key)
            ?.takeIf { it.isNotBlank() }
            ?.let(builder::setRecaptchaSiteKey)

        return builder.build()
    }

    private fun readString(context: Context, resId: Int): String? {
        return try {
            context.getString(resId)
        } catch (e: Exception) {
            Log.w(TAG, "Could not read Firebase resource id=$resId", e)
            null
        }
    }
}
