package com.example.pratham_chikitse.data

import android.content.Context
import com.example.pratham_chikitse.data.models.Hospital
import org.json.JSONArray

class HospitalRepository(private val context: Context) {
    fun loadHospitals(): List<Hospital> {
        val json = context.assets.open("hospitals.json").bufferedReader().use { it.readText() }
        val array = JSONArray(json)
        return buildList {
            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)
                add(
                    Hospital(
                        name = item.getString("name"),
                        nameKannada = item.getString("nameKannada"),
                        lat = item.getDouble("lat"),
                        lng = item.getDouble("lng"),
                        phone = item.getString("phone"),
                        district = item.getString("district")
                    )
                )
            }
        }
    }
}
