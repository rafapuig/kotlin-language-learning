# Composición, agregación, delegación e inyección de dependencias en Kotlin

## 1. Introducción

En programación orientada a objetos, las clases no suelen funcionar de manera aislada. Los objetos colaboran entre sí para construir sistemas más complejos.

Una clase puede utilizar objetos de otras clases para almacenar información, realizar determinadas operaciones o proporcionar funcionalidades adicionales.

Existen diferentes formas de establecer estas relaciones entre objetos. En este tema estudiaremos:

- **Asociación:** relación entre objetos que colaboran entre sí.
- **Composición:** relación en la que un objeto está formado por otros objetos que constituyen sus partes.
- **Agregación:** relación en la que un objeto agrupa o utiliza otros objetos que pueden existir independientemente.
- **Delegación:** mecanismo mediante el cual un objeto encarga a otro la ejecución de determinadas operaciones.
- **Inyección de dependencias:** técnica que permite proporcionar a un objeto las dependencias que necesita desde el exterior.

También veremos un principio de diseño muy relacionado con estos conceptos: favorecer la composición frente a la herencia cuando queremos reutilizar o combinar comportamientos.

---

## 2. Asociación entre objetos

Una asociación representa una relación entre objetos que colaboran entre sí.

Por ejemplo, un profesor puede estar relacionado con varios estudiantes porque imparte clase a esos estudiantes.

En Kotlin, una asociación puede representarse mediante una propiedad que almacena una referencia a otro objeto:

```kotlin
class Student(
    val name: String
)

class Teacher(
    val name: String,
    val student: Student
)
```

Podemos utilizar estas clases de la siguiente manera:

```kotlin
fun main() {
    val student = Student("Ana")
    val teacher = Teacher("Carlos", student)

    println("${teacher.name} imparte clase a ${teacher.student.name}")
}
```

La clase `Teacher` mantiene una referencia a un objeto `Student`. Ambos objetos están relacionados, pero no necesariamente existe una dependencia sobre su ciclo de vida.

La asociación es un concepto general. La composición y la agregación son formas particulares de representar relaciones entre objetos.

---

## 3. Composición

La composición representa una relación entre un objeto y los objetos que constituyen sus partes.

Se trata de una relación de tipo **todo-parte** (*whole-part*).

Por ejemplo:

- Un coche está formado por diferentes componentes.
- Un pedido contiene líneas de pedido.
- Un documento puede estar formado por diferentes secciones.

En una composición, el objeto que representa el conjunto tiene una responsabilidad especialmente fuerte sobre los objetos que representan sus partes.

### 3.1. Ejemplo de composición

Imaginemos una clase `Car` que contiene un objeto `Engine`.

```kotlin
class Engine(
    val power: Int
)

class Car {
    private val engine = Engine(150)

    fun start() {
        println("Arrancando el motor de ${engine.power} CV")
    }
}
```

El objeto `Car` crea y mantiene internamente su propio objeto `Engine`.

Desde fuera no podemos acceder directamente al motor porque su propiedad es privada.

Podemos utilizar la clase de esta manera:

```kotlin
fun main() {
    val car = Car()

    car.start()
}
```

En este ejemplo, `Car` representa el conjunto y `Engine` una de sus partes.

La relación de composición expresa que el motor forma parte de la estructura interna del coche dentro del modelo que hemos diseñado.

### 3.2. Características de la composición

Las características habituales de una composición son:

- Existe una relación de tipo todo-parte.
- El objeto compuesto controla la creación o gestión de sus partes.
- Las partes pertenecen conceptualmente al conjunto.
- El ciclo de vida de las partes está vinculado al del conjunto en el modelo.

Es importante entender que Kotlin no impone automáticamente estas restricciones. La composición es una decisión de diseño que representamos mediante la estructura y el comportamiento de nuestras clases.

### 3.3. Composición con varias partes

Un objeto puede estar compuesto por varios objetos de otras clases.

Por ejemplo, podemos representar un ordenador formado por diferentes componentes:

```kotlin
class Processor(
    val model: String
)

class Memory(
    val capacity: Int
)

class Computer {
    private val processor = Processor("Intel Core i7")
    private val memory = Memory(16)

    fun showConfiguration() {
        println("Procesador: ${processor.model}")
        println("Memoria: ${memory.capacity} GB")
    }
}
```

