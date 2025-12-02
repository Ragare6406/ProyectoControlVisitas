package pmdm.proyecto.controlvisitas.producto.data.network

import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import pmdm.proyecto.controlvisitas.serie.data.network.SerieResponse
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductoClient {
    @POST("/producto")
    suspend fun addProducto(@Body producto: Producto): Response<ProductoResponse>

    @GET("/producto")
    suspend fun getProductos(): Response<List<ProductoResponse>>

    @GET("/producto/{id}")
    suspend fun getProductoById(@Path("id") id: Long): Response<ProductoResponse>

    @DELETE("/producto/{id}")
    suspend fun deleteProducto(@Path("id") id: Long): Response<Unit>

    @PUT("/producto/{id}")
    suspend fun updateProducto(
        @Path("id") id: Long,
        @Body producto: Producto
    ): Response<ProductoResponse>

    @POST("/producto/{id}/serie")
    suspend fun addSerieToProducto(
        @Path("id") id: Long,
        @Body serie: Serie
    ): Response<SerieResponse>

    @DELETE("/producto/{id}/serie/{serieId}")
    suspend fun deleteSerieFromProducto(
        @Path("id") id: Long,
        @Path("serieId") serieId: Long
    ): Response<Unit>
}