package pmdm.proyecto.controlvisitas.producto.ui.screens

import android.R.attr.padding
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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.cliente.ui.viewmodel.ClienteViewModel
import pmdm.proyecto.controlvisitas.producto.ui.viewModel.ProductoViewModel
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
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
fun FormularioSerie(
    idProducto: Long,
    navController: NavController,
    productoViewModel: ProductoViewModel = hiltViewModel(),
    clienteViewModel: ClienteViewModel = hiltViewModel()
) {
    val productoSeleccionado by productoViewModel.productoSelected.collectAsState()
    val clientes by clienteViewModel.clientes.collectAsState()

    val loading by productoViewModel.loading.collectAsState()

    var numSerie by remember { mutableStateOf("") }
    var fechaInicio by remember { mutableStateOf<LocalDate?>(null) }
    var fechaVencimiento by remember { mutableStateOf<LocalDate?>(null) }
    var fechaFin by remember { mutableStateOf<LocalDate?>(null) }

    var clienteBuscado by remember { mutableStateOf("") }
    var clienteSeleccionado by remember { mutableStateOf<Cliente?>(null) }
    var expandirCliente by remember { mutableStateOf(false) }

    var empresa by remember { mutableStateOf("") }


    LaunchedEffect(idProducto) {
        productoViewModel.getProductoById(idProducto)
        clienteViewModel.cargarClientes()
    }

    val clientesFiltrados = clientes.filter {
        it.empresa.contains(clienteBuscado, ignoreCase = true)
    }

    val dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy")

    val message by productoViewModel.message.collectAsState()


    LaunchedEffect(message) {
        if (message?.startsWith("SerieCreada:") == true) {
            val idSerie = message!!.substringAfter("SerieCreada:").toLong()
            clienteViewModel.asociarSerieConCliente(clienteSeleccionado!!.idCliente!!, idSerie)
            navController.popBackStack()
        }
    }

    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxWidth(),
            topBar = {
                TopAppBar(
                    title = { Text(text = "Nueva serie") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Blue10,
                        titleContentColor = Color.White,
                        actionIconContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                tint = Color.White,
                                contentDescription = "Volver a atrás"
                            )
                        }
                    },

                    actions = {
                        IconButton(
                            onClick = {
                                println("Botón pulsado")
                                println("numSerie=$numSerie, fechaInicio=$fechaInicio, fechaFin=$fechaFin, cliente=$clienteSeleccionado, producto=$productoSeleccionado")
                                if (numSerie.isNotEmpty() &&
                                    fechaInicio != null &&
                                    fechaVencimiento != null &&
                                    fechaFin != null &&
                                    clienteSeleccionado != null &&
                                    productoSeleccionado != null
                                ) {
                                    val nuevaSerie = Serie(
                                        idSerie = null,
                                        num_serie = numSerie,
                                        fecha_instalacion = fechaInicio!!.format(
                                            DateTimeFormatter.ofPattern(
                                                "yyyy-MM-dd"
                                            )
                                        ),
                                        fecha_vencimiento = fechaVencimiento!!.format(
                                            DateTimeFormatter.ofPattern("yyyy-MM-dd")
                                        ),
                                        fin_contrato = fechaFin!!.format(
                                            DateTimeFormatter.ofPattern(
                                                "yyyy-MM-dd"
                                            )
                                        ),
                                        productoId = productoSeleccionado?.idProducto
                                            ?: return@IconButton
                                    )

                                    productoViewModel.agregarSerie(idProducto, nuevaSerie)
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Save,
                                contentDescription = "Guardar serie"
                            )
                        }
                    }


                )
            }, //Fin Scaffold
        ) { innerPadding ->
            Column(
                modifier = Modifier.
                    fillMaxWidth()
                    .padding(innerPadding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .fillMaxSize()
                            .wrapContentSize(Alignment.Center)
                    )
                    return@Scaffold
                }
                Spacer(Modifier.height(25.dp))

                productoSeleccionado?.let {
                    Text(
                        "EQUIPO: ${it.equipo}",
                        style =
//                            MaterialTheme.typography.titleLarge,
                        TextStyle(
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            color = Blue10,
                            fontSynthesis = FontSynthesis.Weight
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(16.dp))
                }
//            }
                // CLIENTE --------------------------------------------------

                ExposedDropdownMenuBox(
                    expanded = expandirCliente,
                    onExpandedChange = { expandirCliente = !expandirCliente }
                ) {
                    OutlinedTextField(
                        value = clienteBuscado,
                        onValueChange = {
                            clienteBuscado = it
                            expandirCliente = true
                        },
                        label = { Text("Buscar cliente") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expandirCliente)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = expandirCliente,
                        onDismissRequest = { expandirCliente = false }
                    ) {
                        clientesFiltrados.forEach { cliente ->
                            DropdownMenuItem(
                                text = { Text(cliente.empresa) },
                                onClick = {
                                    clienteSeleccionado = cliente
                                    clienteBuscado = cliente.empresa
                                    expandirCliente = false
                                }
                            )
                        }
                    }
                }
                // NUM SERIE
                OutlinedTextField(
                    value = numSerie,
                    onValueChange = { numSerie = it },
                    label = { Text("Número de serie") },
                    modifier = Modifier.fillMaxWidth()
                )

                // FECHAS ----------------------------------------------------

                CustomDateField("Fecha instalación", fechaInicio, dateFormat) {
                    fechaInicio = it
                }

                CustomDateField("Fecha vencimiento", fechaVencimiento, dateFormat) {
                    fechaVencimiento = it
                }

                CustomDateField("Fin contrato", fechaFin, dateFormat) {
                    fechaFin = it
                }


            }
        }
    }
}