La clase `Computer` agrupa los componentes que forman parte de su estructura.

---

## 4. Agregación

La agregación también representa una relación de tipo todo-parte, pero es una relación más débil que la composición.

En este caso, el objeto que representa el conjunto agrupa o utiliza otros objetos que pueden existir independientemente de él.

Por ejemplo:

- Un equipo está formado por jugadores.
- Una biblioteca contiene libros.
- Un departamento agrupa empleados.

Los objetos agregados no tienen por qué desaparecer cuando desaparece el objeto que los agrupa.

### 4.1. Ejemplo de agregación

Imaginemos un equipo formado por varios jugadores.

```kotlin
class Player(
    val name: String
)

class Team(
    val name: String,
    private val players: List<Player>
) {
    fun showPlayers() {
        println("Jugadores del equipo $name:")

        for (player in players) {
            println("- ${player.name}")
        }
    }
}
```

Podemos crear los jugadores independientemente del equipo:

```kotlin
fun main() {
    val player1 = Player("Ana")
    val player2 = Player("Luis")
    val player3 = Player("Marta")

    val team = Team(
        "Los Leones",
        listOf(player1, player2, player3)
    )

    team.showPlayers()
}
```

Los objetos `Player` existen independientemente del objeto `Team`.

El equipo mantiene referencias a los jugadores, pero no es responsable necesariamente de su creación ni de su ciclo de vida.

### 4.2. Características de la agregación

Las características habituales de una agregación son:

- Existe una relación de tipo todo-parte.
- Los objetos agregados pueden existir independientemente del conjunto.
- Los objetos pueden crearse fuera del objeto que los agrupa.
- El conjunto mantiene referencias a los objetos agregados.

Al igual que sucede con la composición, Kotlin no dispone de una palabra reservada para declarar una agregación. Se trata de una relación conceptual que representamos mediante el diseño de las clases.

---

## 5. Diferencias entre composición y agregación

La diferencia fundamental está en la relación de propiedad y dependencia entre el conjunto y sus partes.

| Característica | Composición | Agregación |
|---|---|---|
| Relación | Todo-parte fuerte | Todo-parte débil |
| Propiedad conceptual | El conjunto posee sus partes | El conjunto agrupa objetos independientes |
| Creación | Habitualmente, el conjunto crea sus partes | Los objetos pueden crearse externamente |
| Ciclo de vida | Vinculado al conjunto | Independiente del conjunto |
| Ejemplo | Pedido y líneas de pedido | Equipo y jugadores |

No debemos interpretar estas diferencias como restricciones impuestas por el lenguaje. Kotlin permite implementar ambas relaciones utilizando referencias a objetos.

La distinción depende del significado que queremos expresar en nuestro modelo.

### 5.1. Comparación mediante código

En composición, el objeto compuesto puede crear internamente sus partes:

```kotlin
class OrderLine(
    val productName: String,
    val quantity: Int
)

class Order {
    private val lines = mutableListOf<OrderLine>()

    fun addLine(productName: String, quantity: Int) {
        lines.add(OrderLine(productName, quantity))
    }
}
```

En agregación, los objetos se crean independientemente y se proporcionan al objeto que los agrupa:

```kotlin
class Employee(
    val name: String
)

class Department(
    val name: String,
    private val employees: List<Employee>
)
```

En el primer caso, `Order` crea las líneas que forman parte del pedido. En el segundo, `Department` recibe empleados que existen independientemente del departamento.

---

## 6. Composición y agregación con colecciones

Es habitual que un objeto mantenga referencias a varios objetos de otra clase mediante una colección.

En Kotlin podemos utilizar colecciones como `List`, `MutableList`, `Set` o `Map` para representar estas relaciones.

Por ejemplo, podemos representar un pedido compuesto por varias líneas:

```kotlin
class OrderLine(
    val productName: String,
    val quantity: Int,
    val unitPrice: Double
) {
    val total: Double
        get() = quantity * unitPrice
}

class Order {
    private val lines = mutableListOf<OrderLine>()

    fun addLine(
        productName: String,
        quantity: Int,
        unitPrice: Double
    ) {
        lines.add(
            OrderLine(productName, quantity, unitPrice)
        )
    }

    fun calculateTotal(): Double {
        var total = 0.0

        for (line in lines) {
            total += line.total
        }

        return total
    }
}
```

