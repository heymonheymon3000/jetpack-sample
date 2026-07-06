package com.plcoding.cleanarchitecturenoteapp.di


import com.plcoding.cleanarchitecturenoteapp.feature_weather.data.respository.WeatherRepositoryImpl
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(
        weatherRepositoryImpl: WeatherRepositoryImpl
    ): WeatherRepository
}