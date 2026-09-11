/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

/** A parameter or return value. */
interface QualifiedType {
    val nativeType: NativeType
}

internal val QualifiedType.hasUnsafe
    get() = (nativeType is PointerType<*> && (nativeType.mapping !== PointerMapping.OPAQUE_POINTER || nativeType is FunctionType)) || nativeType is StructType

internal val QualifiedType.isBufferPointer
    get() = nativeType.let { it is PointerType<*> && it.mapping !== PointerMapping.OPAQUE_POINTER && it.elementType !is StructType }

internal val QualifiedType.javaMethodType
    get() = nativeType.javaMethodType

class ReturnValue private constructor(override val nativeType: NativeType) : QualifiedType {

    constructor(nativeType: VoidType) : this(nativeType as NativeType)
    constructor(nativeType: DataType) : this(nativeType as NativeType)

    override fun hashCode() = RESULT.hashCode()

    override fun equals(other: Any?) = other === this || (other is ReturnValue && other.nativeType == this.nativeType)

    // --- [ Helper functions & properties ] ---

    internal val isSpecial
        get() = hasUnsafe || nativeType.mapping.isPseudoBoolean()

    internal val isVoid
        get() = nativeType.mapping === TypeMapping.VOID

    internal val isStructValue
        get() = nativeType is StructType

    internal fun toNativeType(binding: APIBinding?) =
        if (binding == null || isStructValue) nativeType.name else nativeType.abiType

}

class Parameter(
    override val nativeType: NativeType,
    val name: String
) : ModifierTarget<ParameterModifier>(), QualifiedType {

    init {
        require(name.isNotEmpty()) {
            "Parameter name cannot be empty."
        }
    }

    override fun hashCode() = name.hashCode()

    override fun equals(other: Any?) = other === this || (other is Parameter && other.name == this.name)

    // --- [ Helper functions & properties ] ----

    internal val isSpecial
        get() = hasUnsafe || when (nativeType.mapping) {
            PointerMapping.OPAQUE_POINTER -> (nativeType is WrappedPointerType || !has(nullable)) && this !== JNI_ENV
            PrimitiveMapping.BOOLEAN2     -> true
            PrimitiveMapping.BOOLEAN4     -> true
            else                          -> false
        } || modifiers.any { (_, value) -> value.isSpecial }

    private val NativeType.isInput: Boolean
        get() =
            this !is PointerType<*> ||
            this.elementType.name.endsWith(" const") ||
            this.elementType is PointerType<*> && this.elementType.isInput

    val isInput
        get() = nativeType.isInput || has<Input>()

    /** Returns true if this is an output parameter with the AutoSizeResult modifier. */
    internal val isAutoSizeResultOut
        get() = has<AutoSizeResultParam>() && !isInput

    internal fun toNativeType(binding: APIBinding?, pointerMode: Boolean = false) =
        if (binding == null || this === JNI_ENV || nativeType is StructType)
            nativeType.name.let {
                if (pointerMode && nativeType is StructType) "$it *" else it
            }
        else if (nativeType.mapping === PrimitiveMapping.POINTER || nativeType is PointerType<*>)
            "uintptr_t"
        else
            nativeType.abiType

    override fun validate(modifier: ParameterModifier) = modifier.validate(this)

    internal fun copy(nativeType: NativeType = this.nativeType) = Parameter(
        nativeType,
        name
    ).copyModifiers(this)

    private fun copyModifiers(other: Parameter): Parameter {
        if (other.hasModifiers())
            this._modifiers = HashMap(other.modifiers)
        return this
    }

}