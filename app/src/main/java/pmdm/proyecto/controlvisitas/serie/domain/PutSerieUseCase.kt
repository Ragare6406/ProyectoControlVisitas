package pmdm.proyecto.controlvisitas.serie.domain


import pmdm.proyecto.controlvisitas.serie.data.SerieRepository
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import javax.inject.Inject

class PutSerieUseCase @Inject constructor(private val serieRepository: SerieRepository) {
    suspend operator fun invoke(id: Long, serie: Serie): Result<Serie> {
        return try {
            val response = serieRepository.updateSerie(id, serie)
            if (response.isSuccessful) {
                response.body()?.let { clienteResponse ->
                    Result.success(clienteResponse.toSerie())
                } ?: Result.failure(Exception("El cuerpo de la respuesta es nulo"))
            } else {
                Result.failure(Exception("Error al actualizar la serie: ${response.code()}"))

            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
