package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

class StudySoundPlayer {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val sampleRate = 22050

    fun playFlip(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            playBuffer(generateWhoosh(durationMs = 85, volume = 0.08f))
        }
    }

    fun playCorrect(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            val note1 = generateSineTone(freqHz = 523.25, durationMs = 95, volume = 0.14f)
            val note2 = generateSineTone(freqHz = 659.25, durationMs = 160, volume = 0.15f)
            playBuffer(note1 + note2)
        }
    }

    fun playWrong(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            val note1 = generateSineTone(freqHz = 220.0, durationMs = 110, volume = 0.13f)
            val note2 = generateSineTone(freqHz = 174.61, durationMs = 170, volume = 0.12f)
            playBuffer(note1 + note2)
        }
    }

    fun playClick(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            playBuffer(generateSineTone(freqHz = 780.0, durationMs = 24, volume = 0.06f))
        }
    }

    private fun generateSineTone(freqHz: Double, durationMs: Int, volume: Float): ShortArray {
        val count = (sampleRate * durationMs) / 1000
        val out = ShortArray(count)
        for (i in 0 until count) {
            val t = i.toDouble() / sampleRate
            val progress = i.toDouble() / count
            val attack = (i.toDouble() / (count * 0.12)).coerceAtMost(1.0)
            val decay = exp(-3.5 * progress)
            val sample = sin(2.0 * PI * freqHz * t) * attack * decay * volume
            out[i] = (sample * Short.MAX_VALUE).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return out
    }

    private fun generateWhoosh(durationMs: Int, volume: Float): ShortArray {
        val count = (sampleRate * durationMs) / 1000
        val out = ShortArray(count)
        var filtered = 0.0
        for (i in 0 until count) {
            val progress = i.toDouble() / count
            val envelope = sin(PI * progress) * volume
            val white = Random.nextDouble(-1.0, 1.0)
            filtered = filtered * 0.86 + white * 0.14
            val sample = filtered * envelope
            out[i] = (sample * Short.MAX_VALUE).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return out
    }

    private fun playBuffer(pcm: ShortArray) {
        try {
            val minBytes = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(2)
            val rawBytes = pcm.size * 2
            val targetBytes = maxOf(rawBytes, minBytes)
            val paddedSamples = if (targetBytes > rawBytes) {
                pcm.copyOf((targetBytes + 1) / 2)
            } else {
                pcm
            }
            val bufferBytes = paddedSamples.size * 2

            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferBytes)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(paddedSamples, 0, paddedSamples.size)
            track.play()
            val sleepMs = (paddedSamples.size * 1000L) / sampleRate + 35L
            Thread.sleep(sleepMs)
            track.stop()
            track.release()
        } catch (_: Throwable) {
            // Safe no-op on devices/tests without audio mixer
        }
    }
}
