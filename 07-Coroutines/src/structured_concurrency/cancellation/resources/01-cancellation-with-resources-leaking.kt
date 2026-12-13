package coroutines.structured_concurrency.cancellation.resources

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds


fun main() = runBlocking {

    val dbTask = launch {
        val db = FakeDataBaseConnection()
        delay(500.milliseconds)
        db.write("Me encantan las corrutinas!")
        db.close() // No se ejecuta (se cancela la corrutina pasados 200 ms)
    }

    // Esperamos 200 milisegundos (y damos paso a que se ejecute la corrutina lanzada (dbTask)
    delay(200.milliseconds)
    /**
     * A los 200 ms cancelamos la corrutina, a la que le quedaran 300 ms
     * para retomar la ejecución, ya que fue suspendida durante 500 ms,
     * por tanto, no se ejecuta db.close() causando una fuga
     */
    dbTask.cancel()

    log("Acabo de fugar (leak) un recurso")
}
