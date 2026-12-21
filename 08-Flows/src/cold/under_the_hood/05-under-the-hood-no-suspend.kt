package cold.under_the_hood.no_suspend

import coroutines.log
import kotlinx.coroutines.runBlocking

/**
 * Los cold flows de Kotlin son una astuta combinación de
 * funciones suspensoras y lambdas con receptor.
 *
 * Solo requiere de dos interfaces:
 * - Flow (collect)
 * - FlowCollector (emit)
 *
 * y una función builder: flow
 */

interface Flow<out T> {
    fun collect(collector: FlowCollector<T>)
}

interface FlowCollector<in T> {
    fun emit(value: T)
}


fun main() {

    /**
     * Variable de tipo función de extensión
     * con receptor de tipo FlowCollector (con argumento de tipo String)
     * inicializada con una lambda con receptor
     */
    val flowBlock: FlowCollector<String>.() -> Unit = {
        log("Emitiendo A ...")
        this.emit("A") // Llamar al metodo emit del FlowCollector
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
     * y también llamar al metodo emit
     */
    val flow = object : Flow<String> {
        override fun collect(collector: FlowCollector<String>) {
            collector.flowBlock()
            log("Emitiendo C ...")
            collector.emit("C")
        }
    }

    /**
     * Variable de tipo función
     * Recibe un elemento del tipo de elementos emitidos por el flow
     * y lo consume
     */
    val collectorBlock: (String) -> Unit = { value ->
        log("Recolectado el valor $value")
    }


    // Creamos el recolector
    // Implementación del metodo emit por el recolector (es un FlowCollector)
    val collector = object : FlowCollector<String> {
        override fun emit(value: String) {
            //log("Recolectado $value")
            collectorBlock(value)
        }
    }

    // Recolectamos el flow mediante el recolector proporcionado
    flow.collect(collector)

}

/**
 * NOTA: puede resultar engañoso que el recolector de flows
 * tenga en el metodo emit (me emito)
 * y el flow tenga el metodo collect (me recolectan)
 *
 * Digamos que el flow "emite" a traves del recolector
 * y el recolector recolecta (emitiéndose los valores)
 * porque el flow es recolectado "collect" mediante el recolector
 */