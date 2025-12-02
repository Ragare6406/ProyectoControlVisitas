package pmdm.proyecto.controlvisitas.cliente.domain

import android.util.Log
import jakarta.inject.Inject
import pmdm.proyecto.controlvisitas.cliente.data.ClienteRepository
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
//
//class GetClienteUseCase @Inject constructor(
//    private val clienteRepository: ClienteRepository
//) {
//    suspend operator fun invoke(): Result<List<Cliente>> {
//        return try {
//            val response = clienteRepository.getAllClientes()
//
//            Log.d("CLIENTES", "Código HTTP: ${response.code()}")
//            Log.d("CLIENTES", "Body: ${response.body()}")
//
//
//
//
//            if (response.isSuccessful)
//                Result.success(response.body()!!.map { it.toCliente() })
//            else
//                Result.failure(Exception(response.errorBody().toString()))
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//}