package coroutines

import kotlin.concurrent.thread

fun main() {
    println("Estoy en el hilo ${Thread.currentThread().name}")

    thread {
        println("Estoy en el hilo ${Thread.currentThread().name}")
    }

    thread(name = "Hijo1") {
        println("Estoy en el hilo ${Thread.currentThread().name}")
    }

    thread(name = "Hijo2") {
        println("Estoy en el hilo ${Thread.currentThread().name}")
    }
}