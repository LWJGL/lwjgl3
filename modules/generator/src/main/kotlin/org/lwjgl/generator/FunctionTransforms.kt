/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaExpr.*
import org.lwjgl.generator.JavaImport.*

/** Transforms are selected in template order. Each overload is lowered before this selection changes. */
internal class Transforms {
    val parameters = LinkedHashMap<Parameter, ParameterTransform>()
    var result: ReturnTransform? = null

    operator fun get(param: Parameter) = parameters[param]
    operator fun set(param: Parameter, transform: ParameterTransform) { parameters[param] = transform }
    fun remove(param: Parameter) = parameters.remove(param)

    /** Changes made for one family of overloads must not affect its siblings. */
    fun copy() = Transforms().also {
        it.parameters.putAll(parameters)
        it.result = result
    }
}

internal interface ParameterTransform {
    val skipChecks: Boolean get() = false
    val nullableParameter: Boolean get() = true
    val mapping: PointerMapping? get() = null
    fun elementCount(param: Parameter): JavaExpr = param.remaining()
    fun checkName(param: Parameter): String = param.checkName

    /** A native argument can disappear, change type/name or expand to several Java parameters. */
    fun declare(param: Parameter): List<JavaParameter> = emptyList()
    fun argument(param: Parameter): JavaExpr
    fun setup(param: Parameter, code: CallSetup) {}
}

internal interface ReturnTransform {
    val forceNullable: Boolean get() = false
    fun type(original: String): String
    fun parameters(): List<JavaParameter> = emptyList()
    fun emit(body: JavaBlock, length: JavaExpr?)
}

/** Statements in execution order around a native call. Empty lists share their backing storage. */
internal class CallSetup {
    val before = ArrayList<JavaStatement>(0)
    val stack = ArrayList<JavaStatement>(0)
    val after = ArrayList<JavaStatement>(0)
    val cleanup = ArrayList<JavaStatement>(0)
}

internal val Parameter.checkName get() = if (has<Nullable>()) "checkSafe" else "check"
internal fun Parameter.memAddress(safe: Boolean = has(nullable)) = MEMORY.call(if (safe) "memAddressSafe" else "memAddress", ref)
internal fun Parameter.remaining() = if (has(nullable)) CHECKS.call("remainingSafe", ref) else ref.call("remaining")

internal class AutoSizeTransform(
    private val bufferParam: Parameter,
    private val relaxedCast: Boolean,
    private val bufferMapping: PointerMapping = PointerMapping.DATA_BYTE,
    private val applyFactor: Boolean = true
) : ParameterTransform {
    override fun argument(param: Parameter): JavaExpr {
        val type = param.nativeType
        val factor = if (applyFactor) param.get<AutoSize>().factor else null
        val shift = bufferMapping.isMultiByte
        val wide = type.isPointer || type.mapping === PrimitiveMapping.LONG
        var size: JavaExpr = bufferParam.remaining()
        if (wide && (shift || factor != null))
            size = Ref("Integer").call("toUnsignedLong", size)

        if (shift) {
            size = scaledBytes(size, factor, wide, type.javaMethodType)
            if (wide) return size
        } else {
            if (factor != null) size = factor.scale(size)
            if (type is PointerType<*>) {
                return bufferParam.memAddress().binary("+", size)
            }
        }

        val bytes = (type.mapping as PrimitiveMapping).bytes
        return if (bytes < 4 || bytes > 4 && !relaxedCast && factor == null) size.cast(type.javaMethodType) else size
    }

    private fun scaledBytes(size: JavaExpr, factor: AutoSizeFactor?, wide: Boolean, type: String): JavaExpr {
        val byteShift = bufferMapping.javaByteShift
        if (factor == null) return size.binary("<<", byteShift)
        val f = factor.expression.toIntOrNull()
        val b = bufferMapping.byteShift
        if (f == null || b == null) {
            val shifted = (if (wide) size else size.cast("long")).binary("<<", byteShift)
            val scaled = factor.scale(shifted)
            return if (wide) scaled else scaled.cast(type)
        }

        // Combine the byte shift and the size factor into a single operation.
        if (factor.operator == "/") return size.binary("/", intLiteral(f / (1 shl b)))
        val shift = (if (factor.operator == ">>") f else -f) - b
        return when {
            shift < 0 -> size.binary("<<", intLiteral(-shift))
            shift > 0 -> size.binary(">>", intLiteral(shift))
            else -> size
        }
    }
}

