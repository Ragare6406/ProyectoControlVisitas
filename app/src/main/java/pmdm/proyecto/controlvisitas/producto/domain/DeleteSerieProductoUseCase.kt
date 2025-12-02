package pmdm.proyecto.controlvisitas.producto.domain

import pmdm.proyecto.controlvisitas.producto.data.repository.ProductoRepository
import javax.inject.Inject

class DeleteSerieProductoUseCase @Inject constructor(private val productoRepository: ProductoRepository) {
    suspend operator fun invoke(id: Long, idSerie: Long): Result<Boolean> {
        return try {
            val response = productoRepository.deleteSerieFromProducto(id, idSerie)
            if (response.isSuccessful) {
                Result.success(true)
            } else {
                Result.failure(Exception("Error al eliminar la serie al producto"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}