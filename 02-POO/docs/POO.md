# Tema 2. Programación orientada a objetos en Kotlin

## 1. Introducción a la programación orientada a objetos

### 1.1. ¿Qué es la programación orientada a objetos?

La programación orientada a objetos (POO) es un paradigma de programación que organiza el código alrededor de objetos que representan entidades del mundo real o conceptos de un problema.

Un objeto combina dos elementos fundamentales:

- **Estado:** los datos que describen al objeto en un momento determinado.
- **Comportamiento:** las operaciones que el objeto puede realizar.

Por ejemplo, podemos representar una cuenta bancaria mediante un objeto que almacene información como el titular y el saldo, y que permita realizar operaciones como ingresar dinero, retirar dinero o consultar el saldo.

La programación orientada a objetos permite organizar programas complejos en componentes independientes, favoreciendo la reutilización, el mantenimiento y la comprensión del código.

### 1.2. Clases y objetos

En POO debemos distinguir dos conceptos fundamentales:

- **Clase:** es una definición o plantilla que describe las características y el comportamiento que tendrán determinados objetos.
- **Objeto:** es una instancia concreta de una clase.

Por ejemplo, podemos definir una clase `Person` que describa las características comunes de las personas. A partir de ella podremos crear diferentes objetos, cada uno con sus propios datos.

Una clase describe cómo serán los objetos, pero no representa por sí misma a una persona concreta.

### 1.3. Estado y comportamiento

El estado de un objeto está formado por los datos que almacena. En Kotlin, estos datos se representan principalmente mediante propiedades.

El comportamiento está formado por las operaciones que puede realizar. En Kotlin, estas operaciones se implementan mediante funciones miembro.

Por ejemplo, una clase que represente una cuenta bancaria podría tener:

- Propiedades: `owner`, `balance`.
- Funciones miembro: `deposit()`, `withdraw()`, `getBalance()`.

Cada objeto mantiene su propio estado, independiente del estado de otros objetos de la misma clase.

### 1.4. Abstracción y modelado

La abstracción consiste en representar los aspectos relevantes de una entidad, ignorando los detalles que no son necesarios para resolver un problema.

Al diseñar una clase debemos decidir:

- Qué información necesitamos almacenar.
- Qué operaciones debe permitir realizar.
- Qué detalles deben quedar ocultos.

Por ejemplo, para representar un vehículo en un programa de gestión de aparcamientos quizá solo necesitemos conocer su matrícula, marca y hora de entrada. No necesitamos modelar todos los componentes mecánicos del vehículo.

---

## 2. Clases y objetos en Kotlin

### 2.1. Declaración de una clase

En Kotlin, las clases se declaran mediante la palabra reservada `class`.

```kotlin
class Person
```

Esta declaración define una clase denominada `Person`.

Por el momento, la clase no contiene propiedades ni funciones miembro.

Las clases pueden contener propiedades, funciones miembro, constructores y otros elementos que iremos estudiando a lo largo del tema.

### 2.2. Creación de objetos

Para crear un objeto utilizamos el nombre de la clase seguido de paréntesis.

```kotlin
class Person

fun main() {
    val person = Person()
}
```

La expresión `Person()` crea una nueva instancia de la clase `Person`.

A diferencia de Java, Kotlin no necesita utilizar la palabra reservada `new` para crear objetos.

La variable `person` almacena una referencia al objeto creado.

### 2.3. Referencias a objetos

Cuando asignamos un objeto a una variable, esta variable no contiene directamente el objeto, sino una referencia a él.

Dos variables pueden hacer referencia al mismo objeto:

```kotlin
class Person

fun main() {
    val firstPerson = Person()
    val secondPerson = firstPerson
}
```

En este ejemplo, `firstPerson` y `secondPerson` hacen referencia al mismo objeto.

No se ha creado una segunda instancia de `Person`.

Esta distinción es importante porque cualquier modificación del estado del objeto será visible a través de todas las referencias que apunten a él.

### 2.4. Acceso a los miembros de un objeto

Podemos acceder a las propiedades y funciones miembro de un objeto mediante el operador punto (`.`).

Por ejemplo:

```kotlin
class Person {
    var name = "Ana"
}

fun main() {
    val person = Person()

    println(person.name)
}
```

