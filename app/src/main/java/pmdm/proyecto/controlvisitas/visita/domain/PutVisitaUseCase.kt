package pmdm.proyecto.controlvisitas.visita.domain

import pmdm.proyecto.controlvisitas.visita.data.VisitaRepository
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import javax.inject.Inject

class PutVisitaUseCase @Inject constructor(private val visitaRepository: VisitaRepository) {
    suspend operator fun invoke(id: Long, visita: Visita): Result<Visita> {
        return try {
            val response = visitaRepository.updateVisita(id, visita)
            if (response.isSuccessful) {
                Result.success(visita)
            } else {
                Result.failure(Exception("Error al actualizar la visita: ${response.errorBody()?.string()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}