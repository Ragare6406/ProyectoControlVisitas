package pmdm.proyecto.controlvisitas.cliente.domain

import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import javax.inject.Inject

class AddVisitaClienteUseCase @Inject constructor(private val clienteRepository: ClienteRepository) {
    suspend operator fun invoke(idCliente: Long, visita: Visita): Result<Boolean> {
        return try {
            val response = clienteRepository.addVisitaToCliente(idCliente, visita)
            if (response.isSuccessful) {
                Result.success(true)
            } else
                Result.failure(Exception("Error al agregar la visita al cliente: ${response.code()}"))
        } catch (e: Exception) {
            Result.failure(e)

        }
    }
}