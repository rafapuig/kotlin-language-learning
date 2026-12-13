# Patrones de diseño en Kotlin

## 1. Introducción a los patrones de diseño

Durante el desarrollo de aplicaciones orientadas a objetos aparecen problemas que se repiten con frecuencia.

Por ejemplo:

- Necesitamos crear objetos sin depender de sus clases concretas.
- Queremos añadir funcionalidades a un objeto sin modificar su implementación.
- Tenemos diferentes algoritmos que realizan una misma tarea y queremos poder intercambiarlos.
- Necesitamos comunicar objetos sin que dependan directamente unos de otros.
- Queremos recorrer una colección sin conocer cómo está implementada internamente.

Estos problemas no son exclusivos de un proyecto o de un lenguaje de programación. Aparecen en aplicaciones muy diferentes y existen soluciones de diseño que se han utilizado y refinado durante años.

Un **patrón de diseño** es una solución general y reutilizable para un problema habitual de diseño de software.

Un patrón no es un algoritmo concreto ni una clase que podamos copiar directamente. Describe una estructura de objetos, sus responsabilidades y la forma en que colaboran para resolver un problema.

### 1.1. El catálogo GoF

Uno de los catálogos más conocidos es el publicado en 1994 por Erich Gamma, Richard Helm, Ralph Johnson y John Vlissides, conocidos como la *Gang of Four* (GoF).

Su libro *Design Patterns: Elements of Reusable Object-Oriented Software* recoge 23 patrones clásicos.

Estos patrones se clasifican en tres grupos:

- **Creacionales:** relacionados con la creación de objetos.
- **Estructurales:** relacionados con la composición y organización de objetos.
- **De comportamiento:** relacionados con la comunicación y distribución de responsabilidades.

En este documento estudiaremos los 23 patrones, prestando especial atención a los que todavía no hemos desarrollado en los apartados anteriores.

### 1.2. Patrones de diseño y principios de POO

Los patrones de diseño no sustituyen a los fundamentos de la programación orientada a objetos.

Se apoyan en conceptos que ya conocemos:

- Encapsulación.
- Abstracción.
- Herencia.
- Polimorfismo.
- Interfaces.
- Composición.
- Delegación.
- Inyección de dependencias.

También están relacionados con algunos principios generales de diseño.

**Encapsular lo que varía**

Cuando una parte del comportamiento puede cambiar, conviene separarla del resto del código.

Por ejemplo, si una aplicación admite diferentes algoritmos de cálculo de precios, podemos encapsular cada algoritmo en una implementación diferente de una interfaz.

**Programar contra abstracciones**

Es preferible depender de interfaces o abstracciones en lugar de depender directamente de implementaciones concretas.

Por ejemplo:

```kotlin
interface PaymentMethod {
    fun pay(amount: Double)
}

class CreditCardPayment : PaymentMethod {
    override fun pay(amount: Double) {
        println("Pago con tarjeta: $amount euros")
    }
}

class CashPayment : PaymentMethod {
    override fun pay(amount: Double) {
        println("Pago en efectivo: $amount euros")
    }
}

class Checkout(
    private val paymentMethod: PaymentMethod
) {
    fun completePurchase(amount: Double) {
        paymentMethod.pay(amount)
    }
}
```

`Checkout` no depende de una clase concreta de pago. Depende de la interfaz `PaymentMethod`.

**Favorecer la composición frente a la herencia**

En muchos casos es preferible combinar objetos que construir jerarquías de herencia demasiado complejas.

La composición permite sustituir comportamientos y combinar responsabilidades de una forma más flexible.

Estos principios aparecen repetidamente en los patrones que vamos a estudiar.

---

# 2. Patrones creacionales

Los patrones creacionales se ocupan de cómo se crean los objetos.

Su objetivo es reducir el acoplamiento entre el código que necesita un objeto y las clases concretas utilizadas para crearlo.

Los cinco patrones creacionales del catálogo GoF son:

1. Singleton.
2. Factory Method.
3. Abstract Factory.
4. Builder.
5. Prototype.

## 2.1. Singleton

<badge color="success">Estudiado anteriormente</badge>

El patrón Singleton garantiza que una clase tenga una única instancia accesible desde diferentes partes de la aplicación.

En Java suele implementarse mediante un constructor privado y una propiedad estática que conserva la instancia.

En Kotlin podemos utilizar directamente una declaración `object`:

```kotlin
object ApplicationConfig {
    val applicationName = "Mi aplicación"

    var debugMode = false

    fun showConfiguration() {
        println("Aplicación: $applicationName")
        println("Modo depuración: $debugMode")
    }
}
```

Podemos acceder directamente al objeto:

```kotlin
fun main() {
    ApplicationConfig.debugMode = true

    ApplicationConfig.showConfiguration()
}
```

Salida:

```text
Aplicación: Mi aplicación
Modo depuración: true
```

No necesitamos crear una instancia mediante un constructor.

La declaración `object` crea una única instancia del objeto.

**Cuándo utilizarlo:**

- Para representar un servicio compartido.
- Para almacenar una configuración global.
- Para implementar un objeto que debe tener una única instancia dentro de su ámbito.

No debemos utilizar Singleton indiscriminadamente. El estado global compartido puede dificultar las pruebas y generar dependencias ocultas.

## 2.2. Factory Method (Método fábrica)

<badge color="success">Estudiado anteriormente</badge>

El patrón Factory Method define un método para crear objetos, dejando que las subclases decidan qué tipo concreto de objeto se instancia.

Su objetivo es separar el código que utiliza un producto del código que decide qué implementación concreta crear.

Por ejemplo, podemos definir una jerarquía de documentos:

```kotlin
interface Document {
    fun open()
}

class PdfDocument : Document {
    override fun open() {
        println("Abriendo documento PDF")
    }
}

class WordDocument : Document {
    override fun open() {
        println("Abriendo documento Word")
    }
}
```

Definimos una clase creadora:

```kotlin
abstract class DocumentCreator {
    abstract fun createDocument(): Document

    fun openDocument() {
        val document = createDocument()
        document.open()
    }
}
```

Las subclases deciden qué documento crear:

```kotlin
class PdfDocumentCreator : DocumentCreator() {
    override fun createDocument(): Document {
        return PdfDocument()
    }
}

class WordDocumentCreator : DocumentCreator() {
    override fun createDocument(): Document {
        return WordDocument()
    }
}
```

Podemos utilizar los creadores:

```kotlin
fun main() {
    val pdfCreator = PdfDocumentCreator()
    val wordCreator = WordDocumentCreator()

    pdfCreator.openDocument()
    wordCreator.openDocument()
}
```

Salida:

```text
Abriendo documento PDF
Abriendo documento Word
```

`DocumentCreator` define el proceso general, pero delega la creación del documento concreto en sus subclases.

**Cuándo utilizarlo:**

- Cuando una clase necesita crear objetos, pero no debería depender de sus implementaciones concretas.
- Cuando existen diferentes variantes de un producto.
- Cuando queremos permitir que las subclases decidan qué objeto crear.

**Importante:** no debemos confundir Factory Method con Simple Factory. Una fábrica simple centraliza la selección del objeto en una función o clase, pero no es uno de los 23 patrones GoF originales.

## 2.3. Abstract Factory (Fábrica abstracta)

<badge color="success">Estudiado anteriormente</badge>

El patrón Abstract Factory proporciona una interfaz para crear familias de objetos relacionados sin especificar sus clases concretas.

Por ejemplo, imaginemos una aplicación que necesita componentes gráficos para diferentes sistemas operativos.

Definimos dos tipos de productos:

```kotlin
interface Button {
    fun render()
}

interface Checkbox {
    fun render()
}
```

