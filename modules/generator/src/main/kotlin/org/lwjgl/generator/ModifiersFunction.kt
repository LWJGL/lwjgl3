/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

class DependsOn(override val reference: String, val postfix: String? = null) : FunctionModifier, ReferenceModifier {
    override val isSpecial = false
}

/** Selects a named FFM binding interface and its instance, optionally overriding the Java method name and native symbol prefix. */
data class FFMBinding(
    val interfaceName: String,
    val instanceName: String,
    val extends: String? = null,
    val prefix: String? = null
) : FunctionModifier {
    override val isSpecial = false

    init {
        for (name in listOfNotNull(interfaceName, instanceName)) {
            require(name.isNotEmpty() && name[0].isJavaIdentifierStart() && name.all { it.isJavaIdentifierPart() } && name !in JAVA_KEYWORDS) {
                "Invalid FFM binding identifier: $name"
            }
        }
        require(interfaceName != "Binding" && instanceName != "$" && interfaceName != instanceName) {
            "Named FFM bindings must have distinct interface and instance names, separate from Binding and $."
        }
    }

    override fun validate(func: Func) {
        require(func.hasFFM) {
            "Named FFM bindings require a direct FFM binding."
        }
    }
}

/**
 * Marks the start of a variadic function's arguments. The index counts native arguments, excluding the function address and other synthetic parameters.
 *
 * The index may equal the native argument count when no variadic arguments are passed. Variadic arguments must use their promoted C types.
 */
class Variadic(val firstVariadicArg: Int) : FunctionModifier {
    override val isSpecial = false

    override fun validate(func: Func) {
        require(func.hasFFM) {
            "Variadic functions require a direct FFM binding."
        }

        val parameters = func.getNativeParams(withExplicitFunctionAddress = false, withCaptureCallState = false).toList()
        require(firstVariadicArg in 0..parameters.size) {
            "Invalid first variadic argument index for ${func.name}: $firstVariadicArg"
        }

        parameters
            .drop(firstVariadicArg)
            .forEach {
                require(
                    when (it.nativeType.mapping) {
                        PrimitiveMapping.BOOLEAN, PrimitiveMapping.BOOLEAN2,
                        PrimitiveMapping.BYTE, PrimitiveMapping.SHORT, PrimitiveMapping.USHORT,
                        PrimitiveMapping.FLOAT -> false

                        else                   -> true
                    }
                ) {
                    "Variadic argument ${func.name}.${it.name} must use its promoted C type."
                }
            }
    }
}

/**
 * Marks a variadic function that LWJGL does not bind, because the types of its variadic arguments depend on its other arguments, e.g. on a printf-style
 * format string. The template declares the fixed parameters only.
 *
 * The Java method throws `UnsupportedOperationException` and is annotated with `org.lwjgl.system.UnboundVariadic`, which documents how to bind the function
 * with a custom FFM interface.
 */
object UnboundVariadic : FunctionModifier {
    override val isSpecial = false

    override fun validate(func: Func) {
        require(!func.has<Variadic>()) {
            "Unbound variadic functions cannot declare variadic arguments: ${func.name}"
        }
        require(func.hasFFM && !func.hasNativeShim && !func.hasFFMFunctionAddress) {
            "Unbound variadic functions require a direct FFM binding to a library symbol: ${func.name}"
        }
    }
}

/**
 * Marks all generated static overloads with `@Deprecated` when a function is retained for compatibility with older native libraries.
 * The FFM interface and symbol lookup are unaffected.
 */
object DeprecatedFunction : FunctionModifier {
    override val isSpecial = false
}

/**
 * Resolves the function when building capabilities, but allows the extension to be supported if the function is missing.
 * Simple bindings resolve symbols lazily and do not need this modifier.
 */
object IgnoreMissing : FunctionModifier {
    override val isSpecial = false

    override fun validate(func: Func) {
        val capabilities = func.nativeClass.binding?.apiCapabilities
        require(capabilities == APICapabilities.JNI_CAPABILITIES || capabilities == APICapabilities.JAVA_CAPABILITIES) {
            "IgnoreMissing requires a capability-based binding: ${func.name}"
        }
    }
}

