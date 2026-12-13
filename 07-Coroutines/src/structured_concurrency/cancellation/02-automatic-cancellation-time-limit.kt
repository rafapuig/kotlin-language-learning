package coroutines.structured_concurrency.cancellation

import coroutines.log
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Cancelación automática pasado un tiempo limité
 *
 * Las funciones
 *
 * - `withTimeout`
 * - `withTimeoutOrNull`
 *
 * permiten aplicar restricciones de tiempo máximo que puede llevar un cálculo
 *
 * Si se excede el tiempo
 * - withTimeout lanza una excepción `TimeoutCancellationException`
 * - withTimeoutOrNull devuelve null
 */

/**
 * La función calculateSomething tarda 3 segundos en realizar el cálculo
 * y devolver el resultado
 */
suspend fun calculateSomething(): Int {
    delay(3.seconds)
    return 2 + 4
}

fun main() = runBlocking {

    // Vamos a calcular, pero con un límite de 0.5 segundos
    val quickResult = withTimeoutOrNull(500.milliseconds) {
        calculateSomething()
    }

    println("Resultado con prisa: $quickResult") //null


    // Ahora, vamos a darnos un tiempo límite de 5 segundos
    val slowResult = withTimeoutOrNull(5.seconds) {
        calculateSomething()
    }
    println("Resultado con tranquilidad: $slowResult")

    // Con la función withTimeOut si se supera el límite se produce una excepción
    try {
        // Con 0.5 segundos de tiempo límite no dará tiempo a terminar
        withTimeout(500.milliseconds) {
            val result = calculateSomething()
            println("Resultado: $result") // No se llegará a ejecutar porque se supera el tiempo
        }
        /**
         * Si no capturamos la excepción puede causar la cancelación de la corrutina que invoca a withTimeout
         */
    } catch (e: TimeoutCancellationException) {
        println("Se agotó el tiempo máximo!")
    }

    println("Hemos terminado")
}
