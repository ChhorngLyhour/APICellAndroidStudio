package com.example.soucecode.api.service

import com.example.soucecode.api.model.Place
import com.example.soucecode.model.ProfileModel
import retrofit2.http.GET

interface ApiService {

    @GET("final-2025/profile.json")
    suspend fun getProfile(): ProfileModel

    @GET("final-2025/activities.json")
    suspend fun getActivityPlaces(): List<Place>
}
