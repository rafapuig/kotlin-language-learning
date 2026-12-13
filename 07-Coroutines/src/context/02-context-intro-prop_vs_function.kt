package coroutines.context.intro2

import coroutines.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.runBlocking

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */

/**
 * Si hacemos una función de extension para la clase CoroutineScope entonces...
 * Se puede acceder también a la propiedad coroutineContext,
 * pero esta dará la información del contexto del objeto receptor con el que se ha realizado la llamada
 * mientras que currentCoroutineContext() nos da info del contexto de la corrutina que ha efectuado la llamada
 */
suspend fun CoroutineScope.introspect() {
    // Devuelve el contexto del objeto CoroutineScope receptor
    log("Propiedad: $coroutineContext")

    // Devuelve el contexto del objeto CoroutineScope llamador de la función
    log("Función:   ${currentCoroutineContext()}")
}

fun main() {
    runBlocking(CoroutineName("Llamador")) {

        // Aquí llamador y receptor serán el mismo contexto
        this.introspect()

        // Aquí el receptor es un nuevo CoroutineScope
        CoroutineScope(CoroutineName("Receptor")).introspect()
    }
}