La expresión `person.name` permite acceder a la propiedad `name` del objeto.

Si la propiedad es modificable, también podemos asignarle un nuevo valor:

```kotlin
person.name = "Laura"
```

---

## 3. Propiedades de las clases

### 3.1. Declaración de propiedades

Las propiedades representan los datos que forman parte del estado de un objeto.

Se declaran dentro del cuerpo de una clase utilizando `val` o `var`, igual que las variables que hemos estudiado en el tema anterior.

```kotlin
class Person {
    val id = 1001
    var name = "Ana"
    var age = 20
}
```

Cada instancia de `Person` dispone de sus propias propiedades.

```kotlin
fun main() {
    val firstPerson = Person()
    val secondPerson = Person()

    firstPerson.name = "Laura"
    secondPerson.name = "Carlos"

    println(firstPerson.name)
    println(secondPerson.name)
}
```

La modificación de una propiedad de un objeto no afecta a las propiedades de otros objetos.

### 3.2. Propiedades de solo lectura y propiedades modificables

Al igual que las variables locales:

- `val` declara una propiedad de solo lectura: no se puede volver a asignar un valor después de su inicialización.
- `var` declara una propiedad modificable: permite cambiar su valor.

```kotlin
class Product {
    val code = "P001"
    var price = 19.95
}
```

En este ejemplo, `code` no puede reasignarse, mientras que `price` sí.

Es importante recordar que `val` impide reasignar la propiedad, pero no garantiza que el objeto al que hace referencia sea inmutable.

### 3.3. Propiedades con inicialización explícita

Una propiedad puede inicializarse directamente en su declaración.

```kotlin
class Product {
    val name = "Teclado"
    var price = 29.99
}
```

En Kotlin, las propiedades no pueden quedar sin inicializar si no existe otra forma válida de proporcionarles un valor antes de su utilización.

Más adelante veremos cómo los constructores permiten inicializar las propiedades de cada objeto con valores diferentes.

### 3.4. Propiedades calculadas

Una propiedad calculada obtiene su valor mediante una expresión, en lugar de almacenar directamente un dato.

Se declara mediante un getter.

```kotlin
class Rectangle {
    var width = 10.0
    var height = 5.0

    val area: Double
        get() = width * height
}
```

La propiedad `area` no almacena un valor independiente. Cada vez que se consulta, calcula el producto de `width` y `height`.

```kotlin
fun main() {
    val rectangle = Rectangle()

    println(rectangle.area)

    rectangle.width = 20.0

    println(rectangle.area)
}
```

La segunda consulta devuelve un resultado diferente porque el valor se calcula a partir del estado actual del objeto.

### 3.5. Getters y setters

En Kotlin, las propiedades tienen mecanismos de acceso denominados getters y setters.

- El **getter** permite obtener el valor de una propiedad.
- El **setter** permite modificar el valor de una propiedad declarada con `var`.

Kotlin genera automáticamente estos mecanismos cuando no los definimos explícitamente.

Podemos personalizarlos para controlar cómo se obtiene o modifica el valor.

```kotlin
class Temperature {
    var celsius = 0.0
        get() = field
        set(value) {
            field = value
        }
}
```

La palabra reservada `field` representa el campo de respaldo (*backing field*) asociado a la propiedad.

No debemos confundir `field` con el nombre de la propiedad: es una referencia especial que permite acceder al valor almacenado sin provocar una llamada recursiva al getter o setter.

En este ejemplo, los accesores personalizados realizan exactamente la misma operación que los accesores generados automáticamente. Su utilidad aparecerá cuando necesitemos incorporar lógica adicional.

Por ejemplo:

```kotlin
class Temperature {
    var celsius = 0.0
        set(value) {
            if (value >= -273.15) {
                field = value
            }
        }
}
```

Ahora el setter impide asignar temperaturas inferiores al cero absoluto.

---

## 4. Funciones miembro

### 4.1. Declaración de funciones miembro

Las funciones miembro son funciones declaradas dentro de una clase. Representan las operaciones que pueden realizar los objetos de esa clase.

```kotlin
class Person {
    var name = "Ana"

    fun sayHello() {
        println("Hola, soy $name")
    }
}
```

Para invocar una función miembro necesitamos un objeto de la clase:

