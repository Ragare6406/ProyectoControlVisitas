package pmdm.proyecto.controlvisitas.visita.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pmdm.proyecto.controlvisitas.visita.domain.GetVisitaFechaUseCase
import pmdm.proyecto.controlvisitas.visita.domain.PutVisitaUseCase
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import javax.inject.Inject

@HiltViewModel
class VisitaViewModel @Inject constructor(
    private val getVisitaFechaUseCase: GetVisitaFechaUseCase,
    private val putVisitaUseCase: PutVisitaUseCase,

    ) : ViewModel() {

    private val _visitas = MutableStateFlow<List<Visita>>(emptyList())
    val visitas: MutableStateFlow<List<Visita>> get() = _visitas

    private val _fecha = MutableStateFlow<String>("")
    val fecha: MutableStateFlow<String> get() = _fecha

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    fun cargarVisitasByFecha(fecha: String) {
        viewModelScope.launch {
            try {
                val result = getVisitaFechaUseCase(fecha)
                result.fold(
                    onSuccess = { visitas -> _visitas.value = visitas },
                    onFailure = { error -> _message.value = error.message }
                )

            } catch (e: Exception) {
                _message.value = e.message
            }
        }
    }

}
