package hot.state.cold_to_state

import coroutines.log
import hot.shared.cold_to_share.Celsius
import hot.shared.cold_to_share.temperaturesFlow
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */

fun main() = runBlocking {

    log("Creando e iniciando el state flow...")
    val temperatureState = temperaturesFlow.stateIn(this)

    launch {

        temperatureState.collect { temperature ->

            // Lo consumimos
            val celsius = Celsius(temperature.toDouble())
            val fahrenheit = celsius.toFahrenheit()
            log("Temperatura actual: $celsius -> $fahrenheit")

            // Esperamos 500 milisegundos para realizar la siguiente lectura
            delay(500.milliseconds)
        }
    }

    delay(3.seconds)

    log("Cancelando la recolección de temperaturas y la emisión del state flow")
    coroutineContext.cancelChildren() // para parar job y el state flow
}

