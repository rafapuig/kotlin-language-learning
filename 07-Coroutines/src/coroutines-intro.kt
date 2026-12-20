package coroutines

/**
 * Una corrutina es un bloque de código
 * que se ejecuta de forma asíncrona
 * sin bloquear el hilo en el cual ha sido lanzada
 * de forma concurrente con otras corrutinas
 */

/**
 * Las corrutinas existen en la programación desde los años 60
 * y se basan en el modelo conocido como Communicating Sequential Processes (CSP)
 */


/**
 * Podemos emplear la metáfora de pensar en una corrutina como si fuera un cliente
 * de un supermercado
 * Los trabajadores (cajeros) del supermercado son los hilos
 * Un hilo trabaja cuando ejecuta instrucciones que requieren cálculos de CPU
 * lo que equivaldría a pasar por el lector de código de barras los productos (instrucciones
 * del código de la corrutina) que el cliente le pone en la cinta (la corrutina entrega al hilo)
 *
 * Si de repente un cliente recibe una llamada al móvil y pasa a atenderla (comunicación / operación
 * de entrada-salida IO) deja de poner artículos en la cinta transportadora de la caja (hilo)
 * por lo que la cajera (hilo) queda ociosa y no realiza ningún trabajo util durante ese tiempo
 * que podría aprovecharse para otros clientes (corrutinas) que están en la cola de la misma caja.
 *
 * Para ello el cliente (corrutina) debería retirarse de la caja (suspenderse) mientras atiende
 * la llamada y dejar la caja libre (el hilo) para que pueda pasar los artículos del cliente
 * que le sigue en la cola (las instrucciones de otra corrutina)
 */

/**
 * Para crear una corrutina en Kotlin se utilizan unas funciones builder denominadas coroutine builders
 */

/**
 * Los paquetes de esta unidad se estudian en el siguiente orden:
 * 1. intro
 * 2. builders
 * 3. dispatchers
 * 4. thread-safety
 * 5. context
 * 6. structured_concurrency
 * 6.1 scopes
 * 6.1.1 creating
 * 6.1.2 GlobalScope
 * 6.13 context
 * 6.2 cancellation
 * 6.3 errors
 * 6.3.1 propagation
 * 6.3.2 handler
 * 7. channels
 */