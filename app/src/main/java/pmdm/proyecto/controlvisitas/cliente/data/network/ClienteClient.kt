package pmdm.proyecto.controlvisitas.cliente.data.network

import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import pmdm.proyecto.controlvisitas.visita.data.network.VisitaResponse
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ClienteClient {
    @POST("/cliente")
    suspend fun addCliente(@Body cliente: Cliente): Response<ClienteResponse>

    @GET("/cliente/{id}")
    suspend fun getClienteById(@Path("id") id: Long): Response<ClienteResponse>

    @GET("/cliente")
    suspend fun getAllClientes(): Response<List<ClienteResponse>>

    @DELETE("/cliente/{id}")
    suspend fun deleteCliente(@Path("id") id: Long): Response<Unit>


    @DELETE("/cliente/{id}/visita/{visitaId}")
    suspend fun deleteVisitaFromCliente(
        @Path("id") id: Long,
        @Path("visitaId") visitaId: Long
    ): Response<Unit>

    @DELETE("/cliente/{id}/visita/{fecha}")
    suspend fun deleteVisitaFromClienteByFecha(
        @Path("id") id: Long,
        @Path("fecha") fecha: String
    ): Response<Unit>

    @PUT("/cliente/{id}")
    suspend fun updateCliente(
        @Path("id") id: Long,
        @Body cliente: Cliente
    ): Response<ClienteResponse>

    @POST("/cliente/{id}/serie/{serieId}")
    suspend fun addSerieToCliente(
        @Path("id") id: Long,
        @Path("serieId") serieId: Long
    ): Response<ClienteResponse>

    @GET("/cliente/{id}/serie")
    suspend fun getSerieFromCliente(
        @Path("id") id: Long,
    ): Response<List<Serie>>

    @POST("/cliente/{id}/visita")
    suspend fun addVisitatoCliente(
        @Path("id") id: Long,
        @Body visita: Visita
    ): Response<VisitaResponse>
}

