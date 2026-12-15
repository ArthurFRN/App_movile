package com.example.ratcher.ui.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.theme.BordeSuave
import com.example.ratcher.ui.theme.TealLight
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal

val FormaBoton = RoundedCornerShape(12.dp)

// Botón azul/teal brillante (#00A896) principal
@Composable
fun BotonPrincipal(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    conFlecha: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = FormaBoton,
        colors = ButtonDefaults.buttonColors(
            containerColor = TealPrimary,
            contentColor = Color.White
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = texto,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            if (conFlecha) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

// Botón secundario contorneado
@Composable
fun BotonSecundario(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        shape = FormaBoton,
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = TextoPrincipal
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(46.dp)
    ) {
        Text(
            text = texto,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// Botón de Acceso Biométrico con ícono de huella dactilar
@Composable
fun BotonBiometrico(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        shape = FormaBoton,
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = TealLight,
            contentColor = TealPrimary
        ),
        modifier = modifier.height(44.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícono de huella digital dibujado
            Canvas(modifier = Modifier.size(18.dp)) {
                val w = size.width
                val h = size.height
                val color = TealPrimary

                drawArc(
                    color = color,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.15f, h * 0.1f),
                    size = Size(w * 0.7f, h * 0.7f),
                    style = Stroke(width = 2f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = color,
                    startAngle = 180f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(w * 0.3f, h * 0.3f),
                    size = Size(w * 0.4f, h * 0.5f),
                    style = Stroke(width = 2f, cap = StrokeCap.Round)
                )
                drawLine(
                    color = color,
                    start = Offset(w * 0.5f, h * 0.55f),
                    end = Offset(w * 0.5f, h * 0.9f),
                    strokeWidth = 2f,
                    cap = StrokeCap.Round
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Acceso Biométrico",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = TealPrimary
            )
        }
    }
}
