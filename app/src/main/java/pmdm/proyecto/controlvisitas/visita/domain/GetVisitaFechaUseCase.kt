package pmdm.proyecto.controlvisitas.visita.domain

import pmdm.proyecto.controlvisitas.visita.data.VisitaRepository
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import javax.inject.Inject

class GetVisitaFechaUseCase @Inject constructor(private val visitaRepository: VisitaRepository) {
    suspend operator fun invoke(fecha: String): Result<List<Visita>> {
        return try {
            val response = visitaRepository.getVisitaByFecha(fecha)
            if (response.isSuccessful) {
                val visitas = response.body()?.map { it.toVisita() } ?: emptyList()
                Result.success(visitas)
            } else {
                Result.failure(Exception("Error al obtener las visitas: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}