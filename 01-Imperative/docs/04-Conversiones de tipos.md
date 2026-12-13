# 4. Conversiones de tipos en Kotlin

En Kotlin, cada tipo de dato define qué clase de valores puede almacenar. En ocasiones necesitamos utilizar un valor de un tipo diferente al que tenemos disponible.

Por ejemplo, podemos necesitar convertir un número entero en decimal, transformar una cadena de texto en un número o convertir un valor numérico en una cadena de caracteres.

Estas operaciones se conocen como conversiones de tipos (*type conversions*).

Una característica importante de Kotlin es que no realiza conversiones numéricas implícitas entre tipos diferentes. Cuando necesitamos convertir un valor, debemos utilizar explícitamente los métodos de conversión correspondientes.

## 4.1. Conversiones entre tipos numéricos

Kotlin proporciona métodos para convertir valores numéricos entre los diferentes tipos disponibles.

Los principales métodos son:

| Método | Tipo de resultado |
|---|---|
| `toByte()` | `Byte` |
| `toShort()` | `Short` |
| `toInt()` | `Int` |
| `toLong()` | `Long` |
| `toFloat()` | `Float` |
| `toDouble()` | `Double` |

Por ejemplo:

```kotlin
val number: Int = 25

val longNumber: Long = number.toLong()
val doubleNumber: Double = number.toDouble()
val floatNumber: Float = number.toFloat()
```

Cada método devuelve un nuevo valor del tipo indicado.

### Conversión de tipos enteros

Podemos convertir un tipo entero en otro utilizando los métodos correspondientes:

```kotlin
val number: Int = 150

val byteNumber: Byte = number.toByte()
val shortNumber: Short = number.toShort()
val longNumber: Long = number.toLong()
```

Debemos tener cuidado al convertir entre tipos enteros de diferente tamaño.

Si el valor original no cabe en el tipo de destino, se produce un desbordamiento (*overflow*).

Por ejemplo:

```kotlin
val number: Int = 300
val byteNumber: Byte = number.toByte()

println(byteNumber)
```

El resultado será:

```text
44
```

Esto sucede porque `Byte` solamente puede representar valores comprendidos entre -128 y 127. La conversión conserva los bits menos significativos, por lo que el valor original no se puede recuperar.

### Conversión de números decimales a enteros

Cuando convertimos un número decimal a un tipo entero, se elimina la parte decimal. No se realiza un redondeo.

```kotlin
val number: Double = 15.89

val integerNumber: Int = number.toInt()

println(integerNumber)
```

El resultado será:

```text
15
```

También podemos convertir números negativos:

```kotlin
val number: Double = -15.89

val integerNumber: Int = number.toInt()

println(integerNumber)
```

El resultado será:

```text
-15
```

La conversión elimina la parte decimal aproximándose a cero.

### Conversión de enteros a decimales

Cuando convertimos un número entero a un tipo decimal, se conserva su valor numérico:

```kotlin
val number: Int = 25

val decimalNumber: Double = number.toDouble()

println(decimalNumber)
```

El resultado será:

```text
25.0
```

## 4.2. Conversiones desde String a tipos numéricos

En muchas ocasiones necesitamos convertir una cadena de caracteres en un número.

Por ejemplo, cuando recibimos datos mediante una entrada de texto, los valores obtenidos inicialmente son cadenas y necesitamos transformarlos para poder realizar operaciones matemáticas.

Kotlin proporciona métodos específicos para estas conversiones.

| Método | Tipo de resultado |
|---|---|
| `toByte()` | `Byte` |
| `toShort()` | `Short` |
| `toInt()` | `Int` |
| `toLong()` | `Long` |
| `toFloat()` | `Float` |
| `toDouble()` | `Double` |

Ejemplo:

```kotlin
val ageText: String = "25"

val age: Int = ageText.toInt()

println(age + 1)
```

El resultado será:

```text
26
```

También podemos convertir cadenas a otros tipos numéricos:

```kotlin
val priceText = "19.95"

val price = priceText.toDouble()
val quantity = "5".toInt()

println(price * quantity)
```

El resultado será:

```text
99.75
```

### ¿Qué sucede si la cadena no contiene un número válido?

Los métodos `toInt()`, `toDouble()` y equivalentes lanzan una excepción `NumberFormatException` cuando la cadena no puede convertirse correctamente.

Por ejemplo:

```kotlin
val numberText = "Hola"

val number = numberText.toInt()
```

Este programa produce una excepción porque el texto `"Hola"` no representa un número entero válido.

