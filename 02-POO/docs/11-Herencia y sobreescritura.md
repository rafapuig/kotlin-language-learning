# Herencia y sobrescritura en Kotlin

## 1. Introducción a la herencia

La herencia es uno de los mecanismos fundamentales de la programación orientada a objetos. Permite definir una clase nueva a partir de otra existente, reutilizando sus características y ampliando o especializando su comportamiento.

La clase de la que se hereda se denomina **clase base**, **superclase** o **clase padre**. La clase que hereda se denomina **clase derivada**, **subclase** o **clase hija**.

Por ejemplo, podemos tener una clase `Vehicle` que represente las características comunes de los vehículos y crear otras clases más específicas, como `Car` y `Motorcycle`.

La relación de herencia representa una relación de especialización:

- Un coche es un vehículo.
- Una motocicleta es un vehículo.
- Un camión es un vehículo.

Esta relación suele expresarse mediante la idea de que una clase derivada **es un tipo de** la clase base (*is-a relationship*).

### 1.1. ¿Para qué sirve la herencia?

La herencia permite:

- Reutilizar propiedades y funciones definidas en una clase existente.
- Especializar una clase para representar un tipo más concreto de objeto.
- Ampliar el comportamiento de una clase.
- Sobrescribir operaciones heredadas para proporcionar implementaciones específicas.
- Establecer relaciones de especialización entre tipos.

No obstante, la herencia debe utilizarse cuando existe una relación conceptual adecuada entre las clases. No conviene emplearla únicamente para evitar escribir código repetido.

---

## 2. Declaración de clases heredables: `open`

En Kotlin, las clases son **finales por defecto**. Esto significa que no pueden utilizarse como clases base, salvo que se indique expresamente lo contrario.

Para permitir que una clase pueda ser heredada, debemos declararla mediante el modificador `open`.

```kotlin
open class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }
}

class Car : Vehicle()
```

En este ejemplo:

- `Vehicle` es la clase base y está declarada como `open`.
- `Car` es una clase derivada de `Vehicle`.
- La sintaxis `: Vehicle()` indica que `Car` hereda de `Vehicle`.

Podemos crear objetos de ambas clases:

```kotlin
fun main() {
    val vehicle = Vehicle()
    val car = Car()

    vehicle.start()
    car.start()
}
```

El objeto `car` puede utilizar la función `start()` porque la ha heredado de `Vehicle`.

### 2.1. Comparación con Java

En Java, las clases son heredables por defecto, salvo que se declaren con el modificador `final`.

```java
class Vehicle {
    void start() {
        System.out.println("El vehículo ha arrancado");
    }
}

class Car extends Vehicle {
}
```

En Kotlin ocurre lo contrario:

- Java: las clases son heredables por defecto.
- Kotlin: las clases son finales por defecto.

Por tanto, en Kotlin debemos utilizar `open` cuando queremos permitir la herencia.

Esta decisión de diseño evita que una clase pueda ser extendida accidentalmente y hace explícita la intención de permitir la especialización.

---

## 3. Herencia de clases

Para heredar de una clase en Kotlin utilizamos los dos puntos (`:`), seguidos del nombre de la clase base y de una llamada a su constructor.

```kotlin
open class Vehicle(
    val brand: String,
    val model: String
)

class Car(
    brand: String,
    model: String
) : Vehicle(brand, model)
```

La clase `Car` recibe dos parámetros y los utiliza para invocar el constructor de `Vehicle`.

Los parámetros `brand` y `model` de `Car` no llevan `val` ni `var` porque no necesitamos crear propiedades nuevas: las propiedades ya están declaradas en la clase base.

Podemos utilizar las propiedades heredadas:

```kotlin
fun main() {
    val car = Car("Toyota", "Corolla")

    println("Marca: ${car.brand}")
    println("Modelo: ${car.model}")
}
```

El objeto `Car` dispone de las propiedades declaradas en `Vehicle`.

### 3.1. La llamada al constructor de la clase base

En Kotlin, la llamada al constructor de la clase base se escribe en la declaración de la clase derivada:

```kotlin
class Car(
    brand: String,
    model: String
) : Vehicle(brand, model)
```

No se utiliza la palabra `extends` de Java.

En Java escribiríamos:

```java
class Car extends Vehicle {

    Car(String brand, String model) {
        super(brand, model);
    }
}
```

En Kotlin, la llamada al constructor de la clase base forma parte de la propia declaración de la clase.

