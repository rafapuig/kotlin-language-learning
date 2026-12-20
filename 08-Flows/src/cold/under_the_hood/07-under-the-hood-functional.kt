package cold.under_the_hood.functional

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds


/**
 * Si el interface Flow lo hacemos funcional
 * podremos usar el constructor SAM implícito
 */
fun interface Flow<out T> {
    suspend fun collect(collector: FlowCollector<T>)
}

/**
 * Si el interface FlowCollector lo hacemos funcional
 * podremos usar el constructor SAM implícito
 */

fun interface FlowCollector<in T> {
    suspend fun emit(value: T)
}

fun main() {

    val block: suspend FlowCollector<String>.() -> Unit = {
        delay(200.milliseconds)
        log("Emitiendo A ...")
        this.emit("A")

        delay(200.milliseconds)
        log("Emitiendo B ...")
        emit("B")
    }

    /**
     * Usamos el constructor SAM en lugar de una expresión objeto
     * para crear el cold flow
     */
    val flow = Flow<String> { collector ->
        collector.block()

        delay(200.milliseconds)
        log("Emitiendo C ...")
        collector.emit("C")
    }

    runBlocking {

        /**
         * Proporcionamos el recolector como argumento de llamada a collect
         */
        flow.collect(FlowCollector { value ->
            log("Recolectado $value")
            delay(100.milliseconds)
        })

        /**
         * Cuando llamamos a un metodo que espera un objeto que implemente
         * una interface funcional no es necesario que la llamada al constructor SAM
         * sea explícita.
         * Y además, la trailing lambda la podemos llevar fuera de los paréntesis...
         * y eliminar los paréntesis de llamada vacíos!
         */
        flow.collect { value ->
            log("Recolectado $value")
        }

    }

}