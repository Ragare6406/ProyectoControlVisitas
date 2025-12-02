package pmdm.proyecto.controlvisitas.producto.domain


import pmdm.proyecto.controlvisitas.producto.data.repository.ProductoRepository
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import javax.inject.Inject

class GetProductoIdUseCase @Inject constructor(private val productoRepository: ProductoRepository) {
    suspend operator fun invoke(id: Long): Result<Producto> {
        return try {
            val response = productoRepository.getProductoById(id)
            if (response.isSuccessful) {
                val producto = response.body()!!.toProducto()
                Result.success(producto)

            } else {
                Result.failure(Exception("Error al obtener el producto con id: ${response.code()}"))
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}