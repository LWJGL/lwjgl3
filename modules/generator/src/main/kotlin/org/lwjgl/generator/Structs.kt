/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaExpr.*
import org.lwjgl.generator.JavaImport.*
import java.io.*

private const val STRUCT = "struct"

private val KEYWORDS = JAVA_KEYWORDS + setOf(
    // Object
    "equals", "getClass", "hashCode", "notify", "notifyAll", "toString", "wait",
    // Pointer
    "address",
    // AutoCloseable
    "close",
    // NativeResource
    "free",
    // Struct
    "create", "calloc", "isNull", "malloc", "sizeof"
)

private val BUFFER_KEYWORDS = setOf(
    // Iterable
    "iterator", "forEach", "spliterator",
    // CustomBuffer
    "address0", "capacity", "clear", "compact", "duplicate", "flip", "hasRemaining", "limit", "mark", "position", "remaining", "reset", "rewind",
    "slice",
    // StructBuffer
    "apply", "get", "parallelStream", "put", "stream"
)

private val LINE_END_PATTERN = "\n(?!$)".toRegex()
private val MEMBER_NAME_PATTERN = Regex("\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*")

open class StructMember(
    val nativeType: DataType,
    val name: String,
    val bits: Int
) : ModifierTarget<StructMemberModifier>() {

    override fun validate(modifier: StructMemberModifier) = modifier.validate(this)

    internal var getter: String? = null
    fun getter(expression: String): StructMember {
        this.getter = expression
        return this
    }

    internal var setter: String? = null
    fun setter(expression: String): StructMember {
        this.setter = expression
        return this
    }

    fun copyAccessors(member: StructMember): StructMember {
        this.getter = member.getter
        this.setter = member.setter
        return this
    }

    internal val offsetField
        get() = name.uppercase()

    internal fun offsetField(parentField: String): String {
        return if (parentField.isEmpty())
            offsetField
        else
            "${parentField}_$offsetField"
    }

    /** hidden if false, contributes to layout only */
    internal var public = true
    fun private(): StructMember {
        public = false
        return this
    }

    /** private + hidden from struct layout javadoc */
    internal var virtual = false
    fun virtual(): StructMember {
        virtual = true
        return private()
    }

    /** mutable if true, even if the parent struct is not mutable */
    internal var mutable = false
    fun mutable(): StructMember {
        mutable = true
        return this
    }

    internal open fun copy() = StructMember(nativeType, name, bits)
}

open class StructMemberArray(
    val arrayType: CArrayType<*>,
    name: String,
    /** Number of pointer elements that must not be null. */
    val validSize: String
) : StructMember(arrayType.elementType, name, -1) {
    val size: String get() = arrayType.size
    val primitiveMapping get() = nativeType.let {
        if (it is PointerType<*>) PrimitiveMapping.POINTER else it.mapping as PrimitiveMapping
    }

    override fun copy() = StructMemberArray(arrayType, name, validSize)
}

private class StructMemberPadding(arrayType: CArrayType<*>, val condition: String?) : StructMemberArray(arrayType, ANONYMOUS, arrayType.size)
{
    init {
        public = false
    }

    override fun copy(): StructMemberPadding = StructMemberPadding(arrayType, condition)
}

private enum class AccessMode(val indent: String) {
    STATIC(t),
    INSTANCE(t),
    FLYWEIGHT("$t$t");
}

