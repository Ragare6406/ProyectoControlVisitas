package pmdm.proyecto.controlvisitas.cliente.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import pmdm.proyecto.controlvisitas.R
import pmdm.proyecto.controlvisitas.navigation.CrearVisita
import pmdm.proyecto.controlvisitas.navigation.VerClientes
import pmdm.proyecto.controlvisitas.navigation.ListaVisitas
import pmdm.proyecto.controlvisitas.navigation.VerProductos
import pmdm.proyecto.controlvisitas.ui.theme.Blue10
import pmdm.proyecto.controlvisitas.ui.theme.Blue20
import pmdm.proyecto.controlvisitas.ui.theme.ControlVisitasTheme
import pmdm.proyecto.controlvisitas.ui.theme.Purple80


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Portada(
    navController: NavController
) {
    ControlVisitasTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(text = "Control de Visitas") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Blue10,
                        titleContentColor = Color.White
                    ),
                )
            },
        ) { innerPadding ->
            BotonesPortada(
                modifier = Modifier.padding(innerPadding),
                navController = navController
            )
        }//Fin Scaffold
    }
}

@Composable
fun BotonesPortada(modifier: Modifier, navController: NavController) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(all = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row {
            // Card para Visitas
            Card(
                onClick = { navController.navigate(CrearVisita) },
                modifier = Modifier.padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(Color(Purple80.value)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp) // <-- Añade relieve (sombra)

            ) {
                MyButton(image = R.drawable.meeting, text = "Visitas")
            }
            Spacer(modifier = Modifier.padding(10.dp))
            //Card para clientes
            Card(
                onClick = { navController.navigate(VerClientes) },
                modifier = Modifier.padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(Color(Blue20.value)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp) // <-- Añade relieve (sombra)
            ) {
                MyButton(image = R.drawable.grupo, text = "Clientes")
            }
        }

        Spacer(modifier = Modifier.height(10.dp)) // Espacio entre los dos botones

        Row {
            // Card para Listado
            Card(
                onClick = { navController.navigate(ListaVisitas) },
                modifier = Modifier.padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(Color(Purple80.value)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp) // <-- Añade relieve (sombra)
            ) {
                MyButton(image = R.drawable.lista, text = "Listado visitas",)
            }
            Spacer(modifier = Modifier.padding(10.dp))
            // Card para Productos/Multifunción
            Card(
            onClick = {navController.navigate(VerProductos)},
                modifier = Modifier.padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(Color(Blue20.value)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp) // <-- Añade relieve (sombra)
            ) {
                MyButton(image = R.drawable.multifunction, text = "Productos")
            }
            Spacer(modifier = Modifier.height(24.dp)) // Espacio entre los dos botones
        }
    }
}

@Composable
fun MyButton(
    image: Int,
    text: String,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {

    //Animación infinita donde cambie la opacidad de las dos imágenes de la pantalla inicial.
    val infiniteTransition = rememberInfiniteTransition(label = "opacidad")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    // Columna para apilar la imagen y el texto
    Column(
        modifier = Modifier
            .padding(6.dp)
            .width(130.dp)
            .then(
                if (onClick != null) Modifier.clickable { onClick() }
                else Modifier
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = image),
            contentDescription = text,
            modifier = Modifier
                .size(90.dp) // Un poco más pequeño para dejar espacio al texto
                .alpha(alpha),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.height(6.dp)) // Espacio entre imagen y texto
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall.copy( // Estilo del texto
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            ),
            maxLines = 1,                // 🔥 Evitar que se parta
            overflow = TextOverflow.Ellipsis
        )
    }
}
