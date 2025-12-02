package pmdm.proyecto.controlvisitas.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import pmdm.proyecto.controlvisitas.cliente.ui.screens.ClienteDetalle
import pmdm.proyecto.controlvisitas.cliente.ui.screens.CrearCliente
import pmdm.proyecto.controlvisitas.cliente.ui.screens.CrearVisita
import pmdm.proyecto.controlvisitas.cliente.ui.screens.Portada
import pmdm.proyecto.controlvisitas.cliente.ui.screens.VerClientes
import pmdm.proyecto.controlvisitas.producto.ui.screens.FormularioSerie
import pmdm.proyecto.controlvisitas.producto.ui.screens.VerProductos
import pmdm.proyecto.controlvisitas.visita.ui.screens.ListaVisitas


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Portada
    ) {
        composable<Portada> {
            Portada(navController)
        }

        composable<CrearVisita>() {
            CrearVisita(navController)
        }

        composable<VerClientes> {
            VerClientes(navController)
        }
// ---- ClienteDetalle tipado ----
        composable<ClienteDetalle>() { backStackEntry ->
            val route = backStackEntry.toRoute<ClienteDetalle>()

            val idCliente = route.id
            ClienteDetalle(
                navController = navController,
                idCliente = idCliente
            )
        }
        composable<CrearCliente>() {
            CrearCliente(navController)
        }

        composable<ListaVisitas>() {
            ListaVisitas(navController)
        }
        composable<VerProductos> {
            VerProductos(navController)
        }
        composable<FormularioSerie>() { backStackEntry ->
            val route = backStackEntry.toRoute<FormularioSerie>()
            val idProducto = route.idProducto
            FormularioSerie(idProducto = idProducto, navController = navController)
        }
    }
}
