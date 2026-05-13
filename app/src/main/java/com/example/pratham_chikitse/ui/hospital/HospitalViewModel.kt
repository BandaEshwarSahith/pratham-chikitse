package com.example.pratham_chikitse.ui.hospital

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.pratham_chikitse.data.HospitalRepository
import com.example.pratham_chikitse.data.models.Hospital
import com.example.pratham_chikitse.utils.DistanceCalculator

data class HospitalDistance(val hospital: Hospital, val distanceKm: Double)

class HospitalViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = HospitalRepository(application)
    private val allHospitals: List<Hospital> by lazy { repository.loadHospitals() }

    fun nearest(lat: Double, lng: Double): List<HospitalDistance> {
        return allHospitals.map {
            HospitalDistance(it, DistanceCalculator.haversineKm(lat, lng, it.lat, it.lng))
        }.sortedBy { it.distanceKm }.take(3)
    }

    fun alphabetical(): List<HospitalDistance> {
        return allHospitals.sortedBy { it.name }.map { HospitalDistance(it, Double.NaN) }
    }
}
