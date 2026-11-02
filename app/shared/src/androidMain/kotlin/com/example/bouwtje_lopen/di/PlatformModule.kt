package com.example.bouwtje_lopen.di

import com.example.bouwtje_lopen.audio.AndroidMicrophoneRecorder
import com.example.bouwtje_lopen.audio.MicrophoneRecorder
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val platformModule = module {

    single<MicrophoneRecorder> {
        AndroidMicrophoneRecorder(
            context = androidContext(),
            onAudioData = { samples, size ->
                // Handle audio yourself
            },
            onError = { error ->
                // Handle errors yourself
                println(error)
            }
        )
    }
}