package coroutines.context

import coroutines.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.coroutineContext

/**
 * Reemplazar (sobreescribir, anular) elementos del contexto
 *
 * Cuando pasamos un elemento de contexto
 * como argumento para el parámetro context en una función builder (launch, async, etc) de corrutinas
 * (o a la función withContext)
 * estamos reemplazando este elemento para el contexto que se crea para la corrutina hija.
 *
 * Para reemplazar más de un elemento del contexto a la vez usamos el operador +
 * el cual está sobrecargado para su uso con los objetos CoroutineContext.
 *
 * Cada uno de los elementos del contexto se considera a su vez un contexto especializado (subclase).
 *
 * De modo que un dispatcher es un subtipo de contexto.
 *
 * En general un elemento de contexto es un objeto cuyo tipo es un subtipo de CoroutineContext
 * que se puede combinar con otros Elementos (CoroutineContext) mediante el operador +
 * que cuando se aplica genera un CoroutineContext resultado de la combinación.
 */

/**
 * Por ejemplo,
 * iniciar una corrutina
 * - con el builder runBlocking
 * - en el dispatcher IO
 * - con nombre Coolroutine
 */

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */

private suspend fun introspect() {
    /**
     * Se puede usar directamente la propiedad coroutineContext en una función de suspensión
     * (pero en algunos casos puede ser ambigua)
     * -- Esta propiedad realmente no está definida mediante código Kotlin,
     * sino que es manejada por el compilador --
     */
    //log(coroutineContext)
    /**
     * Se recomienda el uso de la función en lugar de la propiedad
     */
    log(currentCoroutineContext())
}

/**
 * El dispatcher BlockingEventLoop se reemplaza por el Dispatcher.IO
 * El nombre coroutine se reemplaza por el de Coolroutine
 * El Job se mantiene en BlockingCoroutine
 */
fun main() {
    runBlocking(Dispatchers.IO + CoroutineName("Coolroutine")) {
        introspect()
    }
}