package flows.hot.replay

import coroutines.log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random
import kotlin.random.nextInt
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

class Publisher {
    /**
     *
     * Para establecer una caché con los últimos valores emitidos
     * se usa el parámetro replay de la función factoría [MutableSharedFlow]
     */
    private val _messageFlow = MutableSharedFlow<Int>(replay = 5)
    val messageFlow = _messageFlow.asSharedFlow() // Vista de solo lectura


    suspend fun broadcastRandomNumber() {
        delay(500.milliseconds)
        val number = Random.nextInt(0..100)
        log("Emitiendo $number")
        _messageFlow.emit(number) //difunde el número aleatorio
    }

    /**
     * Como las emisiones suceden independientemente de que haya subscriptores
     * tenemos que iniciar la corrutina que realiza las emisiones
     */
    fun beginBroadcasting(scope: CoroutineScope) = scope.launch {
        log("Emitiendo...")
        while (isActive) {
            broadcastRandomNumber()
        }
    }

}


fun main() = runBlocking<Unit> {

    log("Creando el objeto emisor / difusor ...")

    val broadcaster = Publisher()

    /** Iniciamos la difusión */
    broadcaster.beginBroadcasting(this)

    /** Esperamos 3 segundos */
    delay(4.seconds) // Si ponemos 4 segundos se pierden 2 emisiones

    /** Nos ponemos a escuchar pasados los 3 segundos  */
    /**
     * Podremos recuperar hasta los últimos 5 valores emitidos antes de
     * iniciar la escucha
     */
    log("El receptor A empieza a escuchar la difusión")
    broadcaster.messageFlow.collect {
        log("A: Recolectado $it")
    }

}
