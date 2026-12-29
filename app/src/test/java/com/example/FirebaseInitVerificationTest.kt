package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.repository.AiConversationRepository
import com.example.data.repository.AiErrorKind
import com.example.data.repository.AiServiceException
import com.example.ui.viewmodel.mapAiErrorMessage
import com.example.util.FirebaseBootstrap
import com.example.util.configureAppCheck
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.ai.ai
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.net.SocketTimeoutException
import java.net.UnknownHostException

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class FirebaseInitVerificationTest {

    @Before
    fun setUp() {
        FirebaseApp.clearInstancesForTest()
    }

    @After
    fun tearDown() {
        FirebaseApp.clearInstancesForTest()
    }

    @Test
    fun `firebase options match google services configuration`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("com.aistudio.talkdeck.kxrmzq", context.packageName)

        val options = FirebaseOptions.fromResource(context)
        assertNotNull("Expected FirebaseOptions.fromResource to return non-null options", options)
        assertEquals("1:850546865800:android:5255ceb4750f935f44d13d", options?.applicationId)
        assertEquals("gen-lang-client-0824057675", options?.projectId)
        assertEquals("850546865800", options?.gcmSenderId)
        assertEquals("gen-lang-client-0824057675.firebasestorage.app", options?.storageBucket)
        assertTrue(context.getString(R.string.google_api_key).isNotBlank())
        assertTrue(context.getString(R.string.recaptcha_site_key).isNotBlank())
    }

    @Test
    fun `bootstrap is idempotent and prepares app check and ai repository`() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        val first = FirebaseBootstrap.ensureInitialized(context)
        val second = FirebaseBootstrap.ensureInitialized(context)

        assertNotNull(first)
        assertSame("Expected no duplicate FirebaseApp creation", first, second)
        assertTrue(FirebaseBootstrap.isInitialized(context))
        assertNull(FirebaseBootstrap.getInitializationError())

        configureAppCheck(context, null)
        assertFalse(FirebaseApp.getApps(context).isEmpty())

        val repo = AiConversationRepository(context)
        val appForAi = repo.requireFirebaseApp()
        assertSame(first, appForAi)

        val model = Firebase.ai(app = appForAi).generativeModel("gemini-3.5-flash-lite")
        assertNotNull(model)
    }

    @Test
    fun `repository without context throws typed error when firebase is uninitialized`() {
        val repo = AiConversationRepository(appContext = null)
        val thrown = runCatching { repo.requireFirebaseApp() }.exceptionOrNull()
        assertTrue(thrown is AiServiceException)
        assertEquals(AiErrorKind.NOT_INITIALIZED, (thrown as AiServiceException).kind)
    }

    @Test
    fun `error mapper produces clear user facing messages`() {
        val notInit = mapAiErrorMessage(AiServiceException(AiErrorKind.NOT_INITIALIZED, "internal"))
        assertTrue(notInit.contains("not ready", ignoreCase = true))
        assertTrue(notInit.contains("offline", ignoreCase = true))

        val offline = mapAiErrorMessage(UnknownHostException("generativelanguage.googleapis.com"))
        assertTrue(offline.contains("internet", ignoreCase = true))

        val timeout = mapAiErrorMessage(SocketTimeoutException("Read timed out"))
        assertTrue(timeout.contains("too long", ignoreCase = true))

        val appCheck = mapAiErrorMessage(RuntimeException("403 App Check token invalid"))
        assertTrue(appCheck.contains("verify", ignoreCase = true))

        val quota = mapAiErrorMessage(RuntimeException("429 RESOURCE_EXHAUSTED quota"))
        assertTrue(quota.contains("busy", ignoreCase = true))

        val unavailable = mapAiErrorMessage(RuntimeException("503 Service unavailable"))
        assertTrue(unavailable.contains("unavailable", ignoreCase = true))

        val rawLeakCheck = mapAiErrorMessage(
            IllegalStateException("Default FirebaseApp is not initialized in this process com.aistudio.talkdeck.kxrmzq.")
        )
        assertFalse("Should not leak raw process name to users", rawLeakCheck.contains("kxrmzq"))
    }
}