```kotlin
fun main() {
    val person = Person()

    person.sayHello()
}
```

Las funciones miembro pueden acceder directamente a las propiedades de su propio objeto.

### 4.2. Acceso al estado del objeto

Una función miembro puede consultar y modificar las propiedades del objeto al que pertenece.

```kotlin
class Counter {
    var value = 0

    fun increment() {
        value++
    }

    fun reset() {
        value = 0
    }
}
```

Cada objeto `Counter` mantiene su propio contador.

```kotlin
fun main() {
    val firstCounter = Counter()
    val secondCounter = Counter()

    firstCounter.increment()
    firstCounter.increment()

    secondCounter.increment()

    println(firstCounter.value)
    println(secondCounter.value)
}
```

### 4.3. La referencia `this`

Dentro de una clase, `this` hace referencia al objeto actual, es decir, a la instancia sobre la que se está ejecutando la función miembro o el acceso a la propiedad.

```kotlin
class Person {
    var name = "Ana"

    fun showName() {
        println(this.name)
    }
}
```

En muchas ocasiones podemos omitir `this`, ya que Kotlin permite acceder directamente a las propiedades y funciones miembro del objeto actual.

Sin embargo, resulta especialmente útil cuando existe ambigüedad entre los nombres de las propiedades y los parámetros.

```kotlin
class Person {
    var name = ""

    fun setName(name: String) {
        this.name = name
    }
}
```

En este ejemplo:

- `name` hace referencia al parámetro de la función.
- `this.name` hace referencia a la propiedad del objeto.

### 4.4. Funciones miembro con parámetros y valores de retorno

Las funciones miembro pueden recibir parámetros y devolver resultados exactamente igual que las funciones que hemos estudiado en el tema anterior.

```kotlin
class Calculator {
    fun add(firstNumber: Int, secondNumber: Int): Int {
        return firstNumber + secondNumber
    }
}
```

Su utilización requiere una instancia de la clase:

```kotlin
fun main() {
    val calculator = Calculator()

    val result = calculator.add(10, 20)

    println("Resultado: $result")
}
```

---

## 5. Constructores e inicialización de objetos

### 5.1. ¿Qué es un constructor?

Un constructor es un mecanismo que permite inicializar un objeto cuando se crea una instancia de una clase.

Su finalidad principal es garantizar que el objeto comienza su existencia en un estado válido.

En Kotlin existen dos tipos de constructores:

- Constructor primario.
- Constructores secundarios.

### 5.2. Constructor primario

El constructor primario se declara en la cabecera de la clase, después del nombre de esta.

```kotlin
class Person(name: String, age: Int)
```

En este ejemplo, el constructor primario recibe dos parámetros: `name` y `age`.

Podemos crear objetos proporcionando los argumentos correspondientes:

```kotlin
fun main() {
    val person = Person("Ana", 20)
}
```

Los parámetros del constructor primario no se convierten automáticamente en propiedades de la clase.

Para poder utilizarlos como propiedades debemos declararlos mediante `val` o `var`.

### 5.3. Propiedades en el constructor primario

Una característica especialmente importante de Kotlin es que permite declarar propiedades directamente en el constructor primario.

```kotlin
class Person(
    val name: String,
    var age: Int
)
```

En este caso:

- `name` es una propiedad de solo lectura.
- `age` es una propiedad modificable.

Podemos acceder a ellas mediante el operador punto:

```kotlin
fun main() {
    val person = Person("Ana", 20)

    println(person.name)
    println(person.age)

    person.age = 21
}
```

Esta sintaxis permite definir clases sencillas de forma muy concisa.

### 5.4. Parámetros del constructor sin propiedades

También podemos utilizar parámetros del constructor primario para inicializar otras propiedades.

```kotlin
class Circle(radius: Double) {
    val radius = radius
    val area = Math.PI * radius * radius
}
```

En este ejemplo, `radius` es un parámetro del constructor, mientras que `this.radius` sería la propiedad de la clase.

Para evitar confusiones, podemos utilizar nombres diferentes:

```kotlin
class Circle(initialRadius: Double) {
    val radius = initialRadius
    val area = Math.PI * radius * radius
}
```

### 5.5. Bloque `init`

El bloque `init` permite ejecutar código durante la inicialización de un objeto.

