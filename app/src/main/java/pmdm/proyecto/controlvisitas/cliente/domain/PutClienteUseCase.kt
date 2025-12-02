package pmdm.proyecto.controlvisitas.cliente.domain

import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import javax.inject.Inject

class PutClienteUseCase @Inject constructor(private val clienteRepository: ClienteRepository) {
    suspend operator fun invoke(id: Long, cliente: Cliente): Result<Cliente> {
        return try {
            val response = clienteRepository.updateCliente(id, cliente)
            if (response.isSuccessful) {
                response.body()?.let { clienteResponse ->
                    Result.success(clienteResponse.toCliente())
                } ?: Result.failure(Exception("El cuerpo de la respuesta es nulo"))
            } else {
                Result.failure(Exception("Error al actualizar el cliente: ${response.code()}"))

            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
