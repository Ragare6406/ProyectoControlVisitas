package pmdm.proyecto.controlvisitas.producto.domain

import jakarta.inject.Inject
import pmdm.proyecto.controlvisitas.producto.data.repository.ProductoRepository
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto

class GetProductoUseCase  @Inject constructor(
    private val productoRepository: ProductoRepository
) {
    suspend operator fun invoke(): Result<List<Producto>> {
        return try {
            val response = productoRepository.getProducto()
            if (response.isSuccessful)
                Result.success(response.body()!!.map { it.toProducto()})
            else
                Result.failure(Exception(response.errorBody().toString()))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}