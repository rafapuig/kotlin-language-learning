# 13. Funciones en Kotlin

## 13.1. Introducción a las funciones

Una función es un bloque de código que realiza una tarea concreta y que puede ejecutarse tantas veces como sea necesario mediante una llamada.

Las funciones permiten dividir un programa en partes más pequeñas, cada una de ellas encargada de una responsabilidad específica.

Por ejemplo, un programa que calcula el precio final de un producto podría organizarse en varias funciones:

- Una función para solicitar el precio inicial.
- Otra para calcular el descuento.
- Otra para calcular el precio final.
- Otra para mostrar el resultado.

### Ventajas de utilizar funciones

El uso de funciones aporta varias ventajas:

- **Reutilización del código:** permite ejecutar una misma operación desde distintos lugares del programa sin tener que repetir las instrucciones.
- **Organización:** facilita dividir un problema complejo en tareas más pequeñas.
- **Legibilidad:** permite comprender mejor el propósito de cada parte del programa.
- **Mantenimiento:** facilita localizar y corregir errores.
- **Abstracción:** permite utilizar una operación sin necesidad de conocer todos los detalles de su implementación.

### Funciones y métodos

En Kotlin podemos definir funciones directamente en un archivo, sin necesidad de incluirlas dentro de una clase.

Esto supone una diferencia importante respecto a Java, donde tradicionalmente los métodos deben declararse dentro de una clase.

En Kotlin podemos encontrar:

- **Funciones de nivel superior (*top-level functions*):** se declaran directamente en un archivo, fuera de cualquier clase u objeto.
- **Funciones miembro:** se declaran dentro de una clase u objeto y forman parte de ellos.

Aunque habitualmente utilizaremos el término función para referirnos a ambas, podemos utilizar el término método cuando queramos destacar que una función pertenece a una clase u objeto.

### Funciones de la biblioteca estándar y funciones propias

Kotlin proporciona numerosas funciones que podemos utilizar directamente o a través de sus bibliotecas.

Por ejemplo:

- `println()`: muestra información por consola.
- `readln()`: lee una línea introducida por el usuario.
- `maxOf()`: devuelve el mayor de varios valores.
- `minOf()`: devuelve el menor de varios valores.

También podemos definir nuestras propias funciones para resolver las necesidades concretas de nuestros programas.

---

## 13.2. Declaración y llamada de funciones

Para declarar una función en Kotlin utilizamos la palabra reservada `fun`.

La estructura general es la siguiente:

```kotlin
fun functionName() {
    // Instrucciones de la función
}
```

Una declaración de función está formada por:

- La palabra reservada `fun`.
- El nombre de la función.
- Los paréntesis, que pueden contener los parámetros.
- El cuerpo de la función, delimitado por llaves.

Por ejemplo:

```kotlin
fun showMessage() {
    println("Bienvenido al programa")
}
```

Esta declaración define una función llamada `showMessage()` que muestra un mensaje por consola.

Sin embargo, declarar una función no significa que se ejecute. Para ejecutarla debemos realizar una llamada.

### Llamada a una función

Para llamar a una función escribimos su nombre seguido de los paréntesis:

```kotlin
fun showMessage() {
    println("Bienvenido al programa")
}

fun main() {
    showMessage()
}
```

Cuando se ejecuta `main()`, se realiza una llamada a `showMessage()`.

El flujo de ejecución funciona de la siguiente manera:

1. Comienza la ejecución de `main()`.
2. Se encuentra la llamada a `showMessage()`.
3. Se suspende temporalmente la ejecución de `main()`.
4. Se ejecutan las instrucciones de `showMessage()`.
5. Cuando termina la función, se regresa al punto desde el que fue llamada.
6. Continúa la ejecución de `main()`.

Una función puede llamarse tantas veces como sea necesario:

```kotlin
fun showMessage() {
    println("Bienvenido al programa")
}

fun main() {
    showMessage()
    println("Continuamos con el programa")
    showMessage()
}
```

### Funciones con parámetros

Una función puede recibir información para utilizarla durante su ejecución.

Los parámetros se declaran entre los paréntesis, indicando su nombre y su tipo:

```kotlin
fun showMessage(name: String) {
    println("Hola, $name")
}

fun main() {
    showMessage("Ana")
    showMessage("Carlos")
}
```

En este ejemplo, la función `showMessage()` recibe un parámetro llamado `name`, de tipo `String`.

Cada vez que se llama a la función, podemos proporcionarle un valor diferente.

