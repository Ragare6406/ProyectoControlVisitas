package pmdm.proyecto.controlvisitas.serie.ui.model

import pmdm.proyecto.controlvisitas.producto.ui.model.Producto
import pmdm.proyecto.controlvisitas.serie.data.network.SerieResponse
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class Serie(
    val idSerie: Long?,
    val num_serie: String,
    val fecha_instalacion: String? = null,
    val fecha_vencimiento: String? = null,
    val fin_contrato: String? = null,

    val producto: Producto? = null,

    val productoId: Long? = null,
    val clienteId: Long? = null
){
    fun toSerieResponse(): SerieResponse {
        return SerieResponse(
            idSerie = idSerie, num_serie=num_serie,
            fecha_instalacion=fecha_instalacion?.let { formatDate(fecha_instalacion) },
            fecha_vencimiento=fecha_vencimiento?.let { formatDate(fecha_vencimiento)  },
            fin_contrato=fin_contrato?.let { formatDate(fin_contrato) })
    }

    fun formatDate(fecha:String): String{
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val formatterES = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val date = LocalDate.parse(fecha, formatterES)
        return date.format(formatter)
    }
}
