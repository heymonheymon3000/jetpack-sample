package com.plcoding.cleanarchitecturenoteapp.feature_weather.data.data_source.mappers

import android.os.Build
import androidx.annotation.RequiresApi
import com.plcoding.cleanarchitecturenoteapp.feature_weather.data.data_source.network.WeatherDataDto
import com.plcoding.cleanarchitecturenoteapp.feature_weather.data.data_source.network.WeatherDto
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.model.WeatherData
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.model.WeatherInfo
import com.plcoding.cleanarchitecturenoteapp.feature_weather.domain.model.WeatherType
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private data class IndexedWeatherData(
    val index: Int,
    val data: WeatherData
)

@RequiresApi(Build.VERSION_CODES.O)
fun WeatherDataDto.toWeatherDataMap(): Map<Int, List<WeatherData>> {
    //println(rotateFrom2(getDayOfWeek()))

    val weekList = rotateFrom2(getDayOfWeek())
    return time.mapIndexed { index, time ->
        val temperature = temperatures[index]
        val weatherCode = weatherCodes[index]
        val windSpeed = windSpeeds[index]
        val pressure = pressures[index]
        val humidity = humidities[index]

        IndexedWeatherData(
            index = index,
            data = WeatherData(
                time = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME),
                temperatureCelsius = temperature,
                pressure = pressure,
                windSpeed = windSpeed,
                humidity = humidity,
                weatherType = WeatherType.fromWMO(weatherCode)
            )
        )
    }.groupBy {
        it.index / 24
    }.mapValues { it ->
        it.value.map { it.data }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun WeatherDto.toWeatherInfo(): WeatherInfo {
    val weatherDataMap = weatherData.toWeatherDataMap()
    val now = LocalDateTime.now()
    val currentWeatherData = weatherDataMap[0]?.find {
        val hour = if(now.minute < 30) now.hour else now.hour + 1
        it.time.hour == hour
    }
    return WeatherInfo(
        weatherDataPerDay = weatherDataMap,
        currentWeatherData = currentWeatherData
    )
}

@RequiresApi(Build.VERSION_CODES.O)
fun getDayOfWeek(date: LocalDate = LocalDate.now()): DayOfWeek = date.dayOfWeek

fun allDaysOfWeek(): List<DayOfWeek> = DayOfWeek.entries

fun rotateFrom2(start: DayOfWeek): List<DayOfWeek> {
    val all = DayOfWeek.entries
    val startIdx = start.ordinal
    return List(7) { all[(startIdx + it) % 7] }
}