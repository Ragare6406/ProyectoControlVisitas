package pmdm.proyecto.controlvisitas.cliente.ui.model

import com.google.gson.annotations.SerializedName
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita

data class Cliente(
    @SerializedName("id")
    val idCliente: Long?,
    val empresa: String,
    val direccion: String,
    val municipio: String,
    val email: String,
    val contacto: String,
    val telefono: String,
//
//    val visita: List<Visita>? = emptyList(),
//    val serie: List<Serie>? = emptyList()
)
