package com.example.util

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

enum class AmbientSound(val label: String) {
    OFF("Off"),
    SOFT_RAIN("Soft Rain"),
    WARM_BREEZE("Warm Breeze"),
    NIGHT_HUM("Calm Hum")
}

class AudioHelper(private val context: Context) {

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _activeSound = MutableStateFlow(AmbientSound.OFF)
    val activeSound: StateFlow<AmbientSound> = _activeSound.asStateFlow()

    private var ambientThread: Thread? = null
    @Volatile
    private var ambientRunning = false

    init {
        initTts()
    }

    private fun initTts() {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    tts?.language = Locale.US
                    ttsReady = true
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _isSpeaking.value = true
                        }
                        override fun onDone(utteranceId: String?) {
                            _isSpeaking.value = false
                        }
                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            _isSpeaking.value = false
                        }
                        override fun onError(utteranceId: String?, errorCode: Int) {
                            _isSpeaking.value = false
                        }
                    })
                }
            }
        } catch (_: Exception) {
            ttsReady = false
        }
    }

    fun speak(text: String, rate: Float = 0.95f) {
        if (!ttsReady) return
        try {
            tts?.setSpeechRate(rate.coerceIn(0.6f, 1.5f))
            _isSpeaking.value = true
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "talkdeck_utt_${System.currentTimeMillis()}")
        } catch (_: Exception) {
            _isSpeaking.value = false
        }
    }

    fun stopSpeaking() {
        try {
            tts?.stop()
        } catch (_: Exception) {}
        _isSpeaking.value = false
    }

    fun setAmbientSound(sound: AmbientSound) {
        stopAmbient()
        _activeSound.value = sound
        if (sound == AmbientSound.OFF) return

        ambientRunning = true
        ambientThread = Thread {
            val sampleRate = 22050
            val bufferSize = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(4096)

            var track: AudioTrack? = null
            try {
                val audioFormat = AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(audioFormat)
                    .setBufferSizeInBytes(bufferSize)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                track.play()
                val samples = ShortArray(1024)
                var b0 = 0.0
                var b1 = 0.0
                var b2 = 0.0
                var phase = 0.0
                var lfo = 0.0

                while (ambientRunning) {
                    for (i in samples.indices) {
                        val white = Random.nextDouble(-1.0, 1.0)
                        val value = when (sound) {
                            AmbientSound.SOFT_RAIN -> {
                                // Smooth pink-ish filtered rain noise
                                b0 = 0.997 * b0 + white * 0.029
                                b1 = 0.985 * b1 + white * 0.032
                                b2 = 0.950 * b2 + white * 0.048
                                (b0 + b1 + b2 + white * 0.02) * 0.25
                            }
                            AmbientSound.WARM_BREEZE -> {
                                lfo += 0.00018
                                val swell = 0.45 + 0.35 * sin(lfo)
                                b0 = 0.992 * b0 + white * 0.015
                                b0 * swell * 0.9
                            }
                            AmbientSound.NIGHT_HUM -> {
                                phase += (2.0 * PI * 110.0) / sampleRate
                                val harmonic = sin(phase) * 0.55 + sin(phase * 1.5) * 0.25 + sin(phase * 2.0) * 0.1
                                lfo += 0.00025
                                val breath = 0.65 + 0.35 * sin(lfo)
                                harmonic * breath * 0.09
                            }
                            AmbientSound.OFF -> 0.0
                        }
                        samples[i] = (value.coerceIn(-1.0, 1.0) * 18000).toInt().toShort()
                    }
                    track.write(samples, 0, samples.size)
                }
            } catch (_: Exception) {
                // Ignore audio hardware issues on constrained devices
            } finally {
                try {
                    track?.stop()
                    track?.release()
                } catch (_: Exception) {}
            }
        }.apply {
            isDaemon = true
            start()
        }
    }

    fun stopAmbient() {
        ambientRunning = false
        try {
            ambientThread?.join(150)
        } catch (_: Exception) {}
        ambientThread = null
        _activeSound.value = AmbientSound.OFF
    }

    fun hapticClick(enabled: Boolean, strong: Boolean = false) {
        if (!enabled) return
        try {
            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vm?.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
            if (vibrator != null && vibrator.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    vibrator.vibrate(
                        VibrationEffect.createPredefined(
                            if (strong) VibrationEffect.EFFECT_HEAVY_CLICK else VibrationEffect.EFFECT_TICK
                        )
                    )
                } else {
                    @Suppress("DEPRECATION")
                    vibrator.vibrate(if (strong) 35L else 15L)
                }
            }
        } catch (_: Exception) {}
    }

    fun release() {
        stopAmbient()
        stopSpeaking()
        try {
            tts?.shutdown()
        } catch (_: Exception) {}
        tts = null
    }
}