### Funciones con varios parámetros

Una función puede recibir tantos parámetros como necesite. Se separan mediante comas:

```kotlin
fun showUser(name: String, age: Int) {
    println("Nombre: $name")
    println("Edad: $age")
}

fun main() {
    showUser("Ana", 25)
    showUser("Carlos", 32)
}
```

Cada parámetro tiene su propio nombre y tipo.

### Llamadas entre funciones

Una función puede llamar a otras funciones, lo que permite organizar el programa en diferentes niveles de responsabilidad.

```kotlin
fun showHeader() {
    println("====================")
    println("    MI PROGRAMA")
    println("====================")
}

fun showContent() {
    println("Contenido del programa")
}

fun showFooter() {
    println("====================")
}

fun main() {
    showHeader()
    showContent()
    showFooter()
}
```

La función `main()` coordina la ejecución de las demás funciones.

---

## 13.3. Parámetros y argumentos

Aunque a menudo se utilizan indistintamente, los términos parámetro y argumento tienen significados diferentes.

- **Parámetro:** es una variable declarada en la definición de una función. Representa un dato que la función necesita recibir.
- **Argumento:** es el valor concreto que proporcionamos cuando llamamos a la función.

Por ejemplo:

```kotlin
fun calculateArea(width: Double, height: Double) {
    val area = width * height
    println("El área es $area")
}

fun main() {
    calculateArea(5.0, 3.0)
}
```

En la declaración:

```kotlin
fun calculateArea(width: Double, height: Double)
```

`width` y `height` son los parámetros.

En la llamada:

```kotlin
calculateArea(5.0, 3.0)
```

`5.0` y `3.0` son los argumentos.

### Argumentos posicionales

De forma predeterminada, los argumentos se asignan a los parámetros según su posición en la llamada.

```kotlin
fun showUser(name: String, age: Int) {
    println("Nombre: $name")
    println("Edad: $age")
}

fun main() {
    showUser("Ana", 25)
}
```

El primer argumento se asigna al primer parámetro y el segundo al segundo parámetro.

Por tanto, el orden de los argumentos es importante:

```kotlin
showUser("Ana", 25)
```

No equivale a:

```kotlin
showUser(25, "Ana")
```

La segunda llamada no es válida porque los tipos de los argumentos no coinciden con los tipos de los parámetros correspondientes.

### Argumentos con nombre (*named arguments*)

Kotlin permite indicar explícitamente el nombre del parámetro al que queremos asignar cada argumento.

```kotlin
fun showUser(name: String, age: Int) {
    println("Nombre: $name")
    println("Edad: $age")
}

fun main() {
    showUser(name = "Ana", age = 25)
}
```

Esta forma de llamar a una función se conoce como *named arguments* o argumentos con nombre.

Su principal ventaja es que permite identificar fácilmente qué representa cada argumento.

Además, cuando utilizamos argumentos con nombre, podemos cambiar su orden:

```kotlin
showUser(age = 25, name = "Ana")
```

El resultado es el mismo que en la llamada anterior.

También podemos combinar argumentos posicionales y argumentos con nombre, siempre que los posicionales aparezcan antes que los argumentos con nombre:

```kotlin
fun showProduct(name: String, price: Double, stock: Int) {
    println("Producto: $name")
    println("Precio: $price")
    println("Unidades disponibles: $stock")
}

fun main() {
    showProduct("Teclado", price = 29.99, stock = 15)
}
```

---

## 13.4. Valores de retorno

Hasta ahora hemos utilizado funciones que realizan una operación, pero no devuelven ningún resultado al lugar desde el que fueron llamadas.

Sin embargo, una función también puede calcular un valor y devolverlo para que el programa pueda utilizarlo.

Para ello utilizamos la instrucción `return`.

### Declaración del tipo de retorno

En Kotlin, el tipo de retorno se indica después de los paréntesis de la función, utilizando dos puntos:

```kotlin
fun functionName(): ReturnType {
    // Instrucciones
    return value
}
```

Por ejemplo:

```kotlin
fun calculateSum(): Int {
    val result = 10 + 20
    return result
}
```

En este caso:

- `Int` indica que la función devuelve un valor de tipo entero.
- `return` devuelve el resultado de la operación.
- El valor devuelto debe ser compatible con el tipo de retorno declarado.

### Utilización del valor devuelto

El valor devuelto por una función puede almacenarse en una variable, utilizarse en una expresión o pasarse como argumento a otra función.