Creamos las implementaciones para Windows:

```kotlin
class WindowsButton : Button {
    override fun render() {
        println("Botón de Windows")
    }
}

class WindowsCheckbox : Checkbox {
    override fun render() {
        println("Casilla de Windows")
    }
}
```

Y las implementaciones para macOS:

```kotlin
class MacButton : Button {
    override fun render() {
        println("Botón de macOS")
    }
}

class MacCheckbox : Checkbox {
    override fun render() {
        println("Casilla de macOS")
    }
}
```

Definimos la fábrica abstracta:

```kotlin
interface GuiFactory {
    fun createButton(): Button

    fun createCheckbox(): Checkbox
}
```

Creamos una fábrica para cada familia:

```kotlin
class WindowsFactory : GuiFactory {
    override fun createButton(): Button {
        return WindowsButton()
    }

    override fun createCheckbox(): Checkbox {
        return WindowsCheckbox()
    }
}
```

```kotlin
class MacFactory : GuiFactory {
    override fun createButton(): Button {
        return MacButton()
    }

    override fun createCheckbox(): Checkbox {
        return MacCheckbox()
    }
}
```

El código cliente trabaja con la abstracción:

```kotlin
class Application(
    private val factory: GuiFactory
) {
    fun render() {
        val button = factory.createButton()
        val checkbox = factory.createCheckbox()

        button.render()
        checkbox.render()
    }
}
```

Podemos seleccionar una familia completa:

```kotlin
fun main() {
    val application = Application(WindowsFactory())

    application.render()
}
```

Salida:

```text
Botón de Windows
Casilla de Windows
```

Si cambiamos la fábrica por `MacFactory`, toda la familia de componentes cambiará.

**Cuándo utilizarlo:**

- Cuando necesitamos crear familias de objetos relacionados.
- Cuando queremos garantizar que los objetos creados sean compatibles entre sí.
- Cuando existen diferentes variantes de una misma familia de productos.

## 2.4. Builder (Constructor)

<badge color="success">Estudiado anteriormente</badge>

El patrón Builder permite construir objetos complejos paso a paso.

Es especialmente útil cuando un objeto tiene muchos parámetros opcionales o cuando su construcción requiere varias operaciones.

Por ejemplo:

```kotlin
data class Computer(
    val processor: String,
    val memory: Int,
    val storage: Int,
    val graphicsCard: String
)
```

En Kotlin, los argumentos nombrados y los parámetros predeterminados simplifican muchas construcciones:

```kotlin
val computer = Computer(
    processor = "Intel Core i7",
    memory = 32,
    storage = 1000,
    graphicsCard = "NVIDIA RTX"
)
```

Cuando necesitamos un proceso de construcción más elaborado, podemos implementar un Builder:

```kotlin
class ComputerBuilder {
    private var processor = "Intel Core i5"
    private var memory = 16
    private var storage = 512
    private var graphicsCard = "Integrated"

    fun processor(value: String) = apply {
        processor = value
    }

    fun memory(value: Int) = apply {
        memory = value
    }

    fun storage(value: Int) = apply {
        storage = value
    }

    fun graphicsCard(value: String) = apply {
        graphicsCard = value
    }

    fun build(): Computer {
        return Computer(
            processor,
            memory,
            storage,
            graphicsCard
        )
    }
}
```

Uso:

```kotlin
fun main() {
    val computer = ComputerBuilder()
        .processor("Intel Core i9")
        .memory(64)
        .storage(2000)
        .graphicsCard("NVIDIA RTX")
        .build()

    println(computer)
}
```

Salida:

```text
Computer(processor=Intel Core i9, memory=64, storage=2000, graphicsCard=NVIDIA RTX)
```

En Kotlin debemos valorar si realmente necesitamos un Builder. Muchas veces los argumentos nombrados, los valores predeterminados y las funciones de construcción permiten conseguir el mismo objetivo con menos código.

**Cuándo utilizarlo:**

- Cuando la construcción de un objeto requiere muchos pasos.
- Cuando existen numerosas opciones de configuración.
- Cuando necesitamos validar el objeto antes de construirlo.
- Cuando queremos separar el proceso de construcción de la representación final.

## 2.5. Prototype (Prototipo)

<badge color="info">Nuevo</badge>

El patrón Prototype permite crear nuevos objetos utilizando otros objetos existentes como modelo.

En lugar de construir un objeto desde cero, creamos una copia de un prototipo.

Puede resultar útil cuando:

- Crear un objeto es costoso.
- Necesitamos muchas instancias con una configuración inicial similar.
- Queremos duplicar objetos conservando su configuración.

Kotlin no proporciona una operación universal de clonación para cualquier objeto.

Podemos implementar el patrón mediante una función que cree una copia.

Por ejemplo:

```kotlin
interface Prototype<T> {
    fun copyPrototype(): T
}
```

Creamos una clase que implemente esa interfaz:

```kotlin
data class Enemy(
    val name: String,
    var health: Int,
    var damage: Int
) : Prototype<Enemy> {

    override fun copyPrototype(): Enemy {
        return copy()
    }
}
```

La función `copy()` generada por las data classes permite crear una copia superficial del objeto.

Podemos utilizarla:

```kotlin
fun main() {
    val prototype = Enemy(
        name = "Orc",
        health = 100,
        damage = 20
    )

    val enemy1 = prototype.copyPrototype()
    val enemy2 = prototype.copyPrototype()

    enemy1.health = 50

    println("Prototipo: ${prototype.health}")
    println("Enemigo 1: ${enemy1.health}")
    println("Enemigo 2: ${enemy2.health}")
}
```

Salida:

```text
Prototipo: 100
Enemigo 1: 50
Enemigo 2: 100
```

Cada copia tiene sus propias propiedades primitivas.

Sin embargo, debemos tener cuidado: `copy()` realiza una copia superficial (*shallow copy*).

Si el objeto contiene referencias a otros objetos mutables, esas referencias se comparten entre la copia y el original.

Por ejemplo:

```kotlin
data class Weapon(
    var damage: Int
)

data class Character(
    val name: String,
    val weapon: Weapon
)
```

Si copiamos un `Character` mediante `copy()`, ambos objetos compartirán la misma referencia a `Weapon`.

```kotlin
fun main() {
    val original = Character(
        "Knight",
        Weapon(20)
    )

    val copy = original.copy()

    copy.weapon.damage = 50

    println(original.weapon.damage)
}
```

Salida:

```text
50
```

Para obtener una copia independiente de los objetos internos necesitamos implementar una copia profunda (*deep copy*).

**Cuándo utilizarlo:**

- Cuando necesitamos crear muchos objetos similares.
- Cuando la inicialización de los objetos es costosa.
- Cuando queremos duplicar configuraciones o estructuras existentes.

---

# 3. Patrones estructurales

Los patrones estructurales describen cómo organizar y combinar clases y objetos para construir estructuras mayores.

Los siete patrones estructurales del catálogo GoF son:

1. Adapter.
2. Bridge.
3. Composite.
4. Decorator.
5. Facade.
6. Flyweight.
7. Proxy.

## 3.1. Adapter (Adaptador)

<badge color="success">Estudiado anteriormente</badge>

El patrón Adapter permite utilizar una clase cuya interfaz no coincide con la que necesita nuestro código.

Para ello, creamos un adaptador que implementa la interfaz esperada y traduce las llamadas a la interfaz de la clase existente.

Por ejemplo, imaginemos que nuestra aplicación necesita enviar mensajes mediante esta interfaz:

```kotlin
interface MessageSender {
    fun send(message: String)
}
```

Disponemos de una biblioteca externa que ofrece otra interfaz:

