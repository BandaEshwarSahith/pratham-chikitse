package com.example.pratham_chikitse.data

import com.example.pratham_chikitse.R
import com.example.pratham_chikitse.data.models.Emergency
import com.example.pratham_chikitse.data.models.EmergencyStep
import com.example.pratham_chikitse.data.models.Severity
import com.example.pratham_chikitse.utils.isCorruptedText
import com.example.pratham_chikitse.utils.preferKannadaOrEnglish

private fun steps(vararg data: Pair<String, String>): List<EmergencyStep> =
    data.mapIndexed { index, pair ->
        EmergencyStep(index + 1, preferKannadaOrEnglish(pair.first, pair.second), pair.second)
    }

private fun sanitizeTips(values: List<String>): List<String> {
    val fallback = listOf(
        "Follow the first-aid steps.",
        "Keep the person calm and safe.",
        "Call 108 for urgent help."
    )
    return values.mapIndexed { index, value ->
        if (isCorruptedText(value)) fallback.getOrElse(index) { fallback.last() } else value
    }
}

private fun emergency(
    id: String,
    nameKannada: String,
    nameEnglish: String,
    severity: Severity,
    iconRes: Int,
    steps: List<EmergencyStep>,
    dos: List<String>,
    donts: List<String>
): Emergency = Emergency(
    id = id,
    nameKannada = preferKannadaOrEnglish(nameKannada, nameEnglish),
    nameEnglish = nameEnglish,
    severity = severity,
    iconRes = iconRes,
    steps = steps,
    dos = sanitizeTips(dos),
    donts = sanitizeTips(donts)
)

