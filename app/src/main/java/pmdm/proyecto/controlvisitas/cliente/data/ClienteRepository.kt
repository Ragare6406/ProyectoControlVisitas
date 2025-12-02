package pmdm.proyecto.controlvisitas.cliente.data

import android.util.Log
import pmdm.proyecto.controlvisitas.cliente.data.network.ClienteClient
import pmdm.proyecto.controlvisitas.cliente.data.network.ClienteResponse
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.serie.data.network.SerieResponse
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import pmdm.proyecto.controlvisitas.visita.data.network.VisitaResponse
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import retrofit2.Response
import javax.inject.Inject

class ClienteRepository @Inject constructor(private val clienteClient: ClienteClient) {

    suspend fun addCliente(cliente: Cliente): Response<ClienteResponse> {
        return clienteClient.addCliente(cliente)
    }

    suspend fun getCliente(id: Long): Response<ClienteResponse> {
        return clienteClient.getClienteById(id)
    }

    suspend fun getAllClientes(): Response<List<ClienteResponse>> {
        return clienteClient.getAllClientes()
    }

    suspend fun updateCliente(id: Long, cliente: Cliente): Response<ClienteResponse> {
        return clienteClient.updateCliente(id, cliente)
    }

    suspend fun deleteCliente(id: Long): Response<Unit> {
        return clienteClient.deleteCliente(id)
    }

    suspend fun deleteVisitaFromCliente(id: Long, visitaId: Long): Response<Unit> {
        return clienteClient.deleteVisitaFromCliente(id, visitaId)
    }

    suspend fun deleteVisitaFromClienteByFecha(id: Long, fecha: String): Response<Unit> {
        return clienteClient.deleteVisitaFromClienteByFecha(id, fecha)
    }

    suspend fun addSerieToCliente(id: Long, serieId: Long): Response<ClienteResponse> {
        return clienteClient.addSerieToCliente(id, serieId)
    }
    suspend fun getSeriesByClienteId(id: Long): Response<List<Serie>> {
        return clienteClient.getSerieFromCliente(id)
    }

    suspend fun addVisitaToCliente(id: Long, visita: Visita): Response<VisitaResponse> {
        return clienteClient.addVisitatoCliente(id, visita)
    }
}