package operations.intermediate.buffering

import coroutines.log
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.runBlocking

/**
 * Mediante el parámetro [onBufferOverflow] de [buffer]
 * podemos indicar que el productor no se suspenda, sino
 * que siga emitiendo aunque el buffer este lleno,
 * lo que hará cuando se quede sin espacio el eliminar
 * el elemento del buffer
 * más antiguo BufferOverflow.DROP_OLDEST
 * o más reciente BufferOverflow.DROP_LATEST
 *
 * Para ello, el buffer debe tener al menos capacidad de 1
 */

fun main() = runBlocking {

    getAllUserIds()
        .onStart {
            log("Obteniendo perfiles de usuarios...")
        }
        .buffer(
            1,
            onBufferOverflow = BufferOverflow.DROP_OLDEST
        )
        .map { userId ->
            getProfileFromNetwork(userId)
        }
        .collect { profile ->
            log("$profile obtenido !")
        }
}