### 3.2. Herencia y propiedades

Una clase derivada hereda las propiedades accesibles de su clase base.

```kotlin
open class Person(
    val name: String,
    var age: Int
)

class Student(
    name: String,
    age: Int,
    val course: String
) : Person(name, age)
```

La clase `Student` dispone de las propiedades:

- `name`, heredada de `Person`.
- `age`, heredada de `Person`.
- `course`, declarada en `Student`.

Podemos utilizar todas ellas:

```kotlin
fun main() {
    val student = Student("Ana", 20, "DAM")

    println("Nombre: ${student.name}")
    println("Edad: ${student.age}")
    println("Curso: ${student.course}")

    student.age = 21
}
```

La clase derivada no necesita volver a declarar las propiedades heredadas.

---

## 4. Herencia de funciones

Una clase derivada también hereda las funciones accesibles de su clase base.

```kotlin
open class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }

    fun stop() {
        println("El vehículo se ha detenido")
    }
}

class Car : Vehicle()
```

La clase `Car` hereda las funciones `start()` y `stop()`.

```kotlin
fun main() {
    val car = Car()

    car.start()
    car.stop()
}
```

No es necesario volver a implementar las funciones heredadas si su comportamiento resulta adecuado para la clase derivada.

### 4.1. Añadir nuevas funciones

Una clase derivada puede incorporar nuevas funciones que no existen en la clase base.

```kotlin
open class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }
}

class Car : Vehicle() {
    fun openTrunk() {
        println("Maletero abierto")
    }
}
```

La clase `Car` dispone de la función heredada `start()` y de su propia función `openTrunk()`.

```kotlin
fun main() {
    val car = Car()

    car.start()
    car.openTrunk()
}
```

La herencia permite ampliar las capacidades de una clase sin modificar directamente su implementación original.

---

## 5. Sobrescritura de funciones: `override`

En ocasiones, una clase derivada necesita proporcionar una implementación diferente de una función heredada.

Este mecanismo se denomina **sobrescritura** (*overriding*).

En Kotlin, para permitir que una función pueda sobrescribirse, debemos declararla como `open` en la clase base.

En la clase derivada utilizaremos el modificador `override`.

```kotlin
open class Vehicle {
    open fun start() {
        println("El vehículo ha arrancado")
    }
}

class Car : Vehicle() {
    override fun start() {
        println("El coche ha arrancado")
    }
}
```

En este ejemplo:

- `Vehicle` declara `start()` como `open`, permitiendo sobrescribirla.
- `Car` proporciona una implementación propia mediante `override`.

Podemos comprobar el resultado:

```kotlin
fun main() {
    val vehicle = Vehicle()
    val car = Car()

    vehicle.start()
    car.start()
}
```

Salida:

```text
El vehículo ha arrancado
El coche ha arrancado
```

La función que se ejecuta depende del tipo real del objeto.

### 5.1. `override` es obligatorio

En Kotlin, cuando sobrescribimos una función heredada debemos utilizar obligatoriamente el modificador `override`.

Esto permite que el compilador compruebe que realmente existe una función sobrescribible con la que estamos trabajando.

Por ejemplo, el siguiente código no compila:

```kotlin
open class Vehicle {
    open fun start() {
        println("El vehículo ha arrancado")
    }
}

class Car : Vehicle() {
    fun start() {
        println("El coche ha arrancado")
    }
}
```

La función `start()` de `Car` intenta declarar una función con la misma firma que una función heredada, pero no utiliza `override`.

Debemos escribir:

```kotlin
class Car : Vehicle() {
    override fun start() {
        println("El coche ha arrancado")
    }
}
```

### 5.2. Diferencia entre sobrecarga y sobrescritura

No debemos confundir la sobrescritura con la sobrecarga.

**Sobrecarga (*overloading*)**

Consiste en declarar varias funciones con el mismo nombre, pero con diferentes listas de parámetros.

```kotlin
class Calculator {
    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun add(a: Double, b: Double): Double {
        return a + b
    }
}
```

**Sobrescritura (*overriding*)**

Consiste en proporcionar una nueva implementación de una función heredada que ha sido declarada como sobrescribible.

```kotlin
open class Animal {
    open fun makeSound() {
        println("El animal emite un sonido")
    }
}

class Dog : Animal() {
    override fun makeSound() {
        println("Guau")
    }
}
```

La sobrecarga permite utilizar un mismo nombre con diferentes parámetros. La sobrescritura permite especializar el comportamiento heredado.

