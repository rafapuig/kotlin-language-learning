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
 * La función builder [flow] tiene como parámetro
 * un objeto función de extensión para un receptor de tipo [FlowCollector]
 * (lo que permite pasar como argumento una lambda con receptor implícito de tipo FlowCollector)
 * y llamar dentro de la lambda a `this.emit` porque el receptor implícito es un FlowCollector.
 *
 * La función [emit] es llamada para el FlowCollector pasado a la función [collect].
 * (Esa lambda es la implementación de emit por un objeto anónimo implementador de FlowCollector)
 *
 * Al final, lo que tenemos son dos lambdas llamándose la una a la otra
 * - Llamar a collect invoca la lambda de la función flow
 * - cuando el código de la lambda de la función flow llama a emit, este llama a la
 *   lambda pasada a la función collect
 * - y cuando la lambda de collect termina su ejecución se retoma la lambda de la función flow
 */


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

        this.block() // Se podría omitir la referencia explícita a this

        log("Emitiendo C ...")
        delay(200.milliseconds)
        this.emit("C") // Al emitir un String el compilador deduce el tipo T del flow

        log("Emitiendo D ...")
        delay(200.milliseconds)
        emit("D") // Al emitir un String el compilador deduce el tipo T del flow
    }

    // Implementación del metodo emit por un objeto collector
    val collector = FlowCollector<String> {
        log("Recolectado: $it")
    }

    runBlocking {

        flow.collect { value ->
            log("Recolectado $value")
            delay(100.milliseconds)
        }

    }

}