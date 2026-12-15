/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaImport.*
import java.util.concurrent.*

internal val GeneratorTarget.binderConfigExpression: String
    get() {
        val owner = checkNotNull(module.binderConfigOwner) { "Missing binder configuration owner for $packageName.$className" }
        return if (owner == className) "LazyInit.BINDER_CONFIG" else "$owner.LazyInit.BINDER_CONFIG"
    }

/** Entry points that do not need JNI glue and can be bound directly. */
internal val Func.hasFFM get() = hasNativeShim || hasLibraryConstant || (!hasCustomJNI && !has<Macro>() && !has<Address>() && !has<Reuse>())

internal val NativeClass.nativeShimPrefix get() = "lwjgl_${className}_"

internal val Func.hasFFMFunctionAddress get() = hasExplicitFunctionAddress || nativeClass.binding !is SimpleBinding

internal val Func.ffmBinding get() = modifiers[FFMBinding::class] as FFMBinding?

internal val Func.ffmName: String
    get() = name.removePrefix(ffmBinding?.prefix ?: nativeClass.ffmPrefix).let {
        if (it.isNotEmpty() && it[0].isJavaIdentifierStart() && it !in JAVA_KEYWORDS) it else name
    }

private fun Struct.ffmClassName(packageName: String) = if (this.packageName == packageName) className else "${this.packageName}.$className"

internal fun NativeType.ffmType(packageName: String): String =
    when {
        this is StructType -> "${definition.ffmClassName(packageName)}.FFM"
        mapping.isPseudoBoolean() -> "boolean"
        else -> nativeMethodTypeData
    }

internal fun StructType.ffmBinder(packageName: String): String = "${definition.ffmClassName(packageName)}.$"

// Only values passed from Java to C need caller-side extension. C long also needs signedness when widened on Windows.
internal fun NativeType.ffmIntegerAnnotation(outgoing: Boolean): String = when {
    mapping === PrimitiveMapping.CLONG -> if (this is IntegerType && unsigned) "@FFMCLong @FFMUnsigned " else "@FFMCLong "
    outgoing && this === char -> "@FFMCChar "
    outgoing && this is IntegerType && unsigned && mapping.bytes < 8 -> "@FFMUnsigned "
    else -> ""
}

private fun QualifiedType.ffmAnnotations(): String = buildString {
    val type = nativeType
    when {
        type is StructType -> append("@FFMByValue ")
        // Callback handles keep the same ownership and lifetime as the public wrappers.
        type is PointerType<*> -> {
            // Raw pointers may represent buffer offsets, for which zero is valid.
            if (this@ffmAnnotations is Parameter && (!Module.CHECKS || has<Nullable>() || has<RawPointer>())) append("@FFMNullable ")
            append("@FFMPointer ")
        }
        type.mapping === PrimitiveMapping.BOOLEAN2 -> append("@FFMBooleanInt(SizeCarrier.SHORT) ")
        type.mapping === PrimitiveMapping.BOOLEAN4 -> append("@FFMBooleanInt ")
        else -> append(type.ffmIntegerAnnotation(outgoing = this@ffmAnnotations is Parameter))
    }
}

