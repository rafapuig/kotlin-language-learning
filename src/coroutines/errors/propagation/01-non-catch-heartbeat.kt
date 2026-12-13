package coroutines.errors.propagation

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Una corrutina padre cancela todas sus corrutinas hijas cuando una de sus hijas falla
 * (de manera predeterminada a no ser que use un Job de tipo [SupervisorJob][kotlinx.coroutines.SupervisorJob])
 *
 * Cuando se produce una excepción no controlada por una corrutina hija
 * se propaga a la corrutina padre
 * El padre hace lo siguiente:
 * - cancela todos sus corrutinas hijas (para evitar trabajo innecesario)
 * - completa su propia ejecución con la misma excepción
 * - la propaga hacia arriba en la jerarquía
 *
 * Comportamiento util para corrutinas agrupadas en el mismo scope
 * Cuando una falla se evita trabajo innecesario cancelando el resto de corrutinas
 * en el mismo scope.
 */

fun main(): Unit = runBlocking {
    /**
     * Por defecto todas funciones builder de corrutinas (incluido runBlocking)
     * crean una corrutina sin supervision,
     * por eso cuando una de las corrutinas hijas termina con una excepción no controlada
     * las otras corrutinas hijas son canceladas.
     **/

    /**
     * Esta primera corrutina hija actúa como un latido de corazón
     */
    launch {
        try {
            while (true) {
                println("Latido!")
                delay(500.milliseconds)
            }
        } catch (e: Exception) {
            /**
             * Si ocurre una excepción dentro de la corrutina
             * esta termina,
             * imprimiendo la excepción y relanzándola
             * (Termina capturando exactamente una JobCancellationException)
             */
            log("Latidos terminados: $e")
            throw e // Relanza la excepción
        }
    }

    /**
     * Esta segunda corrutina
     * lanza una excepción que no es controlada después de pasado un segundo
     * (termina con una excepción no controlada)
     */
    launch {
        delay(1.seconds)
        /**
         * En el momento en que una corrutina hermana lanza una excepción
         * la corrutina que "late" también se cancela
         */
        throw UnsupportedOperationException("Oh!")
    }
}