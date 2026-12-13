# Polimorfismo y conversión de tipos en Kotlin

## 1. Introducción al polimorfismo

El polimorfismo es uno de los principios fundamentales de la programación orientada a objetos. Permite trabajar con objetos de diferentes clases mediante una referencia de un tipo común, aprovechando que cada clase puede proporcionar su propia implementación de los comportamientos definidos por una clase base o una interfaz.

La palabra polimorfismo significa literalmente «muchas formas». En programación orientada a objetos, hace referencia a la capacidad de utilizar una misma operación con objetos de diferentes tipos, obteniendo un comportamiento específico según el objeto real.

Por ejemplo, podemos tener diferentes clases que representan animales:

```kotlin
open class Animal {
    open fun makeSound() {
        println("El animal hace un sonido")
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

Aunque `Dog` y `Cat` son clases diferentes, ambas heredan de `Animal` y sobrescriben su método `makeSound()`.

Esto permite utilizar una referencia de tipo `Animal` para trabajar con objetos de cualquiera de esas clases.

```kotlin
fun main() {
    val dog: Animal = Dog()
    val cat: Animal = Cat()

    dog.makeSound()
    cat.makeSound()
}
```

Salida:

```text
Guau
Miau
```

Aunque las referencias son de tipo `Animal`, se ejecuta la implementación correspondiente a la clase real de cada objeto.

Esta característica se conoce como **despacho dinámico de métodos**.

## 2. Tipo declarado y tipo real de un objeto

Para comprender el polimorfismo es importante distinguir dos conceptos:

- **Tipo declarado:** el tipo con el que se declara una variable o referencia.
- **Tipo real:** la clase a la que pertenece realmente el objeto al que apunta la referencia.

En Kotlin podemos tener:

```kotlin
val animal: Animal = Dog()
```

En este ejemplo:

- El tipo declarado de `animal` es `Animal`.
- El tipo real del objeto es `Dog`.

El tipo declarado determina qué miembros podemos utilizar directamente a través de la referencia.

```kotlin
open class Animal {
    open fun makeSound() {
        println("El animal hace un sonido")
    }
}

class Dog : Animal() {
    override fun makeSound() {
        println("Guau")
    }

    fun fetch() {
        println("El perro recoge la pelota")
    }
}

fun main() {
    val animal: Animal = Dog()

    animal.makeSound()

    // animal.fetch() // Error de compilación
}
```

Aunque el objeto real es un `Dog`, no podemos invocar `fetch()` mediante una referencia declarada como `Animal`, porque ese método no forma parte del tipo `Animal`.

Sin embargo, cuando invocamos `makeSound()`, se ejecuta la implementación de `Dog`.

Por tanto, debemos distinguir:

- La disponibilidad de los miembros depende del tipo declarado de la referencia.
- La implementación de los métodos sobrescritos depende del tipo real del objeto.

### 2.1. Polimorfismo mediante interfaces

El polimorfismo no necesita obligatoriamente una jerarquía de herencia entre clases. También podemos conseguirlo mediante interfaces.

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

fun main() {
    val firstShape: Drawable = Circle()
    val secondShape: Drawable = Rectangle()

    firstShape.draw()
    secondShape.draw()
}
```

Salida:

```text
Dibujando un círculo
Dibujando un rectángulo
```

Las clases `Circle` y `Rectangle` no necesitan heredar de una misma clase. Basta con que implementen la misma interfaz.

Esto resulta especialmente útil para diseñar sistemas flexibles, porque permite trabajar con objetos diferentes mediante un contrato común.

## 3. Sobrescritura y polimorfismo

La sobrescritura (`override`) permite que una clase derivada proporcione una implementación específica de un método heredado.

El polimorfismo aprovecha esta característica para seleccionar en tiempo de ejecución qué implementación debe ejecutarse.

```kotlin
open class Employee {
    open fun calculateSalary(): Double {
        return 1500.0
    }
}

class Manager : Employee() {
    override fun calculateSalary(): Double {
        return 2500.0
    }
}

class Developer : Employee() {
    override fun calculateSalary(): Double {
        return 2000.0
    }
}

fun printSalary(employee: Employee) {
    println("Salario: ${employee.calculateSalary()} euros")
}

fun main() {
    val manager = Manager()
    val developer = Developer()

    printSalary(manager)
    printSalary(developer)
}
```

Salida:

```text
Salario: 2500.0 euros
Salario: 2000.0 euros
```

