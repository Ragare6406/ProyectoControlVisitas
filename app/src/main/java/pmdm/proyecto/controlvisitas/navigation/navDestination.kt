package pmdm.proyecto.controlvisitas.navigation

import kotlinx.serialization.Serializable

@Serializable
object Portada

@Serializable
object CrearVisita

@Serializable
object VerClientes

@Serializable
data class ClienteDetalle(val id: Long)

@Serializable
object CrearCliente

@Serializable
object ListaVisitas

@Serializable
object VerProductos

@Serializable
data class FormularioSerie(val idProducto: Long)
