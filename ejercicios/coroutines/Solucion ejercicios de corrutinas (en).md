# Soluciones: Ejercicios de corrutinas en Kotlin

Las siguientes soluciones corresponden a los quince ejercicios del documento de enunciados.

Se utilizan las bibliotecas habituales de Kotlin Coroutines:

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.File
import java.util.concurrent.atomic.AtomicInteger
```

Los ejemplos están pensados para ejecutarse de forma independiente. Cada uno incluye su propia función `main`.

---

# Ejercicio 1. Hilos y corrutinas

## Solución con hilos

```kotlin
fun main() {
    val task1 = Thread {
        println("Tarea 1: comenzando...")
        Thread.sleep(2000)
        println("Tarea 1: finalizada.")
    }

    val task2 = Thread {
        println("Tarea 2: comenzando...")
        Thread.sleep(3000)
        println("Tarea 2: finalizada.")
    }

    val task3 = Thread {
        println("Tarea 3: comenzando...")
        Thread.sleep(1000)
        println("Tarea 3: finalizada.")
    }

    task1.start()
    task2.start()
    task3.start()

    task1.join()
    task2.join()
    task3.join()

    println("Todas las tareas han terminado.")
}
```

## Solución con corrutinas

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val task1 = launch {
        println("Tarea 1: comenzando...")
        delay(2000)
        println("Tarea 1: finalizada.")
    }

    val task2 = launch {
        println("Tarea 2: comenzando...")
        delay(3000)
        println("Tarea 2: finalizada.")
    }

    val task3 = launch {
        println("Tarea 3: comenzando...")
        delay(1000)
        println("Tarea 3: finalizada.")
    }

    joinAll(task1, task2, task3)

    println("Todas las tareas han terminado.")
}
```

**Observaciones:**

- `Thread.sleep()` bloquea el hilo durante el tiempo indicado.
- `delay()` suspende la corrutina sin bloquear el hilo.
- `join()` espera a que termine un hilo.
- `joinAll()` espera a que terminen varios trabajos.
- `runBlocking` no finaliza hasta que terminan las corrutinas que contiene.

El orden de finalización de las tareas será normalmente el siguiente: tarea 3, tarea 1 y tarea 2. Sin embargo, no debemos depender de un orden exacto para los mensajes de inicio, ya que las tareas se ejecutan concurrentemente.

---

# Ejercicio 2. Simulación de tareas con launch

Definimos tres funciones suspendibles que simulan las operaciones de inicio de una aplicación.

```kotlin
import kotlinx.coroutines.*

suspend fun loadConfiguration() {
    println("Cargando configuración...")
    delay(2000)
    println("Configuración cargada.")
}

suspend fun downloadInformation() {
    println("Descargando información...")
    delay(4000)
    println("Información descargada.")
}

suspend fun checkUpdates() {
    println("Comprobando actualizaciones...")
    delay(3000)
    println("Comprobación de actualizaciones finalizada.")
}

fun main() = runBlocking {
    println("Iniciando aplicación...")

    val configurationJob = launch {
        loadConfiguration()
    }

    val downloadJob = launch {
        downloadInformation()
    }

    val updateJob = launch {
        checkUpdates()
    }

    joinAll(
        configurationJob,
        downloadJob,
        updateJob
    )

    println("Todas las operaciones de inicio han terminado.")
}
```

Las tres operaciones se inician concurrentemente. El tiempo total será aproximadamente el de la operación más larga: cuatro segundos.

---

# Ejercicio 3. Funciones suspend

Las tres funciones devuelven información de un usuario después de simular una consulta.

```kotlin
import kotlinx.coroutines.*

suspend fun getName(): String {
    println("Consultando nombre...")
    delay(2000)
    println("Nombre obtenido.")

    return "Ana"
}

suspend fun getAge(): Int {
    println("Consultando edad...")
    delay(3000)
    println("Edad obtenida.")

    return 25
}

suspend fun getCity(): String {
    println("Consultando ciudad...")
    delay(1000)
    println("Ciudad obtenida.")

    return "Valencia"
}

fun main() = runBlocking {
    val name = getName()
    val age = getAge()
    val city = getCity()

    println()
    println("Información del usuario:")
    println("Nombre: $name")
    println("Edad: $age")
    println("Ciudad: $city")
}
```

