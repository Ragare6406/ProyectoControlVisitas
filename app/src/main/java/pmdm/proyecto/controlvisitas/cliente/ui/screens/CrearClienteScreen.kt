package pmdm.proyecto.controlvisitas.cliente.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.cliente.ui.viewmodel.ClienteViewModel
import pmdm.proyecto.controlvisitas.ui.theme.Blue10
import pmdm.proyecto.controlvisitas.ui.theme.ControlVisitasTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearCliente(
    navController: NavController,
    clienteViewModel: ClienteViewModel = hiltViewModel(),
) {
    val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
    var empresa by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var municipio by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    var contacto by remember { mutableStateOf("") }

    val isFormValid = remember(empresa, direccion, municipio, telefono, email, contacto, emailError) {
        empresa.isNotBlank() &&
            direccion.isNotBlank() &&
            municipio.isNotBlank() &&
            telefono.isNotBlank() &&
            email.isNotBlank() &&
            contacto.isNotBlank() &&
            !emailError
}

    val navigateBack by clienteViewModel.navigateBack.collectAsState()

    LaunchedEffect(navigateBack) {
        if (navigateBack) {
            navController.popBackStack()
            clienteViewModel.resetNavigation()
        }
    }

    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxWidth(),
            topBar = {
                TopAppBar(
                    title = { Text(text = "Nuevo cliente") },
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
                                clienteViewModel.crearCliente(
                                    Cliente(
                                        idCliente = null,
                                        empresa = empresa,
                                        direccion = direccion,
                                        municipio = municipio,
                                        telefono = telefono,
                                        email = email,
                                        contacto = contacto,
                                    )
                                )
                            },
                            enabled = isFormValid
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Save,
                                contentDescription = "Guardar Cliente"
                            )
                        }
                    }
                )
            },
        ) { innerPadding ->
            ClienteForm(
                modifier = Modifier.padding(innerPadding),
                empresa = empresa,
                onEmpresaChange = { empresa = it },
                direccion = direccion,
                onDireccionChange = { direccion = it },
                municipio = municipio,
                onMunicipioChange = { municipio = it },
                telefono = telefono,
                onTelefonoChange = { telefono = it },
                email = email,
                onEmailChange = {
                    email = it
                    emailError = it.isNotEmpty() && !emailRegex.matches(it)
                },
                emailError = emailError,
                contacto = contacto,
                onContactoChange = { contacto = it }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClienteForm(
    modifier: Modifier,
    empresa: String,
    onEmpresaChange: (String) -> Unit,
    direccion: String,
    onDireccionChange: (String) -> Unit,
    municipio: String,
    onMunicipioChange: (String) -> Unit,
    telefono: String,
    onTelefonoChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    emailError: Boolean,
    contacto: String,
    onContactoChange: (String) -> Unit
) {


    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextField(
            value = empresa,
            onValueChange = onEmpresaChange,
            label = { Text(text = "Empresa") },
            leadingIcon = { Icon(Icons.Filled.Business, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(0.9f)
        )
        TextField(
            value = direccion,
            label = { Text(text = "Dirección") },
            onValueChange = onDireccionChange,
            leadingIcon = { Icon(Icons.Filled.LocationOn, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(0.9f),
            singleLine = false,
            maxLines = 5
        )
        TextField(
            value = municipio,
            label = { Text(text = "Municipio") },
            onValueChange = onMunicipioChange,
            leadingIcon = { Icon(Icons.Filled.LocationCity, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(0.9f),

            )
        TextField(
            value = telefono,
            label = { Text(text = "Teléfono") },
            onValueChange = onTelefonoChange,
            leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(0.9f),
        )
        TextField(
            value = email,
            label = { Text(text = "Email") },
            onValueChange = onEmailChange,
            leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
            isError = emailError,
            modifier = Modifier.fillMaxWidth(0.9f)
        )
        if (emailError) {
            Text(
                text = "El email no es válido",
                color = Color.Red,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
        TextField(
            value = contacto,
            label = { Text(text = "Contacto") },
            onValueChange = onContactoChange,
            leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(0.9f),
        )

//
//        Button(
//            onClick = {
//                clienteViewModel.crearCliente(
//                    Cliente(
//                        idCliente = null,
//                        empresa = empresa,
//                        direccion = direccion,
//                        municipio = municipio,
//                        telefono = telefono,
//                        email = email,
//                        contacto = contacto,
//                    )
//                )
//            },
//            enabled = isFormValid // Button is enabled only if the form is valid
//        ) {
//            Text(text = "Guardar")
//        }
    }
}