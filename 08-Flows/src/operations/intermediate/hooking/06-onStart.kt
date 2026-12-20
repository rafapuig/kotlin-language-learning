package operations.intermediate.hooking

import coroutines.log
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.runBlocking
import operations.temperatureFlow

fun main() = runBlocking {

    temperatureFlow
        .onStart {
            log("Empezando a recolectar temperaturas...")
            emit(1000)
        }
        .take(5)
        .collect { temperature ->
            log("${temperature}ºC")
        }
}