Las llamadas son secuenciales: la segunda función no comienza hasta que termina la primera, y la tercera no comienza hasta que termina la segunda.

Por tanto, el tiempo total de espera será aproximadamente:

\[
2 + 3 + 1 = 6 \text{ segundos}
\]

---

# Ejercicio 4. Operaciones concurrentes con async y await

Utilizamos las mismas funciones del ejercicio anterior, pero ahora iniciamos las consultas concurrentemente.

```kotlin
import kotlinx.coroutines.*

suspend fun getName(): String {
    println("Consultando nombre...")
    delay(2000)
    println("Nombre obtenido.")

    return "Ana"
}

suspend fun getAge(): Int {
    println("Consultando edad...")
    delay(3000)
    println("Edad obtenida.")

    return 25
}

suspend fun getCity(): String {
    println("Consultando ciudad...")
    delay(1000)
    println("Ciudad obtenida.")

    return "Valencia"
}

fun main() = runBlocking {
    val nameDeferred = async {
        getName()
    }

    val ageDeferred = async {
        getAge()
    }

    val cityDeferred = async {
        getCity()
    }

    val name = nameDeferred.await()
    val age = ageDeferred.await()
    val city = cityDeferred.await()

    println()
    println("Información del usuario:")
    println("Nombre: $name")
    println("Edad: $age")
    println("Ciudad: $city")
}
```

Las tres consultas comienzan prácticamente al mismo tiempo.

`async` inicia una corrutina y devuelve un objeto `Deferred`, que representa un resultado disponible en el futuro.

`await()` suspende la corrutina que lo invoca hasta que el resultado está disponible.

El tiempo total será aproximadamente de tres segundos, que es la duración de la consulta más larga.

---

# Ejercicio 5. Calculadora de estadísticas

Implementamos cuatro funciones suspendibles que calculan diferentes estadísticas de una lista de números.

```kotlin
import kotlinx.coroutines.*

suspend fun calculateSum(numbers: List<Int>): Int {
    delay(1000)
    return numbers.sum()
}

suspend fun calculateAverage(numbers: List<Int>): Double {
    delay(1500)
    return numbers.average()
}

suspend fun calculateMaximum(numbers: List<Int>): Int {
    delay(2000)
    return numbers.max()
}

suspend fun calculateMinimum(numbers: List<Int>): Int {
    delay(1000)
    return numbers.min()
}

fun main() = runBlocking {
    val numbers = listOf(12, 45, 7, 23, 89, 34, 56, 10)

    println("Calculando estadísticas...")

    val sumDeferred = async {
        calculateSum(numbers)
    }

    val averageDeferred = async {
        calculateAverage(numbers)
    }

    val maximumDeferred = async {
        calculateMaximum(numbers)
    }

    val minimumDeferred = async {
        calculateMinimum(numbers)
    }

    val sum = sumDeferred.await()
    val average = averageDeferred.await()
    val maximum = maximumDeferred.await()
    val minimum = minimumDeferred.await()

    println()
    println("Resultados:")
    println("Suma: $sum")
    println("Media: $average")
    println("Máximo: $maximum")
    println("Mínimo: $minimum")
}
```

En este ejemplo utilizamos las funciones de extensión `sum()`, `average()`, `max()` y `min()` de Kotlin.

La lista no está vacía, por lo que las funciones `max()` y `min()` siempre podrán devolver un resultado.

Los cuatro cálculos se ejecutan concurrentemente y el tiempo total será aproximadamente de dos segundos.

---

# Ejercicio 6. Dispatchers

En este ejemplo distinguimos tres tipos de operaciones:

- Cálculo intensivo: `Dispatchers.Default`.
- Lectura de archivos: `Dispatchers.IO`.
- Consulta simulada: no necesita cambiar de dispatcher porque utiliza `delay`.

