package com.plcoding.cleanarchitecturenoteapp.feature_weather.presentation.util

sealed class Screen(val route: String) {
    object WeatherScreen: Screen("weather_screen")
}
