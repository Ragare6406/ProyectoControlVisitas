package pmdm.proyecto.controlvisitas.cliente.domain

import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import javax.inject.Inject

class DeleteVisitaClienteUseCase @Inject constructor(private val clienteRepository: ClienteRepository) {
    suspend operator fun invoke(id: Long, idVisita: Long): Result<Boolean> {
        return try {
            val response = clienteRepository.deleteVisitaFromCliente(id, idVisita)
            if (response.isSuccessful) {
                Result.success(true)
            } else {
                Result.failure(Exception("Error al eliminar la visita del cliente"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}