```kotlin
import kotlinx.coroutines.*
import java.io.File

suspend fun performCalculation() = withContext(Dispatchers.Default) {
    println("Iniciando cálculo en ${Thread.currentThread().name}")

    var result = 0L

    for (number in 1..50_000_000) {
        result += number
    }

    println("Cálculo finalizado: $result")
}

suspend fun readFile(path: String) = withContext(Dispatchers.IO) {
    println("Leyendo archivo en ${Thread.currentThread().name}")

    val file = File(path)

    if (!file.exists()) {
        println("El archivo no existe.")
        return@withContext
    }

    val content = file.readText()

    println("Archivo leído correctamente.")
    println("Número de caracteres: ${content.length}")
}

suspend fun queryService() {
    println("Consultando servicio externo...")
    delay(3000)
    println("Consulta finalizada.")
}

fun main() = runBlocking {
    val calculationJob = launch {
        performCalculation()
    }

    val fileJob = launch {
        readFile("data.txt")
    }

    val serviceJob = launch {
        queryService()
    }

    joinAll(
        calculationJob,
        fileJob,
        serviceJob
    )

    println("Todas las operaciones han terminado.")
}
```

**Observaciones:**

- `Dispatchers.Default` está pensado para operaciones que consumen CPU.
- `Dispatchers.IO` está pensado para operaciones de entrada y salida que pueden bloquear el hilo.
- `delay()` no bloquea el hilo, por lo que una espera simulada no necesita utilizar `Dispatchers.IO`.
- `withContext()` cambia el contexto de ejecución de una operación y devuelve su resultado cuando termina.

---

# Ejercicio 7. Cambio de contexto con withContext

La solución separa la lectura del archivo del procesamiento del texto.

```kotlin
import kotlinx.coroutines.*
import java.io.File

data class TextStatistics(
    val lineCount: Int,
    val wordCount: Int,
    val characterCount: Int
)

suspend fun processFile(path: String): TextStatistics? {
    val content = withContext(Dispatchers.IO) {
        println("Leyendo archivo en ${Thread.currentThread().name}")

        val file = File(path)

        if (!file.exists()) {
            println("Error: el archivo no existe.")
            return@withContext null
        }

        file.readText()
    } ?: return null

    return withContext(Dispatchers.Default) {
        println("Procesando texto en ${Thread.currentThread().name}")

        val lineCount = if (content.isEmpty()) {
            0
        } else {
            content.lines().size
        }

        val words = content
            .trim()
            .split(Regex("\\s+"))
            .filter { it.isNotEmpty() }

        val wordCount = words.size
        val characterCount = content.length

        TextStatistics(
            lineCount,
            wordCount,
            characterCount
        )
    }
}

fun main() = runBlocking {
    val statistics = processFile("document.txt")

    if (statistics != null) {
        println()
        println("Estadísticas del archivo:")
        println("Número de líneas: ${statistics.lineCount}")
        println("Número de palabras: ${statistics.wordCount}")
        println("Número de caracteres: ${statistics.characterCount}")
    }
}
```

**Observaciones:**

- La lectura del archivo se realiza en `Dispatchers.IO`.
- El procesamiento del texto se realiza en `Dispatchers.Default`.
- `withContext()` permite cambiar de contexto sin crear una nueva corrutina hija.
- Si el archivo no existe, la función devuelve `null`.
- Si el archivo está vacío, los tres resultados serán cero.

---

# Ejercicio 8. Ámbitos y concurrencia estructurada

Las tres consultas devuelven un resultado, por lo que utilizamos `async`.

```kotlin
import kotlinx.coroutines.*

suspend fun getSales(): Double {
    println("Consultando ventas...")
    delay(2000)
    return 15000.0
}

suspend fun getExpenses(): Double {
    println("Consultando gastos...")
    delay(3000)
    return 5000.0
}

suspend fun getTaxes(): Double {
    println("Consultando impuestos...")
    delay(1500)
    return 2000.0
}

suspend fun generateReport(): Double = coroutineScope {
    val salesDeferred = async {
        getSales()
    }

    val expensesDeferred = async {
        getExpenses()
    }

    val taxesDeferred = async {
        getTaxes()
    }

    val sales = salesDeferred.await()
    val expenses = expensesDeferred.await()
    val taxes = taxesDeferred.await()

    sales - expenses - taxes
}

fun main() = runBlocking {
    println("Generando informe...")

    val benefit = generateReport()

    println()
    println("Informe generado.")
    println("Beneficio: $benefit €")
}
```

`coroutineScope` crea un ámbito hijo que no termina hasta que han finalizado todas las corrutinas que contiene.