// ------------------------------------------------------
// CAMPO DE FECHA REUTILIZABLE
// ------------------------------------------------------
@Composable
fun CustomDateField(
    label: String,
    fecha: LocalDate?,
    dateFormat: DateTimeFormatter,
    onDateSelected: (LocalDate) -> Unit
) {
    var showPicker by remember { mutableStateOf(false) }
    val pickerState = rememberDatePickerState()

    if (showPicker) {
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let { millis ->
                        val fechaNueva = Instant.ofEpochMilli(millis)
                            .atZone(ZoneId.systemDefault()).toLocalDate()

                        onDateSelected(fechaNueva)
                    }
                    showPicker = false
                }) { Text("Aceptar") }
            }
        ) {
            DatePicker(pickerState)
        }
    }

    OutlinedTextField(
        value = fecha?.format(dateFormat) ?: "",
        onValueChange = {},
        label = { Text(label) },
        readOnly = true,
        modifier = Modifier.fillMaxWidth(),
        trailingIcon = {
            IconButton(onClick = { showPicker = true }) {
                Icon(Icons.Default.DateRange, "Seleccionar fecha")
            }
        }
    )
}

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun ProductoDetalleScreen(
//    productoId: Long,
//    navController: NavController,
//    productoViewModel: ProductoViewModel = hiltViewModel(),
//    clienteViewModel: ClienteViewModel = hiltViewModel(),
//    clienteEmpresa: String,
//    onClienteEmpresaChange: (String) -> Unit,
//
//    clienteSeleccionado: Cliente?,
//    onClienteSeleccionadoChange: (Cliente?) -> Unit,
//
//    numSerie: String,
//    onNumSerieChange: (String) -> Unit,
//
//    fechaInstalacion: LocalDate,
//    onFechaInstalacionChange: (LocalDate) -> Unit,
//
//    fechaVencimiento: LocalDate,
//    onFechaVencimientoChange: (LocalDate) -> Unit,
//
//    finContrato: LocalDate,
//    onFinContratoChange: (LocalDate) -> Unit,
//
//    ) {
//    var expandido by remember { mutableStateOf(false) }
//    LaunchedEffect(key1 = Unit) {
//        clienteViewModel.cargarClientes()
//    }
//
//    val clientes by clienteViewModel.clientes.collectAsState(emptyList())
//
//    val clientesFiltrados = clientes.filter {
//        it.empresa.contains(clienteEmpresa, ignoreCase = true)
//    }
//    val dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy")
//
//    var showDatePickerInstal by remember { mutableStateOf(false) }
//    val datePickerStateInstal = rememberDatePickerState()
//    var showDatePickerVto by remember { mutableStateOf(false) }
//    val datePickerStateVto = rememberDatePickerState()
//    var showDatePickerFin by remember { mutableStateOf(false) }
//    val datePickerStateFin = rememberDatePickerState()
//
//    if (showDatePickerInstal) {
//        DatePickerDialog(
//            onDismissRequest = { showDatePickerInstal = false },
//            confirmButton = {
//                TextButton(onClick = {
//                    datePickerStateInstal.selectedDateMillis?.let { millis ->
//                        val nuevaFechaInstal =
//                            Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault())
//                                .toLocalDate()
//                        onFechaInstalacionChange(nuevaFechaInstal)
//                    }
//                    showDatePickerInstal = false
//                }) { Text("Aceptar") }
//            },
//            dismissButton = {
//                TextButton(onClick = { showDatePickerInstal = false }) { Text("Cancelar") }
//            }
//        ) {
//            DatePicker(state = datePickerStateInstal)
//        }
//    }
//    if (showDatePickerVto) {
//        DatePickerDialog(
//            onDismissRequest = { showDatePickerVto = false },
//            confirmButton = {
//                TextButton(onClick = {
//                    datePickerStateInstal.selectedDateMillis?.let { millis ->
//                        val nuevaFechaVto =
//                            Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault())
//                                .toLocalDate()
//                        onFechaVencimientoChange(nuevaFechaVto)
//                    }
//                    showDatePickerVto = false
//                }) { Text("Aceptar") }
//            },
//            dismissButton = {
//                TextButton(onClick = { showDatePickerVto = false }) { Text("Cancelar") }
//            }
//        ) {
//            DatePicker(state = datePickerStateVto)
//        }
//    }
//    if (showDatePickerFin) {
//        DatePickerDialog(
//            onDismissRequest = { showDatePickerFin = false },
//            confirmButton = {
//                TextButton(onClick = {
//                    datePickerStateFin.selectedDateMillis?.let { millis ->
//                        val nuevaFechaFin =
//                            Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault())
//                                .toLocalDate()
//                        onFinContratoChange(nuevaFechaFin)
//                    }
//                    showDatePickerFin = false
//                }) { Text("Aceptar") }
//            },
//            dismissButton = {
//                TextButton(onClick = { showDatePickerFin = false }) { Text("Cancelar") }
//            }
//        ) {
//            DatePicker(state = datePickerStateFin)
//        }
//    }
//    Column(
//        modifier = Modifier
//            .padding(16.dp)
//            .fillMaxWidth(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//
//
//        OutlinedTextField(
//            value = numSerie,
//            onValueChange = onNumSerieChange,
//            label = { Text("Número de serie") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(Modifier.height(12.dp))
//
//        // FECHA INICIO
//        OutlinedTextField(
//            value = fechaInstalacion?.format(dateFormat),
//            onValueChange = {},
//            readOnly = true,
//            label = { Text("Fecha inicio") },
//            modifier = Modifier.fillMaxWidth(0.9f),
//            trailingIcon = {
//                IconButton(onClick = { showDatePickerInstal = true }) {
//                    Icon(
//                        imageVector = Icons.Default.DateRange,
//                        contentDescription = "Seleccione una fecha"
//                    )
//                }
//            }
//        )
//
//        Spacer(Modifier.height(12.dp))
//
//        // FECHA FIN
//        OutlinedTextField(
//            value = fechaVencimiento?.format(dateFormat),
//            onValueChange = {},
//            readOnly = true,
//            label = { Text("Fecha vencimiento") },
//            modifier = Modifier.fillMaxWidth(0.9f),
//            trailingIcon = {
//                IconButton(onClick = { showDatePickerVto = true }) {
//                    Icon(
//                        imageVector = Icons.Default.DateRange,
//                        contentDescription = "Seleccione una fecha"
//                    )
//                }
//            }
//        )
//
//        Spacer(Modifier.height(12.dp))
//        OutlinedTextField(
//            value = finContrato?.format(dateFormat),
//            onValueChange = {},
//            readOnly = true,
//            label = { Text("Fecha inicio") },
//            modifier = Modifier.fillMaxWidth(0.9f),
//            trailingIcon = {
//                IconButton(onClick = { showDatePickerFin = true }) {
//                    Icon(
//                        imageVector = Icons.Default.DateRange,
//                        contentDescription = "Seleccione una fecha"
//                    )
//                }
//            }
//        )
//
//        // CLIENTE DROPDOWN
//        val debeExpandirse = expandido && clientesFiltrados.isNotEmpty()
//        ExposedDropdownMenuBox(
//            expanded = debeExpandirse,
//            onExpandedChange = { expandido = !expandido },
//            modifier = Modifier.fillMaxWidth()
//
//        ) {
//            OutlinedTextField(
//                value = clienteEmpresa,
//                onValueChange = {
//                    onClienteEmpresaChange(it)
//                    expandido = true
//                },
//
//                label = { Text("Buscar Cliente") },
//                trailingIcon = {
//                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = debeExpandirse)
//                },
//                colors = ExposedDropdownMenuDefaults.textFieldColors(),
//                modifier = Modifier
//                    .menuAnchor()
//                    .fillMaxWidth()
//            )
//            ExposedDropdownMenu(
//                expanded = debeExpandirse,
//                onDismissRequest = { expandido = false }
//            ) {
//                clientesFiltrados.forEach { cliente ->
//                    DropdownMenuItem(
//                        text = { Text(cliente.empresa) },
//                        onClick = {
//                            onClienteSeleccionadoChange(cliente)
//                            onClienteEmpresaChange(cliente.empresa)
//                            expandido = false
//                        }
//                    )
//                }
//            }
//        }
//
////        Spacer(Modifier.height(24.dp))
////
////        Button(
////            modifier = Modifier.fillMaxWidth(),
////            onClick = {
////                productoViewModel.agregarSerie(
////                    productoId = idProducto,
////                    serie = Serie(
////                        idSerie = null,
////                        num_serie = numSerie,
////                        fecha_instalacion = fechaInicio.toString(),
////                        fecha_vencimiento = fechaFin.toString(),
////                        clienteId = clienteSeleccionado?.idCliente
////                    )
////                )
////                navController.popBackStack()
////            },
////            enabled = numSerie.isNotBlank() && fechaInicio != null && fechaFin != null && clienteSeleccionado != null
////        ) {
////            Text("Guardar Serie")
////        }
////
////        message?.let {
////            Spacer(Modifier.height(12.dp))
////            Text(it, color = Color.Green)
////        }
//    }
//}
//

//    val producto by productoViewModel.productoSelected.collectAsState()
//    val clientes by clienteViewModel.clientes.collectAsState()
//    val loading by productoViewModel.loading.collectAsState()
//    val message by productoViewModel.message.collectAsState()
//
//    var numSerie by remember { mutableStateOf("") }
//    var fechaInicio by remember { mutableStateOf<LocalDate?>(null) }
//    var fechaFin by remember { mutableStateOf<LocalDate?>(null) }
//    var finContrato by remember { mutableStateOf<LocalDate?>(null) }
//    var clienteSeleccionado by remember { mutableStateOf<Cliente?>(null) }
//
//    LaunchedEffect(productoId) {
//        productoViewModel.getProductoById(productoId)
//        clienteViewModel.cargarClientes() // si tienes un caso para cargar todos los clientes
//    }
//
//    if (loading) {
//        CircularProgressIndicator(modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
//        return
//    }
//    producto?.let { prod ->
//        Column(modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)) {
//
//            Text(text = "Producto: ${prod.equipo}", style = MaterialTheme.typography.titleLarge)
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // Formulario para nueva serie
//            OutlinedTextField(
//                value = numSerie,
//                onValueChange = { numSerie = it },
//                label = { Text("Numero de serie") },
//                singleLine = true,
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            // Fecha inicio
//            OutlinedTextField(
//                value = fechaInicio?.toString() ?: "",
//                onValueChange = {},
//                readOnly = true,
//                label = { Text("Fecha inicio") },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .clickable {
//                        // abrir date picker
//                    }
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            // Fecha fin
//            OutlinedTextField(
//                value = fechaFin?.toString() ?: "",
//                onValueChange = {},
//                readOnly = true,
//                label = { Text("Fecha fin") },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .clickable {
//                        // abrir date picker
//                    }
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            // Dropdown para cliente
//            var expanded by remember { mutableStateOf(false) }
//            Box {
//                OutlinedTextField(
//                    value = clienteSeleccionado?.empresa ?: "Seleccionar cliente",
//                    onValueChange = {},
//                    readOnly = true,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clickable { expanded = true }
//                )
//                DropdownMenu(
//                    expanded = expanded,
//                    onDismissRequest = { expanded = false }
//                ) {
//                    clientes.forEach { cliente ->
//                        DropdownMenuItem(
//                            text = { Text(cliente.empresa) },
//                            onClick = {
//                                clienteSeleccionado = cliente
//                                expanded = false
//                            }
//                        )
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            Button(
//                onClick = {
//                    if (numSerie.isNotBlank() && fechaInicio != null && fechaFin != null && clienteSeleccionado != null) {
//                        productoViewModel.AddSerieProductoUseCase(
//                            productoId = prod.idProducto!!,
//                            serie = Serie(
//                                idSerie = null,
//                                num_serie = numSerie,
//                                fecha_instalacion = fechaInicio!!,
//                                fecha_vencimiento = fechaFin!!,
//                                fin_contrato = finContrato,
//                                clienteId = clienteSeleccionado!!.idCliente
//                            )
//                        )
//                        // limpiar formulario si quieres
//                        numSerie = ""
//                        fechaInicio = null
//                        fechaFin = null
//                        finContrato = null
//                        clienteSeleccionado = null
//                    }
//                },
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Text("Añadir Serie")
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            message?.let {
//                Text(text = it, color = Color.Green)
//            }
//        }
//    }
//}
