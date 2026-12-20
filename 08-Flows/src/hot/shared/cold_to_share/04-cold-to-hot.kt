package hot.shared.cold_to_share

import coroutines.log
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.seconds

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */
fun main() = runBlocking {

    launch {
        temperaturesFlow.collect { temperature ->
            val celsius = Celsius(temperature.toDouble())
            log("A: $celsius")
        }
    }

    launch {
        temperaturesFlow.collect { temperature ->
            val celsius = Celsius(temperature.toDouble())
            val fahrenheit = celsius.toFahrenheit()
            log("B: $celsius -> $fahrenheit")
        }
    }

    log("Esperando a que pasen 4 segundos...")
    delay(4.seconds)

    log("Cancelando las corrutinas hijas que están recolectando mediciones de temperatura...")
    coroutineContext.cancelChildren()

}

