package pmdm.proyecto.controlvisitas.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import pmdm.proyecto.controlvisitas.cliente.data.network.ClienteClient
import pmdm.proyecto.controlvisitas.producto.data.network.ProductoClient
import pmdm.proyecto.controlvisitas.serie.data.network.SerieClient
import pmdm.proyecto.controlvisitas.visita.data.network.VisitaClient
import pmdm.proyecto.controlvisitas.utils.Constantes
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RetrofitModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constantes.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideClienteClient(retrofit: Retrofit): ClienteClient {
        return retrofit.create(ClienteClient::class.java)
    }

    @Provides
    @Singleton
    fun provideProductoClient(retrofit: Retrofit): ProductoClient {
        return retrofit.create(ProductoClient::class.java)
    }

    @Provides
    @Singleton
    fun provideVisitaClient(retrofit: Retrofit): VisitaClient {
        return retrofit.create(VisitaClient::class.java)
    }
    @Provides
    @Singleton
    fun provideSerieClient(retrofit: Retrofit): SerieClient {
        return retrofit.create(SerieClient::class.java)
    }

}