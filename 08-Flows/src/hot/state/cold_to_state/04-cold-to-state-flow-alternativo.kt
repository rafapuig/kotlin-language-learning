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

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */

fun main() = runBlocking {

    val temperatureState = temperaturesFlow.stateIn(this)

    val job = launch {

        repeat(3) {
            // Leemos el valor del estado
            val temperature = temperatureState.value

            // Lo consumimos
            val celsius = Celsius(temperature.toDouble())
            log("Temperatura: $celsius")

            // Esperamos 500 milisegundos para realizar la siguiente lectura
            delay(500.milliseconds)
        }
    }

    job.join()
    coroutineContext.cancelChildren()
}

