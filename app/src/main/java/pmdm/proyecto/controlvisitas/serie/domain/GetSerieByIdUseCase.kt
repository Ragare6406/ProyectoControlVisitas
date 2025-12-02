package pmdm.proyecto.controlvisitas.serie.domain


import pmdm.proyecto.controlvisitas.serie.data.SerieRepository
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import javax.inject.Inject

class GetSerieByIdUseCase @Inject constructor(private val serieRepository: SerieRepository) {
    suspend operator fun invoke(id: Long): Result<Serie> {
        return try {
            val response = serieRepository.getSerieById(id)
            if (response.isSuccessful) {
                val serie = response.body()!!.toSerie()
                Result.success(serie)

            } else {
                Result.failure(Exception("Error al obtener la serie con id: ${response.code()}"))
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}