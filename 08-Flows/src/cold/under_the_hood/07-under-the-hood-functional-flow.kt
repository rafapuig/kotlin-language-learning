package cold.under_the_hood.functional.flow

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * Los cold flows de Kotlin son una astuta combinación de
 * funciones suspensoras y lambdas con receptor.
 *
 * Solo requiere de dos interfaces:
 * - Flow (collect)
 * - FlowCollector (emit) funcional
 *
 * y una función builder flow
 */

/**
 * El interface de Flow ya no es necesario que sea funcional
 * si nos apoyamos en una función builder flow
 */
interface Flow<out T> {
    suspend fun collect(collector: FlowCollector<T>)
}

fun interface FlowCollector<in T> {
    suspend fun emit(value: T)
}

/**
 * Versión casera de la función builder de cold flows
 */
fun <T> flow(block: suspend FlowCollector<T>.() -> Unit) : Flow<T> {
    return object : Flow<T> {
        override suspend fun collect(collector: FlowCollector<T>) {
            collector.block()
        }
    }
}


fun main() {

    val block: suspend FlowCollector<String>.() -> Unit = {
        log("Emitiendo A ...")
        emit("A")
        delay(200.milliseconds)
        log("Emitiendo B ...")
        delay(200.milliseconds)
        emit("B")
    }

    /**
     * Usamos una lambda con receptor implícito de tipo FlowCollector<T>
     */
    val flow = flow {
        this.block()
        log("Emitiendo C ...")
        delay(200.milliseconds)
        emit("C") // Al emitir un String el compilador deduce el tipo T del flow
    }

    runBlocking {

        flow.collect { value ->
            log("Recolectado $value")
            delay(100.milliseconds)
        }

    }

}