package com.example.ratcher.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.componentes.StatusBarMock
import com.example.ratcher.ui.theme.BordeSuave
import com.example.ratcher.ui.theme.DeepNavy
import com.example.ratcher.ui.theme.RatcherTheme
import com.example.ratcher.ui.theme.TealAccent
import com.example.ratcher.ui.theme.TealDark
import com.example.ratcher.ui.theme.TealLight
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal
import com.example.ratcher.ui.theme.TextoSecundario
import com.example.ratcher.ui.theme.TextoTenue
import com.example.ratcher.ui.theme.Verde

val FondoOnboarding = Color(0xFFF8FAFC)
val FondoTarjetaOnboarding = Color(0xFFF0F9F8)

@Composable
fun NewUserHomeScreen(
    nombreUsuario: String = com.example.ratcher.util.Sesion.nombre(),
    cargoUsuario: String = "Inspector Técnico • Nuevo",
    onNuevoLevantamiento: () -> Unit = {},
    onSalir: () -> Unit = {},
    onNavegarHistorial: () -> Unit = {},
    onNavegarPerfil: () -> Unit = {}
) {
    var pestañaSeleccionada by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            // Navigation Bar (Bottom) - 3 distinct icons: Inicio, Historial, Mi Perfil
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = pestañaSeleccionada == 0,
                    onClick = { pestañaSeleccionada = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TealPrimary,
                        selectedTextColor = TealPrimary,
                        indicatorColor = TealLight
                    )
                )
                NavigationBarItem(
                    selected = pestañaSeleccionada == 1,
                    onClick = {
                        pestañaSeleccionada = 1
                        onNavegarHistorial()
                    },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Historial") },
                    label = { Text("Historial", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TealPrimary,
                        selectedTextColor = TealPrimary,
                        indicatorColor = TealLight
                    )
                )
                NavigationBarItem(
                    selected = pestañaSeleccionada == 2,
                    onClick = {
                        pestañaSeleccionada = 2
                        onNavegarPerfil()
                    },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Mi Perfil") },
                    label = { Text("Mi Perfil", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TealPrimary,
                        selectedTextColor = TealPrimary,
                        indicatorColor = TealLight
                    )
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(FondoOnboarding)
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // System Status Bar at 12:18
                StatusBarMock(textColor = TextoPrincipal, horaTexto = "12:18")

                // 1. Top App Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Top Left: App logo icon + "Ratcher"
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(DeepNavy),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Build,
                                contentDescription = "Ratcher Logo",
                                tint = TealAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Ratcher",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy,
                            letterSpacing = 0.5.sp
                        )
                    }

                    // Top Right: Avatar badge "F" + "Inspector Técnico • Nuevo" & "Salir" link
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(TealLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = nombreUsuario.take(1).uppercase(),
                                color = TealPrimary,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(
                                text = cargoUsuario,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextoSecundario
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        TextButton(
                            onClick = onSalir,
                            modifier = Modifier.padding(start = 2.dp)
                        ) {
                            Text(
                                text = "Salir",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextoTenue
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    // 2. Personal Warm Onboarding Welcome (Hero Section)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "¡Hola, $nombreUsuario! 👋",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DeepNavy
                    )
                    Text(
                        text = "Bienvenido a Ratcher • Tu cuenta está lista",
                        fontSize = 13.sp,
                        color = TextoSecundario,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Elevated soft teal-tinted Card (#F0F9F8, rounded 20dp) titled "Guía rápida / Primeros pasos"
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = FondoTarjetaOnboarding),
                        border = BorderStroke(1.dp, TealPrimary.copy(alpha = 0.25f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = "Guía rápida / Primeros pasos",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = TealDark,
                                letterSpacing = 0.5.sp
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Friendly Clipboard / Camera illustration badge
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(Color.White),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Canvas(modifier = Modifier.size(48.dp)) {
                                        val w = size.width
                                        val h = size.height
                                        val teal = TealPrimary

                                        // Clipboard frame
                                        drawRoundRect(
                                            color = DeepNavy,
                                            topLeft = Offset(w * 0.15f, h * 0.2f),
                                            size = Size(w * 0.7f, h * 0.75f),
                                            cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
                                            style = Stroke(width = 2.2f)
                                        )
                                        // Clip top
                                        drawRoundRect(
                                            color = teal,
                                            topLeft = Offset(w * 0.35f, h * 0.1f),
                                            size = Size(w * 0.3f, h * 0.15f),
                                            cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
                                        )
                                        // Checkmarks / Camera lines inside
                                        drawLine(
                                            color = teal,
                                            start = Offset(w * 0.3f, h * 0.45f),
                                            end = Offset(w * 0.4f, h * 0.55f),
                                            strokeWidth = 2.5f,
                                            cap = StrokeCap.Round
                                        )
                                        drawLine(
                                            color = teal,
                                            start = Offset(w * 0.4f, h * 0.55f),
                                            end = Offset(w * 0.65f, h * 0.35f),
                                            strokeWidth = 2.5f,
                                            cap = StrokeCap.Round
                                        )
                                        drawLine(
                                            color = TextoSecundario,
                                            start = Offset(w * 0.3f, h * 0.7f),
                                            end = Offset(w * 0.7f, h * 0.7f),
                                            strokeWidth = 2f,
                                            cap = StrokeCap.Round
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = "Tu primer levantamiento",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DeepNavy
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "Inspecciona componentes en terreno, toma fotos de evidencia y sincroniza en segundos.",
                                        fontSize = 11.sp,
                                        lineHeight = 14.sp,
                                        color = TextoSecundario
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Crisp rounded white button with teal border
                            OutlinedButton(
                                onClick = onNuevoLevantamiento,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.5.dp, TealPrimary),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color.White,
                                    contentColor = TealPrimary
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(42.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = null,
                                        tint = TealPrimary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "+ Iniciar Primer Levantamiento",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 3. Simplified, Low-Cognitive-Load Overview Cards (2-column layout)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Left Card (rounded 16dp, white)
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier
                                .weight(1f)
                                .clickable(onClick = onNuevoLevantamiento)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Text(
                                    text = "Mis levantamientos",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextoSecundario
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "00",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = DeepNavy
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Aún no tienes inspecciones registradas",
                                    fontSize = 10.sp,
                                    lineHeight = 12.sp,
                                    color = TextoSecundario
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Comienza aquí →",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TealPrimary
                                )
                            }
                        }

                        // Right Card (rounded 16dp, white)
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Text(
                                    text = "Resumen de hoy",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextoSecundario
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "0",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = DeepNavy
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Total Levantamientos",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextoPrincipal
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Inicia tu primera orden",
                                    fontSize = 10.sp,
                                    color = TextoTenue
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // 4. "Actividad reciente" (Zero-State / Empty State Placeholder)
                    Text(
                        text = "Actividad reciente",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Ejemplo: RACK-0001",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                                // Light green pill "Listo para iniciar"
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(0xFFE8F5E9))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "Listo para iniciar",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Verde
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Planta Concentradora • 1 Componente",
                                fontSize = 11.sp,
                                color = TextoSecundario
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "¡Estás listo para comenzar tu primera inspección en terreno! Los nuevos levantamientos aparecerán en esta sección.",
                                fontSize = 11.sp,
                                lineHeight = 14.sp,
                                color = TextoTenue
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // 5. Prominent, Single Primary Call-to-Action (Bottom)
                    Button(
                        onClick = onNuevoLevantamiento,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TealPrimary,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Nuevo levantamiento",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
fun NewUserHomeScreenPreview() {
    RatcherTheme {
        NewUserHomeScreen()
    }
}
