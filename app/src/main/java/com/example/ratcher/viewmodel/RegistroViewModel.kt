package com.example.ratcher.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ratcher.repository.UsuarioRepository
import com.example.ratcher.util.Sesion
import com.example.ratcher.util.Validaciones
import kotlinx.coroutines.launch

class RegistroViewModel(app: Application) : AndroidViewModel(app) {

    private val repositorio = UsuarioRepository(app)

    var rol by mutableStateOf("")
        private set
    var rolError by mutableStateOf<String?>(null)
        private set

    var nombre by mutableStateOf("")
        private set
    var nombreError by mutableStateOf<String?>(null)
        private set

    var correo by mutableStateOf("")
        private set
    var correoError by mutableStateOf<String?>(null)
        private set

    var rut by mutableStateOf("")
        private set
    var rutError by mutableStateOf<String?>(null)
        private set

    var planta by mutableStateOf("")
        private set
    var plantaError by mutableStateOf<String?>(null)
        private set

    var cargo by mutableStateOf("")
        private set
    var cargoError by mutableStateOf<String?>(null)
        private set

    var clave by mutableStateOf("")
        private set
    var claveError by mutableStateOf<String?>(null)
        private set

    var confirmacion by mutableStateOf("")
        private set
    var confirmacionError by mutableStateOf<String?>(null)
        private set

    var aceptaPoliticas by mutableStateOf(false)
        private set
    var aceptaPoliticasError by mutableStateOf<String?>(null)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set
    var registrado by mutableStateOf(false)
        private set
    var guardando by mutableStateOf(false)
        private set
    var fallos by mutableIntStateOf(0)
        private set

    fun cambiarRol(valor: String) {
        rol = valor
        rolError = Validaciones.rol(valor)
    }

    fun cambiarNombre(valor: String) {
        nombre = valor
        nombreError = Validaciones.nombre(valor)
    }

    fun cambiarCorreo(valor: String) {
        correo = valor
        correoError = Validaciones.correo(valor)
    }

    fun cambiarRut(valor: String) {
        rut = valor
        rutError = Validaciones.rut(valor)
    }

    fun cambiarPlanta(valor: String) {
        planta = valor
        plantaError = Validaciones.planta(valor)
    }

    fun cambiarCargo(valor: String) {
        cargo = valor
        cargoError = Validaciones.cargo(valor)
    }

    fun cambiarClave(valor: String) {
        clave = valor
        claveError = Validaciones.claveRegistro(valor)
        if (confirmacion.isNotEmpty()) {
            confirmacionError = Validaciones.confirmacionClave(valor, confirmacion)
        }
    }

    fun cambiarConfirmacion(valor: String) {
        confirmacion = valor
        confirmacionError = Validaciones.confirmacionClave(clave, valor)
    }

    fun cambiarAceptaPoliticas(valor: Boolean) {
        aceptaPoliticas = valor
        aceptaPoliticasError = Validaciones.aceptaPoliticas(valor)
    }

    fun registrar() {
        rolError = Validaciones.rol(rol)
        nombreError = Validaciones.nombre(nombre)
        correoError = Validaciones.correo(correo)
        rutError = Validaciones.rut(rut)
        plantaError = Validaciones.planta(planta)
        claveError = Validaciones.claveRegistro(clave)
        confirmacionError = Validaciones.confirmacionClave(clave, confirmacion)
        aceptaPoliticasError = Validaciones.aceptaPoliticas(aceptaPoliticas)
        mensajeError = null

        val hayErrores = listOf(
            rolError, nombreError, correoError, rutError, plantaError,
            claveError, confirmacionError, aceptaPoliticasError
        ).any { it != null }

        if (hayErrores) {
            mensajeError = "Revisa los campos marcados en rojo"
            fallos++
            return
        }

        viewModelScope.launch {
            guardando = true
            val cargoDef = if (rol.isNotBlank()) rol else "Inspector Técnico"
            val exito = repositorio.registrar(nombre, correo, cargoDef, clave, rut, planta)
            guardando = false
            if (exito) {
                Sesion.usuario = com.example.ratcher.model.Usuario(
                    id = 1,
                    correo = correo.trim().lowercase(),
                    nombre = nombre.trim(),
                    cargo = cargoDef
                )
                registrado = true
            } else {
                mensajeError = "Ese correo o RUT ya está registrado"
                fallos++
            }
        }
    }
}