En este ejemplo, `Order` crea las líneas que forman parte del pedido y controla su incorporación a la colección.

Podemos representar también una agregación mediante una colección:

```kotlin
class Player(
    val name: String
)

class Team(
    val name: String,
    private val players: List<Player>
) {
    fun showPlayers() {
        for (player in players) {
            println(player.name)
        }
    }
}
```

Los jugadores se crean fuera del equipo y posteriormente se agrupan en él.

**Importante:** declarar una propiedad como `List<Player>` no garantiza que la colección subyacente sea inmutable. `List` proporciona una interfaz de solo lectura, pero otra referencia podría permitir modificar la colección original.

---

## 7. Representación UML

En los diagramas de clases UML podemos representar estas relaciones mediante diferentes tipos de líneas.

### 7.1. Asociación

Se representa mediante una línea continua entre las clases relacionadas.

### 7.2. Composición

Se representa mediante una línea continua con un rombo negro en el extremo correspondiente al objeto compuesto.

El rombo se coloca junto a la clase que representa el conjunto.

### 7.3. Agregación

Se representa mediante una línea continua con un rombo blanco en el extremo correspondiente al objeto que agrupa los elementos.

El rombo también se coloca junto a la clase que representa el conjunto.

La diferencia visual entre composición y agregación es el relleno del rombo:

- Rombo negro: composición.
- Rombo blanco: agregación.

---

## 8. Delegación de responsabilidades entre objetos

Hasta ahora hemos visto cómo un objeto puede contener o mantener referencias a otros objetos.

Pero un objeto no solo puede utilizar otros objetos para almacenar información. También puede **delegarles la ejecución de determinadas operaciones**.

Delegar consiste en que un objeto recibe una petición y encarga a otro objeto la realización del trabajo correspondiente.

De esta manera, cada objeto puede especializarse en una responsabilidad concreta.

### 8.1. Ejemplo de delegación

Imaginemos una impresora que necesita imprimir documentos.

Podríamos implementar toda la lógica de impresión dentro de la propia clase `Printer`. Sin embargo, podemos separar esa responsabilidad en otra clase, `PrintEngine`.

```kotlin
class PrintEngine {
    fun printDocument(content: String) {
        println("Imprimiendo documento: $content")
    }
}

class Printer {
    private val engine = PrintEngine()

    fun print(content: String) {
        engine.printDocument(content)
    }
}
```

Cuando se invoca el método `print()` de `Printer`, este objeto delega el trabajo en el objeto `PrintEngine`.

```kotlin
fun main() {
    val printer = Printer()

    printer.print("Informe del trimestre")
}
```

La clase `Printer` ofrece una operación de impresión, pero no implementa directamente el mecanismo que realiza esa operación.

La responsabilidad se distribuye entre dos objetos:

- `Printer` proporciona la interfaz de uso de la impresora.
- `PrintEngine` se encarga de ejecutar la impresión.

### 8.2. Delegación y composición

La composición y la delegación son conceptos relacionados, pero no significan lo mismo.

**Composición:**

Establece una relación estructural entre objetos. Un objeto contiene otros objetos que forman parte de su estructura.

**Delegación:**

Establece una relación de comportamiento entre objetos. Un objeto encarga a otro la ejecución de determinadas operaciones.

Podemos tener composición sin delegación. Por ejemplo, un objeto puede contener otros objetos únicamente para almacenar información.

También podemos delegar en objetos que no pertenecen en exclusiva al objeto delegante. Por ejemplo, podemos recibir un objeto colaborador mediante el constructor:

```kotlin
class PrintEngine {
    fun printDocument(content: String) {
        println("Imprimiendo documento: $content")
    }
}

class Printer(
    private val engine: PrintEngine
) {
    fun print(content: String) {
        engine.printDocument(content)
    }
}
```

En este segundo ejemplo, el objeto `PrintEngine` se crea fuera de `Printer` y se proporciona mediante su constructor.

La clase `Printer` delega la operación de impresión en el objeto recibido.

---

## 9. Inyección de dependencias

En los ejemplos anteriores hemos visto que una clase puede utilizar objetos de otras clases para realizar determinadas operaciones.

Cuando una clase necesita otro objeto para funcionar, decimos que tiene una **dependencia** respecto a ese objeto.