/** Defines an expression that should be passed to the getInstance() method. */
class Capabilities(
    /** The expression to pass to the getInstance() method. */
    val expression: String,
    /** If true, getInstance() will not be called and the expression will be assigned to the FUNCTION_ADDRESS variable directly. */
    val override: Boolean = false
) : FunctionModifier {
    override val isSpecial = true
}

enum class ApplyTo(
    private val alternative: Boolean?
) {
    NORMAL(false),
    ALTERNATIVE(true),
    BOTH(null);

    fun filter(alternative: Boolean): Boolean {
        if (this.alternative != null) {
            if (this.alternative != alternative)
                return false
        }
        return true
    }
}

class Code(
    val javaInit: List<Statement> = NO_STATEMENTS,

    val javaBeforeNative: List<Statement> = NO_STATEMENTS,
    val javaAfterNative: List<Statement> = NO_STATEMENTS,
    val javaFinally: List<Statement> = NO_STATEMENTS,

    val nativeBeforeCall: String? = null,
    val nativeCall: String? = null,
    val nativeAfterCall: String? = null
) : FunctionModifier {
    companion object {
        // Used to avoid null checks
        private val NO_STATEMENTS = ArrayList<Statement>(0)
        internal val NO_CODE = Code()
    }

    data class Statement(
        val code: String,
        val applyTo: ApplyTo = ApplyTo.BOTH
    )

    override val isSpecial
        get() =
            NO_STATEMENTS !== javaInit ||
            NO_STATEMENTS !== javaBeforeNative ||
            NO_STATEMENTS !== javaAfterNative ||
            NO_STATEMENTS !== javaFinally

    internal fun hasStatements(statements: List<Statement>, alternative: Boolean) =
        statements !== NO_STATEMENTS && statements.any { (_, applyTo) -> applyTo.filter(alternative) }

    internal fun getStatements(statements: List<Statement>, alternative: Boolean) =
        if (statements === NO_STATEMENTS) statements else statements.filter { (_, applyTo) -> applyTo.filter(alternative) }

    private fun List<Statement>.append(other: List<Statement>) =
        if (this === NO_STATEMENTS && other === NO_STATEMENTS) NO_STATEMENTS else this + other

    private fun String?.append(other: String?) = when {
        this == null  -> other
        other == null -> this
        else          -> "$this\n$other"
    }

    internal fun append(
        javaInit: List<Statement> = NO_STATEMENTS,

        javaBeforeNative: List<Statement> = NO_STATEMENTS,
        javaAfterNative: List<Statement> = NO_STATEMENTS,
        javaFinally: List<Statement> = NO_STATEMENTS,

        nativeBeforeCall: String? = null,
        nativeCall: String? = null,
        nativeAfterCall: String? = null
    ) = Code(
        this.javaInit.append(javaInit),

        this.javaBeforeNative.append(javaBeforeNative),
        this.javaAfterNative.append(javaAfterNative),
        this.javaFinally.append(javaFinally),

        this.nativeBeforeCall.append(nativeBeforeCall),
        this.nativeCall.append(nativeCall),
        this.nativeAfterCall.append(nativeAfterCall)
    )
}

enum class CaptureCallState(val param: Parameter, val code: Code) {
    @Suppress("EnumEntryName")
    errno(
        Check(1)..nullable..Parameter(int.p, "_errno"),
        Code(nativeAfterCall = "${t}if (_errno != NULL) *_errno = errno;")
    ),
    GetLastError(
        Check(1)..nullable..Parameter(
            IntegerType("DWORD", PrimitiveMapping.INT).p,
            "_GetLastError"
        ),
        Code(nativeAfterCall = "${t}if (_GetLastError != NULL) *_GetLastError = GetLastError();")
    );

    companion object {
        internal operator fun get(param: Parameter) = entries.firstOrNull { it.param === param }

        internal fun matches(param: Parameter) =
            param === errno.param ||
            param === GetLastError.param
    }
}

