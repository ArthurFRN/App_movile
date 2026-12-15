package com.example.ratcher.util

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.ratcher.model.Usuario
import java.util.Locale

// Estado reactivo global compartido de la sesión del usuario activo
object Sesion {
    var usuario by mutableStateOf<Usuario?>(null)

    fun nombre(): String {
        val n = usuario?.nombre?.trim()
        if (!n.isNullOrBlank()) return n
        val c = usuario?.correo?.trim()
        if (!c.isNullOrBlank()) return extraerNombreDeCorreo(c)
        return "Usuario"
    }

    fun correo(): String {
        return usuario?.correo?.ifBlank { null } ?: "usuario@ratcher.cl"
    }

    fun cargo(): String {
        return usuario?.cargo?.ifBlank { null } ?: "Inspector Técnico"
    }

    fun iniciales(): String {
        val nom = nombre().trim()
        if (nom.isBlank()) return "U"
        val partes = nom.split("\\s+".toRegex()).filter { it.isNotBlank() }
        return when {
            partes.isEmpty() -> "U"
            partes.size == 1 -> partes[0].take(2).uppercase()
            else -> (partes[0].take(1) + partes[1].take(1)).uppercase()
        }
    }

    fun extraerNombreDeCorreo(correoStr: String): String {
        if (correoStr.isBlank()) return "Usuario"
        val parteLocal = correoStr.split("@").firstOrNull()?.trim() ?: ""
        if (parteLocal.isBlank()) return "Usuario"
        val palabras = parteLocal.split(".", "_", "-").filter { it.isNotBlank() }
        if (palabras.isEmpty()) return "Usuario"
        return palabras.joinToString(" ") { palabra ->
            palabra.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
        }
    }

    fun cerrar() {
        usuario = null
    }
}