Por ejemplo, una clase `Printer` necesita un objeto que se encargue de ejecutar las operaciones de impresión.

La **inyección de dependencias** (*Dependency Injection*, DI) es una técnica que consiste en proporcionar a un objeto las dependencias que necesita desde el exterior, en lugar de hacer que sea el propio objeto quien las cree.

### 9.1. Crear internamente una dependencia

Consideremos el siguiente ejemplo:

```kotlin
class PrintEngine {
    fun printDocument(content: String) {
        println("Imprimiendo documento: $content")
    }
}

class Printer {
    private val engine = PrintEngine()

    fun print(content: String) {
        engine.printDocument(content)
    }
}
```

La clase `Printer` crea directamente su propia dependencia:

```kotlin
private val engine = PrintEngine()
```

Esto significa que `Printer` decide qué implementación concreta utilizar.

Si posteriormente queremos cambiar el mecanismo de impresión, tendremos que modificar la clase `Printer`.

Además, resulta más complicado sustituir el objeto `PrintEngine` por otro durante las pruebas.

### 9.2. Recibir una dependencia desde el exterior

Podemos modificar el ejemplo para que `Printer` reciba el objeto que necesita mediante su constructor:

```kotlin
class PrintEngine {
    fun printDocument(content: String) {
        println("Imprimiendo documento: $content")
    }
}

class Printer(
    private val engine: PrintEngine
) {
    fun print(content: String) {
        engine.printDocument(content)
    }
}
```

Ahora `Printer` no crea directamente el objeto `PrintEngine`. Lo recibe desde el exterior.

Podemos construir los objetos de la siguiente manera:

```kotlin
fun main() {
    val engine = PrintEngine()
    val printer = Printer(engine)

    printer.print("Informe del trimestre")
}
```

La creación de la dependencia se realiza fuera de `Printer`, y posteriormente se proporciona al objeto mediante el constructor.

Esto es una **inyección de dependencias por constructor**.

### 9.3. Depender de abstracciones

Podemos mejorar todavía más el diseño anterior.

En lugar de depender directamente de la clase concreta `PrintEngine`, podemos definir una interfaz que represente las operaciones que necesita `Printer`.

```kotlin
interface PrintEngine {
    fun printDocument(content: String)
}

class BasicPrintEngine : PrintEngine {
    override fun printDocument(content: String) {
        println("Imprimiendo documento: $content")
    }
}

class Printer(
    private val engine: PrintEngine
) {
    fun print(content: String) {
        engine.printDocument(content)
    }
}
```

Ahora `Printer` depende de la abstracción `PrintEngine`, no de una implementación concreta.

Podemos proporcionar diferentes implementaciones:

```kotlin
class NetworkPrintEngine : PrintEngine {
    override fun printDocument(content: String) {
        println("Enviando documento a la impresora de red: $content")
    }
}
```

Y construir los objetos utilizando cualquiera de ellas:

```kotlin
fun main() {
    val basicEngine = BasicPrintEngine()
    val networkEngine = NetworkPrintEngine()

    val basicPrinter = Printer(basicEngine)
    val networkPrinter = Printer(networkEngine)

    basicPrinter.print("Documento local")
    networkPrinter.print("Documento de red")
}
```

La clase `Printer` no necesita conocer los detalles de cada implementación. Simplemente utiliza las operaciones definidas por la interfaz.

### 9.4. Ventajas de la inyección de dependencias

La inyección de dependencias aporta varias ventajas:

**Menor acoplamiento**

La clase que necesita una dependencia no tiene que decidir cómo crearla ni qué implementación concreta utilizar.

**Mayor flexibilidad**

Podemos proporcionar diferentes implementaciones sin modificar la clase que las utiliza.

**Mayor reutilización**

Una misma clase puede utilizarse en diferentes contextos proporcionando dependencias distintas.

**Facilidad para realizar pruebas**

Podemos proporcionar objetos alternativos que simulen el comportamiento de una dependencia real.

**Separación de responsabilidades**

La creación y configuración de los objetos se puede realizar fuera de las clases que utilizan esos objetos.

### 9.5. Formas de inyectar dependencias

Existen diferentes formas de proporcionar dependencias a un objeto.

#### Inyección por constructor

Las dependencias se reciben mediante el constructor.

