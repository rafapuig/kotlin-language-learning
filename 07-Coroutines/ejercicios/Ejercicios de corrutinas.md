# Ejercicios: Corrutinas en Kotlin

Los siguientes ejercicios permiten practicar progresivamente la creación, ejecución, coordinación y gestión de corrutinas en Kotlin.

Salvo que se indique lo contrario, se realizarán como aplicaciones de consola utilizando `runBlocking` como punto de entrada para trabajar con corrutinas.

**Convenciones de nomenclatura:**
- Los identificadores del código (variables, funciones, parámetros, clases y propiedades) deberán escribirse en inglés.
- Los mensajes que se muestren por pantalla deberán estar en español.
- Los comentarios explicativos del código podrán escribirse en español.

---

## Ejercicio 1. Hilos y corrutinas

Crea un programa que simule la ejecución de tres tareas independientes.

Cada tarea deberá:
- Mostrar un mensaje indicando que comienza su ejecución.
- Esperar un tiempo determinado.
- Mostrar un mensaje indicando que ha finalizado.

Utiliza inicialmente tres hilos mediante `Thread` para ejecutar las tareas concurrentemente.

Después, modifica el programa para utilizar corrutinas mediante `launch` y `delay`.

**Requisitos:**

1. La primera tarea durará 2 segundos.
2. La segunda tarea durará 3 segundos.
3. La tercera tarea durará 1 segundo.
4. Cada mensaje deberá identificar la tarea correspondiente.
5. Comprueba que las tareas se solapan en el tiempo.
6. Compara el código obtenido utilizando hilos y utilizando corrutinas.

---

## Ejercicio 2. Simulación de tareas con launch

Desarrolla un programa que simule el funcionamiento de una aplicación que realiza tres operaciones al iniciarse:

- Cargar la configuración.
- Descargar información.
- Comprobar las actualizaciones disponibles.

Cada operación se implementará mediante una función suspendible que simulará su duración utilizando `delay`.

**Requisitos:**

1. La carga de configuración tardará 2 segundos.
2. La descarga de información tardará 4 segundos.
3. La comprobación de actualizaciones tardará 3 segundos.
4. Las tres operaciones deberán iniciarse concurrentemente utilizando `launch`.
5. Cada operación mostrará un mensaje al comenzar y otro al finalizar.
6. El programa principal deberá mostrar un mensaje indicando que la aplicación está realizando las operaciones de inicio.
7. No se permitirá que el programa finalice hasta que hayan terminado las tres operaciones.

---

## Ejercicio 3. Funciones suspend

Implementa un programa que simule la consulta de información de un usuario.

Para ello, crea las siguientes funciones suspendibles:

- `getName()`: espera 2 segundos y devuelve el nombre de un usuario.
- `getAge()`: espera 3 segundos y devuelve su edad.
- `getCity()`: espera 1 segundo y devuelve su ciudad.

Cada función deberá mostrar un mensaje indicando que está realizando la consulta.

Desde la función `main`, utiliza `runBlocking` para invocar las tres funciones de forma secuencial.

Finalmente, muestra la información obtenida.

**Ejemplo de salida:**

```text
Consultando nombre...
Nombre obtenido.

Consultando edad...
Edad obtenida.

Consultando ciudad...
Ciudad obtenida.

Información del usuario:
Nombre: Ana
Edad: 25
Ciudad: Valencia
```

Observa cuánto tiempo tarda el programa en completar las tres consultas.

---

## Ejercicio 4. Operaciones concurrentes con async y await

Modifica el ejercicio anterior para que las tres consultas se realicen concurrentemente.

**Requisitos:**

1. Utiliza `async` para iniciar cada consulta.
2. Guarda los objetos `Deferred` devueltos por las operaciones.
3. Utiliza `await` para obtener los resultados.
4. Muestra la información del usuario cuando estén disponibles los tres resultados.
5. Comprueba cuánto tiempo tarda ahora el programa.

Explica por qué el tiempo total de ejecución es diferente al del ejercicio anterior.

---

## Ejercicio 5. Calculadora de estadísticas

Desarrolla una aplicación que permita calcular diferentes estadísticas de una lista de números enteros.

Implementa las siguientes funciones suspendibles:

- `calculateSum()`: devuelve la suma de todos los números.
- `calculateAverage()`: devuelve la media aritmética.
- `calculateMaximum()`: devuelve el número mayor.
- `calculateMinimum()`: devuelve el número menor.

