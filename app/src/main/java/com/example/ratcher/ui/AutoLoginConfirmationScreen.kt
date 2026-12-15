package com.example.ratcher.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.componentes.BarraSuperior
import com.example.ratcher.ui.componentes.BotonPrincipal
import com.example.ratcher.ui.componentes.StatusBarMock
import com.example.ratcher.ui.theme.DeepNavy
import com.example.ratcher.ui.theme.FondoPantalla
import com.example.ratcher.ui.theme.RatcherTheme
import com.example.ratcher.ui.theme.TealAccent
import com.example.ratcher.ui.theme.TealDark
import com.example.ratcher.ui.theme.TealLight
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal
import com.example.ratcher.ui.theme.TextoSecundario
import com.example.ratcher.ui.theme.TextoTenue
import com.example.ratcher.ui.theme.Verde
import kotlinx.coroutines.delay

@Composable
fun AutoLoginConfirmationScreen(
    nombreUsuario: String = com.example.ratcher.util.Sesion.nombre(),
    rolUsuario: String = com.example.ratcher.util.Sesion.cargo(),
    plantaAsignada: String = "Planta Concentradora • Sector B",
    onIngresarAlDashboard: () -> Unit = {},
    onAtras: () -> Unit = {}
) {
    var segundosRestantes by remember { mutableIntStateOf(2) }

    LaunchedEffect(Unit) {
        while (segundosRestantes > 0) {
            delay(1000)
            segundosRestantes--
        }
        onIngresarAlDashboard()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPantalla)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Status Bar superior (12:18, 5G)
            StatusBarMock(textColor = TextoPrincipal, horaTexto = "12:18")

            // Navigation Bar con badge Paso 2 de 2: Confirmación
            BarraSuperior(
                titulo = "RATCHER",
                onAtras = onAtras,
                badgePaso = "Paso 2 de 2: Confirmación",
                conLogo = true
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                // Tarjeta Modal de Éxito Superior
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Badge circular brillante Teal con checkmark e ícono mecánico
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(TealAccent, TealPrimary, TealDark)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(62.dp)
                                    .clip(CircleShape)
                                    .background(DeepNavy),
                                contentAlignment = Alignment.Center
                            ) {
                                androidx.compose.material3.Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Éxito",
                                    tint = TealAccent,
                                    modifier = Modifier.size(38.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "¡Cuenta Creada con Éxito!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "$nombreUsuario • $rolUsuario",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TealPrimary,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Tarjeta de estado dinámico con barra de progreso pulsante
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = TealLight),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Iniciando sesión automáticamente...",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TealDark
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Configurando espacio de trabajo para $plantaAsignada...",
                            fontSize = 11.sp,
                            color = TextoSecundario
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearProgressIndicator(
                            color = TealPrimary,
                            trackColor = Color.White.copy(alpha = 0.7f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Lista de Verificación de Confirmación
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ItemVerificacion("Perfil registrado correctamente")
                        ItemVerificacion("Rol de $rolUsuario asignado")
                        ItemVerificacion("Acceso directo autorizado")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Botón principal Teal (#00A896) "Ingresar al Dashboard Ahora"
                BotonPrincipal(
                    texto = "Ingresar al Dashboard Ahora",
                    onClick = onIngresarAlDashboard,
                    conFlecha = true
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Leyenda del temporizador
                Text(
                    text = "Entrando automáticamente en $segundosRestantes segundos...",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextoTenue,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ItemVerificacion(texto: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(CircleShape)
                .background(TealLight),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.material3.Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = Verde,
                modifier = Modifier.size(14.dp)
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = texto,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextoPrincipal
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun AutoLoginConfirmationScreenPreview() {
    RatcherTheme {
        AutoLoginConfirmationScreen()
    }
}