---

## 6. Sobrescritura de propiedades

En Kotlin también podemos sobrescribir propiedades heredadas.

Para ello, la propiedad de la clase base debe declararse como `open`.

Por ejemplo:

```kotlin
open class Animal {
    open val sound: String = "Sonido desconocido"
}

class Dog : Animal() {
    override val sound: String = "Guau"
}
```

La clase `Dog` proporciona un valor específico para la propiedad heredada.

```kotlin
fun main() {
    val animal = Animal()
    val dog = Dog()

    println(animal.sound)
    println(dog.sound)
}
```

Salida:

```text
Sonido desconocido
Guau
```

### 6.1. Sobrescribir una propiedad `val` con `var`

Una propiedad declarada como `val` en la clase base puede sobrescribirse como `var` en la clase derivada.

```kotlin
open class User {
    open val name: String = "Usuario"
}

class Admin : User() {
    override var name: String = "Administrador"
}
```

Esto es posible porque una propiedad `var` proporciona tanto un getter como un setter, mientras que una propiedad `val` solamente proporciona un getter.

Sin embargo, no podemos sobrescribir una propiedad `var` con una propiedad `val`, porque estaríamos eliminando la posibilidad de modificarla que ofrece la clase base.

---

## 7. Modificadores `open` y `final`

En Kotlin, los miembros de una clase también son finales por defecto.

Aunque una clase sea `open`, sus funciones y propiedades no pueden sobrescribirse automáticamente.

Para permitir la sobrescritura debemos declarar expresamente el miembro como `open`.

```kotlin
open class Vehicle {
    fun stop() {
        println("El vehículo se ha detenido")
    }

    open fun start() {
        println("El vehículo ha arrancado")
    }
}

class Car : Vehicle() {
    override fun start() {
        println("El coche ha arrancado")
    }
}
```

En este ejemplo:

- `Vehicle` permite la herencia porque es `open`.
- `start()` permite la sobrescritura porque también es `open`.
- `stop()` no puede sobrescribirse porque es final por defecto.

### 7.1. El modificador `final`

Podemos utilizar explícitamente `final` para impedir que un miembro pueda volver a sobrescribirse.

```kotlin
open class Vehicle {
    open fun start() {
        println("El vehículo ha arrancado")
    }
}

open class Car : Vehicle() {
    final override fun start() {
        println("El coche ha arrancado")
    }
}

class ElectricCar : Car()
```

Aunque `Car` es una clase abierta, su función `start()` es final porque se ha declarado expresamente así.

Por tanto, `ElectricCar` no puede volver a sobrescribirla.

### 7.2. Resumen de los modificadores

| Modificador | Significado |
|---|---|
| `open` en una clase | Permite heredar de ella |
| `open` en una función o propiedad | Permite sobrescribirla |
| `override` | Indica que se sobrescribe un miembro heredado |
| `final` | Impide la herencia o sobrescritura correspondiente |

En Kotlin, una clase o un miembro son finales por defecto.

---

## 8. Acceso a la implementación heredada mediante `super`

Cuando sobrescribimos una función, podemos necesitar ejecutar también la implementación de la clase base.

Para acceder a ella utilizamos la palabra clave `super`.

```kotlin
open class Vehicle {
    open fun start() {
        println("Comprobando el vehículo")
        println("El vehículo ha arrancado")
    }
}

class Car : Vehicle() {
    override fun start() {
        super.start()
        println("El sistema del coche está preparado")
    }
}
```

La llamada:

```kotlin
super.start()
```

ejecuta la implementación de `start()` definida en la clase base.

Podemos utilizarla al principio, al final o en cualquier otro punto de la implementación sobrescrita.

```kotlin
fun main() {
    val car = Car()

    car.start()
}
```

Salida:

```text
Comprobando el vehículo
El vehículo ha arrancado
El sistema del coche está preparado
```

### 8.1. Acceder a propiedades de la clase base

También podemos utilizar `super` para acceder a miembros heredados cuando necesitamos referirnos específicamente a su implementación original.

```kotlin
open class Animal {
    open val sound: String = "Sonido desconocido"

    open fun makeSound() {
        println(sound)
    }
}

class Dog : Animal() {
    override val sound: String = "Guau"

    override fun makeSound() {
        println("El perro hace: ${super.sound}")
    }
}
```

En este ejemplo, `super.sound` permite acceder a la implementación de la propiedad definida en `Animal`.

---

## 9. Constructores e inicialización en la herencia