```kotlin
fun calculateSum(): Int {
    return 10 + 20
}

fun main() {
    val result = calculateSum()

    println("El resultado es $result")
}
```

También podemos utilizar directamente el resultado:

```kotlin
println("El resultado es ${calculateSum()}")
```

### Funciones con parámetros y valor de retorno

Es habitual que una función reciba datos, realice una operación y devuelva el resultado.

```kotlin
fun calculateArea(width: Double, height: Double): Double {
    return width * height
}

fun main() {
    val area = calculateArea(5.0, 3.0)

    println("El área del rectángulo es $area")
}
```

La función recibe dos valores de tipo `Double` y devuelve otro valor del mismo tipo.

### La instrucción `return`

La instrucción `return` finaliza inmediatamente la ejecución de la función y devuelve el valor indicado.

Por tanto, cualquier instrucción situada después de un `return` que se ejecute incondicionalmente no llegará a ejecutarse.

```kotlin
fun checkAge(age: Int): String {
    if (age >= 18) {
        return "Mayor de edad"
    }

    return "Menor de edad"
}
```

En este ejemplo, dependiendo de la condición, la función devuelve uno de los dos mensajes.

### Funciones que no devuelven un resultado: `Unit`

Cuando una función no necesita devolver un resultado, su tipo de retorno es `Unit`.

Por ejemplo:

```kotlin
fun showMessage(): Unit {
    println("Hola, Kotlin")
}
```

En este caso, la función realiza una operación, pero no proporciona un resultado que podamos utilizar.

El tipo `Unit` es el equivalente aproximado a `void` en Java.

En Kotlin podemos omitir la indicación de `Unit`, ya que el compilador lo considera el tipo de retorno predeterminado cuando no se especifica otro:

```kotlin
fun showMessage() {
    println("Hola, Kotlin")
}
```

Ambas declaraciones son equivalentes.

### Diferencia entre `Unit` y `Nothing`

Aunque ambos tipos están relacionados con funciones que no proporcionan un valor útil al código que las llama, representan situaciones diferentes.

- `Unit` indica que la función termina normalmente, pero no devuelve un resultado significativo.
- `Nothing` indica que la función nunca termina normalmente devolviendo el control al código que la llamó.

Por ejemplo:

```kotlin
fun showMessage(): Unit {
    println("Hola")
}

fun fail(): Nothing {
    throw IllegalStateException("Se ha producido un error")
}
```

La primera función termina normalmente después de mostrar el mensaje.

La segunda función lanza una excepción y no llega a devolver el control de manera normal.

El tipo `Nothing` también puede aparecer en funciones que no terminan nunca, por ejemplo, porque contienen un bucle infinito.

---

## 13.5. Funciones con cuerpo de expresión

En Kotlin podemos declarar funciones utilizando dos formas diferentes:

- Funciones con cuerpo de bloque.
- Funciones con cuerpo de expresión.

### Funciones con cuerpo de bloque

Es la forma que hemos utilizado hasta ahora.

El cuerpo de la función está delimitado por llaves y puede contener varias instrucciones.

```kotlin
fun calculateSum(a: Int, b: Int): Int {
    val result = a + b
    return result
}
```

### Funciones con cuerpo de expresión

Cuando una función contiene una única expresión que determina su resultado, podemos utilizar una sintaxis más compacta mediante el signo `=`.

```kotlin
fun calculateSum(a: Int, b: Int): Int = a + b
```

En este caso, el resultado de la expresión se convierte automáticamente en el valor devuelto por la función.

No es necesario utilizar `return` ni delimitar el cuerpo mediante llaves.

### Inferencia del tipo de retorno

Cuando utilizamos un cuerpo de expresión, Kotlin puede deducir automáticamente el tipo de retorno a partir de la expresión.

Por tanto, podemos omitir la declaración del tipo:

```kotlin
fun calculateSum(a: Int, b: Int) = a + b
```

El compilador deduce que la función devuelve un `Int`, porque ese es el tipo resultante de la expresión `a + b`.

Otros ejemplos:

```kotlin
fun calculateArea(width: Double, height: Double) = width * height

fun isAdult(age: Int) = age >= 18

fun getWelcomeMessage(name: String) = "Bienvenido, $name"
```

En estos ejemplos, el compilador deduce respectivamente los tipos `Double`, `Boolean` y `String`.

### ¿Cuándo utilizar cada forma?

Las funciones con cuerpo de bloque son especialmente adecuadas cuando necesitamos ejecutar varias instrucciones o realizar operaciones que requieren diferentes pasos.