Se declara dentro del cuerpo de la clase y se ejecuta cuando se crea una instancia, como parte del proceso de inicialización.

```kotlin
class Person(
    val name: String,
    var age: Int
) {
    init {
        println("Creando una persona: $name")
    }
}
```

Podemos utilizar varios bloques `init`. Se ejecutarán en el orden en el que aparecen en el cuerpo de la clase.

También es posible utilizar los parámetros del constructor primario dentro de estos bloques.

### 5.6. Inicialización de propiedades

Las propiedades de una clase pueden inicializarse:

- Directamente en su declaración.
- Mediante el constructor primario.
- Mediante bloques `init`.
- Mediante constructores secundarios, cuando corresponda.

Kotlin ejecuta los inicializadores de propiedades y los bloques `init` en el orden en que aparecen en el cuerpo de la clase, después de la ejecución del constructor primario y antes del cuerpo de los constructores secundarios.

### 5.7. Constructores secundarios

Una clase puede disponer de constructores adicionales, denominados constructores secundarios.

Se declaran mediante la palabra reservada `constructor`.

```kotlin
class Person(
    val name: String,
    var age: Int
) {
    constructor(name: String) : this(name, 0)
}
```

El constructor secundario permite crear un objeto proporcionando únicamente el nombre.

```kotlin
fun main() {
    val firstPerson = Person("Ana", 20)
    val secondPerson = Person("Carlos")
}
```

El constructor secundario debe delegar, directa o indirectamente, en el constructor primario mediante `this(...)`.

Esto garantiza que el proceso de inicialización principal se realiza correctamente.

---

## 6. Encapsulación y modificadores de visibilidad

### 6.1. ¿Qué es la encapsulación?

La encapsulación consiste en ocultar los detalles internos de una clase y controlar la forma en que se accede a su estado.

Una clase debe ofrecer operaciones que permitan utilizarla correctamente sin necesidad de conocer cómo está implementada internamente.

Por ejemplo, una cuenta bancaria no debería permitir modificar libremente su saldo si eso puede provocar que se incumplan las reglas del sistema.

En lugar de permitir cualquier modificación, podemos proporcionar operaciones específicas para ingresar y retirar dinero.

### 6.2. Modificadores de visibilidad

Kotlin dispone de cuatro modificadores de visibilidad:

- `public`
- `private`
- `protected`
- `internal`

Si no especificamos ningún modificador, la visibilidad predeterminada es `public`.

| Modificador | Visibilidad |
|---|---|
| `public` | Accesible desde cualquier lugar. |
| `private` | Accesible únicamente desde el ámbito donde se declara. |
| `protected` | Accesible desde la propia clase y sus subclases. |
| `internal` | Accesible desde el mismo módulo. |

El significado concreto de `private` depende de dónde se declare:

- En un miembro de una clase, limita el acceso a esa clase.
- En una declaración de nivel superior, limita el acceso al archivo donde se encuentra.

`protected` se utiliza en miembros de clases y no puede aplicarse a declaraciones de nivel superior.

### 6.3. Propiedades privadas

Podemos declarar propiedades privadas para impedir que otros objetos accedan directamente a ellas.

```kotlin
class BankAccount(
    val owner: String
) {
    private var balance = 0.0
}
```

Ahora, el saldo solo puede consultarse o modificarse desde el interior de `BankAccount`.

### 6.4. Controlar el acceso mediante funciones miembro

Podemos proporcionar funciones miembro que permitan realizar operaciones controladas sobre las propiedades privadas.

```kotlin
class BankAccount(
    val owner: String
) {
    private var balance = 0.0

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
        }
    }

    fun withdraw(amount: Double): Boolean {
        if (amount > 0 && amount <= balance) {
            balance -= amount
            return true
        }

        return false
    }

    fun getBalance(): Double {
        return balance
    }
}
```

El saldo no puede modificarse directamente desde fuera de la clase.

En su lugar, el objeto ofrece operaciones que garantizan que las modificaciones cumplen las condiciones establecidas.

### 6.5. Visibilidad de los accesores

Kotlin permite modificar la visibilidad de los getters y setters de una propiedad.

Por ejemplo, podemos permitir que cualquier parte del programa consulte una propiedad, pero limitar su modificación a la propia clase.