internal class AutoSizeCharSequenceTransform(private val bufferParam: Parameter) : ParameterTransform {
    override fun argument(param: Parameter): JavaExpr {
        val length = Ref("${bufferParam.name}EncodedLength")
        val size = param.get<AutoSize>().factor?.scale(length) ?: length
        return when {
            param.nativeType is PointerType<*> -> Ref("${bufferParam.name}Encoded").binary("+", size)
            (param.nativeType.mapping as PrimitiveMapping).bytes < 4 -> size.cast(param.javaMethodType)
            else -> size
        }
    }
}

internal object RawPointerTransform : ParameterTransform {
    override val skipChecks = true
    override val nullableParameter = false
    override fun declare(param: Parameter) = listOf(JavaParameter("long", param.name))
    override fun argument(param: Parameter) = param.ref
}

internal class AutoTypeParamTransform(private val autoType: String) : ParameterTransform {
    override fun argument(param: Parameter) = Ref(autoType)
}

internal class AutoTypeTargetTransform(override val mapping: PointerMapping) : ParameterTransform {
    override fun declare(param: Parameter) = listOf(JavaParameter(mapping.javaMethodName, param.name))
    override fun argument(param: Parameter) = param.memAddress()
}

internal class ExpressionTransform(
    private val expression: JavaExpr,
    private val keptParameter: JavaParameter? = null
) : ParameterTransform {
    override val skipChecks = true
    override fun declare(param: Parameter) = listOfNotNull(keptParameter)
    override fun argument(param: Parameter) = expression
}

internal class CharSequenceTransform(private val nullTerminated: Boolean) : ParameterTransform {
    override fun declare(param: Parameter) = listOf(JavaParameter("CharSequence", param.name))
    override fun argument(param: Parameter) = Ref("${param.name}Encoded")
    override fun setup(param: Parameter, code: CallSetup) {
        val mapping = (param.nativeType as CharSequenceType).charMapping
        val encode = stackRef.call("n${mapping.charset}${if (param.has(nullable)) "Safe" else ""}", param.ref, booleanLiteral(nullTerminated))
        if (nullTerminated) code.stack.exec(encode) else code.stack.local("${param.name}EncodedLength", encode)
        val address = stackRef.call("getPointerAddress")
        code.stack.local(argument(param).name, if (param.has<Nullable>()) Conditional(param.ref.binary("==", nullRef), nullPointer, address) else address)
    }
}

internal class StringReturnTransform(private val mapping: CharMapping, private val nullable: Boolean) : ReturnTransform {
    override fun type(original: String) = "String"
    override fun emit(body: JavaBlock, length: JavaExpr?) {
        val decode = "mem${mapping.charset}${if (nullable) "Safe" else ""}"
        body.returns(if (length == null) MEMORY.call(decode, resultRef) else MEMORY.call(decode, resultRef, length))
    }
}

internal class PrimitiveValueReturnTransform(
    private val bufferType: PointerType<*>,
    private val paramName: String
) : ReturnTransform {
    override val forceNullable get() = bufferType.elementType is PointerType<*> && bufferType.elementType.elementType is StructType
    override fun type(original: String) = if (forceNullable) bufferType.elementType.javaMethodType else bufferType.mapping.primitive
    override fun emit(body: JavaBlock, length: JavaExpr?) {
        val value = Ref(paramName).call("get", zero)
        body.returns(when {
            forceNullable -> Ref(bufferType.elementType.javaMethodType).call("createSafe", value)
            bufferType.mapping === PointerMapping.DATA_BOOLEAN -> value.binary("!=", zero)
            else -> value
        })
    }
}

internal abstract class BufferTransform : ParameterTransform {
    override val skipChecks = true
    override fun argument(param: Parameter) = param.memAddress(safe = false)
}

internal object PrimitiveValueTransform : BufferTransform() {
    override fun setup(param: Parameter, code: CallSetup) {
        code.stack.local(param.name, stackRef.call("calloc${(param.nativeType.mapping as PointerMapping).mallocType}", one))
    }
}

