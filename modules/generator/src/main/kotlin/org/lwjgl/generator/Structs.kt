/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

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

private enum class MultiSetterMode {
    NORMAL,
    ALTER
}

private enum class AccessMode(val indent: String) {
    INSTANCE(t),
    FLYWEIGHT("$t$t");
}

class Struct(
    module: Module,
    className: String,
    nativeSubPath: String = "",
    /** The native struct name. May be different than className. */
    val nativeName: String,
    internal val union: Boolean,
    /** when true, a declaration is missing, we need to output one. */
    private val virtual: Boolean,
    /** when false, setters methods will not be generated. */
    private val mutable: Boolean,
    /** if specified, this struct aliases it. */
    internal val alias: Struct?,
    /** if specified, this struct is a subtype of it. */
    internal val parentStruct: Struct?,
    /** when true, the struct layout will be built using native code. */
    internal val nativeLayout: Boolean,
    /** when true, a nested StructBuffer subclass will be generated as well. */
    private val generateBuffer: Boolean
) : GeneratorTargetNative(module, className, nativeSubPath) {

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
        private val BUFFER_CAPACITY = Parameter(int, BUFFER_CAPACITY_PARAM)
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
        }
        if (setup != null || nativeLayout) {
            Generator.register(this)
        }
        return nativeType
    }

    internal fun copy(className: String, nativeName: String = className, virtual: Boolean = this.virtual): Struct {
        val copy = Struct(
            module,
            className,
            nativeSubPath,
            nativeName,
            union,
            virtual,
            mutable,
            alias,
            parentStruct,
            nativeLayout,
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
                    nativeName = ANONYMOUS,
                    virtual = true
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
        nativeLayout: Boolean = false,
        skipBuffer: Boolean = false,
        setup: Struct.() -> Unit
    ): StructMember {
        val struct = Struct(module, ANONYMOUS, nativeSubPath, ANONYMOUS, false, true, mutable, alias?.definition, parentStruct?.definition, nativeLayout, !skipBuffer)
        struct.setup()
        return StructType(struct).invoke(ANONYMOUS)
    }

    /** Anonymous nested member union definition. */
    fun union(
        mutable: Boolean = this.mutable,
        alias: StructType? = null,
        parentStruct: StructType? = null,
        nativeLayout: Boolean = false,
        skipBuffer: Boolean = false,
        setup: Struct.() -> Unit
    ): StructMember {
        val struct = Struct(module, ANONYMOUS, nativeSubPath, ANONYMOUS, true, true, mutable, alias?.definition, parentStruct?.definition, nativeLayout, !skipBuffer)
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

    internal val validations: Sequence<String> by lazy(LazyThreadSafetyMode.NONE) {
        if (union)
            return@lazy emptySequence()

        val validations = ArrayList<String>()

        fun MutableList<String>.addPointer(m: StructMember) = this.add("$t${t}var ${m.name} = memGetAddress($STRUCT + $className.${m.offsetField});")
        fun MutableList<String>.addCount(m: StructMember) {
            val validation = "$t$t${m.nativeType.javaMethodType} ${m.name} = n${m.name}($STRUCT);"
            if (!this.isEmpty()) {
                for (i in indices) {
                    if (this[i].contains(m.name)) {
                        this.add(i, validation)
                        return
                    }
                }
            }
            this.add(validation)
        }

        fun validate(m: StructMember, indent: String, hasPointer: Boolean = false): String {
            return if (m.nativeType.hasStructValidation) {
                if (m is StructMemberArray) {
                    """${
                    if (hasPointer) "" else "${indent}var ${m.name} = $STRUCT + $className.${m.offsetField};\n"
                    }${indent}for (var i = 0; i < ${getReferenceMember<AutoSizeMember>(m.name)?.name ?: m.size}; i++) {${
                    if (m.nativeType is PointerType<*>) {
                        if (m.validSize == m.size)
                            "\n$indent   check(memGetAddress(${m.name}));"
                        else
                            """
$indent   if (i < ${m.validSize}) {
$indent       check(memGetAddress(${m.name}));
$indent   } else if (memGetAddress(${m.name}) == NULL) {
$indent       break;
$indent   }"""
                    } else ""}
$indent   ${m.nativeType.javaMethodType}.validate(${m.name});
$indent   ${m.name} += POINTER_SIZE;
$indent}"""
                } else {
                    "${if (hasPointer) "" else
                        "${indent}var ${m.name} = memGetAddress($STRUCT + $className.${m.offsetField});\n" +
                        "${indent}check(${m.name});\n"
                    }$indent${getReferenceMember<AutoSizeMember>(m.name).let { 
                        if (it == null) 
                            "${m.nativeType.javaMethodType}.validate(${m.name});" 
                        else
                            "validate(${m.name}, ${it.name}, ${m.nativeType.javaMethodType}.SIZEOF, ${m.nativeType.javaMethodType}::validate);"}
                    }"
                }
            } else
                "${indent}check(memGetAddress($STRUCT + $className.${m.offsetField}));"
        }

        fun validationBlock(condition: String, validations: String): String = "$t${t}if ($condition) {\n$validations\n$t$t}"

        mutableMembers().forEach { m ->
            if (m.has<AutoSizeMember>()) {
                m.get<AutoSizeMember>().let { autoSize ->
                    val refs = autoSize.members(mutableMembers())

                    if (autoSize.atLeastOne) {
                        // TODO: There will be redundancy here when one of the refs is a validateable struct array. But we don't have a case for it yet.
                        validations.addCount(m)

                        // if m != 0, make sure one of the auto-sized members is not null
                        validations.add(
                            "$t${t}if (${if (autoSize.optional) "\n$t$t$t${m.name} != 0 &&" else "\n$t$t$t${m.name} == 0 || ("}${
                            refs.joinToString(" &&") { "\n$t$t${t}memGetAddress($STRUCT + $className.${it.offsetField}) == NULL" }
                            }\n$t$t${if (autoSize.optional) "" else ")"}) {\n$t$t${t}throw new NullPointerException(\"At least one of ${refs.joinToString { it.name }} must not be null\");\n$t$t}"
                        )
                    } else if (autoSize.optional) {
                        val refValidations = refs.filter { !it.has(nullable) }.joinToString("\n") { ref ->
                            validate(ref, "$t$t$t")
                        }

                        if (refValidations.isEmpty())
                            return@let

                        // if m != 0, make sure auto-sized members are not null
                        validations.add(
                            validationBlock("${if (refValidations.contains(", ${m.name}")) {
                                validations.addCount(m)
                                m.name
                            } else "n${m.name}($STRUCT)"} != 0", refValidations)
                        )
                    } else if (refs.any { it.nativeType.hasStructValidation })
                        validations.addCount(m)
                }
            } else if (m.nativeType is StructType && m.nativeType.definition.validations.any()) {
                validations.add(
                    if (m is StructMemberArray)
                        validate(m, "$t$t")
                    else
                        "$t$t${m.nativeType.javaMethodType}.validate($STRUCT + $className.${m.offsetField});"
                )
            } else if (m.nativeType is PointerType<*> && getReferenceMember<AutoSizeMember>(m.name)?.get<AutoSizeMember>().let { it == null || !it.optional }) {
                if (m.nativeType.hasStructValidation) {
                    validations.add(
                        if (m.has(nullable)) {
                            validations.addPointer(m)
                            validationBlock("${m.name} != NULL", validate(m, "$t$t$t", hasPointer = true))
                        } else
                            validate(m, "$t$t")
                    )
                } else if (!m.has(nullable)) {
                    validations.add(validate(m, "$t$t"))
                }
            }
        }

        validations.asSequence()
    }

    /** Returns a member that has the specified ReferenceModifier with the specified reference. Returns null if no such parameter exists. */
    private inline fun <reified T> getReferenceMember(reference: String) where T : StructMemberModifier, T : ReferenceModifier = members.firstOrNull {
        it.has<T>(reference)
    } // Assumes at most 1 parameter will be found that references the specified parameter

    private fun getAutoSizeExpression(reference: String) = members
        .filter { it.has<AutoSizeMember>(reference) }
        .joinToString(" * ") { it.autoSize }
        .run {
            if (this.isEmpty())
                null
            else
                this
        }

    private fun StructMember.getCheckExpression() = if (this.has<Check>())
        this.get<Check>().expression
            .replace(MEMBER_NAME_PATTERN) { result ->
                val expression = result.value
                // if expression is the name of another member, convert to auto-size expression
                members.singleOrNull { it.name == expression }?.autoSize ?: expression
            }
    else
        null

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

    private fun PrintWriter.printSetterJavadoc(member: StructMember, indent: String, message: String) {
        println("$indent/** ${message.replace("#member", "{@code ${member.name}}")} */")
    }

    private fun PrintWriter.printGetterJavadoc(indent: String, message: String, memberName: String) {
        println("$indent/** ${message.replace("#member", "{@code $memberName}")} */")
    }

    private fun StructMember.error(msg: String) {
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
        require(!nativeLayout && members.none { it.bits != -1 }) {
            "Cannot model the native layout of $packageName.$className for a by-value FFM call"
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

    override fun PrintWriter.generateJava() = generateJava(false, 1)
    private fun PrintWriter.generateJava(nested: Boolean, level: Int) {
        val hasFFM = this@Struct in FFMStruct
        if (alias != null) {
            usageInput = usageInput or alias.usageInput
            usageOutput = usageOutput or alias.usageOutput
            usageResultPointer = usageResultPointer or alias.usageResultPointer
        }

        generateBitfields()

        val mallocable = mutableMembers().any() || usageOutput || (usageInput && !usageResultPointer)
        validate(mallocable)

        val nativeLayout = !skipNative
        if (nativeLayout) {
            if (module !== Module.CORE && !module.key.startsWith("core.")) {
                checkNotNull(module.library) {
                    "${t}Missing module library for native layout of struct: ${module.packageKotlin}.$className"
                }
            }
        } else if (preamble.hasNativeDirectives) {
            kotlin.io.println("${t}Unnecessary native directives in struct: ${module.packageKotlin}.$className")
        }

        if (!nested) {
            print(HEADER)
            println("package $packageName;\n")

            println("import org.jspecify.annotations.*;\n")

            if (hasFFM)
                println("import java.lang.invoke.*;")
            println("import java.nio.*;\n")

            if (mallocable || members.any { m ->
                    m.nativeType.let {
                        (it.mapping === PointerMapping.DATA_POINTER && it is PointerType<*> && (it.elementType !is StructType || m is StructMemberArray)) ||
                        (m is StructMemberArray && ((m.arrayType.elementType.isPointer && m.arrayType.elementType !is StructType) || m.arrayType.elementType.mapping === PrimitiveMapping.CLONG)) ||
                        it.mapping === PointerMapping.DATA_CLONG
                    }
                })
                println("import org.lwjgl.*;")
            println("import org.lwjgl.system.*;")
            if (hasFFM) {
                println("import org.lwjgl.system.ffm.*;")
                println("import org.lwjgl.system.Struct;")
            }
            println()

            fun Struct.hasChecks(): Boolean = visibleMembers.any {
                (it is StructMemberArray && it.nativeType !is CharType) ||
                (
                (mutable || it.mutable) &&
                (
                it is StructMemberArray ||
                it.nativeType is CharSequenceType ||
                (it.nativeType is PointerType<*> && !it.has<Nullable>())
                )
                ) ||
                it.isNestedStructDefinition && (it.nativeType as StructType).definition.hasChecks()
            }

            if (Module.CHECKS && hasChecks())
                println("import static org.lwjgl.system.Checks.*;")
            println("import static org.lwjgl.system.MemoryUtil.*;")
            if (nativeLayout || mallocable)
                println("import static org.lwjgl.system.MemoryStack.*;")
            if (hasFFM)
                println("import static org.lwjgl.system.ffm.FFM.*;")
        }

        println()
        preamble.printJava(this)

        printDocumentation()
        if (className != nativeName) {
            println("@NativeType(\"$nativeNameQualified\")")
        }
        print("${access.modifier}${if (nested) "static " else ""}class $className extends ")
        print(alias?.className ?: "Struct<$className>${if (mallocable) " implements NativeResource" else ""}")
        println(" {")

        if (alias == null) {
            print("""
    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;
"""
            )

            val visibleMembersExceptBitfields = visibleMembers.filter { it.bits == -1 }
            if (members.isNotEmpty() && (!nativeLayout || visibleMembersExceptBitfields.any())) {
                val memberCount = getMemberCount(members)

                // Member offset fields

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

                if (nativeLayout) {
                    if (module.library != null) {
                        print(
                        """
        ${module.library.expression(module)}""")
                    }
                    print(
                        """
        try (var stack = stackPush()) {
            var offsets = stack.mallocInt(${memberCount + 1});
            SIZEOF = offsets(memAddress(offsets));

"""
                    )
                    generateOffsetInit(true, members, indentation = "$t$t$t")
                    println(
                        """
            ALIGNOF = offsets.get($memberCount);
        }"""
                    )
                } else {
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
                    generateOffsetInit(false, members)
                }

                println("$t}")
            } else if (nativeLayout) {
                print(
                    """
    static {"""
                )
                if (static != null)
                    print(
                        """
        $static
"""
                    )
                println(
                    """
        ${module.library!!.expression(module)}

        try (var stack = stackPush()) {
            var offsets = stack.mallocInt(1);
            SIZEOF = offsets(memAddress(offsets));
            ALIGNOF = offsets.get(0);
        }
    }"""
                )
            }

            if (nativeLayout)
                println(
                    """
    private static native int offsets(long buffer);"""
                )
        }

        printCustomMethods(customMethods, static = true)

        if (hasFFM)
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
                generateGetters(AccessMode.INSTANCE, members)
            }

            if (hasMutableMembers()) {
                println()
                generateSetters(AccessMode.INSTANCE, settableMembers)

                if (settableMembers.singleOrNull() == null && !containsUnion) {
                    val javadoc = "Initializes this struct with the specified values."
                    if (generateAlternativeMultiSetter(settableMembers))
                        generateMultiSetter(javadoc, settableMembers, Struct::generateAlternativeMultiSetterParameters, Struct::generateAlternativeMultiSetterSetters, MultiSetterMode.ALTER)
                    else
                        generateMultiSetter(javadoc, settableMembers, Struct::generateMultiSetterParameters, Struct::generateMultiSetterSetters)
                }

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
                generateStaticGetters(members)

                if (hasMutableMembers(visibleMembers)) {
                    println()
                    generateStaticSetters(mutableMembers(visibleMembers))

                    if (Module.CHECKS && validations.any()) {
                        println(
                            """
    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param $STRUCT the struct to validate
     */
    public static void validate(long $STRUCT) {
${validations.joinToString("\n")}
    }""")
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
                    generateGetters(AccessMode.FLYWEIGHT, members)
                }

                if (hasMutableMembers()) {
                    println()
                    generateSetters(AccessMode.FLYWEIGHT, settableMembers)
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
                    PrintWriter(writer).use {
                        it.generateJava(nested = true, level = level + 1)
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

    private fun getMemberCount(members: List<StructMember>): Int {
        var count = members.count { it.bits == -1 }
        for (member in members.asSequence().filter { it.isNestedStructDefinition })
            count += getMemberCount((member.nativeType as StructType).definition.members) // recursion
        return count
    }

    private fun PrintWriter.generateOffsetInit(
        nativeLayout: Boolean,
        members: List<StructMember>,
        indentation: String = "$t$t",
        parentField: String = "",
        offset: Int = 0
    ): Int {
        var index = offset
        members.forEach {
            if (it.name === ANONYMOUS && it.isNestedStruct) {
                index = generateOffsetInit(nativeLayout, (it.nativeType as StructType).definition.members, indentation, parentField, index + 1) // recursion
            } else if (it is StructMemberPadding) {
                index++
            } else if (it.bits == -1) {
                val field = it.offsetField(parentField)
                println("$indentation$field = ${if (nativeLayout) "offsets.get" else "layout.offsetof"}(${index++});")

                // Output nested fields
                if (it.isNestedStructDefinition)
                    index = generateOffsetInit(nativeLayout, (it.nativeType as StructType).definition.members, "$indentation$t", field, index) // recursion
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

    private fun PrintWriter.generateMultiSetter(
        javaDoc: String,
        members: Sequence<StructMember>,
        generateParameters: (Struct, PrintWriter, Sequence<StructMember>, String, MultiSetterMode, Boolean) -> Unit,
        generateSetters: (Struct, PrintWriter, Sequence<StructMember>, String, MultiSetterMode) -> Unit,
        mode: MultiSetterMode = MultiSetterMode.NORMAL
    ) {
        print("""
    /** $javaDoc */""")
        if (alias != null) {
            print("""
    @Override""")
        }
        print("""
    public $className set(
""")
        generateParameters(this@Struct, this, members, "", mode, false)
        println("""
    ) {""")
        generateSetters(this@Struct, this, members, "", mode)
        print("""
        return this;
    }
""")
    }

    private fun generateMultiSetterParameters(writer: PrintWriter, members: Sequence<StructMember>, parentMember: String, mode: MultiSetterMode, more: Boolean) {
        writer.apply {
            members.forEachWithMore(more) { it, more ->
                val method = it.field(parentMember)

                if (it.isNestedStructDefinition) {
                    generateMultiSetterParameters(writer, it.nestedMembers, method, mode, more) // recursion
                    return@forEachWithMore
                }

                if (more)
                    println(",")

                print("$t$t")

                val param = it.field(parentMember)
                print("${it.nativeType.javaMethodType} $param")
            }
        }
    }

    private fun generateMultiSetterSetters(writer: PrintWriter, members: Sequence<StructMember>, parentMember: String, mode: MultiSetterMode) {
        writer.apply {
            members.forEach {
                val field = it.field(parentMember)

                if (it.isNestedStructDefinition)
                    generateMultiSetterSetters(writer, it.nestedMembers, field, mode) // recursion
                else
                    println("$t$t$field($field);")
            }
        }
    }

    private fun generateAlternativeMultiSetter(members: Sequence<StructMember>): Boolean =
        members.any {
            if (it.isNestedStructDefinition)
                generateAlternativeMultiSetter(it.nestedMembers) // recursion
            else
                it is StructMemberArray || it.nativeType.isPointerData
        }

    private fun generateAlternativeMultiSetterParameters(writer: PrintWriter, members: Sequence<StructMember>, parentMember: String, mode: MultiSetterMode, more: Boolean) {
        writer.apply {
            members.forEachWithMore(more) { it, more ->
                val method = it.field(parentMember)

                if (it.isNestedStructDefinition) {
                    generateAlternativeMultiSetterParameters(writer, it.nestedMembers, method, mode, more) // recursion
                    return@forEachWithMore
                }

                if (more)
                    println(",")

                print(
                    "$t$t${it.nullable(
                        if (it is StructMemberArray) {
                            if (it.nativeType is CharType) {
                                "ByteBuffer"
                            } else if (it.nativeType is StructType)
                                "${it.nativeType.javaMethodType}.Buffer"
                            else
                                it.primitiveMapping.toPointer.javaMethodName
                        } else if (it.nativeType is PointerType<*> && it.nativeType.elementType is StructType) {
                            val structType = it.nativeType.javaMethodType
                            if (it.isStructBuffer)
                                "$structType.Buffer"
                            else
                                structType
                        } else
                            it.nativeType.javaMethodType,
                        if (it is StructMemberArray) it.arrayType else it.nativeType
                    )} ${it.field(parentMember)}"
                )
            }
        }
    }

    private fun generateAlternativeMultiSetterSetters(writer: PrintWriter, members: Sequence<StructMember>, parentMember: String, mode: MultiSetterMode) {
        writer.apply {
            members.forEach {
                val field = it.field(parentMember)

                if (it.isNestedStructDefinition)
                    generateAlternativeMultiSetterSetters(writer, it.nestedMembers, field, mode) // recursion
                else
                    println("$t$t$field($field);")
            }
        }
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

    private val StructMember.pointerValue get() = if (!Module.CHECKS || has(nullable)) "value" else "check(value)"
    private val StructMember.isNullable
        get() = has(nullable) ||
                getReferenceMember<AutoSizeMember>(name)?.get<AutoSizeMember>()?.optional == true ||
                (this is StructMemberArray && this.validSize < this.size)
    private val StructMember.addressValue get() = if (isNullable) "memAddressSafe(value)" else "value.address()"
    private val StructMember.memAddressValue get() = if (isNullable) "memAddressSafe(value)" else "memAddress(value)"
    private val StructMember.autoSize get() = "n$name($STRUCT)"
        .let {
            val type = this.nativeType as IntegerType
            if (!type.unsigned)
                it
            else {
                val mapping = type.mapping
                when (mapping.bytes) {
                    1    -> "Byte.toUnsignedInt($it)"
                    2    -> "Short.toUnsignedInt($it)"
                    else -> it
                }
            }
        }
        .let {
            val factor = if (has<AutoSizeMember>()) get<AutoSizeMember>().factor else null
            if (factor != null)
                "(${factor.scale(it)})"
            else
                it
        }
        .let { if (4 < (nativeType.mapping as PrimitiveMapping).bytes && !it.startsWith('(')) "(int)$it" else it }

    private fun PrintWriter.setRemaining(m: StructMember, offset: Int = 0, prefix: String = " ", suffix: String = "") {
        // do not do this if the AutoSize parameter auto-sizes multiple members
        val capacity = members.firstOrNull {
            it.has<AutoSizeMember> { atLeastOne || (dependent.isEmpty() && reference == m.name) }
        }
        if (capacity != null) {
            val autoSize = capacity.get<AutoSizeMember>()
            val autoSizeExpression = "value.remaining()"
                .let {
                    if (autoSize.factor != null)
                        "(${autoSize.factor.scaleInv(it)})"
                    else
                        it
                }
                .let { if ((capacity.nativeType.mapping as PrimitiveMapping).bytes < 4) "(${capacity.nativeType.javaMethodType})$it" else it }
                .let { if (offset != 0) "$it - $offset" else it }

            print(prefix)
            print(if ((m has nullable || autoSize.optional) && m !is StructMemberArray) {
                if (autoSize.atLeastOne || (m has nullable && autoSize.optional))
                    "if (value != null) { n${capacity.name}($STRUCT, $autoSizeExpression); }"
                else
                    "n${capacity.name}($STRUCT, value == null ? 0 : $autoSizeExpression);"
            } else
                "n${capacity.name}($STRUCT, $autoSizeExpression);"
            )
            print(suffix)
        }
    }

    private fun PrintWriter.generateStaticSetters(
        members: Sequence<StructMember>,
        parentStruct: Struct? = null,
        parentMember: String = "",
        parentField: String = ""
    ) {
        members.forEach {
            val setter = it.field(parentMember)
            val field = getFieldOffset(it, parentStruct, parentField)
            val access = if (it.public) "public " else ""

            if (it.isNestedStruct) {
                val nestedStruct = (it.nativeType as StructType).definition
                val structType = nestedStruct.className
                if (structType === ANONYMOUS)
                    generateStaticSetters(
                        it.nestedMembers, nestedStruct,
                        if (it.name === ANONYMOUS) parentMember else setter,
                        if (it.name === ANONYMOUS) parentField else field
                    )
                else {
                    if (it.public)
                        println("$t/** Unsafe version of {@link #$setter($structType) $setter}. */")
                    println("${t}${access}static void n$setter(long $STRUCT, $structType value) { memCopy(value.$ADDRESS, $STRUCT + $field, $structType.SIZEOF); }")
                }
            } else {
                // Setter

                if (it !is StructMemberArray && !it.nativeType.isPointerData) {
                    if (it.nativeType is WrappedPointerType) {
                        if (it.public)
                            println("$t/** Unsafe version of {@link #$setter(${it.nativeType.javaMethodType}) $setter}. */")
                        println("${t}${access}static void n$setter(long $STRUCT, ${it.nullable(it.nativeType.javaMethodType)} value) { memPutAddress($STRUCT + $field, ${it.addressValue}); }")
                    } else {
                        val javaType = it.nativeType.nativeMethodTypeData

                        if (it.public)
                            println(
                                if (it.has<AutoSizeMember>())
                                    "$t/** Sets the specified value to the {@code ${it.name}} field of the specified {@code struct}. */"
                                else
                                    "$t/** Unsafe version of {@link #$setter(${if (it.nativeType.mapping.isPseudoBoolean()) "boolean" else javaType}) $setter}. */"
                            )
                        if (it.setter != null) {
                            println("${t}${access}static void n$setter(long $STRUCT, $javaType value) { ${it.setter}; }")
                        } else if (it.bits != -1) {
                            println("${t}${access}static native void n$setter(long $STRUCT, $javaType value);")
                        } else {
                            print("${t}${access}static void n$setter(long $STRUCT, $javaType value) { ${getBufferMethod("Put", it, javaType)}$STRUCT + $field, ")
                            print(
                                when {
                                    javaType == "boolean"
                                         -> "value ? (byte)1 : (byte)0"
                                    it.nativeType.mapping === PointerMapping.OPAQUE_POINTER
                                         -> it.pointerValue
                                    else -> "value"
                                }
                            )
                            println("); }")
                        }
                    }
                }

                // Alternative setters

                if (it is StructMemberArray) {
                    if (it.nativeType.dereference is StructType) {
                        val structType = it.nativeType.javaMethodType
                        if (it.nativeType is PointerType<*>) {
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$setter(PointerBuffer) $setter}. */")
                            println("${t}${access}static void n$setter(long $STRUCT, PointerBuffer value) {")
                            if (Module.CHECKS)
                                println("$t${t}if (CHECKS) { checkGT(value, ${it.size}); }")
                            println("$t${t}memCopy(memAddress(value), $STRUCT + $field, value.remaining() * POINTER_SIZE);")
                            setRemaining(it, prefix = "$t$t", suffix = "\n")
                            println("$t}")
                            val structTypeIndexed = "$structType${if (getReferenceMember<AutoSizeIndirect>(it.name) == null) "" else ".Buffer"}"
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$setter(int, $structTypeIndexed) $setter}. */")
                            println("${t}${access}static void n$setter(long $STRUCT, int index, ${it.nullable(structTypeIndexed)} value) {")
                            println("$t${t}memPutAddress($STRUCT + $field + check(index, ${it.size}) * POINTER_SIZE, ${it.addressValue});")
                            println("$t}")
                        } else {
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$setter($structType.Buffer) $setter}. */")
                            println("${t}${access}static void n$setter(long $STRUCT, $structType.Buffer value) {")
                            if (Module.CHECKS)
                                println("$t${t}if (CHECKS) { checkGT(value, ${it.size}); }")
                            println("$t${t}memCopy(value.$ADDRESS, $STRUCT + $field, value.remaining() * $structType.SIZEOF);")
                            setRemaining(it, prefix = "$t$t", suffix = "\n")
                            println("$t}")
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$setter(int, $structType) $setter}. */")
                            println("${t}${access}static void n$setter(long $STRUCT, int index, $structType value) {")
                            println("$t${t}memCopy(value.$ADDRESS, $STRUCT + $field + check(index, ${it.size}) * $structType.SIZEOF, $structType.SIZEOF);")
                            println("$t}")
                        }
                    } else if (it.nativeType is CharType) {
                        val mapping = it.nativeType.mapping as PrimitiveMapping
                        val byteSize = if (mapping.bytes == 1) it.size else "${it.size} * ${mapping.bytes}"
                        val nullTerminated = getReferenceMember<AutoSizeMember>(it.name) == null || it.has(NullTerminatedMember)

                        if (it.public)
                            println("$t/** Unsafe version of {@link #$setter(ByteBuffer) $setter}. */")
                        println("${t}${access}static void n$setter(long $STRUCT, ByteBuffer value) {")
                        if (Module.CHECKS) {
                            println("$t${t}if (CHECKS) {")
                            if (nullTerminated) {
                                println("$t$t${t}checkNT${mapping.bytes}(value);")
                            }
                            println("$t$t${t}checkGT(value, $byteSize);")
                            println("$t$t}")
                        }
                        println("$t${t}memCopy(memAddress(value), $STRUCT + $field, value.remaining());")
                        setRemaining(it, if (nullTerminated) mapping.bytes else 0, prefix = "$t$t", suffix = "\n")
                        println("$t}")
                    } else {
                        val mapping = it.primitiveMapping
                        val bufferType = mapping.toPointer.javaMethodName

                        if (it.public)
                            println("$t/** Unsafe version of {@link #$setter($bufferType) $setter}. */")
                        println("${t}${access}static void n$setter(long $STRUCT, $bufferType value) {")
                        if (Module.CHECKS)
                            println("$t${t}if (CHECKS) { checkGT(value, ${it.size}); }")
                        println("$t${t}memCopy(memAddress(value), $STRUCT + $field, value.remaining() * ${mapping.bytesExpression});")
                        setRemaining(it, prefix = "$t$t", suffix = "\n")
                        println("$t}")

                        val javaType = it.nativeType.nativeMethodTypeData

                        if (it.public)
                            println("$t/** Unsafe version of {@link #$setter(int, ${it.nativeType.javaMethodType}) $setter}. */")
                        println("${t}${access}static void n$setter(long $STRUCT, int index, $javaType value) {")
                        println("$t$t${getBufferMethod("Put", it, javaType)}$STRUCT + $field + check(index, ${it.size}) * ${mapping.bytesExpression}, ${
                            when {
                                javaType == "boolean"
                                     -> "value ? (byte)1 : (byte)0"
                                else -> "value"
                            }
                        });")
                        println("$t}")
                    }
                } else if (it.nativeType is CharSequenceType) {
                    val mapping = it.nativeType.charMapping
                    val nullTerminated = getReferenceMember<AutoSizeMember>(it.name) == null || it.has(NullTerminatedMember)

                    if (it.public)
                        println("$t/** Unsafe version of {@link #$setter(ByteBuffer) $setter}. */")
                    println("${t}${access}static void n$setter(long $STRUCT, ${it.nullable("ByteBuffer")} value) {")
                    if (Module.CHECKS && nullTerminated)
                        println("$t${t}if (CHECKS) { checkNT${mapping.bytes}${if (it.isNullable) "Safe" else ""}(value); }")
                    println("$t${t}memPutAddress($STRUCT + $field, ${it.memAddressValue});")
                    setRemaining(it, prefix = "$t$t", suffix = "\n")
                    println("$t}")
                } else if (it.nativeType.isPointerData) {
                    val paramType = it.nativeType.javaMethodType
                    if (it.nativeType.dereference is StructType) {
                        if (it.isStructBuffer) {
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$setter($paramType.Buffer) $setter}. */")
                            print("${t}${access}static void n$setter(long $STRUCT, ${it.nullable("$paramType.Buffer")} value) { memPutAddress($STRUCT + $field, ${it.addressValue});")
                            setRemaining(it)
                            println(" }")
                        } else {
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$setter($paramType) $setter}. */")
                            println("${t}${access}static void n$setter(long $STRUCT, ${it.nullable(paramType)} value) { memPutAddress($STRUCT + $field, ${it.addressValue}); }")
                        }
                    } else {
                        if (it.public)
                            println("$t/** Unsafe version of {@link #$setter($paramType) $setter}. */")
                        print("${t}${access}static void n$setter(long $STRUCT, ${it.nullable(paramType)} value) { memPutAddress($STRUCT + $field, ${it.memAddressValue});")
                        setRemaining(it)
                        println(" }")
                    }
                }
            }
        }
    }

    private fun StructMember.annotate(
        type: String,
        nativeType: DataType = if (this is StructMemberArray) this.arrayType else this.nativeType
    ) = nullable(nativeType.annotate(type), nativeType)

    private fun StructMember.nullable(type: String, nativeType: DataType = this.nativeType) =
        if (nativeType.isReference && isNullable && nativeType !is CArrayType<*> && type != "long") {
            type.nullable
        } else {
            type
        }

    private fun StructMember.construct(type: String) = if (nativeType.isReference && isNullable) {
        "$type.createSafe"
    } else {
        "$type.create"
    }

    private fun StructMember.mem(type: String) = if (nativeType.isReference && isNullable && this !is StructMemberArray) {
        "mem${type}Safe"
    } else {
        "mem$type"
    }

    private fun PrintWriter.generateSetters(
        accessMode: AccessMode,
        members: Sequence<StructMember>,
        parentSetter: String = "",
        parentMember: String = ""
    ) {
        val n = if (accessMode === AccessMode.INSTANCE) "n" else "$className.n"
        members.forEach {
            val setter = it.field(parentSetter)
            val member = it.fieldName(parentMember)

            val indent = accessMode.indent
            val overrides = alias != null /*
                TODO: forward declarations have no members (see VkPhysicalDeviceBufferDeviceAddressFeaturesEXT)
                && alias.members.any { parentMember -> parentMember.name == it.name }
            */

            val returnType = if (accessMode === AccessMode.INSTANCE)
                className
            else
                "$className.Buffer"

            if (it.isNestedStruct) {
                val nestedStruct = (it.nativeType as StructType).definition
                val structType = nestedStruct.className
                if (structType === ANONYMOUS)
                    generateSetters(
                        accessMode,
                        it.nestedMembers,
                        if (it.name === ANONYMOUS) parentSetter else setter,
                        if (it.name === ANONYMOUS) parentMember else member
                    )
                else {
                    printSetterJavadoc(it, indent, "Copies the specified {@link $structType} to the #member field.")
                    if (overrides) println("$indent@Override")
                    println("${indent}public $returnType $setter(${it.annotate(structType)} value) { $n$setter($ADDRESS, value); return this; }")
                    if (nestedStruct.mutable) {
                        printSetterJavadoc(it, indent, "Passes the #member field to the specified {@link java.util.function.Consumer Consumer}.")
                        if (overrides) println("$indent@Override")
                        println("${indent}public $className${if (accessMode === AccessMode.INSTANCE) "" else ".Buffer"} $setter(java.util.function.Consumer<$structType> consumer) { consumer.accept($setter()); return this; }")
                    }
                }
            } else {
                // Setter

                if (it !is StructMemberArray && !it.nativeType.isPointerData) {
                    printSetterJavadoc(it, indent, "Sets the specified value to the #member field.")
                    if (overrides) println("$indent@Override")
                    println("${indent}public $returnType $setter(${it.annotate(it.nativeType.javaMethodType)} value) { $n$setter($ADDRESS, ${if (it.nativeType.mapping.isPseudoBoolean()) 
                        "value ? 1 : 0".let { expr ->
                            if (it.nativeType.mapping == PrimitiveMapping.BOOLEAN2) "(short)($expr)" else expr
                        }
                    else "value"
                    }); return this; }")
                }

                // Alternative setters

                if (it is StructMemberArray) {
                    if (it.nativeType.dereference is StructType) {
                        val nestedStruct: Struct
                        val structType = it.nativeType.javaMethodType
                        val retType = "$structType${if (getReferenceMember<AutoSizeIndirect>(it.name) == null) "" else ".Buffer"}"
                        if (it.nativeType is PointerType<*>) {
                            nestedStruct = (it.nativeType.dereference as StructType).definition

                            printSetterJavadoc(it, indent, "Copies the specified {@link PointerBuffer} to the #member field.")
                            if (overrides) println("$indent@Override")
                            println("${indent}public $returnType $setter(${it.annotate("PointerBuffer")} value) { $n$setter($ADDRESS, value); return this; }")
                            printSetterJavadoc(it, indent, "Copies the address of the specified {@link $retType} at the specified index of the #member field.")
                        } else {
                            nestedStruct = (it.nativeType as StructType).definition

                            printSetterJavadoc(it, indent, "Copies the specified {@link $structType.Buffer} to the #member field.")
                            if (overrides) println("$indent@Override")
                            println("${indent}public $returnType $setter(${it.annotate("$structType.Buffer")} value) { $n$setter($ADDRESS, value); return this; }")
                            printSetterJavadoc(it, indent, "Copies the specified {@link $structType} at the specified index of the #member field.")
                        }
                        if (overrides) println("$indent@Override")
                        println("${indent}public $returnType $setter(int index, ${it.annotate(retType, it.nativeType)} value) { $n$setter($ADDRESS, index, value); return this; }")

                        if (nestedStruct.mutable) {
                            if (it.nativeType !is PointerType<*>) {
                                printSetterJavadoc(it, indent, "Passes the #member field to the specified {@link java.util.function.Consumer Consumer}.")
                                if (overrides) println("$indent@Override")
                                println("${indent}public $className${if (accessMode === AccessMode.INSTANCE) "" else ".Buffer"} $setter(java.util.function.Consumer<$structType.Buffer> consumer) { consumer.accept($setter()); return this; }")
                            }
                            printSetterJavadoc(it, indent, "Passes the element at {@code index} of the #member field to the specified {@link java.util.function.Consumer Consumer}.")
                            if (overrides) println("$indent@Override")
                            println("${indent}public $className${if (accessMode === AccessMode.INSTANCE) "" else ".Buffer"} $setter(int index, java.util.function.Consumer<${if (it.isNullable) retType.nullable else retType}> consumer) { consumer.accept($setter(index)); return this; }")
                        }
                    } else if (it.nativeType is CharType) {
                        printSetterJavadoc(it, indent, "Copies the specified encoded string to the #member field.")
                        if (overrides) println("$indent@Override")
                        println("${indent}public $returnType $setter(${it.annotate("ByteBuffer")} value) { $n$setter($ADDRESS, value); return this; }")
                    } else {
                        val bufferType = it.primitiveMapping.toPointer.javaMethodName
                        printSetterJavadoc(it, indent, "Copies the specified {@link $bufferType} to the #member field.")
                        if (overrides) println("$indent@Override")
                        println("${indent}public $returnType $setter(${it.annotate(bufferType)} value) { $n$setter($ADDRESS, value); return this; }")
                        printSetterJavadoc(it, indent, "Sets the specified value at the specified index of the #member field.")
                        if (overrides) println("$indent@Override")
                        println("${indent}public $returnType $setter(int index, ${it.annotate(it.nativeType.javaMethodType, it.nativeType)} value) { $n$setter($ADDRESS, index, ${
                            if (it.nativeType.isPointerData) "memAddressSafe(value)" else "value"
                        }); return this; }")
                    }
                } else if (it.nativeType is CharSequenceType) {
                    printSetterJavadoc(it, indent, "Sets the address of the specified encoded string to the #member field.")
                    if (overrides) println("$indent@Override")
                    println("${indent}public $returnType $setter(${it.annotate("ByteBuffer")} value) { $n$setter($ADDRESS, value); return this; }")
                } else if (it.nativeType.isPointerData) {
                    val pointerType = it.nativeType.javaMethodType
                    if ((it.nativeType as PointerType<*>).elementType is StructType && it.isStructBuffer) {
                        printSetterJavadoc(it, indent, "Sets the address of the specified {@link $pointerType.Buffer} to the #member field.")
                        if (overrides) println("$indent@Override")
                        println("${indent}public $returnType $setter(${it.annotate("$pointerType.Buffer")} value) { $n$setter($ADDRESS, value); return this; }")
                    } else {
                        printSetterJavadoc(it, indent, "Sets the address of the specified {@link $pointerType} to the #member field.")
                        if (overrides) println("$indent@Override")
                        println("${indent}public $returnType $setter(${it.annotate(pointerType)} value) { $n$setter($ADDRESS, value); return this; }")
                    }
                }

                if (it.has<Expression>()) {
                    val javadoc: String
                    val expression = it.get<Expression>().value.let { expression ->
                        if (expression.startsWith("#")) {
                            if (expression.endsWith(')')) {
                                throw NotImplementedError()
                            }
                            val token = Generator.tokens[module]!![expression.substring(1)]!!
                            javadoc = processDocumentation("Sets the $expression value to the \\#member field.")
                            token
                        } else {
                            javadoc = "Sets the default value to the #member field."
                            expression
                        }
                    }
                    printSetterJavadoc(it, indent, javadoc)
                    if (overrides) println("$indent@Override")
                    println("${indent}public $returnType $setter\$Default() { return $setter(${expression.replace('#', '.')}); }")
                }

                if (it.has<PointerSetter>()) {
                    val pointerSetter = it.get<PointerSetter>()
                    pointerSetter.types.forEach { type ->
                        val hasOverrideAnnotation = overrides && alias[member].let { member ->
                            member.has<PointerSetter>() && member.get<PointerSetter>().types.contains(type)
                        }
                        if (pointerSetter.prepend) {
                            printSetterJavadoc(it, indent, "Prepends the specified {@link $type} value to the {@code $setter} chain.")
                            if (hasOverrideAnnotation) println("$indent@Override")
                            println("${indent}public $returnType $setter($type value) { return this.$setter(value.${pointerSetter.targetSetter ?: setter}(this.$setter()).address()); }")
                        } else {
                            printSetterJavadoc(it, indent, "Sets the address of the specified {@link $type} value to the #member field.")
                            if (hasOverrideAnnotation) println("$indent@Override")
                            println("${indent}public $returnType $setter($type value) { return $setter(value.address()); }")
                        }
                    }
                }
            }
        }
    }

    private fun PrintWriter.generateStaticGetters(
        members: Sequence<StructMember>,
        parentStruct: Struct? = null,
        parentGetter: String = "",
        parentField: String = ""
    ) {
        members.forEach {
            val getter = it.field(parentGetter)
            val field = getFieldOffset(it, parentStruct, parentField)
            val access = if (it.public) "public " else ""

            if (it.isNestedStruct) {
                val nestedStruct = (it.nativeType as StructType).definition
                val structType = nestedStruct.className
                if (structType === ANONYMOUS)
                    generateStaticGetters(
                        it.nestedMembers, nestedStruct,
                        if (it.name === ANONYMOUS) parentGetter else getter,
                        if (it.name === ANONYMOUS) parentField else field
                    )
                else {
                    if (it.public)
                        println("$t/** Unsafe version of {@link #$getter}. */")
                    println("${t}${access}static $structType n$getter(long $STRUCT) { return $structType.create($STRUCT + $field); }")
                }
            } else {
                // Getter

                if (it !is StructMemberArray && !it.nativeType.isPointerData) {
                    if (it.public)
                        println("$t/** Unsafe version of {@link #$getter}. */")
                    if (it.nativeType is FunctionType) {
                        println("${t}${access}static ${it.nullable(it.nativeType.className)} n$getter(long $STRUCT) { return ${it.construct(it.nativeType.className)}(memGetAddress($STRUCT + $field)); }")
                    } else if (it.getter != null) {
                        println("${t}${access}static ${it.nativeType.nativeMethodTypeData} n$getter(long $STRUCT) { return ${it.getter}; }")
                    } else if (it.bits != -1) {
                        println("${t}${access}static native ${it.nativeType.nativeMethodTypeData} n$getter(long $STRUCT);")
                    } else {
                        val javaType = it.nativeType.nativeMethodTypeData

                        print("${t}${access}static $javaType n$getter(long $STRUCT) { return ${getBufferMethod("Get", it, javaType)}$STRUCT + $field)")
                        if (it.nativeType.mapping === PrimitiveMapping.BOOLEAN)
                            print(" != 0")
                        println("; }")
                    }
                }

                // Alternative getters

                if (it is StructMemberArray) {
                    if (it.nativeType.dereference is StructType) {
                        val nestedStruct = it.nativeType.javaMethodType
                        val capacity = getAutoSizeExpression(it.name) ?: it.size
                        if (it.nativeType is PointerType<*>) {
                            val autoSizeIndirect = getReferenceMember<AutoSizeIndirect>(it.name)

                            if (it.public)
                                println("$t/** Unsafe version of {@link #$getter}. */")
                            println("${t}${access}static PointerBuffer n$getter(long $STRUCT) { return ${it.mem("PointerBuffer")}($STRUCT + $field, $capacity); }")
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$getter(int) $getter}. */")
                            println("${t}${access}static ${it.nullable("$nestedStruct${if (autoSizeIndirect == null) "" else ".Buffer"}")} n$getter(long $STRUCT, int index) {")
                            println("$t${t}return ${it.construct(nestedStruct)}(memGetAddress($STRUCT + $field + check(index, $capacity) * POINTER_SIZE)${
                                if (autoSizeIndirect == null) "" else ", n${autoSizeIndirect.name}($STRUCT)"
                            });")
                            println("$t}")
                        } else {
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$getter}. */")
                            println("${t}${access}static $nestedStruct.Buffer n$getter(long $STRUCT) { return ${it.construct(nestedStruct)}($STRUCT + $field, $capacity); }")
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$getter(int) $getter}. */")
                            println("${t}${access}static ${it.nullable(nestedStruct)} n$getter(long $STRUCT, int index) {")
                            println("$t${t}return ${it.construct(nestedStruct)}($STRUCT + $field + check(index, $capacity) * $nestedStruct.SIZEOF);")
                            println("$t}")
                        }
                    } else if (it.nativeType is CharType) {
                        val mapping = it.nativeType.mapping
                        val capacity = getAutoSizeExpression(it.name) ?: it.getCheckExpression()
                        val byteSize = capacity ?: if (mapping.bytes == 1) it.size else "${it.size} * ${mapping.bytes}"

                        if (it.public)
                            println("$t/** Unsafe version of {@link #$getter}. */")
                        println("${t}${access}static ByteBuffer n$getter(long $STRUCT) { return memByteBuffer($STRUCT + $field, $byteSize); }")
                        if (it.public)
                            println("$t/** Unsafe version of {@link #${getter}String}. */")
                        println("${t}${access}static String n${getter}String(long $STRUCT) { return mem${mapping.charset}(${if (capacity != null) "n$getter($STRUCT)" else "$STRUCT + $field"}); }")
                    } else {
                        val mapping = it.primitiveMapping
                        val bufferType = mapping.toPointer.javaMethodName

                        if (it.public)
                            println("$t/** Unsafe version of {@link #$getter}. */")
                        println("${t}${access}static $bufferType n$getter(long $STRUCT) { return ${it.mem(bufferType)}($STRUCT + $field, ${getAutoSizeExpression(it.name) ?: it.size}); }")

                        val javaType = it.nativeType.nativeMethodTypeData

                        if (it.public)
                            println("$t/** Unsafe version of {@link #$getter(int) $getter}. */")
                        println("${t}${access}static $javaType n$getter(long $STRUCT, int index) {")
                        print("$t${t}return ${getBufferMethod("Get", it, javaType)}$STRUCT + $field + check(index, ${it.size}) * ${mapping.bytesExpression})")
                        if (it.nativeType.mapping === PrimitiveMapping.BOOLEAN)
                            print(" != 0")
                        println(";\n$t}")
                    }
                } else if (it.nativeType is CharSequenceType) {
                    val mapping = it.nativeType.charMapping
                    if (it.public)
                        println("$t/** Unsafe version of {@link #$getter}. */")
                    val capacity = getAutoSizeExpression(it.name)
                    if (capacity == null) {
                        println("${t}${access}static ${it.nullable("ByteBuffer")} n$getter(long $STRUCT) { return ${it.mem("ByteBufferNT${mapping.bytes}")}(memGetAddress($STRUCT + $field)); }")
                        if (it.public)
                            println("$t/** Unsafe version of {@link #${getter}String}. */")
                        println("${t}${access}static ${it.nullable("String")} n${getter}String(long $STRUCT) { return ${it.mem(mapping.charset)}(memGetAddress($STRUCT + $field)); }")
                    } else {
                        println("${t}${access}static ${it.nullable("ByteBuffer")} n$getter(long $STRUCT) { return ${it.mem("ByteBuffer")}(memGetAddress($STRUCT + $field), $capacity); }")
                        if (it.public)
                            println("$t/** Unsafe version of {@link #${getter}String}. */")
                        println("${t}${access}static ${it.nullable("String")} n${getter}String(long $STRUCT) { return ${it.mem(mapping.charset)}(memGetAddress($STRUCT + $field), $capacity); }")
                    }
                } else if (it.nativeType.isPointerData) {
                    val returnType = it.nativeType.javaMethodType
                    if (it.nativeType.dereference is StructType) {
                        if (it.public)
                            println("$t/** Unsafe version of {@link #$getter}. */")
                        println(if (it.isStructBuffer) {
                            val capacity = getAutoSizeExpression(it.name) ?: it.getCheckExpression()

                            if (capacity == null)
                                "${t}${access}static ${it.nullable("$returnType.Buffer")} n$getter(long $STRUCT, int $BUFFER_CAPACITY_PARAM) { return ${it.construct(returnType)}(memGetAddress($STRUCT + $field), $BUFFER_CAPACITY_PARAM); }"
                            else
                                "${t}${access}static ${it.nullable("$returnType.Buffer")} n$getter(long $STRUCT) { return ${it.construct(returnType)}(memGetAddress($STRUCT + $field), $capacity); }"
                        } else
                            "${t}${access}static ${it.nullable(returnType)} n$getter(long $STRUCT) { return ${it.construct(returnType)}(memGetAddress($STRUCT + $field)); }"
                        )
                    } else {
                        val capacity = getAutoSizeExpression(it.name) ?: it.getCheckExpression()

                        if (capacity == null) {
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$getter(int) $getter}. */")
                            println("${t}${access}static ${it.nullable(returnType)} n$getter(long $STRUCT, int $BUFFER_CAPACITY_PARAM) { return ${it.mem(returnType)}(memGetAddress($STRUCT + $field), $BUFFER_CAPACITY_PARAM); }")
                        } else {
                            if (it.public)
                                println("$t/** Unsafe version of {@link #$getter() $getter}. */")
                            println("${t}${access}static ${it.nullable(returnType)} n$getter(long $STRUCT) { return ${it.mem(returnType)}(memGetAddress($STRUCT + $field), $capacity); }")
                        }
                    }
                }
            }
        }
    }

    private fun PrintWriter.generateGetterAnnotations(indent: String, member: StructMember, type: String, nativeType: NativeType = member.nativeType) {
        nativeType.annotation(type).let {
            if (it != null)
                println("$indent$it")
        }
    }

    private fun PrintWriter.generateGetters(
        accessMode: AccessMode,
        members: Sequence<StructMember>,
        parentGetter: String = "",
        parentMember: String = ""
    ) {
        val n = if (accessMode === AccessMode.INSTANCE) "n" else "$className.n"
        members.forEach {
            val getter = it.field(parentGetter)
            val member = it.fieldName(parentMember)

            val indent = accessMode.indent

            if (it.isNestedStruct) {
                val structType = it.nativeType.javaMethodType
                if (structType === ANONYMOUS)
                    generateGetters(
                        accessMode,
                        it.nestedMembers,
                        if (it.name === ANONYMOUS) parentGetter else getter,
                        if (it.name === ANONYMOUS) parentMember else member
                    )
                else {
                    printGetterJavadoc(indent, "@return a {@link $structType} view of the #member field.", member)
                    generateGetterAnnotations(indent, it, structType)
                    println("${indent}public ${it.nullable(structType)} $getter() { return $n$getter($ADDRESS); }")
                }
            } else {
                // Getter

                if (it !is StructMemberArray && !it.nativeType.isPointerData) {
                    val returnType = when (it.nativeType) {
                        is FunctionType       -> it.nativeType.className
                        is WrappedPointerType -> "long"
                        else                  -> it.nativeType.javaMethodType
                    }
                    printGetterJavadoc(indent, "@return the value of the #member field.", member)
                    generateGetterAnnotations(indent, it, returnType)
                    println("${indent}public ${it.nullable(returnType)} $getter() { return $n$getter($ADDRESS)${if (it.nativeType.mapping.isPseudoBoolean()) " != 0" else ""}; }")
                }

                // Alternative getters

                if (it is StructMemberArray) {
                    if (it.nativeType.dereference is StructType) {
                        val structType = it.nativeType.javaMethodType
                        if (it.nativeType is PointerType<*>) {
                            printGetterJavadoc(indent, "@return a {@link PointerBuffer} view of the #member field.", member)
                            generateGetterAnnotations(indent, it, "PointerBuffer", it.arrayType)
                            println("${indent}public PointerBuffer $getter() { return $n$getter($ADDRESS); }")

                            val retType = "$structType${if (getReferenceMember<AutoSizeIndirect>(it.name) == null) "" else ".Buffer"}"
                            printGetterJavadoc(indent, "@return a {@link $structType} view of the pointer at the specified index of the #member field.", member)
                            generateGetterAnnotations(indent, it, retType)
                            println("${indent}public ${it.nullable(retType)} $getter(int index) { return $n$getter($ADDRESS, index); }")
                        } else {
                            printGetterJavadoc(indent, "@return a {@link $structType}.Buffer view of the #member field.", member)
                            generateGetterAnnotations(indent, it, "$structType.Buffer", it.arrayType)
                            println("${indent}public ${it.nullable("$structType.Buffer")} $getter() { return $n$getter($ADDRESS); }")
                            printGetterJavadoc(indent, "@return a {@link $structType} view of the struct at the specified index of the #member field.", member)
                            generateGetterAnnotations(indent, it, structType)
                            println("${indent}public ${it.nullable(structType)} $getter(int index) { return $n$getter($ADDRESS, index); }")
                        }
                    } else if (it.nativeType is CharType) {
                        printGetterJavadoc(indent, "@return a {@link ByteBuffer} view of the #member field.", member)
                        generateGetterAnnotations(indent, it, "ByteBuffer", it.arrayType)
                        println("${indent}public ${it.nullable("ByteBuffer")} $getter() { return $n$getter($ADDRESS); }")
                        printGetterJavadoc(indent, "@return the null-terminated string stored in the #member field.", member)
                        generateGetterAnnotations(indent, it, "String", it.arrayType)
                        println("${indent}public ${it.nullable("String")} ${getter}String() { return $n${getter}String($ADDRESS); }")
                    } else {
                        val bufferType = it.primitiveMapping.toPointer.javaMethodName
                        printGetterJavadoc(indent, "@return a {@link $bufferType} view of the #member field.", member)
                        generateGetterAnnotations(indent, it, bufferType, it.arrayType)
                        println("${indent}public ${it.nullable(bufferType)} $getter() { return $n$getter($ADDRESS); }")
                        printGetterJavadoc(indent, "@return the value at the specified index of the #member field.", member)
                        generateGetterAnnotations(indent, it, it.nativeType.nativeMethodTypeData)
                        println("${indent}public ${it.nullable(it.nativeType.nativeMethodTypeData)} $getter(int index) { return $n$getter($ADDRESS, index); }")
                    }
                } else if (it.nativeType is CharSequenceType) {
                    printGetterJavadoc(indent, "@return a {@link ByteBuffer} view of the null-terminated string pointed to by the #member field.", member)
                    generateGetterAnnotations(indent, it, "ByteBuffer")
                    println("${indent}public ${it.nullable("ByteBuffer")} $getter() { return $n$getter($ADDRESS); }")
                    printGetterJavadoc(indent, "@return the null-terminated string pointed to by the #member field.", member)
                    generateGetterAnnotations(indent, it, "String")
                    println("${indent}public ${it.nullable("String")} ${getter}String() { return $n${getter}String($ADDRESS); }")
                } else if (it.nativeType.isPointerData) {
                    val returnType = it.nativeType.javaMethodType
                    if (it.nativeType.dereference is StructType) {
                        if (it.isStructBuffer) {
                            if (getReferenceMember<AutoSizeMember>(it.name) == null && !it.has<Check>()) {
                                printGetterJavadoc(indent, "@return a {@link $returnType.Buffer} view of the struct array pointed to by the #member field.", member)
                                generateGetterAnnotations(indent, it, "$returnType.Buffer")
                                println("${indent}public ${it.nullable("$returnType.Buffer")} $getter(int $BUFFER_CAPACITY_PARAM) { return $n$getter($ADDRESS, $BUFFER_CAPACITY_PARAM); }")
                            } else {
                                printGetterJavadoc(indent, "@return a {@link $returnType.Buffer} view of the struct array pointed to by the #member field.", member)
                                generateGetterAnnotations(indent, it, "$returnType.Buffer")
                                println("${indent}public ${it.nullable("$returnType.Buffer")} $getter() { return $n$getter($ADDRESS); }")
                            }
                        } else {
                            printGetterJavadoc(indent, "@return a {@link $returnType} view of the struct pointed to by the #member field.", member)
                            generateGetterAnnotations(indent, it, returnType)
                            println("${indent}public ${it.nullable(returnType)} $getter() { return $n$getter($ADDRESS); }")
                        }
                    } else {
                        if (getReferenceMember<AutoSizeMember>(it.name) == null && !it.has<Check>()) {
                            printGetterJavadoc(indent, "@return a {@link $returnType} view of the data pointed to by the #member field.", member)
                            generateGetterAnnotations(indent, it, returnType)
                            println("${indent}public ${it.nullable(returnType)} $getter(int $BUFFER_CAPACITY_PARAM) { return $n$getter($ADDRESS, $BUFFER_CAPACITY_PARAM); }")
                        } else {
                            printGetterJavadoc(indent, "@return a {@link $returnType} view of the data pointed to by the #member field.", member)
                            generateGetterAnnotations(indent, it, returnType)
                            println("${indent}public ${it.nullable(returnType)} $getter() { return $n$getter($ADDRESS); }")
                        }
                    }
                }
            }
        }
    }

    private fun getBufferMethod(type: String, member: StructMember, javaType: String) = if (member.nativeType.isPointer)
        "mem${type}Address("
    else if (member.nativeType.mapping === PrimitiveMapping.CLONG) {
        if (type == "Get" && member.nativeType is IntegerType && member.nativeType.unsigned)
            "memGetCULong("
        else
            "mem${type}CLong("
    } else
        "mem$type${
        bufferMethodMap[javaType] ?: throw UnsupportedOperationException("Unsupported struct member java type: $className.${member.name} ($javaType)")
        }("

    override val skipNative get() = !nativeLayout && members.isNotEmpty() && members.none { it.bits != -1 && it.getter == null }

    override fun PrintWriter.generateNative() {
        print(HEADER)

        nativeImport("<stddef.h>")
        nativeDirective(
            """#ifdef LWJGL_WINDOWS
    #define alignof __alignof
#else
    #include <stdalign.h>
#endif""")

        preamble.printNative(this)

        println("""
EXTERN_C_ENTER

JNIEXPORT jint JNICALL Java_${nativeFileNameJNI}_offsets(JNIEnv *$JNIENV, jclass clazz, jlong bufferAddress) {
    jint *buffer = (jint *)(uintptr_t)bufferAddress;

    UNUSED_PARAMS($JNIENV, clazz)
""")

        if (virtual) {
            // NOTE: Assumes a plain struct definition (no nested structs, no unions)
            println("${t}typedef struct $nativeName {")
            for (m in members) {
                print("$t$t${m.nativeType.name}")
                println(" ${m.name};")
            }
            println("$t} $nativeName;\n")
        }

        var index = 0
        if (members.isNotEmpty()) {
            index = generateNativeMembers(members)
            if (index != 0) {
                println()
            }
        }
        print(
            """    buffer[$index] = alignof($nativeName);

    return sizeof($nativeName);
}""")
        generateNativeGetters(members)
        generateNativeSetters(mutableMembers())
        println("""

EXTERN_C_EXIT""")
    }

    private fun PrintWriter.generateNativeMembers(members: List<StructMember>, offset: Int = 0, prefix: String = ""): Int {
        var index = offset
        members.forEach {
            if (it.name === ANONYMOUS && it.isNestedStruct) {
                index = generateNativeMembers((it.nativeType as StructType).definition.members, index + 1, prefix) // recursion
            } else if (it is StructMemberPadding) {
                index++
            } else if (it.bits == -1) {
                println("${t}buffer[$index] = (jint)offsetof($nativeName, $prefix${if (it.has<NativeName>()) it.get<NativeName>().nativeName else it.name});")
                index++

                if (it.isNestedStruct) {
                    // Output nested structs
                    val structType = it.nativeType as StructType
                    if (structType.name === ANONYMOUS)
                        index = generateNativeMembers(structType.definition.members, index, prefix = "$prefix${it.name}.") // recursion
                }
            }
        }
        return index
    }

    private fun PrintWriter.generateNativeGetters(members: List<StructMember>, prefix: String = "") {
        members.forEach {
            if (it.name === ANONYMOUS && it.isNestedStruct) {
                generateNativeGetters((it.nativeType as StructType).definition.members, prefix) // recursion
            } else if (it.isNestedStruct) {
                // Output nested structs
                val structType = it.nativeType as StructType
                if (structType.name === ANONYMOUS)
                    generateNativeGetters(structType.definition.members, "$prefix${it.name}.") // recursion
            } else if (it.bits != -1 && it.getter == null) {
                val signature = "${nativeFileNameJNI}_n${"${prefix.replace('.', '_')}${it.name}".asJNIName}__J"
                print("""

JNIEXPORT ${it.nativeType.jniFunctionType} JNICALL Java_$signature(JNIEnv *$JNIENV, jclass clazz, jlong bufferAddress) {
    UNUSED_PARAMS($JNIENV, clazz)
    $nativeName *buffer = ($nativeName *)(uintptr_t)bufferAddress;
    return (${it.nativeType.jniFunctionType})buffer->$prefix${it.name};
}""")
            }
        }
    }

    private fun PrintWriter.generateNativeSetters(members: Sequence<StructMember>, prefix: String = "") {
        members.forEach {
            if (it.name === ANONYMOUS && it.isNestedStruct) {
                generateNativeSetters((it.nativeType as StructType).definition.mutableMembers(), prefix) // recursion
            } else if (it.isNestedStruct) {
                // Output nested structs
                val structType = it.nativeType as StructType
                if (structType.name === ANONYMOUS)
                    generateNativeSetters(structType.definition.mutableMembers(), "$prefix${it.name}.") // recursion
            } else if (it.bits != -1 && it.setter == null) {
                val signature = "${nativeFileNameJNI}_n${"${prefix.replace('.', '_')}${it.name}".asJNIName}__J${it.nativeType.jniSignatureStrict}"
                print("""

JNIEXPORT void JNICALL Java_$signature(JNIEnv *$JNIENV, jclass clazz, jlong bufferAddress, ${it.nativeType.jniFunctionType} value) {
    UNUSED_PARAMS($JNIENV, clazz)
    $nativeName *buffer = ($nativeName *)(uintptr_t)bufferAddress;
    buffer->$prefix${it.name} = (${it.nativeType.name})value;
}""")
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
    nativeSubPath: String = "",
    nativeName: String = className,
    virtual: Boolean = false,
    mutable: Boolean = true,
    alias: StructType? = null,
    parentStruct: StructType? = null,
    nativeLayout: Boolean = false,
    skipBuffer: Boolean = false,
    setup: (Struct.() -> Unit)? = null
): StructType =
    Struct(
        module, className, nativeSubPath, nativeName, false,
        virtual, mutable, alias?.definition, parentStruct?.definition, nativeLayout, !skipBuffer
    ).init(setup)

fun union(
    module: Module,
    className: String,
    nativeSubPath: String = "",
    nativeName: String = className,
    virtual: Boolean = false,
    mutable: Boolean = true,
    alias: StructType? = null,
    parentStruct: StructType? = null,
    nativeLayout: Boolean = false,
    skipBuffer: Boolean = false,
    setup: (Struct.() -> Unit)? = null
): StructType =
    Struct(
        module, className, nativeSubPath, nativeName, true,
        virtual, mutable, alias?.definition, parentStruct?.definition, nativeLayout, !skipBuffer
    ).init(setup)