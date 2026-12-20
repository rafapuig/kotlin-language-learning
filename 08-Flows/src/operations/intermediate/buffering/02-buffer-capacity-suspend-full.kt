package operations.intermediate.buffering

import coroutines.log
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.runBlocking

/**
 * Operador buffer
 *
 * Introduce un buffer en el cual se pueden emitir elementos
 * mientras el downstream flow está ocupado
 * procesando los elementos previamente emitidos.
 *
 * Esto permite desacoplar las fases de la cadena de operaciones
 * que procesan un flow.
 *
 * Con un buffer de capacidad 1
 *
 * Veremos que:
 * - el primer ID se emite y lo recibe el consumidor porque está desocupado.
 *
 * - el segundo ID se emite
 * porque aunque el consumidor todavía no ha acabado de obtener el perfil
 * este ID va al buffer, con capacidad 1, que todavía no está lleno.
 *
 * - el tercer ID ya no se puede emitir
 * porque no hay donde pasarlo (consumidor ocupado y buffer lleno)
 * y, por tanto, la corrutina se suspende.
 *
 */

fun main() = runBlocking {

    getAllUserIds()
        .onStart {
            log("Obteniendo perfiles de usuarios...")
        }
        .buffer(
            1,
            //onBufferOverflow = BufferOverflow.SUSPEND
            //onBufferOverflow = BufferOverflow.DROP_OLDEST
        )
        .map { userId ->
            getProfileFromNetwork(userId)
        }
        .collect { profile ->
            log("$profile obtenido !")
        }
}
