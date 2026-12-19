package operations.intermediate.hooking

import coroutines.log
import operations.intermediate.getTemperatures
import operations.intermediate.readTemperature
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.cancellation.CancellationException

fun main() {
    val temperatures = getTemperatures()

    runBlocking {
        temperatures
            .onStart {
                log("Empezando a recolectar temperaturas")
                emit(100)
            }
            .take(5)
            .collect { temperature ->
                log("${temperature}ºC")
            }
    }
}