En este caso, las tres consultas se ejecutan concurrentemente y la función `generateReport()` devuelve el beneficio cuando dispone de todos los resultados.

El beneficio obtenido es:

\[
15000 - 5000 - 2000 = 8000
\]

---

# Ejercicio 9. Cancelación de corrutinas

La descarga se implementa mediante una corrutina que comprueba periódicamente su progreso.

```kotlin
import kotlinx.coroutines.*

suspend fun downloadFile() {
    println("Descargando archivo...")

    try {
        for (part in 1..10) {
            delay(1000)
            println("Parte $part de 10 completada.")
        }

        println("Descarga completada.")
    } catch (exception: CancellationException) {
        println("Descarga cancelada.")
        throw exception
    }
}

fun main() = runBlocking {
    val downloadJob = launch {
        downloadFile()
    }

    delay(4000)

    println("Cancelando descarga...")

    downloadJob.cancel()
    downloadJob.join()

    println("Proceso de descarga finalizado.")
}
```

**Observaciones:**

- `launch` devuelve un objeto `Job`.
- `cancel()` solicita la cancelación de la corrutina.
- `delay()` es una función suspendible que coopera con la cancelación.
- Cuando la corrutina se cancela durante un `delay`, se lanza una `CancellationException`.
- Capturamos esa excepción para mostrar el mensaje correspondiente y después la volvemos a lanzar.

Es importante no consumir la `CancellationException`, ya que forma parte del mecanismo de cancelación estructurada de las corrutinas.

---

# Ejercicio 10. Control de excepciones

Utilizamos `supervisorScope` para evitar que el fallo de una consulta provoque automáticamente la cancelación de las demás.

```kotlin
import kotlinx.coroutines.*

data class Product(
    val id: Int,
    val name: String,
    val price: Double
)

suspend fun getProduct(id: Int): Product {
    delay(1000)

    if (id <= 0) {
        throw IllegalArgumentException("El identificador debe ser positivo.")
    }

    return Product(
        id,
        "Producto $id",
        id * 10.0
    )
}

fun main() = runBlocking {
    supervisorScope {
        val productIds = listOf(1, 2, -1, 4)

        val productTasks = productIds.map { productId ->
            async {
                getProduct(productId)
            }
        }

        for (productTask in productTasks) {
            try {
                val product = productTask.await()

                println(
                    "Producto obtenido: ${product.name}, " +
                    "precio: ${product.price} €"
                )
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                println("Error al consultar un producto: ${exception.message}")
            }
        }
    }

    println("Consultas finalizadas.")
}
```

**Observaciones:**

- `supervisorScope` permite que una corrutina hija falle sin cancelar automáticamente a sus hermanas.
- `async` devuelve un `Deferred`.
- La excepción producida por una corrutina creada con `async` se propaga cuando se llama a `await()`.
- Por eso capturamos los errores individualmente al recuperar cada resultado.
- No debemos tratar una `CancellationException` como un error ordinario: hay que volver a lanzarla.

---

# Ejercicio 11. Acceso concurrente a un recurso compartido

Utilizamos `Mutex` para proteger el saldo de la cuenta bancaria.

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class BankAccount(initialBalance: Double) {
    private var balance = initialBalance
    private val mutex = Mutex()

    suspend fun deposit(amount: Double) {
        delay(10)

        mutex.withLock {
            balance += amount
        }
    }

    suspend fun withdraw(amount: Double) {
        delay(10)

        mutex.withLock {
            if (balance >= amount) {
                balance -= amount
            } else {
                println("Retirada rechazada: saldo insuficiente.")
            }
        }
    }

    suspend fun getBalance(): Double {
        return mutex.withLock {
            balance
        }
    }
}

