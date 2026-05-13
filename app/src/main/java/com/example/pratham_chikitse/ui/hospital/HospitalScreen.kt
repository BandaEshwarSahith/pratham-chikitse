package com.example.pratham_chikitse.ui.hospital

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.location.LocationServices
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("MissingPermission")
@Composable
fun HospitalScreen() {
    val vm: HospitalViewModel = viewModel()
    val context = LocalContext.current
    val client = remember { LocationServices.getFusedLocationProviderClient(context) }
    val hospitals = remember { mutableStateListOf<HospitalDistance>() }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            client.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    hospitals.clear()
                    hospitals.addAll(vm.nearest(location.latitude, location.longitude))
                } else {
                    hospitals.clear()
                    hospitals.addAll(vm.alphabetical())
                }
            }
        } else {
            hospitals.clear()
            hospitals.addAll(vm.alphabetical())
        }
    }

    LaunchedEffect(Unit) {
        launcher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Nearest Hospitals") }) }) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(hospitals) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(item.hospital.nameKannada, style = MaterialTheme.typography.titleMedium)
                        Text(item.hospital.name)
                        val distanceText = if (item.distanceKm.isNaN()) "Distance unavailable" else "${((item.distanceKm * 10.0).roundToInt() / 10.0)} km away"
                        Text(distanceText)
                        Button(onClick = {
                            context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${item.hospital.phone}")))
                        }) { Text("Call ${item.hospital.phone}") }
                        Button(onClick = {
                            val uri = Uri.parse("geo:${item.hospital.lat},${item.hospital.lng}?q=${item.hospital.lat},${item.hospital.lng}(${item.hospital.name})")
                            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                        }) { Text("Directions") }
                    }
                }
            }
        }
    }
}
