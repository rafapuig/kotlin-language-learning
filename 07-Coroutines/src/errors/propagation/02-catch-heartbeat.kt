package coroutines.errors.propagation

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * El comportamiento de cancelación de corrutinas hermanas y propagación
 * de la excepción hacia arriba en la jerarquía de corrutinas
 * solamente afecta a las excepciones lanzadas a traves de
 * las fronteras de las corrutinas al no haber sido capturadas
 * por la propia corrutina donde se produjeron.
 */

/**
 * La forma más fácil de evitar esto es no permitir que la excepción salga
 * de los límites de la corrutina mediante un try-catch confinado a
 * la corrutina hija (dentro del cuerpo de una función suspensora)
 */


fun main(): Unit = runBlocking {

    /**
     * Esta corrutina continúa imprimiendo latidos pasado un segundo,
     * aunque su hermana haya lanzado una excepción, puesto que ella misma
     * la controla dentro sus límites.
     */
    launch {
        try {
            while (true) {
                println("Latido!")
                delay(500.milliseconds)
            }
        } catch (e: Exception) {
            println("Latidos terminados: $e")
            throw e
        }
    }

    /**
     * Esta corrutina hermana controla ella misma la excepción
     */
    launch {
        try {
            delay(1.seconds)
            throw UnsupportedOperationException("Oh!")
        } catch (e: UnsupportedOperationException) {
            println("Controlada $e")
        }
    }
}