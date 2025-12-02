package pmdm.proyecto.controlvisitas.serie.domain


import pmdm.proyecto.controlvisitas.serie.data.SerieRepository
import javax.inject.Inject

class DeleteSerieUseCase @Inject constructor(
    private val serieRepository: SerieRepository
) {
    suspend operator fun invoke(id: Long): Result<Unit> {
        return try {
            val response = serieRepository.deleteSerie(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al eliminar la serie"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }

    }
}