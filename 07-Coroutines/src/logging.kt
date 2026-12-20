package coroutines

private var zeroTime = System.currentTimeMillis()

/**
 * Imprime una marca temporal
 * y el hilo en el que se ha llamado a la función
 */
fun log2(message: Any?) =
    "%3d [%s] %s".format(
        System.currentTimeMillis() - zeroTime, // Tiempo (milisegundos) transcurridos
        Thread.currentThread().name, // Nombre de la corrutina y el hilo donde corre
        message
    ).also { println(it) }


fun log(message: Any?) =
    println("${System.currentTimeMillis() - zeroTime}".padStart(4) +
            " [${Thread.currentThread().name}] $message")