La herencia también afecta al proceso de creación e inicialización de los objetos.

Cuando creamos un objeto de una clase derivada, primero debe inicializarse la parte correspondiente a la clase base.

### 9.1. Inicialización de la clase base

Consideremos el siguiente ejemplo:

```kotlin
open class Vehicle(
    val brand: String
) {
    init {
        println("Inicializando vehículo")
    }
}

class Car(
    brand: String,
    val model: String
) : Vehicle(brand) {
    init {
        println("Inicializando coche")
    }
}
```

Al crear un objeto `Car`:

```kotlin
fun main() {
    val car = Car("Toyota", "Corolla")
}
```

La salida será:

```text
Inicializando vehículo
Inicializando coche
```

La inicialización de la clase base se realiza antes que la inicialización de la clase derivada.

### 9.2. Orden de inicialización

De forma general, al crear un objeto de una clase derivada se sigue este orden:

1. Se evalúan los argumentos necesarios para llamar al constructor de la clase base.
2. Se inicializa la clase base.
3. Se inicializan las propiedades declaradas en la clase derivada, siguiendo el orden de declaración.
4. Se ejecutan los bloques `init` de la clase derivada, siguiendo el orden de declaración.
5. Se ejecuta el cuerpo del constructor secundario, si se ha utilizado uno.

Este orden es importante cuando los constructores o los bloques `init` realizan operaciones que dependen de otras propiedades.

### 9.3. Constructores secundarios en clases derivadas

Una clase derivada puede declarar constructores secundarios.

Cuando una clase tiene un constructor primario, sus constructores secundarios deben delegar en él mediante `this(...)`.

El constructor primario, a su vez, realiza la llamada al constructor de la clase base.

```kotlin
open class Vehicle(
    val brand: String
)

class Car(
    brand: String,
    val model: String
) : Vehicle(brand) {

    constructor(brand: String) : this(brand, "Desconocido")
}
```

Podemos crear objetos utilizando ambos constructores:

```kotlin
fun main() {
    val car1 = Car("Toyota", "Corolla")
    val car2 = Car("Ford")

    println("${car1.brand} ${car1.model}")
    println("${car2.brand} ${car2.model}")
}
```

Salida:

```text
Toyota Corolla
Ford Desconocido
```

La llamada a `this(...)` permite que el constructor secundario delegue en el constructor primario de la propia clase.

La llamada al constructor de la clase base se encuentra en la declaración de la clase:

```kotlin
) : Vehicle(brand)
```

---

## 10. Herencia multinivel

La herencia puede organizarse en varios niveles.

Una clase puede heredar de otra clase que, a su vez, hereda de una tercera.

Por ejemplo:

```kotlin
open class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }
}

open class Car : Vehicle() {
    fun openTrunk() {
        println("Maletero abierto")
    }
}

class ElectricCar : Car() {
    fun chargeBattery() {
        println("Cargando batería")
    }
}
```

En este ejemplo tenemos tres niveles:

```text
Vehicle
   |
   v
  Car
   |
   v
ElectricCar
```

La clase `ElectricCar` hereda las características accesibles de `Car` y, de forma indirecta, las de `Vehicle`.

Podemos utilizar todas las funciones heredadas:

```kotlin
fun main() {
    val car = ElectricCar()

    car.start()
    car.openTrunk()
    car.chargeBattery()
}
```

La herencia multinivel permite organizar jerarquías de especialización, aunque debemos evitar crear jerarquías innecesariamente profundas o complejas.

---

## 11. El principio de sustitución de Liskov (LSP)

La herencia no consiste únicamente en reutilizar código. También establece una relación entre tipos.

Si una clase `Car` hereda de `Vehicle`, debería ser posible utilizar un objeto `Car` allí donde se espera un objeto `Vehicle` sin que el programa deje de funcionar correctamente.

Esta idea se conoce como **principio de sustitución de Liskov** (*Liskov Substitution Principle*, LSP).

El principio establece que los objetos de una clase derivada deben poder sustituir a los objetos de su clase base sin alterar el comportamiento correcto del programa.

### 11.1. Un ejemplo de una herencia adecuada

Imaginemos una clase `Vehicle` que define una operación para arrancar:

```kotlin
open class Vehicle {
    open fun start() {
        println("El vehículo ha arrancado")
    }
}

class Car : Vehicle() {
    override fun start() {
        println("El coche ha arrancado")
    }
}
```

Podemos crear una función que trabaje con cualquier `Vehicle`:

