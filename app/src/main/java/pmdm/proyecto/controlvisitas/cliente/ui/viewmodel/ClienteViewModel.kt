package pmdm.proyecto.controlvisitas.cliente.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pmdm.proyecto.controlvisitas.cliente.domain.AddClienteUseCase
import pmdm.proyecto.controlvisitas.cliente.domain.AddSerieClienteUseCase
import pmdm.proyecto.controlvisitas.cliente.domain.AddVisitaClienteUseCase
import pmdm.proyecto.controlvisitas.cliente.domain.DeleteClienteUseCase
import pmdm.proyecto.controlvisitas.cliente.domain.DeleteVisitaClienteUseCase
import pmdm.proyecto.controlvisitas.cliente.domain.GetClienteIdUseCase
import pmdm.proyecto.controlvisitas.cliente.domain.GetClientesUseCase
import pmdm.proyecto.controlvisitas.cliente.domain.GetSeriesByClienteIdUseCase
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import javax.inject.Inject

@HiltViewModel
class ClienteViewModel @Inject constructor(
    private val getClientesUseCase: GetClientesUseCase,
    private val addSerieClienteUseCase: AddSerieClienteUseCase,
    private val addVisitaClienteUseCase: AddVisitaClienteUseCase,
    private val deleteClienteUseCase: DeleteClienteUseCase,
    private val deleteVisitaClienteUseCase: DeleteVisitaClienteUseCase,
    private val addClienteUseCase: AddClienteUseCase,
    private val getSeriesByClienteId: GetSeriesByClienteIdUseCase,
    private val getSeriesByClienteIdUseCase: GetSeriesByClienteIdUseCase,
    private val getClienteIdUseCase: GetClienteIdUseCase

) : ViewModel() {
    private val _clientes = MutableStateFlow<List<Cliente>>(emptyList())
    val clientes: StateFlow<List<Cliente>> = _clientes

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    private val _showDialog = MutableStateFlow<Boolean>(false)
    val showDialog: StateFlow<Boolean> = _showDialog

    //Botón para controlar si se visualizar la papelera
    private val _showPapelera = MutableStateFlow(false)
    val showPapelera: StateFlow<Boolean> = _showPapelera

    private val _clienteToDeleteId = MutableStateFlow<Long?>(null)

    private val _clienteSelected = MutableStateFlow<Cliente?>(null)
    val clienteSelected: StateFlow<Cliente?> = _clienteSelected

    private val _serieAsignada = MutableStateFlow<List<Serie>>(emptyList())
    val serieAsignada: StateFlow<List<Serie>> = _serieAsignada

    // Control de carga / error
    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _dialogMessage = MutableStateFlow<String?>(null)
    val dialogMessage: StateFlow<String?> = _dialogMessage

    private val _navigateBack = MutableStateFlow(false)
    val navigateBack: StateFlow<Boolean> = _navigateBack

    private val _clienteById = MutableStateFlow<Cliente?>(null)
    val clienteById = _clienteById.asStateFlow()

    private val _clientesMap = MutableStateFlow<Map<Long, Cliente>>(emptyMap())
    val clientesMap = _clientesMap.asStateFlow()


    var idClienteSelec: Long = 0L


    init {
        cargarClientes()
    }

    fun cargarClientes() {
        viewModelScope.launch {
            try {
                val result = getClientesUseCase()
                result.fold(
                    onSuccess = { clientes -> _clientes.value = clientes },
                    onFailure = { error -> _message.value = error.message }
                )
            } catch (e: Exception) {
                _message.value = e.message
            }
        }
    }

    fun fetchClienteById(id: Long): Cliente? {
        var cliente: Cliente? = null

        viewModelScope.launch {
            val result = getClienteIdUseCase(id)
            result.fold(
                onSuccess = { cli ->
                    cliente = cli
                    _clienteById.value = cli
                },
                onFailure = { error ->
                    _message.value = error.message
                }
            )
        }

        return cliente
    }

    fun getClienteById(idCliente: Long) {
        viewModelScope.launch {
            val result = getClienteIdUseCase(idCliente)
            result.fold(
                onSuccess = { cli ->
                    _clienteSelected.value = cli
                    _clientesMap.value = _clientesMap.value + (idCliente to cli)
                },
                onFailure = { error ->
                    _message.value = error.message
                }
            )
        }
    }


    fun clearMessage() {
        _message.value = null
    }

    fun asociarSerieConCliente(idCliente: Long, idSerie: Long) {
        viewModelScope.launch {
            try {
                val result = addSerieClienteUseCase(idCliente, idSerie)
                result.fold(
                    onSuccess = { exitoso ->
                        if (exitoso) {
                            _message.value = "Serie asociada con éxito"
                            // Una vez asociada, recargamos la lista para que se reflejen los cambios
                            cargarClientes()
                        } else {
                            _message.value = "Error al asociar la serie"
                        }
                    },
                    onFailure = { exception -> _message.value = exception.message }
                )
            } catch (e: Exception) {
                _message.value = e.message
            }
        }
    }

    fun crearVisitaCliente(idCliente: Long, visita: Visita) {
        viewModelScope.launch {
            try {
                val result = addVisitaClienteUseCase(idCliente, visita)
                result.fold(
                    onSuccess = { exitoso ->
                        if (exitoso) {
                            _message.value = "Visita asociada con éxito"
                            // Una vez asociada, recargamos la lista para que se reflejen los cambios
                            cargarClientes()
                        } else {
                            _message.value = "Error al asociar la visita"
                        }
                    },
                    onFailure = { exception -> _message.value = exception.message }
                )
            } catch (e: Exception) {
                _message.value = e.message
            }
        }
    }

    fun onEliminarClienteClicked(idCliente: Long) {
        _clienteToDeleteId.value = idCliente
        _dialogMessage.value = "¿Está seguro de que desea eliminar este cliente?"
        _showDialog.value = true
    }

    fun confirmEliminarCliente() {

        viewModelScope.launch {
            val idCliente = _clienteToDeleteId.value ?: return@launch
            try {
                val result = deleteClienteUseCase(idCliente)
                result.fold(
                    onSuccess = {
                        _message.value = "Cliente eliminado con éxito"
                        cargarClientes()
                    },
                    onFailure = { _message.value = it.message }
                )
            } finally {
                _showDialog.value = false
                _dialogMessage.value = ""
                _clienteToDeleteId.value = null
            }
        }
    }

    //Esta función la llamas si el usuario cancela el diálogo
    fun onDialogDismiss() {
        _showDialog.value = false
        _dialogMessage.value = ""
        _clienteToDeleteId.value = null
    }

    fun eliminarVisitaCliente(idCliente: Long, idVisita: Long) {
        viewModelScope.launch {
            try {
                val result = deleteVisitaClienteUseCase(idCliente, idVisita)
                result.fold(
                    onSuccess = { exitoso ->
                        if (exitoso) {
                            _message.value = "Visita eliminada con éxito"
                            cargarClientes()

                        } else {
                            _message.value = "Error al eliminar la visita"
                        }
                    },
                    onFailure = { exception -> _message.value = exception.message }
                )
            } catch (e: Exception) {
                _message.value = e.message
            }
        }
    }

    fun crearCliente(cliente: Cliente) {
        viewModelScope.launch {
            _loading.value = true
            try {
                val result = addClienteUseCase(cliente)
                result.fold(
                    onSuccess = {
                        _message.value = "Cliente creado con éxito"
                        cargarClientes()
                        _navigateBack.value = true   // <- AVISA A LA UI
                    },
                    onFailure = { exception -> _message.value = exception.message }
                )
            } catch (e: Exception) {
                _message.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    fun setCliente(cliente: Cliente) {
        _clienteSelected.value = cliente
    }

    // ---------------------------
    // Función solicitada:
    // Carga las series del cliente por su id y actualiza los flows
    // ---------------------------
    fun getSeriesByCliente(clienteId: Long?) {
        if (clienteId == null) {
            _error.value = "Cliente inválido"
            _serieAsignada.value = emptyList()
            return
        }

        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val result = getSeriesByClienteIdUseCase(clienteId)
                result.fold(
                    onSuccess = { lista ->
                        _serieAsignada.value = lista
                        _error.value = null
                    },
                    onFailure = { throwable ->
                        _serieAsignada.value = emptyList()
                        _error.value = throwable.message ?: "Error desconocido al obtener series"
                    }
                )
            } catch (e: Exception) {
                _serieAsignada.value = emptyList()
                _error.value = e.message ?: "Excepción al obtener series"
            } finally {
                _loading.value = false
            }
        }
    }

    private fun loadSeries(idCliente: Long?) {
        if (idCliente == null) return
        viewModelScope.launch {
            _loading.value = true
            val result = getSeriesByClienteId(idCliente)
            result.fold(
                onSuccess = { series ->
                    _serieAsignada.value = series
                    _error.value = null
                },
                onFailure = { error ->
                    _error.value = error.message

                })
            _loading.value = false
        }
    }

    fun resetNavigation() {
        _navigateBack.value = false
    }
}
