package pmdm.proyecto.controlvisitas.producto.domain


import pmdm.proyecto.controlvisitas.producto.data.repository.ProductoRepository
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import javax.inject.Inject

class AddProductoUseCase @Inject constructor(
    private val productoRepository: ProductoRepository
) {
    suspend operator fun invoke(producto: Producto): Result<Producto> {
        return try {
            val response = productoRepository.addProducto(producto)
            if (response.isSuccessful)
                Result.success(response.body()!!.toProducto())
            else
                Result.failure(Exception(response.errorBody().toString()))
        } catch (e: Exception) {
            Result.failure(e)

        }
    }
}