```kotlin
fun startVehicle(vehicle: Vehicle) {
    vehicle.start()
}
```

Y utilizarla con un objeto `Car`:

```kotlin
fun main() {
    val car = Car()

    startVehicle(car)
}
```

Esto tiene sentido porque un coche es un tipo de vehículo y puede utilizarse donde se espera un vehículo.

### 11.2. Un ejemplo de herencia problemática

Imaginemos que diseñamos una clase base `Bird` con una función `fly()`:

```kotlin
open class Bird {
    open fun fly() {
        println("El pájaro está volando")
    }
}
```

Posteriormente creamos una clase `Penguin` que hereda de `Bird`:

```kotlin
class Penguin : Bird() {
    override fun fly() {
        throw UnsupportedOperationException(
            "Los pingüinos no pueden volar"
        )
    }
}
```

Aunque un pingüino es un ave desde el punto de vista biológico, no puede cumplir correctamente el comportamiento que hemos establecido para nuestra clase `Bird`.

Si una función espera un objeto `Bird` y recibe un `Penguin`, puede encontrarse con una excepción inesperada.

```kotlin
fun makeBirdFly(bird: Bird) {
    bird.fly()
}
```

La función parece aceptar cualquier ave, pero no funciona correctamente con un pingüino.

El problema está en el diseño de la jerarquía: hemos definido en la clase base un comportamiento que no es válido para todos sus posibles tipos derivados.

Una solución sería replantear el modelo y no incluir `fly()` como comportamiento obligatorio de todas las aves.

### 11.3. ¿Por qué es importante este principio?

El principio de sustitución de Liskov nos ayuda a diseñar jerarquías de herencia coherentes.

Antes de crear una relación de herencia debemos preguntarnos:

- ¿La clase derivada representa realmente un tipo de la clase base?
- ¿Puede utilizarse la clase derivada allí donde se espera la clase base?
- ¿Mantiene la clase derivada el comportamiento esperado por los usuarios de la clase base?
- ¿Estamos obligando a la clase derivada a implementar operaciones que no tienen sentido para ella?

Si la respuesta a estas preguntas es negativa, quizá la herencia no sea la relación adecuada.

En ese caso, puede ser preferible utilizar composición, delegación o una interfaz que represente una capacidad más específica.

---

## 12. Herencia y diseño orientado a objetos

La herencia es una herramienta muy útil, pero debe utilizarse con criterio.

No debemos crear jerarquías de clases únicamente para compartir código. La herencia representa una relación de especialización y establece expectativas sobre el comportamiento de los objetos.

Conviene recordar los siguientes principios:

- Utilizar `open` únicamente cuando una clase deba permitir la herencia.
- Utilizar `override` para sobrescribir explícitamente miembros heredados.
- Mantener las propiedades y funciones heredadas coherentes con el significado de la clase base.
- Evitar jerarquías excesivamente profundas.
- Favorecer la composición cuando queremos combinar funcionalidades de diferentes objetos.
- Comprobar que las clases derivadas pueden sustituir correctamente a sus clases base.

La herencia debe ayudarnos a expresar relaciones reales entre tipos, no convertirse en un mecanismo automático de reutilización de código.

---

## 13. Resumen

En este tema hemos estudiado la herencia y la sobrescritura en Kotlin.

Los conceptos fundamentales son:

- **Herencia:** permite definir una clase a partir de otra, reutilizando y especializando sus características.
- **Clase base:** clase de la que se hereda.
- **Clase derivada:** clase que hereda de otra.
- **`open`:** permite que una clase pueda ser heredada o que un miembro pueda sobrescribirse.
- **`override`:** indica que estamos proporcionando una nueva implementación de un miembro heredado.
- **`final`:** impide la herencia o la sobrescritura correspondiente.
- **`super`:** permite acceder a la implementación de la clase base.
- **Herencia multinivel:** permite establecer jerarquías de varios niveles.
- **Principio de sustitución de Liskov:** establece que una clase derivada debe poder sustituir a su clase base sin alterar el comportamiento correcto del programa.

Una diferencia importante entre Java y Kotlin es que en Java las clases y los métodos son heredables por defecto, mientras que en Kotlin debemos utilizar `open` expresamente.

La herencia debe utilizarse para representar relaciones de especialización coherentes. Cuando queremos combinar funcionalidades o distribuir responsabilidades entre objetos, la composición y la delegación suelen ofrecer soluciones más flexibles.