```kotlin
class ExternalSmsService {
    fun sendSms(
        phoneNumber: String,
        text: String
    ) {
        println("SMS enviado a $phoneNumber: $text")
    }
}
```

Las interfaces no coinciden.

Podemos crear un adaptador:

```kotlin
class SmsAdapter(
    private val service: ExternalSmsService,
    private val phoneNumber: String
) : MessageSender {

    override fun send(message: String) {
        service.sendSms(phoneNumber, message)
    }
}
```

Ahora podemos utilizar el servicio externo a través de nuestra interfaz:

```kotlin
fun main() {
    val service = ExternalSmsService()

    val sender = SmsAdapter(
        service,
        "+34600000000"
    )

    sender.send("Tu pedido está preparado")
}
```

Salida:

```text
SMS enviado a +34600000000: Tu pedido está preparado
```

El adaptador evita que el resto de la aplicación dependa directamente de la interfaz específica de la biblioteca externa.

**Cuándo utilizarlo:**

- Cuando queremos integrar una biblioteca externa.
- Cuando dos clases tienen interfaces incompatibles.
- Cuando queremos reutilizar una clase sin modificarla.

## 3.2. Bridge (Puente)

<badge color="info">Nuevo</badge>

El patrón Bridge permite separar una abstracción de su implementación para que ambas puedan evolucionar independientemente.

Es especialmente útil cuando tenemos dos dimensiones de variación.

Imaginemos que desarrollamos una aplicación que permite controlar diferentes dispositivos.

Por un lado, tenemos diferentes dispositivos:

- Televisión.
- Radio.

Por otro lado, tenemos diferentes formas de controlarlos:

- Control remoto básico.
- Control remoto avanzado.

Una solución basada exclusivamente en herencia podría terminar generando numerosas combinaciones:

```text
BasicTelevisionRemote
AdvancedTelevisionRemote
BasicRadioRemote
AdvancedRadioRemote
```

El número de clases aumentaría al combinar las diferentes dimensiones.

Con Bridge separamos ambas partes.

Primero definimos la abstracción de dispositivo:

```kotlin
interface Device {
    fun turnOn()
    fun turnOff()
    fun setVolume(value: Int)
}
```

Implementamos una televisión:

```kotlin
class Television : Device {
    override fun turnOn() {
        println("Televisión encendida")
    }

    override fun turnOff() {
        println("Televisión apagada")
    }

    override fun setVolume(value: Int) {
        println("Volumen de televisión: $value")
    }
}
```

Implementamos una radio:

```kotlin
class Radio : Device {
    override fun turnOn() {
        println("Radio encendida")
    }

    override fun turnOff() {
        println("Radio apagada")
    }

    override fun setVolume(value: Int) {
        println("Volumen de radio: $value")
    }
}
```

Ahora definimos una abstracción para los controles:

```kotlin
open class RemoteControl(
    protected val device: Device
) {
    fun powerOn() {
        device.turnOn()
    }

    fun powerOff() {
        device.turnOff()
    }

    open fun volumeUp() {
        device.setVolume(10)
    }
}
```

Podemos crear un control avanzado:

```kotlin
class AdvancedRemoteControl(
    device: Device
) : RemoteControl(device) {

    fun mute() {
        device.setVolume(0)
    }
}
```

Uso:

```kotlin
fun main() {
    val television = Television()

    val remote = AdvancedRemoteControl(television)

    remote.powerOn()
    remote.mute()
}
```

Salida:

```text
Televisión encendida
Volumen de televisión: 0
```

La estructura queda separada en dos jerarquías:

```text
Controles
├── RemoteControl
└── AdvancedRemoteControl

Dispositivos
├── Television
└── Radio
```

Cada jerarquía puede ampliarse independientemente.

**Cuándo utilizarlo:**

- Cuando existen dos dimensiones independientes de variación.
- Cuando queremos evitar una explosión de subclases.
- Cuando una abstracción debe poder utilizar diferentes implementaciones.

## 3.3. Composite (Compuesto)

<badge color="info">Nuevo</badge>

El patrón Composite permite construir estructuras jerárquicas de objetos y tratar de la misma manera los objetos individuales y los grupos que contienen otros objetos.

Es especialmente útil cuando trabajamos con estructuras en forma de árbol.

Por ejemplo:

- Sistemas de archivos.
- Componentes de una interfaz gráfica.
- Estructuras de documentos.
- Jerarquías de elementos de un videojuego.

Imaginemos un sistema de archivos con archivos y carpetas.

Tanto los archivos como las carpetas deben poder mostrar su información.

Definimos una interfaz común:

```kotlin
interface FileSystemItem {
    fun show(indent: String = "")
}
```

Creamos una clase para representar archivos:

```kotlin
class FileItem(
    private val name: String
) : FileSystemItem {

    override fun show(indent: String) {
        println("$indent$name")
    }
}
```

Ahora creamos una clase para representar carpetas:

```kotlin
class Directory(
    private val name: String
) : FileSystemItem {

    private val children = mutableListOf<FileSystemItem>()

    fun add(item: FileSystemItem) {
        children.add(item)
    }

    fun remove(item: FileSystemItem) {
        children.remove(item)
    }

    override fun show(indent: String) {
        println("$indent[$name]")

        for (child in children) {
            child.show("$indent  ")
        }
    }
}
```

Observamos que `Directory` contiene una colección de objetos `FileSystemItem`.

Esto permite que una carpeta contenga:

- Archivos.
- Otras carpetas.

Podemos construir una estructura:

```kotlin
fun main() {
    val root = Directory("Proyecto")

    val source = Directory("src")
    val resources = Directory("resources")

    source.add(FileItem("Main.kt"))
    source.add(FileItem("User.kt"))

    resources.add(FileItem("config.json"))

    root.add(source)
    root.add(resources)
    root.add(FileItem("README.md"))

    root.show()
}
```

Salida:

```text
[Proyecto]
  [src]
    Main.kt
    User.kt
  [resources]
    config.json
  README.md
```

La característica fundamental de Composite es que tanto `FileItem` como `Directory` implementan la misma interfaz.

Por tanto, el código cliente puede trabajar con ambos sin necesidad de conocer si está tratando con un elemento individual o con un grupo.

**Cuándo utilizarlo:**

- Cuando necesitamos representar estructuras jerárquicas.
- Cuando los elementos individuales y los grupos deben tratarse de forma uniforme.
- Cuando un objeto puede contener otros objetos del mismo tipo abstracto.

## 3.4. Decorator (Decorador)

<badge color="success">Estudiado anteriormente</badge>

El patrón Decorator permite añadir responsabilidades a un objeto envolviéndolo en otro objeto que implementa la misma interfaz.

Por ejemplo, podemos decorar un sistema de notificaciones para añadir registro de operaciones:

```kotlin
interface Notifier {
    fun send(message: String)
}

class EmailNotifier : Notifier {
    override fun send(message: String) {
        println("Enviando correo: $message")
    }
}

class LoggingNotifier(
    private val notifier: Notifier
) : Notifier {

    override fun send(message: String) {
        println("Registrando envío...")
        notifier.send(message)
        println("Envío registrado")
    }
}
```

Podemos combinar decoradores para añadir diferentes responsabilidades.

Kotlin permite simplificar la implementación de los decoradores mediante la delegación de interfaces con `by`.

**Cuándo utilizarlo:**

- Cuando queremos añadir funcionalidades sin modificar la clase original.
- Cuando necesitamos combinar diferentes comportamientos.
- Cuando queremos evitar una jerarquía excesiva de subclases.

## 3.5. Facade (Fachada)

<badge color="info">Nuevo</badge>

El patrón Facade proporciona una interfaz simplificada para acceder a un subsistema compuesto por diferentes clases.

