/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import java.io.*

class CallbackFunction internal constructor(
    module: Module,
    className: String,
    nativeType: String,
    val returns: NativeType,
    vararg val signature: Parameter
) : GeneratorTarget(module, className) {

    init {
        (returns as? StructType)?.definition?.let { FFMStruct.register(it) }
        signature.forEach { (it.nativeType as? StructType)?.definition?.let { struct -> FFMStruct.register(struct) } }
    }

    var additionalCode = ""

    internal fun getSignature(name: String) =
        "${returns.name} (*${if (name === ANONYMOUS) "" else " $name"}) (${
            if (signature.isEmpty()) "void" else signature.asSequence()
                .joinToString(", ") { "${it.toNativeType(null)} ${it.name}" }
        })"

    private val nativeTypeName = nativeType
    internal val nativeType = if (nativeType === ANONYMOUS)
        "${returns.name} (*) (${
            if (signature.isEmpty()) "void" else signature.asSequence()
                .joinToString(", ") { it.toNativeType(null) }
        })"
    else
        nativeType

    private fun NativeType.ffmAnnotation(outgoing: Boolean) = when {
        this is StructType -> "@FFMByValue "
        this is PointerType<*> || mapping === PrimitiveMapping.POINTER -> "@FFMPointer "
        mapping === PrimitiveMapping.BOOLEAN2 -> "@FFMBooleanInt(SizeCarrier.SHORT) "
        mapping === PrimitiveMapping.BOOLEAN4 -> "@FFMBooleanInt "
        else -> ffmIntegerAnnotation(outgoing)
    }

    private fun PrintWriter.generateDocumentation() {
        println("Callback function: {@link #invoke ${if (nativeTypeName === ANONYMOUS) "(* anonymous)" else nativeTypeName}}".toJavaDoc(indentation = ""))
    }

    override fun PrintWriter.generateJava() {
        print(HEADER)
        println("package $packageName;\n")

        print("""import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.invoke.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

""")
        preamble.printJava(this)

        generateDocumentation()
        print("""@FunctionalInterface
@NativeType("$nativeType")
${access.modifier}interface $className extends Callback {

    UpcallBinder<$className> $ = ffmUpcall($className.class, $binderConfigExpression);

    @Override
    default UpcallBinder<$className> binder() { return $; }

    /** Creates a {@code $className} instance from the specified function pointer. */
    static $className create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable $className createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code $className} instance that delegates to the specified callback. */
    static $className create($className instance) { return $.container(instance, instance.address()); }

    /** {@code ${getSignature(nativeTypeName)}} */
    ${if (returns is StructType) "void" else "${if (returns.mapping.isPseudoBoolean()) "" else returns.ffmAnnotation(outgoing = true)}${returns.annotate(returns.nativeMethodType)}"} invoke(${signature.asSequence()
            .map { "${it.nativeType.ffmAnnotation(outgoing = false)}${it.nativeType.annotate(if (it.nativeType.mapping.isPseudoBoolean()) "boolean" else if (it.nativeType is StructType) it.nativeType.definition.className else it.nativeType.nativeMethodType)} ${it.name}" }
            .let { if (returns is StructType) it + "@FFMUpcallReturn ${returns.annotate(returns.javaMethodType)} $RESULT" else it }
            .joinToString(", ")});
""")
        if (additionalCode.isNotEmpty()) {
            print("\n$t")
            print(additionalCode.trim())
            println()
        }

        print("""
}""")
    }

}