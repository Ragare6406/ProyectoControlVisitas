package pmdm.proyecto.controlvisitas.producto.data.repository

import pmdm.proyecto.controlvisitas.producto.data.network.ProductoClient
import pmdm.proyecto.controlvisitas.producto.data.network.ProductoResponse
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import pmdm.proyecto.controlvisitas.serie.data.network.SerieClient
import pmdm.proyecto.controlvisitas.serie.data.network.SerieResponse
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import retrofit2.Response
import javax.inject.Inject

class ProductoRepository @Inject constructor(private val productoClient: ProductoClient) {
    suspend fun addProducto(producto: Producto): Response<ProductoResponse> {
        return productoClient.addProducto(producto)
    }
    suspend fun getProducto(): Response<List<ProductoResponse>> {
        return productoClient.getProductos()
    }
    suspend fun getProductoById(id: Long): Response<ProductoResponse> {
        return productoClient.getProductoById(id)
    }
    suspend fun updateProducto(id: Long, producto: Producto): Response<ProductoResponse> {
        return productoClient.updateProducto(id,producto)
    }
    suspend fun deleteProducto(id: Long): Response<Unit> {
        return productoClient.deleteProducto(id)
    }
    suspend fun addSerieToProducto(id: Long, serie: Serie): Response<SerieResponse> {
        return productoClient.addSerieToProducto(id, serie)
    }
    suspend fun deleteSerieFromProducto(id: Long, serieId: Long): Response<Unit> {
        return productoClient.deleteSerieFromProducto(id, serieId)
    }
}