fun main() = runBlocking {
    val account = BankAccount(1000.0)

    val jobs = List(10) {
        launch {
            account.deposit(100.0)
        }
    } + List(10) {
        launch {
            account.withdraw(50.0)
        }
    }

    jobs.joinAll()

    println("Saldo final: ${account.getBalance()} €")
}
```

**Observaciones:**

- El saldo es un recurso compartido por varias corrutinas.
- `Mutex` permite que solamente una corrutina acceda simultáneamente a la sección protegida.
- `withLock` adquiere el bloqueo antes de ejecutar su bloque y lo libera automáticamente al terminar.
- La espera simulada se realiza fuera de la sección crítica para no mantener el bloqueo innecesariamente.

El saldo final será:

\[
1000 + (10 \cdot 100) - (10 \cdot 50) = 1500
\]

---

# Ejercicio 12. Productor y consumidor mediante Channel

El productor envía diez pedidos a través de un canal. El consumidor los recibe y procesa.

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel

fun main() = runBlocking {
    val channel = Channel<Int>()

    val producerJob = launch {
        for (orderId in 1..10) {
            println("Generando pedido $orderId...")
            channel.send(orderId)
            println("Pedido $orderId enviado.")
        }

        channel.close()
        println("Productor finalizado.")
    }

    val consumerJob = launch {
        for (orderId in channel) {
            println("Recibiendo pedido $orderId...")
            delay(2000)
            println("Pedido $orderId procesado.")
        }

        println("Consumidor finalizado.")
    }

    producerJob.join()
    consumerJob.join()

    println("Sistema de pedidos finalizado.")
}
```

**Ampliación: dos consumidores**

Podemos añadir un segundo consumidor para procesar los pedidos concurrentemente.

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel

fun main() = runBlocking {
    val channel = Channel<Int>()

    val producerJob = launch {
        for (orderId in 1..10) {
            println("Generando pedido $orderId...")
            channel.send(orderId)
        }

        channel.close()
        println("Productor finalizado.")
    }

    val consumer1 = launch {
        for (orderId in channel) {
            println("Consumidor 1: procesando pedido $orderId...")
            delay(2000)
            println("Consumidor 1: pedido $orderId procesado.")
        }
    }

    val consumer2 = launch {
        for (orderId in channel) {
            println("Consumidor 2: procesando pedido $orderId...")
            delay(2000)
            println("Consumidor 2: pedido $orderId procesado.")
        }
    }

    producerJob.join()
    joinAll(consumer1, consumer2)

    println("Todos los pedidos han sido procesados.")
}
```

En este segundo ejemplo, cada pedido será recibido por uno de los consumidores, no por ambos.

El canal distribuye los elementos entre los consumidores que esperan recibirlos.

---

# Ejercicio 13. Proyecto: Simulador de una tienda online

Definimos una clase `Product` y varias funciones suspendibles que simulan las operaciones de una tienda online.

```kotlin
import kotlinx.coroutines.*

data class Product(
    val id: Int,
    val name: String,
    val price: Double
)

suspend fun getProduct(id: Int): Product {
    println("Consultando información del producto...")
    delay(1500)

    return Product(
        id,
        "Teclado mecánico",
        79.99
    )
}

suspend fun checkAvailability(id: Int): Boolean {
    println("Comprobando disponibilidad...")
    delay(2000)

    return true
}

suspend fun calculateShipping(postalCode: String): Double {
    println("Calculando gastos de envío...")
    delay(1000)

    return 4.99
}

suspend fun processPayment(amount: Double): Boolean {
    println("Procesando pago...")
    delay(2000)

    return true
}

suspend fun generateConfirmation(product: Product): String {
    delay(500)

    return "Pedido confirmado para el producto ${product.name}."
}

suspend fun purchaseProduct(
    productId: Int,
    postalCode: String
) = coroutineScope {
    val productDeferred = async {
        getProduct(productId)
    }

    val availabilityDeferred = async {
        checkAvailability(productId)
    }

    val shippingDeferred = async {
        calculateShipping(postalCode)
    }

    val product = productDeferred.await()
    val available = availabilityDeferred.await()
    val shipping = shippingDeferred.await()

    if (!available) {
        println("El producto no está disponible.")
        return@coroutineScope
    }

    val total = product.price + shipping

    println()
    println("Producto: ${product.name}")
    println("Precio: ${product.price} €")
    println("Disponibilidad: Disponible")
    println("Gastos de envío: $shipping €")
    println("Importe total: $total €")

    val paymentCompleted = processPayment(total)

    if (!paymentCompleted) {
        println("No se ha podido completar el pago.")
        return@coroutineScope
    }

    val confirmation = generateConfirmation(product)

    println()
    println(confirmation)
    println("¡Gracias por tu compra!")
}

