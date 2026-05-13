package com.example.pratham_chikitse.data.models

data class EmergencyStep(
    val stepNumber: Int,
    val instructionKannada: String,
    val instructionEnglish: String,
    val illustrationRes: Int? = null
)
