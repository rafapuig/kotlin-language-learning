package operations.intermediate

import coroutines.log
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import operations.readTemperature
import operations.temperatureFlow
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Operador [conflate]
 *
 * Se usa este operador cuando queremos ignorar valor intermedios
 */

private fun readTemperatures() = flow {
    while (currentCoroutineContext().isActive) {
        delay(300.milliseconds)
        emit(readTemperature())
    }
}

fun main() = runBlocking {

    //val temperatures = readTemperatures()

    val job = launch {
        temperatureFlow
            .onStart { log("Comenzando a leer temperaturas del sensor...") }
            .onEach { log("🔎 Lectura $it ºC desde el sensor") }
            // Los elementos intermedios emitidos por el upstream flow
            // mientras el recolector está ocupado son descartados
            .conflate()
            // Equivale a:
            //.buffer(capacity = 0, onBufferOverflow = BufferOverflow.DROP_OLDEST)
            //.buffer(capacity = Channel.CONFLATED)
            //.buffer(capacity = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)
            .collect {
                log("🌡️ Temperatura de ${it}ºC recolectada")
                delay(1.seconds)
            }
    }

    delay(3.seconds)
    coroutineContext.cancelChildren()
}