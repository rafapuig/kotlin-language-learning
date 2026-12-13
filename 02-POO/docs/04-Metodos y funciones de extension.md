# Métodos y funciones de extensión en Kotlin

## 1. Introducción

Los objetos no solo contienen información mediante sus propiedades, sino que también ofrecen operaciones para consultar o modificar su estado y realizar determinadas tareas.

En Kotlin, el comportamiento asociado a las clases se implementa principalmente mediante **funciones miembro** (*member functions*).

Además, Kotlin incorpora las **funciones de extensión** (*extension functions*), que permiten añadir operaciones a un tipo sin modificar su código original.

Existen dos formas de declarar funciones de extensión:

- **Funciones de extensión de nivel superior:** se declaran fuera de cualquier clase.
- **Funciones de extensión miembro:** se declaran dentro de una clase, pero extienden otro tipo. Estas funciones tienen dos receptores.

Aunque las tres posibilidades permiten invocar funciones utilizando el operador punto (`.`), presentan diferencias importantes en su declaración, acceso a los miembros y resolución de llamadas.

---

## 2. Funciones miembro

Una función miembro es una función declarada dentro del cuerpo de una clase.

Las funciones miembro representan el comportamiento de los objetos de esa clase y pueden acceder directamente a sus propiedades y a otras funciones miembro.

### 2.1. Declaración

Para declarar una función miembro se utiliza la misma sintaxis que para declarar una función normal, pero dentro del cuerpo de una clase.

```kotlin
class Person {
    var name: String = ""
    var age: Int = 0

    fun introduce() {
        println("Hola, me llamo $name y tengo $age años.")
    }
}
```

En este ejemplo, `introduce()` es una función miembro de `Person`.

Puede acceder directamente a las propiedades `name` y `age`, aunque no las reciba como parámetros.

### 2.2. Invocación de funciones miembro

Las funciones miembro se invocan a través de una referencia al objeto, utilizando el operador punto (`.`).

```kotlin
val person = Person()

person.name = "Ana"
person.age = 25

person.introduce()
```

La llamada a `introduce()` provoca que se ejecute el comportamiento definido en la clase.

### 2.3. Acceso al estado del objeto

Una función miembro puede consultar y modificar las propiedades del objeto al que pertenece.

```kotlin
class BankAccount {
    var balance: Double = 0.0

    fun deposit(amount: Double) {
        balance += amount
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
        }
    }
}
```

En este ejemplo, las funciones `deposit()` y `withdraw()` modifican directamente la propiedad `balance`.

Cada objeto mantiene su propio estado y las funciones miembro trabajan sobre ese estado.

```kotlin
val firstAccount = BankAccount()
val secondAccount = BankAccount()

firstAccount.deposit(100.0)
secondAccount.deposit(50.0)

println(firstAccount.balance)  // 100.0
println(secondAccount.balance) // 50.0
```

Aunque ambos objetos pertenecen a la misma clase, cada uno tiene sus propias propiedades.

### 2.4. Parámetros y valores de retorno

Las funciones miembro pueden recibir parámetros y devolver resultados exactamente igual que las funciones declaradas fuera de una clase.

```kotlin
class Rectangle {
    var width: Double = 0.0
    var height: Double = 0.0

    fun calculateArea(): Double {
        return width * height
    }

    fun resize(factor: Double) {
        width *= factor
        height *= factor
    }
}
```

`calculateArea()` devuelve un valor de tipo `Double`, mientras que `resize()` recibe un factor y modifica las dimensiones del objeto.

También se pueden utilizar funciones con cuerpo de expresión:

```kotlin
fun calculateArea(): Double = width * height
```

### 2.5. Sobrecarga de funciones miembro

Al igual que las funciones normales, las funciones miembro pueden sobrecargarse.

Esto significa que una clase puede declarar varias funciones con el mismo nombre siempre que sus listas de parámetros sean diferentes.

