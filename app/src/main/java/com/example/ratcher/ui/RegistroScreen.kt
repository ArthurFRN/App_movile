package com.example.ratcher.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.model.Catalogo
import com.example.ratcher.ui.componentes.BarraSuperior
import com.example.ratcher.ui.componentes.BotonPrincipal
import com.example.ratcher.ui.componentes.CampoDropdown
import com.example.ratcher.ui.componentes.CampoTexto
import com.example.ratcher.ui.componentes.RoleSelectorCard
import com.example.ratcher.ui.componentes.StatusBarMock
import com.example.ratcher.ui.componentes.rememberSacudida
import com.example.ratcher.ui.theme.DeepNavy
import com.example.ratcher.ui.theme.FondoPantalla
import com.example.ratcher.ui.theme.RatcherTheme
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal
import com.example.ratcher.ui.theme.TextoSecundario
import com.example.ratcher.ui.theme.Verde
import com.example.ratcher.util.vibrar
import com.example.ratcher.viewmodel.RegistroViewModel

@Composable
fun RegistroScreen(
    viewModel: RegistroViewModel,
    onAtras: () -> Unit,
    onRegistroExitoso: () -> Unit
) {
    val context = LocalContext.current
    val sacudida = rememberSacudida(viewModel.fallos)

    LaunchedEffect(viewModel.fallos) {
        if (viewModel.fallos > 0) vibrar(context)
    }

    if (viewModel.registrado) {
        AutoLoginConfirmationScreen(
            nombreUsuario = viewModel.nombre.ifBlank { com.example.ratcher.util.Sesion.extraerNombreDeCorreo(viewModel.correo) },
            rolUsuario = viewModel.rol.ifBlank { "Inspector Técnico" },
            plantaAsignada = viewModel.planta.ifBlank { "Planta Concentradora • Sector B" },
            onIngresarAlDashboard = onRegistroExitoso,
            onAtras = onAtras
        )
    } else {
        RegistroScreenContent(
            rol = viewModel.rol,
            rolError = viewModel.rolError,
            onRolChange = { viewModel.cambiarRol(it) },
            nombre = viewModel.nombre,
            onNombreChange = { viewModel.cambiarNombre(it) },
            nombreError = viewModel.nombreError,
            correo = viewModel.correo,
            onCorreoChange = { viewModel.cambiarCorreo(it) },
            correoError = viewModel.correoError,
            rut = viewModel.rut,
            onRutChange = { viewModel.cambiarRut(it) },
            rutError = viewModel.rutError,
            planta = viewModel.planta,
            onPlantaChange = { viewModel.cambiarPlanta(it) },
            plantaError = viewModel.plantaError,
            clave = viewModel.clave,
            onClaveChange = { viewModel.cambiarClave(it) },
            claveError = viewModel.claveError,
            confirmacion = viewModel.confirmacion,
            onConfirmacionChange = { viewModel.cambiarConfirmacion(it) },
            confirmacionError = viewModel.confirmacionError,
            aceptaPoliticas = viewModel.aceptaPoliticas,
            onAceptaPoliticasChange = { viewModel.cambiarAceptaPoliticas(it) },
            aceptaPoliticasError = viewModel.aceptaPoliticasError,
            sacudida = sacudida,
            guardando = viewModel.guardando,
            registrado = viewModel.registrado,
            mensajeError = viewModel.mensajeError,
            onRegistrarme = { viewModel.registrar() },
            onAtras = onAtras,
            onIrALogin = onAtras
        )
    }
}

