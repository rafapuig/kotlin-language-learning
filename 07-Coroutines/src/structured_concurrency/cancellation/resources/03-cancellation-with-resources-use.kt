package coroutines.structured_concurrency.cancellation.resources

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds


fun main() = runBlocking {

    val dbTask = launch {
        FakeDataBaseConnection().use {

            delay(500.milliseconds)
            it.write("Me encantan las corrutinas!")
            /**
             * No es necesario llamar a close
             * se llama automáticamente al finalizar el bloque o
             * si hay una excepción / cancelación
             */
            //it.close()
        }
    }

    // Esperamos 200 milisegundos (y damos paso a que se ejecute la corrutina lanzada (dbTask)
    delay(200.milliseconds)
    /**
     * A los 200 ms cancelamos la corrutina, a la que le quedaran 300 ms
     * para retomar la ejecución, ya que fue suspendida durante 500 ms
     * Ahora también se ejecuta db.close() puesto que usa el objeto db con la función use
     */
    dbTask.cancel()

    log("Ya no hay fuga (leak) del recurso")
}