internal class SingleValueTransform(
    private val paramType: String,
    private val elementType: String,
    private val newName: String
) : BufferTransform() {
    override val nullableParameter = false
    override fun elementCount(param: Parameter) = one
    override fun declare(param: Parameter) = listOf(JavaParameter(paramType, newName))
    override fun setup(param: Parameter, code: CallSetup) {
        code.stack.local(param.name, stackRef.call("${elementType}s", Ref(newName)))
    }
}

internal class SingleValueStructTransform(private val newName: String) : ParameterTransform {
    override val nullableParameter = false
    override fun declare(param: Parameter) = listOf(JavaParameter(param.javaMethodType, newName))
    override fun argument(param: Parameter) = Ref(newName).call("address")
}

internal class VectorValueTransform(
    private val paramType: PointerMapping,
    private val elementType: String,
    private val newName: String,
    private val size: Int
) : BufferTransform() {
    override fun declare(param: Parameter) = List(size) { JavaParameter(paramType.primitive, "$newName$it") }
    override fun setup(param: Parameter, code: CallSetup) {
        code.stack.local(param.name, Call("${elementType}s", List(size) { Ref("$newName$it") }, stackRef))
    }
}

// TODO: remove old_buffer in LWJGL 4
internal class MapPointerTransform(
    private val pointer: NativeType,
    private val useOldBuffer: Boolean,
    private val lengthParam: String? = null,
    private val addParam: Boolean = false
) : ReturnTransform {
    override fun type(original: String) = if (pointer.dereference is StructType) "$original.Buffer" else original
    override fun parameters() = buildList {
        if (addParam) add(JavaParameter("long", lengthParam!!))
        if (useOldBuffer) add(JavaParameter(JavaType("ByteBuffer", nullable = true), MAP_OLD))
    }

    override fun emit(body: JavaBlock, length: JavaExpr?) {
        val size = if (lengthParam == null) {
            body.local(MAP_LENGTH, requireNotNull(length))
            Ref(MAP_LENGTH)
        } else Ref(lengthParam).cast("int")

        body.returns(when {
            useOldBuffer -> API_UTIL.call("apiGetMappedBuffer", Ref(MAP_OLD), resultRef, size)
            pointer.dereference is StructType -> Ref(pointer.dereference.javaMethodType).call("createSafe", resultRef, size)
            else -> MEMORY.call("mem${pointer.javaMethodType}Safe", resultRef, size)
        })
    }
}

internal object BufferLengthTransform : BufferTransform() {
    override fun setup(param: Parameter, code: CallSetup) {
        code.stack.local(param.name, stackRef.call("ints", zero))
    }
}

internal val Parameter.bufferLength get() = if ((nativeType.mapping as PrimitiveMapping).bytes > 4) ref.cast("int") else ref

internal class StringAutoSizeTransform(private val size: Parameter, private val heap: Boolean) : BufferTransform() {
    override fun setup(param: Parameter, code: CallSetup) {
        val length = size.bufferLength
        if (heap) {
            code.before.local(param.name, MEMORY.call("memAlloc", length))
            code.cleanup.exec(MEMORY.call("memFree", param.ref))
        } else {
            val utf16 = (param.nativeType as CharSequenceType).charMapping == CharMapping.UTF16
            code.stack.local(param.name, stackRef.call("malloc", if (utf16) length.binary("<<", one) else length))
        }
    }
}

internal object BufferReplaceReturnTransform : BufferTransform() {
    override fun setup(param: Parameter, code: CallSetup) {
        code.stack.local(param.name, stackRef.call("pointers", nullPointer))
    }
}

internal class BufferAutoSizeReturnTransform(
    private val outParam: Parameter,
    private val lengthExpression: String
) : ReturnTransform {
    private val element = (outParam.nativeType as PointerType<*>).elementType
    override val forceNullable = true
    override fun type(original: String) = if (element.dereference is StructType) "${element.javaMethodType}.Buffer" else element.javaMethodType

    override fun emit(body: JavaBlock, length: JavaExpr?) {
        val address = outParam.ref.call("get", zero)
        val size = Raw(lengthExpression)
        body.returns(if (element.dereference is StructType)
            Ref(element.javaMethodType).call("createSafe", address, size)
        else
            MEMORY.call("mem${element.javaMethodType}Safe", address, size))
    }
}

