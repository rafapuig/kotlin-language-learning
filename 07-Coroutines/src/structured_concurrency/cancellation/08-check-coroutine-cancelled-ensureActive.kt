package coroutines.structured_concurrency.cancellation

import coroutines.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

/**
 * También podemos usar la función ensureActive()
 */

/**
 * Esta función mantiene ocupado al hilo ejecutor durante el tiempo indicado
 */
private fun blockingDelay(duration: Duration, action: () -> Unit) {
    val startTime = System.currentTimeMillis()
    while (System.currentTimeMillis() < startTime + duration.inWholeMilliseconds) {
        action()
    }
}

private suspend fun doCpuHeavyWork(): Int {
    log("Estoy trabajando!")
    var counter = 0

    blockingDelay(500.milliseconds) { counter++ }

    log("Trabajo terminado!")
    return counter
}

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */

fun main() = runBlocking {

    val job = launch(Dispatchers.Default) {

        repeat(5) {
            // Realizar un trabajo que no se puede suspender repetidamente
            doCpuHeavyWork() // Cada llamada individual se completa
            /**
             * La función `ensureActive` lanza una CancellationException
             * si la corrutina ya no está activa
             * lo cual cancela la corrutina de manera síncrona (en ese mismo instante)
             * ensureActive es un punto de verificación síncrono del
             * estado de una corrutina (no hace falta esperar a un punto de suspensión)
             */
            ensureActive()
            /**
             * Equivale a
             */
            /*if(!isActive) {
                throw CancellationException()
            }*/
        }
    }

    delay(600.milliseconds)
    log("Cancelando la corrutina hija...")
    job.cancel()
}