```kotlin
class Printer(
    private val engine: PrintEngine
)
```

Es la forma que utilizaremos habitualmente porque permite establecer las dependencias necesarias desde el momento en que se crea el objeto.

#### Inyección por propiedad

Las dependencias se proporcionan mediante una propiedad después de crear el objeto.

```kotlin
class Printer {
    lateinit var engine: PrintEngine
}
```

Su utilización podría ser:

```kotlin
fun main() {
    val printer = Printer()

    printer.engine = BasicPrintEngine()
}
```

Esta alternativa requiere asegurarse de que la propiedad se inicializa antes de utilizarla.

#### Inyección mediante métodos

Las dependencias se proporcionan como argumentos de un método cuando se necesitan.

```kotlin
class Printer {
    fun print(
        content: String,
        engine: PrintEngine
    ) {
        engine.printDocument(content)
    }
}
```

En este caso, `PrintEngine` no se almacena como una dependencia permanente del objeto. Se proporciona únicamente para realizar una operación concreta.

### 9.6. Inyección de dependencias y frameworks

La inyección de dependencias no requiere necesariamente utilizar bibliotecas externas. Podemos implementarla directamente mediante los mecanismos del lenguaje, como hemos hecho en los ejemplos anteriores.

Sin embargo, en aplicaciones de mayor tamaño puede resultar complicado crear y configurar manualmente todos los objetos y sus dependencias.

Por ese motivo existen frameworks y bibliotecas que automatizan parte de este trabajo.

En el desarrollo Android, por ejemplo, existen herramientas como Hilt y Koin.

Más adelante podremos estudiar cómo estas herramientas facilitan la gestión de dependencias en aplicaciones reales.

### 9.7. Inyección de dependencias e inversión de dependencias

Es importante no confundir dos conceptos relacionados:

- **Inyección de dependencias (DI):** técnica que permite proporcionar a un objeto las dependencias que necesita desde el exterior.
- **Principio de inversión de dependencias (DIP):** principio de diseño que recomienda que los módulos de alto nivel y los de bajo nivel dependan de abstracciones, en lugar de depender directamente unos de otros.

En nuestro ejemplo, recibir un objeto `PrintEngine` mediante el constructor es inyección de dependencias.

Hacer que `Printer` dependa de la interfaz `PrintEngine` en lugar de una implementación concreta está relacionado con el principio de inversión de dependencias.

Son conceptos relacionados, pero no equivalentes.

---

## 10. Principio de diseño: favorecer la composición sobre la herencia

Uno de los principios clásicos del diseño orientado a objetos establece que debemos:

**Favorecer la composición sobre la herencia** (*Favor composition over inheritance*).

Este principio recomienda utilizar la composición cuando queremos construir objetos combinando funcionalidades de otros objetos, en lugar de recurrir automáticamente a la herencia.

No significa que la herencia sea incorrecta o que debamos evitarla siempre. Significa que no debemos utilizarla como mecanismo general para reutilizar código cuando una relación de composición resulta más adecuada.

### 10.1. Herencia y composición representan relaciones diferentes

La herencia representa una relación de especialización:

**Es un** (*is-a*).

Por ejemplo:

- Un perro es un animal.
- Un coche deportivo es un coche.
- Un administrador es un usuario.

La composición representa una relación entre un objeto y sus componentes:

**Tiene un** (*has-a*).

Por ejemplo:

- Un coche tiene un motor.
- Un ordenador tiene un procesador.
- Un pedido tiene líneas de pedido.

Estas relaciones no son intercambiables.

No tendría sentido modelar un coche como una subclase de `Engine`, porque un coche no es un motor. Lo adecuado es que un coche contenga un objeto que represente su motor.

### 10.2. Un ejemplo: sistema de notificaciones

Imaginemos que queremos desarrollar un sistema que permita enviar notificaciones por diferentes medios:

- Correo electrónico.
- SMS.
- Notificaciones push.

Una primera aproximación podría consistir en crear una clase base `NotificationService` y diferentes subclases:

```kotlin
open class NotificationService {
    open fun send(message: String) {
        println("Enviando notificación")
    }
}

class EmailNotification : NotificationService() {
    override fun send(message: String) {
        println("Enviando correo: $message")
    }
}

class SmsNotification : NotificationService() {
    override fun send(message: String) {
        println("Enviando SMS: $message")
    }
}
```

