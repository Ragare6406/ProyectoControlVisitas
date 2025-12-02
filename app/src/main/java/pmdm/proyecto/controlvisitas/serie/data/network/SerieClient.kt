package pmdm.proyecto.controlvisitas.serie.data.network

import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface SerieClient {
    @GET("/serie")
    suspend fun getSeries(): Response<List<SerieResponse>>

    @GET("/serie/{id}")
    suspend fun getSerieById(@Path("id") id: Long): Response<SerieResponse>

    @DELETE("/serie/{id}")
    suspend fun deleteSerie(@Path("id") id: Long): Response<Unit>

    @PUT("/serie/{id}")
    suspend fun updateSerie(
        @Path("id") id: Long,
        @Body serie: Serie
    ): Response<SerieResponse>
}