Su objetivo es ocultar la complejidad interna y ofrecer al código cliente una forma sencilla de utilizar el conjunto.

Imaginemos un sistema de reservas que necesita realizar varias operaciones:

1. Comprobar la disponibilidad.
2. Procesar el pago.
3. Confirmar la reserva.

Podemos implementar cada responsabilidad en una clase independiente.

```kotlin
class AvailabilityService {
    fun checkAvailability(): Boolean {
        println("Comprobando disponibilidad")
        return true
    }
}
```

```kotlin
class PaymentService {
    fun processPayment(amount: Double) {
        println("Procesando pago de $amount euros")
    }
}
```

```kotlin
class BookingService {
    fun confirmBooking() {
        println("Reserva confirmada")
    }
}
```

Sin una fachada, el cliente tendría que conocer y coordinar los tres servicios.

Podemos simplificarlo creando una fachada:

```kotlin
class BookingFacade(
    private val availabilityService: AvailabilityService,
    private val paymentService: PaymentService,
    private val bookingService: BookingService
) {
    fun makeBooking(amount: Double) {
        if (!availabilityService.checkAvailability()) {
            println("No hay disponibilidad")
            return
        }

        paymentService.processPayment(amount)

        bookingService.confirmBooking()
    }
}
```

El cliente solamente necesita utilizar `BookingFacade`:

```kotlin
fun main() {
    val facade = BookingFacade(
        AvailabilityService(),
        PaymentService(),
        BookingService()
    )

    facade.makeBooking(120.0)
}
```

Salida:

```text
Comprobando disponibilidad
Procesando pago de 120.0 euros
Reserva confirmada
```

La fachada coordina el trabajo de los diferentes servicios.

No sustituye a las clases del subsistema, sino que ofrece una forma más sencilla de utilizarlas.

**Cuándo utilizarlo:**

- Cuando un subsistema tiene muchas clases y operaciones.
- Cuando queremos reducir las dependencias del código cliente.
- Cuando necesitamos ofrecer una API sencilla sobre una funcionalidad compleja.

## 3.6. Flyweight (Peso ligero)

<badge color="info">Nuevo</badge>

El patrón Flyweight permite reducir el consumo de memoria compartiendo objetos que contienen información común.

Resulta útil cuando una aplicación necesita crear un número muy elevado de objetos similares.

Imaginemos un videojuego en el que aparecen miles de árboles.

Cada árbol podría almacenar:

- Tipo de árbol.
- Textura.
- Modelo gráfico.
- Posición.
- Rotación.

Sin embargo, la textura y el modelo gráfico pueden ser iguales para muchos árboles.

No tiene sentido duplicar esa información en cada objeto.

Flyweight propone separar:

- **Estado intrínseco:** información compartida entre diferentes objetos.
- **Estado extrínseco:** información específica de cada objeto.

Creamos una clase para representar los datos compartidos:

```kotlin
data class TreeType(
    val name: String,
    val texture: String,
    val color: String
)
```

Creamos una fábrica que reutiliza los tipos de árbol:

```kotlin
class TreeFactory {
    private val treeTypes = mutableMapOf<String, TreeType>()

    fun getTreeType(
        name: String,
        texture: String,
        color: String
    ): TreeType {
        val key = "$name|$texture|$color"

        return treeTypes.getOrPut(key) {
            TreeType(name, texture, color)
        }
    }
}
```

Cada árbol almacena su posición y una referencia al tipo compartido:

```kotlin
class Tree(
    val x: Int,
    val y: Int,
    val type: TreeType
) {
    fun draw() {
        println(
            "Dibujando ${type.name} en ($x, $y)"
        )
    }
}
```

Podemos crear muchos árboles compartiendo los mismos datos:

```kotlin
fun main() {
    val factory = TreeFactory()

    val oakType = factory.getTreeType(
        "Roble",
        "oak.png",
        "Verde"
    )

    val tree1 = Tree(10, 20, oakType)
    val tree2 = Tree(50, 80, oakType)
    val tree3 = Tree(100, 120, oakType)

    tree1.draw()
    tree2.draw()
    tree3.draw()

    println(tree1.type === tree2.type)
}
```

Salida:

```text
Dibujando Roble en (10, 20)
Dibujando Roble en (50, 80)
Dibujando Roble en (100, 120)
true
```

Los tres árboles comparten la misma instancia de `TreeType`.

La posición es diferente para cada árbol, pero los datos comunes se almacenan una sola vez.

**Cuándo utilizarlo:**

- Cuando necesitamos crear muchísimos objetos similares.
- Cuando una parte importante de sus datos puede compartirse.
- Cuando el consumo de memoria es un problema.

## 3.7. Proxy (Representante)

<badge color="success">Estudiado anteriormente</badge>

El patrón Proxy proporciona un objeto intermediario que controla el acceso a otro objeto.

Por ejemplo, podemos utilizarlo para cargar una imagen únicamente cuando se necesita:

```kotlin
interface Image {
    fun display()
}

class RealImage(
    private val filename: String
) : Image {

    init {
        println("Cargando imagen: $filename")
    }

    override fun display() {
        println("Mostrando imagen: $filename")
    }
}

class ImageProxy(
    private val filename: String
) : Image {

    private var image: RealImage? = null

    override fun display() {
        if (image == null) {
            image = RealImage(filename)
        }

        image!!.display()
    }
}
```

El proxy implementa la misma interfaz que el objeto real y controla cuándo se crea.

**Cuándo utilizarlo:**

- Para implementar carga diferida.
- Para controlar permisos.
- Para acceder a recursos remotos.
- Para registrar o controlar operaciones.

---

# 4. Patrones de comportamiento

Los patrones de comportamiento se ocupan de cómo colaboran los objetos y cómo se distribuyen las responsabilidades.

Los once patrones de comportamiento del catálogo GoF son:

1. Chain of Responsibility.
2. Command.
3. Interpreter.
4. Iterator.
5. Mediator.
6. Memento.
7. Observer.
8. State.
9. Strategy.
10. Template Method.
11. Visitor.

## 4.1. Chain of Responsibility (Cadena de responsabilidad)

<badge color="info">Nuevo</badge>

El patrón Chain of Responsibility permite enviar una petición a una cadena de objetos.

Cada objeto puede:

- Procesar la petición.
- Rechazarla.
- Delegarla en el siguiente objeto de la cadena.

El emisor de la petición no necesita conocer qué objeto terminará procesándola.

Imaginemos un sistema de validación de solicitudes.

Queremos comprobar:

1. Que el usuario está autenticado.
2. Que tiene permisos.
3. Que los datos son correctos.

Podemos definir una clase abstracta para los validadores:

```kotlin
abstract class RequestHandler {

    private var nextHandler: RequestHandler? = null

    fun setNext(handler: RequestHandler): RequestHandler {
        nextHandler = handler
        return handler
    }

    fun handle(request: String): Boolean {
        if (!process(request)) {
            return false
        }

        return nextHandler?.handle(request) ?: true
    }

    protected abstract fun process(request: String): Boolean
}
```

Creamos el primer validador:

```kotlin
class AuthenticationHandler : RequestHandler() {

    override fun process(request: String): Boolean {
        println("Comprobando autenticación")
        return request.isNotBlank()
    }
}
```

Creamos otro validador:

```kotlin
class PermissionHandler : RequestHandler() {

    override fun process(request: String): Boolean {
        println("Comprobando permisos")
        return request.contains("admin")
    }
}
```

Y un último validador:

```kotlin
class DataValidationHandler : RequestHandler() {

    override fun process(request: String): Boolean {
        println("Validando datos")
        return request.length >= 5
    }
}
```

Podemos construir la cadena:

```kotlin
fun main() {
    val authentication = AuthenticationHandler()
    val permission = PermissionHandler()
    val validation = DataValidationHandler()

    authentication
        .setNext(permission)
        .setNext(validation)

    val accepted = authentication.handle("admin")

    println("Solicitud aceptada: $accepted")
}
```

Salida:

```text
Comprobando autenticación
Comprobando permisos
Validando datos
Solicitud aceptada: false
```

La cadena permite separar cada validación y organizar el procesamiento de las solicitudes.

En este ejemplo, el último validador rechaza la petición porque el texto tiene menos de cinco caracteres.

**Cuándo utilizarlo:**

- Cuando una petición debe pasar por diferentes validaciones.
- Cuando no queremos que el emisor conozca el procesador concreto.
- Cuando queremos añadir, eliminar o reorganizar pasos de procesamiento.

## 4.2. Command (Comando)

<badge color="info">Nuevo</badge>

El patrón Command encapsula una operación dentro de un objeto.

En lugar de ejecutar directamente una acción, creamos un objeto que representa esa acción.

Esto permite almacenar, ejecutar, retrasar o incluso deshacer operaciones.

Imaginemos un editor de texto que permite insertar contenido.

Definimos una interfaz:

```kotlin
interface Command {
    fun execute()
    fun undo()
}
```

Creamos el objeto que contiene el texto:

```kotlin
class TextEditor {
    private val content = StringBuilder()

    fun append(text: String) {
        content.append(text)
    }

    fun removeLast(length: Int) {
        content.delete(
            content.length - length,
            content.length
        )
    }

    fun show() {
        println(content.toString())
    }
}
```

Implementamos un comando para añadir texto:

```kotlin
class AppendTextCommand(
    private val editor: TextEditor,
    private val text: String
) : Command {

    override fun execute() {
        editor.append(text)
    }

    override fun undo() {
        editor.removeLast(text.length)
    }
}
```

Podemos utilizarlo:

```kotlin
fun main() {
    val editor = TextEditor()

    val command = AppendTextCommand(
        editor,
        "Hola Kotlin"
    )

    command.execute()
    editor.show()

    command.undo()
    editor.show()
}
```

Salida:

```text
Hola Kotlin

```

La segunda impresión muestra el contenido vacío.

La operación está encapsulada en `AppendTextCommand`.

Podemos almacenar comandos en una colección para implementar un historial de acciones.

Por ejemplo, un editor podría guardar los comandos ejecutados para permitir deshacer y rehacer operaciones.

**Cuándo utilizarlo:**

- Cuando necesitamos representar operaciones como objetos.
- Cuando queremos implementar deshacer y rehacer.
- Cuando queremos almacenar o ejecutar operaciones posteriormente.
- Cuando necesitamos registrar un historial de acciones.

## 4.3. Interpreter (Intérprete)

<badge color="secondary">Ampliación</badge>

El patrón Interpreter permite representar una gramática y definir cómo interpretar sus expresiones.

Resulta útil cuando necesitamos procesar un lenguaje sencillo o un conjunto limitado de expresiones.

Por ejemplo, podemos representar expresiones matemáticas mediante objetos.

Definimos una interfaz:

```kotlin
interface Expression {
    fun interpret(): Int
}
```

Creamos una expresión numérica:

```kotlin
class NumberExpression(
    private val value: Int
) : Expression {

    override fun interpret(): Int {
        return value
    }
}
```

Creamos una expresión de suma:

```kotlin
class AddExpression(
    private val left: Expression,
    private val right: Expression
) : Expression {

    override fun interpret(): Int {
        return left.interpret() + right.interpret()
    }
}
```

Creamos una expresión de multiplicación:

```kotlin
class MultiplyExpression(
    private val left: Expression,
    private val right: Expression
) : Expression {

    override fun interpret(): Int {
        return left.interpret() * right.interpret()
    }
}
```

Podemos construir una expresión:

```kotlin
fun main() {
    val expression = AddExpression(
        NumberExpression(10),
        MultiplyExpression(
            NumberExpression(5),
            NumberExpression(2)
        )
    )

    println("Resultado: ${expression.interpret()}")
}
```

Salida:

```text
Resultado: 20
```

La estructura representa:

```text
10 + (5 * 2)
```

Cada objeto conoce cómo interpretar su propia expresión y delega la interpretación de sus componentes.

**Cuándo utilizarlo:**

- Cuando necesitamos interpretar un lenguaje sencillo.
- Cuando las expresiones pueden representarse mediante una estructura de objetos.
- Cuando tenemos una gramática relativamente pequeña.

No suele ser la mejor solución para construir intérpretes de lenguajes complejos. En esos casos existen herramientas especializadas para analizar gramáticas.

## 4.4. Iterator (Iterador)

<badge color="info">Nuevo</badge>

El patrón Iterator permite recorrer los elementos de una colección sin exponer cómo está organizada internamente.

En Kotlin y Java ya disponemos de mecanismos de iteración incorporados en las colecciones.

Sin embargo, podemos implementar nuestro propio iterador para comprender el patrón.

Imaginemos una colección que almacena nombres:

```kotlin
class NameCollection(
    private val names: List<String>
) : Iterable<String> {

    override fun iterator(): Iterator<String> {
        return names.iterator()
    }
}
```

Podemos recorrerla sin conocer cómo se almacena internamente:

```kotlin
fun main() {
    val collection = NameCollection(
        listOf("Ana", "Luis", "Marta")
    )

    for (name in collection) {
        println(name)
    }
}
```

Salida:

```text
Ana
Luis
Marta
```

Kotlin permite crear iteradores personalizados implementando `Iterator<T>`.

Por ejemplo:

```kotlin
class NumberIterator(
    private val limit: Int
) : Iterator<Int> {

    private var current = 1

    override fun hasNext(): Boolean {
        return current <= limit
    }

    override fun next(): Int {
        return current++
    }
}
```

Podemos utilizarlo:

```kotlin
fun main() {
    val iterator = NumberIterator(3)

    while (iterator.hasNext()) {
        println(iterator.next())
    }
}
```

Salida:

```text
1
2
3
```

**Cuándo utilizarlo:**

- Cuando queremos recorrer una estructura sin exponer su implementación.
- Cuando necesitamos definir un recorrido específico.
- Cuando queremos ofrecer una interfaz uniforme para diferentes colecciones.

## 4.5. Mediator (Mediador)

<badge color="info">Nuevo</badge>

El patrón Mediator centraliza la comunicación entre varios objetos mediante un objeto intermediario.

En lugar de que todos los objetos se comuniquen directamente entre sí, envían sus solicitudes al mediador.

Esto reduce las dependencias entre los participantes.

Imaginemos una sala de chat.

Cada usuario puede enviar mensajes, pero no necesita conocer directamente a los demás usuarios.

Definimos una interfaz:

```kotlin
interface ChatMediator {
    fun sendMessage(
        message: String,
        sender: User
    )

    fun register(user: User)
}
```

Creamos la clase de usuario:

```kotlin
class User(
    val name: String,
    private val mediator: ChatMediator
) {
    fun send(message: String) {
        mediator.sendMessage(message, this)
    }

    fun receive(message: String) {
        println("$name recibe: $message")
    }
}
```

Implementamos el mediador:

```kotlin
class ChatRoom : ChatMediator {

    private val users = mutableListOf<User>()

    override fun register(user: User) {
        users.add(user)
    }

    override fun sendMessage(
        message: String,
        sender: User
    ) {
        for (user in users) {
            if (user !== sender) {
                user.receive(message)
            }
        }
    }
}
```

Podemos utilizarlo:

```kotlin
fun main() {
    val chatRoom = ChatRoom()

    val user1 = User("Ana", chatRoom)
    val user2 = User("Luis", chatRoom)
    val user3 = User("Marta", chatRoom)

    chatRoom.register(user1)
    chatRoom.register(user2)
    chatRoom.register(user3)

    user1.send("Hola a todos")
}
```

Salida:

```text
Luis recibe: Hola a todos
Marta recibe: Hola a todos
```

Los usuarios no necesitan mantener referencias entre sí.

El mediador conoce a los participantes y coordina la comunicación.

**Cuándo utilizarlo:**

- Cuando muchos objetos necesitan comunicarse.
- Cuando las dependencias entre objetos se vuelven difíciles de mantener.
- Cuando queremos centralizar la coordinación de un conjunto de componentes.

## 4.6. Memento (Recuerdo)

<badge color="secondary">Ampliación</badge>

El patrón Memento permite guardar y restaurar el estado interno de un objeto sin exponer directamente sus detalles de implementación.

Es especialmente útil para implementar:

- Deshacer operaciones.
- Historial de estados.
- Puntos de recuperación.
- Guardado de partidas.

Imaginemos un personaje de un videojuego:

```kotlin
data class CharacterState(
    val health: Int,
    val level: Int
)
```

Creamos la clase del personaje:

```kotlin
class Character(
    private var health: Int,
    private var level: Int
) {
    fun takeDamage(amount: Int) {
        health -= amount
    }

    fun levelUp() {
        level++
    }

    fun save(): CharacterState {
        return CharacterState(health, level)
    }

    fun restore(state: CharacterState) {
        health = state.health
        level = state.level
    }

    fun show() {
        println("Vida: $health, nivel: $level")
    }
}
```

Podemos guardar y restaurar el estado:

```kotlin
fun main() {
    val character = Character(100, 1)

    val checkpoint = character.save()

    character.takeDamage(70)
    character.levelUp()

    character.show()

    character.restore(checkpoint)

    character.show()
}
```

Salida:

```text
Vida: 30, nivel: 2
Vida: 100, nivel: 1
```

`CharacterState` representa el estado guardado.

En este ejemplo se utiliza una data class sencilla, pero en una implementación más estricta del patrón podemos restringir quién puede crear o consultar los recuerdos.

**Cuándo utilizarlo:**

- Cuando necesitamos restaurar estados anteriores.
- Cuando queremos implementar puntos de recuperación.
- Cuando necesitamos guardar versiones anteriores de un objeto.

## 4.7. Observer (Observador)

<badge color="info">Nuevo</badge>

El patrón Observer permite que un objeto notifique automáticamente a otros objetos cuando cambia su estado.

El objeto que mantiene el estado se conoce como sujeto (*Subject*), mientras que los objetos que reciben las notificaciones son los observadores (*Observers*).

Imaginemos un sistema que monitoriza la temperatura de una habitación.

Cuando cambia la temperatura, diferentes componentes deben recibir una notificación.

Definimos una interfaz para los observadores:

```kotlin
interface TemperatureObserver {
    fun onTemperatureChanged(value: Double)
}
```

Creamos el sujeto:

```kotlin
class TemperatureSensor {

    private val observers = mutableListOf<TemperatureObserver>()

    var temperature: Double = 20.0
        private set

    fun addObserver(observer: TemperatureObserver) {
        observers.add(observer)
    }

    fun removeObserver(observer: TemperatureObserver) {
        observers.remove(observer)
    }

    fun setTemperature(value: Double) {
        temperature = value

        for (observer in observers) {
            observer.onTemperatureChanged(value)
        }
    }
}
```

Creamos dos observadores:

```kotlin
class Display : TemperatureObserver {
    override fun onTemperatureChanged(value: Double) {
        println("Temperatura actual: $value grados")
    }
}
```

```kotlin
class Alarm : TemperatureObserver {
    override fun onTemperatureChanged(value: Double) {
        if (value > 30.0) {
            println("Alerta: temperatura elevada")
        }
    }
}
```

Podemos registrar ambos observadores:

```kotlin
fun main() {
    val sensor = TemperatureSensor()

    sensor.addObserver(Display())
    sensor.addObserver(Alarm())

    sensor.setTemperature(25.0)
    sensor.setTemperature(35.0)
}
```

Salida:

```text
Temperatura actual: 25.0 grados
Temperatura actual: 35.0 grados
Alerta: temperatura elevada
```

El sensor no necesita conocer los detalles de los observadores.

Solamente conoce la interfaz `TemperatureObserver`.

**Cuándo utilizarlo:**

- Cuando varios objetos necesitan reaccionar ante cambios de estado.
- Cuando queremos reducir el acoplamiento entre el objeto que genera un evento y quienes lo reciben.
- Cuando necesitamos un mecanismo de suscripción y notificación.

En Kotlin y Android encontramos mecanismos relacionados con esta idea, como los observables, los flujos de datos y otros sistemas de notificación.

No obstante, `Flow`, `LiveData` y otros mecanismos modernos tienen características adicionales y no deben considerarse implementaciones idénticas del patrón GoF.

## 4.8. State (Estado)

<badge color="success">Estudiado anteriormente</badge>

El patrón State permite modificar el comportamiento de un objeto cuando cambia su estado interno.

En lugar de utilizar numerosos condicionales, cada estado se representa mediante un objeto independiente.

Por ejemplo, un personaje puede encontrarse en diferentes estados:

- Quieto.
- Caminando.
- Atacando.

Podemos definir una interfaz:

```kotlin
interface CharacterState {
    fun move()
    fun attack()
}
```

Creamos las implementaciones:

```kotlin
class IdleState : CharacterState {
    override fun move() {
        println("El personaje comienza a caminar")
    }

    override fun attack() {
        println("El personaje comienza a atacar")
    }
}
```

```kotlin
class WalkingState : CharacterState {
    override fun move() {
        println("El personaje sigue caminando")
    }

    override fun attack() {
        println("El personaje se detiene para atacar")
    }
}
```

```kotlin
class AttackingState : CharacterState {
    override fun move() {
        println("El personaje deja de atacar y se mueve")
    }

    override fun attack() {
        println("El personaje continúa atacando")
    }
}
```

Creamos el personaje:

```kotlin
class Character {
    var state: CharacterState = IdleState()

    fun move() {
        state.move()
    }

    fun attack() {
        state.attack()
    }
}
```

Uso:

```kotlin
fun main() {
    val character = Character()

    character.move()

    character.state = WalkingState()
    character.move()

    character.state = AttackingState()
    character.attack()
}
```

Salida:

```text
El personaje comienza a caminar
El personaje sigue caminando
El personaje continúa atacando
```

El comportamiento depende del objeto que representa el estado actual.

**Cuándo utilizarlo:**

- Cuando el comportamiento depende de un estado interno.
- Cuando tenemos muchos condicionales relacionados con los estados.
- Cuando queremos encapsular cada estado de forma independiente.

## 4.9. Strategy (Estrategia)

<badge color="success">Estudiado anteriormente</badge>

El patrón Strategy permite encapsular diferentes algoritmos detrás de una misma interfaz para poder intercambiarlos.

Por ejemplo, podemos definir diferentes estrategias para calcular descuentos:

```kotlin
interface DiscountStrategy {
    fun calculateDiscount(amount: Double): Double
}
```

```kotlin
class RegularDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount * 0.05
    }
}
```

```kotlin
class PremiumDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount * 0.15
    }
}
```

La clase que utiliza la estrategia no necesita conocer cómo se calcula el descuento:

```kotlin
class ShoppingCart(
    private val strategy: DiscountStrategy
) {
    fun calculateFinalPrice(amount: Double): Double {
        return amount - strategy.calculateDiscount(amount)
    }
}
```

