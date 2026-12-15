package com.example.ratcher.ui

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratcher.ui.theme.BordeSuave
import com.example.ratcher.ui.theme.DeepNavy
import com.example.ratcher.ui.theme.FondoPantalla
import com.example.ratcher.ui.theme.RatcherTheme
import com.example.ratcher.ui.theme.TealLight
import com.example.ratcher.ui.theme.TealPrimary
import com.example.ratcher.ui.theme.TextoPrincipal
import com.example.ratcher.ui.theme.TextoSecundario
import com.example.ratcher.ui.theme.TextoTenue
import com.example.ratcher.ui.theme.Verde
import com.example.ratcher.util.Sesion

data class ItemHistorialReporte(
    val id: Long,
    val codigo: String,
    val estado: String,
    val colorEstadoFondo: Color,
    val colorEstadoTexto: Color,
    val ubicacion: String,
    val inspectorInfo: String,
    val resumen: String
)

@Composable
fun HistorialScreen(
    onNavegarInicio: () -> Unit,
    onNavegarNuevo: () -> Unit,
    onNavegarPerfil: () -> Unit,
    onAbrirDetalle: (Long) -> Unit
) {
    var pestañaSeleccionada by remember { mutableStateOf(1) } // Historial is tab 1

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = pestañaSeleccionada == 0,
                    onClick = {
                        pestañaSeleccionada = 0
                        onNavegarInicio()
                    },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio", fontSize = 11.sp) },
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
                    label = { Text("Historial", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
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
                    icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                    label = { Text("Perfil", fontSize = 11.sp) },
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
            HistorialContent(
                onAbrirDetalle = onAbrirDetalle
            )
        }
    }
}

@Composable
fun HistorialContent(
    nombreUsuario: String = Sesion.nombre(),
    onAbrirDetalle: (Long) -> Unit = {}
) {
    var busquedaQuery by remember { mutableStateOf("") }
    var filtroSeleccionado by remember { mutableStateOf("Todos") }
    var reporteModal by remember { mutableStateOf<ItemHistorialReporte?>(null) }

    // Modal de Detalle de Reporte de solo lectura
    if (reporteModal != null) {
        val rep = reporteModal!!
        AlertDialog(
            onDismissRequest = { reporteModal = null },
            title = {
                Text(
                    text = "Detalle del Reporte • ${rep.codigo}",
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy,
                    fontSize = 16.sp
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Ubicación: ${rep.ubicacion}", fontSize = 12.sp, color = TextoPrincipal, fontWeight = FontWeight.SemiBold)
                    Text(text = "Detalles: ${rep.inspectorInfo}", fontSize = 11.sp, color = TextoSecundario)
                    Text(text = "Estado: ${rep.estado}", fontSize = 11.sp, color = rep.colorEstadoTexto, fontWeight = FontWeight.Bold)
                    Text(text = "Resumen de inspección: ${rep.resumen}", fontSize = 12.sp, color = TextoSecundario)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val id = rep.id
                        reporteModal = null
                        onAbrirDetalle(id)
                    }
                ) {
                    Text("Ver completo", color = TealPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { reporteModal = null }) {
                    Text("Cerrar", color = TextoSecundario)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        // Top Header: "Historial de Levantamientos"
        Text(
            text = "Historial de Levantamientos",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = DeepNavy
        )
        Text(
            text = "Consulta y trazabilidad de inspecciones realizadas",
            fontSize = 12.sp,
            color = TextoSecundario,
            modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
        )

        // Search Controls
        OutlinedTextField(
            value = busquedaQuery,
            onValueChange = { busquedaQuery = it },
            placeholder = { Text("Buscar por equipo, sala o fecha...", fontSize = 13.sp, color = TextoSecundario) },
            leadingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = "Buscar",
                    tint = TealPrimary,
                    modifier = Modifier.size(20.dp)
                )
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = TealPrimary,
                unfocusedBorderColor = BordeSuave
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Filter chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val filtros = listOf("Todos", "Validados", "En revisión", "Críticos")
            for (filtro in filtros) {
                val seleccionado = filtro == filtroSeleccionado
                FilterChip(
                    selected = seleccionado,
                    onClick = { filtroSeleccionado = filtro },
                    label = { Text(filtro, fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = TealPrimary,
                        selectedLabelColor = Color.White,
                        containerColor = Color.White,
                        labelColor = TextoPrincipal
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = seleccionado,
                        borderColor = BordeSuave,
                        selectedBorderColor = TealPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        val inspectorActual = nombreUsuario.ifBlank { Sesion.nombre() }
        val historialItems = listOf(
            ItemHistorialReporte(
                id = 42L,
                codigo = "rack-casino",
                estado = "Validado",
                colorEstadoFondo = Color(0xFFE8F5E9),
                colorEstadoTexto = Verde,
                ubicacion = "Sede Duoc • Sala Principal",
                inspectorInfo = "Inspector: $inspectorActual • 24/11/2026",
                resumen = "Inspección eléctrica y cableado estructurado sin observaciones."
            ),
            ItemHistorialReporte(
                id = 40L,
                codigo = "rack-microondas",
                estado = "Validado",
                colorEstadoFondo = Color(0xFFE8F5E9),
                colorEstadoTexto = Verde,
                ubicacion = "Sede Duoc • Torre Telecomunicaciones",
                inspectorInfo = "Inspector: $inspectorActual • 24/11/2026",
                resumen = "Verificación de enlaces y temperatura operativa normal."
            ),
            ItemHistorialReporte(
                id = 39L,
                codigo = "RACK-0002",
                estado = "En revisión",
                colorEstadoFondo = Color(0xFFFFF3E0),
                colorEstadoTexto = Color(0xFFE65100),
                ubicacion = "Sala de Servidores • Piso 2",
                inspectorInfo = "Inspector: $inspectorActual • 12/12/2026",
                resumen = "Pendiente validación de fuente redundante."
            )
        )

        val filtrados = historialItems.filter { item ->
            val coincideQuery = busquedaQuery.isBlank() ||
                item.codigo.contains(busquedaQuery, ignoreCase = true) ||
                item.ubicacion.contains(busquedaQuery, ignoreCase = true)
            val coincideFiltro = when (filtroSeleccionado) {
                "Validados" -> item.estado == "Validado"
                "En revisión" -> item.estado == "En revisión"
                "Críticos" -> item.estado == "Crítico"
                else -> true
            }
            coincideQuery && coincideFiltro
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            for (item in filtrados) {
                CardInspeccionHistorialReadOnly(
                    item = item,
                    onClick = { reporteModal = item }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun CardInspeccionHistorialReadOnly(
    item: ItemHistorialReporte,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // Top row: Code + Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.codigo,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(item.colorEstadoFondo)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = item.estado,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = item.colorEstadoTexto
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.ubicacion,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextoSecundario
            )

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.inspectorInfo,
                fontSize = 10.sp,
                color = TextoTenue
            )

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = item.resumen,
                fontSize = 11.sp,
                color = TextoSecundario
            )

            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ver reporte →",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = TealPrimary
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun HistorialScreenPreview() {
    RatcherTheme {
        HistorialScreen(
            onNavegarInicio = {},
            onNavegarNuevo = {},
            onNavegarPerfil = {},
            onAbrirDetalle = {}
        )
    }
}
