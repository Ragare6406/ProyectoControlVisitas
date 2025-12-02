package pmdm.proyecto.controlvisitas.producto.domain

import pmdm.proyecto.controlvisitas.producto.data.repository.ProductoRepository
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import javax.inject.Inject

class PutProductoUseCase @Inject constructor(private val productoRepository: ProductoRepository) {
    suspend operator fun invoke(id: Long, producto: Producto): Result<Producto> {
        return try {
            val response = productoRepository.updateProducto(id, producto)
            if (response.isSuccessful) {
                response.body()?.let { productoResponse ->
                    Result.success(productoResponse.toProducto())
                } ?: Result.failure(Exception("El cuerpo de la respuesta es nulo"))
            } else {
                Result.failure(Exception("Error al actualizar el producto: ${response.code()}"))

            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
