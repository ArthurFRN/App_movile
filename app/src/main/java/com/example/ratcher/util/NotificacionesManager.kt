package com.example.ratcher.util

import androidx.compose.runtime.mutableStateListOf

data class NotificacionItem(
    val id: Long = System.currentTimeMillis(),
    val titulo: String,
    val mensaje: String,
    val hora: String = "Hace un momento",
    var leida: Boolean = false,
    val tipo: TipoNotificacion = TipoNotificacion.INFO
)

enum class TipoNotificacion {
    EXITO,
    ADVERTENCIA,
    VALIDADO,
    INFO
}

object NotificacionesManager {
    val lista = mutableStateListOf(
        NotificacionItem(
            id = 1L,
            titulo = "🛡️ Rack validado",
            mensaje = "rack-casino ha sido aprobado sin observaciones.",
            hora = "10:30 AM",
            leida = false,
            tipo = TipoNotificacion.VALIDADO
        ),
        NotificacionItem(
            id = 2L,
            titulo = "🕒 En revisión",
            mensaje = "rack-microondas pendiente de validación técnica.",
            hora = "Ayer",
            leida = false,
            tipo = TipoNotificacion.ADVERTENCIA
        ),
        NotificacionItem(
            id = 3L,
            titulo = "✅ Sistema listo",
            mensaje = "Módulo de terreno sincronizado con el servidor.",
            hora = "Ayer",
            leida = true,
            tipo = TipoNotificacion.INFO
        )
    )

    fun hayNoLeidas(): Boolean {
        return lista.any { !it.leida }
    }

    fun marcarTodasComoLeidas() {
        for (i in 0 until lista.size) {
            val item = lista[i]
            if (!item.leida) {
                lista[i] = item.copy(leida = true)
            }
        }
    }

    fun agregar(titulo: String, mensaje: String, tipo: TipoNotificacion = TipoNotificacion.INFO) {
        lista.add(
            0,
            NotificacionItem(
                titulo = titulo,
                mensaje = mensaje,
                hora = Fechas.ahora(),
                leida = false,
                tipo = tipo
            )
        )
    }

    fun agregarCreacionExitosa(rackId: String) {
        agregar(
            titulo = "✅ Levantamiento creado",
            mensaje = "$rackId registrado correctamente",
            tipo = TipoNotificacion.EXITO
        )
    }

    fun agregarErrorCreacion(motivo: String = "No se pudo completar el registro") {
        agregar(
            titulo = "⚠️ Error en levantamiento",
            mensaje = motivo,
            tipo = TipoNotificacion.ADVERTENCIA
        )
    }

    fun agregarValidacion(rackId: String) {
        agregar(
            titulo = "🛡️ Rack validado",
            mensaje = "$rackId ha sido aprobado sin observaciones",
            tipo = TipoNotificacion.VALIDADO
        )
    }
}
