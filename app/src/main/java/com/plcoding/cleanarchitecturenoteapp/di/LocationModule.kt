package com.plcoding.cleanarchitecturenoteapp.di


import com.plcoding.cleanarchitecturenoteapp.feature_weather.data.data_source.location.DefaultLocationTracker
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.location.LocationTracker
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class LocationModule {

    @Binds
    @Singleton
    abstract fun bindLocationTracker(defaultLocationTracker: DefaultLocationTracker): LocationTracker
}