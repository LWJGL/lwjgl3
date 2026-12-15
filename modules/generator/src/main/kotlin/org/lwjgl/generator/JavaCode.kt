/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaImport.*

/** Java references carry their dependencies until the finished method is rendered. */
sealed interface JavaExpr {
    data class Ref(val name: String, val owner: JavaImport? = null) : JavaExpr
    data class Literal(val text: String) : JavaExpr

    /** Handwritten Java, with dependencies declared at the point of use. */
    class Raw(val text: String, vararg val imports: JavaImport) : JavaExpr {
        // A leading parenthesis may start a cast, even when the text contains no operators.
        internal val atomic = !text.startsWith('(') && text.all { it.isJavaIdentifierPart() || it in ".()" }
    }

    data class Call(
        val method: String,
        val args: List<JavaExpr>,
        val receiver: JavaExpr? = null,
        val owner: JavaImport? = null,
        val trailingArgs: List<String> = emptyList()
    ) : JavaExpr
    data class ArrayInit(val type: JavaType, val elements: List<String>) : JavaExpr
    data class Lambda(val parameters: List<String>, val body: JavaExpr) : JavaExpr
    data class MethodRef(val receiver: JavaExpr, val method: String) : JavaExpr
    data class Field(val receiver: JavaExpr, val name: String) : JavaExpr
    data class Binary(val left: JavaExpr, val operator: String, val right: JavaExpr) : JavaExpr
    data class Conditional(val condition: JavaExpr, val yes: JavaExpr, val no: JavaExpr) : JavaExpr
    data class Cast(val type: JavaType, val value: JavaExpr) : JavaExpr

    class Template internal constructor(val parts: List<Part>, val suffix: String) : JavaExpr {
        class Part(val prefix: String, val operand: JavaExpr)
    }
}

/** Keep unmatched text verbatim. If the placeholder spans the entire string, return the operand with its original precedence. */
internal inline fun String.substitute(pattern: Regex, resolve: (String) -> JavaExpr?): JavaExpr {
    val parts = ArrayList<JavaExpr.Template.Part>()
    var start = 0
    for (match in pattern.findAll(this)) {
        val operand = resolve(match.value) ?: continue
        if (match.value == this) return operand
        parts.add(JavaExpr.Template.Part(substring(start, match.range.first), operand))
        start = match.range.last + 1
    }
    return if (parts.isEmpty()) JavaExpr.Raw(this) else JavaExpr.Template(parts, substring(start))
}

internal fun booleanLiteral(value: Boolean) = JavaExpr.Literal(value.toString())
internal fun intLiteral(value: Int) = JavaExpr.Literal(value.toString())
internal fun stringLiteral(value: String) = JavaExpr.Literal("\"$value\"")
internal val zero = intLiteral(0)
internal val one = intLiteral(1)
internal val nullRef = JavaExpr.Literal("null")
val nullPointer = MEMORY.symbol("NULL")
internal val thisRef = JavaExpr.Ref("this")
internal val resultRef = JavaExpr.Ref(RESULT)
internal val stackRef = JavaExpr.Ref("stack")
internal val Parameter.ref get() = JavaExpr.Ref(name)

internal fun JavaImport.symbol(name: String) = JavaExpr.Ref(name, this)
internal fun JavaImport.call(method: String, vararg args: JavaExpr, trailingArgs: List<String> = emptyList()) =
    JavaExpr.Call(method, args.asList(), owner = this, trailingArgs = trailingArgs)
fun JavaExpr.call(method: String, vararg args: JavaExpr) = JavaExpr.Call(method, args.asList(), this)
fun JavaExpr.field(name: String) = JavaExpr.Field(this, name)
internal fun JavaExpr.methodRef(name: String) = JavaExpr.MethodRef(this, name)
internal fun JavaExpr.binary(operator: String, right: JavaExpr) = JavaExpr.Binary(this, operator, right)
internal fun JavaExpr.cast(type: String) = JavaExpr.Cast(JavaType(type), this)

data class JavaType(
    val name: String,
    val nullable: Boolean = false,
    val nativeType: NativeType? = null,
    val ffmAnnotations: String = "",
    val owner: JavaImport? = javaTypeImport(name)
)

internal data class JavaParameter(val type: JavaType, val name: String) {
    constructor(type: String, name: String) : this(JavaType(type), name)

    val ref get() = JavaExpr.Ref(name)
}

internal sealed interface JavaStatement {
    data class Eval(val value: JavaExpr) : JavaStatement
    data class Return(val value: JavaExpr) : JavaStatement
    data class Local(val type: JavaType, val name: String, val value: JavaExpr) : JavaStatement
    data class Assign(val target: JavaExpr, val value: JavaExpr, val operator: String = "=") : JavaStatement
    data class Throw(val type: String, val message: String? = null) : JavaStatement
    data object Break : JavaStatement
    data class ForRange(val name: String, val end: JavaExpr, val body: List<JavaStatement>) : JavaStatement
    data class If(val condition: JavaExpr, val body: List<JavaStatement>, val otherwise: List<JavaStatement> = emptyList()) : JavaStatement
    data class Try(val body: List<JavaStatement>, val cleanup: List<JavaStatement>, val resource: Local? = null) : JavaStatement

    /** Handwritten Java, indented relative to its enclosing block. */
    data class Verbatim(val text: String) : JavaStatement
}

internal typealias JavaBlock = MutableList<JavaStatement>

internal val returnThis = JavaStatement.Return(thisRef)

internal fun JavaBlock.exec(value: JavaExpr) { add(JavaStatement.Eval(value)) }
internal fun JavaBlock.returns(value: JavaExpr) { add(JavaStatement.Return(value)) }
internal fun JavaBlock.local(name: String, value: JavaExpr, type: String = "var") { add(JavaStatement.Local(JavaType(type), name, value)) }
internal fun JavaBlock.ifThen(condition: JavaExpr, value: JavaExpr) {
    add(JavaStatement.If(condition, listOf(JavaStatement.Eval(value))))
}
internal inline fun JavaBlock.ifThen(condition: JavaExpr, body: JavaBlock.() -> Unit) {
    add(JavaStatement.If(condition, buildList(body)))
}
internal inline fun JavaBlock.ifThenElse(condition: JavaExpr, then: JavaBlock.() -> Unit, otherwise: JavaBlock.() -> Unit) {
    add(JavaStatement.If(condition, buildList(then), buildList(otherwise)))
}
internal fun checksGuard(body: List<JavaStatement>) = JavaStatement.If(CHECKS.symbol("CHECKS"), body)

internal fun JavaBlock.emitCall(value: JavaExpr, returnsValue: Boolean) {
    if (returnsValue) returns(value) else exec(value)
}

internal data class JavaMethod(
    val name: String,
    val result: JavaType,
    val parameters: List<JavaParameter>,
    val modifiers: String = "",
    val body: List<JavaStatement>? = null
) {
    fun delegate(target: String, args: List<JavaExpr> = parameters.map { it.ref }) = copy(
        body = buildList { emitCall(JavaExpr.Call(target, args), result.name != "void") }
    )

    fun withDefault(parameterName: String, value: JavaExpr): JavaMethod {
        val parameter = parameters.single { it.name == parameterName }
        val args = parameters.map { if (it === parameter) value else it.ref }
        return copy(parameters = parameters - parameter).delegate(name, args)
    }
}
