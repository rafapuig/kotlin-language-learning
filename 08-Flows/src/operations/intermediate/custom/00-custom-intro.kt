package operations.intermediate.custom

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking

/**
 * Operadores intermedios personalizados
 *
 * Un operador intermedio actúa a la vez como emisor y como recolector.
 *
 * 1) Colecciona elementos provenientes del upstream flow. --> collect
 * 2) Realiza:
 *      - transformaciones
 *      - efectos colaterales
 *      -etc
 * 3) Emite nuevos elementos en el downstream flow. --> flow builder
 *
 * Dado que solamente se puede llamar a collect en el upstream flow
 * dentro del cuerpo de la lambda de llamada al flow builder
 * nos aseguramos que el flow se hará frío.
 *
 * Cuando se llame a collect en el objeto flow retornado por
 * nuestro operador personalizado se desencadenará la recolección
 * del upstream flow.
 */

fun Flow<Number>.averageOfLast(n: Int): Flow<Double> = flow {

    val numbers = mutableListOf<Double>()

    // Podemos llamar a collect en el upstream flow
    this@averageOfLast.collect { number ->
        if (numbers.size >= n) numbers.removeFirst()
        numbers += number.toDouble()
        // Podemos llamar a emit en receptor implícito de la lambda
        this@flow.emit(numbers.average())
    }

}

fun main() = runBlocking {

    flowOf(3, 7, 5, 10, 5, 2, 10, 8, 9)
        // Podemos invocar nuestro operador intermedio en el upstream flow
        .averageOfLast(2)
        // Y recolectar su downstream flow con collect
        .collect {
            println(it)
        }

}

