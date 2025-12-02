package pmdm.proyecto.controlvisitas.cliente.domain

import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import javax.inject.Inject

class AddSerieClienteUseCase@Inject constructor(private val clienteRepository: ClienteRepository) {
    suspend operator fun invoke(idCliente: Long, idSerie: Long): Result<Boolean> {
        return try {
            val response = clienteRepository.addSerieToCliente(idCliente,idSerie)
            if (response.isSuccessful) {
                Result.success(true)
            } else
                Result.failure(Exception("Error al agregar la serie al cliente: ${response.code()}"))
        } catch (e: Exception) {
            Result.failure(e)

        }
    }
}