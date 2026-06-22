package com.cean.actividad14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cean.actividad14.model.Device
import com.cean.actividad14.retrofit.RetrofitClient
import kotlinx.coroutines.launch

class DeviceViewModel : ViewModel() {
    // Estados de la UI
    var devices by mutableStateOf<List<Device>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var isSaving by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        getDevices() // Cargar datos al iniciar
    }

    fun getDevices() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                devices = RetrofitClient.apiService.getDevices()
            } catch (e: Exception) {
                errorMessage = "Error al conectar con el servidor. Intente nuevamente."
            } finally {
                isLoading = false
            }
        }
    }

    fun addDevice(name: String, brand: String, price: Double) {
        viewModelScope.launch {
            isSaving = true
            errorMessage = null
            try {
                val newDevice = Device(name = name, brand = brand, price = price)
                val response = RetrofitClient.apiService.createDevice(newDevice)

                if (response.isSuccessful && response.code() == 201) {
                    getDevices() // Refrescar la lista automáticamente si fue exitoso
                } else {
                    errorMessage = "Error al guardar: Código HTTP ${response.code()}"
                }
            } catch (e: Exception) {
                errorMessage = "Error al conectar con el servidor. Intente nuevamente."
            } finally {
                isSaving = false
            }
        }
    }

    fun clearError() {
        errorMessage = null
    }
}