Las funciones con cuerpo de expresión resultan muy útiles cuando la función realiza una operación sencilla y devuelve directamente su resultado.

---

## 13.6. Parámetros con valores predeterminados

Kotlin permite asignar un valor predeterminado a los parámetros de una función.

Esto significa que, si al llamar a la función no proporcionamos un argumento para ese parámetro, se utilizará automáticamente el valor establecido en su declaración.

Por ejemplo:

```kotlin
fun showMessage(name: String, language: String = "es") {
    if (language == "es") {
        println("Hola, $name")
    } else {
        println("Hello, $name")
    }
}

fun main() {
    showMessage("Ana")
    showMessage("Carlos", "en")
}
```

En la primera llamada no se proporciona el argumento `language`, por lo que se utiliza su valor predeterminado, `"es"`.

En la segunda llamada se proporciona explícitamente `"en"`.

### Varios parámetros con valores predeterminados

Podemos definir valores predeterminados para varios parámetros de una misma función.

```kotlin
fun createUser(
    name: String,
    age: Int = 18,
    active: Boolean = true
) {
    println("Nombre: $name")
    println("Edad: $age")
    println("Usuario activo: $active")
}

fun main() {
    createUser("Ana")
    createUser("Carlos", 25)
    createUser("Laura", 30, false)
}
```

En las llamadas anteriores:

- La primera utiliza los valores predeterminados de `age` y `active`.
- La segunda proporciona `age`, pero utiliza el valor predeterminado de `active`.
- La tercera proporciona los tres argumentos.

### Omisión de parámetros intermedios

Cuando queremos omitir un parámetro que tiene un valor predeterminado, pero proporcionar otro posterior, podemos utilizar argumentos con nombre.

```kotlin
fun createUser(
    name: String,
    age: Int = 18,
    active: Boolean = true
) {
    println("Nombre: $name")
    println("Edad: $age")
    println("Usuario activo: $active")
}

fun main() {
    createUser("Ana", active = false)
}
```

En este caso se utiliza el valor predeterminado de `age`, pero se establece explícitamente `active` a `false`.

### Ventajas de los valores predeterminados

Los valores predeterminados permiten reducir el número de llamadas que necesitamos declarar y simplifican el uso de las funciones.

También pueden evitar la necesidad de crear varias versiones de una función que realizan esencialmente la misma operación, pero con diferentes combinaciones de argumentos.

---

## 13.7. Número variable de argumentos (`vararg`)

En ocasiones necesitamos que una función pueda recibir un número variable de argumentos.

Por ejemplo, una función que calcula la media de varios números no debería necesitar una declaración diferente para dos, tres o cuatro valores.

Kotlin permite resolver esta situación mediante el modificador `vararg`.

### Declaración de parámetros `vararg`

Para declarar un parámetro que puede recibir un número variable de argumentos utilizamos la palabra reservada `vararg`.

```kotlin
fun calculateSum(vararg numbers: Int): Int {
    var sum = 0

    for (number in numbers) {
        sum += number
    }

    return sum
}
```

En este ejemplo, `numbers` puede recibir cualquier cantidad de valores de tipo `Int`.

Podemos llamar a la función proporcionando diferentes cantidades de argumentos:

```kotlin
fun main() {
    println(calculateSum(10, 20))
    println(calculateSum(5, 10, 15))
    println(calculateSum(1, 2, 3, 4, 5))
}
```

El parámetro `numbers` se comporta dentro de la función como una colección de elementos del tipo indicado. En este caso, como un `IntArray`.

Podemos recorrer sus elementos mediante un bucle `for`, acceder a ellos mediante índices y consultar su propiedad `size`.

### Un parámetro `vararg` junto a otros parámetros

Una función puede combinar parámetros normales con un parámetro `vararg`.

```kotlin
fun showNumbers(title: String, vararg numbers: Int) {
    println(title)

    for (number in numbers) {
        println(number)
    }
}

fun main() {
    showNumbers("Números recibidos:", 10, 20, 30, 40)
}
```

El parámetro `title` recibe un único argumento y `numbers` recibe todos los argumentos restantes.

Si declaramos otros parámetros después del parámetro `vararg`, tendremos que utilizar argumentos con nombre para proporcionar valores a esos parámetros posteriores.

### Operador de propagación (`*`)

También podemos pasar a una función `vararg` los elementos de un array existente.

Para ello utilizamos el operador de propagación `*`.

