package operations.intermediate.concurrency

import coroutines.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.ContinuationInterceptor

/**
 * Operador [flowOn]
 *
 * Permite cambiar el contexto de la corrutina donde se ejecuta
 *
 * Cuando un operador aplicado a un flow
 * necesita trabajar con el hilo de la UI
 * o usa IO bloqueante
 * se aplican las mismas consideraciones que con las corrutinas.
 *
 * El contexto de una corrutina
 * decide donde se ejecuta la lógica de un flow.
 *
 * Por defecto,
 * la el proceso de recolección ocurre en el contexto
 * donde se invoca al metodo collect del flow.
 *
 * En flow podemos construir un pipeline de procesamiento de datos
 * que puede llegar a ser bastante complejo.
 * Podemos desear que algunas partes del pipeline
 * se ejecuten en un dispatcher distinto
 * o en un contexto de corrutina diferente.
 *
 * El operador flowOn, como la función withContext,
 * permite cambiar el contexto de la corrutina.
 */

suspend fun getDispatcher() =
    currentCoroutineContext()[ContinuationInterceptor]



fun main() = runBlocking {

    flowOf(1)
        // Se ejecuta con Dipatchers.Default
        .onEach { log("A: Dispatcher --> ${getDispatcher()}") }
        // Cambiamos en contexto del upstream flow a Dispatchers.Default
        .flowOn(Dispatchers.Default)
        // Se ejecuta con Dipatchers.IO
        .onEach { log("B: Dispatcher -->  ${currentCoroutineContext()[ContinuationInterceptor]}") }
        // Cambiamos en contexto del upstream flow Dispatchers.IO
        .flowOn(Dispatchers.IO)
        // Se ejecuta en el mismo contexto que collect
        .onEach { log("C: Dispatcher -->  ${currentCoroutineContext()[ContinuationInterceptor]}") }
        // collect se llama en el contexto de runBlocking
        .collect {
            // Se ejecuta en el mismo contexto que collect
            log("Recibido: $it : Dispatcher -->  ${getDispatcher()}")
        }
}
