package com.example.pratham_chikitse.ui.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pratham_chikitse.data.models.Severity
import com.example.pratham_chikitse.ui.theme.DontsRed
import com.example.pratham_chikitse.ui.theme.DosGreen
import com.example.pratham_chikitse.ui.theme.SeverityCritical
import com.example.pratham_chikitse.ui.theme.SeverityModerate
import com.example.pratham_chikitse.ui.theme.SeverityUrgent
import com.example.pratham_chikitse.utils.isCorruptedText
import com.example.pratham_chikitse.utils.preferKannadaOrEnglish
import com.example.pratham_chikitse.utils.TtsManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DetailScreen(emergencyId: String, onFindHospital: () -> Unit) {
    val vm: DetailViewModel = viewModel()
    val emergency = vm.emergencyById(emergencyId) ?: return
    val context = LocalContext.current
    var isAudioEnabled by remember { mutableStateOf(true) }
    val pagerState = rememberPagerState(pageCount = { emergency.steps.size })
    val scope = rememberCoroutineScope()
    val fallbackDos = listOf(
        "Follow the step instructions above.",
        "Keep the patient calm and monitored.",
        "Call emergency support (108) if needed."
    )
    val fallbackDonts = listOf(
        "Do not panic.",
        "Do not give unsafe home remedies.",
        "Do not delay medical help in severe symptoms."
    )

    LaunchedEffect(pagerState.currentPage, isAudioEnabled) {
        if (isAudioEnabled) {
            val current = emergency.steps[pagerState.currentPage]
            TtsManager.speakStepBilingual(
                stepNumber = current.stepNumber,
                english = current.instructionEnglish,
                kannada = current.instructionKannada
            )
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { isAudioEnabled = !isAudioEnabled }) {
                Icon(Icons.Default.Mic, contentDescription = "Audio")
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:108"))) },
                    modifier = Modifier.weight(1f)
                ) { Text("Call 108") }
                Button(onClick = onFindHospital, modifier = Modifier.weight(1f)) { Text("Find Hospital") }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            val stripColor = when (emergency.severity) {
                Severity.CRITICAL -> SeverityCritical
                Severity.URGENT -> SeverityUrgent
                Severity.MODERATE -> SeverityModerate
            }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    Modifier.fillMaxWidth().background(stripColor.copy(alpha = 0.2f)).padding(12.dp)
                ) {
                    Text(
                        preferKannadaOrEnglish(emergency.nameKannada, emergency.nameEnglish),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(emergency.nameEnglish, style = MaterialTheme.typography.bodyMedium)
                    Text(emergency.severity.name)
                    Text("Step ${pagerState.currentPage + 1} of ${emergency.steps.size}")
                }
            }

            HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { page ->
                StepCard(
                    step = emergency.steps[page],
                    defaultIllustrationRes = emergency.iconRes
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                repeat(emergency.steps.size) { index ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(8.dp)
                            .background(if (index == pagerState.currentPage) stripColor else stripColor.copy(alpha = 0.3f), CircleShape)
                    )
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Button(
                    enabled = pagerState.currentPage > 0,
                    onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) } }
                ) { Text("Previous") }
                Button(
                    enabled = pagerState.currentPage < emergency.steps.lastIndex,
                    onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } }
                ) { Text("Next") }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.background(DosGreen).padding(10.dp)) {
                    Text("Do's")
                    emergency.dos.forEachIndexed { index, item ->
                        val safeItem = if (isCorruptedText(item)) {
                            fallbackDos.getOrElse(index) { fallbackDos.last() }
                        } else {
                            item
                        }
                        Text(
                            text = "[OK] $safeItem",
                            modifier = Modifier.clickable {
                                TtsManager.speakStepBilingual(
                                    stepNumber = index + 1,
                                    english = "Do. ${fallbackDos.getOrElse(index) { fallbackDos.last() }}",
                                    kannada = "ಮಾಡಬೇಕಾದುದು. $safeItem"
                                )
                            }
                        )
                    }
                }
            }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.background(DontsRed).padding(10.dp)) {
                    Text("Don'ts")
                    emergency.donts.forEachIndexed { index, item ->
                        val safeItem = if (isCorruptedText(item)) {
                            fallbackDonts.getOrElse(index) { fallbackDonts.last() }
                        } else {
                            item
                        }
                        Text(
                            text = "[X] $safeItem",
                            modifier = Modifier.clickable {
                                TtsManager.speakStepBilingual(
                                    stepNumber = index + 1,
                                    english = "Don't. ${fallbackDonts.getOrElse(index) { fallbackDonts.last() }}",
                                    kannada = "ಮಾಡಬಾರದದ್ದು. $safeItem"
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