La función `printSalary()` recibe siempre un objeto de tipo `Employee`, pero puede trabajar con objetos `Manager`, `Developer` o cualquier otra clase derivada.

No necesita conocer la clase concreta del objeto recibido.

### 3.1. Sobrecarga y sobrescritura

No debemos confundir estos dos conceptos:

| Sobrecarga (`overload`) | Sobrescritura (`override`) |
|---|---|
| Varios métodos tienen el mismo nombre y diferentes parámetros. | Una clase redefine un método heredado. |
| Se resuelve durante la compilación. | La implementación sobrescrita se selecciona en tiempo de ejecución. |
| No necesita herencia. | Necesita herencia o implementación de una interfaz. |
| Permite ofrecer distintas formas de invocar una operación. | Permite especializar un comportamiento heredado. |

Ejemplo de sobrecarga:

```kotlin
class Calculator {
    fun add(first: Int, second: Int): Int {
        return first + second
    }

    fun add(first: Double, second: Double): Double {
        return first + second
    }
}
```

Ejemplo de sobrescritura:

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
```

La sobrecarga permite definir varias versiones de una operación. La sobrescritura permite que una clase proporcione su propia versión de un comportamiento heredado.

## 4. Upcasting: conversión a un tipo más general

El upcasting consiste en tratar un objeto de una clase derivada como si fuera una instancia de una clase base o de una interfaz que implementa.

Por ejemplo:

```kotlin
open class Animal {
    open fun makeSound() {
        println("El animal hace un sonido")
    }
}

class Dog : Animal() {
    override fun makeSound() {
        println("Guau")
    }

    fun fetch() {
        println("El perro recoge la pelota")
    }
}

fun main() {
    val dog = Dog()

    val animal: Animal = dog

    animal.makeSound()
}
```

La referencia `animal` apunta al mismo objeto que `dog`, pero lo trata como un `Animal`.

En Kotlin, esta conversión es implícita cuando existe una relación de subtipo válida.

También podemos escribirla explícitamente:

```kotlin
val animal = dog as Animal
```

Aunque no es necesario utilizar `as` en este caso.

### 4.1. El objeto no cambia

Es importante comprender que el upcasting no transforma el objeto ni crea una nueva instancia.

```kotlin
val dog = Dog()
val animal: Animal = dog

println(dog === animal)
```

Salida:

```text
true
```

Ambas referencias apuntan al mismo objeto.

Lo único que cambia es el tipo mediante el que accedemos a él.

### 4.2. Upcasting con interfaces

También podemos utilizar una referencia de tipo interfaz:

```kotlin
interface Payable {
    fun pay(amount: Double)
}

class CreditCard : Payable {
    override fun pay(amount: Double) {
        println("Pago de $amount euros con tarjeta")
    }
}

class BankTransfer : Payable {
    override fun pay(amount: Double) {
        println("Transferencia de $amount euros")
    }
}

fun main() {
    val card: Payable = CreditCard()
    val transfer: Payable = BankTransfer()

    card.pay(50.0)
    transfer.pay(75.0)
}
```

Salida:

```text
Pago de 50.0 euros con tarjeta
Transferencia de 75.0 euros
```

El tipo `Payable` permite trabajar con diferentes medios de pago sin depender de sus clases concretas.

## 5. Downcasting: conversión a un tipo más específico

El downcasting consiste en tratar una referencia de un tipo general como si correspondiera a un tipo más específico.

Por ejemplo, si tenemos una referencia `Animal` que apunta realmente a un objeto `Dog`, podemos intentar recuperar el tipo `Dog`.

```kotlin
open class Animal

class Dog : Animal() {
    fun fetch() {
        println("El perro recoge la pelota")
    }
}

fun main() {
    val animal: Animal = Dog()

    val dog: Dog = animal as Dog

    dog.fetch()
}
```

Salida:

```text
El perro recoge la pelota
```

El operador `as` realiza una conversión de tipo.

Sin embargo, debemos tener cuidado: la conversión solamente será válida si el objeto real es compatible con el tipo de destino.

### 5.1. Conversión insegura

Veamos qué ocurre cuando intentamos convertir un objeto a un tipo incompatible:

```kotlin
open class Animal

class Dog : Animal()

class Cat : Animal()

