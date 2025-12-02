package pmdm.proyecto.controlvisitas.visita.data.network

import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path


interface VisitaClient {
    @GET("/visita/{fecha}")
    suspend fun getVisitaByFecha(@Path("fecha") fecha: String): Response<List<VisitaResponse>>

    @PUT("/visita/{id}")
    suspend fun updateVisita(@Path("id") id: Long, @Body visita: Visita): Response<Unit>

//    @POST("/visita")
//    suspend fun createVisita(@Body visita: Visita): Response<VisitaResponse>

}