fun main() = runBlocking {
    println("=== TIENDA ONLINE ===")
    println()

    try {
        purchaseProduct(
            productId = 1,
            postalCode = "46001"
        )
    } catch (exception: CancellationException) {
        throw exception
    } catch (exception: Exception) {
        println("Error durante la compra: ${exception.message}")
    }
}
```

**Observaciones:**

- Las tres primeras operaciones se ejecutan concurrentemente mediante `async`.
- `await()` permite recuperar los resultados.
- El pago se realiza únicamente cuando se dispone de toda la información necesaria.
- `coroutineScope` garantiza que las operaciones hijas finalicen antes de que termine la compra.
- Si una operación falla, el ámbito cancela las demás operaciones hijas.

---

# Ejercicio 14. Proyecto: Gestor de descargas

Definimos una clase para representar los archivos que queremos descargar.

```kotlin
import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

data class DownloadFile(
    val name: String,
    val sizeMb: Int,
    val speedMbPerSecond: Int
)

suspend fun downloadFile(file: DownloadFile): Long {
    println("Iniciando descarga de ${file.name}...")

    val duration = measureTimeMillis {
        val totalDuration = (
            file.sizeMb * 1000L / file.speedMbPerSecond
        )

        val stepDuration = totalDuration / file.sizeMb

        for (downloadedMb in 1..file.sizeMb) {
            delay(stepDuration)

            val percentage = downloadedMb * 100 / file.sizeMb

            println(
                "${file.name}: $downloadedMb MB de " +
                "${file.sizeMb} MB ($percentage %)"
            )
        }
    }

    println("Descarga de ${file.name} completada.")

    return duration
}

fun main() = runBlocking {
    val files = listOf(
        DownloadFile("video.mp4", 20, 5),
        DownloadFile("document.pdf", 10, 2),
        DownloadFile("image.zip", 15, 3)
    )

    println("Iniciando descargas...")
    println()

    val totalDuration = measureTimeMillis {
        val downloads = files.map { file ->
            async {
                downloadFile(file)
            }
        }

        val durations = downloads.awaitAll()

        println()
        println("Resumen de descargas:")

        files.forEachIndexed { index, file ->
            println(
                "${file.name}: ${durations[index]} ms"
            )
        }
    }

    println()
    println("Todas las descargas han finalizado.")
    println("Tiempo total: $totalDuration ms")
}
```

**Observaciones:**

- Cada descarga se ejecuta en una corrutina independiente.
- `async` permite iniciar las descargas concurrentemente.
- `awaitAll()` espera a que todas terminen y devuelve una lista con sus resultados.
- El tiempo total será aproximadamente el de la descarga más larga, no la suma de los tiempos individuales.

En este ejemplo las descargas son simuladas mediante `delay`. En una aplicación real, la transferencia de datos requeriría una biblioteca de red y una gestión adecuada de los recursos.

---

# Ejercicio 15. Proyecto: Sistema de procesamiento de tareas

Definimos una clase para representar las tareas que debe procesar el sistema.

Utilizamos un canal para comunicar el productor con tres consumidores.

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import java.util.concurrent.atomic.AtomicInteger

data class Task(
    val id: Int,
    val description: String,
    val processingTime: Long
)

fun main() = runBlocking {
    val channel = Channel<Task>()
    val tasksProcessed = AtomicInteger(0)

    val producerJob = launch {
        val tasks = listOf(
            Task(1, "Procesar pedido", 2000),
            Task(2, "Generar informe", 3000),
            Task(3, "Enviar notificación", 1000),
            Task(4, "Actualizar inventario", 2500),
            Task(5, "Validar usuario", 1500),
            Task(6, "Procesar factura", 2000),
            Task(7, "Generar estadísticas", 3000),
            Task(8, "Actualizar catálogo", 1000),
            Task(9, "Enviar correo", 1500),
            Task(10, "Guardar datos", 2000)
        )

        for (task in tasks) {
            println("Generando tarea ${task.id}...")
            channel.send(task)
        }

        channel.close()
        println("Productor finalizado.")
    }

    val consumers = List(3) { consumerIndex ->
        launch {
            val consumerId = consumerIndex + 1

            for (task in channel) {
                println(
                    "Consumidor $consumerId: " +
                    "procesando tarea ${task.id} " +
                    "(${task.description})..."
                )

                delay(task.processingTime)

                println(
                    "Consumidor $consumerId: " +
                    "tarea ${task.id} completada."
                )

                tasksProcessed.incrementAndGet()
            }
        }
    }

    producerJob.join()
    consumers.joinAll()

    println()
    println("Sistema de procesamiento finalizado.")
    println("Tareas procesadas: ${tasksProcessed.get()}")
}
```

