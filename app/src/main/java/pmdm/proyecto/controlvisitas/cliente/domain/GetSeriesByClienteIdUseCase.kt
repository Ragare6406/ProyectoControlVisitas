package pmdm.proyecto.controlvisitas.cliente.domain

import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import javax.inject.Inject


class GetSeriesByClienteIdUseCase @Inject constructor(
    private val clienteRepository: ClienteRepository
) {
    suspend operator fun invoke(id: Long): Result<List<Serie>>{
        return try {
            val response = clienteRepository.getSeriesByClienteId(id)
            if (!response.isSuccessful) {
                return Result.failure(Exception("Error al obtener el cliente: ${response.code()}"))
            }
            Result.success(response.body() ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}