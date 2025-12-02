package pmdm.proyecto.controlvisitas.producto.domain


import pmdm.proyecto.controlvisitas.producto.data.repository.ProductoRepository
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import javax.inject.Inject

class AddSerieProductoUseCase @Inject constructor(private val productoRepository: ProductoRepository) {
    suspend operator fun invoke(idProducto: Long, serie: Serie): Result<Serie> {
        return try {
            val response = productoRepository.addSerieToProducto(idProducto, serie)
            if (response.isSuccessful) {
                Result.success(response.body()!!.toSerie())
            } else {
                Result.failure(Exception("Error al agregar la serie al producto: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)

        }
    }
}