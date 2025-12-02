package pmdm.proyecto.controlvisitas.cliente.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.cliente.ui.viewmodel.ClienteViewModel
import pmdm.proyecto.controlvisitas.ui.theme.Blue10
import pmdm.proyecto.controlvisitas.ui.theme.ControlVisitasTheme
import pmdm.proyecto.controlvisitas.visita.data.network.VisitaResponse
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearVisita(
    navController: NavController,
    clienteViewModel: ClienteViewModel = hiltViewModel()
) {
    var clienteSeleccionado by remember { mutableStateOf<Cliente?>(null) }
    var fechaVisita by remember { mutableStateOf(LocalDate.now()) }
    var horaInicio by remember { mutableStateOf(LocalTime.now()) }
    var horaFin by remember { mutableStateOf(LocalTime.now().plusHours(1)) }
    var direccion by remember { mutableStateOf("") }
    var municipio by remember { mutableStateOf("") }
    var contacto by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var observaciones by remember { mutableStateOf("") }
    var clienteEmpresa by remember { mutableStateOf("") }


    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(text = "Nueva Visita") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Blue10,
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.Filled.ArrowBack,
                                tint = Color.White,
                                contentDescription = "Volver atrás"
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = {
                                clienteSeleccionado?.let { cliente ->
                                    val nuevaVisita = Visita(
                                        fecha = fechaVisita.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                                        hora_llegada = horaInicio.format(
                                            DateTimeFormatter.ofPattern(
                                                "HH:mm"
                                            )
                                        ),
                                        hora_salida = horaFin.format(DateTimeFormatter.ofPattern("HH:mm")),
                                        observaciones = observaciones,
                                        cliente = VisitaResponse.ClienteId(cliente.idCliente!!)
                                    )
                                    clienteViewModel.crearVisitaCliente(
                                        idCliente = cliente.idCliente,
                                        visita = nuevaVisita
                                    )
                                    clienteSeleccionado = null
                                    clienteEmpresa = ""
                                    telefono = ""
                                    direccion = ""
                                    contacto = ""
                                    observaciones = ""
                                    fechaVisita = LocalDate.now()
                                    horaInicio = LocalTime.now()
                                    horaFin = LocalTime.now().plusHours(1)
                                }
                            },
                            enabled = clienteSeleccionado != null, // Botón deshabilitado si no hay cliente
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Save,
                                contentDescription = "Guardar Visita"
                            )
                        }
                    }

                )
            },
        ) { innerPadding ->
            FormularioVisita(
                modifier = Modifier.padding(innerPadding),

                clienteEmpresa = clienteEmpresa,
                onClienteEmpresaChange = { clienteEmpresa = it },

                clienteSeleccionado = clienteSeleccionado,
                onClienteSeleccionadoChange = {
                    clienteSeleccionado = it
                    telefono = it?.telefono ?: ""
                    direccion = it?.direccion ?: ""
                    municipio = it?.municipio ?: ""
                    contacto = it?.contacto ?: ""
                },

                telefono = telefono,
                onTelefonoChange = { telefono = it },

                observaciones = observaciones,
                onObservacionesChange = { observaciones = it },

                fechaVisita = fechaVisita,
                onFechaVisitaChange = { fechaVisita = it },

                horaInicio = horaInicio,
                onHoraInicioChange = { horaInicio = it },

                horaFin = horaFin,
                onHoraFinChange = { horaFin = it },

                direccion = direccion,
                onDireccionChange = { direccion = it },

                municipio = municipio,
                onMunicipioChange = { municipio = it },

                contacto = contacto,
                onContactoChange = { contacto = it },


                clienteViewModel = clienteViewModel,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioVisita(
    modifier: Modifier,
    clienteViewModel: ClienteViewModel,
    clienteEmpresa: String,
    onClienteEmpresaChange: (String) -> Unit,

    clienteSeleccionado: Cliente?,
    onClienteSeleccionadoChange: (Cliente?) -> Unit,

    telefono: String,
    onTelefonoChange: (String) -> Unit,

    observaciones: String,
    onObservacionesChange: (String) -> Unit,

    fechaVisita: LocalDate,
    onFechaVisitaChange: (LocalDate) -> Unit,

    horaInicio: LocalTime,
    onHoraInicioChange: (LocalTime) -> Unit,

    horaFin: LocalTime,
    onHoraFinChange: (LocalTime) -> Unit,

    direccion: String,
    onDireccionChange: (String) -> Unit,

    municipio: String,
    onMunicipioChange: (String) -> Unit,


    contacto: String,
    onContactoChange: (String) -> Unit,

    ) {

    var expandido by remember { mutableStateOf(false) }

    LaunchedEffect(key1 = Unit) {
        clienteViewModel.cargarClientes()
    }

    val clientes by clienteViewModel.clientes.collectAsState(emptyList())

    val clientesFiltrados = clientes.filter {
        it.empresa.contains(clienteEmpresa, ignoreCase = true)
    }

    val timeFormat = DateTimeFormatter.ofPattern("HH:mm")
    val dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy")

    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()


    var showTimePickerInicio by remember { mutableStateOf(false) }
    val timePickerStateInicio = rememberTimePickerState(is24Hour = true)


    var showTimePickerFin by remember { mutableStateOf(false) }
    val timePickerStateFin = rememberTimePickerState(is24Hour = true)

    val context = LocalContext.current


    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val nuevaFecha = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault())
                            .toLocalDate()

                        onFechaVisitaChange(nuevaFecha)
                    }
                    showDatePicker = false
                }) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePickerInicio) {
        TimePickerDialog(
            title = "hora de inicio",
            onDismissRequest = { showTimePickerInicio = false },
            confirmButton = {
                TextButton(onClick = {
                    onHoraInicioChange(
                        LocalTime.of(timePickerStateInicio.hour, timePickerStateInicio.minute)
                    )
                    showTimePickerInicio = false
                }) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePickerInicio = false }) { Text("Cancelar") }
            }
        ) {
            TimePicker(state = timePickerStateInicio, modifier = Modifier.padding(16.dp))
        }
    }

    if (showTimePickerFin) {
        TimePickerDialog(
            title = "hora de fin",
            onDismissRequest = { showTimePickerFin = false },
            confirmButton = {
                TextButton(onClick = {
                    onHoraFinChange(
                        LocalTime.of(
                            timePickerStateFin.hour,
                            timePickerStateFin.minute
                        )
                    )
                    showTimePickerFin = false
                }) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePickerFin = false }) { Text("Cancelar") }
            }
        ) {
            TimePicker(state = timePickerStateFin, modifier = Modifier.padding(16.dp))
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = fechaVisita.format(dateFormat),
            onValueChange = {},
            label = { Text("Fecha de visita") },
            readOnly = true,
            modifier = Modifier.fillMaxWidth(0.9f),
            trailingIcon = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Seleccione una fecha"
                    )
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(0.9f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = horaInicio.format(timeFormat), // CORREGIDO
                onValueChange = {},
                label = { Text("Hora inicio") },
                readOnly = true,
                modifier = Modifier.weight(1f), // CORREGIDO
                trailingIcon = {
                    IconButton(onClick = { showTimePickerInicio = true }) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = "Seleccione una hora"
                        )
                    }
                }
            )

            OutlinedTextField(
                value = horaFin.format(timeFormat),
                onValueChange = { },
                label = { Text("Hora fin") },
                readOnly = true,
                modifier = Modifier.weight(1f),
                trailingIcon = {
                    IconButton(onClick = { showTimePickerFin = true }) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = "Seleccione una hora"
                        )
                    }
                }
            )
        }
        Column(modifier = Modifier.fillMaxWidth()) {
            val debeExpandirse = expandido && clientesFiltrados.isNotEmpty()
            ExposedDropdownMenuBox(
                expanded = debeExpandirse,
                onExpandedChange = { expandido = !expandido },
                modifier = Modifier.fillMaxWidth()

            ) {
                OutlinedTextField(
                    value = clienteEmpresa,
                    onValueChange = {
                        onClienteEmpresaChange(it)
                        expandido = true
                    },

                    label = { Text("Buscar Cliente") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = debeExpandirse)
                    },
                    colors = ExposedDropdownMenuDefaults.textFieldColors(),
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = debeExpandirse,
                    onDismissRequest = { expandido = false }
                ) {
                    clientesFiltrados.forEach { cliente ->
                        DropdownMenuItem(
                            text = { Text(cliente.empresa) },
                            onClick = {
                                onClienteSeleccionadoChange(cliente)
                                onClienteEmpresaChange(cliente.empresa)
                                expandido = false
                            }
                        )
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth()) {

                TextField(
                    value = direccion,
                    onValueChange = onDireccionChange,
                    label = { Text("Direccion") },
                    modifier = Modifier.weight(2f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    ),

                    readOnly = true
                )

                IconButton(onClick = {
                    val direccionCompleta = "$direccion, $municipio"
                    val gmmIntentUri =
                        Uri.parse("geo:0,0?q=${Uri.encode(direccionCompleta)}")   // 👉 Aquí pones tu dirección
                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")        // Asegura que abra Google Maps

                    try {
                        context.startActivity(mapIntent)
                    } catch (e: Exception) {
                        // Si el usuario no tiene Google Maps instalado
                        val webIntent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(
                                "https://www.google.com/maps/search/?api=1&query=q=${
                                    Uri.encode(
                                        direccionCompleta
                                    )
                                }"
                            )
                        )
                        context.startActivity(webIntent)
                    }
                }) {
                    Icon(
                        Icons.Filled.LocationOn,
                        tint = Color.Blue,
                        contentDescription = null,
                    )
                }
            }
            Row{
            TextField(
                value = municipio,
                onValueChange = onMunicipioChange,
                label = { Text("Municipio") },
                modifier = Modifier.weight(2f),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                ),
                readOnly = true
            )
            }

            Row {
                TextField(
                    value = telefono,
                    onValueChange = onTelefonoChange,
                    label = { Text("Teléfono") },
                    modifier = Modifier.weight(1f),
                    readOnly = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    ),
                )
                TextField(
                    value = contacto,
                    onValueChange = onContactoChange,
                    label = { Text("Contacto") },
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    ),
                    readOnly = true
                )
            }
        }
        OutlinedTextField(
            value = observaciones,
            onValueChange = onObservacionesChange,
            label = { Text("Observaciones") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TimePickerDialog(
    title: String,
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    dismissButton: @Composable (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(text = title) },
        text = { content() },
        confirmButton = confirmButton,
        dismissButton = dismissButton
    )
}