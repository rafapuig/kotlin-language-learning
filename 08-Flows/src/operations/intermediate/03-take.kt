package operations.intermediate

import coroutines.log
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.runBlocking
import operations.temperatureFlow


fun main() = runBlocking {

    temperatureFlow
        .take(5)
        .collect { temperature ->
            log("${temperature.toString().padStart(2)}ºC")
        }

    log("Tarea de lectura terminada")
}
