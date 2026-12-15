package com.example.ratcher.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.theme.DarkNavyBg
import com.example.ratcher.ui.theme.DeepNavy
import com.example.ratcher.ui.theme.RatcherTheme
import com.example.ratcher.ui.theme.TealAccent
import com.example.ratcher.ui.theme.TealDark
import com.example.ratcher.ui.theme.TealPrimary

@Composable
fun PresentationShowcaseScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        DeepNavy,
                        DarkNavyBg,
                        Color(0xFF050914)
                    ),
                    center = Offset(800f, 400f),
                    radius = 1600f
                )
            )
    ) {
        // Fondo tecnológico blueprint en Teal
        TechBackgroundPatterns()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 24.dp, horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Showcase Banner superior
            HeaderBannerShowcase()

            Spacer(modifier = Modifier.height(24.dp))

            // Dispositivos side-by-side
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.Top
            ) {
                // Teléfono Izquierdo - Login Screen Seguro (Campos completamente vacíos)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(horizontal = 14.dp)
                ) {
                    SmartphoneDeviceFrame(width = 330.dp, height = 700.dp) {
                        LoginScreenContent(
                            email = "",
                            onEmailChange = {},
                            emailError = null,
                            clave = "",
                            onClaveChange = {},
                            claveError = null,
                            recordarSesion = false,
                            onRecordarSesionChange = {}
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "1. INICIO DE SESIÓN SEGURO (CAMPOS VACÍOS)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TealAccent,
                        letterSpacing = 1.2.sp
                    )
                }

                // Teléfono Derecho - Registro Screen Privado (Campos vacíos, roles neutrales)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(horizontal = 14.dp)
                ) {
                    SmartphoneDeviceFrame(width = 330.dp, height = 700.dp) {
                        RegistroScreenContent(
                            rol = "",
                            onRolChange = {},
                            nombre = "",
                            onNombreChange = {},
                            nombreError = null,
                            correo = "",
                            onCorreoChange = {},
                            correoError = null,
                            rut = "",
                            onRutChange = {},
                            rutError = null,
                            planta = "",
                            onPlantaChange = {},
                            plantaError = null,
                            clave = "",
                            onClaveChange = {},
                            claveError = null,
                            confirmacion = "",
                            onConfirmacionChange = {},
                            confirmacionError = null,
                            aceptaPoliticas = false,
                            onAceptaPoliticasChange = {},
                            aceptaPoliticasError = null
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "2. REGISTRO DE CUENTA (PRIVACIDAD TOTAL)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TealAccent,
                        letterSpacing = 1.2.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// Banner superior elegante con título y subtítulo
@Composable
private fun HeaderBannerShowcase() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = DeepNavy.copy(alpha = 0.9f)
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, TealPrimary.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 28.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "RATCHER • ACCESO Y REGISTRO SEGURO Y PRIVADO",
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.5.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Seguridad por diseño: Campos limpios sin datos prellenados (Material 3 • DSY1105)",
                color = TealAccent,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.5.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Marco fotorealista de teléfono dark bezel-less con notch/punch hole
@Composable
private fun SmartphoneDeviceFrame(
    width: androidx.compose.ui.unit.Dp,
    height: androidx.compose.ui.unit.Dp,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .size(width = width, height = height)
            .shadow(
                elevation = 24.dp,
                shape = RoundedCornerShape(36.dp),
                spotColor = TealAccent,
                ambientColor = Color.Black
            )
            .clip(RoundedCornerShape(36.dp))
            .background(Color(0xFF0F172A))
            .border(
                width = 3.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF334155),
                        TealDark,
                        Color(0xFF1E293B)
                    )
                ),
                shape = RoundedCornerShape(36.dp)
            )
            .padding(4.dp)
    ) {
        // Pantalla interior del teléfono
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(32.dp))
        ) {
            content()

            // Camera punch hole en la parte superior central
            Box(
                modifier = Modifier
                    .padding(top = 6.dp)
                    .size(width = 12.dp, height = 12.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color.Black)
                    .align(Alignment.TopCenter)
            )
        }
    }
}

// Dibujo de cuadrícula de circuito y blueprint tecnológico en el fondo
@Composable
private fun TechBackgroundPatterns() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val gridColor = TealPrimary.copy(alpha = 0.05f)
        val circuitColor = TealAccent.copy(alpha = 0.12f)

        val spacing = 40.dp.toPx()
        var x = 0f
        while (x < w) {
            drawLine(gridColor, Offset(x, 0f), Offset(x, h), strokeWidth = 1f)
            x += spacing
        }
        var y = 0f
        while (y < h) {
            drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 1f)
            y += spacing
        }

        val path1 = listOf(
            Offset(w * 0.1f, h * 0.1f),
            Offset(w * 0.2f, h * 0.1f),
            Offset(w * 0.25f, h * 0.18f),
            Offset(w * 0.25f, h * 0.35f)
        )
        for (i in 0 until path1.size - 1) {
            drawLine(circuitColor, path1[i], path1[i + 1], strokeWidth = 2f, cap = StrokeCap.Round)
        }
        drawCircle(TealAccent.copy(alpha = 0.25f), radius = 5f, center = path1.last())

        val path2 = listOf(
            Offset(w * 0.85f, h * 0.2f),
            Offset(w * 0.75f, h * 0.2f),
            Offset(w * 0.7f, h * 0.3f),
            Offset(w * 0.7f, h * 0.5f)
        )
        for (i in 0 until path2.size - 1) {
            drawLine(circuitColor, path2[i], path2[i + 1], strokeWidth = 2f, cap = StrokeCap.Round)
        }
        drawCircle(TealAccent.copy(alpha = 0.25f), radius = 5f, center = path2.last())
    }
}

@Preview(name = "Presentation Showcase", device = Devices.PIXEL_TABLET, widthDp = 1100, heightDp = 850)
@Composable
fun PresentationShowcasePreview() {
    RatcherTheme {
        PresentationShowcaseScreen()
    }
}
