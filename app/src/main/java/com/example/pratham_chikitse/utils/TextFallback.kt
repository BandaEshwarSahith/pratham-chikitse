package com.example.pratham_chikitse.utils

private const val CORRUPTION_MARKER = '?'

fun isCorruptedText(value: String): Boolean = value.contains(CORRUPTION_MARKER)

fun preferKannadaOrEnglish(kannada: String, english: String): String {
    return if (isCorruptedText(kannada) || kannada.isBlank()) english else kannada
}
