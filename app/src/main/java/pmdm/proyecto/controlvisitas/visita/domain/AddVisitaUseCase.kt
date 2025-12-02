package pmdm.proyecto.controlvisitas.visita.domain

import androidx.compose.ui.unit.Velocity
import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.visita.data.VisitaRepository
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import javax.inject.Inject

//class AddVisitaUseCase @Inject constructor(
//    private val visitaRepository: VisitaRepository,
//    private val clienteRepository: ClienteRepository
//) {
//    suspend operator fun invoke(visita: Visita): Result<Visita> {
//        return try {
//            val response = visitaRepository.createVisita(visita)
//            if (response.isSuccessful)
//                Result.success(response.body()!!.toVisita())
//            else
//                Result.failure(Exception(response.errorBody().toString()))
//        } catch (e: Exception) {
//            Result.failure(e)
//
//        }
//    }
//}