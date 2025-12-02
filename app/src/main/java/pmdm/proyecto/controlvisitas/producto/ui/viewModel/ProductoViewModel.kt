package pmdm.proyecto.controlvisitas.producto.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pmdm.proyecto.controlvisitas.cliente.domain.AddSerieClienteUseCase
import pmdm.proyecto.controlvisitas.cliente.ui.model.Cliente
import pmdm.proyecto.controlvisitas.producto.domain.AddProductoUseCase
import pmdm.proyecto.controlvisitas.producto.domain.AddSerieProductoUseCase
import pmdm.proyecto.controlvisitas.producto.domain.DeleteProductoUseCase
import pmdm.proyecto.controlvisitas.producto.domain.GetProductoIdUseCase
import pmdm.proyecto.controlvisitas.producto.domain.GetProductoUseCase
import pmdm.proyecto.controlvisitas.producto.domain.PutProductoUseCase
import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import javax.inject.Inject


@HiltViewModel
class ProductoViewModel @Inject constructor(
    private val getProductoUseCase: GetProductoUseCase,
    private val addProductoUseCase: AddProductoUseCase,
    private val deleteProductoUseCase: DeleteProductoUseCase,
    private val putProductoUseCase: PutProductoUseCase,
    private val getProductoIdUseCase: GetProductoIdUseCase,
    private val addSerieProductoUseCase: AddSerieProductoUseCase,
    private val addSerieClienteUseCase: AddSerieClienteUseCase,

    ) : ViewModel() {
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: MutableStateFlow<List<Producto>> get() = _productos

    private val _producto = MutableStateFlow<Producto?>(null)
    val producto: MutableStateFlow<Producto?> get() = _producto


    private val _productoSelected = MutableStateFlow<Producto?>(null)
    val productoSelected: MutableStateFlow<Producto?> get() = _productoSelected

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    // Control de carga / error
    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _navigateBack = MutableStateFlow(false)
    val navigateBack: StateFlow<Boolean> = _navigateBack


    init {
        cargarProductos()
    }

    fun cargarProductos() {
        viewModelScope.launch {
            _loading.value = true
            val result = getProductoUseCase()
            result.fold(
                onSuccess = { producto -> _productos.value = producto },
                onFailure = { error -> _message.value = error.message }

            )
            _loading.value = false
        }
    }

    fun getProductoById(id: Long) {
        viewModelScope.launch {
            _loading.value = true  // ← Empieza a cargar
            val result = getProductoIdUseCase(id)
            result.fold(
                onSuccess = { prod -> _productoSelected.value = prod },
                onFailure = { e -> _message.value = e.message }
            )
            _loading.value = false  // ← Termina la carga
        }
    }

    fun crearProducto(producto: Producto) {
        viewModelScope.launch {
            _loading.value = true
            try {


                val result = addProductoUseCase(producto)
                result.fold(
                    onSuccess = {
                        _message.value = "Producto creado"
                        cargarProductos()
                        _navigateBack.value = true
                    },
                    onFailure = { _message.value = it.message }
                )
            } catch (e: Exception) {
                _message.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    fun actualizarProducto(id: Long, producto: Producto) {
        viewModelScope.launch {
            val result = putProductoUseCase(id, producto)
            result.fold(
                onSuccess = {
                    _message.value = "Producto actualizado"
                    cargarProductos()
                },
                onFailure = { _message.value = it.message }
            )
        }
    }

    fun eliminarProducto(id: Long) {
        viewModelScope.launch {
            val result = deleteProductoUseCase(id)
            result.fold(
                onSuccess = {
                    _message.value = "Producto eliminado"
                    cargarProductos()
                },
                onFailure = { _message.value = it.message }
            )
        }
    }

    fun resetNavigation() {
        _navigateBack.value = false
    }

    fun agregarSerie(productoId: Long, serie: Serie) {
        viewModelScope.launch {
            val result = addSerieProductoUseCase(productoId, serie)
            result.fold(
                onSuccess = { serieCreada ->
                    _message.value = "SerieCreada:${serieCreada.idSerie}"
//                    cargarProductos()
                },
                onFailure = { _message.value = it.message }
            )
        }
    }


}

