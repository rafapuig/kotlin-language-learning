package coroutines.structured_concurrency.cancellation.resources

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds


fun main() = runBlocking {

    val dbTask = launch {
        val db = FakeDataBaseConnection()
        try {
            delay(500.milliseconds)
            db.write("Me encantan las corrutinas!")
        } finally {
            /**
             * Asegurar que se ejecuta close() aunque se cancele la corrutina
             */
            db.close()
        }
    }

    // Esperamos 200 milisegundos (y damos paso a que se ejecute la corrutina lanzada (dbTask)
    delay(200.milliseconds)
    /**
     * A los 200 ms cancelamos la corrutina, que a la que le quedaran 300 ms
     * para retomar la ejecución, ya que fue suspendida durante 500 ms,
     * Ahora se ejecuta db.close() puesto que se hace en el bloque finally
     */
    dbTask.cancel()

    log("Ya no hay fuga (leak) del recurso")
}
