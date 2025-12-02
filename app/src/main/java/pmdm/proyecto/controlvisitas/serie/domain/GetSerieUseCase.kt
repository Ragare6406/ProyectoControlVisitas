package pmdm.proyecto.controlvisitas.serie.domain

import jakarta.inject.Inject

import pmdm.proyecto.controlvisitas.serie.data.SerieRepository
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie

class GetSerieUseCase  @Inject constructor(
    private val serieRepository: SerieRepository
) {
    suspend operator fun invoke(): Result<List<Serie>> {
        return try {
            val response = serieRepository.getSeries()
            if (response.isSuccessful)
                Result.success(response.body()!!.map { it.toSerie() })
            else
                Result.failure(Exception(response.errorBody().toString()))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}