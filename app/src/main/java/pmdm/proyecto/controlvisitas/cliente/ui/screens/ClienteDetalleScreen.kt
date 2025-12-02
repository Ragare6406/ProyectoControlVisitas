package pmdm.proyecto.controlvisitas.cliente.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.cliente.ui.viewmodel.ClienteViewModel
import pmdm.proyecto.controlvisitas.navigation.CrearCliente
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import pmdm.proyecto.controlvisitas.ui.theme.Blue10
import pmdm.proyecto.controlvisitas.ui.theme.ControlVisitasTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClienteDetalle(
    navController: NavController,
    clienteViewModel: ClienteViewModel = hiltViewModel(),
    idCliente: Long,
) {
    val clienteSelected by clienteViewModel.clienteSelected.collectAsState()
    val series by clienteViewModel.serieAsignada.collectAsState()
    val loading by clienteViewModel.loading.collectAsState()
    val error by clienteViewModel.error.collectAsState()


    LaunchedEffect(idCliente) {
        clienteViewModel.idClienteSelec = idCliente
        clienteViewModel.getSeriesByCliente(idCliente)
        clienteViewModel.getClienteById(idCliente)
    }

    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Ficha Cliente") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Blue10,
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                    },

                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                clienteSelected?.let { cliente ->
                    FichaCliente(cliente)
                }
                Spacer(Modifier.height(20.dp))

                    when {
                        loading -> Text("Cargando series…")
                        error != null -> Text("Error: ${error}")
                        series.isEmpty() -> Text("No tiene series asignadas")
                        else -> {

                            Text(
                                text = "IMPRESORAS:",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                fontStyle = FontStyle.Italic,
                                color = Blue10,
                                modifier = Modifier.padding(horizontal = 16.dp),
                            )
                            Spacer(Modifier.height(8.dp))
                            TablaSeries(series)
                        }
                    }
                }
            }
        }
    }



@Composable
fun FichaCliente(cliente: Cliente) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = cliente.empresa,
                style = TextStyle(
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Blue10,
                    fontSynthesis = FontSynthesis.Weight
                ),
                modifier = Modifier.padding(start = 10.dp),
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Business,
                    contentDescription = "Empresa",
                    tint = Blue10,
                )
                Text(
                    text = cliente.direccion + " - " + cliente.municipio,
                    style = TextStyle(
                        fontSize = 13.sp,
                        color = Color.Black,
                        fontSynthesis = FontSynthesis.Weight
                    ),
                    modifier = Modifier.padding(start = 8.dp),
                )
            }
            Row {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Contacto",
                    tint = Blue10,
                )
                Text(
                    text = cliente.contacto,
                    style = TextStyle(
                        fontSize = 13.sp,
                        color = Color.Black,
                        fontSynthesis = FontSynthesis.Weight
                    ),
                    modifier = Modifier.padding(start = 8.dp),
                )
            }
            Row {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Telefono",
                    tint = Blue10,
                )
                Text(
                    text = cliente.telefono,
                    style = TextStyle(
                        fontSize = 13.sp,
                        color = Color.Black,
                        fontSynthesis = FontSynthesis.Weight
                    ),
                    modifier = Modifier.padding(start = 8.dp),
                )
                Spacer(modifier = Modifier.weight(1f))

                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email",
                    tint = Blue10,
                )
                Text(
                    text = cliente.email,
                    style = TextStyle(
                        fontSize = 13.sp,
                        color = Color.Black,
                        fontSynthesis = FontSynthesis.Weight
                    ),
                    modifier = Modifier.padding(start = 8.dp),
                )


            }
        }
    }
}

@Composable
fun TablaSeries(series: List<Serie>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        // ---------------------------
        // Encabezado de tabla
        // ---------------------------
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Blue10)
            ) {
                Text("Producto", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                Text("Nº Serie", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Blue10)
            ) {
                Text("Instalación", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                Text("Vencimiento", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                Text("Fin contrato", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(1.dp))

        // ---------------------------
        // Filas de series
        // ---------------------------
        series.forEach { serie ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .border(1.dp, Color.Gray)
            ) {
                Row {
                    Text(serie.producto?.equipo ?: "-", modifier = Modifier.weight(1f))
                    Text(serie.num_serie, modifier = Modifier.weight(1f))
                }
                Row {
                    Text(serie.fecha_instalacion ?: "-", modifier = Modifier.weight(1f))
                    Text(serie.fecha_vencimiento ?: "-", modifier = Modifier.weight(1f))
                    Text(serie.fin_contrato ?: "-", modifier = Modifier.weight(1f))
                }
            }
        }
    }
}