val allEmergencies: List<Emergency> = listOf(
    emergency("snake_bite", "ಹಾವು ಕಚ್ಚು", "Snake Bite", Severity.CRITICAL, R.drawable.ic_emergency_snake_bite,
        steps(
            "ರೋಗಿಯನ್ನು ಶಾಂತವಾಗಿ ಅಚಲವಾಗಿ ಇಡಿ." to "Keep the patient calm and still.",
            "ಕಚ್ಚಿದ ಭಾಗದ ಹತ್ತಿರದ ಬಿಗಿ ಬಟ್ಟೆಗಳನ್ನು ತೆಗೆದುಹಾಕಿ." to "Remove tight clothing near the bite.",
            "ಕಚ್ಚಿದ ಅಂಗವನ್ನು ಹೃದಯ ಮಟ್ಟಕ್ಕಿಂತ ಕೆಳಗೆ ಇಡಿ." to "Keep the bitten limb below heart level.",
            "ಗಾಯವನ್ನು ಕತ್ತರಿಸಬೇಡಿ, ವಿಷ ಹೀರಬೇಡಿ." to "Do not cut the wound or suck venom.",
            "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 immediately."
        ),
        listOf("ರೋಗಿಯನ್ನು ಶಾಂತಗೊಳಿಸಿ", "ಕಚ್ಚಿದ ಭಾಗವನ್ನು ಅಚಲವಾಗಿ ಇಡಿ", "108 ಗೆ ತಕ್ಷಣ ಕರೆ ಮಾಡಿ", "ಅಂಗವನ್ನು ಕೆಳಮಟ್ಟದಲ್ಲಿ ಇಡಿ"),
        listOf("ಗಾಯವನ್ನು ಕತ್ತರಿಸಬೇಡಿ", "ವಿಷವನ್ನು ಹೀರಬೇಡಿ", "ಓಡಾಡಲು ಬಿಡಬೇಡಿ", "ಮದ್ಯ ಕೊಡಬೇಡಿ")
    ),
    emergency("heart_attack", "ಹೃದಯಾಘಾತ", "Heart Attack", Severity.CRITICAL, R.drawable.ic_emergency_heart_attack,
        steps(
            "ವ್ಯಕ್ತಿಯನ್ನು ಕುಳ್ಳಿರಿಸಿ, ಬಿಗಿ ಬಟ್ಟೆಗಳನ್ನು ಸಡಿಲಗೊಳಿಸಿ." to "Seat the person and loosen tight clothes.",
            "ಮೂರ್ಛೆ, ಎದೆನೋವು, ಬೆವರು, ಉಸಿರಾಟ ತೊಂದರೆ ಗಮನಿಸಿ." to "Observe chest pain, sweating, and breathlessness.",
            "ಅಲರ್ಜಿ ಇಲ್ಲದೇ ಜಾಗೃತನಿದ್ದರೆ ಮಾತ್ರ ಆಸ್ಪಿರಿನ್ ನೀಡಿ." to "Give aspirin only if not allergic and conscious.",
            "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 immediately.",
            "ಉಸಿರಾಟ ಇಲ್ಲದೆ ಪ್ರತಿಕ್ರಿಯೆ ಇಲ್ಲದಿದ್ದರೆ CPR ಪ್ರಾರಂಭಿಸಿ." to "Start CPR if unresponsive and not breathing."
        ),
        listOf("ವ್ಯಕ್ತಿಯನ್ನು ವಿಶ್ರಾಂತ ಸ್ಥಿತಿಯಲ್ಲಿ ಇಡಿ", "CPR ತಿಳಿದಿದ್ದರೆ ನೀಡಿ", "ಲಕ್ಷಣಗಳನ್ನು ನಿಗಾದಲ್ಲಿ ಇಡಿ"),
        listOf("ನಡೆಯಲು ಬಿಡಬೇಡಿ", "ಅವಸರ ಬೇಡ", "ವೈದ್ಯ ಸಲಹೆ ಇಲ್ಲದೆ ಔಷಧಿ ಕೊಡಬೇಡಿ")
    ),
    emergency("burns", "ಸುಟ್ಟ ಗಾಯ", "Burns", Severity.URGENT, R.drawable.ic_emergency_burns,
        steps(
            "ಸುಟ್ಟ ಭಾಗವನ್ನು ಹರಿಯುವ ನೀರಿನಲ್ಲಿ 20 ನಿಮಿಷ ತಣ್ಣಗಾಗಿಸಿ." to "Cool the burn under running water for 20 minutes.",
            "ಸುಟ್ಟ ಭಾಗದ ಹತ್ತಿರದ ಉಂಗುರ/ಬಿಗಿ ವಸ್ತುಗಳನ್ನು ತೆಗೆದುಹಾಕಿ." to "Remove rings or tight items near the burn.",
            "ಸ್ವಚ್ಛ ಅಂಟದ ಬಟ್ಟೆಯಿಂದ ಮುಚ್ಚಿ." to "Cover with clean non-stick cloth.",
            "ಎಣ್ಣೆ, ಬೆಣ್ಣೆ ಅಥವಾ ಟೂತ್‌ಪೇಸ್ಟ್ ಹಚ್ಚಬೇಡಿ." to "Do not apply oil, butter, or toothpaste.",
            "ಆಳವಾದ ಅಥವಾ ದೊಡ್ಡ ಸುಟ್ಟ ಗಾಯಕ್ಕೆ ತಕ್ಷಣ ಚಿಕಿತ್ಸೆ ಪಡೆಯಿರಿ." to "Seek urgent care for deep or large burns."
        ),
        listOf("ತಣ್ಣೀರಿನಿಂದ ತಣ್ಣಗಾಗಿಸಿ", "ಸ್ವಚ್ಛ ಬಟ್ಟೆ ಬಳಸಿ", "ತಕ್ಷಣ ಚಿಕಿತ್ಸೆ ಪಡೆಯಿರಿ"),
        listOf("ಐಸ್ ನೇರವಾಗಿ ಹಾಕಬೇಡಿ", "ಮನೆಮದ್ದು ಹಚ್ಚಬೇಡಿ", "ಕಡ್ಡಾಯವಾಗಿ ಬ್ಲಿಸ್ಟರ್ ಒಡೆಯಬೇಡಿ")
    ),
    emergency("fracture", "ಎಲುಬು ಮುರಿತ", "Fracture", Severity.URGENT, R.drawable.ic_emergency_fracture,
        steps(
            "ಗಾಯವಾದ ಅಂಗವನ್ನು ಕದಲಿಸಬೇಡಿ." to "Do not move the injured limb.",
            "ಸಾಧ್ಯವಾದರೆ ಸ್ಪ್ಲಿಂಟ್ ಮೂಲಕ ಸ್ಥಿರಗೊಳಿಸಿ." to "Immobilize with a splint if available.",
            "ಊತ ಕಡಿಮೆಗೆ ಬಟ್ಟೆಯಲ್ಲಿ ಸುತ್ತಿದ ಐಸ್ ಇಡಿ." to "Apply wrapped ice pack to reduce swelling.",
            "ರಕ್ತಸ್ರಾವ ಇದ್ದರೆ ಮೃದುವಾಗಿ ಒತ್ತಡ ನೀಡಿ." to "Control bleeding with gentle pressure.",
            "ಸುರಕ್ಷಿತವಾಗಿ ಆಸ್ಪತ್ರೆಗೆ ಕರೆದೊಯ್ಯಿರಿ." to "Transport safely to hospital."
        ),
        listOf("ಅಂಗವನ್ನು ಸ್ಥಿರವಾಗಿಡಿ", "ನೋವು ಕಡಿಮೆ ಮಾಡಲು ಐಸ್ ಬಳಸಿ", "ರೋಗಿಯನ್ನು ಸಮಾಧಾನಪಡಿಸಿ"),
        listOf("ಬಲವಂತವಾಗಿ ಸರಿಪಡಿಸಲು ಯತ್ನಿಸಬೇಡಿ", "ಅಂಗವನ್ನು ಎಳೆಯಬೇಡಿ", "ಅತಿಯಾಗಿ ಒತ್ತಡ ಕೊಡಬೇಡಿ")
    ),
    emergency("choking", "ಗಂಟಲು ಮುಚ್ಚು", "Choking", Severity.CRITICAL, R.drawable.ic_emergency_choking,
        steps(
            "ಸಾಧ್ಯವಾದರೆ ಕೆಮ್ಮಲು ಪ್ರೋತ್ಸಾಹಿಸಿ." to "Encourage coughing if possible.",
            "ಉಸಿರಾಟ ಆಗದಿದ್ದರೆ ಬೆನ್ನಿನ ಮೇಲೆ 5 ಬಡಿತ ನೀಡಿ." to "Give 5 back blows if unable to breathe.",
            "ನಂತರ ಹೊಟ್ಟೆ ಮೇಲೆ 5 thrust ನೀಡಿ." to "Then provide 5 abdominal thrusts.",
            "ಬೆನ್ನು ಬಡಿತ ಮತ್ತು thrustಗಳನ್ನು ಪರ್ಯಾಯವಾಗಿ ಮಾಡಿ." to "Alternate back blows and thrusts.",
            "ಪ್ರತಿಕ್ರಿಯೆ ಇಲ್ಲದಿದ್ದರೆ CPR ಮಾಡಿ, 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Start CPR and call 108 if unconscious."
        ),
        listOf("ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ", "108 ಗೆ ತಕ್ಷಣ ಕರೆ ಮಾಡಿ", "ಸಹಾಯ ಬರುವವರೆಗೆ ನಿಗಾ ಇಡಿ"),
        listOf("ನೀರು ಬಲವಂತವಾಗಿ ಕೊಡಬೇಡಿ", "ಅನಗತ್ಯವಾಗಿ ಬಾಯಿಗೆ ಕೈ ಹಾಕಬೇಡಿ", "ವಿಳಂಬ ಮಾಡಬೇಡಿ")
    ),
    emergency("electric_shock", "ವಿದ್ಯುತ್ ಶಾಕ್", "Electric Shock", Severity.CRITICAL, R.drawable.ic_emergency_electric_shock,
        steps(
            "ಮೊದಲು ವಿದ್ಯುತ್ ಸರಬರಾಜನ್ನು ನಿಲ್ಲಿಸಿ." to "Turn off power source first.",
            "ಒಣ, ವಿದ್ಯುತ್ ಸಾಗಿಸದ ವಸ್ತುವಿನಿಂದ ವ್ಯಕ್ತಿಯನ್ನು ಬೇರ್ಪಡಿಸಿ." to "Use dry non-conductive object to separate person.",
            "ಉಸಿರಾಟ ಮತ್ತು ನಾಡಿ ಪರಿಶೀಲಿಸಿ." to "Check breathing and pulse.",
            "ಅಗತ್ಯವಿದ್ದರೆ CPR ಪ್ರಾರಂಭಿಸಿ." to "Start CPR if needed.",
            "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 immediately."
        ),
        listOf("ವಿದ್ಯುತ್ ಮೂಲವನ್ನು ಕಡಿತಗೊಳಿಸಿ", "ಒಣ ವಸ್ತು ಬಳಸಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ"),
        listOf("ನೇರವಾಗಿ ಸ್ಪರ್ಶಿಸಬೇಡಿ", "ತೇವವಸ್ತು ಬಳಸಬೇಡಿ", "ವೈದ್ಯ ಸಹಾಯ ವಿಳಂಬಿಸಬೇಡಿ")
    ),
    emergency("drowning", "ಮುಳುಗು ಅಪಘಾತ", "Drowning", Severity.CRITICAL, R.drawable.ic_emergency_drowning,
        steps(
            "ನಿಮ್ಮ ಸುರಕ್ಷತೆಯನ್ನು ಕಾಪಾಡಿಕೊಂಡೇ ರಕ್ಷಿಸಿ." to "Rescue without putting yourself at risk.",
            "ತಕ್ಷಣ ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ." to "Check breathing immediately.",
            "ಉಸಿರಾಟ ಇಲ್ಲದಿದ್ದರೆ rescue breaths/CPR ಆರಂಭಿಸಿ." to "Begin rescue breaths/CPR if not breathing.",
            "ಒದ್ದೆ ಬಟ್ಟೆ ತೆಗೆಯಿಸಿ ದೇಹವನ್ನು ಸೆಕೆಯಾಗಿ ಇಡಿ." to "Remove wet clothes and keep warm.",
            "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 right away."
        ),
        listOf("ಅಗತ್ಯವಿದ್ದರೆ CPR ನೀಡಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ", "ದೇಹವನ್ನು ಬೆಚ್ಚಗಿರಿಸಿ"),
        listOf("ನೀರು ಹೊರಹಾಕಲು ಬಲವಂತ ಮಾಡಬೇಡಿ", "ಅನಗತ್ಯವಾಗಿ ದೇಹ ಕದಲಿಸಬೇಡಿ", "ಸಹಾಯಕ್ಕೆ ವಿಳಂಬ ಬೇಡ")
    ),
    emergency("head_injury", "ತಲೆ ಗಾಯ", "Head Injury", Severity.URGENT, R.drawable.ic_emergency_head_injury,
        steps(
            "ವ್ಯಕ್ತಿಯನ್ನು ಮಲಗಿಸಿ ಅಚಲವಾಗಿ ಇಡಿ." to "Lay the person down and keep still.",
            "ರಕ್ತಸ್ರಾವ ಇದ್ದರೆ ಮೃದುವಾಗಿ ಒತ್ತಡ ನೀಡಿ." to "Apply gentle pressure for bleeding.",
            "ಓಕುಳಿ, ಗೊಂದಲ, ಮೂರ್ಛೆ ಲಕ್ಷಣಗಳನ್ನು ಗಮನಿಸಿ." to "Watch for vomiting, confusion, or unconsciousness.",
            "ಗಂಭೀರ ಲಕ್ಷಣಗಳಿಗೆ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 for serious symptoms.",
            "ಮೂಳೆ ಗಾಯ ಅನುಮಾನ ಇದ್ದರೆ ಕುತ್ತಿಗೆಯನ್ನು ಬೆಂಬಲಿಸಿ." to "Support neck if spinal injury suspected."
        ),
        listOf("ವಿಶ್ರಾಂತಿ ಕೊಡಿ", "ಲಕ್ಷಣಗಳು ಗಮನಿಸಿ", "ಕುತ್ತಿಗೆಗೆ ಬೆಂಬಲ ನೀಡಿ"),
        listOf("ತಲೆಯನ್ನು ಹೆಚ್ಚು ಕದಲಿಸಬೇಡಿ", "ಭಾರವಾದ ಆಹಾರ ಕೊಡಬೇಡಿ", "ಲಕ್ಷಣಗಳನ್ನು ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ")
    ),
    emergency("heat_stroke", "ಬಿಸಿ ಅಬ್ಬರ", "Heat Stroke", Severity.MODERATE, R.drawable.ic_emergency_heat_stroke,
        steps(
            "ತಂಪಾದ ನೆರಳಿನ ಸ್ಥಳಕ್ಕೆ ಕರೆದೊಯ್ಯಿರಿ." to "Move to a cool shaded place.",
            "ಬಿಗಿ ಬಟ್ಟೆಗಳನ್ನು ಸಡಿಲಗೊಳಿಸಿ." to "Loosen excess clothing.",
            "ಒದ್ದೆ ಬಟ್ಟೆ/ಪಂಕಾ ಬಳಸಿ ದೇಹ ತಣ್ಣಗಾಗಿಸಿ." to "Cool body with wet cloth or fan.",
            "ಜಾಗೃತನಿದ್ದರೆ ಸ್ವಲ್ಪಸ್ವಲ್ಪವಾಗಿ ನೀರು ನೀಡಿ." to "Give sips of water if conscious.",
            "ವೇಗವಾಗಿ ಸುಧಾರಣೆ ಇಲ್ಲದಿದ್ದರೆ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 if no quick improvement."
        ),
        listOf("ತಂಪಾದ ಸ್ಥಳಕ್ಕೆ ಕರೆದೊಯ್ಯಿರಿ", "ದೇಹ ತಣ್ಣಗಾಗಿಸಿ", "ನೀರು ನೀಡಿ"),
        listOf("ಬಿಸಿಲಿನಲ್ಲಿ ಬಿಡಬೇಡಿ", "ಭಾರಿ ವ್ಯಾಯಾಮ ಮಾಡಿಸಬೇಡಿ", "ಲಕ್ಷಣ ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ")
    ),
    emergency("hypothermia", "ತಣ್ಣಿ ಅಬ್ಬರ", "Hypothermia", Severity.MODERATE, R.drawable.ic_emergency_hypothermia,
        steps(
            "ಬೆಚ್ಚಗಿನ ಒಣ ಸ್ಥಳಕ್ಕೆ ಕರೆದೊಯ್ಯಿರಿ." to "Move to a warm dry place.",
            "ಒದ್ದೆ ಬಟ್ಟೆಗಳನ್ನು ತೆಗೆದುಹಾಕಿ." to "Remove wet clothing.",
            "ಹೊದಿಕೆಗಳಿಂದ ನಿಧಾನವಾಗಿ ಬೆಚ್ಚಗಾಗಿಸಿ." to "Warm gradually with blankets.",
            "ಜಾಗೃತನಿದ್ದರೆ ಬೆಚ್ಚಗಿನ ಪಾನೀಯ ನೀಡಿ." to "Give warm drinks if alert.",
            "ತೀವ್ರ ನಡುಕು/ಗೊಂದಲ ಇದ್ದರೆ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 for severe shivering/confusion."
        ),
        listOf("ಹೊದಿಕೆ ಬಳಸಿ ಸೆಕೆಯಿರಿ", "ಒದ್ದೆ ಬಟ್ಟೆ ಬದಲಿಸಿ", "ಸ್ಥಿತಿ ಗಮನಿಸಿ"),
        listOf("ತಕ್ಷಣ ಬಿಸಿ ನೀರಿಗೆ ಮುಳುಗಿಸಬೇಡಿ", "ಮದ್ಯ ಕೊಡಬೇಡಿ", "ಅತಿಯಾಗಿ ರಗೆಯಬೇಡಿ")
    ),
    emergency("severe_bleeding", "ತೀವ್ರ ರಕ್ತಸ್ರಾವ", "Severe Bleeding", Severity.CRITICAL, R.drawable.ic_emergency_severe_bleeding,
        steps(
            "ಗಾಯದ ಮೇಲೆ ನೇರ ಒತ್ತಡ ನೀಡಿ." to "Apply direct pressure to wound.",
            "ಸ್ವಚ್ಛ ಬಟ್ಟೆ/ಬಂಧೇಜ್ ಬಳಸಿ." to "Use clean cloth/bandage.",
            "ಸಾಧ್ಯವಾದರೆ ಗಾಯವಾದ ಅಂಗವನ್ನು ಎತ್ತಿ ಇಡಿ." to "Raise injured limb if possible.",
            "ನೆನೆಯಿದ ಪಟ್ಟಿಯನ್ನು ತೆಗೆದಿಲ್ಲದೆ ಮೇಲಿಂದ ಇನ್ನೊಂದು ಹಾಕಿ." to "Add more dressing without removing soaked one.",
            "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 immediately."
        ),
        listOf("ನೇರ ಒತ್ತಡ ನೀಡಿ", "ಸ್ವಚ್ಛ ಪಟ್ಟಿಯನ್ನು ಬಳಸಿ", "ಗಾಯ ಭಾಗವನ್ನು ಎತ್ತಿ ಇಡಿ"),
        listOf("ನೆನೆಯಿದ ಪಟ್ಟಿಯನ್ನು ತೆಗೆಯಬೇಡಿ", "ಗಾಯದೊಳಗಿನ ವಸ್ತು ತೆಗೆದುಹಾಕಬೇಡಿ", "ಸಹಾಯಕ್ಕೆ ವಿಳಂಬಿಸಬೇಡಿ")
    ),
    emergency("poisoning", "ವಿಷ ಸೇವನೆ", "Poisoning", Severity.URGENT, R.drawable.ic_emergency_poisoning,
        steps(
            "ವಿಷದ ಮೂಲವನ್ನು ಸುರಕ್ಷಿತವಾಗಿ ದೂರ ಮಾಡಿ." to "Remove poison source safely.",
            "ಶ್ವಾಸಮಾರ್ಗ ಮತ್ತು ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ." to "Check airway and breathing.",
            "ವಿಷದ ಡಬ್ಬಿ/ಮಾದರಿಯನ್ನು ವೈದ್ಯರಿಗೆ ಉಳಿಸಿ." to "Keep poison container/sample for doctors.",
            "ಸಲಹೆಯಿಲ್ಲದೆ ವಾಂತಿ ಮಾಡಿಸಬೇಡಿ." to "Do not induce vomiting unless advised.",
            "108 ಗೆ ಕರೆ ಮಾಡಿ, ತುರ್ತು ಸಹಾಯ ಪಡೆಯಿರಿ." to "Call 108 and seek poison support."
        ),
        listOf("ಮೂಲವನ್ನು ದೂರಿಸಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ", "ಡಬ್ಬಿ ವೈದ್ಯರಿಗೆ ತೋರಿಸಿ"),
        listOf("ಹಾಲು/ಔಷಧಿಯನ್ನು ತುರ್ತಾಗಿ ಕೊಡಬೇಡಿ", "ಸ್ವಯಂ ಚಿಕಿತ್ಸೆ ಮಾಡಬೇಡಿ", "ತೀವ್ರ ಲಕ್ಷಣ ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ")
    ),
    emergency("fainting", "ಮೂರ್ಛೆ", "Fainting / Unconscious", Severity.MODERATE, R.drawable.ic_emergency_fainting,
        steps(
            "ವ್ಯಕ್ತಿಯನ್ನು ನೆಲದ ಮೇಲೆ ಸಮವಾಗಿ ಮಲಗಿಸಿ." to "Lay the person flat.",
            "ಕಾಲುಗಳನ್ನು ಸ್ವಲ್ಪ ಎತ್ತಿ ಇಡಿ." to "Raise legs slightly.",
            "ಬಿಗಿ ಬಟ್ಟೆಗಳನ್ನು ಸಡಿಲಗೊಳಿಸಿ." to "Loosen tight clothing.",
            "ಉಸಿರಾಟ ಮತ್ತು ನಾಡಿ ಪರಿಶೀಲಿಸಿ." to "Check breathing and pulse.",
            "1 ನಿಮಿಷಕ್ಕೂ ಹೆಚ್ಚು ಮೂರ್ಛೆಯಿದ್ದರೆ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 if unconscious beyond 1 minute."
        ),
        listOf("ಗಾಳಿ ಹರಿಯುವಂತೆ ಇಡಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ", "ಕಾಲುಗಳನ್ನು ಸ್ವಲ್ಪ ಎತ್ತಿ"),
        listOf("ಬಲವಂತವಾಗಿ ಎಬ್ಬಿಸಬೇಡಿ", "ತಿನ್ನಲು/ಕುಡಿಯಲು ತಕ್ಷಣ ಕೊಡಬೇಡಿ", "ಅವಸರ ಪಡಬೇಡಿ")
    ),
    emergency("eye_injury", "ಕಣ್ಣು ಗಾಯ", "Eye Injury", Severity.MODERATE, R.drawable.ic_emergency_eye_injury,
        steps(
            "ಕಣ್ಣನ್ನು ಒರೆಯಬೇಡಿ." to "Do not rub the eye.",
            "ರಾಸಾಯನಿಕ ಬಿದ್ದಿದ್ದರೆ ಸ್ವಚ್ಛ ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ." to "Flush with clean water for chemical exposure.",
            "ಕಣ್ಣಿನೊಳಗೆ ಅಂಟಿರುವ ವಸ್ತು ತೆಗೆದುಹಾಕಬೇಡಿ." to "Do not remove embedded object.",
            "ಸ್ಟೆರೈಲ್ ಗಾಜಿನಿಂದ ಸಡಿಲವಾಗಿ ಮುಚ್ಚಿ." to "Cover eye lightly with sterile dressing.",
            "ತಕ್ಷಣ ಕಣ್ಣಿನ ತಜ್ಞರನ್ನು ಸಂಪರ್ಕಿಸಿ." to "Seek urgent eye specialist care."
        ),
        listOf("ಸ್ವಚ್ಛ ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ", "ಗಾಜು ಬಳಸಿ ಮುಚ್ಚಿ", "ತಕ್ಷಣ ತಜ್ಞರಿಗೆ ತೋರಿಸಿ"),
        listOf("ಕಣ್ಣನ್ನು ಒರೆಯಬೇಡಿ", "ವಸ್ತು ತೆಗೆದುಹಾಕಬೇಡಿ", "ಲಕ್ಷಣಗಳನ್ನು ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ")
    ),
    emergency("tooth_knocked", "ಹಲ್ಲು ಉದುರುವುದು", "Tooth Knocked Out", Severity.MODERATE, R.drawable.ic_emergency_tooth_knocked,
        steps(
            "ಹಲ್ಲನ್ನು ಬೇರು ಭಾಗದಲ್ಲಿ ಅಲ್ಲ, ಮೇಲ್ಭಾಗದಲ್ಲಿ ಹಿಡಿಯಿರಿ." to "Hold tooth by crown, not root.",
            "ಕಳೆಗಂದಿದ್ದರೆ ಸೌಮ್ಯವಾಗಿ ತೊಳೆಯಿರಿ." to "Rinse gently if dirty.",
            "ಹಾಲಿನಲ್ಲಿ ಅಥವಾ ಲಾಲೆಯಲ್ಲಿ ಇಡಿ." to "Store in milk or saliva.",
            "30 ನಿಮಿಷ ಒಳಗೆ ದಂತವೈದ್ಯರನ್ನು ಸಂಪರ್ಕಿಸಿ." to "Reach dentist within 30 minutes.",
            "ಹಲ್ಲಿನ ಹಿಸುಕಿನಿಂದ ರಕ್ತಸ್ರಾವ ತಡೆಹಿಡಿಯಿರಿ." to "Control gum bleeding with gauze."
        ),
        listOf("ಹಲ್ಲನ್ನು ಸರಿಯಾಗಿ ಹಿಡಿಯಿರಿ", "ಶೀಘ್ರ ದಂತವೈದ್ಯರನ್ನು ಭೇಟಿಸಿ"),
        listOf("ಬೇರನ್ನು ಮುಟ್ಟಬೇಡಿ", "ಒಣವಾಗಿಡಬೇಡಿ", "ವಿಳಂಬಿಸಬೇಡಿ")
    ),
    emergency("pregnancy_emergency", "ಗರ್ಭಧಾರಣೆ ತುರ್ತು", "Pregnancy Emergency", Severity.URGENT, R.drawable.ic_emergency_pregnancy_emergency,
        steps(
            "ತೀವ್ರ ನೋವು ಅಥವಾ ರಕ್ತಸ್ರಾವವಿದೆಯೇ ನೋಡಿ." to "Assess severe pain or bleeding.",
            "ಗರ್ಭಿಣಿಯನ್ನು ಎಡಭಾಗಕ್ಕೆ ಮಲಗಿಸಿ." to "Lay pregnant person on left side.",
            "ಸ್ವಚ್ಛತೆಯನ್ನು ಕಾಪಾಡಿ, ಶಾಂತವಾಗಿ ಧೈರ್ಯ ನೀಡಿ." to "Maintain hygiene and reassure calmly.",
            "ಬಲವಂತವಾಗಿ ಆಹಾರ/ಪಾನೀಯ ಕೊಡಬೇಡಿ." to "Do not force food or drink.",
            "108 ಗೆ ಕರೆ ಮಾಡಿ ಅಥವಾ ತಕ್ಷಣ ಆಸ್ಪತ್ರೆಗೆ ಕರೆದೊಯ್ಯಿರಿ." to "Call 108 or transfer urgently to hospital."
        ),
        listOf("ಸ್ಥಿತಿ ಗಮನಿಸಿ", "ಧೈರ್ಯ ನೀಡಿ", "ತುರ್ತು ಸಾಗಣೆ ವ್ಯವಸ್ಥೆ ಮಾಡಿ"),
        listOf("ಮನೆಮದ್ದು ಕೊಡಬೇಡಿ", "ಅವಸರಪಡಬೇಡಿ", "ಸಹಾಯ ವಿಳಂಬಿಸಬೇಡಿ")
    ),
    emergency("insect_sting", "ಹುಳು ಕಚ್ಚು", "Insect Sting", Severity.MODERATE, R.drawable.ic_emergency_insect_sting,
        steps(
            "ಕಚ್ಚಿದ ಮುಳ್ಳು ಇದ್ದರೆ ಸೌಮ್ಯವಾಗಿ ತೆಗೆದುಹಾಕಿ." to "Remove stinger by scraping gently.",
            "ಸಾಬೂನು ಮತ್ತು ನೀರಿನಿಂದ ಭಾಗ ತೊಳೆಯಿರಿ." to "Wash area with soap and water.",
            "ಊತಕ್ಕೆ ತಣ್ಣೀ ಪ್ಯಾಕ್ ಇಡಿ." to "Apply cold pack for swelling.",
            "ಅಲರ್ಜಿ ಲಕ್ಷಣಗಳಿಗಾಗಿ ಗಮನಿಸಿ." to "Watch for allergy signs.",
            "ಉಸಿರಾಟ ತೊಂದರೆ ಇದ್ದರೆ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 for breathing difficulty."
        ),
        listOf("ಭಾಗವನ್ನು ತೊಳೆಯಿರಿ", "ತಣ್ಣೀ ಪ್ಯಾಕ್ ಬಳಸಿ", "ಲಕ್ಷಣಗಳ ಮೇಲೆ ನಿಗಾ ಇಡಿ"),
        listOf("ಒರೆಯಬೇಡಿ", "ಕೀಳಬೇಡಿ", "ಉಸಿರಾಟ ತೊಂದರೆ ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ")
    ),
    emergency("allergic_reaction", "ಅಲರ್ಜಿ ಪ್ರತಿಕ್ರಿಯೆ", "Allergic Reaction", Severity.MODERATE, R.drawable.ic_emergency_allergic_reaction,
        steps(
            "ಅಲರ್ಜಿ ಕಾರಣದಿಂದ ವ್ಯಕ್ತಿಯನ್ನು ದೂರ ಮಾಡಿ." to "Remove exposure to allergen.",
            "ಚರ್ಮದ ಚುರುಕು, ಊತ, ಉಸಿರಾಟ ತೊಂದರೆ ಪರಿಶೀಲಿಸಿ." to "Check for rash, swelling, breathing issues.",
            "ಲಭ್ಯವಿದ್ದರೆ ವೈದ್ಯರು ಸೂಚಿಸಿದ ಆಂಟಿಹಿಸ್ಟಮಿನ್ ನೀಡಿ." to "Give prescribed antihistamine if available.",
            "ಕಂಠ ಊತ/ಉಸಿರಾಟ ತೊಂದರೆಯನ್ನು ತುರ್ತು ಎಂದು ಪರಿಗಣಿಸಿ." to "Treat throat swelling as emergency.",
            "ತೀವ್ರ ಪ್ರತಿಕ್ರಿಯೆಗೆ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 for severe reaction."
        ),
        listOf("ಕಾರಣದಿಂದ ದೂರ ಇಡಿ", "ಔಷಧಿ ಸಮಯಕ್ಕೆ ನೀಡಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ"),
        listOf("ಮತ್ತೆ ಕಾರಣಕ್ಕೆ ಹತ್ತಿರ ಮಾಡಬೇಡಿ", "ಲಕ್ಷಣಗಳನ್ನು ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ", "ಅವಸರ ಬೇಡ")
    ),
    emergency("animal_bite", "ಪ್ರಾಣಿ ಕಚ್ಚು", "Animal Bite", Severity.MODERATE, R.drawable.ic_emergency_animal_bite,
        steps(
            "ಗಾಯವನ್ನು 10-15 ನಿಮಿಷ ಸಾಬೂನು ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ." to "Wash wound with soap and water for 10-15 minutes.",
            "ಒತ್ತಡ ನೀಡಿ ರಕ್ತಸ್ರಾವ ನಿಯಂತ್ರಿಸಿ." to "Control bleeding with pressure.",
            "ಸ್ವಚ್ಛ ಪಟ್ಟಿಯಿಂದ ಮುಚ್ಚಿ." to "Cover with clean dressing.",
            "ರೇಬೀಸ್/ಟೆಟನಸ್ ಮೌಲ್ಯಮಾಪನಕ್ಕಾಗಿ ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ." to "Seek rabies/tetanus evaluation at hospital.",
            "ಪ್ರಾಣಿಯ ವಿವರಗಳನ್ನು ಸುರಕ್ಷಿತವಾಗಿ નોંધಿಸಿ." to "Note animal details safely."
        ),
        listOf("ಗಾಯವನ್ನು ಚೆನ್ನಾಗಿ ತೊಳೆಯಿರಿ", "ಸ್ವಚ್ಛ ಪಟ್ಟಿಯನ್ನು ಬಳಸಿ", "ವೈದ್ಯಕೀಯ ಮೌಲ್ಯಮಾಪನ ಮಾಡಿಸಿ"),
        listOf("ಗಾಯವನ್ನು ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ", "ಮನೆಮದ್ದು ಮಾತ್ರ ಮಾಡಬೇಡಿ", "ರೇಬೀಸ್ ಲಸಿಕೆ ವಿಳಂಬಿಸಬೇಡಿ")
    ),
    emergency("asthma_attack", "ಆಸ್ತಮಾ ದಾಳಿ", "Asthma Attack", Severity.URGENT, R.drawable.ic_emergency_asthma_attack,
        steps(
            "ವ್ಯಕ್ತಿಯನ್ನು ನೇರವಾಗಿ ಕುಳ್ಳಿರಿಸಿ." to "Sit the person upright.",
            "ರಿಲೀವರ್ ಇನ್ಹೇಲರ್ ಬಳಸಲು ಸಹಾಯ ಮಾಡಿ." to "Help use reliever inhaler.",
            "ನಿಧಾನವಾಗಿ ಆಳವಾಗಿ ಉಸಿರಾಡಲು ಹೇಳಿ." to "Encourage slow deep breaths.",
            "ಸುಧಾರಣೆ ಇಲ್ಲದಿದ್ದರೆ 4-6 ಪಫ್ ಮರುಕಳಿಸಿ." to "Repeat inhaler puffs if no improvement.",
            "ತೀವ್ರ ಉಸಿರಾಟ ತೊಂದರೆ ಮುಂದುವರಿದರೆ 108 ಗೆ ಕರೆ ಮಾಡಿ." to "Call 108 if severe breathing persists."
        ),
        listOf("ನೇರವಾಗಿ ಕುಳ್ಳಿರಿಸಿ", "ಇನ್ಹೇಲರ್ ಬಳಕೆ ನೆರವಾಗಿರಿ", "ಉಸಿರಾಟದ ನಿಗಾ ಇಡಿ"),
        listOf("ಮಲಗಿಸಬೇಡಿ", "ಧೂಳು/ಧೂಮ ಹತ್ತಿರ ಇರಿಸಬೇಡಿ", "ತೀವ್ರ ಲಕ್ಷಣಗಳನ್ನು ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ")
    )
)
