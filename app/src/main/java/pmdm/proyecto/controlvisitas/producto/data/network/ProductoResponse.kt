package pmdm.proyecto.controlvisitas.producto.data.network

import com.google.gson.annotations.SerializedName
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie

data class ProductoResponse(
    @SerializedName("id")
    val idProducto: Long?,
    val equipo: String,

    val serie: List<Serie> = emptyList()
){
    fun toProducto(): Producto =
        Producto(
            idProducto = idProducto,
            equipo = equipo,
            serie = serie
        )
}

