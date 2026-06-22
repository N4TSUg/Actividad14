package com.cean.actividad14.retrofit

import com.cean.actividad14.model.Device
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("devices")
    suspend fun getDevices(): List<Device>

    @POST("devices")
    suspend fun createDevice(@Body device: Device): Response<Device>
}