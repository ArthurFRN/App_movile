package com.example.ratcher.ui

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.componentes.BotonBiometrico
import com.example.ratcher.ui.componentes.BotonPrincipal
import com.example.ratcher.ui.componentes.BotonSecundario
import com.example.ratcher.ui.componentes.CampoTexto
import com.example.ratcher.ui.componentes.HeaderRatcher
import com.example.ratcher.ui.componentes.StatusBarMock
import com.example.ratcher.ui.componentes.rememberSacudida
import com.example.ratcher.ui.theme.DeepNavy
import com.example.ratcher.ui.theme.RatcherTheme
import com.example.ratcher.ui.theme.TealAccent
import com.example.ratcher.ui.theme.TealDark
import com.example.ratcher.ui.theme.TealLight
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal
import com.example.ratcher.ui.theme.TextoSecundario
import com.example.ratcher.ui.theme.TextoTenue
import com.example.ratcher.util.vibrar
import com.example.ratcher.viewmodel.LoginState
import com.example.ratcher.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onIrARegistro: () -> Unit,
    onLoginExitoso: () -> Unit
) {
    val context = LocalContext.current
    val sacudida = rememberSacudida(viewModel.fallos)
    val estado = viewModel.estado

    LaunchedEffect(viewModel.fallos) {
        if (viewModel.fallos > 0) vibrar(context)
    }

    LaunchedEffect(estado) {
        if (estado is LoginState.Success) onLoginExitoso()
    }

    LoginScreenContent(
        email = viewModel.email,
        onEmailChange = { viewModel.cambiarEmail(it) },
        emailError = viewModel.emailError,
        clave = viewModel.clave,
        onClaveChange = { viewModel.cambiarClave(it) },
        claveError = viewModel.claveError,
        recordarSesion = viewModel.recordarSesion,
        onRecordarSesionChange = { viewModel.cambiarRecordarSesion(it) },
        sacudida = sacudida,
        cargando = estado is LoginState.Loading,
        errorGlobal = (estado as? LoginState.Error)?.error,
        onIniciarSesion = { viewModel.iniciarSesion() },
        onDemoLogin = { viewModel.ingresarComoDemo() },
        onBiometricClick = { viewModel.accesoBiometrico() },
        onIrARegistro = onIrARegistro,
        onOlvidasteClave = {}
    )
}

@Composable
fun LoginScreenContent(
    email: String,
    onEmailChange: (String) -> Unit,
    emailError: String?,
    clave: String,
    onClaveChange: (String) -> Unit,
    claveError: String?,
    recordarSesion: Boolean,
    onRecordarSesionChange: (Boolean) -> Unit,
    sacudida: androidx.compose.ui.unit.Dp = 0.dp,
    cargando: Boolean = false,
    errorGlobal: String? = null,
    onIniciarSesion: () -> Unit = {},
    onDemoLogin: () -> Unit = {},
    onBiometricClick: () -> Unit = {},
    onIrARegistro: () -> Unit = {},
    onOlvidasteClave: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepNavy, TealDark)
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top status bar (12:18, 5G, Batería)
            StatusBarMock(horaTexto = "12:18")

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Area: Deep navy to teal gradient + RATCHER logo & subtitle
                Spacer(modifier = Modifier.height(10.dp))
                HeaderRatcher()
                Spacer(modifier = Modifier.height(20.dp))

                // Card Container: White elevated container with rounded corners
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(x = sacudida)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        // Título y Subtítulo de bienvenida
                        Text(
                            text = "Bienvenido",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                        Text(
                            text = "Ingresa a tu cuenta para iniciar levantamiento",
                            fontSize = 12.sp,
                            color = TextoSecundario,
                            modifier = Modifier.padding(top = 2.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Badge / Chip: "Módulo de Terreno • Planta Concentradora"
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(TealLight)
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "Módulo de Terreno • Planta Concentradora",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = TealPrimary
                            )
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        // Field 1: ID de Operario / Correo
                        CampoTexto(
                            valor = email,
                            onCambio = onEmailChange,
                            etiqueta = "ID de Operario / Correo",
                            placeholder = "Ingresa tu correo o ID",
                            icono = Icons.Default.Person,
                            error = emailError,
                            teclado = KeyboardType.Email
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Field 2: Contraseña + Link "¿Olvidaste tu contraseña?"
                        CampoTexto(
                            valor = clave,
                            onCambio = onClaveChange,
                            etiqueta = "Contraseña",
                            placeholder = "Ingresa tu contraseña",
                            icono = Icons.Default.Lock,
                            error = claveError,
                            esClave = true,
                            topLinkTexto = "¿Olvidaste tu contraseña?",
                            onTopLinkClick = onOlvidasteClave
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Option Row: "Recordar sesión" switch & "Acceso Biométrico" button
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Switch(
                                    checked = recordarSesion,
                                    onCheckedChange = onRecordarSesionChange,
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.White,
                                        checkedTrackColor = TealPrimary,
                                        uncheckedBorderColor = TextoTenue
                                    ),
                                    modifier = Modifier.size(width = 44.dp, height = 24.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Recordar sesión",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextoPrincipal
                                )
                            }

                            BotonBiometrico(onClick = onBiometricClick)
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Primary Button: Bright rounded teal button (#00A896) with white text & arrow
                        if (cargando) {
                            CircularProgressIndicator(
                                color = TealPrimary,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        } else {
                            BotonPrincipal(
                                texto = "Iniciar Sesión",
                                onClick = onIniciarSesion,
                                conFlecha = true
                            )
                        }

                        // Quick Demo Button
                        Spacer(modifier = Modifier.height(10.dp))
                        BotonSecundario(
                            texto = "Ingresar como Inspector (Demo)",
                            onClick = onDemoLogin
                        )

                        // Error global animado
                        AnimatedVisibility(visible = errorGlobal != null) {
                            Text(
                                text = errorGlobal ?: "",
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 12.sp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Bottom link: "¿No tienes cuenta? Regístrate aquí"
                        Text(
                            text = "¿No tienes cuenta? Regístrate aquí",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TealPrimary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(onClick = onIrARegistro)
                                .padding(vertical = 4.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Small security footer: "Acceso Seguro • Encriptación AES-256 • DSY1105"
                        Text(
                            text = "Acceso Seguro • Encriptación AES-256 • DSY1105",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextoTenue,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun LoginScreenPreview() {
    RatcherTheme {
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
}