class Struct(
    module: Module,
    className: String,
    /** The native struct name. May be different than className. */
    val nativeName: String,
    internal val union: Boolean,
    /** when false, setters methods will not be generated. */
    private val mutable: Boolean,
    /** if specified, this struct aliases it. */
    internal val alias: Struct?,
    /** if specified, this struct is a subtype of it. */
    internal val parentStruct: Struct?,
    /** when true, a nested StructBuffer subclass will be generated as well. */
    private val generateBuffer: Boolean
) : GeneratorTarget(module, className) {

    companion object {
        private val bufferMethodMap = mapOf(
            "boolean" to "Byte",

            "byte" to "Byte",
            "char" to "Char",
            "short" to "Short",
            "int" to "Int",
            "long" to "Long",

            "float" to "Float",
            "double" to "Double"
        )

        private const val BUFFER_CAPACITY_PARAM = "capacity"

        private val STRUCT_PARAM = JavaParameter("long", STRUCT)
        private val INDEX_PARAM = JavaParameter("int", "index")
        private val CAPACITY_PARAM = JavaParameter("int", BUFFER_CAPACITY_PARAM)
        private val VALUE = Ref("value")
        private val STRUCT_ADDRESS = Call("address", emptyList())
    }

    /* Output parameter or function result by value */
    private var usageOutput = false
    /* Input parameter */
    private var usageInput = false
    /* Function result by reference */
    private var usageResultPointer = false

    private var static: String? = null
    private var pack: String? = null
    // TODO: add alignas support to non-struct members if necessary
    private var alignas: String? = null

    private val customMethods = ArrayList<String>()
    private val customMethodsBuffer = ArrayList<String>()

    internal val members = ArrayList<StructMember>()

    internal fun init(setup: (Struct.() -> Unit)? = null): StructType {
        if (setup != null) {
            this.setup()
            Generator.register(this)
        }
        return nativeType
    }

    internal fun copy(className: String, nativeName: String = className): Struct {
        val copy = Struct(
            module,
            className,
            nativeName,
            union,
            mutable,
            alias,
            parentStruct,
            generateBuffer
        )

        copy.static = static
        copy.alignas = alignas
        copy.pack = pack

        //copy.usageInput = usageInput
        //copy.usageOutput = usageOutput
        //copy.usageResultPointer = usageResultPointer

        copy.customMethods.addAll(customMethods)
        copy.customMethodsBuffer.addAll(customMethodsBuffer)

        copy.members.addAll(members)
        if (this in FFMStruct) FFMStruct.register(copy)

        return copy
    }

    val nativeType get() = StructType(this)

    fun setUsageOutput() {
        usageOutput = true
        this.members.forEach {
            if (it.nativeType is PointerType<*> && it.nativeType.elementType is StructType) {
                it.nativeType.elementType.definition.setUsageOutput()
            }
        }
    }

    fun setUsageInput() {
        usageInput = true
    }

    fun setUsageResultPointer() {
        usageResultPointer = true
    }

    fun static(expression: String) {
        static = expression
    }

    fun pack(expression: String) {
        pack = expression
    }
    fun pack(alignment: Int) {
        pack = alignment.toString()
    }

    fun alignas(expression: String) {
        alignas = expression
    }
    fun alignas(alignment: Int) {
        alignas = alignment.toString()
    }

    private val visibleMembers
        get() = members.asSequence().filter { it !is StructMemberPadding }

    private val publicMembers
        get() = members.asSequence().filter { it.public }

    private fun mutableMembers(members: Sequence<StructMember> = publicMembers): Sequence<StructMember> = members.let {
        if (mutable) it else it.filter { member -> member.mutable }
    }

    private val settableMembers: Sequence<StructMember> by lazy(LazyThreadSafetyMode.NONE) {
        val mutableMembers = mutableMembers()
        mutableMembers.filter { !it.has<AutoSizeMember> { !keepSetter(mutableMembers) } }
    }

    private fun hasMutableMembers(members: Sequence<StructMember> = publicMembers) = this.members.isNotEmpty() && (mutable || mutableMembers(members).any())

    operator fun get(name: String): StructMember = members.asSequence().first { it.name == name }

    fun StructMember.replace(old: StructMember): StructMember {
        members.remove(this)
        members[members.indexOf(old)] = this
        return this
    }

    infix fun StructType.copy(member: String) = add(definition[member].copy())
    private fun add(member: StructMember): StructMember {
        members.add(member)
        return member
    }

    // Plain struct member
    operator fun DataType.invoke(name: String) = add(StructMember(this, name, -1))
    // Array struct member
    operator fun CArrayType<*>.invoke(name: String, validSize: String = this.size) = add(StructMemberArray(this, name, validSize))

    // Plain struct member
    //operator fun DataType.invoke(name: String) = add(StructMember(this, name, -1))
    // Array struct member
    //operator fun CArrayType<*>.invoke(name: String, validSize: String = this.size) = add(StructMemberArray(this, name, validSize))

    // Bitfield struct member
    operator fun PrimitiveType.invoke(name: String, bits: Int) = add(StructMember(this, name, bits))

    private fun Int.toHexMask() = Integer.toHexString(this)
        .uppercase()
        .padStart(8, '0')
        .let {
            "0x${it.substring(0, 2)}_${it.substring(2, 4)}_${it.substring(4, 6)}_${it.substring(6, 8)}"
        }
    private fun String.cast(cast: String) = if (cast.isEmpty()) this else "$cast($this)"
    fun StructMember.bitfield(bitfield: Int, bitmask: Int, cast: String): StructMember {
        if (bits != bitmask.countOneBits()) {
            this.error("The number of bits set in the specified bitmask (${bitmask.countOneBits()}) does not match the struct member bits ($bits)")
        }

        val mask = bitmask.toHexMask()
        val maskInv = bitmask.inv().toHexMask()

        val shift = bitmask.countTrailingZeroBits()
        if (shift == 0) {
            this.getter("nbitfield$bitfield(struct) & $mask".cast(cast))
            this.setter("nbitfield$bitfield(struct, ${"(nbitfield$bitfield(struct) & $maskInv) | (value & $mask)".cast(cast)})")
        } else if (bits + shift == Int.SIZE_BITS) {
            this.getter("nbitfield$bitfield(struct) >>> $shift".cast(cast))
            this.setter("nbitfield$bitfield(struct, ${"(value << $shift) | (nbitfield$bitfield(struct) & $maskInv)".cast(cast)})")
        } else {
            this.getter("(nbitfield$bitfield(struct) & $mask) >>> $shift".cast(cast))
            this.setter("nbitfield$bitfield(struct, ${"((value << $shift) & $mask) | (nbitfield$bitfield(struct) & $maskInv)".cast(cast)})")
        }

        return this
    }

    // Converts a plain member to an array member
    operator fun StructMember.get(size: Int, validSize: Int = size) = this[size.toString(), validSize.toString()]
    operator fun StructMember.get(size: String, validSize: String = size): StructMemberArray {
        this@Struct.members.remove(this)

        val nativeType = if (isNestedStructDefinition) {
            (this.nativeType as StructType)
                .definition.copy(
                    className = this.name,
                    nativeName = ANONYMOUS
                )
                .nativeType
        } else
            this.nativeType

        return StructMemberArray(nativeType[size], name, validSize)
            .let {
                add(it)
                it
            }
    }
    // Converts an N-dimensional array to an (N+1)-dimensional array.
    operator fun StructMemberArray.get(size: Int, validSize: Int = size) = this[size.toString(), validSize.toString()]
    operator fun StructMemberArray.get(size: String, validSize: String): StructMemberArray {
        this@Struct.members.remove(this)
        return StructMemberArray(arrayType[size], name, "${this.validSize} * $validSize")
            .let {
                add(it)
                it
            }
    }

    fun padding(size: Int, condition: String? = null) = padding(size.toString(), condition)
    fun padding(size: String, condition: String? = null) = add(StructMemberPadding(char[size], condition))

    fun PrimitiveType.padding(size: Int, condition: String? = null) = this.padding(size.toString(), condition)
    fun PrimitiveType.padding(size: String, condition: String? = null) = add(StructMemberPadding(this[size], condition))

    /** Anonymous nested member struct definition. */
    fun struct(
        mutable: Boolean = this.mutable,
        alias: StructType? = null,
        parentStruct: StructType? = null,
        skipBuffer: Boolean = false,
        setup: Struct.() -> Unit
    ): StructMember {
        val struct = Struct(module, ANONYMOUS, ANONYMOUS, false, mutable, alias?.definition, parentStruct?.definition, !skipBuffer)
        struct.setup()
        return StructType(struct).invoke(ANONYMOUS)
    }

    /** Anonymous nested member union definition. */
    fun union(
        mutable: Boolean = this.mutable,
        alias: StructType? = null,
        parentStruct: StructType? = null,
        skipBuffer: Boolean = false,
        setup: Struct.() -> Unit
    ): StructMember {
        val struct = Struct(module, ANONYMOUS, ANONYMOUS, true, mutable, alias?.definition, parentStruct?.definition, !skipBuffer)
        struct.setup()
        return StructType(struct).invoke(ANONYMOUS)
    }

    /** Named nested struct/union. */
    operator fun StructMember.invoke(name: String): StructMember {
        this@Struct.members.remove(this)
        return this.nativeType.invoke(name)
    }

    fun customMethod(method: String) {
        customMethods.add(method.trim())
    }

    fun customMethodBuffer(method: String) {
        customMethodsBuffer.add(method.trim())
    }

    private fun PrintWriter.printCustomMethods(customMethods: ArrayList<String>, static: Boolean, indent: String = t) {
        customMethods
            .filter { it.startsWith("static {") == static }
            .forEach {
                println("\n$indent$it")
            }
    }

    /** A pointer-to-struct member points to an array of structs, rather than a single struct. */
    private val StructMember.isStructBuffer
        get() = getReferenceMember<AutoSizeMember>(this.name) != null || this.has<Unsafe>()

    /** The nested struct's members are embedded in the parent struct. */
    private val StructMember.isNestedStruct
        get() = nativeType is StructType && this !is StructMemberArray

    /** The nested struct is not defined elsewhere, it's part of the parent struct's definition. */
    private val StructMember.isNestedStructDefinition
        get() = isNestedStruct && (nativeType as StructType).name === ANONYMOUS

    private val StructMember.nestedMembers
        get() = (nativeType as StructType).definition.visibleMembers

    private val containsUnion: Boolean get() = union || members.any {
        it.isNestedStruct && (it.nativeType as StructType).let { type -> type.name === ANONYMOUS && type.definition.containsUnion }
    }

    private fun StructMember.field(parentMember: String) = if (parentMember.isEmpty())
        if (KEYWORDS.contains(name) || (generateBuffer && BUFFER_KEYWORDS.contains(name))) "$name\$" else name
    else
        "${parentMember}_$name"

    private fun StructMember.fieldName(parentMember: String) = if (parentMember.isEmpty())
        name
    else
        "$parentMember.$name"

    // Other bindings may need to know whether a validator exists before this struct is emitted.
    internal val validations: List<JavaStatement> by lazy(LazyThreadSafetyMode.PUBLICATION) {
        if (union) emptyList() else buildList {
            val declared = HashSet<String>()
            val struct = Ref(STRUCT)
            fun StructMember.offset() = struct.binary("+", Ref("$className.$offsetField"))
            fun StructMember.pointer() = MEMORY.call("memGetAddress", offset())
            fun StructMember.count() = Call("n$name", listOf(struct))
            fun declareCount(member: StructMember) {
                if (declared.add(member.name)) local(member.name, member.count(), member.nativeType.javaMethodType)
            }

            fun JavaBlock.validate(member: StructMember, hasPointer: Boolean = false) {
                if (!member.nativeType.hasStructValidation) {
                    exec(CHECKS.call("check", member.pointer()))
                    return
                }

                val pointer = Ref(member.name)
                val type = Ref(member.nativeType.javaMethodType)
                val count = getReferenceMember<AutoSizeMember>(member.name)
                if (count != null) declareCount(count)

                if (!hasPointer) {
                    if (member is StructMemberArray) {
                        local(member.name, member.offset())
                    } else {
                        local(member.name, member.pointer())
                        exec(CHECKS.call("check", pointer))
                    }
                }
                when {
                    member is StructMemberArray -> {
                        val elements = buildList {
                            if (member.nativeType is PointerType<*>) {
                                val address = MEMORY.call("memGetAddress", pointer)
                                val check = CHECKS.call("check", address)
                                if (member.validSize == member.size) {
                                    exec(check)
                                } else {
                                    ifThenElse(Ref("i").binary("<", Raw(member.validSize)),
                                        then = { exec(check) },
                                        otherwise = { ifThen(address.binary("==", nullPointer)) { add(JavaStatement.Break) } }
                                    )
                                }
                            }
                            exec(type.call("validate", pointer))
                            add(JavaStatement.Assign(pointer, POINTER.symbol("POINTER_SIZE"), "+="))
                        }
                        add(JavaStatement.ForRange("i", count?.let { Ref(it.name) } ?: Raw(member.size), elements))
                    }
                    count != null -> exec(Call("validate", listOf(pointer, Ref(count.name), type.field("SIZEOF"), type.methodRef("validate"))))
                    else -> exec(type.call("validate", pointer))
                }
            }

            for (member in mutableMembers()) {
                val type = member.nativeType
                if (member.has<AutoSizeMember>()) {
                    val autoSize = member.get<AutoSizeMember>()
                    val refs = autoSize.members(mutableMembers())
                    if (autoSize.atLeastOne) {
                        declareCount(member)
                        val missing = refs.map { it.pointer().binary("==", nullPointer) }.reduce { a, b -> a.binary("&&", b) }
                        val count = Ref(member.name)
                        val invalid = if (autoSize.optional) count.binary("!=", zero).binary("&&", missing)
                            else count.binary("==", zero).binary("||", missing)
                        val message = "At least one of ${refs.joinToString { it.name }} must not be null"
                        ifThen(invalid) { add(JavaStatement.Throw("NullPointerException", message)) }
                    } else if (autoSize.optional) {
                        val checks = buildList {
                            for (ref in refs) if (!ref.has(nullable)) validate(ref)
                        }
                        if (checks.isNotEmpty()) {
                            val count = if (member.name in declared) Ref(member.name) else member.count()
                            add(JavaStatement.If(count.binary("!=", zero), checks))
                        }
                    } else if (refs.any { it.nativeType.hasStructValidation }) {
                        declareCount(member)
                    }
                } else if (type is StructType && type.definition.validations.isNotEmpty()) {
                    if (member is StructMemberArray) validate(member)
                    else exec(Ref(type.javaMethodType).call("validate", member.offset()))
                } else if (type is PointerType<*> && getReferenceMember<AutoSizeMember>(member.name)?.get<AutoSizeMember>()?.optional != true) {
                    if (!member.has(nullable)) {
                        validate(member)
                    } else if (type.hasStructValidation) {
                        local(member.name, member.pointer())
                        val condition = Ref(member.name).binary("!=", nullPointer)
                        ifThen(condition) { validate(member, hasPointer = true) }
                    }
                }
            }
        }
    }

    /** Returns a member that has the specified ReferenceModifier with the specified reference. Returns null if no such parameter exists. */
    private inline fun <reified T> getReferenceMember(reference: String) where T : StructMemberModifier, T : ReferenceModifier = members.firstOrNull {
        it.has<T>(reference)
    } // Assumes at most 1 parameter will be found that references the specified parameter

    private fun getAutoSizeExpression(reference: String): JavaExpr? {
        var size: JavaExpr? = null
        for (member in members) {
            if (member.has<AutoSizeMember>(reference)) {
                val count = member.autoSize
                size = size?.binary("*", count) ?: count
            }
        }
        return size
    }

    /** Check templates may refer to other members by name, e.g. "pitch * h". */
    private fun StructMember.getCheckExpression(): JavaExpr? {
        if (!has<Check>()) return null
        return get<Check>().expression.substitute(MEMBER_NAME_PATTERN) { name ->
            members.singleOrNull { it.name == name }?.autoSize
        }
    }

    private fun PrintWriter.printDocumentation() {
        val builder = StringBuilder()

        val members = members.filter { it !is StructMemberPadding }
        if (members.isNotEmpty()) {
            builder.append(codeBlock(printStructLayout()))
        }

        if (builder.isNotEmpty())
            println(processDocumentation(builder.toString()).toJavaDoc(indentation = ""))
    }

    private val nativeNameQualified get() = (if (union) "union " else "struct ").let { type ->
        when {
            nativeName.startsWith(type) -> nativeName
            nativeName === ANONYMOUS    -> type.substring(0, type.length - 1)
            else                        -> "$type$nativeName"
        }
    }

    private fun printStructLayout(indentation: String = "", parent: String = "", parentGetter: String = ""): String {
        val memberIndentation = "$indentation    "
        return """$nativeNameQualified {
${members.asSequence()
        .filter { !it.virtual }
        .joinToString(";\n$memberIndentation", prefix = memberIndentation, postfix = ";") { member ->
            if (member.isNestedStructDefinition || (member is StructMemberArray && member.nativeType is StructType && member.nativeType.name === ANONYMOUS)) {
                val struct = (member.nativeType as StructType).definition
                val qualifiedClass = if (member.name === ANONYMOUS || struct.className === ANONYMOUS) {
                    parent
                } else {
                    if (parent.isEmpty()) struct.className else "$parent.${struct.className}"
                }
                "${struct.printStructLayout(
                    memberIndentation, 
                    qualifiedClass, 
                    if (member.name === ANONYMOUS || (member is StructMemberArray && member.nativeType.name === ANONYMOUS)) parentGetter else member.field(parentGetter)
                )}${if (member.name === ANONYMOUS) "" else " ${member.name.let {
                    if (member is StructMemberArray)
                        "{@link $qualifiedClass $it}${member.arrayType.def}"
                    else
                        it
                }}"}"
            } else {
                val anonymous = member.name === ANONYMOUS || (member.nativeType is FunctionType && member.nativeType.name.contains("(*)"))
                member.nativeType
                    .let {
                        when {
                            it is FunctionType && anonymous -> it.function.getSignature(member.name)
                            else                            -> it.name
                        }
                    }
                    .let {
                        var elementType: NativeType = member.nativeType
                        while (true) {
                            if (elementType !is PointerType<*> || elementType.elementType is OpaqueType) {
                                break
                            }

                            elementType = elementType.elementType
                        }
                        when (elementType) {
                            is FunctionType if anonymous   -> it.replace(
                                "(*${member.name})",
                                "(*{@link ${elementType.javaMethodType} ${member.name}})"
                            )
                            is StructType, is FunctionType -> it.replace(
                                elementType.name, "{@link ${elementType.javaMethodType} ${elementType.name.let { name ->
                                    if (name.endsWith(" const")) {
                                        "${name.substring(0, name.length - 6)}} const"
                                    } else {
                                        "$name}"
                                    }
                                }}")
                            else                           -> it
                        }
                    }
                    .let {
                        if (anonymous) 
                            it
                        else
                            "$it ${member.name}"
                    }
                    .let {
                        if (member.bits != -1)
                            "$it : ${member.bits}"
                        else if (member is StructMemberArray)
                            "$it${member.arrayType.def}"
                        else
                            it
                    }
            }
        }}
$indentation}"""
    }

    private fun StructMember.error(msg: String): Nothing {
        throw IllegalArgumentException("$msg [${this@Struct.className}, member: $name]")
    }

    private fun generateBitfields() {
        var bitfieldIndex = 0
        var m = 0
        while (m < members.size) {
            val ref = members[m]
            if (ref.bits == -1) {
                m++
                continue
            }

            // skip custom bitfields (e.g. Yoga's <Bitfield.h>)
            if (0 < m && members[m - 1].virtual) {
                var bitsLeft = (members[m - 1].nativeType.mapping as PrimitiveMapping).bytes * 8
                while (0 < bitsLeft && m < members.size && members[m].bits != -1) {
                    bitsLeft -= members[m++].bits
                }
                continue
            }

            val typeMapping = (ref.nativeType as PrimitiveType).mapping
            val cast = if (typeMapping.bytes == 1)
                "(byte)"
            else if (typeMapping.bytes == 2)
                "(short)"
            else
                ""

            val bitsTotal = typeMapping.bytes * 8
            var bitsConsumed = 0

            var i = m
            while (bitsConsumed < bitsTotal && i < members.size) {
                val member = members[i]
                if (bitsTotal < member.bits) {
                    member.error("width of bit-field (${member.bits} bits) exceeds the width of its type (${bitsTotal} bits)")
                }
                if (member.bits == -1 || (member.nativeType as PrimitiveType).mapping !== typeMapping || (bitsTotal - bitsConsumed) < member.bits) {
                    break
                }

                val getter = member.getter
                member.bitfield(bitfieldIndex, ((-1 ushr (32 - bitsTotal)) ushr (bitsTotal - member.bits)) shl bitsConsumed, cast)
                if (getter != null) {
                    val newGetter = member.getter
                    check(getter == newGetter) { "$getter - $newGetter" }
                }

                bitsConsumed += member.bits
                i++
            }

            members.add(m, StructMember(ref.nativeType, "bitfield${bitfieldIndex++}", -1).virtual())
            m = i + 1
        }
    }

    private fun validate(mallocable: Boolean) {
        if (mallocable) {
            members.forEach {
                if (it.nativeType is PointerType<*> && it.nativeType.elementType is StructType)
                    it.nativeType.elementType.definition.setUsageInput()
            }
        }

        members.filter { it.has<AutoSizeMember>() }.forEach {
            val autoSize = it.get<AutoSizeMember>()

            autoSize.references.forEach { reference ->
                val bufferParam = members.firstOrNull { member -> member.name == reference }
                if (bufferParam == null)
                    it.error("Reference does not exist: AutoSize($reference)")
                else {
                    if (bufferParam !is StructMemberArray) {
                        if (bufferParam.nativeType !is PointerType<*>)
                            it.error("Reference must be a pointer type: AutoSize($reference)")

                        if (!bufferParam.nativeType.isPointerData)
                            it.error("Reference must not be a opaque pointer: AutoSize($reference)")
                    } else if (autoSize.optional || autoSize.atLeastOne)
                        it.error("Optional cannot be used with array references: AutoSize($reference)")

                    if (autoSize.atLeastOne && !bufferParam.has(nullable))
                        it.error("The \"atLeastOne\" option requires references to be nullable: AutoSize($reference)")
                }
            }
        }
    }

    internal fun generateFFMLayout(writer: PrintWriter, indent: String): Unit = with(writer) {
        require(members.none { it.bits != -1 }) {
            "Cannot model the bit-fields of $packageName.$className for a by-value FFM call"
        }
        require(pack == null || members.none { it.nativeType is StructType }) {
            "Packed nested groups require explicit member alignment and padding in the FFM layout of $packageName.$className"
        }
        pack?.let { print("\n$indent.pack($it)") }
        alignas?.let { print("\n$indent.alignas($it)") }
        members.forEach {
            if (it is StructMemberPadding) {
                val bytes = (it.arrayType.elementType as PrimitiveType).mapping.bytesExpression
                print("\n$indent.padding(${if (it.condition == null) "" else "${it.condition} ? "}($bytes) * (${it.size})${if (it.condition == null) "" else " : 0"})")
            } else if (it.nativeType is StructType && it.nativeType.definition.className === ANONYMOUS) {
                val nested = it.nativeType.definition
                print("\n$indent.anonymous(ffm${if (nested.union) "Union" else "Struct"}()")
                nested.generateFFMLayout(this, "$indent$t")
                print("\n$indent$t.build())")
            } else {
                val mapping = it.nativeType.ffmMapping(packageName)
                print("\n$indent.m(\"${it.name}\", $mapping")
                if (it is StructMemberArray) {
                    pack?.let { alignment -> print(".withByteAlignment(Math.min($alignment, $mapping.layout().byteAlignment()))") }
                    print(".array(${it.size})")
                }
                print(")")
            }
        }
    }

    override val baseImports = listOf(NULLABLE, NIO, MEMORY)

    override fun JavaWriter.generateJava() {
        generateJava(nested = false)
    }

    private fun JavaWriter.generateJava(nested: Boolean) {
        if (alias != null) {
            usageInput = usageInput or alias.usageInput
            usageOutput = usageOutput or alias.usageOutput
            usageResultPointer = usageResultPointer or alias.usageResultPointer
        }

        generateBitfields()

        val mallocable = mutableMembers().any() || usageOutput || (usageInput && !usageResultPointer)
        validate(mallocable)

        check(alias != null || members.isNotEmpty()) {
            "Cannot model the layout of struct without members: ${module.packageKotlin}.$className"
        }
        if (preamble.hasNativeDirectives) {
            kotlin.io.println("${t}Unnecessary native directives in struct: ${module.packageKotlin}.$className")
        }

        if (nested) println()
        printDocumentation()
        if (className != nativeName) {
            println("@NativeType(\"$nativeNameQualified\")", SYSTEM)
        }
        print("${access.modifier}${if (nested) "static " else ""}class $className extends ")
        print(alias?.className ?: "Struct<$className>${if (mallocable) " implements NativeResource" else ""}")
        println(" {")

        if (alias == null) {
            imports.add(SYSTEM_STRUCT)
            print("""
    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;
"""
            )

            val visibleMembersExceptBitfields = visibleMembers.filter { it.bits == -1 }
            if (visibleMembersExceptBitfields.any()) {
                print(
                    """
    /** The struct member offsets. */
    public static final int
"""
                )
                generateOffsetFields(visibleMembersExceptBitfields)
                println(";")
            }

            print(
                """
    static {"""
            )

            // --------------------------------------------------
            // When a function-pointer or nested-struct member is always set to NULL, its corresponding class may never be initialized.
            // This creates an interesting way for EA to fail:
            //   * The member setter always sees null as input -> class not initialized
            //   * The member setter is never inlined because of "unloaded signature classes" (HotSpot: callee_method->has_unloaded_classes_in_signature())
            //   * Because the member setter is not inlined, the struct instance escapes by-definition.
            //   * The struct instance cannot be scalar replaced.
            //
            // Example: VkCommandBufferBeginInfo::pInheritanceInfo
            // Workaround: eagerly initialize member classes when the struct class is initialized.
            val classInitSet = HashSet<NativeType>()
            for (member in visibleMembers) {
                if (classInitSet.contains(member.nativeType)) {
                    continue
                }
                if (member.nativeType is StructType && member.nativeType.name != ANONYMOUS) {
                    print("\n$t$t${member.nativeType.javaMethodType}.createSafe(NULL);")
                    classInitSet.add(member.nativeType)
                } else if (member.nativeType is FunctionType) {
                    print("\n$t${t}java.util.Objects.requireNonNull(${member.nativeType.javaMethodType}.$);")
                    classInitSet.add(member.nativeType)
                }
            }
            if (classInitSet.isNotEmpty()) {
                println()
            }
            // --------------------------------------------------

            if (static != null)
                print(
                    """
        $static
"""
                )

            // Member offset initialization

            print(
                """
        var layout = """
            )
            generateLayout(this@Struct)
            print(
                """;

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

"""
            )
            generateOffsetInit(members)

            println("$t}")
        }

        printCustomMethods(customMethods, static = true)

        if (this@Struct in FFMStruct)
            FFMStruct.generate(this, this@Struct)

        print("""
    protected $className(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected $className create(long address, @Nullable ByteBuffer container) {
        return new $className(address, container);
    }

    /**
     * Creates a {@code $className} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    ${access.modifier}$className(ByteBuffer container) {
        ${if (alias == null) "__checkContainer(container, SIZEOF);\n$t${t}super(memAddress(container), container);" else "super(container);"}
    }
""")

        if (alias == null) {
            print("""
    @Override
    public int sizeof() { return SIZEOF; }
""")
        }

        var members = publicMembers
        if (members.any()) {
            if (alias == null) {
                println()
                generateAccessors(AccessMode.INSTANCE, members, setters = false)
            }

            if (hasMutableMembers()) {
                println()
                generateAccessors(AccessMode.INSTANCE, settableMembers, setters = true)

                if (settableMembers.singleOrNull() == null && !containsUnion)
                    generateMultiSetter(settableMembers)

                print("""
    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public $className set($className src) {
        memCopy(src.$ADDRESS, $ADDRESS, SIZEOF);
        return this;
    }
""")
            }
        }

        print("""
    // -----------------------------------
""")

        // Factory constructors
        if (mallocable) {
            imports.add(LWJGL)
            imports.add(SYSTEM)
            print("""
    /** Returns a new {@code $className} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static $className malloc() {
        return new $className(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code $className} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static $className calloc() {
        return new $className(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code $className} instance allocated with {@link BufferUtils}. */
    public static $className create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new $className(memAddress(container), container);
    }
""")
        }

        print("""
    /** Returns a new {@code $className} instance for the specified memory address. */
    public static $className create(long address) {
        return new $className(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable $className createSafe(long address) {
        return address == NULL ? null : new $className(address, null);
    }
""")
        val subtypes = Generator.structChildren[module]?.get(this@Struct.nativeName)
        subtypes?.forEach {
            print("""
    /** Upcasts the specified {@code ${it.className}} instance to {@code $className}. */
    public static $className create(${it.className} value) {
        return new $className(value.address(), __getContainer(value));
    }
""")
        }

        if (parentStruct != null) {
            print("""
    /** Downcasts the specified {@code ${parentStruct.className}} instance to {@code $className}. */
    public static $className create(${parentStruct.className} value) {
        return new $className(value.address(), __getContainer(value));
    }
""")
        }

        if (generateBuffer) {
            if (mallocable) {
                print("""
    /**
     * Returns a new {@link $className.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param $BUFFER_CAPACITY_PARAM the buffer capacity
     */
    public static $className.Buffer malloc(int $BUFFER_CAPACITY_PARAM) {
        return new Buffer(nmemAllocChecked(__checkMalloc($BUFFER_CAPACITY_PARAM, SIZEOF)), $BUFFER_CAPACITY_PARAM);
    }

    /**
     * Returns a new {@link $className.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param $BUFFER_CAPACITY_PARAM the buffer capacity
     */
    public static $className.Buffer calloc(int $BUFFER_CAPACITY_PARAM) {
        return new Buffer(nmemCallocChecked($BUFFER_CAPACITY_PARAM, SIZEOF), $BUFFER_CAPACITY_PARAM);
    }

    /**
     * Returns a new {@link $className.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param $BUFFER_CAPACITY_PARAM the buffer capacity
     */
    public static $className.Buffer create(int $BUFFER_CAPACITY_PARAM) {
        var container = __create($BUFFER_CAPACITY_PARAM, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, $BUFFER_CAPACITY_PARAM, $BUFFER_CAPACITY_PARAM);
    }
""")
            }

            print("""
    /**
     * Create a {@link $className.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param $BUFFER_CAPACITY_PARAM the buffer capacity
     */
    public static $className.Buffer create(long address, int $BUFFER_CAPACITY_PARAM) {
        return new Buffer(address, $BUFFER_CAPACITY_PARAM);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static $className.@Nullable Buffer createSafe(long address, int $BUFFER_CAPACITY_PARAM) {
        return address == NULL ? null : new Buffer(address, $BUFFER_CAPACITY_PARAM);
    }
""")
            subtypes?.forEach {
                print("""
    /** Upcasts the specified {@code ${it.className}.Buffer} instance to {@code $className.Buffer}. */
    public static $className.Buffer create(${it.className}.Buffer value) {
        return new $className.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }
""")
            }

            if (parentStruct != null) {
                print("""
    /** Downcasts the specified {@code ${parentStruct.className}.Buffer} instance to {@code $className.Buffer}. */
    public static $className.Buffer create(${parentStruct.className}.Buffer value) {
        return new $className.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }
""")
            }
        }

        if (mallocable) {
            print("""
    /**
     * Returns a new {@code $className} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static $className malloc(MemoryStack stack) {
        return new $className(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code $className} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static $className calloc(MemoryStack stack) {
        return new $className(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }
""")
            if (generateBuffer) {
                print("""
    /**
     * Returns a new {@link $className.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param $BUFFER_CAPACITY_PARAM the buffer capacity
     */
    public static $className.Buffer malloc(int $BUFFER_CAPACITY_PARAM, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, $BUFFER_CAPACITY_PARAM * SIZEOF), $BUFFER_CAPACITY_PARAM);
    }

    /**
     * Returns a new {@link $className.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param $BUFFER_CAPACITY_PARAM the buffer capacity
     */
    public static $className.Buffer calloc(int $BUFFER_CAPACITY_PARAM, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, $BUFFER_CAPACITY_PARAM, SIZEOF), $BUFFER_CAPACITY_PARAM);
    }
""")
            }
        }

        if (alias == null) {
            print("""
    // -----------------------------------
""")

            members = visibleMembers
            if (members.any()) {
                println()
                generateAccessors(AccessMode.STATIC, members, setters = false)

                if (hasMutableMembers(visibleMembers)) {
                    println()
                    generateAccessors(AccessMode.STATIC, mutableMembers(visibleMembers), setters = true)

                    if (Module.CHECKS && validations.isNotEmpty()) {
                        println(
                            """
    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param $STRUCT the struct to validate
     */""")
                        render(JavaMethod("validate", JavaType("void"), listOf(JavaParameter("long", STRUCT)), "public static ", validations))
                    }
                }
            }
        }

        printCustomMethods(customMethods, static = false)

        if (generateBuffer) {
            println("\n$t// -----------------------------------")

            print("""
    /** An array of {@link $className} structs. */
    public static class Buffer extends """)

            print(if (alias == null)
                "StructBuffer<$className, Buffer>${if (mallocable) " implements NativeResource" else ""}"
            else
                "${alias.className}.Buffer"
            )

            print(""" {

        private static final $className ELEMENT_FACTORY = $className.create(-1L);

        /**
         * Creates a new {@code $className.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link $className#SIZEOF}, and its mark will be undefined.</p>
         *
         * <p>The created buffer instance holds a strong reference to the container object.</p>
         */""")

            print(if (alias == null)
            """
        public Buffer(ByteBuffer container) {
            super(container, container.remaining() / SIZEOF);
        }"""
            else
            """
        public Buffer(ByteBuffer container) {
            super(container);
        }""")

            print("""

        public Buffer(long address, int cap) {
            super(address, null, -1, 0, cap, cap);
        }

        Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
            super(address, container, mark, pos, lim, cap);
        }

        @Override
        protected Buffer self() {
            return this;
        }

        @Override
        protected Buffer create(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
            return new Buffer(address, container, mark, position, limit, capacity);
        }

        @Override
        protected $className getElementFactory() {
            return ELEMENT_FACTORY;
        }
""")

            members = publicMembers
            if (members.any()) {
                if (alias == null) {
                    println()
                    generateAccessors(AccessMode.FLYWEIGHT, members, setters = false)
                }

                if (hasMutableMembers()) {
                    println()
                    generateAccessors(AccessMode.FLYWEIGHT, settableMembers, setters = true)
                }
            }

            printCustomMethods(customMethodsBuffer, static = false, indent = "$t$t")

            print("""
    }
""")
        }

        // Recursively output inner classes for array-of-anonymous-nested-struct members.
        this@Struct.members
            .filter { it is StructMemberArray && it.nativeType is StructType && it.nativeType.name === ANONYMOUS }
            .forEach { member ->
                (member.nativeType as StructType).definition.apply {
                    val writer = StringWriter(4 * 1024)
                    JavaWriter(writer, imports).use {
                        it.generateJava(nested = true)
                    }
                    println(writer.toString().replace(LINE_END_PATTERN, "\n    "))
                }
            }

        print("""
}""")
    }

    private fun PrintWriter.generateOffsetFields(
        members: Sequence<StructMember>,
        indentation: String = "$t$t",
        parentField: String = "",
        moreOverride: Boolean = false
    ) {
        members.forEachWithMore(moreOverride) { member, more ->
            if (member.name === ANONYMOUS && member.isNestedStruct) {
                generateOffsetFields(member.nestedMembers, indentation, parentField, more) // recursion
            } else {
                if (more)
                    println(",")

                val field = member.offsetField(parentField)

                print("$indentation$field")

                // Output nested field offsets
                if (member.isNestedStructDefinition)
                    generateOffsetFields(member.nestedMembers, "$indentation$t", field, true) // recursion
            }
        }
    }

    private fun PrintWriter.generateOffsetInit(
        members: List<StructMember>,
        indentation: String = "$t$t",
        parentField: String = "",
        offset: Int = 0
    ): Int {
        var index = offset
        members.forEach {
            if (it.name === ANONYMOUS && it.isNestedStruct) {
                index = generateOffsetInit((it.nativeType as StructType).definition.members, indentation, parentField, index + 1) // recursion
            } else if (it is StructMemberPadding) {
                index++
            } else if (it.bits == -1) {
                val field = it.offsetField(parentField)
                println("$indentation$field = layout.offsetof(${index++});")

                // Output nested fields
                if (it.isNestedStructDefinition)
                    index = generateOffsetInit((it.nativeType as StructType).definition.members, "$indentation$t", field, index) // recursion
            }
        }
        return index
    }

    private fun PrintWriter.generateLayout(
        struct: Struct,
        indentation: String = "$t$t",
        parentField: String = ""
    ) {
        println("__${if (struct.union) "union" else "struct"}(")
        if (pack != null || alignas != null) {
            println("$indentation$t${pack ?: "DEFAULT_PACK_ALIGNMENT"}, ${alignas ?: "DEFAULT_ALIGN_AS"},")
        }
        struct.members
            .filter { it.bits == -1 }
            .forEachWithMore { it, more ->
                val field = it.offsetField(parentField)

                if (more)
                    println(",")
                if (it is StructMemberPadding) {
                    val bytesPerElement = (it.arrayType.elementType as PrimitiveType).mapping.bytesExpression
                    print("$indentation${t}__padding(${if (bytesPerElement == "1") it.size else "${it.size}, $bytesPerElement"}, ${it.condition ?: "true"})")
                } else if (it.isNestedStructDefinition) {
                    print("$indentation$t")
                    generateLayout((it.nativeType as StructType).definition, "$indentation$t", field)
                } else {
                    val size: String
                    val alignment: String

                    if (it.nativeType is StructType) {
                        size = "${it.nativeType.javaMethodType}.SIZEOF"
                        alignment = "${it.nativeType.javaMethodType}.ALIGNOF${if (it.nativeType.definition.alignas != null) ", true" else ""}"
                    } else {
                        size = if (it.nativeType.isPointer)
                            "POINTER_SIZE"
                        else
                            (it.nativeType.mapping as PrimitiveMapping).bytesExpression
                        alignment = size
                    }

                    if (it is StructMemberArray)
                        print("$indentation${t}__array($size${if (size != alignment) ", $alignment" else ""}, ${it.size})")
                    else
                        print("$indentation${t}__member($size${if (size != alignment) ", $alignment" else ""})")
                }
            }
        print("\n$indentation)")
    }

    /** Flatten nested members once so the setter calls and parameters always agree. */
    private fun JavaWriter.generateMultiSetter(members: Sequence<StructMember>) {
        val fields = ArrayList<Pair<StructMember, String>>()
        fun collect(members: Sequence<StructMember>, parent: String) {
            for (member in members) {
                val name = member.field(parent)
                if (member.isNestedStructDefinition)
                    collect(member.nestedMembers, name)
                else
                    fields.add(member to name)
            }
        }
        collect(members, "")

        val params = fields.map { (member, name) -> JavaParameter(member.setterType(), name) }
        val body = buildList {
            for (param in params) exec(JavaExpr.Call(param.name, listOf(param.ref)))
            add(returnThis)
        }
        println("\n$t/** Initializes this struct with the specified values. */")
        if (alias != null) println("$t@Override")
        render(JavaMethod("set", JavaType(className), params, "public ", body), multiline = true)
    }

    private fun StructMember.setterType(): JavaType {
        val type = when {
            this is StructMemberArray -> when (nativeType) {
                is CharType -> "ByteBuffer"
                is StructType -> "${nativeType.javaMethodType}.Buffer"
                else -> primitiveMapping.toPointer.javaMethodName
            }
            nativeType is PointerType<*> && nativeType.elementType is StructType && isStructBuffer -> "${nativeType.javaMethodType}.Buffer"
            else -> nativeType.javaMethodType
        }
        val memberType = if (this is StructMemberArray) arrayType else nativeType
        return JavaType(type, memberType.isReference && isNullable && memberType !is CArrayType<*> && type != "long")
    }

    private fun getFieldOffset(
        m: StructMember,
        parentStruct: Struct?,
        parentField: String
    ) = if (parentStruct == null || parentField.isEmpty())
        "$className.${m.offsetField}"
    else if (parentStruct.className === ANONYMOUS)
        "${parentField}_${m.offsetField}"
    else
        throw IllegalStateException()

    private val StructMember.isNullable
        get() = has(nullable) ||
                getReferenceMember<AutoSizeMember>(name)?.get<AutoSizeMember>()?.optional == true ||
                (this is StructMemberArray && this.validSize < this.size)

    private val StructMember.autoSize: JavaExpr get() {
        val type = nativeType as IntegerType
        val count = Call("n$name", listOf(STRUCT_PARAM.ref))
        val value = when {
            type.unsigned && type.mapping.bytes == 1 -> Ref("Byte").call("toUnsignedInt", count)
            type.unsigned && type.mapping.bytes == 2 -> Ref("Short").call("toUnsignedInt", count)
            else -> count
        }
        val factor = if (has<AutoSizeMember>()) get<AutoSizeMember>().factor else null
        return when {
            factor != null -> factor.scale(value)
            type.mapping.bytes > 4 -> value.cast("int")
            else -> value
        }
    }

    /** All accessors use the same traversal and naming rules for anonymous structs and unions. */
    private fun JavaWriter.generateAccessors(
        mode: AccessMode,
        members: Sequence<StructMember>,
        setters: Boolean,
        parent: Struct? = null,
        parentName: String = "",
        parentField: String = ""
    ) {
        for (member in members) {
            val name = member.field(parentName)
            val field = if (mode == AccessMode.STATIC) getFieldOffset(member, parent, parentField) else member.fieldName(parentField)
            if (member.isNestedStructDefinition) {
                val anonymous = member.name === ANONYMOUS
                generateAccessors(mode, member.nestedMembers, setters, (member.nativeType as StructType).definition,
                    if (anonymous) parentName else name, if (anonymous) parentField else field)
                continue
            }

            val accessor = Accessor(this, mode, member, name, field)
            if (mode == AccessMode.STATIC) {
                if (setters) accessor.staticSetter() else accessor.staticGetter()
            } else {
                if (setters) accessor.setter() else accessor.getter()
            }
        }
    }

    private inner class Accessor(
        val writer: JavaWriter,
        val mode: AccessMode,
        val member: StructMember,
        val name: String,
        val field: String
    ) {
        private val type = member.nativeType
        private val indent get() = mode.indent
        private val owner get() = if (mode == AccessMode.INSTANCE) className else "$className.Buffer"
        private val target get() = if (mode == AccessMode.INSTANCE) "n$name" else "$className.n$name"
        private val arrayType get() = (member as? StructMemberArray)?.arrayType ?: type
        private val indirect get() = getReferenceMember<AutoSizeIndirect>(member.name)
        private val structElement get() = type.javaMethodType + if (indirect == null) "" else ".Buffer"
        private val nullTerminated get() = getReferenceMember<AutoSizeMember>(member.name) == null || member.has(NullTerminatedMember)

        private fun nullable(java: String) = type.isReference && member.isNullable && java != "long"

        private fun emit(method: JavaMethod) = writer.render(method, indent, accessor = true)

        private fun read(
            java: String,
            doc: String,
            param: JavaParameter? = null,
            native: DataType = type,
            suffix: String = "",
            asBoolean: Boolean = false
        ) {
            writer.println("$indent/** @return ${doc.replace("#member", "{@code $field}")} */")
            val args = if (param == null) listOf(STRUCT_ADDRESS) else listOf(STRUCT_ADDRESS, param.ref)
            val call = Call(target + suffix, args)
            val value = if (asBoolean) call.binary("!=", zero) else call
            val result = JavaType(java, nullable(java) && !(member is StructMemberArray && java == "PointerBuffer"), native)
            emit(JavaMethod(name + suffix, result, listOfNotNull(param), "public ", listOf(JavaStatement.Return(value))))
        }

        fun getter() {
            val java = type.javaMethodType
            when {
                member.isNestedStruct -> read(java, "a {@link $java} view of the #member field.")
                member is StructMemberArray -> arrayGetters(member)
                type is CharSequenceType -> {
                    read("ByteBuffer", "a {@link ByteBuffer} view of the null-terminated string pointed to by the #member field.")
                    read("String", "the null-terminated string pointed to by the #member field.", suffix = "String")
                }
                type.isPointerData -> {
                    val struct = type.dereference is StructType
                    val buffer = struct && member.isStructBuffer
                    val result = if (buffer) "$java.Buffer" else java
                    val kind = if (buffer) "struct array" else if (struct) "struct" else "data"
                    val capacity = (!struct || buffer) && getReferenceMember<AutoSizeMember>(member.name) == null && !member.has<Check>()
                    read(result, "a {@link $result} view of the $kind pointed to by the #member field.", if (capacity) CAPACITY_PARAM else null)
                }
                else -> {
                    val result = when (type) {
                        is FunctionType -> type.className
                        is WrappedPointerType -> "long"
                        else -> java
                    }
                    read(result, "the value of the #member field.", asBoolean = type.mapping.isPseudoBoolean())
                }
            }
        }

        private fun arrayGetters(array: StructMemberArray) {
            val native = array.arrayType
            if (type.dereference is StructType) {
                val java = type.javaMethodType
                if (type is PointerType<*>) {
                    read("PointerBuffer", "a {@link PointerBuffer} view of the #member field.", native = native)
                    read(structElement, "a {@link $java} view of the pointer at the specified index of the #member field.", INDEX_PARAM)
                } else {
                    read("$java.Buffer", "a {@link $java}.Buffer view of the #member field.", native = native)
                    read(java, "a {@link $java} view of the struct at the specified index of the #member field.", INDEX_PARAM)
                }
            } else if (type is CharType) {
                read("ByteBuffer", "a {@link ByteBuffer} view of the #member field.", native = native)
                read("String", "the null-terminated string stored in the #member field.", native = native, suffix = "String")
            } else {
                val buffer = array.primitiveMapping.toPointer.javaMethodName
                read(buffer, "a {@link $buffer} view of the #member field.", native = native)
                read(type.nativeMethodTypeData, "the value at the specified index of the #member field.", INDEX_PARAM)
            }
        }

        private fun write(
            doc: String,
            params: List<JavaParameter>,
            call: JavaExpr,
            method: String = name,
            delegate: Boolean = false,
            overrides: Boolean = alias != null
        ) {
            writer.println("$indent/** ${doc.replace("#member", "{@code ${member.name}}")} */")
            if (overrides) writer.println("$indent@Override")
            val body = if (delegate) listOf(JavaStatement.Return(call)) else listOf(JavaStatement.Eval(call), returnThis)
            emit(JavaMethod(method, JavaType(owner), params, "public ", body))
        }

        private fun set(java: String, doc: String, indexed: Boolean = false, value: JavaExpr = VALUE) {
            val native = if (indexed) type else arrayType
            val param = JavaParameter(JavaType(java, native !is CArrayType<*> && nullable(java), native), "value")
            val params = if (indexed) listOf(INDEX_PARAM, param) else listOf(param)
            val args = if (indexed) listOf(STRUCT_ADDRESS, INDEX_PARAM.ref, value) else listOf(STRUCT_ADDRESS, value)
            write(doc, params, Call(target, args))
        }

        private fun consumer(java: String, indexed: Boolean = false) {
            val subject = if (indexed) "the element at {@code index} of the" else "the"
            val param = JavaParameter("java.util.function.Consumer<$java>", "consumer")
            val params = if (indexed) listOf(INDEX_PARAM, param) else listOf(param)
            val getter = Call(name, if (indexed) listOf(INDEX_PARAM.ref) else emptyList())
            write("Passes $subject #member field to the specified {@link java.util.function.Consumer Consumer}.", params, param.ref.call("accept", getter))
        }

        fun setter() {
            val java = type.javaMethodType
            when {
                member.isNestedStruct -> {
                    set(java, "Copies the specified {@link $java} to the #member field.")
                    if ((type as StructType).definition.mutable) consumer(java)
                    return
                }
                member is StructMemberArray -> arraySetters(member)
                type is CharSequenceType -> set("ByteBuffer", "Sets the address of the specified encoded string to the #member field.")
                type.isPointerData -> {
                    val param = if ((type as PointerType<*>).elementType is StructType && member.isStructBuffer) "$java.Buffer" else java
                    set(param, "Sets the address of the specified {@link $param} to the #member field.")
                }
                else -> {
                    val value = if (type.mapping.isPseudoBoolean()) {
                        val integer = Conditional(VALUE, one, zero)
                        if (type.mapping === PrimitiveMapping.BOOLEAN2) integer.cast("short") else integer
                    } else VALUE
                    set(java, "Sets the specified value to the #member field.", value = value)
                }
            }
            if (member.has<Expression>()) defaultSetter(member.get())
            if (member.has<PointerSetter>()) pointerSetters(member.get())
        }

        private fun arraySetters(array: StructMemberArray) {
            val struct = type.dereference as? StructType
            if (struct != null) {
                val pointer = type is PointerType<*>
                val buffer = if (pointer) "PointerBuffer" else "${type.javaMethodType}.Buffer"
                val element = structElement
                set(buffer, "Copies the specified {@link $buffer} to the #member field.")
                val what = if (pointer) "the address of the" else "the"
                set(element, "Copies $what specified {@link $element} at the specified index of the #member field.", indexed = true)
                if (struct.definition.mutable) {
                    if (!pointer) consumer(buffer)
                    consumer(if (member.isNullable) element.nullable() else element, indexed = true)
                }
            } else if (type is CharType) {
                set("ByteBuffer", "Copies the specified encoded string to the #member field.")
            } else {
                val buffer = array.primitiveMapping.toPointer.javaMethodName
                set(buffer, "Copies the specified {@link $buffer} to the #member field.")
                val value = if (type.isPointerData) MEMORY.call("memAddressSafe", VALUE) else VALUE
                set(type.javaMethodType, "Sets the specified value at the specified index of the #member field.", indexed = true, value = value)
            }
        }

        private fun defaultSetter(default: Expression) {
            val doc = if (default.token == null) "Sets the default value to the #member field."
                else processDocumentation("Sets the ${default.token} value to the \\#member field.")
            write(doc, emptyList(), Call(name, listOf(default.memberValue(module))), "$name\$Default", delegate = true)
        }

        private fun pointerSetters(pointer: PointerSetter) {
            for (java in pointer.types) {
                val overrides = alias != null && alias[field].has<PointerSetter> { java in types }
                val params = listOf(JavaParameter(java, "value"))
                if (pointer.prepend) {
                    val next = VALUE.call(pointer.targetSetter ?: name, thisRef.call(name))
                    write("Prepends the specified {@link $java} value to the {@code $name} chain.", params,
                        thisRef.call(name, next.call("address")), delegate = true, overrides = overrides)
                } else {
                    write("Sets the address of the specified {@link $java} value to the #member field.", params,
                        Call(name, listOf(VALUE.call("address"))), delegate = true, overrides = overrides)
                }
            }
        }

        // Static accessors operate on a raw struct address.
        private val address get() = STRUCT_PARAM.ref.binary("+", Ref(field))
        private val modifiers get() = if (member.public) "public static " else "static "
        private val capacity get() = getAutoSizeExpression(member.name)
        private val create get() = if (type.isReference && member.isNullable) "createSafe" else "create"

        private fun indexedAddress(size: JavaExpr, stride: String) =
            address.binary("+", CHECKS.call("check", INDEX_PARAM.ref, size).binary("*", Raw(stride)))

        private fun memoryMethod(op: String): String {
            val java = type.nativeMethodTypeData
            val suffix = when {
                type.isPointer -> "Address"
                type.mapping === PrimitiveMapping.CLONG -> if (op == "Get" && type is IntegerType && type.unsigned) "CULong" else "CLong"
                else -> bufferMethodMap[java] ?: member.error("Unsupported struct member java type: $java")
            }
            return "mem$op$suffix"
        }

        private fun bufferMethod(java: String) =
            if (type.isReference && member.isNullable && member !is StructMemberArray) "mem${java}Safe" else "mem$java"

        private fun load(at: JavaExpr): JavaExpr {
            val value = MEMORY.call(memoryMethod("Get"), at)
            return if (type.mapping === PrimitiveMapping.BOOLEAN) value.binary("!=", zero) else value
        }

        private fun loadField(
            java: String,
            value: JavaExpr,
            param: JavaParameter? = null,
            suffix: String = "",
            nullable: Boolean = false
        ) {
            val getter = name + suffix
            if (member.public) writer.println("$t/** Unsafe version of {@link #$getter(${param?.type?.name.orEmpty()}) $getter}. */")
            val params = if (param == null) listOf(STRUCT_PARAM) else listOf(STRUCT_PARAM, param)
            emit(JavaMethod("n$getter", JavaType(java, nullable), params, modifiers, listOf(JavaStatement.Return(value))))
        }

        fun staticGetter() {
            val java = type.javaMethodType
            when {
                member.isNestedStruct -> loadField(java, Ref(java).call("create", address))
                member is StructMemberArray -> staticArrayGetters(member)
                type is FunctionType -> loadField(type.className, Ref(type.className).call(create, MEMORY.call("memGetAddress", address)),
                    nullable = nullable(type.className))
                type is CharSequenceType -> {
                    val mapping = type.charMapping
                    val pointer = MEMORY.call("memGetAddress", address)
                    val length = capacity
                    val args = if (length == null) listOf(pointer) else listOf(pointer, length)
                    val buffer = if (length == null) "ByteBufferNT${mapping.bytes}" else "ByteBuffer"
                    loadField("ByteBuffer", Call(bufferMethod(buffer), args, owner = MEMORY), nullable = nullable("ByteBuffer"))
                    loadField("String", Call(bufferMethod(mapping.charset), args, owner = MEMORY), suffix = "String", nullable = nullable("String"))
                }
                type.isPointerData -> {
                    val pointer = MEMORY.call("memGetAddress", address)
                    if (type.dereference is StructType) {
                        if (member.isStructBuffer) {
                            val size = capacity ?: member.getCheckExpression()
                            val result = Ref(java).call(create, pointer, size ?: CAPACITY_PARAM.ref)
                            loadField("$java.Buffer", result, if (size == null) CAPACITY_PARAM else null, nullable = nullable(java))
                        } else {
                            loadField(java, Ref(java).call(create, pointer), nullable = nullable(java))
                        }
                    } else {
                        val size = capacity ?: member.getCheckExpression()
                        val result = MEMORY.call(bufferMethod(java), pointer, size ?: CAPACITY_PARAM.ref)
                        loadField(java, result, if (size == null) CAPACITY_PARAM else null, nullable = nullable(java))
                    }
                }
                member.getter != null -> loadField(type.nativeMethodTypeData, Raw(member.getter!!))
                member.bits != -1 -> member.error("Custom bit-fields require a getter")
                else -> loadField(type.nativeMethodTypeData, load(address))
            }
        }

        private fun staticArrayGetters(array: StructMemberArray) {
            val length = capacity
            val size = length ?: Raw(array.size)
            when {
                type.dereference is StructType -> {
                    val java = type.javaMethodType
                    if (type is PointerType<*>) {
                        loadField("PointerBuffer", MEMORY.call("memPointerBuffer", address, size))
                        val pointer = MEMORY.call("memGetAddress", indexedAddress(size, "POINTER_SIZE"))
                        val count = indirect
                        val value = if (count == null) Ref(java).call(create, pointer) else
                            Ref(java).call(create, pointer, Call("n${count.name}", listOf(STRUCT_PARAM.ref)))
                        loadField(structElement, value, INDEX_PARAM, nullable = nullable(structElement))
                    } else {
                        loadField("$java.Buffer", Ref(java).call(create, address, size))
                        loadField(java, Ref(java).call(create, indexedAddress(size, "$java.SIZEOF")), INDEX_PARAM, nullable = nullable(java))
                    }
                }
                type is CharType -> {
                    val mapping = type.mapping
                    val count = length ?: member.getCheckExpression()
                    val bytes = count ?: if (mapping.bytes == 1) size else size.binary("*", intLiteral(mapping.bytes))
                    loadField("ByteBuffer", MEMORY.call("memByteBuffer", address, bytes))
                    val source = if (count == null) address else Call("n$name", listOf(STRUCT_PARAM.ref))
                    loadField("String", MEMORY.call("mem${mapping.charset}", source), suffix = "String")
                }
                else -> {
                    val mapping = array.primitiveMapping
                    val buffer = mapping.toPointer.javaMethodName
                    loadField(buffer, MEMORY.call(bufferMethod(buffer), address, size))
                    loadField(type.nativeMethodTypeData, load(indexedAddress(Raw(array.size), mapping.bytesExpression)), INDEX_PARAM)
                }
            }
        }

        private fun valueAddress(buffer: Boolean = false) = when {
            member.isNullable -> MEMORY.call("memAddressSafe", VALUE)
            buffer -> MEMORY.call("memAddress", VALUE)
            else -> VALUE.call("address")
        }

        private fun store(at: JavaExpr): JavaExpr {
            val value = when {
                type.nativeMethodTypeData == "boolean" -> Conditional(VALUE, one.cast("byte"), zero.cast("byte"))
                type.mapping === PointerMapping.OPAQUE_POINTER && member !is StructMemberArray && Module.CHECKS && !member.has(nullable) ->
                    CHECKS.call("check", VALUE)
                else -> VALUE
            }
            return MEMORY.call(memoryMethod("Put"), at, value)
        }

        private fun storeField(
            java: String,
            value: JavaExpr,
            indexed: Boolean = false,
            nullable: Boolean = false,
            checks: JavaStatement? = null,
            updateSize: Boolean = false,
            offset: Int = 0,
            linkType: String = java
        ) {
            if (member.public) {
                val link = if (indexed) "int, $linkType" else linkType
                writer.println(if (member.has<AutoSizeMember>() && member !is StructMemberArray && !type.isPointerData)
                    "$t/** Sets the specified value to the {@code ${member.name}} field of the specified {@code struct}. */"
                else
                    "$t/** Unsafe version of {@link #$name($link) $name}. */")
            }
            val param = JavaParameter(JavaType(java, nullable), "value")
            val params = if (indexed) listOf(STRUCT_PARAM, INDEX_PARAM, param) else listOf(STRUCT_PARAM, param)
            val body = buildList {
                if (checks != null) add(checks)
                exec(value)
                if (updateSize) updateRemaining(this, offset)
            }
            emit(JavaMethod("n$name", JavaType("void"), params, modifiers, body))
        }

        /** Only infer the count when this member determines it unambiguously. */
        private fun updateRemaining(body: JavaBlock, offset: Int) {
            val count = members.firstOrNull {
                it.has<AutoSizeMember> { atLeastOne || (dependent.isEmpty() && reference == member.name) }
            } ?: return
            val auto = count.get<AutoSizeMember>()
            var size: JavaExpr = VALUE.call("remaining")
            if (auto.factor != null) size = auto.factor.scaleInv(size)
            if ((count.nativeType.mapping as PrimitiveMapping).bytes < 4) size = size.cast(count.nativeType.javaMethodType)
            if (offset != 0) size = size.binary("-", intLiteral(offset))

            val nullableValue = (member has nullable || auto.optional) && member !is StructMemberArray
            val skipNull = nullableValue && (auto.atLeastOne || (member has nullable && auto.optional))
            if (nullableValue && !skipNull) size = Conditional(VALUE.binary("==", nullRef), zero, size)
            val call = Call("n${count.name}", listOf(STRUCT_PARAM.ref, size))
            if (skipNull) body.ifThen(VALUE.binary("!=", nullRef), call)
            else body.exec(call)
        }

        fun staticSetter() {
            val java = type.javaMethodType
            when {
                member.isNestedStruct -> storeField(java, MEMORY.call("memCopy", VALUE.call("address"), address, Ref(java).field("SIZEOF")))
                member is StructMemberArray -> staticArraySetters(member)
                type is WrappedPointerType -> storeField(java, MEMORY.call("memPutAddress", address, valueAddress()), nullable = nullable(java))
                type is CharSequenceType -> {
                    val checks = if (Module.CHECKS && nullTerminated) {
                        val check = CHECKS.call("checkNT${type.charMapping.bytes}${if (member.isNullable) "Safe" else ""}", VALUE)
                        checksGuard(listOf(JavaStatement.Eval(check)))
                    } else null
                    storeField("ByteBuffer", MEMORY.call("memPutAddress", address, valueAddress(buffer = true)),
                        nullable = nullable("ByteBuffer"), checks = checks, updateSize = true)
                }
                type.isPointerData -> {
                    val struct = type.dereference is StructType
                    val buffer = struct && member.isStructBuffer
                    val param = if (buffer) "$java.Buffer" else java
                    storeField(param, MEMORY.call("memPutAddress", address, valueAddress(buffer = !struct)),
                        nullable = nullable(param), updateSize = !struct || buffer)
                }
                else -> {
                    val custom = member.setter
                    val value = when {
                        custom != null -> Raw(custom)
                        member.bits != -1 -> member.error("Custom bit-fields require a setter")
                        else -> store(address)
                    }
                    val raw = type.nativeMethodTypeData
                    storeField(raw, value, linkType = if (type.mapping.isPseudoBoolean()) "boolean" else raw)
                }
            }
        }

        private fun staticArraySetters(array: StructMemberArray) {
            val struct = type.dereference is StructType
            val inlineStruct = struct && type !is PointerType<*>
            val mapping = if (inlineStruct) null else array.primitiveMapping
            val char = type as? CharType
            val bytes = char?.mapping?.bytes ?: 1
            val size = if (bytes == 1) array.size else "${array.size} * $bytes"
            val terminated = char != null && nullTerminated
            val checks = if (Module.CHECKS) {
                val body = buildList {
                    if (terminated) exec(CHECKS.call("checkNT$bytes", VALUE))
                    exec(CHECKS.call("checkGT", VALUE, Raw(size)))
                }
                checksGuard(body)
            } else null

            val java = type.javaMethodType
            val buffer = when {
                inlineStruct -> "$java.Buffer"
                struct -> "PointerBuffer"
                char != null -> "ByteBuffer"
                else -> mapping!!.toPointer.javaMethodName
            }
            val stride = if (inlineStruct) "$java.SIZEOF" else mapping!!.bytesExpression
            val source = if (inlineStruct) VALUE.call("address") else MEMORY.call("memAddress", VALUE)
            val remaining = VALUE.call("remaining")
            val length = if (char != null) remaining else remaining.binary("*", Raw(stride))
            storeField(buffer, MEMORY.call("memCopy", source, address, length), checks = checks,
                updateSize = true, offset = if (terminated) bytes else 0)

            if (char != null) return
            val at = indexedAddress(Raw(array.size), stride)
            when {
                inlineStruct -> storeField(java, MEMORY.call("memCopy", VALUE.call("address"), at, Raw(stride)), indexed = true)
                struct -> storeField(structElement, MEMORY.call("memPutAddress", at, valueAddress()), indexed = true, nullable = nullable(structElement))
                else -> storeField(type.nativeMethodTypeData, store(at), indexed = true, linkType = java)
            }
        }
    }

    fun AutoSize(reference: String, vararg dependent: String, optional: Boolean = false, atLeastOne: Boolean = false) =
        AutoSizeMember(reference, *dependent, optional = optional, atLeastOne = atLeastOne)

    fun AutoSize(div: Int, reference: String, vararg dependent: String, optional: Boolean = false, atLeastOne: Boolean = false) =
        when {
            div < 1                    -> throw IllegalArgumentException()
            div == 1                   -> AutoSizeMember(reference, *dependent, optional = optional, atLeastOne = atLeastOne)
            Integer.bitCount(div) == 1 -> AutoSizeShr(Integer.numberOfTrailingZeros(div).toString(), reference, *dependent, optional = optional, atLeastOne = atLeastOne)
            else                       -> AutoSizeDiv(div.toString(), reference, *dependent, optional = optional, atLeastOne = atLeastOne)
        }

    fun AutoSizeDiv(expression: String, reference: String, vararg dependent: String, optional: Boolean = false, atLeastOne: Boolean = false) =
        AutoSizeMember(reference, *dependent, factor = AutoSizeFactor.div(expression), optional = optional, atLeastOne = atLeastOne)

    fun AutoSizeMul(expression: String, reference: String, vararg dependent: String, optional: Boolean = false, atLeastOne: Boolean = false) =
        AutoSizeMember(reference, *dependent, factor = AutoSizeFactor.mul(expression), optional = optional, atLeastOne = atLeastOne)

    fun AutoSizeShr(expression: String, reference: String, vararg dependent: String, optional: Boolean = false, atLeastOne: Boolean = false) =
        AutoSizeMember(reference, *dependent, factor = AutoSizeFactor.shr(expression), optional = optional, atLeastOne = atLeastOne)

    fun AutoSizeShl(expression: String, reference: String, vararg dependent: String, optional: Boolean = false, atLeastOne: Boolean = false) =
        AutoSizeMember(reference, *dependent, factor = AutoSizeFactor.shl(expression), optional = optional, atLeastOne = atLeastOne)
}

fun struct(
    module: Module,
    className: String,
    nativeName: String = className,
    mutable: Boolean = true,
    alias: StructType? = null,
    parentStruct: StructType? = null,
    skipBuffer: Boolean = false,
    setup: (Struct.() -> Unit)? = null
): StructType =
    Struct(
        module, className, nativeName, false,
        mutable, alias?.definition, parentStruct?.definition, !skipBuffer
    ).init(setup)

fun union(
    module: Module,
    className: String,
    nativeName: String = className,
    mutable: Boolean = true,
    alias: StructType? = null,
    parentStruct: StructType? = null,
    skipBuffer: Boolean = false,
    setup: (Struct.() -> Unit)? = null
): StructType =
    Struct(
        module, className, nativeName, true,
        mutable, alias?.definition, parentStruct?.definition, !skipBuffer
    ).init(setup)