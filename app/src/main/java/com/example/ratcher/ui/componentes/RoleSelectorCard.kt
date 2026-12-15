package com.example.ratcher.ui.componentes

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.theme.BordeSuave
import com.example.ratcher.ui.theme.TealLight
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal
import com.example.ratcher.ui.theme.TextoSecundario
import com.example.ratcher.ui.theme.Verde

@Composable
fun RoleSelectorCard(
    rolSeleccionado: String,
    onRolSeleccionado: (String) -> Unit,
    error: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Selecciona tu Rol Operativo",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = TextoPrincipal,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tarjeta Izquierda (Inspector Técnico)
            val esInspector = rolSeleccionado == "Inspector Técnico" || rolSeleccionado == "Inspector técnico"
            RolCardItem(
                titulo = "🛠️ Inspector Técnico",
                descripcion = "Inspección en terreno y levantamientos",
                activo = esInspector,
                onClick = { onRolSeleccionado("Inspector Técnico") },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(10.dp))

            // Tarjeta Derecha (Supervisor / Planta)
            val esSupervisor = rolSeleccionado == "Supervisor / Planta" || rolSeleccionado == "Supervisor"
            RolCardItem(
                titulo = "📋 Supervisor / Planta",
                descripcion = "Aprobación y control de reportes",
                activo = esSupervisor,
                onClick = { onRolSeleccionado("Supervisor / Planta") },
                modifier = Modifier.weight(1f)
            )
        }

        AnimatedVisibility(visible = error != null) {
            Text(
                text = error ?: "",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp)
            )
        }
    }
}

@Composable
private fun RolCardItem(
    titulo: String,
    descripcion: String,
    activo: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (activo) TealLight else Color.White
        ),
        border = BorderStroke(
            width = if (activo) 2.dp else 1.dp,
            color = if (activo) TealPrimary else BordeSuave
        ),
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            if (activo) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Seleccionado",
                    tint = Verde,
                    modifier = Modifier
                        .size(18.dp)
                        .align(Alignment.TopEnd)
                )
            }

            Column(
                modifier = Modifier.padding(top = if (activo) 4.dp else 0.dp)
            ) {
                Text(
                    text = titulo,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (activo) TealPrimary else TextoPrincipal
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = descripcion,
                    fontSize = 10.sp,
                    lineHeight = 13.sp,
                    color = TextoSecundario
                )
            }
        }
    }
}
