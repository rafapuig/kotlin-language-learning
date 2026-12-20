package operations.intermediate.hooking

import coroutines.log
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.runBlocking
import operations.temperatureFlow

fun main() = runBlocking {

    temperatureFlow
        .onEach { log("Emitida la temperatura $it") }
        .take(5)
        .collect { temperature ->
            log("${temperature}ºC")
        }

}
