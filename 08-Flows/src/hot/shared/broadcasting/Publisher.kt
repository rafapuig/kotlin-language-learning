package hot.shared.broadcasting

import coroutines.log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.random.Random
import kotlin.random.nextInt
import kotlin.time.Duration.Companion.milliseconds

class Publisher {
    /**
     * Para emitir valores de tipo T necesitamos una referencia a un objeto de tipo
     * MutableSharedFlow<T>
     * La podemos obtener mediante la función factoría MutableSharedFlow
     */
    private val _messageFlow = MutableSharedFlow<Int>()
    val messageFlow = _messageFlow.asSharedFlow() // Vista de solo lectura


    suspend fun broadcastRandomNumber() {
        delay(500.milliseconds)
        val number = Random.nextInt(0..10)
        log("Emitiendo $number")
        _messageFlow.emit(number) //difunde el número aleatorio
    }

    /**
     * Como las emisiones suceden independientemente de que haya subscriptores
     * tenemos que iniciar la corrutina que realiza las emisiones
     */
    fun CoroutineScope.beginBroadcasting() = this.launch {
        while (this@launch.isActive) {
            this@Publisher.broadcastRandomNumber()
        }
    }

    fun beginBroadcastingX(scope: CoroutineScope) = scope.launch {
        while (isActive) {
            broadcastRandomNumber()
        }
    }

}