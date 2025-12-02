package pmdm.proyecto.controlvisitas.producto.ui.model

import pmdm.proyecto.controlvisitas.serie.ui.model.Serie

data class Producto(
    val idProducto: Long?,
    val equipo: String,

    val serie: List<Serie> = emptyList()
)