**Cuándo utilizarlo:**

- Cuando existen diferentes algoritmos para una misma operación.
- Cuando queremos intercambiar comportamientos.
- Cuando queremos evitar condicionales que seleccionen continuamente entre diferentes algoritmos.

## 4.10. Template Method (Método plantilla)

<badge color="success">Estudiado anteriormente</badge>

El patrón Template Method define la estructura general de un algoritmo en una clase base y permite que las subclases implementen algunos de sus pasos.

Por ejemplo, diferentes tipos de documentos pueden procesarse siguiendo el mismo procedimiento:

1. Abrir el documento.
2. Procesar su contenido.
3. Guardar el resultado.

Definimos una clase abstracta:

```kotlin
abstract class DocumentProcessor {

    fun processDocument() {
        openDocument()
        processContent()
        saveDocument()
    }

    protected fun openDocument() {
        println("Abriendo documento")
    }

    protected abstract fun processContent()

    protected fun saveDocument() {
        println("Guardando documento")
    }
}
```

Creamos una implementación para documentos PDF:

```kotlin
class PdfProcessor : DocumentProcessor() {
    override fun processContent() {
        println("Procesando contenido PDF")
    }
}
```

Y otra para documentos de texto:

```kotlin
class TextProcessor : DocumentProcessor() {
    override fun processContent() {
        println("Procesando texto")
    }
}
```

El algoritmo general permanece definido en la clase base.

**Cuándo utilizarlo:**

- Cuando diferentes clases realizan un proceso con una estructura común.
- Cuando queremos reutilizar los pasos compartidos.
- Cuando algunos pasos deben variar según la implementación.

## 4.11. Visitor (Visitante)

<badge color="secondary">Ampliación</badge>

El patrón Visitor permite añadir operaciones a una estructura de objetos sin tener que modificar las clases que forman esa estructura.

Es especialmente útil cuando tenemos una jerarquía de clases relativamente estable, pero necesitamos incorporar diferentes operaciones sobre sus elementos.

Imaginemos que tenemos diferentes figuras geométricas:

```kotlin
interface Shape {
    fun accept(visitor: ShapeVisitor)
}
```

Creamos dos figuras:

```kotlin
data class Circle(
    val radius: Double
) : Shape {

    override fun accept(visitor: ShapeVisitor) {
        visitor.visit(this)
    }
}
```

```kotlin
data class Rectangle(
    val width: Double,
    val height: Double
) : Shape {

    override fun accept(visitor: ShapeVisitor) {
        visitor.visit(this)
    }
}
```

Definimos el visitante:

```kotlin
interface ShapeVisitor {
    fun visit(circle: Circle)
    fun visit(rectangle: Rectangle)
}
```

Creamos una operación para calcular áreas:

```kotlin
class AreaVisitor : ShapeVisitor {

    override fun visit(circle: Circle) {
        val area = Math.PI * circle.radius * circle.radius

        println("Área del círculo: $area")
    }

    override fun visit(rectangle: Rectangle) {
        val area = rectangle.width * rectangle.height

        println("Área del rectángulo: $area")
    }
}
```

Podemos aplicar el visitante:

```kotlin
fun main() {
    val shapes = listOf(
        Circle(5.0),
        Rectangle(4.0, 6.0)
    )

    val visitor = AreaVisitor()

    for (shape in shapes) {
        shape.accept(visitor)
    }
}
```

Salida:

```text
Área del círculo: 78.53981633974483
Área del rectángulo: 24.0
```

La operación de cálculo del área se encuentra separada de las clases que representan las figuras.

Podríamos crear otros visitantes para calcular perímetros, exportar figuras o generar representaciones gráficas.

**Cuándo utilizarlo:**

- Cuando necesitamos incorporar diferentes operaciones sobre una estructura de clases.
- Cuando la estructura de tipos cambia poco, pero las operaciones evolucionan.
- Cuando queremos separar las operaciones de las clases que contienen los datos.

En Kotlin también debemos valorar si una jerarquía sellada y una expresión `when` ofrecen una solución más sencilla. Visitor puede resultar especialmente útil cuando existen muchas operaciones independientes sobre una jerarquía estable.

---

# 5. Comparación de los 23 patrones

La siguiente tabla resume el objetivo principal de cada patrón y el grupo al que pertenece.

| Grupo | Patrón | Problema que resuelve |
|---|---|---|
| Creacional | Singleton | Garantizar una única instancia. |
| Creacional | Factory Method | Delegar la creación en subclases. |
| Creacional | Abstract Factory | Crear familias de objetos relacionados. |
| Creacional | Builder | Construir objetos complejos paso a paso. |
| Creacional | Prototype | Crear objetos mediante copias de prototipos. |
| Estructural | Adapter | Adaptar interfaces incompatibles. |
| Estructural | Bridge | Separar abstracción e implementación. |
| Estructural | Composite | Organizar objetos en estructuras jerárquicas. |
| Estructural | Decorator | Añadir responsabilidades a objetos. |
| Estructural | Facade | Simplificar el acceso a un subsistema. |
| Estructural | Flyweight | Compartir objetos para ahorrar memoria. |
| Estructural | Proxy | Controlar el acceso a un objeto. |
| Comportamiento | Chain of Responsibility | Encadenar procesadores de peticiones. |
| Comportamiento | Command | Encapsular operaciones como objetos. |
| Comportamiento | Interpreter | Representar e interpretar una gramática. |
| Comportamiento | Iterator | Recorrer colecciones sin conocer su estructura. |
| Comportamiento | Mediator | Centralizar la comunicación entre objetos. |
| Comportamiento | Memento | Guardar y restaurar estados. |
| Comportamiento | Observer | Notificar cambios a otros objetos. |
| Comportamiento | State | Cambiar el comportamiento según el estado. |
| Comportamiento | Strategy | Intercambiar algoritmos. |
| Comportamiento | Template Method | Definir un algoritmo con pasos personalizables. |
| Comportamiento | Visitor | Añadir operaciones a una estructura de objetos. |

---

# 6. Particularidades de los patrones de diseño en Kotlin

Los patrones de diseño no pertenecen a un lenguaje concreto.

Podemos implementar los patrones GoF en Java, Kotlin, C# o cualquier otro lenguaje orientado a objetos.

Sin embargo, Kotlin incorpora características que pueden simplificar algunas implementaciones.

## 6.1. Declaraciones `object`

Kotlin permite implementar directamente el patrón Singleton:

```kotlin
object DatabaseConfig {
    val url = "jdbc:example"
}
```

En Java necesitamos implementar manualmente el mecanismo que garantiza una única instancia.

## 6.2. Delegación de interfaces

Mediante `by`, Kotlin permite delegar automáticamente los métodos de una interfaz:

```kotlin
interface Printer {
    fun print()
}

class BasicPrinter : Printer {
    override fun print() {
        println("Imprimiendo documento")
    }
}

class OfficePrinter(
    printer: Printer
) : Printer by printer
```

Esto simplifica la implementación de estructuras basadas en composición y delegación, como algunos decoradores y proxies.

## 6.3. Data classes

Las data classes permiten implementar fácilmente objetos de datos:

```kotlin
data class Product(
    val name: String,
    val price: Double
)
```

Proporcionan automáticamente:

- `toString()`.
- `equals()`.
- `hashCode()`.
- `copy()`.
- `componentN()`.

Esto facilita determinados usos del patrón Prototype y la representación de estados o datos.

## 6.4. Clases e interfaces selladas

Las jerarquías selladas permiten representar conjuntos cerrados de alternativas:

```kotlin
sealed interface Result

data class Success(
    val message: String
) : Result

data class Error(
    val message: String
) : Result

data object Loading : Result
```