```kotlin
class Calculator {
    fun add(first: Int, second: Int): Int {
        return first + second
    }

    fun add(first: Double, second: Double): Double {
        return first + second
    }

    fun add(first: Int, second: Int, third: Int): Int {
        return first + second + third
    }
}
```

El compilador determina qué versión debe invocarse atendiendo a los argumentos proporcionados.

### 2.6. La referencia implícita `this`

Dentro de una función miembro, `this` representa el objeto actual.

Por tanto, permite acceder explícitamente a las propiedades y funciones miembro del objeto.

```kotlin
class Person {
    var name: String = ""

    fun changeName(name: String) {
        this.name = name
    }
}
```

En este ejemplo:

- `this.name` hace referencia a la propiedad del objeto.
- `name` representa el parámetro de la función.

En muchos casos, `this` puede omitirse porque Kotlin permite acceder directamente a los miembros del objeto.

---

## 3. Funciones miembro en Kotlin y métodos en Java

En Java, los métodos se declaran dentro de las clases y se invocan normalmente a través de objetos.

```java
public class Person {
    private String name;

    public void introduce() {
        System.out.println("Hola, me llamo " + name);
    }
}
```

La implementación equivalente en Kotlin sería:

```kotlin
class Person {
    private var name: String = ""

    fun introduce() {
        println("Hola, me llamo $name")
    }
}
```

Las diferencias principales son sintácticas:

| Java | Kotlin |
|---|---|
| `void introduce()` | `fun introduce()` |
| `int calculate()` | `fun calculate(): Int` |
| `this.name` | `name` o `this.name` |
| `new Person()` | `Person()` |
| `System.out.println()` | `println()` |

El concepto es esencialmente el mismo: ambos lenguajes permiten definir operaciones asociadas a una clase.

En Kotlin, sin embargo, la declaración de funciones utiliza la palabra reservada `fun` y el tipo de retorno se escribe después de los dos puntos.

---

## 4. Funciones de extensión de nivel superior

Kotlin permite declarar funciones que se pueden invocar como si fueran miembros de una clase, aunque no estén declaradas dentro de ella.

Estas funciones reciben el nombre de **funciones de extensión** (*extension functions*).

Cuando se declaran fuera de cualquier clase, a nivel superior de un archivo, se denominan funciones de extensión de nivel superior (*top-level extension functions*).

Su finalidad es permitir añadir nuevas operaciones a un tipo sin modificar su código original y sin necesidad de crear una subclase.

### 4.1. Declaración de una función de extensión

Para declarar una función de extensión se escribe el tipo que se quiere extender delante del nombre de la función, separado por un punto.

```kotlin
fun String.firstCharacter(): Char {
    return this[0]
}
```

En este ejemplo, `firstCharacter()` es una función de extensión de `String`.

Aunque no se ha modificado la clase `String`, ahora podemos invocar la función utilizando la sintaxis habitual de acceso a miembros:

```kotlin
val text = "Kotlin"

println(text.firstCharacter())
```

La salida será:

```text
K
```

El tipo situado delante del nombre de la función (`String`) se denomina **tipo receptor** (*receiver type*).

El objeto sobre el que se invoca la función se denomina **receptor de extensión** (*extension receiver*).

### 4.2. El receptor `this`

Dentro de una función de extensión, `this` representa el receptor de extensión.

Por tanto, podemos acceder a sus miembros públicos como si estuviéramos dentro de una función miembro de la clase.

```kotlin
fun String.wordCount(): Int {
    return this.split(" ").size
}
```

También podemos omitir `this` cuando no existe ambigüedad:

```kotlin
fun String.wordCount(): Int {
    return split(" ").size
}
```

Uso:

```kotlin
val sentence = "Kotlin es un lenguaje moderno"

println(sentence.wordCount())
```

### 4.3. Extender clases que no hemos creado

Una de las principales ventajas de las funciones de extensión es que permiten añadir operaciones a clases existentes, incluso cuando no tenemos acceso a su código fuente.

Por ejemplo, podemos crear una función de extensión para `Int`:

