package hot.shared.cold_to_share

import coroutines.log
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.isActive
import kotlin.time.Duration.Companion.milliseconds

fun querySensor() = (-10..30).random()

suspend fun FlowCollector<Int>.emitTemperature() {
    val temperature = querySensor()
    emit(temperature)
    delay(500.milliseconds)
}

val temperaturesFlow = flow {
    while (currentCoroutineContext().isActive) {
        //emitTemperature()
        val temperature = querySensor()
        log("Emitiendo temperatura: $temperature Celsius ...")
        emit(temperature)
        delay(500.milliseconds)
    }
}

@JvmInline
value class Celsius(val temperature: Double) {

    fun toFahrenheit() =
        Fahrenheit(temperature * 9.0 / 5.0 + 32.0)

    override fun toString(): String {
        return "$temperature Celsius"
    }

}


@JvmInline
value class Fahrenheit(val temperature: Double) {

    fun toCelsius(): Celsius =
        Celsius((temperature - 32.0) / 9.0 * 5.0)

    override fun toString(): String {
        return "$temperature Fahrenheit"
    }

}