internal class BufferReturnTransform(
    private val outParam: Parameter,
    private val lengthParam: String,
    private val charMapping: CharMapping? = null,
    private val includesNT: Boolean = false
) : ReturnTransform {
    override fun type(original: String) = if (charMapping == null) (outParam.nativeType.mapping as PointerMapping).javaMethodName else "String"

    override fun emit(body: JavaBlock, length: JavaExpr?) {
        val count = if (lengthParam == RESULT) resultRef else Ref(lengthParam).call("get", zero)
        val size = if (includesNT) count.binary("-", intLiteral(charMapping!!.bytes)) else count
        val buffer = outParam.ref
        when {
            charMapping != null -> body.returns(MEMORY.call("mem${charMapping.charset}", buffer, size))
            outParam.nativeType.mapping === PointerMapping.DATA_BYTE -> body.returns(MEMORY.call("memSlice", buffer, size))
            else -> {
                body.exec(buffer.call("limit", size))
                body.returns(buffer.call("slice"))
            }
        }
    }
}

internal class BufferReturnNTTransform(private val outParam: Parameter, private val maxLength: JavaExpr) : ReturnTransform {
    override fun type(original: String) = "String"
    override fun emit(body: JavaBlock, length: JavaExpr?) {
        val mapping = (outParam.nativeType as CharSequenceType).charMapping
        val buffer = MEMORY.call("memByteBufferNT${mapping.bytes}", outParam.memAddress(safe = false), maxLength)
        body.returns(MEMORY.call("mem${mapping.charset}", buffer))
    }
}

private fun Parameter.pointerArrayCall(suffix: String, multi: Boolean): JavaExpr {
    val array = get<PointerArray>()
    val value = if (multi) ref else Ref(array.singleName)
    if (array.elementType !is CharSequenceType) return API_UTIL.call("apiArray$suffix", stackRef, value)

    val encoder = SYSTEM.symbol("MemoryUtil").methodRef("mem${array.elementType.charMapping.charset}")
    return API_UTIL.call("apiArray$suffix", stackRef, encoder, value)
}

internal enum class PointerArrayTransform(private val suffix: String) : ParameterTransform {
    SINGLE(""), ARRAY("[]"), VARARG("...");

    private val multi get() = this != SINGLE
    override val skipChecks get() = !multi
    override fun checkName(param: Parameter) = "check"
    override fun elementCount(param: Parameter) = when {
        !multi -> one
        param has nullable -> CHECKS.call("lengthSafe", param.ref)
        else -> param.ref.field("length")
    }

    override fun declare(param: Parameter): List<JavaParameter> {
        val array = param.get<PointerArray>()
        val type = when {
            array.elementType.mapping === PointerMapping.OPAQUE_POINTER -> "long"
            array.elementType is CharSequenceType -> "CharSequence"
            else -> "ByteBuffer"
        }
        return listOf(JavaParameter("$type$suffix", if (multi) param.name else array.singleName))
    }

    override fun argument(param: Parameter) = Ref("${param.name}$POINTER_POSTFIX")

    override fun setup(param: Parameter, code: CallSetup) {
        val array = param.get<PointerArray>()
        val address = argument(param)
        if (array.lengthsParam == null)
            code.stack.local(address.name, param.pointerArrayCall("", multi))
        if (array.elementType is CharSequenceType)
            code.after.exec(API_UTIL.call("apiArrayFree", address, if (multi) param.ref.field("length") else one))
    }
}

internal class PointerArrayLengthsTransform(
    private val arrayParam: Parameter,
    private val multi: Boolean
) : ParameterTransform {
    override val skipChecks = true
    private val address = Ref("${arrayParam.name}$POINTER_POSTFIX")

    override fun argument(param: Parameter): JavaExpr {
        val intLengths = param.nativeType.mapping == PointerMapping.DATA_INT
        val offset = if (multi)
            arrayParam.ref.field("length").binary("<<", if (intLengths) intLiteral(2) else POINTER.symbol("POINTER_SHIFT"))
        else if (intLengths) intLiteral(4) else POINTER.symbol("POINTER_SIZE")
        return address.binary("-", offset)
    }

    override fun setup(param: Parameter, code: CallSetup) {
        val suffix = (param.nativeType.mapping as PointerMapping).box[0].lowercaseChar().toString()
        code.stack.local(address.name, arrayParam.pointerArrayCall(suffix, multi))
    }
}