```kotlin
fun Int.isEven(): Boolean {
    return this % 2 == 0
}
```

Y utilizarla como si fuera un método de la clase:

```kotlin
val number = 24

if (number.isEven()) {
    println("El número es par.")
}
```

También podemos extender clases de bibliotecas externas o de la propia biblioteca estándar de Kotlin.

### 4.4. Funciones de extensión con parámetros

Las funciones de extensión pueden recibir parámetros y devolver resultados como cualquier otra función.

```kotlin
fun String.repeatText(times: Int): String {
    return this.repeat(times)
}
```

Uso:

```kotlin
val message = "Hola "

println(message.repeatText(3))
```

Resultado:

```text
Hola Hola Hola
```

### 4.5. Las funciones de extensión no modifican la clase original

Es importante comprender que una función de extensión no incorpora realmente una nueva función a la clase que extiende.

La clase original permanece intacta.

Por ejemplo:

```kotlin
fun String.addExclamation(): String {
    return "$this!"
}
```

Esta declaración no modifica la clase `String`, ni añade físicamente un nuevo miembro a ella.

Simplemente permite utilizar una sintaxis de invocación similar a la de un método miembro.

Por este motivo, las funciones de extensión no pueden acceder directamente a los miembros privados o protegidos de la clase que extienden.

Solo pueden utilizar los miembros a los que tendrían acceso desde código externo.

---

## 5. Funciones de extensión miembro

Hasta ahora hemos visto funciones de extensión declaradas fuera de cualquier clase.

Sin embargo, Kotlin también permite declarar funciones de extensión dentro de una clase.

Estas funciones reciben el nombre de **funciones de extensión miembro** (*member extension functions*).

Una función de extensión miembro es, al mismo tiempo:

- Una función miembro de la clase en cuyo interior se declara.
- Una función de extensión del tipo indicado delante de su nombre.

Por tanto, intervienen dos receptores diferentes.

### 5.1. Declaración

Para declarar una función de extensión miembro se utiliza la misma sintaxis que para una función de extensión normal, pero dentro del cuerpo de una clase.

```kotlin
class TextFormatter {

    private val prefix = "Texto:"

    fun String.printInfo() {
        println("$prefix $this")
    }
}
```

En este ejemplo:

- `printInfo()` es una función miembro de `TextFormatter`.
- `String` es el tipo que se está extendiendo.
- La función puede acceder a la propiedad privada `prefix` de `TextFormatter`.
- `this` representa el objeto de tipo `String` sobre el que se invoca la extensión.

La función puede trabajar, por tanto, con los miembros de dos objetos diferentes.

### 5.2. Los dos receptores

Las funciones de extensión miembro tienen dos receptores:

**Receptor de extensión (*extension receiver*)**

Es el objeto del tipo que estamos extendiendo.

En el ejemplo anterior, es el objeto de tipo `String`.

**Receptor de despacho (*dispatch receiver*)**

Es el objeto de la clase en la que se ha declarado la función de extensión.

En el ejemplo anterior, es el objeto de tipo `TextFormatter`.

Podemos representarlo de la siguiente manera:

```text
TextFormatter
    |
    | Receptor de despacho
    |
    +-- printInfo()
            |
            | Receptor de extensión
            |
            +-- String
```

El receptor de despacho permite acceder a los miembros de la instancia que contiene la declaración de la función.

El receptor de extensión permite acceder a los miembros del objeto que estamos extendiendo.

### 5.3. Acceso a los dos receptores

Dentro de una función de extensión miembro, `this` hace referencia al receptor de extensión.

Para acceder explícitamente al receptor de despacho podemos utilizar una etiqueta con el nombre de la clase.

```kotlin
class TextFormatter {

    private val prefix = "Texto:"

    fun String.printInfo() {
        println("${this@TextFormatter.prefix} $this")
    }
}
```

En este ejemplo:

- `this` representa el objeto de tipo `String`.
- `this@TextFormatter` representa el objeto de tipo `TextFormatter`.

