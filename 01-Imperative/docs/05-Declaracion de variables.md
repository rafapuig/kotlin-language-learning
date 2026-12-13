# 5. Declaración de variables en Kotlin

Las variables permiten almacenar datos que podemos utilizar a lo largo de la ejecución de un programa.

A diferencia de Java, Kotlin ofrece dos formas principales de declarar variables: `val` y `var`. La diferencia fundamental entre ambas es si permiten o no modificar el valor almacenado después de su inicialización.

## 5.1. Declaración de variables con `val`

La palabra reservada `val` permite declarar una variable cuyo valor no puede modificarse después de su inicialización.

Su sintaxis es:

```kotlin
val variableName: Type = value
```

Por ejemplo:

```kotlin
fun main() {
    val name: String = "Ana"
    val age: Int = 20
    val height: Double = 1.68

    println("Nombre: $name")
    println("Edad: $age")
    println("Altura: $height")
}
```

Una vez inicializada una variable declarada con `val`, no podemos asignarle otro valor:

```kotlin
fun main() {
    val age: Int = 20

    age = 21 // Error de compilación
}
```

El compilador impedirá esta asignación porque `age` se ha declarado con `val`.

Podemos entender `val` como una referencia de solo lectura: podemos consultar su valor tantas veces como queramos, pero no podemos reasignarla.

## 5.2. Declaración de variables con `var`

La palabra reservada `var` permite declarar una variable cuyo valor puede modificarse durante la ejecución del programa.

Su sintaxis es:

```kotlin
var variableName: Type = value
```

Por ejemplo:

```kotlin
fun main() {
    var score: Int = 0

    println("Puntuación inicial: $score")

    score = 10
    println("Nueva puntuación: $score")

    score = 25
    println("Puntuación final: $score")
}
```

También podemos modificar su valor mediante operaciones:

```kotlin
fun main() {
    var counter: Int = 0

    counter++
    counter++
    counter++

    println("Valor del contador: $counter")
}
```

La variable `counter` puede cambiar de valor porque se ha declarado utilizando `var`.

## 5.3. Diferencias entre `val` y `var`

La diferencia fundamental es que `val` no permite reasignar una variable, mientras que `var` sí lo permite.

| Característica | `val` | `var` |
|---|---|---|
| Permite inicialización | Sí | Sí |
| Permite reasignación | No | Sí |
| Es de solo lectura | Sí | No |
| Uso recomendado | Cuando el valor no necesita cambiar | Cuando el valor necesita cambiar |

Por ejemplo:

```kotlin
fun main() {
    val studentName: String = "Laura"
    var studentScore: Int = 8

    studentScore = 9

    println("Estudiante: $studentName")
    println("Calificación: $studentScore")
}
```

En este ejemplo, el nombre del estudiante no cambia, por lo que utilizamos `val`. Sin embargo, su calificación puede modificarse, por lo que utilizamos `var`.

**Recomendación:** utiliza `val` siempre que sea posible y reserva `var` para aquellas situaciones en las que realmente necesites modificar el valor de una variable.

Esta práctica favorece un código más predecible y facilita la detección de errores.

## 5.4. Inicialización de variables

En Kotlin, una variable debe tener un valor antes de poder utilizarse.

Podemos declarar e inicializar una variable en una misma instrucción:

```kotlin
val city: String = "Valencia"
var temperature: Double = 24.5
```

También podemos separar la declaración de la inicialización, siempre que el compilador pueda determinar el tipo de la variable:

```kotlin
fun main() {
    val city: String
    var temperature: Double

    city = "Valencia"
    temperature = 24.5

    println("Ciudad: $city")
    println("Temperatura: $temperature")
}
```

Una variable declarada con `val` sin inicializar puede recibir su valor posteriormente, pero solamente una vez y siempre que el compilador pueda garantizar que se inicializa antes de utilizarla.

Por ejemplo:

```kotlin
fun main() {
    val result: Int

    result = 100

    println("Resultado: $result")
}
```

Sin embargo, no podemos asignarle un segundo valor:

```kotlin
fun main() {
    val result: Int

    result = 100
    result = 200 // Error de compilación
}
```

En el caso de las variables declaradas con `var`, podemos asignarles nuevos valores tantas veces como necesitemos.

## 5.5. Las variables deben respetar su tipo

Una vez declarado el tipo de una variable, solamente podemos asignarle valores compatibles con ese tipo.

Por ejemplo:

```kotlin
fun main() {
    var age: Int = 20

    age = 25       // Correcto
    age = "veinte" // Error de compilación
}
```

Aunque utilicemos `var`, el tipo de la variable no cambia. `var` permite modificar el valor almacenado, pero no modificar el tipo de la variable.

Si necesitamos asignar un valor de otro tipo, tendremos que realizar la conversión correspondiente cuando sea posible:

```kotlin
fun main() {
    var age: Int = 20

    age = "25".toInt()

    println("Edad: $age")
}
```

## 5.6. Variables locales y ámbito

Las variables declaradas dentro de una función o de un bloque de código tienen un ámbito local.

Esto significa que solamente pueden utilizarse dentro del bloque en el que han sido declaradas y en los bloques interiores que dependan de él.

Por ejemplo:

```kotlin
fun main() {
    val name: String = "Ana"

    if (name.isNotEmpty()) {
        val message: String = "Hola, $name"
        println(message)
    }

    println(name)
    // println(message) // Error: message no está disponible aquí
}
```

La variable `name` se declara dentro de `main`, por lo que puede utilizarse en todo el cuerpo de esa función.

En cambio, `message` se declara dentro del bloque `if`, por lo que solamente está disponible dentro de ese bloque.

Más adelante veremos otros ámbitos y formas de declarar propiedades en Kotlin.

## 5.7. Resumen

| Palabra reservada | Significado |
|---|---|
| `val` | Declara una variable de solo lectura que no puede reasignarse. |
| `var` | Declara una variable cuyo valor puede modificarse. |

Ejemplos:

```kotlin
val firstName: String = "Carlos"
val birthYear: Int = 2005

var currentYear: Int = 2026
var age: Int = currentYear - birthYear

currentYear++
age = currentYear - birthYear
```

**Recuerda:**

- Utiliza `val` cuando no necesites reasignar una variable.
- Utiliza `var` cuando necesites modificar su valor.
- El tipo de una variable no cambia aunque esté declarada con `var`.
- Una variable debe inicializarse antes de utilizarse.
- Las variables locales solamente están disponibles dentro de su ámbito.