package com.plcoding.cleanarchitecturenoteapp.feature_weather.presentation.weather

import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.model.WeatherInfo

data class WeatherState(
    val weatherInfo: WeatherInfo? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