fun main() {
    val animal: Animal = Cat()

    val dog = animal as Dog

    dog.toString()
}
```

Aunque `Dog` y `Cat` heredan de `Animal`, el objeto real es un `Cat`.

Por tanto, no es posible convertirlo en un `Dog`.

La operación `as` provoca una excepción `ClassCastException` cuando la conversión no es posible.

Por este motivo, antes de realizar un downcasting debemos asegurarnos de que el objeto es compatible con el tipo de destino.

## 6. Conversión segura: operador `as?`

Kotlin proporciona el operador `as?` para realizar conversiones seguras.

A diferencia de `as`, si la conversión no es posible, no se produce una excepción: el resultado es `null`.

```kotlin
open class Animal

class Dog : Animal() {
    fun fetch() {
        println("El perro recoge la pelota")
    }
}

class Cat : Animal()

fun main() {
    val animal: Animal = Cat()

    val dog = animal as? Dog

    if (dog != null) {
        dog.fetch()
    } else {
        println("El animal no es un perro")
    }
}
```

Salida:

```text
El animal no es un perro
```

El tipo de `dog` es `Dog?`, porque el resultado de la conversión puede ser un objeto `Dog` o `null`.

Podemos aprovechar los operadores de seguridad frente a nulos que ya conocemos:

```kotlin
val dog = animal as? Dog

dog?.fetch()
```

Si la conversión falla, `dog` será `null` y no se ejecutará `fetch()`.

### 6.1. Diferencias entre `as` y `as?`

| Operador | Resultado si la conversión falla |
|---|---|
| `as` | Lanza una excepción `ClassCastException`. |
| `as?` | Devuelve `null`. |

En general, es preferible utilizar `as?` cuando no podemos garantizar que el objeto pertenezca al tipo de destino.

## 7. Comprobación de tipos con `is` y `!is`

Kotlin permite comprobar el tipo real de un objeto mediante el operador `is`.

Su resultado es un valor booleano:

- `true` si el objeto pertenece al tipo indicado o a uno de sus subtipos.
- `false` en caso contrario.

```kotlin
open class Animal

class Dog : Animal()

class Cat : Animal()

fun main() {
    val firstAnimal: Animal = Dog()
    val secondAnimal: Animal = Cat()

    println(firstAnimal is Dog)
    println(secondAnimal is Dog)
}
```

Salida:

```text
true
false
```

También podemos utilizar `!is` para comprobar que un objeto no pertenece a un tipo determinado.

```kotlin
if (firstAnimal !is Cat) {
    println("El animal no es un gato")
}
```

### 7.1. Smart casts

Una característica especialmente interesante de Kotlin es la conversión inteligente de tipos (*smart cast*).

Cuando el compilador puede garantizar que una variable pertenece a un tipo determinado después de una comprobación, permite utilizar directamente los miembros de ese tipo sin realizar una conversión explícita.

```kotlin
open class Animal

class Dog : Animal() {
    fun fetch() {
        println("El perro recoge la pelota")
    }
}

fun main() {
    val animal: Animal = Dog()

    if (animal is Dog) {
        animal.fetch()
    }
}
```

Dentro del bloque `if`, Kotlin sabe que `animal` es un `Dog`.

Por eso podemos invocar `fetch()` directamente.

No necesitamos escribir:

```kotlin
if (animal is Dog) {
    (animal as Dog).fetch()
}
```

El compilador realiza automáticamente la conversión necesaria.

### 7.2. Limitaciones de los smart casts

El compilador solamente puede realizar un smart cast cuando puede garantizar que el tipo de la variable no ha cambiado entre la comprobación y su utilización.

Por ejemplo, funciona con una variable local declarada con `val`:

```kotlin
val animal: Animal = Dog()

if (animal is Dog) {
    animal.fetch()
}
```

Sin embargo, puede no funcionar con propiedades modificables o propiedades cuyo valor no pueda considerarse estable.

```kotlin
class AnimalContainer {
    var animal: Animal = Dog()

    fun execute() {
        if (animal is Dog) {
            // Puede no ser posible realizar el smart cast.
            // El valor de la propiedad podría cambiar.
        }
    }
}
```

La razón es que otra operación podría modificar la propiedad entre la comprobación y su utilización.

## 8. Comprobación de tipos con `when`

La expresión `when` permite combinar comprobaciones de tipos y ejecutar un comportamiento diferente según la clase real del objeto.

```kotlin
open class Animal

class Dog : Animal() {
    fun fetch() {
        println("El perro recoge la pelota")
    }
}

class Cat : Animal()

class Bird : Animal()

