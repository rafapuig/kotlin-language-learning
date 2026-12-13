package coroutines.builders

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.seconds

/**
 * Para hacer uso de la corrutinas es necesaria
 * la dependencia:
 * org.jetbrains.kotlinx:kotlinx-coroutines-core
 */

/**
 * Suspending functions
 *
 * A las funciones suspendedoras (suspending functions) de corrutinas
 * (que permiten suspender una corrutina, que permiten pausar su ejecución)
 * lógicamente solamente se las puede llamar desde una corrutina
 *
 * Llevan delante la palabra clave del lenguaje `suspend`
 */
suspend fun doSomethingSlowly() {
    println("Haciendo una tarea que cuesta 2 segundos...")
    /**
     * delay es una función de suspensión integrada en la biblioteca de corrutinas
     * que suspende la corrutina durante unb tiempo
     */
    delay(2.seconds)
    println("Terminé")
}

/**
 * El puente entre el código bloqueante "normal"
 * y el "reino" de las funciones suspendedoras
 * es la función builder `runBlocking`
 * a la que se le pasa un bloque de código que
 * se considera el cuerpo de la corrutina.
 *
 * Crea o ejecuta la corrutina
 * bloqueando el hilo hasta que la corrutina termina.
 *
 * Dentro del bloque de código se puede llamar
 * a las funciones de suspensión
 * Por eso, decimos que conecta ambos "reinos"
 *
 * Dentro de la corrutina creada e iniciada por `runBlocking`
 * podemos iniciar corrutinas hijas,
 * mediante otras las funciones builder: `launch` y `async`
 */
fun main() {
    /**
     * runBlocking es una función builder
     * que crea una corrutina
     * para poder llamar a funciones suspendedoras (de suspensión)
     */
    println("Se va a iniciar una corrutina...")
    runBlocking {
        doSomethingSlowly()
    }
    println("Corrutina terminada")
}