```kotlin
class Person {
    var age = 0
        private set
}
```

La propiedad `age` es pública para su lectura, pero su setter es privado.

Esto significa que otras partes del programa pueden consultar su valor, pero no modificarlo directamente.

La propia clase sí puede modificarlo desde sus funciones miembro.

---

## 7. Miembros de instancia y miembros compartidos

### 7.1. Miembros de instancia

Hasta ahora, todas las propiedades y funciones miembro que hemos estudiado pertenecen a los objetos.

Cada instancia dispone de su propio estado y puede ejecutar sus propias funciones miembro.

```kotlin
class Person(
    val name: String
) {
    fun introduce() {
        println("Hola, soy $name")
    }
}
```

Cada persona tiene un nombre diferente y puede presentarse de forma independiente.

### 7.2. El objeto `companion`

En Kotlin no existe exactamente el concepto de miembros estáticos de Java.

Para declarar miembros asociados a una clase, en lugar de a sus instancias, podemos utilizar un objeto acompañante mediante `companion object`.

```kotlin
class Person {
    companion object {
        const val SPECIES = "Homo sapiens"

        fun createAnonymous(): Person {
            return Person()
        }
    }
}
```

Podemos acceder a sus miembros utilizando directamente el nombre de la clase:

```kotlin
fun main() {
    println(Person.SPECIES)

    val person = Person.createAnonymous()
}
```

No necesitamos crear previamente un objeto `Person`.

### 7.3. Propiedades y funciones del objeto acompañante

Las propiedades y funciones declaradas dentro de `companion object` pertenecen al propio objeto acompañante.

Por tanto, no son propiedades ni funciones de cada instancia de la clase.

```kotlin
class Counter {
    companion object {
        var totalCreated = 0
    }

    init {
        totalCreated++
    }
}
```

Cada vez que se crea una instancia de `Counter`, se incrementa el contador compartido.

```kotlin
fun main() {
    val firstCounter = Counter()
    val secondCounter = Counter()

    println(Counter.totalCreated)
}
```

### 7.4. Diferencias respecto a los miembros estáticos de Java

En Java podemos declarar miembros estáticos mediante `static`.

Kotlin no utiliza esta palabra reservada para declarar miembros de una clase.

El mecanismo habitual para agrupar miembros asociados a una clase es `companion object`.

Aunque su utilización puede parecer similar, conceptualmente no son exactamente lo mismo: un objeto acompañante es un objeto real que constituye una instancia única asociada a la clase.

---

## 8. Clases y objetos especiales de Kotlin

### 8.1. Data classes

Kotlin proporciona las clases de datos (`data class`) para representar objetos cuyo propósito principal es almacenar información.

```kotlin
data class Person(
    val name: String,
    val age: Int
)
```

Al declarar una clase con `data`, Kotlin genera automáticamente una serie de funciones útiles:

- `equals()`: compara la igualdad estructural de dos objetos.
- `hashCode()`: genera un código hash coherente con la igualdad.
- `toString()`: proporciona una representación textual del objeto.
- `copy()`: permite crear una copia modificando determinadas propiedades.
- `componentN()`: permite desestructurar el objeto.

Estas funciones se generan a partir de las propiedades declaradas en el constructor primario.

### 8.2. Igualdad en las data classes

Las clases de datos utilizan igualdad estructural, es decir, comparan los valores de sus propiedades principales.

```kotlin
data class Person(
    val name: String,
    val age: Int
)

fun main() {
    val firstPerson = Person("Ana", 20)
    val secondPerson = Person("Ana", 20)

    println(firstPerson == secondPerson)
}
```

El resultado será `true`, porque ambos objetos tienen los mismos valores en sus propiedades.

Esto es diferente de la igualdad referencial, que comprueba si dos referencias apuntan al mismo objeto.

### 8.3. La función `copy()`

Las data classes disponen de una función `copy()` que permite crear un nuevo objeto a partir de otro.

```kotlin
data class Person(
    val name: String,
    val age: Int
)

fun main() {
    val firstPerson = Person("Ana", 20)

    val secondPerson = firstPerson.copy(age = 21)

    println(firstPerson)
    println(secondPerson)
}
```

El nuevo objeto contiene inicialmente los mismos valores que el original, salvo aquellos que indiquemos explícitamente.

