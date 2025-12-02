package pmdm.proyecto.controlvisitas.cliente.domain

import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import javax.inject.Inject


class GetClienteIdUseCase @Inject constructor(private val clienteRepository: ClienteRepository) {
    suspend operator fun invoke(id: Long): Result<Cliente> {
        return try {
            val response = clienteRepository.getCliente(id)
            if (response.isSuccessful) {
                val cliente = response.body()!!.toCliente()
                Result.success(cliente)

            } else {
                Result.failure(Exception("Error al obtener el cliente con id: ${response.code()}"))
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}