package com.example.ratcher.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.model.Levantamiento
import com.example.ratcher.ui.componentes.EtiquetaEstado
import com.example.ratcher.ui.componentes.StatusBarMock
import com.example.ratcher.ui.theme.BordeSuave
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
import com.example.ratcher.util.NotificacionesManager
import com.example.ratcher.util.Sesion
import com.example.ratcher.util.TipoNotificacion
import com.example.ratcher.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    pestañaInicial: Int = 0,
    onNuevo: () -> Unit,
    onAbrir: (Long) -> Unit,
    onSalir: () -> Unit,
    onNavegarHistorial: () -> Unit = {},
    onNavegarPerfil: () -> Unit = {}
) {
    LaunchedEffect(Unit) { viewModel.cargar() }

    val nombreUsuario = Sesion.nombre()
    val correoUsuario = Sesion.correo()

    HomeScreenContent(
        pestañaInicial = pestañaInicial,
        nombreUsuario = nombreUsuario,
        correoUsuario = correoUsuario,
        listaLevantamientos = viewModel.lista,
        onNuevo = onNuevo,
        onAbrir = onAbrir,
        onEliminar = { id -> viewModel.eliminar(id) },
        onSalir = onSalir,
        onNavegarHistorial = onNavegarHistorial,
        onNavegarPerfil = onNavegarPerfil
    )
}

