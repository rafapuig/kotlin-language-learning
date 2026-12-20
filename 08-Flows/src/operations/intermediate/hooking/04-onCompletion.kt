package operations.intermediate.hooking

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import operations.temperatureFlow
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.seconds

fun main() = runBlocking {

    val job = launch {
        temperatureFlow
            .take(5)
            /**
             * Para comprobar que las 5 lecturas se han completado sin error
             * Si ha habido un error el parámetro [Throwable] de la lambda será != null
             */
            .onCompletion { cause ->

                /**
                 * x?.let {a} ?: b Equivale a if(x!=null) a else b
                 */

                cause?.let {
                    /**
                     * Para saber si ha sido cancelado podemos comprobar
                     * si el tipo de la excepción es CancellationException
                     */
                    if (cause is CancellationException) {
                        println("El flow ha sido cancelado !!!")
                        // Conviene volver a relanzar la excepción de cancelación
                        // y no tragársela (swallow)
                        throw cause
                    }

                    /**
                     * Si era otro tipo de excepción lo tratamos como un error
                     */
                    log("Ha ocurrido un error $cause")

                } ?: log("Lecturas completadas")

            }
            .collect { temperature ->
                log("${temperature}ºC")
            }
    }

    delay(1.seconds)
    //job.cancel()

}
