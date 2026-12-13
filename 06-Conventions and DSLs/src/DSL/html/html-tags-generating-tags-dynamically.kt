package DSL.html.dynamic

open class Tag(val name: String) {
    private val children = mutableListOf<Tag>()

    protected fun <T : Tag> doInit(child: T, init: T.() -> Unit) {
        child.init()
        children.add(child)
    }

    override fun toString(): String =
        children.joinToString("", "<$name>", "</$name>")
}

class TD : DSL.html.dynamic.Tag("td") {

    private var content = ""

    operator fun String.unaryPlus() {
        this@TD.content = this // this es el String receptor
    }

    override fun toString(): String {
        return "<$name>$content</$name>"
    }
}

class TR : DSL.html.dynamic.Tag("tr") {
    fun td(init: DSL.html.dynamic.TD.() -> Unit) = doInit(_root_ide_package_.DSL.html.dynamic.TD(), init)
}

class TABLE : DSL.html.dynamic.Tag("table") {
    fun tr(init: DSL.html.dynamic.TR.() -> Unit) = doInit(_root_ide_package_.DSL.html.dynamic.TR(), init)
}

fun table(init: DSL.html.dynamic.TABLE.() -> Unit) = _root_ide_package_.DSL.html.dynamic.TABLE().apply(init)


/**
 * Ejemplos de uso del DSL
 */

fun createTable() =
    _root_ide_package_.DSL.html.dynamic.table {
        tr {
            td { }
            td { }
        }
        tr {
            td { }
            td { }
        }
    }

fun createTableDynamicTags() =
    table {
        for (i in 1..2) {
            tr {
                td { +"$i" }
                td { +"Contenido de la celda $i" }
            }
        }
    }

fun main() {
    //println(createTable())
    println(createTableDynamicTags())
}