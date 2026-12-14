package coroutines.builders

import coroutines.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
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
 * Pero el tiempo total que tarda el programa ahora vuelve a ser 400 ms
 * Ambos cálculos se ejecutan de manera concurrente,
 * y en DISTINTOS hilos
 * la función slowlyAddNumbers bloquea el hilo y no le deja hacer otra cosa durante el tiempo de cálculo,
 * pero la corrutina que calcula 4 + 4 puede comenzar,
 * porque aunque la que calcula 2+2 no se ha suspendido y ha bloqueado el hilo
 * la que calcula 4+4 se ejecuta en otro hilo distinto
 *
 * Esto se consigue especificando como se asigna la corrutina a crear un hilo
 * mediante los dispatchers de hilos
 */
fun main(): Unit = runBlocking(CoroutineName("principal")) {
    log("Comenzando la computación asíncrona...")

    /**
     * Con el dispatcher Default, un corrutina se asigna a uno de los hilos libres
     * disponibles que se crean por cada core de la CPU
     * Por tanto,2 + 2 y 4 + 4 se ejecutan en hilos diferentes
     * y van en paralelo
     */
    val firstDeferred = async(Dispatchers.Default + CoroutineName("2+2")) { slowlyAddNumbers(2, 2) }
    val secondDeferred = async(Dispatchers.Default + CoroutineName("4+4")) { slowlyAddNumbers(4, 4) }

    log("Esperando a que estén disponibles los valores diferidos")
    val firstResult = firstDeferred.await()
    log("El primer resultado esta disponible: $firstResult")

    val secondResult = secondDeferred.await()
    log("El segundo resultado esta disponible: $secondResult")
}