Cada función simulará un tiempo de procesamiento diferente mediante `delay`.

**Requisitos:**

1. Define una lista de números enteros.
2. Implementa las cuatro funciones.
3. Utiliza `async` para iniciar los cuatro cálculos concurrentemente.
4. Utiliza `await` para obtener los resultados.
5. Muestra los resultados de todos los cálculos.
6. Evita repetir innecesariamente el recorrido de la lista cuando no sea necesario.

---

## Ejercicio 6. Dispatchers

Desarrolla un programa que simule diferentes tipos de operaciones.

Implementa las siguientes tareas:

1. Una operación de cálculo intensivo que genere y procese una gran cantidad de números.
2. Una operación de lectura de un archivo de texto.
3. Una operación que simule una consulta a un servicio externo mediante `delay`.

**Requisitos:**

- La operación de cálculo deberá ejecutarse utilizando `Dispatchers.Default`.
- La lectura del archivo deberá ejecutarse utilizando `Dispatchers.IO`.
- La consulta simulada deberá realizarse mediante una función suspendible.
- Cada operación mostrará el nombre del hilo en el que se está ejecutando.
- Las tres operaciones deberán iniciarse concurrentemente.
- El programa deberá esperar a que todas finalicen.

Para la lectura del archivo puedes utilizar `java.io.File` y leer su contenido mediante una operación bloqueante.

**Importante:** recuerda que `delay` suspende la corrutina, mientras que las operaciones tradicionales de lectura de archivos pueden bloquear el hilo. Por eso es importante distinguir ambos casos.

---

## Ejercicio 7. Cambio de contexto con withContext

Desarrolla una aplicación que permita procesar un archivo de texto.

El programa deberá:

1. Leer el contenido de un archivo.
2. Contar el número de líneas.
3. Contar el número total de palabras.
4. Contar el número total de caracteres.
5. Mostrar las estadísticas obtenidas.

Organiza el programa de manera que:

- La lectura del archivo se realice utilizando `Dispatchers.IO`.
- El procesamiento del texto se realice utilizando `Dispatchers.Default`.
- La función principal de procesamiento utilice `withContext` para cambiar de contexto cuando sea necesario.

Cada operación deberá mostrar el nombre del hilo en el que se ejecuta.

**Requisitos adicionales:**

- Si el archivo no existe, deberá mostrarse un mensaje de error.
- Si el archivo está vacío, los resultados deberán ser cero.
- No se deberá bloquear innecesariamente el hilo desde el que se invoca la función de procesamiento.

---

## Ejercicio 8. Ámbitos y concurrencia estructurada

Desarrolla un programa que simule la generación de un informe a partir de tres fuentes de información.

Implementa las siguientes funciones suspendibles:

- `getSales()`: devuelve el importe total de las ventas.
- `getExpenses()`: devuelve el importe total de los gastos.
- `getTaxes()`: devuelve el importe total de los impuestos.

Cada función deberá simular una consulta mediante `delay` y devolver un valor numérico.

Implementa una función suspendible `generateReport()` que utilice `coroutineScope` para iniciar las tres consultas concurrentemente.

Cuando todas hayan terminado, deberá calcular y devolver el beneficio:

`benefit = sales - expenses - taxes`

Desde `main`, invoca `generateReport()` y muestra el resultado.

**Requisitos:**

1. Las tres consultas deberán ejecutarse concurrentemente.
2. Utiliza `launch` o `async` según corresponda.
3. El ámbito creado mediante `coroutineScope` deberá garantizar que todas las tareas hayan terminado antes de devolver el resultado.
4. La función `generateReport()` no deberá finalizar mientras alguna de sus operaciones siga ejecutándose.

---

## Ejercicio 9. Cancelación de corrutinas

Desarrolla un programa que simule la descarga de un archivo.

La descarga estará dividida en diez partes. Cada parte tardará un segundo en descargarse.

Después de cada parte, el programa mostrará el progreso de la descarga.

**Ejemplo de salida:**

```text
Descargando archivo...
Parte 1 de 10 completada.
Parte 2 de 10 completada.
Parte 3 de 10 completada.
Parte 4 de 10 completada.
Cancelando descarga...
Descarga cancelada.
```

**Requisitos:**

1. Implementa la descarga mediante una corrutina creada con `launch`.
2. Guarda el `Job` devuelto por `launch`.
3. Espera cuatro segundos antes de solicitar la cancelación.
4. Cancela la descarga mediante `cancel()`.
5. Espera a que termine mediante `join()`.
6. Muestra un mensaje indicando que la descarga ha sido cancelada.