@Composable
fun HomeScreenContent(
    pestañaInicial: Int = 0,
    nombreUsuario: String = Sesion.nombre(),
    correoUsuario: String = Sesion.correo(),
    listaLevantamientos: List<Levantamiento> = emptyList(),
    onNuevo: () -> Unit = {},
    onAbrir: (Long) -> Unit = {},
    onEliminar: (Long) -> Unit = {},
    onSalir: () -> Unit = {},
    onNavegarHistorial: () -> Unit = {},
    onNavegarPerfil: () -> Unit = {}
) {
    var pestañaSeleccionada by remember { mutableIntStateOf(pestañaInicial) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = pestañaSeleccionada == 0,
                    onClick = { pestañaSeleccionada = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = {
                        Text(
                            text = "Inicio",
                            fontSize = 11.sp,
                            fontWeight = if (pestañaSeleccionada == 0) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TealPrimary,
                        selectedTextColor = TealPrimary,
                        indicatorColor = TealLight
                    )
                )
                NavigationBarItem(
                    selected = pestañaSeleccionada == 1,
                    onClick = { pestañaSeleccionada = 1 },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Historial") },
                    label = {
                        Text(
                            text = "Historial",
                            fontSize = 11.sp,
                            fontWeight = if (pestañaSeleccionada == 1) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TealPrimary,
                        selectedTextColor = TealPrimary,
                        indicatorColor = TealLight
                    )
                )
                NavigationBarItem(
                    selected = pestañaSeleccionada == 2,
                    onClick = { pestañaSeleccionada = 2 },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                    label = {
                        Text(
                            text = "Perfil",
                            fontSize = 11.sp,
                            fontWeight = if (pestañaSeleccionada == 2) FontWeight.Bold else FontWeight.Normal
                        )
                    },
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
                .background(FondoPantalla)
                .padding(paddingValues)
        ) {
            // BLOQUE DE CAMBIO REAL DE PANTALLA
            val nombreDinamico = Sesion.nombre()
            val correoDinamico = Sesion.correo()

            when (pestañaSeleccionada) {
                0 -> PantallaInicioCRUDContent(
                    nombreUsuario = nombreDinamico,
                    listaLevantamientos = listaLevantamientos,
                    onNuevo = onNuevo,
                    onAbrir = onAbrir,
                    onEliminar = onEliminar
                )
                1 -> PantallaHistorialArchivoContent(
                    nombreUsuario = nombreDinamico,
                    onAbrirDetalle = onAbrir
                )
                2 -> PantallaPerfilUsuarioContent(
                    nombreUsuario = nombreDinamico,
                    correoUsuario = correoDinamico,
                    onCerrarSesion = onSalir
                )
            }
        }
    }
}

// ==================================================
// PANTALLA 1: PESTAÑA "INICIO" (SOLO OPERACIONES CRUD)
// ==================================================
@Composable
private fun PantallaInicioCRUDContent(
    nombreUsuario: String,
    listaLevantamientos: List<Levantamiento>,
    onNuevo: () -> Unit,
    onAbrir: (Long) -> Unit,
    onEliminar: (Long) -> Unit
) {
    var itemAEliminar by remember { mutableStateOf<Levantamiento?>(null) }
    var mostrarNotificacionesModal by remember { mutableStateOf(false) }

    // Dialogo de confirmación de eliminación (CRUD Delete)
    if (itemAEliminar != null) {
        AlertDialog(
            onDismissRequest = { itemAEliminar = null },
            title = {
                Text(
                    text = "Confirmar eliminación",
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
            },
            text = {
                Text(
                    text = "¿Estás seguro de que deseas eliminar ${itemAEliminar?.rackId}? Esta acción no se puede deshacer.",
                    fontSize = 13.sp,
                    color = TextoSecundario
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        itemAEliminar?.let { onEliminar(it.id) }
                        itemAEliminar = null
                    }
                ) {
                    Text("Eliminar", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { itemAEliminar = null }) {
                    Text("Cancelar", color = TextoSecundario)
                }
            }
        )
    }

    // Modal del Centro de Notificaciones
    if (mostrarNotificacionesModal) {
        ModalCentroNotificaciones(
            onDismiss = { mostrarNotificacionesModal = false }
        )
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // System Status Bar (12:18, 5G)
        StatusBarMock(textColor = TextoPrincipal, horaTexto = "12:18")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            // 1. Cabecera con Saludo dinámico (con iniciales calculadas de la sesión)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(TealPrimary, TealDark)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = Sesion.iniciales(),
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "¡Hola, $nombreUsuario!",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy
                        )
                        Text(
                            text = "Centro de Operaciones • Terreno",
                            fontSize = 11.sp,
                            color = TextoSecundario
                        )
                    }
                }

                // Campana de notificaciones interactiva con punto rojo
                val hayNoLeidas = NotificacionesManager.hayNoLeidas()
                Box(contentAlignment = Alignment.TopEnd) {
                    IconButton(onClick = {
                        NotificacionesManager.marcarTodasComoLeidas()
                        mostrarNotificacionesModal = true
                    }) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notificaciones",
                            tint = DeepNavy,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    if (hayNoLeidas) {
                        Box(
                            modifier = Modifier
                                .padding(top = 8.dp, end = 8.dp)
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(Color.Red)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Banner brillante de estado de sesión
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = TealLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(TealAccent)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "● Sesión iniciada • Listo para inspección en terreno",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = TealDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 2. Botón Principal (CREAR): "+ Crear Nuevo Levantamiento"
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = TealPrimary),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onNuevo)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "+ Crear Nuevo Levantamiento",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Iniciar inspección técnica en terreno",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 3. Section: Gestión de Levantamientos Activos (CRUD)
            Text(
                text = "Gestión de Levantamientos Activos (CRUD)",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = DeepNavy,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            val muestras = if (listaLevantamientos.isNotEmpty()) listaLevantamientos else com.example.ratcher.viewmodel.MuestrasLevantamiento.activas

            for (item in muestras) {
                CardLevantamientoActivoCRUD(
                    item = item,
                    onModificar = { onAbrir(item.id) },
                    onSolicitarEliminar = { itemAEliminar = item }
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// Modal del Centro de Notificaciones con estilo Material 3
@Composable
private fun ModalCentroNotificaciones(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = TealPrimary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Centro de Notificaciones",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy
                    )
                    Text(
                        text = "Alertas y eventos registrados en terreno",
                        fontSize = 10.sp,
                        color = TextoSecundario
                    )
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val lista = NotificacionesManager.lista
                if (lista.isEmpty()) {
                    Text(
                        text = "No tienes notificaciones registradas.",
                        fontSize = 12.sp,
                        color = TextoSecundario,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                } else {
                    for (notif in lista) {
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = when (notif.tipo) {
                                    TipoNotificacion.EXITO, TipoNotificacion.VALIDADO -> Color(0xFFE8F5E9)
                                    TipoNotificacion.ADVERTENCIA -> Color(0xFFFFF3E0)
                                    else -> TealLight
                                }
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = notif.titulo,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DeepNavy
                                    )
                                    Text(
                                        text = notif.hora,
                                        fontSize = 9.sp,
                                        color = TextoTenue
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = notif.mensaje,
                                    fontSize = 11.sp,
                                    color = TextoPrincipal
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cerrar", color = TealPrimary, fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
private fun CardLevantamientoActivoCRUD(
    item: Levantamiento,
    onModificar: () -> Unit,
    onSolicitarEliminar: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // Header Row: Code + Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.rackId,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                EtiquetaEstado(item.estado)
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.area,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextoSecundario
            )

            Spacer(modifier = Modifier.height(4.dp))
            val compRevisados = item.totalComponentes - item.pendientes
            Text(
                text = "⚙️ $compRevisados/${item.totalComponentes} componentes revisados  |  📅 ${item.fecha}",
                fontSize = 10.sp,
                color = TextoSecundario
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Action Row: Explicit CRUD Controls (Modificar & Eliminar)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Button 1: "✏️ Modificar / Continuar" (Borde turquesa)
                OutlinedButton(
                    onClick = onModificar,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, TealPrimary),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = TealLight,
                        contentColor = TealPrimary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(38.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = null,
                            tint = TealPrimary,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Modificar / Continuar",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Button 2: "🗑️ Eliminar" (Borde rojo suave)
                OutlinedButton(
                    onClick = onSolicitarEliminar,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(0xFFEF9A9A)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color(0xFFFFEBEE),
                        contentColor = Color(0xFFC62828)
                    ),
                    modifier = Modifier.height(38.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Eliminar",
                            tint = Color(0xFFC62828),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Eliminar",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// ==================================================
// PANTALLA 2: PESTAÑA "HISTORIAL" (ARCHIVO Y CONSULTA)
// ==================================================
@Composable
private fun PantallaHistorialArchivoContent(
    nombreUsuario: String,
    onAbrirDetalle: (Long) -> Unit
) {
    HistorialContent(
        nombreUsuario = nombreUsuario,
        onAbrirDetalle = onAbrirDetalle
    )
}

// ==================================================
// PANTALLA 3: PESTAÑA "PERFIL" (DATOS DEL USUARIO Y SESIÓN)
// ==================================================
@Composable
private fun PantallaPerfilUsuarioContent(
    nombreUsuario: String,
    correoUsuario: String,
    onCerrarSesion: () -> Unit
) {
    PerfilContent(
        onCerrarSesion = onCerrarSesion
    )
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun HomeScreenPreview() {
    RatcherTheme {
        HomeScreenContent()
    }
}
