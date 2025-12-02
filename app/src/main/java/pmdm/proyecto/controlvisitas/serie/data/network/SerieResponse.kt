package pmdm.proyecto.controlvisitas.serie.data.network

import com.google.gson.annotations.SerializedName
import pmdm.proyecto.controlvisitas.producto.data.network.ProductoResponse
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class SerieResponse(
    @SerializedName("id")
    val idSerie: Long?,
    val num_serie: String,
    val fecha_instalacion: String ?= null,
    val fecha_vencimiento: String? = null,
    val fin_contrato: String ?= null,

    val producto: ProductoResponse? = null   // <-- FALTABA
){
    fun toSerie(): Serie {
        return Serie(
            idSerie = idSerie, num_serie=num_serie,
            fecha_instalacion=fecha_instalacion?.let { formatDate(fecha_instalacion) },
            fecha_vencimiento=fecha_vencimiento?.let { formatDate(fecha_vencimiento)  },
            fin_contrato=fin_contrato?.let { formatDate(fin_contrato) },
            producto = producto?.toProducto()
        )
    }

    fun formatDate(fecha:String): String{
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val formatterES = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val date = LocalDate.parse(fecha, formatter)
        return date.format(formatterES)
    }
}