fun describeAnimal(animal: Animal) {
    when (animal) {
        is Dog -> println("Es un perro")
        is Cat -> println("Es un gato")
        is Bird -> println("Es un pájaro")
        else -> println("Es otro tipo de animal")
    }
}

fun main() {
    describeAnimal(Dog())
    describeAnimal(Cat())
    describeAnimal(Bird())
}
```

Salida:

```text
Es un perro
Es un gato
Es un pájaro
```

Dentro de cada rama, Kotlin puede realizar automáticamente el smart cast correspondiente.

Por ejemplo:

```kotlin
fun describeAnimal(animal: Animal) {
    when (animal) {
        is Dog -> animal.fetch()
        is Cat -> println("El gato está descansando")
        else -> println("Animal desconocido")
    }
}
```

En la primera rama, `animal` se trata como un `Dog`, por lo que podemos utilizar directamente sus métodos específicos.

## 9. Polimorfismo y colecciones

Una de las aplicaciones más importantes del polimorfismo consiste en almacenar objetos de diferentes clases dentro de una misma colección.

Para ello, podemos utilizar como tipo de los elementos una clase base o una interfaz común.

```kotlin
open class Animal {
    open fun makeSound() {
        println("El animal hace un sonido")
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

class Bird : Animal() {
    override fun makeSound() {
        println("Pío")
    }
}

fun main() {
    val animals: List<Animal> = listOf(
        Dog(),
        Cat(),
        Bird()
    )

    for (animal in animals) {
        animal.makeSound()
    }
}
```

Salida:

```text
Guau
Miau
Pío
```

La colección contiene objetos de diferentes clases, pero todos pueden tratarse como `Animal`.

El bucle no necesita comprobar el tipo concreto de cada elemento. Cada objeto ejecuta su propia implementación de `makeSound()`.

### 9.1. Ventajas de este enfoque

El polimorfismo permite escribir código que no depende de las clases concretas que utiliza.

Por ejemplo, podemos incorporar una nueva clase:

```kotlin
class Cow : Animal() {
    override fun makeSound() {
        println("Muuu")
    }
}
```

Y añadirla a la colección:

```kotlin
val animals: List<Animal> = listOf(
    Dog(),
    Cat(),
    Bird(),
    Cow()
)
```

No necesitamos modificar el código que recorre la colección.

Esta capacidad facilita la ampliación y el mantenimiento de los programas.

---

# 10. Aplicaciones del polimorfismo: patrones de diseño

Hasta ahora hemos estudiado el polimorfismo como una característica del lenguaje y de la programación orientada a objetos.

Sin embargo, su importancia va mucho más allá de poder utilizar referencias de un tipo común.

El polimorfismo es una herramienta fundamental para construir programas flexibles, extensibles y con un menor acoplamiento entre sus componentes.

Muchos patrones de diseño aprovechan precisamente esta característica.

Un patrón de diseño es una solución general y reutilizable a un problema habitual de diseño de software. No es una implementación concreta que podamos copiar directamente, sino una forma de organizar las clases y los objetos para resolver determinados problemas.

A continuación estudiaremos algunos patrones que utilizan el polimorfismo.

## 10.1. Strategy (Estrategia)

El patrón Strategy permite definir diferentes algoritmos o comportamientos, encapsularlos en clases independientes e intercambiarlos sin modificar el código que los utiliza.

La idea fundamental consiste en definir una interfaz común para todas las estrategias.

De esta forma, el objeto que necesita realizar una operación no tiene que conocer qué algoritmo concreto se está utilizando.

### Problema

Imaginemos que estamos desarrollando una aplicación que permite calcular el descuento aplicable a una compra.

Podríamos implementar todos los descuentos mediante condicionales:

```kotlin
class ShoppingCart {
    fun calculateDiscount(
        price: Double,
        customerType: String
    ): Double {
        return when (customerType) {
            "REGULAR" -> price * 0.05
            "PREMIUM" -> price * 0.15
            "VIP" -> price * 0.25
            else -> 0.0
        }
    }
}
```

Este planteamiento funciona, pero presenta algunos inconvenientes:

- La clase `ShoppingCart` conoce todos los tipos de descuento.
- Cada nuevo tipo de descuento obliga a modificar esta clase.
- La lógica de cálculo está concentrada en un único lugar.
- Resulta más difícil incorporar nuevos algoritmos sin modificar código existente.

### Solución mediante Strategy

Podemos definir una interfaz que represente una estrategia de descuento:

```kotlin
interface DiscountStrategy {
    fun calculateDiscount(price: Double): Double
}
```

A continuación, implementamos cada estrategia en una clase independiente:

```kotlin
class RegularDiscount : DiscountStrategy {
    override fun calculateDiscount(price: Double): Double {
        return price * 0.05
    }
}

class PremiumDiscount : DiscountStrategy {
    override fun calculateDiscount(price: Double): Double {
        return price * 0.15
    }
}

class VipDiscount : DiscountStrategy {
    override fun calculateDiscount(price: Double): Double {
        return price * 0.25
    }
}
```

Ahora podemos crear una clase que utilice una estrategia de descuento:

```kotlin
class ShoppingCart(
    private val discountStrategy: DiscountStrategy
) {
    fun calculateTotal(price: Double): Double {
        val discount = discountStrategy.calculateDiscount(price)

        return price - discount
    }
}
```

La clase `ShoppingCart` no necesita conocer las clases `RegularDiscount`, `PremiumDiscount` o `VipDiscount`.

Solamente necesita trabajar con la interfaz `DiscountStrategy`.

Podemos utilizar cualquiera de las estrategias:

```kotlin
fun main() {
    val regularCart = ShoppingCart(RegularDiscount())
    val premiumCart = ShoppingCart(PremiumDiscount())
    val vipCart = ShoppingCart(VipDiscount())

    println("Total: ${regularCart.calculateTotal(100.0)} euros")
    println("Total: ${premiumCart.calculateTotal(100.0)} euros")
    println("Total: ${vipCart.calculateTotal(100.0)} euros")
}
```

Salida:

```text
Total: 95.0 euros
Total: 85.0 euros
Total: 75.0 euros
```

### Cambiar una estrategia durante la ejecución

También podemos permitir que la estrategia se modifique durante la vida del objeto.

Para ello, podemos declarar la propiedad como `var`:

```kotlin
class ShoppingCart(
    private var discountStrategy: DiscountStrategy
) {
    fun calculateTotal(price: Double): Double {
        val discount = discountStrategy.calculateDiscount(price)

        return price - discount
    }

    fun changeStrategy(strategy: DiscountStrategy) {
        discountStrategy = strategy
    }
}
```

Ahora podemos cambiar el comportamiento del carrito:

```kotlin
fun main() {
    val cart = ShoppingCart(RegularDiscount())

    println("Total: ${cart.calculateTotal(100.0)} euros")

    cart.changeStrategy(VipDiscount())

    println("Total: ${cart.calculateTotal(100.0)} euros")
}
```

Salida:

```text
Total: 95.0 euros
Total: 75.0 euros
```

### ¿Qué aporta Strategy?

- Cada algoritmo está encapsulado en su propia clase.
- Podemos incorporar nuevas estrategias sin modificar la clase que las utiliza.
- Podemos intercambiar comportamientos durante la ejecución.
- La clase principal depende de una abstracción y no de implementaciones concretas.

**Idea fundamental:** Strategy permite sustituir un comportamiento por otro mediante objetos que implementan una misma interfaz.

## 10.2. Template Method (Método plantilla)

El patrón Template Method define la estructura general de un algoritmo en una clase base y permite que las clases derivadas implementen determinados pasos.

La clase base establece qué operaciones deben realizarse y en qué orden, mientras que las clases derivadas proporcionan los detalles específicos.

### Problema

Imaginemos que tenemos una aplicación que procesa diferentes tipos de documentos.

Todos deben seguir una secuencia común:

1. Abrir el documento.
2. Leer su contenido.
3. Procesar la información.
4. Cerrar el documento.

Sin embargo, la forma de leer y procesar la información depende del tipo de documento.

Podríamos implementar toda la secuencia por separado en cada clase, pero estaríamos duplicando código.

### Solución mediante Template Method

Definimos una clase abstracta que establece la estructura del algoritmo:

```kotlin
abstract class DocumentProcessor {
    fun processDocument() {
        openDocument()
        readContent()
        processContent()
        closeDocument()
    }

    protected fun openDocument() {
        println("Abriendo documento")
    }

    protected abstract fun readContent()

    protected abstract fun processContent()

    protected fun closeDocument() {
        println("Cerrando documento")
    }
}
```

El método `processDocument()` define la secuencia completa.

Los métodos `readContent()` y `processContent()` son abstractos, por lo que cada clase derivada debe proporcionar su propia implementación.

Creamos dos procesadores:

```kotlin
class PdfProcessor : DocumentProcessor() {
    override fun readContent() {
        println("Leyendo contenido PDF")
    }

    override fun processContent() {
        println("Procesando información del PDF")
    }
}

class TextProcessor : DocumentProcessor() {
    override fun readContent() {
        println("Leyendo contenido de texto")
    }

    override fun processContent() {
        println("Procesando información del texto")
    }
}
```

Podemos utilizar ambos procesadores:

```kotlin
fun main() {
    val pdfProcessor: DocumentProcessor = PdfProcessor()
    val textProcessor: DocumentProcessor = TextProcessor()

    pdfProcessor.processDocument()

    println()

    textProcessor.processDocument()
}
```

Salida:

```text
Abriendo documento
Leyendo contenido PDF
Procesando información del PDF
Cerrando documento

Abriendo documento
Leyendo contenido de texto
Procesando información del texto
Cerrando documento
```

La secuencia del algoritmo está definida una sola vez en la clase base.

Las clases derivadas únicamente proporcionan los pasos que necesitan un comportamiento específico.

### ¿Qué aporta Template Method?

- Evita duplicar la estructura de un algoritmo.
- Centraliza el orden de las operaciones.
- Permite especializar determinados pasos mediante sobrescritura.
- Facilita mantener una secuencia común para diferentes implementaciones.

**Idea fundamental:** Template Method permite definir un algoritmo general y dejar que las clases derivadas personalicen algunos de sus pasos.

## 10.3. State (Estado)

El patrón State permite modificar el comportamiento de un objeto dependiendo de su estado interno.

En lugar de concentrar todas las decisiones en una serie de condicionales, cada estado se representa mediante una clase independiente.

### Problema

Imaginemos un personaje de un videojuego que puede encontrarse en diferentes estados:

- En reposo.
- Caminando.
- Atacando.

Podríamos controlar su comportamiento mediante una propiedad y una expresión `when`:

```kotlin
class Character {
    var state = "IDLE"

    fun update() {
        when (state) {
            "IDLE" -> println("El personaje está en reposo")
            "WALKING" -> println("El personaje está caminando")
            "ATTACKING" -> println("El personaje está atacando")
        }
    }
}
```

Este planteamiento puede ser suficiente para un ejemplo sencillo, pero a medida que añadimos estados y comportamientos, la clase empieza a acumular demasiadas responsabilidades.

Además, cada nuevo estado obliga a modificar los condicionales existentes.

### Solución mediante State

Definimos una interfaz que representa el comportamiento de un estado:

```kotlin
interface CharacterState {
    fun execute()
}
```

Creamos una clase para cada estado:

```kotlin
class IdleState : CharacterState {
    override fun execute() {
        println("El personaje está en reposo")
    }
}

class WalkingState : CharacterState {
    override fun execute() {
        println("El personaje está caminando")
    }
}

class AttackingState : CharacterState {
    override fun execute() {
        println("El personaje está atacando")
    }
}
```

Ahora el personaje mantiene una referencia al estado actual:

```kotlin
class Character(
    private var currentState: CharacterState
) {
    fun update() {
        currentState.execute()
    }

    fun changeState(state: CharacterState) {
        currentState = state
    }
}
```

Podemos cambiar el estado del personaje durante la ejecución:

```kotlin
fun main() {
    val character = Character(IdleState())

    character.update()

    character.changeState(WalkingState())
    character.update()

    character.changeState(AttackingState())
    character.update()
}
```

Salida:

```text
El personaje está en reposo
El personaje está caminando
El personaje está atacando
```

La clase `Character` no necesita conocer los detalles de cada estado.

Simplemente delega la ejecución en el objeto que representa su estado actual.

### ¿Qué aporta State?

- Separa los comportamientos asociados a cada estado.
- Evita acumular grandes estructuras condicionales.
- Permite incorporar nuevos estados de forma independiente.
- Facilita cambiar el comportamiento de un objeto durante la ejecución.

**Idea fundamental:** State permite que un objeto cambie su comportamiento sustituyendo el objeto que representa su estado actual.

## 10.4. Adapter (Adaptador)

El patrón Adapter permite utilizar una clase que proporciona una interfaz diferente a la que necesita nuestro programa.

Para ello, se crea una clase adaptadora que transforma las llamadas de una interfaz en llamadas compatibles con otra.

### Problema

Imaginemos que nuestra aplicación necesita enviar mensajes mediante una interfaz común:

```kotlin
interface MessageSender {
    fun sendMessage(message: String)
}
```

Podemos tener una implementación que envía mensajes por correo electrónico:

```kotlin
class EmailSender : MessageSender {
    override fun sendMessage(message: String) {
        println("Enviando correo: $message")
    }
}
```

Sin embargo, queremos incorporar una biblioteca externa que proporciona una clase con una interfaz diferente:

```kotlin
class ExternalSmsService {
    fun sendSms(text: String) {
        println("Enviando SMS: $text")
    }
}
```

El problema es que `ExternalSmsService` no implementa `MessageSender` y utiliza un método diferente: `sendSms()`.

No podemos utilizarla directamente donde se espera un objeto `MessageSender`.

### Solución mediante Adapter

Creamos una clase adaptadora que implementa nuestra interfaz y utiliza internamente el servicio externo:

```kotlin
class SmsAdapter(
    private val smsService: ExternalSmsService
) : MessageSender {

    override fun sendMessage(message: String) {
        smsService.sendSms(message)
    }
}
```

Ahora podemos utilizar ambos sistemas de envío de la misma manera:

```kotlin
class NotificationService(
    private val messageSender: MessageSender
) {
    fun notifyUser(message: String) {
        messageSender.sendMessage(message)
    }
}
```

Código de utilización:

```kotlin
fun main() {
    val emailService = NotificationService(EmailSender())

    val smsService = NotificationService(
        SmsAdapter(ExternalSmsService())
    )

    emailService.notifyUser("Bienvenido a la aplicación")
    smsService.notifyUser("Tu pedido está preparado")
}
```

Salida:

```text
Enviando correo: Bienvenido a la aplicación
Enviando SMS: Tu pedido está preparado
```

La clase `NotificationService` no necesita conocer la implementación concreta del sistema de envío.

El adaptador se encarga de traducir la llamada `sendMessage()` a la operación `sendSms()` que espera el servicio externo.

### ¿Qué aporta Adapter?

- Permite reutilizar clases y bibliotecas existentes.
- Evita modificar el código de componentes externos.
- Desacopla el código cliente de las interfaces específicas de cada biblioteca.
- Permite integrar componentes que originalmente no son compatibles.

**Idea fundamental:** Adapter permite que dos componentes con interfaces incompatibles puedan trabajar juntos.

## 10.5. Recuperación de Factory Method

El patrón Factory Method ya lo hemos estudiado en el apartado de patrones creacionales.

Ahora podemos recuperar brevemente la idea desde el punto de vista del polimorfismo.

Una fábrica puede devolver una referencia de una clase base o de una interfaz, aunque internamente cree objetos de diferentes clases concretas.

Por ejemplo:

```kotlin
interface Notification {
    fun send()
}

class EmailNotification : Notification {
    override fun send() {
        println("Enviando notificación por correo")
    }
}

class SmsNotification : Notification {
    override fun send() {
        println("Enviando notificación por SMS")
    }
}
```

Podemos crear una fábrica:

```kotlin
object NotificationFactory {
    fun create(type: String): Notification {
        return when (type) {
            "EMAIL" -> EmailNotification()
            "SMS" -> SmsNotification()
            else -> throw IllegalArgumentException("Tipo desconocido")
        }
    }
}
```

El código cliente trabaja únicamente con la interfaz `Notification`:

```kotlin
fun main() {
    val notification = NotificationFactory.create("EMAIL")

    notification.send()
}
```

Salida:

```text
Enviando notificación por correo
```

La fábrica decide qué objeto crear, pero el código que utiliza el resultado no necesita conocer su clase concreta.

Esto combina dos ideas:

- El patrón Factory Method o una técnica de creación equivalente permite centralizar la creación de objetos.
- El polimorfismo permite trabajar con los objetos creados mediante una interfaz común.

En este ejemplo concreto estamos utilizando una fábrica sencilla centralizada (*Simple Factory*), no el patrón GoF Factory Method en su definición estricta. La idea importante aquí es cómo se aprovecha el tipo común devuelto por la fábrica.

## 11. Comparación de los patrones estudiados

Aunque todos estos patrones pueden utilizar el polimorfismo, resuelven problemas diferentes.

| Patrón | Problema que resuelve | Mecanismo principal |
|---|---|---|
| Strategy | Necesidad de intercambiar algoritmos o comportamientos. | Composición e interfaces. |
| Template Method | Necesidad de compartir la estructura de un algoritmo y especializar algunos pasos. | Herencia y sobrescritura. |
| State | Necesidad de modificar el comportamiento según el estado de un objeto. | Composición e interfaces. |
| Adapter | Necesidad de integrar componentes con interfaces incompatibles. | Composición e interfaces. |
| Factory Method | Necesidad de delegar la creación de objetos en métodos especializados. | Creación de objetos y polimorfismo. |

Es importante observar que no todos los patrones utilizan el polimorfismo de la misma manera:

- Strategy, State y Adapter utilizan principalmente composición y delegación.
- Template Method utiliza principalmente herencia y sobrescritura.
- Factory Method puede utilizar una jerarquía de creadores y productos para delegar la creación.

No debemos utilizar un patrón simplemente porque podamos hacerlo. Cada uno resuelve un problema de diseño concreto y puede añadir complejidad innecesaria si se aplica sin necesidad.

---

# 12. Comparación con Java

Los conceptos de polimorfismo y conversión de tipos son muy similares en Kotlin y Java, ya que ambos lenguajes se basan en el modelo de objetos de la plataforma JVM.

Sin embargo, existen algunas diferencias importantes.

## 12.1. Declaración de referencias polimórficas

Java:

```java
Animal animal = new Dog();
animal.makeSound();
```

Kotlin:

```kotlin
val animal: Animal = Dog()
animal.makeSound()
```

En ambos casos, la referencia se declara con un tipo general y apunta a un objeto de una clase derivada.

La implementación sobrescrita se selecciona dinámicamente.

## 12.2. Conversión de tipos

Java:

```java
Animal animal = new Dog();

Dog dog = (Dog) animal;
dog.fetch();
```

Kotlin:

```kotlin
val animal: Animal = Dog()

val dog = animal as Dog
dog.fetch()
```

Java utiliza la sintaxis de conversión entre paréntesis.

Kotlin utiliza el operador `as`.

## 12.3. Conversión segura

En Java, normalmente comprobamos primero el tipo con `instanceof`:

```java
if (animal instanceof Dog) {
    Dog dog = (Dog) animal;
    dog.fetch();
}
```

En Kotlin podemos utilizar `is` y aprovechar los smart casts:

```kotlin
if (animal is Dog) {
    animal.fetch()
}
```

No necesitamos realizar una conversión explícita.

También podemos utilizar `as?` cuando queremos intentar una conversión y obtener `null` si no es posible:

```kotlin
val dog = animal as? Dog

dog?.fetch()
```

## 12.4. Tabla comparativa

| Concepto | Java | Kotlin |
|---|---|---|
| Comprobación de tipo | `instanceof` | `is` |
| Comprobación de tipo negativa | `!(obj instanceof Type)` | `!is` |
| Conversión explícita | `(Type) object` | `object as Type` |
| Conversión segura | Comprobación previa con `instanceof` | `as?` |
| Conversión inteligente | No existe de forma equivalente | Smart cast |
| Despacho dinámico | Sí | Sí |
| Referencias polimórficas | Sí | Sí |

---

# 13. Resumen

El polimorfismo permite trabajar con objetos de diferentes clases mediante referencias de un tipo común.

Sus características principales son:

- El tipo declarado de una referencia determina los miembros que podemos utilizar.
- El tipo real del objeto determina qué implementación sobrescrita se ejecuta.
- El despacho dinámico permite seleccionar la implementación durante la ejecución.
- El upcasting permite tratar un objeto de una clase derivada como una instancia de un tipo más general.
- El downcasting permite recuperar un tipo más específico.
- `as` realiza conversiones que pueden provocar una excepción.
- `as?` realiza conversiones seguras y devuelve `null` cuando no son posibles.
- `is` y `!is` permiten comprobar el tipo real de un objeto.
- Los smart casts permiten utilizar directamente un tipo comprobado sin realizar conversiones explícitas.
- Las colecciones polimórficas permiten almacenar y procesar objetos de diferentes clases mediante un tipo común.

También hemos estudiado algunos patrones de diseño que aprovechan el polimorfismo:

- **Strategy:** intercambiar algoritmos o comportamientos.
- **Template Method:** definir la estructura de un algoritmo y especializar algunos pasos.
- **State:** modificar el comportamiento según el estado de un objeto.
- **Adapter:** integrar componentes con interfaces incompatibles.
- **Factory Method:** delegar la creación de objetos y trabajar con los productos mediante tipos comunes.

El polimorfismo es mucho más que una característica sintáctica: es una herramienta esencial para diseñar aplicaciones extensibles, reutilizables y con un bajo acoplamiento entre sus componentes.