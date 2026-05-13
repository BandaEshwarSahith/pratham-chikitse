package com.example.pratham_chikitse.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pratham_chikitse.data.models.Emergency
import com.example.pratham_chikitse.data.models.Severity
import com.example.pratham_chikitse.ui.theme.SeverityCritical
import com.example.pratham_chikitse.ui.theme.SeverityModerate
import com.example.pratham_chikitse.ui.theme.SeverityUrgent
import com.example.pratham_chikitse.utils.preferKannadaOrEnglish

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onEmergencyClick: (String) -> Unit) {
    val vm: HomeViewModel = viewModel()
    val state by vm.uiState.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("PrathamChikitse") },
                actions = {
                    IconButton(onClick = vm::toggleAudio) {
                        Icon(if (state.audioEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff, contentDescription = "Audio")
                    }
                    IconButton(onClick = vm::toggleLanguage) {
                        Icon(Icons.Default.Language, contentDescription = "Language")
                    }
                }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.emergencies) { emergency ->
                EmergencyTile(emergency = emergency, language = state.language) {
                    onEmergencyClick(emergency.id)
                }
            }
        }
    }
}

@Composable
private fun EmergencyTile(emergency: Emergency, language: String, onClick: () -> Unit) {
    val severityColor: Color = when (emergency.severity) {
        Severity.CRITICAL -> SeverityCritical
        Severity.URGENT -> SeverityUrgent
        Severity.MODERATE -> SeverityModerate
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .size(height = 96.dp, width = 160.dp)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(severityColor.copy(alpha = 0.22f))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val safeKannadaName = preferKannadaOrEnglish(emergency.nameKannada, emergency.nameEnglish)
            Text(if (language == "kn") safeKannadaName else emergency.nameEnglish, style = MaterialTheme.typography.titleMedium)
            Text(if (language == "kn") emergency.nameEnglish else safeKannadaName, style = MaterialTheme.typography.bodyMedium)
            Text(emergency.severity.name, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