/** Each binding caches its downcalls after the first invocation. */
internal fun JavaWriter.generateFFMBinding(nativeClass: NativeClass, libraryExpression: String? = null) {
    val bindings = nativeClass.functions
        .filter { it.hasFFM && !it.has<UnboundVariadic>() }
        .groupBy { it.ffmBinding }

    val functions = bindings[null] ?: emptyList()

    val namedBindings = bindings.keys.filterNotNull()
    require(namedBindings.map { it.interfaceName }.distinct().size == namedBindings.size) {
        "Conflicting named FFM binding interfaces in ${nativeClass.className}."
    }
    require(namedBindings.map { it.instanceName }.distinct().size == namedBindings.size) {
        "Conflicting named FFM binding instances in ${nativeClass.className}."
    }

    val hasDefaultMethods = functions.isNotEmpty()
    val hasMethods = hasDefaultMethods || namedBindings.isNotEmpty()

    val addresses = if (libraryExpression == null) emptyList() else nativeClass.functions
        .filter { !it.hasNativeShim && !it.hasExplicitFunctionAddress && !it.has<Macro>() && (it.hasCustomJNI || it.has<Address>()) }
        .toList()

    val config = nativeClass.binding?.ffmConfigExpression
    // Library owners keep the configuration even when all their functions are in delegate classes (e.g. SDL).
    if (config == null && (libraryExpression != null || hasMethods)) {
        val binderConfig = nativeClass.module.binderConfigOwner?.let { nativeClass.binderConfigExpression }
        if (binderConfig == null) imports.add(INVOKE)
        val libraryConfig = if (libraryExpression != null) {
            imports.add(API_UTIL)
            "apiGetFFMConfig($libraryExpression, ${binderConfig ?: "MethodHandles.lookup()"})"
        } else {
            if (binderConfig == null) imports.add(FFM_METHODS)
            binderConfig ?: "ffmConfigBuilder(MethodHandles.lookup()).build()"
        }
        println("\n${t}static final FFMConfig LIBRARY_CONFIG = $libraryConfig;", FFM)
    }
    if (!hasMethods && addresses.isEmpty()) return
    if (nativeClass.binding is NativeBinding) imports.add(SYSTEM)

    if (hasDefaultMethods || addresses.isNotEmpty()) {
        generateFFMBindingInterface(
            nativeClass, "Binding", "$", null, functions, config ?: "LIBRARY_CONFIG",
            addresses, libraryExpression,
            prefix = if (nativeClass.binding is NativeBinding) nativeClass.nativeShimPrefix else nativeClass.ffmPrefix
        )
    }

    namedBindings.forEach {
        generateFFMBindingInterface(
            nativeClass, it.interfaceName, it.instanceName, it.extends, bindings.getValue(it), config ?: "LIBRARY_CONFIG",
            prefix = it.prefix ?: nativeClass.ffmPrefix
        )
    }
}

private fun JavaWriter.generateFFMBindingInterface(
    nativeClass: NativeClass,
    interfaceName: String,
    instanceName: String,
    extends: String?,
    functions: List<Func>,
    config: String,
    addresses: List<Func> = emptyList(),
    libraryExpression: String? = null,
    prefix: String = nativeClass.ffmPrefix
) {
    val hasMethods = functions.isNotEmpty() || extends != null

    // Inherited declarations may mix symbol lookups and explicit addresses, so keep their annotations local.
    val hasFunctionAddress = functions.isNotEmpty() && functions.all { it.hasFFMFunctionAddress } && extends == null

    if (hasMethods) {
        println("\n${t}public static final $interfaceName $instanceName = ffmGenerate($interfaceName.class, $config);", FFM_METHODS)
    }

    println()
    if (hasFunctionAddress) println("$t@FFMFunctionAddress", FFM)
    if (prefix.isNotEmpty()) println("$t@FFMPrefix(\"$prefix\")", FFM)
    println("${t}public interface $interfaceName${extends?.let { " extends $it" } ?: ""} {")

    // Some entry points still need native glue, or expose the address of a native variable.
    addresses.forEach {
        println("\n$t${t}MemorySegment ${it.simpleName} = apiGetFunctionAddress($libraryExpression, ${it.functionAddress});", FOREIGN, API_UTIL)
    }

    functions.forEach { function ->
        if (!hasFunctionAddress && function.hasFFMFunctionAddress) println("$t$t@FFMFunctionAddress", FFM)
        if (function.has<Variadic>()) println("$t$t@FFMFirstVariadicArg(${function.get<Variadic>().firstVariadicArg})", FFM)
        if (prefix.isNotEmpty() && function.functionAddress == "\"${function.ffmName}\"") println("$t$t@FFMNoPrefix", FFM)
        else if (!function.hasFFMFunctionAddress && function.functionAddress != "\"$prefix${function.ffmName}\"") {
            println("$t$t@FFMName(${function.functionAddress})", FFM)
        }
        // Native bindings export constants as data and functions as function pointers.
        val nativeAnnotation = when {
            function.hasNativeConstant || function.hasLibraryConstant -> "@FFMConstant "
            function.hasNativeShim -> "@FFMAddress "
            else -> ""
        }
        val result = JavaType(function.returns.nativeType.ffmType(nativeClass.packageName), ffmAnnotations = nativeAnnotation + function.returns.ffmAnnotations())
        val parameters = buildList {
            if (function.hasFFMFunctionAddress) add(JavaParameter("MemorySegment", FUNCTION_ADDRESS))
            if (function.returns.isStructValue) add(JavaParameter("SegmentAllocator", "__allocator"))
            val callState = function.captureCallState
            for (param in function.getNativeParams(withExplicitFunctionAddress = false)) {
                val type = if (param === callState?.param)
                    JavaType("MemorySegment", ffmAnnotations = "@FFMCaptureCallState(\"${callState.name}\") ")
                else
                    JavaType(param.nativeType.ffmType(nativeClass.packageName), ffmAnnotations = param.ffmAnnotations())
                add(JavaParameter(type, param.name))
            }
        }
        render(JavaMethod(function.ffmName, result, parameters), indent = "$t$t")
    }
    println("$t}")
}

