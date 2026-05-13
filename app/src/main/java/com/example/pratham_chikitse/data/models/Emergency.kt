package com.example.pratham_chikitse.data.models

data class Emergency(
    val id: String,
    val nameKannada: String,
    val nameEnglish: String,
    val severity: Severity,
    val iconRes: Int,
    val steps: List<EmergencyStep>,
    val dos: List<String>,
    val donts: List<String>
)