Más adelante estudiaremos cómo gestionar estas situaciones mediante el tratamiento de excepciones.

### Conversiones seguras con los métodos toIntOrNull() y similares

Kotlin proporciona métodos alternativos que permiten realizar conversiones sin provocar una excepción cuando el contenido no es válido.

En lugar de lanzar una excepción, estos métodos devuelven `null` si no pueden realizar la conversión.

Los principales son:

- `toByteOrNull()`
- `toShortOrNull()`
- `toIntOrNull()`
- `toLongOrNull()`
- `toFloatOrNull()`
- `toDoubleOrNull()`

Ejemplo:

```kotlin
val numberText = "Hola"

val number: Int? = numberText.toIntOrNull()

println(number)
```

El resultado será:

```text
null
```

Si la cadena contiene un número válido, se devuelve el valor convertido:

```kotlin
val numberText = "125"

val number: Int? = numberText.toIntOrNull()

println(number)
```

El resultado será:

```text
125
```

Observa que el tipo de retorno es `Int?`, porque el resultado puede ser un número entero o `null`.

Estos métodos son especialmente útiles cuando trabajamos con datos introducidos por el usuario.

## 4.3. Conversiones de cualquier tipo a String

Podemos convertir prácticamente cualquier valor en una cadena de caracteres utilizando el método `toString()`.

Ejemplo:

```kotlin
val age: Int = 25
val price: Double = 19.95
val active: Boolean = true

val ageText: String = age.toString()
val priceText: String = price.toString()
val activeText: String = active.toString()
```

También podemos utilizarlo directamente:

```kotlin
val number = 150

println(number.toString())
```

El resultado será:

```text
150
```

Este método resulta útil cuando necesitamos concatenar valores o preparar información para mostrarla o almacenarla como texto.

## 4.4. Conversión de String a Char

Si necesitamos obtener un carácter a partir de una cadena, podemos utilizar el acceso mediante índices.

```kotlin
val text = "Kotlin"

val firstCharacter: Char = text[0]
val lastCharacter: Char = text[text.length - 1]
```

En este ejemplo:

- `text[0]` obtiene el primer carácter.
- `text[text.length - 1]` obtiene el último carácter.

Debemos tener en cuenta que los índices comienzan en cero.

Si necesitamos obtener un único carácter a partir de una cadena, también podemos utilizar el método `single()`:

```kotlin
val text = "A"

val character: Char = text.single()
```

Este método exige que la cadena contenga exactamente un carácter. Si está vacía o contiene más de uno, lanza una excepción.

## 4.5. Conversión de Char a valores numéricos

En Kotlin podemos obtener el código Unicode de un carácter mediante el método `code`.

```kotlin
val character: Char = 'A'

val code: Int = character.code

println(code)
```

El resultado será:

```text
65
```

También podemos obtener el carácter correspondiente a un código numérico utilizando `toChar()`:

```kotlin
val code: Int = 65

val character: Char = code.toChar()

println(character)
```

El resultado será:

```text
A
```

Estas operaciones pueden resultar útiles cuando necesitamos trabajar con códigos de caracteres.

## 4.6. Resumen de conversiones

| Conversión | Operación |
|---|---|
| `Int` a `Long` | `number.toLong()` |
| `Int` a `Double` | `number.toDouble()` |
| `Double` a `Int` | `number.toInt()` |
| `String` a `Int` | `text.toInt()` |
| `String` a `Double` | `text.toDouble()` |
| `String` a `Int?` | `text.toIntOrNull()` |
| `String` a `Double?` | `text.toDoubleOrNull()` |
| Número a `String` | `number.toString()` |
| `Char` a `Int` | `character.code` |
| `Int` a `Char` | `number.toChar()` |

## 4.7. Diferencias respecto a Java

Las conversiones de tipos en Kotlin presentan algunas diferencias respecto a Java:

- No existen conversiones numéricas implícitas entre tipos diferentes.
- Para convertir números utilizamos métodos como `toInt()`, `toLong()` o `toDouble()`.
- Para convertir cadenas a números disponemos de métodos como `toInt()` y `toDouble()`.
- Los métodos `toIntOrNull()` y equivalentes permiten realizar conversiones sin lanzar excepciones cuando el contenido no es válido.
- Para convertir un valor a texto utilizamos `toString()`.
- Para obtener el código Unicode de un carácter utilizamos `code`, en lugar de los métodos de conversión de las clases envoltorio de Java.

En Kotlin, las conversiones son explícitas, lo que permite identificar fácilmente cuándo estamos cambiando el tipo de un valor.