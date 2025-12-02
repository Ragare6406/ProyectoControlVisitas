@file:OptIn(ExperimentalMaterial3Api::class)

package pmdm.proyecto.controlvisitas.producto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.navigation.NavController
import pmdm.proyecto.controlvisitas.navigation.FormularioSerie
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import pmdm.proyecto.controlvisitas.producto.ui.viewModel.ProductoViewModel
import pmdm.proyecto.controlvisitas.ui.theme.Blue10
import pmdm.proyecto.controlvisitas.ui.theme.ControlVisitasTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerProductos(
    navController: NavController,
    productoViewModel: ProductoViewModel = hiltViewModel(),
) {
    val productos by productoViewModel.productos.collectAsState()
    var buscarTexto by remember { mutableStateOf("") }
    val productosFiltrados = productos.filter { producto ->
        producto.equipo.contains(buscarTexto, ignoreCase = true)
    }.sortedBy { it.equipo } // Ordena alfabéticamente

    val loading by productoViewModel.loading.collectAsState()
    val error by productoViewModel.error.collectAsState()

    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    // Recarga los clientes cada vez que la pantalla vuelve a primer plano
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                productoViewModel.cargarProductos()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    var mostrarDialogo by remember { mutableStateOf(false) }




    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxWidth(),
            topBar = {
                TopAppBar(
                    title = { Text(text = "Maquinas") },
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
                        IconButton(onClick = { mostrarDialogo =true }) {
                            Icon(
                                imageVector = Icons.Default.AddCircleOutline,
                                tint = Color.White,
                                contentDescription = "Crear producto"
                            )
                        }
                    },
                )
            },
        ) { innerPadding ->
            if (mostrarDialogo) {
                CrearProductoDialog(
                    onDismiss = { mostrarDialogo = false },
                    onCreate = { equipo ->
                        productoViewModel.crearProducto(
                            Producto(
                                idProducto = null,
                                equipo = equipo,
                                serie = emptyList()
                            )
                        )
                        mostrarDialogo = false
                    }
                )
            }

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
                    loading -> Text("Cargando productos…")
                    error != null -> Text("Error: ${error}")
                    productos.isEmpty() -> Text("No hay maquinas")
                    else -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "MAQUINAS:",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                fontStyle = FontStyle.Italic,
                                color = Blue10,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                        LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
                            items(productosFiltrados) { producto ->
                                ProductoItem(producto, navController)
                                Spacer(modifier = Modifier.height(2.dp))
                            }
                        }
                    }
                }
            }
        }

    }
}


@Composable
fun ProductoItem(producto: Producto, navController: NavController) {
    Row(
        verticalAlignment = Alignment.Top, modifier = Modifier
            .fillMaxWidth()
            .clickable {
                producto.idProducto?.let { id ->
                    navController.navigate(FormularioSerie(id)) //Tengo que cambiar el nombre de la ruta
                }
            }
    ) {
        Row(modifier = Modifier.weight(1f)) {
            Text(
                text = producto.equipo,
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                ),
                modifier = Modifier.padding(start = 8.dp, bottom = 5.dp)
            )
        }


    }

}

@Composable
fun CrearProductoDialog(
    onDismiss: () -> Unit,
    onCreate: (String) -> Unit,
){
    var equipo by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = { onDismiss() },
        title = { Text(text = "Nueva maquina") },
        text = {
            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = equipo,
                    onValueChange = { equipo = it },
                    label = { Text(text = "Nombre del equipo") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (equipo.isNotBlank()) {
                    onCreate(equipo) }

            }) {Text("Crear") }
        },
        dismissButton = {
            TextButton(onClick = { onDismiss() }) {
                Text("Cancelar")
            }
        }
    )
}