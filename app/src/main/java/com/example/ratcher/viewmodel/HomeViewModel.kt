package com.example.ratcher.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ratcher.model.Levantamiento
import com.example.ratcher.repository.LevantamientoRepository
import kotlinx.coroutines.launch

class HomeViewModel(app: Application) : AndroidViewModel(app) {

    private val repositorio = LevantamientoRepository(app)

    var lista by mutableStateOf<List<Levantamiento>>(emptyList())
        private set
    var cargando by mutableStateOf(true)
        private set

    fun cargar() {
        viewModelScope.launch {
            try {
                val remota = repositorio.listar()
                if (remota.isNotEmpty()) {
                    lista = remota
                } else {
                    lista = MuestrasLevantamiento.activas
                }
            } catch (e: Exception) {
                lista = MuestrasLevantamiento.activas
            }
            cargando = false
        }
    }

    fun eliminar(id: Long) {
        viewModelScope.launch {
            try {
                repositorio.eliminar(id)
            } catch (e: Exception) {
                // Ignore error for offline/mock
            }
            lista = lista.filter { it.id != id }
        }
    }
}

object MuestrasLevantamiento {
    val activas: List<Levantamiento>
        get() {
            val resp = com.example.ratcher.util.Sesion.nombre()
            return listOf(
                Levantamiento(
                    id = 42L,
                    rackId = "rack-casino",
                    area = "Duoc • Sala de Servidores",
                    fecha = "24/11/2026",
                    observaciones = "Inspección de rack de comunicaciones",
                    rutaImagen = "",
                    responsable = resp,
                    estado = "Validado",
                    totalComponentes = 0,
                    pendientes = 0
                ),
                Levantamiento(
                    id = 40L,
                    rackId = "rack-microondas",
                    area = "Duoc • Laboratorio Redes",
                    fecha = "14/12/2026",
                    observaciones = "Verificación de cableado y switches",
                    rutaImagen = "",
                    responsable = resp,
                    estado = "En revisión",
                    totalComponentes = 5,
                    pendientes = 3
                )
            )
        }
}