Esta solución utiliza herencia para representar diferentes implementaciones del envío de notificaciones.

Sin embargo, imaginemos que queremos que un servicio pueda cambiar su mecanismo de envío sin necesidad de crear una nueva subclase.

Podemos utilizar composición, delegación e inyección de dependencias:

```kotlin
interface MessageSender {
    fun send(message: String)
}

class EmailSender : MessageSender {
    override fun send(message: String) {
        println("Enviando correo: $message")
    }
}

class SmsSender : MessageSender {
    override fun send(message: String) {
        println("Enviando SMS: $message")
    }
}

class NotificationService(
    private val sender: MessageSender
) {
    fun notify(message: String) {
        sender.send(message)
    }
}
```

Podemos construir el servicio utilizando diferentes objetos colaboradores:

```kotlin
fun main() {
    val emailService = NotificationService(EmailSender())
    val smsService = NotificationService(SmsSender())

    emailService.notify("La reunión comienza a las diez")
    smsService.notify("El pedido está preparado")
}
```

La clase `NotificationService` no necesita conocer los detalles de cada mecanismo de envío. Delega esa responsabilidad en el objeto que recibe mediante el constructor.

En este ejemplo aparecen tres conceptos:

- **Composición:** `NotificationService` mantiene una referencia a un objeto `MessageSender`.
- **Delegación:** `NotificationService` encarga el envío del mensaje al objeto `sender`.
- **Inyección de dependencias:** el objeto `MessageSender` se proporciona desde el exterior mediante el constructor.

Además, `NotificationService` depende de una abstracción (`MessageSender`) y no de una implementación concreta.

### 10.3. Ventajas de favorecer la composición

La composición puede ofrecer varias ventajas frente a una jerarquía de herencia:

**Menor acoplamiento**

Las clases no necesitan depender de una jerarquía rígida para reutilizar funcionalidades.

**Mayor flexibilidad**

Podemos sustituir los objetos colaboradores por otros que proporcionen comportamientos diferentes.

**Mayor reutilización**

Un mismo objeto puede utilizarse como componente de diferentes clases.

**Menos jerarquías complejas**

Evitamos crear numerosas subclases únicamente para combinar diferentes características o comportamientos.

**Responsabilidades más claras**

Cada clase puede centrarse en una responsabilidad y delegar otras tareas en objetos especializados.

### 10.4. ¿Cuándo utilizar herencia y cuándo composición?

No debemos interpretar el principio como una prohibición de utilizar herencia.

Podemos utilizar los siguientes criterios:

| Situación | Mecanismo adecuado |
|---|---|
| Existe una verdadera relación de especialización | Herencia |
| Queremos representar que un objeto contiene otros objetos | Composición |
| Queremos agrupar objetos independientes | Agregación |
| Queremos encargar una operación a otro objeto | Delegación |
| Queremos proporcionar colaboradores desde el exterior | Inyección de dependencias |
| Queremos reutilizar un comportamiento combinando componentes | Composición y delegación |

La herencia es apropiada cuando existe una relación real de tipo *es-un* y la clase derivada puede comportarse correctamente como una instancia de la clase base.

La composición suele ser más adecuada cuando queremos construir un objeto combinando funcionalidades proporcionadas por otros objetos.

---

## 11. Resumen

En este tema hemos estudiado diferentes formas de establecer relaciones y colaboración entre objetos:

- **Asociación:** relación general de colaboración entre objetos.
- **Composición:** relación fuerte de tipo todo-parte. El objeto compuesto controla conceptualmente sus partes y su ciclo de vida.
- **Agregación:** relación débil de tipo todo-parte. Los objetos agrupados pueden existir independientemente del conjunto.
- **Delegación:** un objeto encarga a otro la ejecución de determinadas operaciones.
- **Inyección de dependencias:** técnica que permite proporcionar desde el exterior los objetos que una clase necesita para funcionar.

También hemos estudiado el principio de diseño **favorecer la composición sobre la herencia**, que recomienda combinar objetos colaboradores cuando queremos reutilizar o distribuir funcionalidades, en lugar de recurrir innecesariamente a jerarquías de herencia.

La idea fundamental es que los objetos pueden colaborar de diferentes maneras para construir sistemas más flexibles, reutilizables y fáciles de mantener.