fun statement(code: String, applyTo: ApplyTo = ApplyTo.BOTH): List<Code.Statement> = arrayListOf(Code.Statement(code, applyTo))

/**
 * Marks a function without arguments as a macro.
 *
 * Constant macros are evaluated once. Native bindings export them as constant data, which requires a C constant expression, unless they are evaluated
 * at [runtime] (e.g. `stdin`).
 */
class Macro internal constructor(val function: Boolean, val constant: Boolean, val expression: String? = null, val runtime: Boolean = false) : FunctionModifier {
    companion object {
        internal val CONSTANT = Macro(function = false, constant = true)
        internal val RUNTIME = Macro(function = false, constant = true, runtime = true)
        internal val VARIABLE = Macro(function = false, constant = false)
        internal val FUNCTION = Macro(function = true, constant = false)
    }

    override val isSpecial = false

    override fun validate(func: Func) {
        require(!constant || func.parameters.isEmpty()) {
            "The constant macro modifier can only be applied to functions with no arguments."
        }
    }
}

val macro = Macro.CONSTANT
fun macro(variable: Boolean = false, runtime: Boolean = false) = when {
    variable -> Macro.VARIABLE
    runtime  -> Macro.RUNTIME
    else     -> Macro.FUNCTION
}
fun macro(expression: String) = Macro(function = true, constant = false, expression = expression)

class AccessModifier(val access: Access) : FunctionModifier {
    override val isSpecial = false
}

/** Makes the generated methods private. */
val private = AccessModifier(Access.PRIVATE)
/** Makes the generated methods package private. */
val internal = AccessModifier(Access.INTERNAL)

/** Overrides the native function name. This is useful for functions like Windows functions that have both a Unicode (W suffix) and ANSI version (A suffix). */
class NativeName(val nativeName: String) : FunctionModifier, StructMemberModifier {
    companion object {
        private val EXPRESSION_REGEX = "[ (]".toRegex()
    }

    internal val name get() = if (nativeName.contains(EXPRESSION_REGEX)) nativeName else "\"$nativeName\""

    override val isSpecial = false
}

/** Marks reused functions. */
class Reuse(val source: NativeClass) : FunctionModifier {
    override val isSpecial = false
}

/** Marks a return value as a pointer that should be mapped (wrapped in a buffer of some capacity). */
class MapPointer(
    /** An expression that defines the buffer capacity. */
    val sizeExpression: String,
    /** If true, overloads with an old_buffer parameter will be generated. */
    val oldBufferOverloads: Boolean = false // TODO: remove in LWJGL 4
) : FunctionModifier {
    override val isSpecial = true
    override fun validate(func: Func) {
        require(func.returns.nativeType is PointerType<*>) {
            "The MapPointer modifier can only be applied to functions with pointer return types."
        }
    }
}

class Construct(
    val firstArg: String, // Makes the user specify at least one, else the modifier is pointless
    vararg val otherArgs: String
) : FunctionModifier {
    override val isSpecial = true
    override fun validate(func: Func) {
        require(func.returns.nativeType is WrappedPointerType) {
            "The Construct modifier can only be applied to functions with object return types."
        }
    }
}

/** Returns the address of the return value, instead of the return value itself. Implies Nonnull. */
object Address : FunctionModifier {
    override val isSpecial = false
}

/** Marks a pointer or Java instance return type as non-nullable. */
object Nonnull : FunctionModifier {
    override val isSpecial = false

    override fun validate(func: Func) {
        require(func.returns.nativeType is PointerType<*> || func.returns.nativeType is JObjectType) {
            "The Nonnull modifier can only be applied to functions with pointer or Java instance return types."
        }
    }
}

/** Forces a character sequence return type to be mapped to ByteBuffer instead of String, so that it can be disposed after use. */
object MustBeDisposed/*tentative name*/ : FunctionModifier {
    override val isSpecial = false

    override fun validate(func: Func) {
        require(func.returns.nativeType is CharSequenceType) {
            "The MustBeDisposed modifier can only be applied to functions with character sequence return types."
        }
    }
}