package pmdm.proyecto.controlvisitas.visita.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.cliente.ui.viewmodel.ClienteViewModel
import pmdm.proyecto.controlvisitas.ui.theme.Blue10
import pmdm.proyecto.controlvisitas.ui.theme.Blue30
import pmdm.proyecto.controlvisitas.ui.theme.ControlVisitasTheme
import pmdm.proyecto.controlvisitas.ui.theme.Purple80
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import pmdm.proyecto.controlvisitas.visita.ui.viewmodel.VisitaViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaVisitas(
    navController: NavController,
    visitaViewModel: VisitaViewModel = hiltViewModel(),
    clienteViewModel: ClienteViewModel = hiltViewModel()
) {
    val visitas by visitaViewModel.visitas.collectAsState()
    val mensaje by visitaViewModel.message.collectAsState()

    val clientesMap by clienteViewModel.clientesMap.collectAsState()

    LaunchedEffect(Unit) {
        val hoy = LocalDate.now().toString()
        visitaViewModel.fecha.value = hoy
        visitaViewModel.cargarVisitasByFecha(hoy)
    }

    LaunchedEffect(visitas) {
        visitas.forEach { visita ->
            clienteViewModel.getClienteById(visita.cliente.id)
        }
    }


    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(text = "Visitas por fecha") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Blue10,
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                tint = Color.White,
                                contentDescription = "Volver atrás"
                            )
                        }
                    }
                )
            },
        ) { paddingValues ->
            Column(modifier = Modifier.padding(paddingValues)) {

                FechaPicker { fecha ->
                    visitaViewModel.fecha.value = fecha
                    visitaViewModel.cargarVisitasByFecha(fecha)
                }

                if (mensaje != null) {
                    Text("Error: $mensaje", color = Color.Red)
                }

                val visitasConCliente by produceState(
                    initialValue = emptyList<Pair<Visita, Cliente?>>(),
                    visitas
                ) {
                    value = visitas.map { visita ->
                        clienteViewModel.fetchClienteById(visita.cliente.id)
                        val cliente = clienteViewModel.fetchClienteById(visita.cliente.id)

                        visita to cliente
                    }
                }
                LazyColumn {
                    items(visitas.map { visita ->
                        visita to clientesMap[visita.cliente.id]
                    }) { (visita, cliente) ->
                        if (cliente != null) {
                            ItemVisita(visita, cliente)
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FechaPicker(
    onFechaSeleccionada: (String) -> Unit

) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    val calendario = rememberDatePickerState()
    val dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    var fecha by remember { mutableStateOf(LocalDate.now()) }

    if (mostrarDialogo) {
        DatePickerDialog(
            onDismissRequest = { mostrarDialogo = false },
            confirmButton = {
                TextButton(onClick = {
                    calendario.selectedDateMillis?.let { millis ->
                        val nuevaFecha = Instant.ofEpochMilli(millis)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                        fecha = nuevaFecha


                        onFechaSeleccionada(nuevaFecha.toString())
                    }
                    mostrarDialogo = false

                }) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = calendario)
        }
    }
    OutlinedTextField(
        value = fecha.format(dateFormat),
        onValueChange = {},
        label = { Text("Fecha de visita") },
        readOnly = true,
        modifier = Modifier.fillMaxWidth(),
        trailingIcon = {
            IconButton(onClick = { mostrarDialogo = true }) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Seleccione una fecha"
                )
            }
        }
    )
}


@Composable
fun ItemVisita(
    visita: Visita,
    cliente: Cliente
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(Color(Blue30.value)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)

    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
            Row(modifier = Modifier.padding(2.dp)) {
                Text(
                    text = "Empresa:",
                    color = Blue10,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically),
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    ),
                )
                Text(
                    text = " ${cliente.empresa}",
                    style = typography.titleMedium,
                    modifier = Modifier.weight(2f)
                )
            }
            Row(modifier = Modifier.padding(2.dp)) {
                Text(
                    text = "Dirección:",
                    color = Blue10,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically),
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    ),
                )
                Text(text = " ${cliente.direccion}", modifier = Modifier.weight(2f))
            }
            Row(modifier = Modifier.padding(2.dp)) {
                Text(
                    text = "Contacto:",
                    color = Blue10,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically),
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    ),
                )
                Text(text = " ${cliente.contacto}", modifier = Modifier.weight(2f))
            }
            Row(modifier = Modifier.padding(2.dp)) {
                Text(
                    text = "Teléfono:",
                    color = Blue10,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically),
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    ),
                )
                Text(text = " ${cliente.telefono}", modifier = Modifier.weight(2f))
            }
            Row(modifier = Modifier.padding(2.dp)) {
                Text(
                    text = "Hora visita:",
                    color = Blue10,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically),
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    ),
                )
                Text(
                    text = " ${visita.hora_llegada} - ${visita.hora_salida}",
                    modifier = Modifier.weight(2f)
                )
            }
            Row(modifier = Modifier.padding(2.dp)) {
                Text(
                    text = "Observaciones:",
                    color = Blue10,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically),
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    ),
                )
                Text(text = " ${visita.observaciones}", modifier = Modifier.weight(2f))
            }
        }
    }
    Spacer(modifier = Modifier.padding(8.dp))

}