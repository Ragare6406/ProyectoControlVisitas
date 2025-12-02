package pmdm.proyecto.controlvisitas.visita.ui.model

import pmdm.proyecto.controlvisitas.visita.data.network.VisitaResponse

data class Visita(
    val fecha: String,
    val hora_llegada: String,
    val hora_salida: String,
    val observaciones: String?,
    val cliente: VisitaResponse.ClienteId
)


//) {
//    fun toVisitaResponse(): VisitaResponse {
//
//        return VisitaResponse(
//            id = id,
//            fecha = fecha.let { fecha },
//            hora_llegada = hora_llegada.let { hora_llegada },
//            hora_salida = hora_salida.let { hora_salida },
//            observaciones = observaciones.let { observaciones },
//            cliente_id = cliente_id.let {cliente_id }
//        )
//    }
//}

