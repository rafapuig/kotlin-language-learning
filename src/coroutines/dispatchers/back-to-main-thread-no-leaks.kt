package coroutines.dispatchers

import coroutines.log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.newSingleThreadContext
import kotlinx.coroutines.runBlocking

/**
 * En esta version evitamos fugas llamando a close
 */

@OptIn(DelicateCoroutinesApi::class, ExperimentalCoroutinesApi::class)
private val MainDispatcher = newSingleThreadContext("Main")


/**
 * Cuando usamos la función use (el try-with-resoruces de Java)
 * se llama automáticamente al metodo close del objeto receptor (MainDispatcher)
 * cuando se termina la ejecución del bloque
 */
@OptIn(ExperimentalCoroutinesApi::class)

fun main(): Unit = MainDispatcher.use { mainDispatcher ->

    runBlocking(mainDispatcher) {
        log("runBlocking: $coroutineContext")

        launch(Dispatchers.Default) {
            log("Hija: $coroutineContext")

            launch(mainDispatcher) {
                log("Nieta: $coroutineContext")
            }
        }
    }
    // Liberar el contexto para evitar fugas (explícitamente aquí)
    // Pero en realidad se ejecuta automáticamente por estar en la función use
    MainDispatcher.close()
}

