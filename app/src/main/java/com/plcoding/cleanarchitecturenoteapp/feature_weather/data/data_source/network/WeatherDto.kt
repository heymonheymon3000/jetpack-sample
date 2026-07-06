package com.plcoding.cleanarchitecturenoteapp.feature_weather.data.data_source.network

import com.squareup.moshi.Json

data class WeatherDto(
    @Json(name = "hourly")
    val weatherData: WeatherDataDto
)
