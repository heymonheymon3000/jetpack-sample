package com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.use_case

import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.location.LocationTracker
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.model.WeatherInfo
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.repository.WeatherRepository
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.util.Resource

class GetWeather(
    private val repository: WeatherRepository,
    private val locationTracker: LocationTracker
) {
    suspend operator fun invoke(): Resource<WeatherInfo> {
        locationTracker.getCurrentLocation()?.let { location ->
            return repository.getWeatherData(location.latitude, location.longitude)
        }
        return Resource.Error(
            data = null,
            message = "Couldn't retrieve location. Make sure to grant permission and enable GPS."
        )
    }
}



//            when(val result = repository.getWeatherData(location.latitude, location.longitude)) {
//                is Resource.Success -> {
//                    state = state.copy(
//                        weatherInfo = result.data,
//                        isLoading = false,
//                        error = null
//                    )
//                }
//                is Resource.Error -> {
//                    state = state.copy(
//                        weatherInfo = null,
//                        isLoading = false,
//                        error = result.message
//                    )
//                }
//            }
//locationTracker.getCurrentLocation()?.let { location ->
//    when(val result = repository.getWeatherData(location.latitude, location.longitude)) {
//        is Resource.Success -> {
//            state = state.copy(
//                weatherInfo = result.data,
//                isLoading = false,
//                error = null
//            )
//        }
//        is Resource.Error -> {
//            state = state.copy(
//                weatherInfo = null,
//                isLoading = false,
//                error = result.message
//            )
//        }
//    }
//} ?: kotlin.run {
//    state = state.copy(
//        isLoading = false,
//        error = "Couldn't retrieve location. Make sure to grant permission and enable GPS."
//    )
//}