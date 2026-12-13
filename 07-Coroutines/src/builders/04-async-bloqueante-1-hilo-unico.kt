package coroutines.builders

import coroutines.log
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking

/**
 * Awaitable computations
 * Cálculos a los que se puede esperar por el resultado
 *
 * En este caso la función que realiza el cálculo es bloqueante no suspendedora
 */

private fun slowlyAddNumbers(a: Int, b: Int): Int {
    log("Esperado un rato antes de calcular $a + $b ...")
    // Ahora el hilo en que se esté ejecutando esta función queda bloqueado !!!
    Thread.sleep(100L * a)
    return a + b
}

/**
 * El cálculo de 2 + 2 tarda 200 ms
 * El cálculo de 4 + 4 tarda 400 ms
 * Pero el tiempo total que tarda el programa ahora SI es 600 ms
 * porque ambos cálculos se ejecutan de manera concurrente,
 * pero en el MISMO hilo
 * la función slowlyAddNumbers bloquea el hilo y no le deja hacer otra cosa durante el tiempo de cálculo
 * por eso la corrutina que calcula 4 + 4 no puede comenzar, porque la que calcula 2+2 no se ha suspendido
 * en lugar de eso ha bloqueado el mismo hilo en que se ejecuta 4+4
 */
fun main(): Unit = runBlocking {
    log("Comenzando la computación asíncrona...")

    val firstDeferred = async { slowlyAddNumbers(2, 2) }
    val secondDeferred = async { slowlyAddNumbers(4, 4) }

    log("Esperando a que estén disponibles los valores diferidos")
    val firstResult = firstDeferred.await()
    log("El primer resultado esta disponible: $firstResult")

    val secondResult = secondDeferred.await()
    log("El segundo resultado esta disponible: $secondResult")
}