La copia es superficial (*shallow copy*): si alguna propiedad contiene una referencia a otro objeto mutable, ambas instancias pueden seguir compartiendo ese objeto.

### 8.4. Declaraciones `object`

Kotlin permite declarar directamente un objeto mediante la palabra reservada `object`.

```kotlin
object Configuration {
    const val APP_NAME = "MyApplication"

    var debugMode = false

    fun showConfiguration() {
        println("Aplicación: $APP_NAME")
        println("Modo depuración: $debugMode")
    }
}
```

Esta declaración crea un objeto único, conocido como singleton.

No necesitamos crear instancias de `Configuration`: podemos acceder directamente a sus miembros.

```kotlin
fun main() {
    Configuration.debugMode = true
    Configuration.showConfiguration()
}
```

Las declaraciones `object` son útiles cuando necesitamos un único objeto que concentre un conjunto de propiedades y operaciones.

### 8.5. Diferencias entre `object` y `companion object`

Aunque ambos mecanismos están relacionados con objetos únicos, se utilizan en situaciones diferentes:

- `object` declara un objeto singleton independiente.
- `companion object` declara un objeto asociado a una clase.

El primero permite crear una estructura global de acceso directo, mientras que el segundo permite agrupar miembros asociados a una clase.

---

## 9. Herencia

### 9.1. ¿Qué es la herencia?

La herencia permite definir nuevas clases a partir de otras ya existentes.

La clase original se denomina clase base o superclase, mientras que la nueva clase se denomina clase derivada o subclase.

La clase derivada hereda los miembros accesibles de la clase base y puede añadir nuevas propiedades y funciones miembro o redefinir determinados comportamientos.

La herencia permite establecer relaciones entre clases y reutilizar código.

### 9.2. Clases abiertas y finales

En Kotlin, las clases son finales por defecto. Esto significa que no pueden utilizarse como clases base.

Para permitir que una clase pueda heredarse debemos utilizar el modificador `open`.

```kotlin
open class Person {
    val name = "Ana"
}
```

Ahora podemos crear una clase derivada:

```kotlin
class Student : Person()
```

La clase `Student` hereda de `Person`.

La sintaxis `: Person()` indica la clase base y realiza la llamada a su constructor.

### 9.3. Herencia con constructores

Cuando una clase derivada hereda de una clase base que tiene un constructor primario, debe invocar ese constructor.

```kotlin
open class Person(
    val name: String,
    val age: Int
)

class Student(
    name: String,
    age: Int,
    val course: String
) : Person(name, age)
```

La clase `Student` dispone de sus propias propiedades y hereda las propiedades accesibles de `Person`.

```kotlin
fun main() {
    val student = Student("Ana", 20, "DAM")

    println(student.name)
    println(student.age)
    println(student.course)
}
```

### 9.4. Redefinición de funciones miembro

Una subclase puede redefinir una función miembro heredada cuando la clase base la ha declarado como `open`.

Para ello se utiliza el modificador `override`.

```kotlin
open class Person {
    open fun introduce() {
        println("Soy una persona")
    }
}

class Student : Person() {
    override fun introduce() {
        println("Soy un estudiante")
    }
}
```

La función `introduce()` de `Student` sustituye el comportamiento heredado.

En Kotlin, una función miembro también es final por defecto. Para permitir que una subclase la redefina, debemos declararla `open`.

### 9.5. La referencia `super`

La palabra reservada `super` permite acceder a miembros de la clase base desde una clase derivada.

Es especialmente útil cuando redefinimos una función, pero queremos conservar parte del comportamiento original.

```kotlin
open class Person {
    open fun introduce() {
        println("Soy una persona")
    }
}

class Student : Person() {
    override fun introduce() {
        super.introduce()
        println("Soy un estudiante")
    }
}
```

La llamada `super.introduce()` ejecuta la implementación de la clase base.

### 9.6. Herencia y modificadores de visibilidad

Los modificadores de visibilidad determinan qué miembros pueden utilizarse desde una clase derivada.

En particular:

- `public`: accesible desde cualquier lugar.
- `protected`: accesible desde la propia clase y sus subclases.
- `internal`: accesible desde el mismo módulo.
- `private`: no accesible directamente desde una subclase.

