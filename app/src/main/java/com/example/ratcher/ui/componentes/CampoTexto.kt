package com.example.ratcher.ui.componentes

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.theme.BordeSuave
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal
import com.example.ratcher.ui.theme.TextoSecundario
import com.example.ratcher.ui.theme.Verde
import com.example.ratcher.ui.theme.VerdeFuerte
import com.example.ratcher.util.Validaciones

@Composable
fun EyeToggleIcon(
    visible: Boolean,
    tint: Color = TextoSecundario,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(20.dp)) {
        val w = size.width
        val h = size.height

        // Forma del ojo (arco superior e inferior)
        drawArc(
            color = tint,
            startAngle = 190f,
            sweepAngle = 160f,
            useCenter = false,
            topLeft = Offset(0f, h * 0.15f),
            size = Size(w, h * 0.7f),
            style = Stroke(width = 2f, cap = StrokeCap.Round)
        )
        drawArc(
            color = tint,
            startAngle = 10f,
            sweepAngle = 160f,
            useCenter = false,
            topLeft = Offset(0f, h * 0.15f),
            size = Size(w, h * 0.7f),
            style = Stroke(width = 2f, cap = StrokeCap.Round)
        )

        // Pupila central
        drawCircle(
            color = tint,
            radius = w * 0.18f,
            center = Offset(w / 2f, h / 2f)
        )

        // Línea diagonal si está tachado (oculto)
        if (!visible) {
            drawLine(
                color = tint,
                start = Offset(w * 0.15f, h * 0.85f),
                end = Offset(w * 0.85f, h * 0.15f),
                strokeWidth = 2.2f,
                cap = StrokeCap.Round
            )
        }
    }
}

// Campo de texto reutilizable avanzado
@Composable
fun CampoTexto(
    valor: String,
    onCambio: (String) -> Unit,
    etiqueta: String,
    icono: ImageVector,
    error: String?,
    modifier: Modifier = Modifier,
    esClave: Boolean = false,
    teclado: KeyboardType = KeyboardType.Text,
    lineas: Int = 1,
    placeholder: String = "",
    topLinkTexto: String? = null,
    onTopLinkClick: (() -> Unit)? = null,
    mostrarIndicadorFuerza: Boolean = false
) {
    var claveVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = etiqueta,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            if (topLinkTexto != null && onTopLinkClick != null) {
                Text(
                    text = topLinkTexto,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TealPrimary,
                    modifier = Modifier
                        .padding(bottom = 4.dp)
                        .clickable(onClick = onTopLinkClick)
                )
            }
        }

        OutlinedTextField(
            value = valor,
            onValueChange = onCambio,
            placeholder = { Text(placeholder, fontSize = 13.sp, color = TextoSecundario) },
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = TealPrimary,
                unfocusedBorderColor = BordeSuave
            ),
            leadingIcon = {
                Icon(
                    icono,
                    contentDescription = null,
                    tint = TealPrimary,
                    modifier = Modifier.size(20.dp)
                )
            },
            trailingIcon = {
                if (esClave) {
                    IconButton(onClick = { claveVisible = !claveVisible }) {
                        EyeToggleIcon(visible = claveVisible)
                    }
                } else if (error != null) {
                    Icon(
                        Icons.Default.Warning,
                        contentDescription = "Error",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(20.dp)
                    )
                } else if (valor.isNotBlank()) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = "Correcto",
                        tint = Verde,
                        modifier = Modifier.size(18.dp)
                    )
                }
            },
            isError = error != null,
            visualTransformation = if (esClave && !claveVisible) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = if (esClave) KeyboardType.Password else teclado),
            singleLine = lineas == 1,
            minLines = lineas,
            modifier = Modifier.fillMaxWidth()
        )

        // Indicador visual de fuerza de contraseña de 3 segmentos
        if (esClave && mostrarIndicadorFuerza) {
            val fuerza = if (valor.isBlank()) 0 else Validaciones.calcularFuerzaClave(valor)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    for (i in 1..3) {
                        val colorSegmento = when {
                            i <= fuerza && fuerza == 3 -> VerdeFuerte
                            i <= fuerza && fuerza == 2 -> Verde
                            i <= fuerza && fuerza == 1 -> Color(0xFFFFA000)
                            else -> BordeSuave
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(colorSegmento)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                if (fuerza > 0) {
                    Text(
                        text = when (fuerza) {
                            3 -> "Fuerte / Segura"
                            2 -> "Media"
                            else -> "Débil"
                        },
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (fuerza >= 2) Verde else Color(0xFFFFA000)
                    )
                }
            }
        }

        // Mensaje de error animado
        AnimatedVisibility(visible = error != null) {
            Text(
                text = error ?: "",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 12.dp, top = 4.dp)
            )
        }
    }
}

// Dropdown selector para campos como "Planta / Sucursal Asignada"
@Composable
fun CampoDropdown(
    valor: String,
    opciones: List<String>,
    onSeleccion: (String) -> Unit,
    etiqueta: String,
    icono: ImageVector,
    error: String? = null,
    modifier: Modifier = Modifier
) {
    var expandido by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = TextoPrincipal,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = valor,
                onValueChange = {},
                placeholder = { Text("Selecciona una planta o sucursal", fontSize = 13.sp, color = TextoSecundario) },
                readOnly = true,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = TealPrimary,
                    unfocusedBorderColor = BordeSuave
                ),
                leadingIcon = {
                    Icon(
                        icono,
                        contentDescription = null,
                        tint = TealPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                },
                trailingIcon = {
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = "Desplegar",
                        tint = TextoSecundario,
                        modifier = Modifier.size(24.dp)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expandido = true }
            )

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable { expandido = true }
            )

            DropdownMenu(
                expanded = expandido,
                onDismissRequest = { expandido = false }
            ) {
                for (opcion in opciones) {
                    DropdownMenuItem(
                        text = { Text(opcion, fontSize = 13.sp) },
                        onClick = {
                            onSeleccion(opcion)
                            expandido = false
                        }
                    )
                }
            }
        }

        AnimatedVisibility(visible = error != null) {
            Text(
                text = error ?: "",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 12.dp, top = 4.dp)
            )
        }
    }
}
