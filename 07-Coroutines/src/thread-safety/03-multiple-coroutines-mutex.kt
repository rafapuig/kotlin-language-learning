package coroutines.`thread-safety`

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.time.Duration.Companion.seconds

/**
 * Shared mutable state and concurrency
 * https://kotlinlang.org/docs/shared-mutable-state-and-concurrency.html
 */

fun main() {
    runBlocking {
        /**
         * El mutex permite asegurar que la sección crítica del código
         * solamente la estará ejecutando una corrutina en un momento dado del tiempo
         */
        val mutex = Mutex() // FIFO Primero en llegar primero en ser servido
        var x = 0
        repeat(10_000) {
            launch(Dispatchers.Default) {
                mutex.withLock {
                    x++
                }
            }
        }
        delay(1.seconds)
        println(x)
    }
}