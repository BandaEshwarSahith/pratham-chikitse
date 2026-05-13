package com.example.pratham_chikitse.ui.detail

import androidx.lifecycle.ViewModel
import com.example.pratham_chikitse.data.allEmergencies
import com.example.pratham_chikitse.data.models.Emergency

class DetailViewModel : ViewModel() {
    fun emergencyById(id: String): Emergency? = allEmergencies.find { it.id == id }
}