**Observaciones:**

- El productor envía las tareas a través de un `Channel`.
- Los tres consumidores reciben y procesan las tareas concurrentemente.
- Cada tarea será procesada por un único consumidor.
- El productor cierra el canal cuando ha enviado todas las tareas.
- Los consumidores finalizan cuando el canal está cerrado y ya no quedan elementos pendientes.
- `AtomicInteger` permite incrementar de forma segura el contador compartido entre las distintas corrutinas.

## Ampliación: tiempo máximo de ejecución

Podemos establecer un tiempo máximo para el procesamiento utilizando `withTimeout`.

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import java.util.concurrent.atomic.AtomicInteger

data class Task(
    val id: Int,
    val description: String,
    val processingTime: Long
)

fun main() = runBlocking {
    val tasksProcessed = AtomicInteger(0)

    try {
        withTimeout(5000) {
            val channel = Channel<Task>()

            val producerJob = launch {
                for (id in 1..20) {
                    val task = Task(
                        id,
                        "Tarea $id",
                        1000
                    )

                    channel.send(task)
                }

                channel.close()
            }

            val consumers = List(3) { consumerIndex ->
                launch {
                    val consumerId = consumerIndex + 1

                    for (task in channel) {
                        println(
                            "Consumidor $consumerId: " +
                            "procesando tarea ${task.id}..."
                        )

                        delay(task.processingTime)

                        println(
                            "Consumidor $consumerId: " +
                            "tarea ${task.id} completada."
                        )

                        tasksProcessed.incrementAndGet()
                    }
                }
            }

            producerJob.join()
            consumers.joinAll()
        }
    } catch (exception: TimeoutCancellationException) {
        println("Se ha alcanzado el tiempo máximo de ejecución.")
    }

    println()
    println("Tareas procesadas: ${tasksProcessed.get()}")
}
```

Cuando se alcanza el tiempo máximo, `withTimeout` cancela el ámbito y las corrutinas que contiene.

La cancelación es cooperativa: las operaciones suspendibles como `delay` responden a ella.

---

# Resumen de las principales funciones y clases

| Elemento | Función |
|---|---|
| `runBlocking` | Crea un ámbito de corrutinas y bloquea el hilo que lo invoca hasta que termina. |
| `launch` | Inicia una corrutina que devuelve un `Job`. |
| `async` | Inicia una corrutina que devuelve un `Deferred` con un resultado. |
| `await()` | Espera el resultado de un `Deferred`. |
| `awaitAll()` | Espera los resultados de varios `Deferred`. |
| `delay()` | Suspende una corrutina durante un tiempo sin bloquear el hilo. |
| `join()` | Espera a que termine un `Job`. |
| `joinAll()` | Espera a que terminen varios `Job`. |
| `Dispatchers.Default` | Contexto adecuado para operaciones intensivas de CPU. |
| `Dispatchers.IO` | Contexto adecuado para operaciones de entrada y salida bloqueantes. |
| `withContext()` | Ejecuta un bloque en otro contexto y devuelve su resultado. |
| `coroutineScope` | Crea un ámbito estructurado que espera a sus corrutinas hijas. |
| `supervisorScope` | Permite que un fallo de una corrutina hija no cancele automáticamente a sus hermanas. |
| `cancel()` | Solicita la cancelación de una corrutina. |
| `cancelAndJoin()` | Solicita la cancelación y espera a que termine. |
| `Mutex` | Permite proteger el acceso concurrente a un recurso compartido. |
| `Channel` | Permite comunicar corrutinas mediante el envío y recepción de elementos. |
| `withTimeout()` | Establece un tiempo máximo de ejecución para un ámbito. |
| `AtomicInteger` | Permite realizar operaciones atómicas sobre un contador compartido. |