El modificador `protected` resulta especialmente útil cuando queremos que una clase derivada pueda utilizar un miembro sin hacerlo accesible desde el exterior.

---

## 10. Clases abstractas e interfaces

### 10.1. Clases abstractas

Una clase abstracta es una clase que no puede instanciarse directamente.

Se declara mediante la palabra reservada `abstract`.

```kotlin
abstract class Animal {
    abstract fun makeSound()
}
```

Una clase abstracta puede contener:

- Propiedades.
- Funciones miembro con implementación.
- Funciones miembro abstractas sin implementación.
- Constructores.
- Bloques de inicialización.

Las funciones y propiedades abstractas deben ser implementadas o redefinidas por las clases derivadas concretas.

### 10.2. Implementación de clases abstractas

Una clase derivada debe proporcionar una implementación de los miembros abstractos heredados, salvo que también sea abstracta.

```kotlin
abstract class Animal {
    abstract fun makeSound()
}

class Dog : Animal() {
    override fun makeSound() {
        println("Guau")
    }
}
```

No podemos crear directamente un objeto `Animal`, pero sí podemos crear objetos de clases concretas como `Dog`.

### 10.3. Interfaces

Una interfaz define un contrato que las clases pueden implementar.

Se declara mediante la palabra reservada `interface`.

```kotlin
interface Printable {
    fun print()
}
```

Una clase implementa una interfaz utilizando la misma sintaxis de dos puntos que se utiliza para la herencia.

```kotlin
class Document : Printable {
    override fun print() {
        println("Imprimiendo documento")
    }
}
```

Las interfaces pueden contener:

- Declaraciones de funciones sin implementación.
- Funciones con implementación.
- Propiedades abstractas.
- Propiedades con getters implementados.

Las interfaces no pueden almacenar estado mediante campos de respaldo propios.

### 10.4. Implementación de varias interfaces

Una clase puede implementar varias interfaces.

```kotlin
interface Printable {
    fun print()
}

interface Saveable {
    fun save()
}

class Document : Printable, Saveable {
    override fun print() {
        println("Imprimiendo documento")
    }

    override fun save() {
        println("Guardando documento")
    }
}
```

Esta característica permite que una clase asuma diferentes responsabilidades o contratos.

### 10.5. Herencia e interfaces

Kotlin permite que una clase herede de una única clase base, pero implemente tantas interfaces como necesite.

```kotlin
open class Person

interface Worker {
    fun work()
}

interface Learner {
    fun study()
}

class Student : Person(), Worker, Learner {
    override fun work() {
        println("Trabajando")
    }

    override fun study() {
        println("Estudiando")
    }
}
```

La clase `Student` hereda de `Person` e implementa los contratos definidos por `Worker` y `Learner`.

### 10.6. Conflictos entre implementaciones de interfaces

Cuando una clase implementa varias interfaces que contienen funciones con la misma firma y una implementación predeterminada, puede ser necesario resolver la ambigüedad.

Podemos indicar explícitamente qué implementación queremos utilizar mediante `super` y el nombre de la interfaz.

```kotlin
interface First {
    fun show() {
        println("Primera implementación")
    }
}

interface Second {
    fun show() {
        println("Segunda implementación")
    }
}

class Example : First, Second {
    override fun show() {
        super<First>.show()
    }
}
```

En este ejemplo se utiliza explícitamente la implementación de `First`.

---

## 11. Polimorfismo

### 11.1. ¿Qué es el polimorfismo?

El polimorfismo permite utilizar objetos de diferentes clases mediante una referencia de un tipo común, aprovechando que todos comparten una misma clase base o interfaz.

De esta forma, podemos escribir código que trabaje con una abstracción sin necesitar conocer la clase concreta de cada objeto.

### 11.2. Referencias de tipo base

Una variable declarada con el tipo de una clase base puede almacenar referencias a objetos de sus clases derivadas.

```kotlin
open class Animal {
    open fun makeSound() {
        println("Sonido de animal")
    }
}

class Dog : Animal() {
    override fun makeSound() {
        println("Guau")
    }
}

class Cat : Animal() {
    override fun makeSound() {
        println("Miau")
    }
}
```

Podemos crear referencias de tipo `Animal` que apunten a objetos de diferentes clases derivadas:

