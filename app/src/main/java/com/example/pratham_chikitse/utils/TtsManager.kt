package com.example.pratham_chikitse.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

object TtsManager {
    private var tts: TextToSpeech? = null
    private var ready = false
    private val localeKannada = Locale("kn", "IN")
    private val localeEnglish = Locale("en", "IN")

    fun initialize(context: Context) {
        if (tts != null) return
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(localeKannada) ?: TextToSpeech.LANG_NOT_SUPPORTED
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(localeEnglish)
                }
                ready = true
            }
        }
    }

    fun speak(text: String) {
        if (!ready) return
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "pratham_step")
    }

    fun speakStepBilingual(stepNumber: Int, english: String, kannada: String) {
        if (!ready) return

        val safeEnglish = english.trim()
        val safeKannada = kannada.trim()

        // Speak once in English, then once in Kannada.
        tts?.setLanguage(localeEnglish)
        tts?.speak("Step $stepNumber. $safeEnglish", TextToSpeech.QUEUE_FLUSH, null, "pratham_step_en_$stepNumber")

        tts?.setLanguage(localeKannada)
        tts?.speak("ಹಂತ $stepNumber. $safeKannada", TextToSpeech.QUEUE_ADD, null, "pratham_step_kn_$stepNumber")
    }

    fun stop() {
        tts?.stop()
    }
}
