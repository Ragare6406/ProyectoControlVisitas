package pmdm.proyecto.controlvisitas.cliente.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.navigation.NavController
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.cliente.ui.viewmodel.ClienteViewModel
import pmdm.proyecto.controlvisitas.navigation.ClienteDetalle
import pmdm.proyecto.controlvisitas.navigation.CrearCliente
import pmdm.proyecto.controlvisitas.ui.theme.Blue10
import pmdm.proyecto.controlvisitas.ui.theme.ControlVisitasTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerClientes(
    navController: NavController,
    clienteViewModel: ClienteViewModel = hiltViewModel()
) {
    val clientes by clienteViewModel.clientes.collectAsState()
    val loading by clienteViewModel.loading.collectAsState()
    val error by clienteViewModel.error.collectAsState()
    val showDialog by clienteViewModel.showDialog.collectAsState()
    val dialogMessage by clienteViewModel.dialogMessage.collectAsState()

    // Recarga los clientes cada vez que la pantalla vuelve a primer plano
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                clienteViewModel.cargarClientes()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    var buscarTexto by remember { mutableStateOf("") }
    val clientesFiltrados = clientes.filter { cliente ->
        cliente.empresa.contains(buscarTexto, ignoreCase = true) ||
                cliente.direccion.contains(buscarTexto, ignoreCase = true) ||
                cliente.municipio.contains(buscarTexto, ignoreCase = true)
    }.sortedBy { it.empresa } // Ordena alfabéticamente

    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxWidth(),
            topBar = {
                TopAppBar(
                    title = { Text(text = "Clientes") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Blue10,
                        titleContentColor = Color.White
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
                        IconButton(onClick = { navController.navigate(CrearCliente) }) {
                            Icon(
                                imageVector = Icons.Filled.PersonAdd,
                                tint = Color.White,
                                contentDescription = "Crear cliente"
                            )
                        }
                    },
                )
            },
        ) { innerPadding ->
            Column(modifier = Modifier.padding(innerPadding)) {
                OutlinedTextField(
                    value = buscarTexto,
                    onValueChange = { buscarTexto = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(3.dp),
                    placeholder = { Text("Buscar") },
                    leadingIcon = {
                        IconButton(
                            onClick = {
                                keyboardController?.hide()
                                focusManager.clearFocus()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Buscar"
                            )
                        }
                    },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(5.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(
                            brush = Brush.horizontalGradient(
                                listOf(Color(0xFF2196F3), Color(0xFF21CBF3))
                            )
                        )
                        .padding(bottom = 8.dp),
                )
                when {
                    loading -> Text("Cargando clientes…")
                    error != null -> Text("Error: ${error}")
                    clientes.isEmpty() -> Text("No hay clientes")
                    else -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "CLIENTES:",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                fontStyle = FontStyle.Italic,
                                color = Blue10,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                        LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
                            items(clientesFiltrados) { cliente ->
                                ClienteItem(cliente, navController, onEliminar = { id ->
                                    clienteViewModel.onEliminarClienteClicked(id)
                                })
                                Spacer(modifier = Modifier.height(2.dp))
                            }
                        }
                    }
                }
            }
        }
        if (showDialog) {
            MyDialog(
                title = "Advertencia",
                message = dialogMessage ?: "",
                onDismiss = {
                    clienteViewModel.onDialogDismiss()
                },
                onConfirm = {
                    clienteViewModel.confirmEliminarCliente()
                }
            )
        }
    }
}

@Composable
fun ClienteItem(cliente: Cliente, navController: NavController, onEliminar: (Long) -> Unit) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { // Clicks on the whole row navigate
                cliente.idCliente?.let { id ->
                    navController.navigate(ClienteDetalle(id = id))
                }
            }
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
                .border(shape = RectangleShape, width = 1.dp, color = Color.Black)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = cliente.empresa,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(start = 8.dp, bottom = 5.dp)
                )
            }
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(modifier = Modifier.weight(1f)) {
                        Icon(
                            imageVector = Icons.Filled.Phone,
                            contentDescription = "Icono de telefono",
                            tint = Blue10,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = cliente.telefono,
                            style = TextStyle(fontSize = 16.sp, color = Color.Black),
                            modifier = Modifier.padding(start = 8.dp, bottom = 5.dp)
                        )
                    }
                    Row(modifier = Modifier.weight(1f)) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Icono de persona de contacto",
                            tint = Blue10,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = cliente.contacto,
                            style = TextStyle(fontSize = 16.sp, color = Color.Black),
                            modifier = Modifier.padding(start = 8.dp, bottom = 5.dp)
                        )
                    }
                }
            }
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(modifier = Modifier.weight(1f)) {
                        Icon(
                            imageVector = Icons.Filled.Email,
                            contentDescription = "Icono de correo",
                            tint = Blue10,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = cliente.email,
                            style = TextStyle(fontSize = 16.sp, color = Color.Black),
                            modifier = Modifier.padding(start = 8.dp, bottom = 5.dp)
                        )
                    }

                    IconButton(
                        onClick = { // The delete button is now separate from navigation
                            cliente.idCliente?.let { id ->
                                onEliminar(id)
                            }
                        },
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)                             // Tamaño del círculo
                                .background(Color.Black, CircleShape),   // Círculo negro
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Eliminar cliente",
                                tint = Color.Red,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MyDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) { // <-- This centers the dialog
        Card(
            shape = RoundedCornerShape(8.dp),
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = message, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancelar")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    TextButton(onClick = onConfirm) {
                        Text("Confirmar")
                    }
                }
            }
        }
    }
}
