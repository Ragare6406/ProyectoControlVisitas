package pmdm.proyecto.controlvisitas.serie.data

import jakarta.inject.Inject
import pmdm.proyecto.controlvisitas.serie.data.network.SerieClient
import pmdm.proyecto.controlvisitas.serie.data.network.SerieResponse
import pmdm.proyecto.controlvisitas.serie.ui.model.Serie
import retrofit2.Response

class SerieRepository @Inject constructor(private val serieClient: SerieClient) {
    suspend fun getSeries(): Response<List<SerieResponse>> {
        return serieClient.getSeries()
    }
    suspend fun getSerieById(id: Long): Response<SerieResponse> {
        return serieClient.getSerieById(id)
    }
    suspend fun deleteSerie(id: Long): Response<Unit> {
        return serieClient.deleteSerie(id)
    }
    suspend fun updateSerie(id: Long, serie: Serie): Response<SerieResponse> {
        return serieClient.updateSerie(id, serie)
    }

}