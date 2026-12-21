package cold.under_the_hood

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
 * - FlowCollector (emit)
 *
 * y una función builder: flow
 */

/**
 * Ahora hacemos que el metodo [collect] sea de suspensión
 */
interface Flow<out T> {
    suspend fun collect(collector: FlowCollector<T>)
}

/**
 * Ahora hacemos que el metodo [emit] sea de suspensión
 */
interface FlowCollector<in T> {
    suspend fun emit(value: T)
}

fun main() {

    /**
     * Variable de tipo función de extensión
     * con receptor de tipo FlowCollector (con argumento de tipo String)
     * y suspensora de corrutinas
     * inicializada con una lambda con receptor
     * (al ser suspensora de corrutinas puede llamar a funciones de suspensión)
     */
    val flowBlock: suspend FlowCollector<String>.() -> Unit = {
        delay(200.milliseconds)
        log("Emitiendo A ...")
        this.emit("A") // Llamar al metodo emit del FlowCollector

        delay(200.milliseconds)
        log("Emitiendo B ...")
        emit("B") // Se puede omitir el uso de this
    }

    /**
     * Creamos el cold flow
     *
     * como un objeto que implementa la interface genérica [Flow] (con argumento de tipo String),
     * definiendo el código del metodo [collect]
     * Este metodo collect recibe como argumento un FlowCollector<String>
     * sobre el cual puede invocar objetos función de extensión con receptor de ese tipo: flowBlock
     * y también llamar al metodo emit (por eso collect tiene que ser suspensora)
     */
    val flow = object : Flow<String> {
        override suspend fun collect(collector: FlowCollector<String>) {
            collector.flowBlock()
            delay(200.milliseconds)
            log("Emitiendo C ...")
            collector.emit("C")
        }
    }

    val collectorBlock: suspend (String) -> Unit = {value ->
        log("Recolectado el valor $value")
        delay(200.milliseconds)
    }

    // Creamos el recolector
    val collector = object : FlowCollector<String> {
        override suspend fun emit(value: String) {
            //log("Recolectado $value")
            collectorBlock(value)
        }
    }

    /**
     * Para llamar al metodo collect (al ser suspensor)
     * necesitamos hacerlo en el ámbito de una corrutina
     */
    runBlocking {

        // Recolectamos el flow mediante el recolector
        flow.collect(collector)
    }

}