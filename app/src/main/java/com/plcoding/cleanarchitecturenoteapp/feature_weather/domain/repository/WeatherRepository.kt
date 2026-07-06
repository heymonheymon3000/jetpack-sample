package com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.repository

import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.model.WeatherInfo
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.util.Resource

interface WeatherRepository {
    suspend fun getWeatherData(lat: Double, long: Double): Resource<WeatherInfo>
}