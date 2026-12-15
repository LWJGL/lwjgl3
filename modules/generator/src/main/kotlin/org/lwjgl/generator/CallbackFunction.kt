/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaImport.*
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

    override val baseImports = listOf(NULLABLE, SYSTEM, FFM, MEMORY, FFM_METHODS)

    override fun JavaWriter.generateJava() {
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
""")
        val result = if (returns is StructType) JavaType("void") else JavaType(
            returns.nativeMethodType,
            nativeType = returns,
            ffmAnnotations = if (returns.mapping.isPseudoBoolean()) "" else returns.ffmAnnotation(outgoing = true)
        )
        val params = buildList {
            for (param in signature) {
                val type = param.nativeType
                val name = when {
                    type.mapping.isPseudoBoolean() -> "boolean"
                    type is StructType -> type.definition.className
                    else -> type.nativeMethodType
                }
                add(JavaParameter(JavaType(name, nativeType = type, ffmAnnotations = type.ffmAnnotation(outgoing = false)), param.name))
            }
            if (returns is StructType)
                add(JavaParameter(JavaType(returns.javaMethodType, nativeType = returns, ffmAnnotations = "@FFMUpcallReturn "), RESULT))
        }
        render(JavaMethod("invoke", result, params))

        if (additionalCode.isNotEmpty()) {
            print("\n$t")
            print(additionalCode.trim())
            println()
        }

        print("""
}""")
    }

}