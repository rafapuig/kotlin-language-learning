# 3. Tipos de datos en Kotlin

Kotlin es un lenguaje de tipado estático. Esto significa que cada variable tiene asociado un tipo de dato que determina qué valores puede almacenar y qué operaciones podemos realizar con ella.

A diferencia de Java, Kotlin no distingue entre tipos primitivos y tipos envoltorio (*wrapper types*) desde el punto de vista del lenguaje. Todos los tipos básicos se representan mediante clases y pueden utilizarse como objetos.

Sin embargo, cuando el programa se compila para la JVM, el compilador puede utilizar los tipos primitivos de Java internamente para optimizar el rendimiento.

## 3.1. Tipos numéricos enteros

Kotlin dispone de cuatro tipos para representar números enteros. Se diferencian principalmente en el espacio que ocupan y en el intervalo de valores que pueden almacenar.

| Tipo | Tamaño | Intervalo |
|---|---:|---|
| `Byte` | 8 bits | -128 a 127 |
| `Short` | 16 bits | -32 768 a 32 767 |
| `Int` | 32 bits | -2 147 483 648 a 2 147 483 647 |
| `Long` | 64 bits | -9 223 372 036 854 775 808 a 9 223 372 036 854 775 807 |

Ejemplos:

```kotlin
val temperature: Byte = 25
val year: Short = 2026
val population: Int = 500000
val distance: Long = 15000000000L
```

Observa que para indicar explícitamente que un literal entero es de tipo `Long` podemos utilizar el sufijo `L`.

Por defecto, los literales enteros se interpretan como `Int` cuando su valor cabe en ese tipo.

## 3.2. Tipos numéricos decimales

Para representar números con parte decimal, Kotlin dispone de dos tipos:

| Tipo | Tamaño | Precisión aproximada |
|---|---:|---|
| `Float` | 32 bits | 6-7 cifras significativas |
| `Double` | 64 bits | 15-16 cifras significativas |

Ejemplos:

```kotlin
val price: Double = 19.95
val height: Float = 1.75F
```

Por defecto, los literales decimales son de tipo `Double`.

Para indicar que un literal es de tipo `Float`, debemos añadir el sufijo `F` o `f`.

Como sucede en Java, los números en coma flotante pueden presentar errores de precisión debido a su representación binaria. Por ello, no siempre son adecuados para realizar operaciones monetarias que requieren exactitud decimal.

## 3.3. Tipo lógico

El tipo `Boolean` permite representar valores lógicos. Solamente admite dos valores:

- `true`: verdadero.
- `false`: falso.

Ejemplo:

```kotlin
val isAdult: Boolean = true
val hasDiscount: Boolean = false
```

Este tipo se utiliza principalmente en expresiones condicionales y operaciones lógicas.

## 3.4. Tipo carácter

El tipo `Char` representa un único carácter Unicode.

Los literales de tipo `Char` se escriben entre comillas simples.

```kotlin
val initial: Char = 'A'
val digit: Char = '7'
val symbol: Char = '#'
```

No debemos confundir las comillas simples con las dobles:

```kotlin
val letter: Char = 'A'
val text: String = "A"
```

Aunque ambos contienen visualmente el mismo carácter, sus tipos son diferentes.

## 3.5. Tipo cadena de caracteres

El tipo `String` permite almacenar secuencias de caracteres.

Los literales de tipo `String` se escriben entre comillas dobles.

```kotlin
val name: String = "Laura"
val message: String = "Bienvenido a Kotlin"
```

Las cadenas de caracteres son inmutables: una vez creado un objeto `String`, su contenido no puede modificarse.

Más adelante estudiaremos en profundidad las cadenas de caracteres y las operaciones que podemos realizar con ellas.

## 3.6. Tipo Unit

`Unit` representa la ausencia de un valor significativo.

Es el tipo que utilizan las funciones que no devuelven ningún resultado de interés para quien las invoca.

Por ejemplo:

```kotlin
fun showMessage() {
    println("Hola, Kotlin")
}
```

Aunque no hemos indicado explícitamente ningún tipo de retorno, esta función devuelve implícitamente `Unit`.

Es equivalente a escribir:

```kotlin
fun showMessage(): Unit {
    println("Hola, Kotlin")
}
```

Podemos establecer una comparación con `void` en Java, aunque `Unit` es realmente un tipo que dispone de un único valor posible.

## 3.7. Tipo Any

`Any` es el tipo raíz de la jerarquía de tipos de Kotlin para los tipos no anulables.

Una variable de tipo `Any` puede almacenar valores de diferentes tipos:

```kotlin
val firstValue: Any = 25
val secondValue: Any = "Hola"
val thirdValue: Any = true
```

Es comparable, aunque no idéntico, al tipo `Object` de Java.

Más adelante veremos cómo podemos comprobar el tipo real de un valor y realizar conversiones de tipo.

## 3.8. Tipo Nothing

`Nothing` es un tipo especial que representa la ausencia de un valor posible.

Se utiliza en situaciones en las que una expresión nunca puede finalizar normalmente.

Por ejemplo, una función que siempre lanza una excepción:

```kotlin
fun fail(): Nothing {
    throw IllegalStateException("Se ha producido un error")
}
```

Esta función nunca devuelve un valor ni termina su ejecución de forma normal.

No es un tipo que utilicemos habitualmente para declarar variables, pero resulta importante para comprender el sistema de tipos de Kotlin.

## 3.9. Resumen de los tipos básicos

| Categoría | Tipos |
|---|---|
| Enteros | `Byte`, `Short`, `Int`, `Long` |
| Decimales | `Float`, `Double` |
| Lógico | `Boolean` |
| Carácter | `Char` |
| Cadenas | `String` |
| Ausencia de valor significativo | `Unit` |
| Tipo raíz | `Any` |
| Tipo sin valores posibles | `Nothing` |

## 3.10. Diferencias respecto a Java

Aunque Kotlin y Java comparten muchos tipos de datos, existen algunas diferencias importantes:

- Kotlin no distingue entre tipos primitivos y tipos envoltorio en su sintaxis.
- Los tipos numéricos no realizan conversiones implícitas entre sí.
- Los literales enteros son `Int` por defecto, mientras que los decimales son `Double`.
- `Unit` desempeña un papel similar a `void`, pero es un tipo real.
- `Any` desempeña un papel similar a `Object` para los tipos no anulables.
- Kotlin incorpora `Nothing` como tipo especial del sistema de tipos.

Estas diferencias hacen que Kotlin tenga un sistema de tipos más uniforme y que determinadas operaciones deban expresarse de forma explícita.