@Composable
fun RegistroScreenContent(
    rol: String,
    rolError: String? = null,
    onRolChange: (String) -> Unit,
    nombre: String,
    onNombreChange: (String) -> Unit,
    nombreError: String?,
    correo: String,
    onCorreoChange: (String) -> Unit,
    correoError: String?,
    rut: String,
    onRutChange: (String) -> Unit,
    rutError: String?,
    planta: String,
    onPlantaChange: (String) -> Unit,
    plantaError: String?,
    clave: String,
    onClaveChange: (String) -> Unit,
    claveError: String?,
    confirmacion: String,
    onConfirmacionChange: (String) -> Unit,
    confirmacionError: String?,
    aceptaPoliticas: Boolean,
    onAceptaPoliticasChange: (Boolean) -> Unit,
    aceptaPoliticasError: String?,
    sacudida: androidx.compose.ui.unit.Dp = 0.dp,
    guardando: Boolean = false,
    registrado: Boolean = false,
    mensajeError: String? = null,
    onRegistrarme: () -> Unit = {},
    onAtras: () -> Unit = {},
    onIrALogin: () -> Unit = {}
) {
    val snackbarHostState = remember { SnackbarHostState() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPantalla)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top status bar (12:18, 5G, Batería)
            StatusBarMock(textColor = TextoPrincipal, horaTexto = "12:18")

            // Top Navigation Bar
            BarraSuperior(
                titulo = "RATCHER",
                onAtras = onAtras,
                badgePaso = "Paso 1 de 2: Perfil y Datos",
                conLogo = true
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            ) {
                // Title Area
                Text(
                    text = "Crear Cuenta",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Regístrate para realizar inspecciones en terreno",
                    fontSize = 12.sp,
                    color = TextoSecundario,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Card Container for Registration Form
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(x = sacudida)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        // Interactive Role Selector
                        RoleSelectorCard(
                            rolSeleccionado = rol,
                            onRolSeleccionado = onRolChange,
                            error = rolError
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Field 1: Nombre Completo
                        CampoTexto(
                            valor = nombre,
                            onCambio = onNombreChange,
                            etiqueta = "Nombre Completo",
                            placeholder = "Ej. Juan Pérez",
                            icono = Icons.Default.Person,
                            error = nombreError
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Field 2: Correo Corporativo
                        CampoTexto(
                            valor = correo,
                            onCambio = onCorreoChange,
                            etiqueta = "Correo Corporativo",
                            placeholder = "usuario@empresa.com",
                            icono = Icons.Default.Email,
                            error = correoError,
                            teclado = KeyboardType.Email
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Field 3: RUT / ID de Empleado
                        CampoTexto(
                            valor = rut,
                            onCambio = onRutChange,
                            etiqueta = "RUT / ID de Empleado",
                            placeholder = "12.345.678-9",
                            icono = Icons.Default.AccountBox,
                            error = rutError
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Field 4: Planta / Sucursal Asignada (Dropdown)
                        CampoDropdown(
                            valor = planta,
                            opciones = Catalogo.plantas,
                            onSeleccion = onPlantaChange,
                            etiqueta = "Planta / Sucursal Asignada",
                            icono = Icons.Default.LocationOn,
                            error = plantaError
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Field 5: Contraseña (con indicador de fuerza de 3 segmentos)
                        CampoTexto(
                            valor = clave,
                            onCambio = onClaveChange,
                            etiqueta = "Contraseña",
                            placeholder = "Crea una contraseña segura",
                            icono = Icons.Default.Lock,
                            error = claveError,
                            esClave = true,
                            mostrarIndicadorFuerza = true
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Field 6: Confirmar Contraseña
                        CampoTexto(
                            valor = confirmacion,
                            onCambio = onConfirmacionChange,
                            etiqueta = "Confirmar Contraseña",
                            placeholder = "Repite tu contraseña",
                            icono = Icons.Default.Lock,
                            error = confirmacionError,
                            esClave = true
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Checkbox: Acepto políticas de uso y privacidad (Ley N.º 19.628)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onAceptaPoliticasChange(!aceptaPoliticas) }
                        ) {
                            Checkbox(
                                checked = aceptaPoliticas,
                                onCheckedChange = onAceptaPoliticasChange,
                                colors = CheckboxDefaults.colors(
                                    checkedColor = TealPrimary,
                                    checkmarkColor = Color.White
                                ),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Acepto políticas de uso y privacidad (Ley N.º 19.628)",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextoPrincipal,
                                lineHeight = 14.sp
                            )
                        }

                        if (aceptaPoliticasError != null) {
                            Text(
                                text = aceptaPoliticasError,
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(start = 32.dp, top = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Primary Button: Wide rounded teal button (#00A896)
                        if (guardando) {
                            CircularProgressIndicator(
                                color = TealPrimary,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        } else {
                            BotonPrincipal(
                                texto = "Crear Cuenta y Continuar",
                                onClick = onRegistrarme,
                                enabled = true,
                                conFlecha = true
                            )
                        }

                        AnimatedVisibility(visible = mensajeError != null) {
                            Text(
                                text = mensajeError ?: "",
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 12.sp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                textAlign = TextAlign.Center
                            )
                        }

                        AnimatedVisibility(visible = registrado) {
                            Text(
                                text = "✓ Cuenta creada con éxito. Iniciando sesión...",
                                color = Verde,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Bottom link: "¿Ya tienes cuenta? Inicia sesión aquí"
                        Text(
                            text = "¿Ya tienes cuenta? Inicia sesión aquí",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TealPrimary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(onClick = onIrALogin)
                                .padding(vertical = 4.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 840)
@Composable
fun RegistroScreenPreview() {
    RatcherTheme {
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
}
