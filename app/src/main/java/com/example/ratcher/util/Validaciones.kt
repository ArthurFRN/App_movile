package com.example.ratcher.util

import com.example.ratcher.model.Catalogo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Todas las validaciones están aquí, fuera de la interfaz.
// Cada función devuelve un texto con el error, o null si el valor está bien.
object Validaciones {

    private val patronNombre = Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñÜü ]+$")
    private val patronRack = Regex("^[A-Za-z0-9-]{3,15}$")
    private val patronFecha = Regex("^\\d{2}/\\d{2}/\\d{4}$")

    fun correo(valor: String): String? {
        if (valor.isBlank()) return "El correo es obligatorio"
        val trimmed = valor.trim()
        if (!trimmed.contains("@") || !trimmed.contains(".")) return "Ingresa un correo corporativo válido (ej: usuario@empresa.com)"
        return null
    }

    fun claveLogin(valor: String): String? {
        if (valor.isBlank()) return "La contraseña es obligatoria"
        return null
    }

    fun claveRegistro(valor: String): String? {
        if (valor.isBlank()) return "La contraseña es obligatoria"
        if (valor.length < 6) return "Debe tener al menos 6 caracteres"
        return null
    }

    fun confirmacionClave(clave: String, confirmacion: String): String? {
        if (confirmacion.isBlank()) return "Repite tu contraseña"
        if (clave != confirmacion) return "Las contraseñas no coinciden"
        return null
    }

    fun nombre(valor: String): String? {
        if (valor.isBlank()) return "Ingresa tu nombre completo"
        if (valor.trim().length < 2) return "Ingresa tu nombre completo"
        return null
    }

    fun rol(valor: String): String? {
        if (valor.isBlank()) return "Selecciona tu rol operativo"
        return null
    }

    fun cargo(valor: String): String? {
        if (valor.isBlank()) return "Selecciona un cargo"
        return null
    }

    fun rut(valor: String): String? {
        if (valor.isBlank()) return "Ingresa tu RUT o ID de empleado"
        if (valor.trim().length < 5) return "RUT o ID demasiado corto"
        return null
    }

    fun planta(valor: String): String? {
        if (valor.isBlank()) return "Selecciona una planta o sucursal"
        return null
    }

    fun aceptaPoliticas(acepta: Boolean): String? {
        if (!acepta) return "Debes aceptar las políticas de privacidad para continuar"
        return null
    }

    fun calcularFuerzaClave(clave: String): Int {
        if (clave.isBlank()) return 0
        var puntos = 0
        if (clave.length >= 6) puntos++
        if (clave.any { it.isDigit() } && clave.any { it.isLetter() }) puntos++
        if (clave.length >= 8 && clave.any { !it.isLetterOrDigit() || it.isUpperCase() }) puntos++
        return minOf(3, maxOf(1, puntos))
    }

    fun rackId(valor: String): String? {
        if (valor.isBlank()) return "El identificador del rack es obligatorio"
        if (!patronRack.matches(valor.trim())) return "Entre 3 y 15 caracteres: letras, números o guion (ej: RACK-01)"
        return null
    }

    fun area(valor: String): String? {
        if (valor.isBlank()) return "El área revisada es obligatoria"
        if (valor.trim().length < 3) return "Debe tener al menos 3 caracteres"
        return null
    }

    fun fecha(valor: String): String? {
        if (valor.isBlank()) return "La fecha es obligatoria"
        if (!patronFecha.matches(valor.trim())) return "Usa el formato dd/mm/aaaa"

        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.US)
        formato.isLenient = false
        val fecha: Date? = try {
            formato.parse(valor.trim())
        } catch (e: Exception) {
            null
        }
        if (fecha == null) return "Esa fecha no existe en el calendario"
        if (fecha.after(Date())) return "La fecha no puede ser futura"
        return null
    }

    fun observaciones(valor: String): String? {
        if (valor.length > 200) return "Máximo 200 caracteres"
        return null
    }

    fun descripcion(valor: String): String? {
        if (valor.isBlank()) return "La descripción es obligatoria"
        if (valor.trim().length < 5) return "Debe tener al menos 5 caracteres"
        if (valor.length > 100) return "Máximo 100 caracteres"
        return null
    }

    fun categoria(valor: String): String? {
        if (!Catalogo.categorias.contains(valor)) return "Selecciona una categoría del catálogo"
        return null
    }
}