**Ampliación:**

Modifica el ejercicio para que el usuario pueda indicar el número de partes que tendrá la descarga y el tiempo que tardará cada una.

---

## Ejercicio 10. Control de excepciones

Desarrolla un programa que simule la consulta de información de varios productos.

Cada producto tendrá:

- Un identificador.
- Un nombre.
- Un precio.

Implementa una función suspendible `getProduct(id: Int)` que simule una consulta mediante `delay`.

La función deberá lanzar una excepción `IllegalArgumentException` cuando se consulte un identificador negativo o igual a cero.

Desde `main`, utiliza `async` para consultar varios productos concurrentemente.

**Requisitos:**

1. Realiza varias consultas con identificadores válidos.
2. Incluye una consulta con un identificador incorrecto.
3. Utiliza `try-catch` para gestionar los errores.
4. Muestra los productos obtenidos correctamente.
5. Muestra un mensaje cuando una consulta produzca un error.

**Ampliación:**

Modifica el programa para que el error de una consulta no provoque la cancelación automática de las demás consultas. Para ello, utiliza un ámbito de supervisión adecuado.

---

## Ejercicio 11. Acceso concurrente a un recurso compartido

Desarrolla un programa que simule una cuenta bancaria.

La cuenta dispondrá de un saldo inicial de 1.000 euros.

Crea las siguientes funciones suspendibles:

- `deposit(amount: Double)`: incrementa el saldo.
- `withdraw(amount: Double)`: reduce el saldo si existe dinero suficiente.

A continuación, crea varias corrutinas que realicen operaciones concurrentemente sobre la misma cuenta.

**Requisitos:**

1. Crea diez corrutinas que ingresen 100 euros cada una.
2. Crea otras diez corrutinas que retiren 50 euros cada una.
3. Simula que cada operación tarda un breve tiempo mediante `delay`.
4. Utiliza un `Mutex` para proteger el acceso al saldo.
5. Espera a que terminen todas las operaciones.
6. Muestra el saldo final.

El resultado final esperado será de 1.500 euros.

**Ampliación:**

Modifica el programa para que las operaciones de retirada se realicen solamente cuando exista saldo suficiente.

Si no hay dinero suficiente, la operación deberá rechazarse y mostrar un mensaje.

---

## Ejercicio 12. Productor y consumidor mediante Channel

Desarrolla un programa que simule un sistema de procesamiento de pedidos.

El programa tendrá dos corrutinas:

- Un productor que genera pedidos.
- Un consumidor que recibe y procesa los pedidos.

Cada pedido estará representado por un número entero que identificará el pedido.

**Requisitos:**

1. Crea un `Channel<Int>` para comunicar ambas corrutinas.
2. El productor deberá generar diez pedidos.
3. Cada pedido se enviará mediante `send()`.
4. El consumidor deberá recibir los pedidos utilizando un bucle `for`.
5. Cada pedido tardará dos segundos en procesarse.
6. El productor deberá cerrar el canal cuando haya enviado todos los pedidos.
7. El consumidor deberá finalizar cuando el canal se haya cerrado y no queden elementos pendientes.
8. Muestra mensajes que permitan identificar cuándo se genera, envía, recibe y procesa cada pedido.

**Ampliación:**

Modifica el programa para que existan dos consumidores que procesen los pedidos concurrentemente.

Comprueba cómo se distribuyen los pedidos entre ambos consumidores.

---

## Ejercicio 13. Proyecto: Simulador de una tienda online

Desarrolla una aplicación de consola que simule el proceso de compra de un producto en una tienda online.

El programa deberá realizar varias operaciones para completar una compra:

1. Consultar los datos del producto.
2. Comprobar la disponibilidad de unidades.
3. Calcular los gastos de envío.
4. Procesar el pago.
5. Generar la confirmación del pedido.

Cada operación se implementará mediante una función suspendible.

### Funciones

Implementa las siguientes funciones:

- `getProduct(id: Int)`: devuelve la información de un producto.
- `checkAvailability(id: Int)`: devuelve si hay unidades disponibles.
- `calculateShipping(postalCode: String)`: devuelve el importe de los gastos de envío.
- `processPayment(amount: Double)`: devuelve si el pago se ha realizado correctamente.
- `generateConfirmation(product: Product)`: genera y devuelve un mensaje de confirmación.

