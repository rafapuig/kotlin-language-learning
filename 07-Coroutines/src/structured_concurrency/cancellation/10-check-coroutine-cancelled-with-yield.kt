package coroutines.structured_concurrency.cancellation

import coroutines.log
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield
import kotlin.time.Duration

/**
 * La función yield es una función de suspensión
 * que introduce un punto en el código donde se puede lanzar una CancellationException
 * (y cancelar la corrutina)
 * y además permite que otras corrutinas puedan ejecutar su trabajo de manera concurrente
 * en un dispatcher ocupado, ya que hace al dispatcher cambiar y ejecutar otra corrutina
 * (si hay alguna esperando)
 */


private suspend fun doCpuHeavyWork(): Int {
    log("Estoy trabajando!")
    var counter = 0
    val startTime = System.currentTimeMillis()
    while (System.currentTimeMillis() < startTime + 500) {
        counter++
        yield()
    }
    return counter
}

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */

fun main() = runBlocking<Unit> {//#1

    launch {//#2
        repeat(3) {
            // Trabajo que se puede suspender
            doCpuHeavyWork() // Ahora se puede pausar y retomar
        }
    }

    // Esta otra corrutina puede avanzar concurrentemente con la anterior
    launch {//#3
        repeat(3) {
            doCpuHeavyWork()
        }
    }
}