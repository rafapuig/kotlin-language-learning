package coroutines.dispatchers

import coroutines.log
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.newSingleThreadContext
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withContext
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext
import kotlin.math.PI
import kotlin.time.Duration.Companion.milliseconds

/**
 * Función withContext
 *
 * En lugar de cambiar el dispatcher para la corrutina completa
 * podemos ser más precisos al referirnos donde queremos que se ejecute
 * alguna parte específica de una corrutina
 * mediante el uso de la función `withContext`
 */

/**
 * La función withContext
 * Permite cambiar el dispatcher dentro de una corrutina
 */

/**
 * En este ejemplo lanzamos una corrutina que realiza una tarea en background
 * que podría suspenderse.
 * Cuando el resultado esté disponible, le decimos a la corrutina
 * que cambie al hilo de la UI mediante Dispatchers.Main
 * y realice una hipotética operación específica de la UI.
 */

/**
 * Realiza un cálculo que cuesta bastante tiempo en completarse
 * y obtener el resultado
 * (Operación que querremos realizar en paralelo en otro hilo distinto al de la UI)
 */
suspend fun performBackgroundOperation(): Double {
    delay(1000.milliseconds)
    return PI
}

/**
 * Actualizar la UI,
 * (imaginemos que println sea una operación que solamente se puede realizar
 * en el hilo donde corre la UI)
 */
fun updateUI(value: Double) {
    log("Resultado: $value")
}

private val CoroutineContext.dispatcher
    get() = this[ContinuationInterceptor] as CoroutineDispatcher


@OptIn(DelicateCoroutinesApi::class, ExperimentalCoroutinesApi::class)
fun main() {
    runBlocking {

        log("Realizar un calculo y mostrar el resultado mediante el hilo de la UI")

        /**
         * Crear un Dispatcher Main para testeo con programas de Consola
         */
        //val mainThreadDispatcher = newSingleThreadContext("Main")
        /**
         * coroutineContext es una propiedad del receptor de la lambda (CoroutineScope)
         * de tipo CoroutineContext,
         * por tanto, obtenemos el dispatcher del contexto de la corrutina creada mediante runBlocking
         */
        val mainThreadDispatcher = coroutineContext.dispatcher
        Dispatchers.setMain(mainThreadDispatcher)

        launch(Dispatchers.Default) {

            val result = performBackgroundOperation()
            /**
             * El dispatcher Main es proporcionado por la dependencia
             * kotlinx-coroutines-android u otras
             * No está implementada en kotlinx-coroutines-core
             */
            withContext(Dispatchers.Main) {
                updateUI(result)
            }
        }
    }
}
