package pmdm.proyecto.controlvisitas.producto.domain


import pmdm.proyecto.controlvisitas.producto.data.repository.ProductoRepository
import javax.inject.Inject

class DeleteProductoUseCase @Inject constructor(
    private val productoRepository: ProductoRepository
) {
    suspend operator fun invoke(id: Long): Result<Unit> {
        return try {
            val response = productoRepository.deleteProducto(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al eliminar el producto"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }

    }
}