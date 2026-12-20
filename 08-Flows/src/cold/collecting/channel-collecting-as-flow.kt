package cold.collecting

import coroutines.log
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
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

    channel.receiveAsFlow().collect {
        log("Recibido: $it") // equivaldría a log("Recibido: ${channel.receive()}") en un bucle
    }

    log("Completado!")
}
