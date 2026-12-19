package cold

import coroutines.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Como hemos dicho anteriormente
 * La función collect se suspende hasta que todos los elementos emitidos
 * por el flow han sido recolectados
 * y procesados (ejecutado el bloque pasado como argumento a collect)
 *
 * Un flow puede emitir infinitos elementos,
 * lo que podría dejar a la función collect suspendida indefinidamente.
 *
 * Para detener la recolección de elementos del flow
 * antes de que todos los elementos hayan sido procesados
 * podemos cancelarlo.
 *
 * Para cancelar un flow se usan los mecanismos de cancelación de las corrutinas,
 * para cancelar el flow se cancela la corrutina del recolector.
 *
 * La recolección se detendrá en el siguiente punto de suspension / cancelación
 * (emit, al ser una función de suspension, actúa como punto de suspension)
 */

private val counterFlow = flow {
    var x = 0
    while (true) {
        x++
        log("Emitiendo $x ...")
        emit(x) // Posible punto de suspensión / cancelación
        delay(200.milliseconds)
    }
}

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */
fun main() = runBlocking {

    log("Creando la corrutina que recolecta el counterFlow...")

    /**
     * Observa que el código del flow y del recolector
     * se ejecutan en la corrutina donde se llama al metodo [collect]
     */
    // Creamos una corrutina para recolectar las emisiones del flow
    // counterFlow (que emite indefinidamente)
    val collector = launch(CoroutineName("collector")) {
        counterFlow.collect {
            log("Recolectado $it !")
        }
    }

    // Esperamos 3 segundos
    delay(3.seconds)

    // Cancelamos la corrutina en la que se está recolectando las emisiones
    // del counterFlow
    collector.cancel()

    log("Corrutina de recolección cancelada.")
}