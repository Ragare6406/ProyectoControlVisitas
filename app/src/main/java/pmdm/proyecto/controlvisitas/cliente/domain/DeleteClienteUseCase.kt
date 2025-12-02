package pmdm.proyecto.controlvisitas.cliente.domain

import javax.inject.Inject
import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente

class DeleteClienteUseCase @Inject constructor(
    private val clienteRepository: ClienteRepository
) {
    suspend operator fun invoke(id: Long): Result<Unit> {
        return try {
            val response = clienteRepository.deleteCliente(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al eliminar el cliente"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }

    }
}