/** Struct models are shared by by-value downcalls and upcalls. */
internal object FFMStruct {
    private val structs = ConcurrentHashMap.newKeySet<Struct>()

    operator fun contains(struct: Struct) = struct in structs

    fun register(struct: Struct) {
        struct.alias?.let {
            register(it)
            return
        }
        if (!structs.add(struct)) return

        struct.members.forEach {
            if (it.nativeType is StructType) register(it.nativeType.definition)
        }
    }

    fun generate(writer: JavaWriter, struct: Struct) = with(writer) {
        imports.add(FFM)
        imports.add(FFM_METHODS)
        val kind = if (struct.union) "Union" else "Struct"
        println("\n$t/** Native layout model for by-value calls. */")
        println("${t}public interface FFM {}")
        println("\n$t/** The FFM binder for this struct. */")
        print("${t}public static final ${kind}Binder<FFM> $ = ffm$kind(FFM.class, ${struct.binderConfigExpression})")
        struct.generateFFMLayout(this, "$t$t")
        println("\n$t$t.build();")
    }
}

internal fun NativeType.ffmMapping(packageName: String): String = when {
    this is StructType -> ffmBinder(packageName)
    this is PointerType<*> -> "opaque.p()"
    this is CharType -> if (mapping === CharMapping.UTF16) "uint16_t" else "uint8_t"
    mapping === PrimitiveMapping.BOOLEAN -> "bool"
    mapping === PrimitiveMapping.BOOLEAN2 -> "uint16_t"
    mapping === PrimitiveMapping.BOOLEAN4 -> "uint32_t"
    this === char -> "cchar"
    mapping === PrimitiveMapping.BYTE -> if (this is IntegerType && unsigned) "uint8_t" else "int8_t"
    mapping === PrimitiveMapping.USHORT -> "uint16_t"
    mapping === PrimitiveMapping.SHORT -> "int16_t"
    mapping === PrimitiveMapping.INT -> if (this is IntegerType && unsigned) "uint32_t" else "int32_t"
    mapping === PrimitiveMapping.LONG || mapping === PrimitiveMapping.POINTER -> if (this is IntegerType && unsigned) "uint64_t" else "int64_t"
    mapping === PrimitiveMapping.CLONG -> if (this is IntegerType && unsigned) "unsigned_long" else "clong"
    mapping === PrimitiveMapping.FLOAT -> "float32"
    mapping === PrimitiveMapping.DOUBLE -> "float64"
    else -> error("Unsupported FFM layout member: $this")
}