Esto permite distinguir los dos receptores cuando necesitamos acceder a sus miembros.

### 5.4. Invocación de una función de extensión miembro

Para invocar una función de extensión miembro necesitamos disponer de los dos receptores:

1. Una instancia de la clase que contiene la función de extensión.
2. Un objeto del tipo que la función extiende.

La llamada debe realizarse dentro de un ámbito en el que el receptor de despacho esté disponible.

```kotlin
val formatter = TextFormatter()

with(formatter) {
    "Kotlin".printInfo()
}
```

En este ejemplo:

- `formatter` es el receptor de despacho.
- `"Kotlin"` es el receptor de extensión.

La función se ejecuta utilizando ambos objetos.

La salida será:

```text
Texto: Kotlin
```

También podemos invocar una función de extensión miembro desde otra función miembro de la clase que la contiene:

```kotlin
class TextFormatter {

    private val prefix = "Texto:"

    fun String.printInfo() {
        println("$prefix $this")
    }

    fun format(text: String) {
        text.printInfo()
    }
}
```

Uso:

```kotlin
val formatter = TextFormatter()

formatter.format("Kotlin")
```

En este caso, el objeto `formatter` actúa como receptor de despacho y `text` como receptor de extensión.

### 5.5. ¿Por qué utilizar funciones de extensión miembro?

Las funciones de extensión miembro resultan útiles cuando queremos definir operaciones sobre un tipo que necesitan acceder también al estado o al comportamiento de otra clase.

Por ejemplo, una clase encargada de generar informes podría incorporar operaciones específicas para extender `String`, `Double` o cualquier otro tipo.

```kotlin
class ReportGenerator {

    private val title = "INFORME"

    fun String.printSection() {
        println("[$title]")
        println(this)
    }

    fun generate() {
        "Resumen de resultados".printSection()
        "Datos del informe".printSection()
    }
}
```

Las funciones de extensión `printSection()` están asociadas a `ReportGenerator`, por lo que pueden utilizar su propiedad `title`.

Al mismo tiempo, extienden `String` y reciben cada texto como receptor de extensión.

Esto permite agrupar operaciones relacionadas con una clase sin tener que modificar los tipos que se extienden.

---

## 6. Comparación entre funciones de extensión de nivel superior y funciones de extensión miembro

Aunque ambas permiten invocar una función utilizando la sintaxis de extensión, existen diferencias importantes.

| Característica | Extensión de nivel superior | Extensión miembro |
|---|---|---|
| Lugar de declaración | Fuera de cualquier clase | Dentro de una clase |
| Receptor de extensión | Sí | Sí |
| Receptor de despacho | No | Sí |
| Acceso a miembros de una clase contenedora | No | Sí |
| Necesita una instancia de una clase contenedora | No | Sí |
| Puede extender tipos externos | Sí | Sí |

La diferencia fundamental es que una función de extensión miembro dispone de un segundo receptor: la instancia de la clase que contiene su declaración.

Por eso, además de trabajar con el objeto que extiende, puede utilizar los miembros de la clase contenedora.

---

## 7. Resolución de las funciones de extensión

Las funciones de extensión tienen algunas particularidades en la forma en que el compilador determina qué función debe ejecutarse.

### 7.1. Las funciones de extensión no son polimórficas

Las funciones de extensión se resuelven estáticamente: la función que se invoca depende del tipo declarado de la expresión receptora, no del tipo real del objeto.

Por ejemplo:

```kotlin
open class Animal

class Dog : Animal()

fun Animal.describe() {
    println("Es un animal.")
}

fun Dog.describe() {
    println("Es un perro.")
}
```

Si utilizamos una referencia cuyo tipo declarado es `Animal`, se invocará la extensión de `Animal`, aunque el objeto real sea un `Dog`.

```kotlin
val animal: Animal = Dog()

animal.describe()
```

Resultado:

```text
Es un animal.
```

Esto ocurre porque las funciones de extensión no se sobrescriben mediante herencia como las funciones miembro.

### 7.2. Resolución en las funciones de extensión miembro

