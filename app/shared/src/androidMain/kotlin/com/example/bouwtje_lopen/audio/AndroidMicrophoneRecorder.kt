package com.example.bouwtje_lopen.audio

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import androidx.core.content.ContextCompat

class AndroidMicrophoneRecorder(
    private val context: Context,
    private val onAudioData: (ShortArray, Int) -> Unit,
    private val onError: (String) -> Unit = {}
) : MicrophoneRecorder {
    companion object {
        const val SAMPLE_RATE = 16000
        const val CHANNELS = 1
        const val BITS_PER_SAMPLE = 16
    }

    private val channelConfig = AudioFormat.CHANNEL_IN_MONO
    private val audioFormat = AudioFormat.ENCODING_PCM_16BIT

    @Volatile
    private var isRecording = false

    private var audioRecord: AudioRecord? = null
    private var recordingThread: Thread? = null

    @Synchronized
    @SuppressLint("MissingPermission")
    override fun start() {
        if (isRecording) return

        val permissionGranted =
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED

        if (!permissionGranted) {
            onError("Microphone permission not granted")
            return
        }

        try {
            val minBufferSize = AudioRecord.getMinBufferSize(
                SAMPLE_RATE,
                channelConfig,
                audioFormat
            )

            if (minBufferSize <= 0) {
                onError("Unsupported audio configuration")
                return
            }

            // minBufferSize is in bytes.
            val bufferSizeBytes = minBufferSize * 2

            val recorder = AudioRecord(
                MediaRecorder.AudioSource.VOICE_RECOGNITION,
                SAMPLE_RATE,
                channelConfig,
                audioFormat,
                bufferSizeBytes
            )

            if (recorder.state != AudioRecord.STATE_INITIALIZED) {
                recorder.release()
                onError("AudioRecord initialization failed")
                return
            }

            audioRecord = recorder
            recorder.startRecording()

            if (recorder.recordingState !=
                AudioRecord.RECORDSTATE_RECORDING
            ) {
                recorder.release()
                audioRecord = null
                onError("Failed to start recording")
                return
            }

            isRecording = true

            recordingThread = Thread {
                val buffer = ShortArray(2048)

                try {
                    while (isRecording) {
                        val read = recorder.read(
                            buffer,
                            0,
                            buffer.size,
                            AudioRecord.READ_BLOCKING
                        )

                        if (read > 0) {
                            val samples = buffer.copyOf(read)

                            onAudioData(samples, read)

                        } else if (read < 0) {
                            if (isRecording) {
                                onError("AudioRecord read error: $read")
                            }
                            break
                        }
                    }
                } catch (e: Exception) {
                    if (isRecording) {
                        onError("Recording error: ${e.message}")
                    }
                } finally {
                    isRecording = false
                }
            }.apply {
                name = "MicrophoneRecordingThread"
                start()
            }

        } catch (e: SecurityException) {
            isRecording = false
            onError("Microphone permission error: ${e.message}")

        } catch (e: Exception) {
            isRecording = false
            onError("Failed to start recording: ${e.message}")
        }
    }

    @Synchronized
    override fun stop() {
        isRecording = false

        val recorder = audioRecord
        val thread = recordingThread

        try {
            if (recorder?.recordingState ==
                AudioRecord.RECORDSTATE_RECORDING
            ) {
                recorder.stop()
            }
        } catch (_: Exception) {
        }

        try {
            thread?.join(1000)
        } catch (e: InterruptedException) {
            Thread.currentThread().interrupt()
        }

        recorder?.release()

        audioRecord = null
        recordingThread = null
    }
}