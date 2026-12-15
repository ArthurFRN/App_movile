package com.example.ratcher.ui.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.theme.DarkNavyBg
import com.example.ratcher.ui.theme.TealAccent
import com.example.ratcher.ui.theme.TealPrimary

// Ícono industrial con llave/engranaje en retícula digital de escaneo
@Composable
fun EmblemRatcher(size: Dp = 44.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(DarkNavyBg, Color(0xFF162544))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Retícula de escaneo digital (esquinas brillantes en Teal)
        Canvas(modifier = Modifier.fillMaxSize().padding(3.dp)) {
            val w = size.toPx()
            val stroke = 2.5f
            val cornerLen = w * 0.22f
            val teal = TealAccent

            // Esquina superior izquierda
            drawLine(teal, Offset(0f, 0f), Offset(cornerLen, 0f), strokeWidth = stroke, cap = StrokeCap.Round)
            drawLine(teal, Offset(0f, 0f), Offset(0f, cornerLen), strokeWidth = stroke, cap = StrokeCap.Round)

            // Esquina superior derecha
            drawLine(teal, Offset(w, 0f), Offset(w - cornerLen, 0f), strokeWidth = stroke, cap = StrokeCap.Round)
            drawLine(teal, Offset(w, 0f), Offset(w, cornerLen), strokeWidth = stroke, cap = StrokeCap.Round)

            // Esquina inferior izquierda
            drawLine(teal, Offset(0f, w), Offset(cornerLen, w), strokeWidth = stroke, cap = StrokeCap.Round)
            drawLine(teal, Offset(0f, w), Offset(0f, w - cornerLen), strokeWidth = stroke, cap = StrokeCap.Round)

            // Esquina inferior derecha
            drawLine(teal, Offset(w, w), Offset(w - cornerLen, w), strokeWidth = stroke, cap = StrokeCap.Round)
            drawLine(teal, Offset(w, w), Offset(w, w - cornerLen), strokeWidth = stroke, cap = StrokeCap.Round)

            // Círculo tenue de retícula
            drawCircle(
                color = TealPrimary.copy(alpha = 0.35f),
                radius = w * 0.34f,
                style = Stroke(width = 1.2f)
            )
        }

        Icon(
            imageVector = Icons.Default.Build,
            contentDescription = "RATCHER Emblem",
            tint = TealPrimary,
            modifier = Modifier.size(size * 0.52f)
        )
    }
}

// Logo compacto
@Composable
fun LogoRatcher(modifier: Modifier = Modifier, emblemSize: Dp = 32.dp) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        EmblemRatcher(size = emblemSize)
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "RATCHER",
            color = Color.White,
            fontWeight = FontWeight.Black,
            fontSize = 18.sp,
            letterSpacing = 1.2.sp
        )
    }
}

// Header Ratcher con logo, tipografía geométrica y subtítulo "Inspección y Trazabilidad en Terreno"
@Composable
fun HeaderRatcher(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EmblemRatcher(size = 52.dp)
        Spacer(modifier = Modifier.padding(top = 8.dp))
        Text(
            text = "RATCHER",
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 26.sp,
            letterSpacing = 2.sp
        )
        Text(
            text = "Inspección y Trazabilidad en Terreno",
            color = TealAccent,
            fontWeight = FontWeight.Medium,
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}
