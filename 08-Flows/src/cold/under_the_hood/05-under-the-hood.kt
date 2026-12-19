package cold.under_the_hood

import coroutines.log
import kotlinx.coroutines.runBlocking

/**
 * Los cold flows de Kotlin son una astuta combinación de
 * funciones suspensoras y lambdas con receptor.
 *
 * Solo requiere de dos interfaces:
 * - Flow (collect)
 * - FlowCollector (emit)
 */

/**
 * NOTA: se puede hacer sin funciones suspensoras
 */

private interface Flow<out T> {
    suspend fun collect(collector: FlowCollector<T>)
}

private interface FlowCollector<in T> {
    suspend fun emit(value: T)
}

/**
 * La función builder [flow] tiene como parámetro
 * un objeto función de extensión para un receptor de tipo [FlowCollector]
 * (lo que permite pasar como argumento una lambda con receptor implícito de tipo FlowCollector)
 * y llamar dentro de la lambda a `this.emit` porque el receptor implícito es un FlowCollector.
 *
 * La función [emit] llama a la lambda pasada a la función collect.
 * (Esa lambda es la implementación de emit por un objeto anónimo implementador de FlowCollector)
 *
 * Al final, lo que tenemos son dos lambdas llamándose la una a la otra
 * - Llamar a collect invoca la lambda de la función flow
 * - cuando el código de la lambda de la función flow llama a emit, este llama a la
 *   lambda pasada a la función collect
 * - y cuando la lambda de collect termina su ejecución se retoma la lambda de la función flow
 */

fun main() {

    /**
     * Variable de tipo función de extensión
     * con receptor de tipo FlowCollector (con argumento de tipo String)
     * y suspensora de corrutinas
     * inicializada con una lambda con receptor
     * (al ser suspensora de corrutinas puede llamar a funciones de suspensión)
     */
    val flowBlock: suspend FlowCollector<String>.() -> Unit = {
        log("Emitiendo A ...")
        this.emit("A")
        log("Emitiendo B ...")
        emit("B") // Se puede omitir el uso de this
    }

    /**
     * Creamos el cold flow
     *
     * como un objeto que implementa la interface genérica Flow (con argumento de tipo String),
     * definiendo el código del metodo collect
     * Este metodo collect recibe como argumento un FlowCollector<String>
     * sobre el cual puede invocar objetos función de extensión con receptor de ese tipo: flowBlock
     * y tambien llamar al metodo emit
     */
    val flow = object : Flow<String> {
        override suspend fun collect(collector: FlowCollector<String>) {
            collector.flowBlock()
            log("Emitiendo C ...")
            collector.emit("C")
        }
    }

    val collectorBlock: suspend (String) -> Unit = {value ->
        log("Recolectado el valor $value")
    }

    runBlocking {

        // Creamos el recolector
        val collector = object : FlowCollector<String> {
            override suspend fun emit(value: String) {
                //log("Recolectado $value")
                collectorBlock(value)
            }
        }

        // Recolectamos el flow mediante el recolector
        flow.collect(collector)
    }

}