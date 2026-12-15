/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaExpr.*
import org.lwjgl.generator.JavaImport.*
import org.lwjgl.generator.JavaStatement.*
import java.io.*
import java.util.*

/** One import set per compilation unit, shared with writers for nested classes. */
class JavaWriter internal constructor(
    out: Writer,
    internal val imports: MutableSet<JavaImport> = EnumSet.noneOf(JavaImport::class.java)
) : PrintWriter(out) {
    internal var indent = ""
        private set

    internal inline fun withIndent(indent: String, body: () -> Unit) {
        val previous = this.indent
        this.indent = indent
        try {
            body()
        } finally {
            this.indent = previous
        }
    }

    /** Handwritten Java can declare its dependencies alongside the code that needs them. */
    fun println(line: String, vararg dependencies: JavaImport) {
        imports.addAll(dependencies)
        super.println(line)
    }
}

/** Render a single method into the current compilation unit, registering only references we emit. */
internal fun JavaWriter.render(
    method: JavaMethod,
    indent: String = t,
    multiline: Boolean = false,
    accessor: Boolean = false
) {
    print(indent)
    print(method.modifiers)
    renderType(method.result, nativeAnnotation(method.result))
    print(" ${method.name}(")
    method.parameters.forEachIndexed { i, p ->
        if (i != 0) print(if (multiline) "," else ", ")
        if (multiline) print("\n$indent$t")
        renderType(p.type, nativeAnnotation(p.type))
        print(" ${p.name}")
    }
    if (multiline) print("\n$indent")
    if (method.body == null) {
        println(");")
    } else {
        print(")")
        withIndent(indent) { renderBlock(method.body, accessor && method.body.isSimpleAccessor()) }
        println()
    }
}

// Inline single-statement getters and delegates, plus setters that write a value and return this.
private fun List<JavaStatement>.isSimpleAccessor() = when (size) {
    1 -> first() is Eval || first() is JavaStatement.Return
    2 -> first() is Eval && last() == returnThis
    else -> false
}

private fun JavaWriter.nativeAnnotation(type: JavaType): String {
    val native = type.nativeType ?: return ""
    if (type.name == native.name) return ""
    imports.add(SYSTEM)
    return "@NativeType(\"${native.name}${if (native is CArrayType<*>) native.def else ""}\") "
}

private fun JavaWriter.renderType(type: JavaType, native: String = "") {
    type.owner?.let(imports::add)
    if (type.ffmAnnotations.isNotEmpty()) {
        imports.add(FFM)
        print(type.ffmAnnotations)
    }
    if (type.nullable) {
        imports.add(NULLABLE)
        print(type.name.nullable(native))
    } else {
        if (native.isNotEmpty()) print(native)
        print(type.name)
    }
}

// @NativeType precedes the whole carrier. @Nullable must stay on the selected type or array dimension.
internal fun String.nullable(native: String = ""): String = when {
    endsWith("[]") -> "$native${replaceFirst("[]", " @Nullable []")}"
    endsWith("...") -> "$native${dropLast(3)} @Nullable ..."
    '.' in this -> "$native${substringBeforeLast('.')}.@Nullable ${substringAfterLast('.')}"
    else -> "@Nullable $native$this"
}

private fun JavaWriter.renderBlock(body: List<JavaStatement>, inline: Boolean = false) {
    if (inline) print(" {") else println(" {")
    withIndent(indent + t) { renderStatements(body, inline) }
    print(if (inline) " }" else "$indent}")
}

private fun JavaWriter.renderStatements(body: List<JavaStatement>, inline: Boolean) {
    for (statement in body) {
        print(if (inline) " " else indent)
        when (statement) {
            is If -> {
                print("if (")
                render(statement.condition)
                print(")")
                renderBlock(statement.body)
                if (statement.otherwise.isNotEmpty()) {
                    print(" else")
                    renderBlock(statement.otherwise)
                }
            }
            is ForRange -> {
                print("for (var ${statement.name} = 0; ${statement.name} < ")
                render(statement.end)
                print("; ${statement.name}++)")
                renderBlock(statement.body)
            }
            is Throw -> {
                print("throw new ${statement.type}(")
                if (statement.message != null) print("\"${statement.message}\"")
                print(");")
            }
            Break -> print("break;")
            is Try -> {
                print("try")
                if (statement.resource != null) {
                    print(" (")
                    renderLocal(statement.resource)
                    print(")")
                }
                renderBlock(statement.body)
                if (statement.cleanup.isNotEmpty()) {
                    print(" finally")
                    renderBlock(statement.cleanup)
                }
            }
            is Eval -> { render(statement.value); print(';') }
            is JavaStatement.Return -> { print("return "); render(statement.value); print(';') }
            is Local -> { renderLocal(statement); print(';') }
            is Assign -> { render(statement.target); print(" ${statement.operator} "); render(statement.value); print(';') }
            is Verbatim -> print(statement.text.trimIndent().replace("\n", "\n$indent"))
        }
        if (!inline) println()
    }
}

