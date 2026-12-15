/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import kotlin.math.*
import kotlin.reflect.*

// Extension properties for numeric literals.
inline val Int.b get() = this.toByte()
inline val Int.s get() = this.toShort()
inline val Long.i get() = this.toInt()

open class ConstantType<T : Any>(
    open val javaType: String,
    val print: (T) -> String
) {
    constructor(
        type: KClass<T>,
        print: (T) -> String
    ) : this(type.java.simpleName, print)
}

val bytes = ConstantType(Byte::class) { value ->
    val i = value.toInt() and 0xFF
    "0x%X".format(i).let {
        if (i < 0x80) it else "(byte)$it"
    }
}
val chars = ConstantType(Char::class) { "'$it'" }
val shorts = ConstantType(Short::class) { value ->
    val i = value.toInt() and 0xFFFF
    "0x%X".format(i).let {
        if (i < 0x8000) it else "(short)$it"
    }
}
val ints = ConstantType(Int::class) { "0x%X".format(it) }
val longs = ConstantType(Long::class) { "0x%XL".format(it) }
val floats = ConstantType(Float::class) { "%sf".format(it) }
val doubles = ConstantType(Double::class) { "%sd".format(it) }

val strings = ConstantType(String::class) { if (it.contains(" + \"")) it else "\"$it\"" }
val stringsUnquoted = ConstantType(String::class) { it }

class EnumValue internal constructor(
    internal val value: Long? = null,
    internal val decimal: Boolean = false
)

internal class EnumConstantType(
    private val enumType: EnumType
) : ConstantType<EnumValue>("", { printEnumValue(enumType.mapping, it) }) {
    override val javaType: String get() = enumType.mapping.javaMethodName

    fun resolve(constants: Array<out Any>): Array<Constant<EnumValue>> {
        var next = 0L
        var decimal = true
        return constants.mapIndexed { index, entry ->
            val c = when (entry) {
                is String      -> Constant(entry, EnumValue())
                is Constant<*> -> entry
                else           -> throw IllegalArgumentException(
                    "Invalid entry ${index + 1} for enum ${enumType.name}: expected a name or constant, got ${entry.javaClass.simpleName}."
                )
            }
            if (c is JavaConstant) return@mapIndexed c
            val expression = (c as? ConstantExpression)?.expression
            val value: Long
            if (expression != null) {
                val literal = expression.trim().removeSuffix("L").removeSuffix("l")
                val parsedDecimal = literal.toLongOrNull()
                val parsed = parsedDecimal ?: if (literal.startsWith("0x", ignoreCase = true)) literal.substring(2).toLongOrNull(16) else null
                if (parsed == null) {
                    // Preserve the expression and leave the running value and inferred type unchanged.
                    return@mapIndexed ConstantExpression(c.name, expression, false)
                }
                decimal = parsedDecimal != null
                value = parsed
            } else {
                val explicit = when (val v = c.value) {
                    is Int       -> v.toLong()
                    is Long      -> v
                    is EnumValue -> v.value
                    else         -> throw IllegalArgumentException("Invalid value for enum ${enumType.name}.${c.name}: expected Int, Long, or an expression, got ${v?.javaClass?.simpleName ?: "null"}.")
                }
                if (explicit != null) {
                    decimal = false
                }
                value = explicit ?: next
            }

            next = value + 1L
            enumType.add(value)
            if (expression == null)
                Constant(c.name, EnumValue(value, decimal = decimal))
            else
                ConstantExpression(c.name, expression, false)
        }.toTypedArray()
    }
}

private fun printEnumValue(mapping: PrimitiveMapping, value: EnumValue): String {
    val number = value.value!!
    if (value.decimal) {
        return when (mapping) {
            PrimitiveMapping.BYTE  -> number.toByte().toString()
            PrimitiveMapping.SHORT -> number.toShort().toString()
            PrimitiveMapping.INT   -> number.toInt().toString()
            else                   -> number.toString() + "L"
        }
    }
    return when (mapping) {
        PrimitiveMapping.BYTE  -> bytes.print(number.toByte())
        PrimitiveMapping.SHORT -> shorts.print(number.toShort())
        PrimitiveMapping.INT   -> ints.print(number.toInt())
        else                   -> longs.print(number)
    }
}

open class Constant<out T : Any>(val name: String, val value: T?)
internal class JavaConstant(name: String, val expression: JavaExpr) : Constant<Nothing>(name, null)

internal class ConstantExpression(
    name: String,
    val expression: String,
    // Used for string constants only, false: wrap in quotes, true: print as is
    val unwrapped: Boolean
) : Constant<Nothing>(name, null)

class ConstantBlock<T : Any>(
    val nativeClass: NativeClass,
    var access: Access,
    private val constantType: ConstantType<T>,
    vararg val constants: Constant<T>
) {

    private var noPrefix = false

    fun noPrefix(): ConstantBlock<T> {
        noPrefix = true
        return this
    }

    private fun getConstantName(name: String) = if (noPrefix) name else "${nativeClass.prefixConstant}$name"

    internal fun getClassLink(name: String) = if (noPrefix && nativeClass.prefixConstant.isNotEmpty())
        "${nativeClass.className}#$name"
    else
        "${nativeClass.className}#${nativeClass.prefixConstant}$name"

    internal fun generate(writer: JavaWriter) {
        writer.generateBlock()
    }

    private fun JavaWriter.generateBlock() {
        println()
        print("$t${access.modifier}static final ${constantType.javaType}")

        val indent = if (constants.size == 1) {
            " "
        } else {
            print('\n')
            "$t$t"
        }

        // Find maximum constant name length
        val alignment = constants.map {
            it.name.length
        }.fold(0) { left, right ->
            max(left, right)
        }

        constants.forEachWithMore { it, more ->
            if (more)
                println(',')
            printConstant(it, indent, alignment)
        }
        println(";")
    }

    private fun JavaWriter.printConstant(constant: Constant<T>, indent: String, alignment: Int) {
        print("$indent${getConstantName(constant.name)}")
        repeat(alignment - constant.name.length) {
            print(' ')
        }

        print(" = ")
        if (constant is JavaConstant)
            render(constant.expression)
        else if (constant is ConstantExpression) {
            if (constantType !== strings || constant.unwrapped)
                print(constant.expression)
            else
                print(constantType.print(constant.expression))
        } else
            print(constantType.print(constant.value!!))
    }

}