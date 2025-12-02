package pmdm.proyecto.controlvisitas.visita.data.network

import com.google.gson.annotations.SerializedName
import pmdm.proyecto.controlvisitas.visita.ui.model.Visita
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

data class VisitaResponse(
    @SerializedName("id")
    val id: Long?,
    @SerializedName("fecha")
    val fecha: String,
    val hora_llegada: String,
    val hora_salida: String,
    val observaciones: String?,
    val cliente: ClienteId
) {
    fun toVisita(): Visita {
        return Visita(
            fecha = formatDate(fecha),
            hora_llegada = formatHora(hora_llegada),
            hora_salida = formatHora(hora_salida),
            observaciones = observaciones,
            cliente = cliente
        )
    }
    data class ClienteId(
        val id: Long
    )
    fun formatDate(fecha: String): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val formatterES = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val date = LocalDate.parse(fecha, formatter)
        return date.format(formatterES)
    }

    fun formatHora(hora: String): String {
        val formatterHora = DateTimeFormatter.ofPattern("HH:mm")
        val formatterHoraES = DateTimeFormatter.ofPattern("HH:mm")
        val time = LocalTime.parse(hora, formatterHora)
        return time.format(formatterHoraES)
    }
}