```kotlin
fun calculateSum(vararg numbers: Int): Int {
    var sum = 0

    for (number in numbers) {
        sum += number
    }

    return sum
}

fun main() {
    val values = intArrayOf(10, 20, 30, 40)

    val result = calculateSum(*values)

    println("La suma es $result")
}
```

El operador `*` permite que los elementos del array se pasen individualmente como argumentos de la función.

No debemos confundir esta operación con pasar el array como un único argumento: el operador de propagación permite adaptar sus elementos al parámetro `vararg`.

---

## 13.8. Sobrecarga de funciones

Kotlin permite declarar varias funciones con el mismo nombre siempre que sus listas de parámetros sean diferentes.

Esta característica se conoce como sobrecarga de funciones (*function overloading*).

La sobrecarga permite utilizar un mismo nombre para representar operaciones relacionadas que trabajan con diferentes tipos o cantidades de datos.

### Sobrecarga según el número de parámetros

Podemos declarar varias funciones con el mismo nombre y distinto número de parámetros.

```kotlin
fun calculateSum(a: Int, b: Int): Int {
    return a + b
}

fun calculateSum(a: Int, b: Int, c: Int): Int {
    return a + b + c
}

fun main() {
    println(calculateSum(10, 20))
    println(calculateSum(10, 20, 30))
}
```

El compilador selecciona la función adecuada según los argumentos proporcionados en cada llamada.

### Sobrecarga según el tipo de los parámetros

También podemos utilizar el mismo nombre para funciones cuyos parámetros tienen tipos diferentes.

```kotlin
fun calculateSum(a: Int, b: Int): Int {
    return a + b
}

fun calculateSum(a: Double, b: Double): Double {
    return a + b
}

fun main() {
    println(calculateSum(10, 20))
    println(calculateSum(10.5, 20.3))
}
```

En este caso, el compilador selecciona una u otra función según los tipos de los argumentos.

### Sobrecarga según el orden de los tipos

El orden de los parámetros también puede permitir diferenciar funciones sobrecargadas.

```kotlin
fun showData(name: String, age: Int) {
    println("Nombre: $name, edad: $age")
}

fun showData(age: Int, name: String) {
    println("Edad: $age, nombre: $name")
}
```

Aunque ambas funciones reciben los mismos tipos de datos, el orden de los parámetros es diferente.

### ¿Es suficiente cambiar el tipo de retorno?

No. El tipo de retorno no permite distinguir dos funciones sobrecargadas.

Por ejemplo, no podemos declarar simultáneamente:

```kotlin
fun calculate(a: Int, b: Int): Int {
    return a + b
}

// Esta declaración produciría un error de sobrecarga.
fun calculate(a: Int, b: Int): Double {
    return (a + b).toDouble()
}
```

Ambas funciones tienen exactamente la misma lista de parámetros. La única diferencia es el tipo de retorno, y eso no es suficiente para definir una sobrecarga válida.

### Sobrecarga y parámetros predeterminados

La sobrecarga y los parámetros predeterminados son mecanismos diferentes.

Con la sobrecarga declaramos varias funciones con el mismo nombre y distintas listas de parámetros.

Con los valores predeterminados declaramos una única función cuyos parámetros pueden utilizar valores establecidos previamente.

Por ejemplo, estas dos funciones representan una sobrecarga:

```kotlin
fun showMessage(name: String) {
    println("Hola, $name")
}

fun showMessage(name: String, age: Int) {
    println("Hola, $name. Tienes $age años")
}
```

Podríamos conseguir una parte de ese comportamiento mediante un parámetro predeterminado:

```kotlin
fun showMessage(name: String, age: Int = 0) {
    if (age == 0) {
        println("Hola, $name")
    } else {
        println("Hola, $name. Tienes $age años")
    }
}
```

La elección dependerá de si realmente necesitamos comportamientos diferentes o simplemente queremos permitir omitir algunos argumentos.

Es importante tener cuidado al combinar sobrecargas y parámetros predeterminados, ya que determinadas llamadas pueden resultar ambiguas para el compilador.

---

## 13.9. Ámbito y organización de funciones

En Kotlin podemos declarar funciones en diferentes ubicaciones. El lugar donde se declara una función determina desde dónde puede utilizarse y qué elementos puede consultar.

### Funciones de nivel superior (*top-level functions*)

Como hemos visto, Kotlin permite declarar funciones directamente en un archivo, sin necesidad de incluirlas dentro de una clase.

