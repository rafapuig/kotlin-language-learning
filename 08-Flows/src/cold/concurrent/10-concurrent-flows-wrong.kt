package cold.concurrent

import coroutines.log
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

/**
 * El código del flow y del recolector se ejecutan en la misma corrutina
 */

private suspend fun getRandomNumber(): Int {
    delay(500.milliseconds)
    return Random.nextInt(0, 10000)
}

/**
 * Un cold flow regular se ejecuta de manera secuencial
 * Este flow emite 10 números aleatorios secuencialmente
 */
private val randomNumbers = flow {
    coroutineScope {
        repeat(10) {
            launch {
                val number = getRandomNumber()
                // Si intentamos emitir un valor directamente desde otra corrutina
                // Error! Flow invariant is violated: Emission from another coroutine is detected
                emit(number)
            }
        }
    }
}

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */
fun main() = runBlocking {

    /**
     * Recolectamos el flow
     * Cada número tarda en generarse 500 milisegundos
     * Recolectar los 10 números tarda 5 segundos
     * porque cada llamada a [getRandomNumber] se ejecuta una tras otra
     */
    randomNumbers.collect {
        log(it)
    }
}