En las funciones de extensión miembro intervienen dos receptores, por lo que debemos distinguir cómo se resuelve cada uno.

- El receptor de extensión se resuelve estáticamente, atendiendo al tipo declarado del objeto receptor.
- El receptor de despacho sigue las reglas de resolución de las funciones miembro. Si la función de extensión miembro es abierta y se sobrescribe en una subclase, puede intervenir el despacho dinámico.

Por ejemplo:

```kotlin
open class Formatter {

    open fun String.formatText() {
        println("Formato original: $this")
    }
}

class HtmlFormatter : Formatter() {

    override fun String.formatText() {
        println("<p>$this</p>")
    }
}
```

Podemos invocar la función desde el ámbito de cada instancia:

```kotlin
val formatter = Formatter()
val htmlFormatter = HtmlFormatter()

with(formatter) {
    "Hola".formatText()
}

with(htmlFormatter) {
    "Hola".formatText()
}
```

Resultado:

```text
Formato original: Hola
<p>Hola</p>
```

La implementación utilizada depende del tipo real del receptor de despacho.

Sin embargo, el tipo del receptor de extensión continúa resolviéndose estáticamente.

Por tanto, las funciones de extensión miembro combinan dos mecanismos de resolución diferentes.

### 7.3. Prioridad de las funciones miembro

Si una clase ya contiene una función miembro con la misma firma que una función de extensión de nivel superior, prevalece la función miembro.

```kotlin
class Person {
    fun introduce() {
        println("Presentación desde la clase.")
    }
}

fun Person.introduce() {
    println("Presentación desde la extensión.")
}
```

Al invocar:

```kotlin
val person = Person()

person.introduce()
```

Se ejecutará la función miembro:

```text
Presentación desde la clase.
```

La función de extensión no sustituye ni sobrescribe la función miembro.

---

## 8. Funciones de extensión y funciones miembro en Java

Java no incorpora de forma nativa un mecanismo equivalente a las funciones de extensión de Kotlin.

Sin embargo, podemos conseguir resultados parecidos mediante métodos estáticos.

### 8.1. Equivalencia aproximada de una extensión de nivel superior

La función de extensión de Kotlin:

```kotlin
fun String.firstCharacter(): Char {
    return this[0]
}
```

Podría implementarse en Java como un método estático:

```java
public class StringUtils {

    public static char firstCharacter(String text) {
        return text.charAt(0);
    }
}
```

La invocación sería diferente:

```java
String text = "Kotlin";

System.out.println(StringUtils.firstCharacter(text));
```

En Kotlin, en cambio, podemos escribir:

```kotlin
val text = "Kotlin"

println(text.firstCharacter())
```

La función de extensión ofrece una sintaxis más natural cuando queremos asociar conceptualmente una operación a un tipo existente.

### 8.2. Equivalencia aproximada de una extensión miembro

Una función de extensión miembro:

```kotlin
class TextFormatter {

    private val prefix = "Texto:"

    fun String.printInfo() {
        println("$prefix $this")
    }
}
```

Tiene dos receptores:

- La instancia de `TextFormatter`.
- El objeto de tipo `String`.

Una implementación aproximada en Java podría utilizar un método de instancia que recibe el texto como parámetro:

```java
public class TextFormatter {

    private String prefix = "Texto:";

    public void printInfo(String text) {
        System.out.println(prefix + " " + text);
    }
}
```

La invocación en Java sería:

```java
TextFormatter formatter = new TextFormatter();

formatter.printInfo("Kotlin");
```

En Kotlin, la función de extensión miembro permite expresar la misma relación mediante una sintaxis diferente:

```kotlin
val formatter = TextFormatter()

with(formatter) {
    "Kotlin".printInfo()
}
```

En ambos casos se necesitan dos objetos: uno que proporciona el comportamiento y otro sobre el que se realiza la operación.

La diferencia es que Kotlin permite expresar explícitamente que la función extiende el tipo del segundo objeto.