```kotlin
fun calculateSum(a: Int, b: Int): Int {
    return a + b
}

fun main() {
    val result = calculateSum(10, 20)
    println("La suma es $result")
}
```

`calculateSum()` es una función de nivel superior.

Este tipo de funciones facilita organizar el código sin tener que crear clases únicamente para agrupar operaciones.

### Funciones locales

También podemos declarar una función dentro de otra función.

Estas funciones se conocen como funciones locales.

```kotlin
fun processNumbers() {

    fun calculateSquare(number: Int): Int {
        return number * number
    }

    val result = calculateSquare(5)

    println("El cuadrado es $result")
}
```

En este ejemplo, `calculateSquare()` está declarada dentro de `processNumbers()`.

Una función local solamente puede utilizarse dentro del ámbito en el que ha sido declarada.

Por tanto, no podemos llamar a `calculateSquare()` directamente desde `main()`.

### Acceso a variables externas

Las funciones locales pueden acceder a las variables declaradas en la función que las contiene.

```kotlin
fun showUser() {
    val name = "Ana"

    fun showMessage() {
        println("Hola, $name")
    }

    showMessage()
}
```

La función local `showMessage()` puede utilizar la variable `name`, aunque no esté declarada dentro de ella.

Esto permite crear funciones auxiliares que trabajan con los datos de la función que las contiene.

### Organización en archivos

Podemos organizar las funciones de un proyecto distribuyéndolas en diferentes archivos Kotlin.

Por ejemplo, podríamos tener:

```text
src/
└── main/
    └── kotlin/
        ├── Main.kt
        ├── MathUtils.kt
        └── StringUtils.kt
```

En `MathUtils.kt` podríamos declarar funciones relacionadas con operaciones matemáticas:

```kotlin
fun calculateSum(a: Int, b: Int): Int {
    return a + b
}

fun calculateProduct(a: Int, b: Int): Int {
    return a * b
}
```

En `StringUtils.kt` podríamos declarar funciones relacionadas con cadenas:

```kotlin
fun getInitials(firstName: String, lastName: String): String {
    return "${firstName[0]}${lastName[0]}"
}
```

Desde otros archivos del mismo paquete podemos utilizar estas funciones directamente.

Si las funciones pertenecen a paquetes diferentes, tendremos que utilizar las correspondientes declaraciones `import`.

Esta organización permite mantener el código ordenado y separar las operaciones según su responsabilidad.

---

## 13.10. Recursividad

La recursividad es una técnica de programación en la que una función se llama a sí misma para resolver un problema.

Una función recursiva divide un problema en otros problemas más pequeños del mismo tipo hasta alcanzar una situación que puede resolverse directamente.

Para construir una función recursiva necesitamos dos elementos fundamentales:

- **Caso base:** condición que permite finalizar la recursividad.
- **Caso recursivo:** parte de la función que realiza una nueva llamada a sí misma.

Si no existe un caso base adecuado, la función puede continuar llamándose indefinidamente hasta producir un desbordamiento de la pila (*StackOverflowError*).

### Ejemplo: cuenta atrás

Podemos implementar una cuenta atrás mediante una función recursiva:

```kotlin
fun countdown(number: Int) {
    if (number <= 0) {
        println("¡Fin!")
    } else {
        println(number)
        countdown(number - 1)
    }
}

fun main() {
    countdown(5)
}
```

En este ejemplo:

- El caso base se alcanza cuando `number` es menor o igual que cero.
- El caso recursivo muestra el número actual y llama de nuevo a `countdown()`, decrementando el valor.

### Ejemplo: cálculo del factorial

El factorial de un número entero no negativo se define como el producto de todos los enteros positivos menores o iguales que él.

Por ejemplo:

\[
5! = 5 \cdot 4 \cdot 3 \cdot 2 \cdot 1 = 120
\]

También podemos expresar el factorial mediante una definición recursiva:

\[
n! =
\begin{cases}
1 & \text{si } n = 0 \\
n \cdot (n-1)! & \text{si } n > 0
\end{cases}
\]

Su implementación en Kotlin sería:

```kotlin
fun factorial(number: Int): Int {
    if (number == 0) {
        return 1
    }

    return number * factorial(number - 1)
}

fun main() {
    val result = factorial(5)

    println("El factorial es $result")
}
```

La función se llama repetidamente con valores cada vez menores hasta alcanzar el caso base.

### Riesgos de la recursividad