Puedes definir una clase o un `data class` para representar los productos.

### Requisitos

1. Las consultas de información del producto, disponibilidad y gastos de envío deberán iniciarse concurrentemente.
2. Utiliza `async` y `await` para obtener sus resultados.
3. Si no hay unidades disponibles, la compra deberá cancelarse.
4. Si el producto está disponible, se calculará el importe total.
5. El pago deberá realizarse después de obtener toda la información necesaria.
6. Si el pago se completa correctamente, se generará la confirmación.
7. Si se produce algún error, deberá mostrarse un mensaje adecuado.
8. Organiza las operaciones dentro de ámbitos de corrutinas adecuados.
9. Utiliza `withContext` cuando sea necesario cambiar de dispatcher.

### Ejemplo de salida

```text
=== TIENDA ONLINE ===

Consultando información del producto...
Comprobando disponibilidad...
Calculando gastos de envío...

Producto: Teclado mecánico
Precio: 79.99 €
Disponibilidad: Disponible
Gastos de envío: 4.99 €

Importe total: 84.98 €

Procesando pago...
Pago realizado correctamente.

Pedido confirmado.
¡Gracias por tu compra!
```

### Ampliación

Modifica el programa para permitir realizar varias compras concurrentemente.

Cada compra deberá tener su propio identificador y gestionar sus operaciones de manera independiente.

---

## Ejercicio 14. Proyecto: Gestor de descargas

Desarrolla una aplicación que simule la descarga concurrente de varios archivos.

Cada archivo tendrá:

- Un nombre.
- Un tamaño expresado en megabytes.
- Una velocidad de descarga expresada en megabytes por segundo.

El tiempo de descarga se calculará a partir de estos datos.

### Requisitos

1. Define una clase o un `data class` para representar los archivos.
2. Implementa una función suspendible `downloadFile()`.
3. Cada descarga deberá ejecutarse en una corrutina independiente.
4. Utiliza `async` para iniciar varias descargas concurrentemente.
5. Utiliza `awaitAll()` para esperar a que terminen todas.
6. Cada descarga deberá mostrar su progreso.
7. Al finalizar, deberá mostrar el nombre del archivo y el tiempo empleado.
8. El programa deberá mostrar el tiempo total necesario para completar todas las descargas.

### Ampliación

Añade las siguientes funcionalidades:

- Permitir cancelar una descarga concreta.
- Limitar el número máximo de descargas simultáneas.
- Mostrar el número de descargas completadas.
- Mostrar el número de descargas pendientes.
- Gestionar los errores que puedan producirse durante una descarga.

---

## Ejercicio 15. Proyecto: Sistema de procesamiento de tareas

Desarrolla una aplicación que simule un sistema que recibe tareas y las procesa de forma concurrente.

El sistema tendrá tres componentes:

- Un productor que genera tareas.
- Un canal que comunica las tareas.
- Varios consumidores que procesan las tareas.

Cada tarea estará representada por un objeto que contenga:

- Un identificador.
- Una descripción.
- Un tiempo de procesamiento.

### Requisitos

1. Define una clase o un `data class` para representar las tareas.
2. Utiliza un `Channel` para comunicar productor y consumidores.
3. El productor generará un conjunto de tareas.
4. Crea tres consumidores que procesen las tareas concurrentemente.
5. Cada consumidor deberá indicar qué tarea está procesando.
6. Cada tarea deberá tardar el tiempo indicado en completarse.
7. El productor deberá cerrar el canal cuando haya terminado de generar tareas.
8. El programa deberá esperar a que todos los consumidores finalicen.
9. Al terminar, muestra el número total de tareas procesadas.

### Ampliación

Añade un mecanismo para que el sistema pueda cancelar todas las tareas pendientes cuando se alcance un tiempo máximo de ejecución.

---

## Consideraciones generales

En todos los ejercicios se valorará:

- La correcta utilización de las funciones de corrutinas.
- La elección adecuada entre `launch` y `async`.
- La utilización correcta de `await`, `join` y `delay`.
- La separación de las operaciones en funciones suspendibles cuando tenga sentido.
- La elección adecuada de los dispatchers.
- El uso correcto de los ámbitos de corrutinas.
- La gestión de la cancelación y las excepciones.
- La claridad y legibilidad del código.
- La correcta coordinación entre corrutinas.
- El uso de identificadores en inglés y mensajes de salida en español.