### 8.3. Implementación en la JVM

Las funciones de extensión no se incorporan realmente a las clases que extienden.

En la JVM, una función de extensión de nivel superior se implementa como un método estático cuyo primer parámetro representa el receptor de extensión.

Por ejemplo:

```kotlin
fun String.firstCharacter(): Char {
    return this[0]
}
```

Se traduce conceptualmente a una implementación equivalente a:

```java
public static char firstCharacter(String receiver) {
    return receiver.charAt(0);
}
```

En cambio, una función de extensión miembro se implementa como un método de instancia de la clase que la contiene. El receptor de despacho es la instancia sobre la que se invoca ese método, mientras que el receptor de extensión se recibe como parámetro.

Por ejemplo:

```kotlin
class TextFormatter {

    fun String.printInfo() {
        println(this)
    }
}
```

Su implementación en la JVM es conceptualmente similar a:

```java
public class TextFormatter {

    public void printInfo(String receiver) {
        System.out.println(receiver);
    }
}
```

Por tanto:

- Una extensión de nivel superior se implementa como un método estático.
- Una extensión miembro se implementa como un método de instancia de la clase que la contiene.

Desde Java no se invocan estas funciones utilizando la sintaxis de extensión de Kotlin, sino mediante los métodos generados por el compilador.

---

## 9. Organización de las funciones de extensión

Las funciones de extensión de nivel superior suelen declararse en archivos específicos, fuera de cualquier clase.

Por ejemplo, podemos crear un archivo `StringExtensions.kt`:

```kotlin
fun String.firstCharacter(): Char {
    return this[0]
}

fun String.wordCount(): Int {
    return this.split(" ").size
}
```

Para utilizarlas desde otro archivo del mismo paquete, normalmente no es necesario realizar ninguna operación adicional.

Si se encuentran en otro paquete, será necesario importarlas:

```kotlin
import extensions.firstCharacter
import extensions.wordCount
```

Una vez importadas, se pueden utilizar como cualquier otra función de extensión:

```kotlin
val text = "Kotlin es interesante"

println(text.firstCharacter())
println(text.wordCount())
```

Las funciones de extensión miembro, en cambio, se declaran dentro de una clase y su disponibilidad está vinculada al ámbito de esa clase.

No se pueden importar y utilizar como si fueran extensiones de nivel superior independientes: para invocarlas debe estar disponible también el receptor de despacho.

---

## 10. Resumen

- Las funciones miembro son funciones declaradas dentro de una clase y representan el comportamiento de sus objetos.
- Las funciones miembro pueden acceder directamente a las propiedades y demás miembros de su clase, incluidos los privados.
- Las funciones miembro pueden recibir parámetros, devolver valores y sobrecargarse.
- Las funciones de extensión de nivel superior se declaran fuera de cualquier clase y permiten añadir operaciones a un tipo.
- Las funciones de extensión miembro se declaran dentro de una clase, pero extienden otro tipo.
- Las funciones de extensión miembro tienen dos receptores: el receptor de extensión y el receptor de despacho.
- El receptor de extensión es el objeto sobre el que se invoca la función.
- El receptor de despacho es la instancia de la clase que contiene la declaración de la función.
- Las funciones de extensión no modifican realmente las clases que extienden.
- Las funciones de extensión no pueden acceder directamente a los miembros privados o protegidos del tipo que extienden.
- Las funciones de extensión se resuelven estáticamente respecto al receptor de extensión.
- Las funciones de extensión miembro pueden participar en el despacho dinámico respecto al receptor de despacho si se declaran abiertas y se sobrescriben.
- En la JVM, las extensiones de nivel superior se implementan como métodos estáticos y las extensiones miembro como métodos de instancia de la clase contenedora.

**Idea fundamental:** una función miembro pertenece a una clase; una función de extensión de nivel superior amplía sintácticamente un tipo desde fuera de cualquier clase; y una función de extensión miembro combina ambas posibilidades, porque pertenece a una clase y, al mismo tiempo, extiende otro tipo.