La recursividad puede simplificar determinados algoritmos, pero también presenta algunos inconvenientes:

- Cada llamada necesita espacio en la pila de ejecución.
- Una recursividad demasiado profunda puede provocar un `StackOverflowError`.
- Puede resultar más difícil seguir el flujo de ejecución.
- En determinados problemas, una solución iterativa puede ser más eficiente.

Por tanto, debemos utilizarla cuando realmente aporte claridad o simplifique la solución.

### Recursividad de cola (`tailrec`)

Kotlin proporciona el modificador `tailrec` para determinadas funciones recursivas.

Una función puede utilizar este modificador cuando su última operación es una llamada recursiva a sí misma.

Esto se conoce como recursividad de cola (*tail recursion*).

El compilador puede transformar estas llamadas recursivas en un proceso iterativo, evitando que se acumulen llamadas en la pila.

Por ejemplo, podemos implementar el factorial utilizando un acumulador:

```kotlin
tailrec fun factorial(
    number: Int,
    accumulator: Long = 1L
): Long {
    if (number <= 1) {
        return accumulator
    }

    return factorial(number - 1, accumulator * number)
}

fun main() {
    val result = factorial(5)

    println("El factorial es $result")
}
```

En este caso, la llamada recursiva es la última operación de la función:

```kotlin
return factorial(number - 1, accumulator * number)
```

El compilador puede optimizar esta recursividad y convertirla en un bucle.

Es importante destacar que no todas las funciones recursivas pueden utilizar `tailrec`. Por ejemplo, la implementación anterior del factorial no es de cola porque después de la llamada recursiva todavía tiene que multiplicar el resultado por `number`.

---

## 13.11. Funciones de extensión (*extension functions*)

Kotlin permite añadir nuevas funciones a tipos existentes sin necesidad de modificar su código fuente ni crear una clase derivada.

Esta característica se conoce como funciones de extensión (*extension functions*).

Por ejemplo, podemos crear una función que permita obtener el número de caracteres de una cadena, aunque `String` ya sea una clase proporcionada por la biblioteca estándar.

### Declaración de una función de extensión

La sintaxis general es la siguiente:

```kotlin
fun ReceiverType.functionName(parameters): ReturnType {
    // Cuerpo de la función
}
```

El tipo situado antes del nombre de la función es el tipo receptor (*receiver type*).

La función se comporta sintácticamente como si perteneciera a ese tipo.

Por ejemplo:

```kotlin
fun String.addExclamation(): String {
    return "$this!"
}

fun main() {
    val message = "Hola"
    println(message.addExclamation())
}
```

En este ejemplo:

- `String` es el tipo receptor.
- `addExclamation()` es el nombre de la función de extensión.
- `this` hace referencia al objeto receptor sobre el que se invoca la función.

Podemos llamar a la función utilizando la sintaxis habitual de acceso mediante punto:

```kotlin
val message = "Hola"

println(message.addExclamation())
```

### Funciones de extensión con parámetros

Una función de extensión también puede recibir parámetros normales.

```kotlin
fun Int.isGreaterThan(value: Int): Boolean {
    return this > value
}

fun main() {
    val number = 15

    println(number.isGreaterThan(10))
    println(number.isGreaterThan(20))
}
```

En este caso, `this` representa el entero sobre el que se realiza la llamada.

El parámetro `value` representa el valor con el que queremos compararlo.

### Ejemplo: extensión para calcular el doble

Podemos crear una función de extensión para el tipo `Int`:

```kotlin
fun Int.double(): Int {
    return this * 2
}

fun main() {
    val number = 10

    println("El doble es ${number.double()}")
}
```

La llamada:

```kotlin
number.double()
```

es una forma de utilizar la función de extensión sobre el valor almacenado en `number`.

### Funciones de extensión y funciones miembro

Aunque una función de extensión parece incorporarse al tipo receptor, no modifica realmente la clase original.

Las funciones de extensión tienen algunas limitaciones importantes:

- No pueden acceder directamente a los miembros privados o protegidos del tipo receptor.
- No modifican la clase original.
- No permiten sobrescribir funciones miembro.
- Si existe una función miembro con la misma firma, la función miembro tiene prioridad sobre la extensión.

Por ejemplo, si una clase ya dispone de una función miembro llamada `showMessage()`, una función de extensión con el mismo nombre y parámetros no sustituye a la función original.

### ¿Para qué sirven las funciones de extensión?

Son especialmente útiles para:

