package pmdm.proyecto.controlvisitas.cliente.data.network

import com.google.gson.annotations.SerializedName
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita

data class ClienteResponse(
    @SerializedName("id")
    val idCliente: Long,
    val empresa: String,
    val direccion: String,
    val municipio: String,
    val email: String,
    val contacto: String,
    val telefono: String,

    val visita: List<Visita>? = emptyList(),
    val serie: List<Serie>? = emptyList()

){fun toCliente(): Cliente {
    return Cliente(
        idCliente = idCliente,
        empresa = empresa,
        direccion = direccion,
        municipio = municipio,
        email = email,
        contacto = contacto,
        telefono = telefono,
//        visita = visita,
//        serie = serie
    )
}}