private fun JavaWriter.renderLocal(local: Local) {
    renderType(local.type)
    print(" ${local.name} = ")
    render(local.value)
}

private const val CAST_PRECEDENCE = 11
private const val PRIMARY_PRECEDENCE = 12

internal fun JavaWriter.render(expr: JavaExpr, minimum: Int = 0) {
    val precedence = when (expr) {
        is Conditional, is Lambda, is Template -> 0
        is Raw -> if (expr.atomic) PRIMARY_PRECEDENCE else 0
        is Binary -> expr.precedence()
        is Cast -> CAST_PRECEDENCE
        else -> PRIMARY_PRECEDENCE
    }
    val group = precedence < minimum
    if (group) print('(')
    when (expr) {
        is Ref -> {
            expr.owner?.let(imports::add)
            print(expr.name)
        }
        is Literal -> print(expr.text)
        is Raw -> {
            imports.addAll(expr.imports)
            print(expr.text)
        }
        is Call -> {
            expr.owner?.let(imports::add)
            if (expr.receiver != null) {
                render(expr.receiver, PRIMARY_PRECEDENCE)
                print('.')
            }
            print(expr.method)
            print('(')
            expr.args.forEachIndexed { i, arg ->
                if (i != 0) print(", ")
                render(arg)
            }
            renderElements(expr.trailingArgs, expr.args.isNotEmpty())
            print(')')
        }
        is ArrayInit -> {
            print("new ")
            renderType(expr.type)
            print("[] {")
            renderElements(expr.elements)
            print('}')
        }
        is Lambda -> {
            print(expr.parameters.joinToString(", ", "(", ") -> "))
            render(expr.body)
        }
        is MethodRef -> { render(expr.receiver, PRIMARY_PRECEDENCE); print("::"); print(expr.method) }
        is Field -> { render(expr.receiver, PRIMARY_PRECEDENCE); print('.'); print(expr.name) }
        is Binary -> {
            render(expr.left, precedence)
            print(" ${expr.operator} ")
            render(expr.right, precedence + 1)
        }
        is Conditional -> {
            render(expr.condition, 1)
            print(" ? ")
            render(expr.yes)
            print(" : ")
            render(expr.no)
        }
        is Cast -> {
            print('(')
            renderType(expr.type)
            print(')')
            render(expr.value, CAST_PRECEDENCE)
        }
        is Template -> {
            for (part in expr.parts) {
                print(part.prefix)
                render(part.operand, PRIMARY_PRECEDENCE)
            }
            print(expr.suffix)
        }
    }
    if (group) print(')')
}

// All binary operators below associate to the left. The right operand must bind more tightly.
private fun Binary.precedence() = when (operator) {
    "||" -> 1
    "&&" -> 2
    "|" -> 3
    "^" -> 4
    "&" -> 5
    "==", "!=" -> 6
    "<", "<=", ">", ">=", "instanceof" -> 7
    "<<", ">>", ">>>" -> 8
    "+", "-" -> 9
    "*", "/", "%" -> 10
    else -> error("Unsupported Java binary operator: $operator")
}

private fun JavaWriter.renderElements(elements: List<String>, hasPrevious: Boolean = false) {
    if (elements.isEmpty()) return

    val continuation = indent + t
    var width = continuation.length
    elements.forEachIndexed { i, value ->
        if (hasPrevious || i != 0) print(',')
        if (i == 0 || width + 2 + value.length >= 160) {
            print("\n$continuation")
            width = continuation.length
        } else {
            print(' ')
            width += 2
        }
        print(value)
        width += value.length
    }
    print("\n$indent")
}
