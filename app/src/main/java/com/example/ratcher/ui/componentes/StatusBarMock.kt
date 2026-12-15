package com.example.ratcher.ui.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Barra de estado simulada (12:18, 5G, ícono de batería)
@Composable
fun StatusBarMock(
    modifier: Modifier = Modifier,
    textColor: Color = Color.White,
    horaTexto: String = "12:18"
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(28.dp)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Hora (12:18)
        Text(
            text = horaTexto,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )

        // 5G y Batería
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "5G",
                color = textColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.width(6.dp))

            // Ícono de Batería
            Canvas(modifier = Modifier.size(width = 20.dp, height = 10.dp)) {
                // Cuerpo de batería
                drawRoundRect(
                    color = textColor,
                    topLeft = Offset(0f, 0f),
                    size = Size(17.dp.toPx(), 10.dp.toPx()),
                    cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
                )
                // Fondo interior
                drawRoundRect(
                    color = Color.Black.copy(alpha = 0.3f),
                    topLeft = Offset(1.5.dp.toPx(), 1.5.dp.toPx()),
                    size = Size(14.dp.toPx(), 7.dp.toPx()),
                    cornerRadius = CornerRadius(1.dp.toPx(), 1.dp.toPx())
                )
                // Carga llena
                drawRoundRect(
                    color = textColor,
                    topLeft = Offset(2.dp.toPx(), 2.dp.toPx()),
                    size = Size(11.dp.toPx(), 6.dp.toPx()),
                    cornerRadius = CornerRadius(1.dp.toPx(), 1.dp.toPx())
                )
                // Borne positivo
                drawRoundRect(
                    color = textColor,
                    topLeft = Offset(17.5.dp.toPx(), 3.dp.toPx()),
                    size = Size(2.dp.toPx(), 4.dp.toPx()),
                    cornerRadius = CornerRadius(0.5.dp.toPx(), 0.5.dp.toPx())
                )
            }
        }
    }
}