Su integración con `when` permite procesar todos los casos posibles de forma exhaustiva.

Esto resulta especialmente útil en implementaciones de máquinas de estados y en el modelado de resultados.

## 6.5. Funciones de extensión

Las funciones de extensión permiten añadir operaciones a tipos existentes sin modificar sus declaraciones originales.

Por ejemplo:

```kotlin
fun String.addPrefix(prefix: String): String {
    return "$prefix$this"
}
```

No constituyen por sí mismas un patrón GoF, pero son una característica del lenguaje que puede facilitar la organización de determinadas funcionalidades.

## 6.6. Funciones de orden superior y lambdas

Kotlin también permite utilizar funciones como valores y pasar comportamientos mediante lambdas.

Estas características pueden simplificar determinadas implementaciones de patrones como Strategy, Command o Observer.

Por ejemplo, podemos representar una estrategia mediante una función:

```kotlin
class DiscountCalculator(
    private val discount: (Double) -> Double
) {
    fun calculate(amount: Double): Double {
        return amount - discount(amount)
    }
}
```

Uso:

```kotlin
fun main() {
    val calculator = DiscountCalculator { amount ->
        amount * 0.15
    }

    println(calculator.calculate(100.0))
}
```

Salida:

```text
85.0
```

En este caso no necesitamos crear una clase para cada estrategia.

No obstante, esta solución utiliza funciones de orden superior y lambdas, conceptos que estudiaremos específicamente en el apartado de programación funcional.

---

# 7. Patrones de diseño en el desarrollo Android

Los patrones de diseño no se utilizan únicamente para construir bibliotecas o aplicaciones de gran tamaño.

También aparecen constantemente en el desarrollo Android.

Algunos ejemplos especialmente relevantes son:

| Patrón | Aplicación en Android |
|---|---|
| Singleton | Objetos compartidos y configuraciones. |
| Factory Method | Creación de componentes y objetos especializados. |
| Builder | Construcción de notificaciones y configuraciones. |
| Adapter | Adaptadores de listas y componentes de interfaz. |
| Composite | Jerarquías de componentes gráficos. |
| Facade | Servicios que simplifican subsistemas. |
| Observer | Observación de cambios de datos. |
| Strategy | Sustitución de algoritmos o comportamientos. |
| State | Representación de estados de una aplicación. |
| Decorator | Incorporación de funcionalidades adicionales. |
| Proxy | Acceso indirecto a servicios o recursos. |

Conviene destacar algunos casos.

### 7.1. Adapter en listas

En Android tradicional, los adaptadores permiten transformar los datos de una colección en elementos visuales que pueden mostrarse en componentes como `RecyclerView`.

El adaptador actúa como intermediario entre el origen de datos y la representación visual.

En Jetpack Compose encontramos mecanismos diferentes para representar listas, como `LazyColumn`, aunque la idea de adaptar datos para mostrarlos sigue siendo relevante.

### 7.2. Observer y los cambios de estado

En Android es habitual que una interfaz tenga que actualizarse cuando cambian los datos de la aplicación.

Por ejemplo:

- Cambia el resultado de una petición.
- Se actualiza una lista.
- Se modifica el estado de una operación.
- Se recibe información de una base de datos.

El patrón Observer proporciona una base conceptual para comprender estos mecanismos.

Tecnologías como `LiveData` y Kotlin `Flow` permiten trabajar con flujos de datos y cambios de estado.

### 7.3. Facade y Repository

En una aplicación Android podemos tener diferentes fuentes de datos:

- Una base de datos local.
- Un servicio web.
- Una caché.
- Un sistema de almacenamiento.

Un objeto puede proporcionar una interfaz simplificada para acceder a ellas.

El patrón Repository se relaciona con esta idea de separar el acceso a los datos del resto de la aplicación, aunque no es uno de los 23 patrones GoF.

### 7.4. Singleton y la gestión de dependencias

En una aplicación puede ser necesario compartir determinadas instancias, como un servicio de acceso a una base de datos.

Podemos implementar un Singleton, pero en proyectos Android es habitual utilizar mecanismos de inyección de dependencias.

Bibliotecas como Hilt y Koin permiten gestionar la creación y el ciclo de vida de los objetos.

La inyección de dependencias no es un patrón GoF, aunque está estrechamente relacionada con varios principios y patrones de diseño.

---

# 8. Cómo elegir un patrón de diseño

Conocer los patrones no significa que debamos utilizarlos siempre.

Un patrón debe introducirse cuando resuelve un problema real de diseño.

Aplicar patrones innecesariamente puede hacer que el código sea más complejo y difícil de mantener.

Algunos criterios para elegirlos:

| Necesidad | Patrón que podemos considerar |
|---|---|
| Crear objetos sin depender de sus clases concretas. | Factory Method. |
| Crear familias de objetos relacionados. | Abstract Factory. |
| Construir objetos complejos paso a paso. | Builder. |
| Crear copias de objetos existentes. | Prototype. |
| Garantizar una única instancia. | Singleton. |
| Adaptar una interfaz incompatible. | Adapter. |
| Separar una abstracción de su implementación. | Bridge. |
| Representar estructuras jerárquicas. | Composite. |
| Añadir funcionalidades a un objeto. | Decorator. |
| Simplificar el acceso a un subsistema. | Facade. |
| Reducir el consumo de memoria compartiendo objetos. | Flyweight. |
| Controlar el acceso a un objeto. | Proxy. |
| Procesar peticiones mediante una cadena. | Chain of Responsibility. |
| Representar operaciones como objetos. | Command. |
| Interpretar expresiones de un lenguaje. | Interpreter. |
| Recorrer una colección. | Iterator. |
| Centralizar la comunicación entre objetos. | Mediator. |
| Guardar y restaurar estados. | Memento. |
| Notificar cambios a otros objetos. | Observer. |
| Cambiar el comportamiento según un estado. | State. |
| Intercambiar algoritmos. | Strategy. |
| Definir un algoritmo con pasos personalizables. | Template Method. |
| Añadir operaciones a una estructura de objetos. | Visitor. |

Es importante recordar que los patrones no son soluciones obligatorias ni recetas que debamos aplicar mecánicamente.

La decisión debe partir del problema que queremos resolver y de las necesidades reales del software.

---

# 9. Resumen

Los patrones de diseño son soluciones generales a problemas habituales de diseño orientado a objetos.

El catálogo GoF recoge 23 patrones distribuidos en tres categorías.

**Patrones creacionales:**

- Singleton.
- Factory Method.
- Abstract Factory.
- Builder.
- Prototype.

**Patrones estructurales:**

- Adapter.
- Bridge.
- Composite.
- Decorator.
- Facade.
- Flyweight.
- Proxy.

**Patrones de comportamiento:**

- Chain of Responsibility.
- Command.
- Interpreter.
- Iterator.
- Mediator.
- Memento.
- Observer.
- State.
- Strategy.
- Template Method.
- Visitor.

Los patrones se apoyan en los fundamentos de la programación orientada a objetos:

- Encapsulación.
- Abstracción.
- Herencia.
- Polimorfismo.
- Composición.
- Delegación.
- Interfaces.

Kotlin incorpora características que permiten implementar algunos patrones de forma más sencilla, como las declaraciones `object`, las data classes, las interfaces selladas y la delegación mediante `by`.

Sin embargo, los patrones no son exclusivos de Kotlin: representan soluciones de diseño que pueden aplicarse en diferentes lenguajes.

La finalidad de conocerlos no es memorizar sus implementaciones, sino aprender a reconocer problemas de diseño y seleccionar soluciones adecuadas para construir software más flexible, reutilizable y mantenible.