package pmdm.proyecto.controlvisitas.visita.data

import pmdm.proyecto.controlvisitas.visita.data.network.VisitaClient
import pmdm.proyecto.controlvisitas.visita.data.network.VisitaResponse

import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import retrofit2.Response
import javax.inject.Inject

class VisitaRepository @Inject constructor(private val visitaClient: VisitaClient) {
    suspend fun getVisitaByFecha(fecha: String): Response<List<VisitaResponse>> {
        return visitaClient.getVisitaByFecha(fecha)
    }

    suspend fun updateVisita(id: Long, visita: Visita): Response<Unit> {
        return visitaClient.updateVisita(id, visita)
    }

//    suspend fun createVisita(visita: Visita): Response<Visita>{
//        return visitaClient.createVisita(visita)
//    }

}