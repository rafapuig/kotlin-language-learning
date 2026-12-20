package hot.state.cold_to_state

import coroutines.log
import hot.shared.cold_to_share.Celsius
import hot.shared.cold_to_share.temperaturesFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */

fun main() = runBlocking {//#1

    /**
     * Creamos un scope donde recolectar el cold flow distinto
     * al de la corrutina creado por runBlocking
     * para luego poder cancelarlo cuando
     * se hayan realizado las 6 lecturas
     */
    val scope = CoroutineScope(coroutineContext + SupervisorJob()) //#2

    val temperatureState = temperaturesFlow.stateIn(scope)

    repeat(6) {
        // Leemos el valor del estado
        val temperature = temperatureState.value

        // Lo consumimos
        val celsius = Celsius(temperature.toDouble())
        log("Temperatura: $celsius")

        // Esperamos 250 milisegundos para realizar la siguiente lectura
        delay(250.milliseconds)
    }

    /** Ya podemos parar el state flow que está emitiendo en su propio scope */
    scope.cancel()
}

