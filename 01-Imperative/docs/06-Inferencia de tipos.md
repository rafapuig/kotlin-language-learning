# 6. Inferencia de tipos y declaraciones explícitas en Kotlin

Kotlin es un lenguaje de tipado estático. Esto significa que el compilador conoce el tipo de cada variable durante la compilación y comprueba que las operaciones que realizamos sean compatibles con él.

Sin embargo, a diferencia de Java, Kotlin no siempre necesita que indiquemos explícitamente el tipo de una variable. En muchos casos, el compilador puede deducirlo automáticamente a partir del valor que le asignamos.

Esta característica se conoce como **inferencia de tipos** (*type inference*).

## 6.1. Declaración explícita del tipo

Cuando declaramos una variable, podemos indicar expresamente su tipo utilizando dos puntos (`:`) después del nombre de la variable.

La sintaxis general es:

```kotlin
val variableName: Type = value
```

Por ejemplo:

```kotlin
fun main() {
    val name: String = "Ana"
    val age: Int = 20
    val height: Double = 1.68
    val isStudent: Boolean = true

    println("Nombre: $name")
    println("Edad: $age")
    println("Altura: $height")
    println("¿Es estudiante?: $isStudent")
}
```

En este caso, hemos indicado explícitamente el tipo de cada variable.

La declaración explícita permite dejar claro qué tipo de dato esperamos almacenar en cada variable y puede facilitar la comprensión del código.

## 6.2. Inferencia de tipos

Cuando inicializamos una variable con un valor, Kotlin puede deducir automáticamente su tipo.

Por ejemplo:

```kotlin
fun main() {
    val name = "Ana"
    val age = 20
    val height = 1.68
    val isStudent = true

    println("Nombre: $name")
    println("Edad: $age")
    println("Altura: $height")
    println("¿Es estudiante?: $isStudent")
}
```

El compilador deduce los tipos de las variables de la siguiente manera:

| Variable | Valor inicial | Tipo inferido |
|---|---|---|
| `name` | `"Ana"` | `String` |
| `age` | `20` | `Int` |
| `height` | `1.68` | `Double` |
| `isStudent` | `true` | `Boolean` |

Aunque no hayamos escrito los tipos, el compilador los conoce perfectamente.

Por tanto, la inferencia de tipos no significa que Kotlin deje de comprobar los tipos de datos. Simplemente evita que tengamos que escribir información que el compilador ya puede deducir.

## 6.3. Inferencia de tipos y literales numéricos

Kotlin utiliza determinados tipos por defecto cuando encuentra literales numéricos.

Por ejemplo:

```kotlin
val number = 100
val largeNumber = 10000000000L
val decimalNumber = 3.14
val floatNumber = 3.14f
```

Los tipos inferidos son:

| Literal | Tipo inferido |
|---|---|
| `100` | `Int` |
| `10000000000L` | `Long` |
| `3.14` | `Double` |
| `3.14f` | `Float` |

Como ya vimos al estudiar los tipos de datos, podemos utilizar los sufijos `L` y `f` para indicar que un literal numérico debe interpretarse como `Long` o `Float`, respectivamente.

También podemos indicar explícitamente el tipo:

```kotlin
val number: Long = 100
val decimalNumber: Float = 3.14f
```

En el primer caso, Kotlin permite asignar el literal entero `100` a una variable `Long`, aunque el literal normalmente se interprete como `Int`.

## 6.4. ¿Cuándo es necesario indicar el tipo?

La inferencia de tipos funciona cuando el compilador dispone de información suficiente para determinar el tipo de una variable.

Por ejemplo, si declaramos una variable sin inicializarla, debemos indicar explícitamente su tipo:

```kotlin
fun main() {
    val name: String
    var age: Int

    name = "Ana"
    age = 20

    println("Nombre: $name")
    println("Edad: $age")
}
```

En cambio, las siguientes declaraciones producen un error:

```kotlin
val name // Error: no se puede inferir el tipo
var age  // Error: no se puede inferir el tipo
```

El compilador no tiene ninguna información que le permita determinar qué tipo de dato deben almacenar esas variables.

## 6.5. El tipo se determina durante la declaración

Es importante recordar que la inferencia de tipos no permite que una variable cambie de tipo posteriormente.

Por ejemplo:

```kotlin
fun main() {
    var age = 20

    age = 25       // Correcto
    age = "veinte" // Error de compilación
}
```

En la declaración de `age`, Kotlin ha inferido que su tipo es `Int`.

Aunque hayamos utilizado `var`, solamente podemos modificar el valor de la variable, no su tipo.

Lo mismo sucede con las variables declaradas mediante `val`.

## 6.6. ¿Cuándo utilizar la inferencia de tipos?

En Kotlin es habitual utilizar la inferencia de tipos cuando el tipo de una variable resulta evidente a partir de su valor inicial.

Por ejemplo:

```kotlin
val name = "Laura"
val age = 21
val isActive = true
```

No es necesario repetir información que ya resulta evidente.

Sin embargo, puede ser conveniente indicar explícitamente el tipo cuando:

- La declaración no incluye una inicialización.
- El tipo no resulta evidente a primera vista.
- Queremos dejar clara la intención del código.
- Necesitamos que un literal se interprete con un tipo concreto.

Por ejemplo:

```kotlin
val totalPrice: Double = calculatePrice()
```

En este caso, indicar el tipo puede ayudar a comprender qué clase de dato esperamos obtener.

**Recomendación:** utiliza la inferencia de tipos cuando el tipo sea evidente y las declaraciones explícitas cuando aporten claridad al código.

## 6.7. Resumen

| Concepto | Descripción |
|---|---|
| Declaración explícita | Indicamos el tipo de la variable. |
| Inferencia de tipos | El compilador deduce el tipo a partir del valor inicial. |
| Tipado estático | El tipo de la variable se conoce durante la compilación. |
| Tipo fijo | Una variable no puede cambiar de tipo después de su declaración. |

Las dos formas siguientes son equivalentes:

```kotlin
val name: String = "Ana"
val age: Int = 20
```

```kotlin
val name = "Ana"
val age = 20
```

En ambos casos, Kotlin conoce el tipo de las variables durante la compilación y comprueba que las operaciones realizadas con ellas sean compatibles.