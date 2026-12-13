package flows.hot

import coroutines.log
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

fun querySensor() = (-10..30).random()

suspend fun FlowCollector<Int>.emitTemperature() {
    emit(_root_ide_package_.flows.hot.querySensor())
    delay(500.milliseconds)
}

fun getTemperatures() = flow {
    while (currentCoroutineContext().isActive) {
        //emitTemperature()
        log("Emitiendo temperatura...")
        emit(_root_ide_package_.flows.hot.querySensor())
        delay(500.milliseconds)
    }
}

@JvmInline
value class Celsius(val temperature: Double) {
    fun toFahrenheit(): flows.hot.Fahrenheit {
        return _root_ide_package_.flows.hot.Fahrenheit(temperature * 9.0 / 5.0 + 32.0)
    }
}

@JvmInline
value class Fahrenheit(val temperature: Double)

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */
fun main() {
    val temperatures = _root_ide_package_.flows.hot.getTemperatures()

    runBlocking {

        launch {
            temperatures.collect {
                log("$it celsius")
            }
        }

        launch {
            temperatures.collect {
                val fahrenheit = _root_ide_package_.flows.hot.Celsius(it.toDouble()).toFahrenheit()
                log("$it celsius - ${fahrenheit.temperature} fahrenheit")
            }
        }

        delay(4.seconds)
        coroutineContext.cancelChildren()
    }
}
