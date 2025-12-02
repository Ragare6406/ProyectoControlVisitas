package pmdm.proyecto.controlvisitas.cliente.domain

import javax.inject.Inject
import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente

class AddClienteUseCase @Inject constructor(
    private val clienteRepository: ClienteRepository
) {
    suspend operator fun invoke(cliente: Cliente): Result<Cliente> {
        return try {
            val response = clienteRepository.addCliente(cliente)
            if (response.isSuccessful)
                Result.success(response.body()!!.toCliente())
            else
                Result.failure(Exception(response.errorBody().toString()))
        } catch (e: Exception) {
            Result.failure(e)

        }
    }
}