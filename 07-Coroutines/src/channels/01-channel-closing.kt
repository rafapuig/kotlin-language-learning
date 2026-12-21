package coroutines.channels

import coroutines.log
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.consumeEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

private val channel = Channel<Int>()

fun main() = runBlocking {

    launch {
        (1..5).forEach { n ->
            val square = n * n
            log("Enviado: $square")
            channel.send(square)
        }
        channel.close() // Cierra para indicar que ya esta todo enviado
    }

    /**
     * El bucle for itera sobre el canal hasta que se cierre
     */
    for (number in channel) {
        log("Recibido $number")
    }

    log("Completado!")
}