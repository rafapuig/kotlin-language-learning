package cold.creating

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

/**
 * Crear un cold flow es directo
 *
 *
 * función builder [flow]
 *
 * Existe una función builder [flow], que permite crear un nuevo flow.
 * Declara parámetro de tipo función con el modificador `suspend`,
 * lo que permite usar una trailing lamba como argumento
 * y llamar dentro del bloque que define la lambda a funciones suspensoras.
 *
 * [emit] (función de suspensión)
 *
 * Dentro del bloque (lambda) de la función builder
 * se puede llamar a la función especial [emit], que:
 *
 * - ofrece un valor al recolector del flow (emite)
 *
 * - suspende la ejecución del bloque lambda
 * hasta que el valor se haya procesado por el colector.
 */


fun main() {
    /**
     * El flow generado es inerte
     * No se ejecuta hasta que se invoque a un operador terminal en el flow
     * que de inicio a la ejecución definida en la lambda del builder.
     * Por eso se llama cold flow
     * (inerte por defecto hasta que es recolectado)
     */
    val letters = flow {
        log("Emitiendo A!")
        emit("A") // Ofrece un valor al recolector del flow
        delay(200.milliseconds)
        log("Emitiendo B!")
        emit("B")
    }
}

/**
 * Dado que llamar al builder flow no inicia ninguna actividad
 * podemos construir un flow en código regular (no suspendible).
 * Las funciones suspensoras se llaman dentro del bloque
 * (argumento de la función flow)
 *
 * [getNamesFromNetwork] No necesita llevar el modificador `suspend`
 */
fun getNamesFromNetwork(): Flow<String> = flow {
    // aquí la llamada suspendible para conectar a la red
}

/**
 * Dado que el código dentro del bloque (lambda)
 * solo se ejecuta una vez está siendo recolectado
 * es posible definir un flow que devuelva (emita)
 * un número infinito de elementos
 * (como en las secuencias)
 */

private val counterFlow = flow {
    var x = 0
    while (true) {
        emit(x++)
        delay(200.milliseconds)
    }
}