- Añadir operaciones auxiliares a tipos existentes.
- Crear funciones que mejoren la legibilidad del código.
- Agrupar operaciones relacionadas con determinados tipos.
- Ampliar la funcionalidad de clases de bibliotecas externas sin modificarlas.

En Android y Jetpack Compose encontraremos numerosas funciones de extensión, por lo que es importante comprender esta característica del lenguaje.

---

## 13.12. Funciones infijas (*infix functions*)

Kotlin permite declarar determinadas funciones para que puedan invocarse utilizando una sintaxis infija, es decir, colocando el nombre de la función entre el objeto receptor y el argumento.

Para ello utilizamos el modificador `infix`.

### Declaración de una función infija

Una función infija debe cumplir los siguientes requisitos:

- Debe ser una función miembro o una función de extensión.
- Debe recibir exactamente un parámetro.
- El parámetro no puede ser `vararg`.
- El parámetro no puede tener un valor predeterminado.

Por ejemplo, podemos definir una función de extensión para el tipo `Int`:

```kotlin
infix fun Int.isGreaterThan(value: Int): Boolean {
    return this > value
}
```

Esta función recibe un número como receptor y otro número como argumento.

### Llamada mediante sintaxis infija

Podemos llamar a la función utilizando la sintaxis habitual:

```kotlin
val result = 10.isGreaterThan(5)
```

Pero, al haberla declarado como `infix`, también podemos utilizar esta otra sintaxis:

```kotlin
val result = 10 isGreaterThan 5
```

Ambas llamadas son equivalentes.

La segunda forma resulta más próxima a una expresión del lenguaje natural.

### Ejemplo: comprobar si un número está entre otros dos

Podemos definir una función infija que compruebe si un número se encuentra dentro de un intervalo.

```kotlin
infix fun Int.isBetween(range: IntRange): Boolean {
    return this in range
}

fun main() {
    val number = 15

    println(number isBetween 10..20)
    println(number isBetween 20..30)
}
```

En este ejemplo, `isBetween` recibe un `IntRange` como argumento.

La llamada:

```kotlin
number isBetween 10..20
```

permite expresar la operación de una forma más legible.

### Consideraciones sobre las funciones infijas

Las funciones infijas pueden mejorar la legibilidad cuando representan operaciones sencillas y expresivas.

Sin embargo, no conviene utilizarlas indiscriminadamente.

Es importante que el nombre de la función permita comprender claramente la operación que realiza.

Además, las llamadas infijas tienen una precedencia determinada dentro de las expresiones. Por ello, cuando combinemos varias operaciones, puede ser conveniente utilizar paréntesis para evitar ambigüedades.

Por ejemplo:

```kotlin
val result = (10 isGreaterThan 5) && (20 isGreaterThan 15)
```

La sintaxis infija debe utilizarse cuando realmente aporte claridad, no simplemente para reducir caracteres.

---

## Resumen del tema

En este tema hemos estudiado las principales características de las funciones en Kotlin:

| Concepto | Descripción |
|---|---|
| `fun` | Palabra reservada para declarar funciones. |
| Parámetros | Variables declaradas en la definición de una función. |
| Argumentos | Valores proporcionados al llamar a una función. |
| `return` | Devuelve un valor y finaliza la ejecución de la función. |
| `Unit` | Tipo de retorno de las funciones que no devuelven un resultado significativo. |
| `Nothing` | Tipo que representa funciones que no terminan normalmente. |
| Cuerpo de expresión | Permite declarar funciones mediante una expresión precedida por `=`. |
| Valores predeterminados | Permiten omitir argumentos en las llamadas. |
| `vararg` | Permite recibir un número variable de argumentos. |
| `*` | Operador de propagación para pasar los elementos de un array a un parámetro `vararg`. |
| Sobrecarga | Permite declarar funciones con el mismo nombre y diferentes listas de parámetros. |
| Funciones locales | Funciones declaradas dentro de otras funciones. |
| Recursividad | Técnica en la que una función se llama a sí misma. |
| `tailrec` | Permite al compilador optimizar determinadas funciones recursivas de cola. |
| Funciones de extensión | Permiten añadir operaciones a tipos existentes sin modificar sus clases. |
| `infix` | Permite invocar determinadas funciones utilizando una sintaxis infija. |

Las funciones constituyen uno de los mecanismos fundamentales para organizar y estructurar los programas. Su dominio será especialmente importante cuando abordemos posteriormente la programación funcional y el desarrollo de aplicaciones con Kotlin y Jetpack Compose.