```kotlin
fun main() {
    val firstAnimal: Animal = Dog()
    val secondAnimal: Animal = Cat()

    firstAnimal.makeSound()
    secondAnimal.makeSound()
}
```

Aunque ambas variables tienen el tipo estático `Animal`, el comportamiento ejecutado depende de la clase real del objeto.

### 11.3. Despacho dinámico

Cuando se invoca una función miembro sobrescrita mediante una referencia de tipo base, Kotlin selecciona la implementación correspondiente a la clase real del objeto.

Este mecanismo se denomina despacho dinámico.

Es uno de los fundamentos del polimorfismo.

### 11.4. Polimorfismo mediante interfaces

También podemos utilizar referencias de tipo interfaz para trabajar con objetos de diferentes clases.

```kotlin
interface Drawable {
    fun draw()
}

class Circle : Drawable {
    override fun draw() {
        println("Dibujando un círculo")
    }
}

class Rectangle : Drawable {
    override fun draw() {
        println("Dibujando un rectángulo")
    }
}
```

Podemos utilizar una referencia `Drawable` para almacenar objetos de cualquiera de estas clases.

```kotlin
fun main() {
    val firstShape: Drawable = Circle()
    val secondShape: Drawable = Rectangle()

    firstShape.draw()
    secondShape.draw()
}
```

### 11.5. Comprobación de tipos con `is`

El operador `is` permite comprobar si un objeto pertenece a un tipo determinado o a alguno de sus subtipos.

```kotlin
open class Animal

class Dog : Animal()

fun main() {
    val animal: Animal = Dog()

    if (animal is Dog) {
        println("El animal es un perro")
    }
}
```

Kotlin puede utilizar esta comprobación para realizar smart casts, de manera que dentro del bloque correspondiente la variable puede tratarse como el tipo comprobado.

Este mecanismo ya se introdujo en el tema anterior al estudiar la seguridad frente a valores nulos. Ahora lo aplicamos al contexto de la herencia y el polimorfismo.

### 11.6. Conversión de tipos con `as`

El operador `as` permite realizar una conversión explícita de tipos.

```kotlin
open class Animal

class Dog : Animal() {
    fun bark() {
        println("Guau")
    }
}

fun main() {
    val animal: Animal = Dog()

    val dog = animal as Dog

    dog.bark()
}
```

La conversión solo es válida si el objeto es realmente compatible con el tipo de destino. Si no lo es, se producirá una excepción.

También existe el operador `as?`, que realiza una conversión segura y devuelve `null` cuando no es posible realizarla.

---

## 12. Resumen de los conceptos fundamentales

| Concepto | Descripción |
|---|---|
| Clase | Plantilla que define las características y el comportamiento de los objetos. |
| Objeto | Instancia concreta de una clase. |
| Propiedad | Dato que forma parte del estado de un objeto. |
| Función miembro | Operación que puede realizar un objeto. |
| Constructor | Mecanismo de inicialización de un objeto. |
| Encapsulación | Control del acceso al estado y comportamiento interno. |
| `companion object` | Objeto asociado a una clase. |
| `data class` | Clase orientada principalmente al almacenamiento de datos. |
| `object` | Declaración de un objeto singleton. |
| Herencia | Mecanismo para definir clases a partir de otras. |
| Clase abstracta | Clase que no puede instanciarse directamente y puede definir miembros abstractos. |
| Interfaz | Contrato que pueden implementar diferentes clases. |
| Polimorfismo | Capacidad de utilizar objetos de distintos tipos mediante una abstracción común. |

## 13. Ideas clave de Kotlin frente a Java

A lo largo del tema hemos visto algunas diferencias importantes entre Kotlin y Java:

- No se utiliza `new` para crear objetos.
- Las clases y funciones miembro son finales por defecto.
- Se utiliza `open` para permitir la herencia y la redefinición.
- El constructor primario se declara en la cabecera de la clase.
- Se pueden declarar propiedades directamente en el constructor mediante `val` y `var`.
- Los getters y setters se generan automáticamente.
- Se utiliza `companion object` para declarar miembros asociados a una clase.
- Las data classes generan automáticamente operaciones habituales.
- Se pueden declarar singletons directamente mediante `object`.
- Las interfaces pueden incluir implementaciones predeterminadas.