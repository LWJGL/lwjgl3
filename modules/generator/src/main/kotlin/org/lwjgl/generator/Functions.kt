/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaExpr.*
import org.lwjgl.generator.JavaImport.*
import java.io.*

/*
 * Each overload starts with the native signature, selects parameter and return transformations,
 * then lowers them to a JavaMethod. Rendering the method completes it before the next overload.
 */

// Global definitions

internal const val ADDRESS = "address()"

const val RESULT = "__result"
internal const val ANONYMOUS = "*" // invalid character in Java identifiers
internal const val POINTER_POSTFIX = "Address"
internal const val MAP_OLD = "old_buffer"
internal const val MAP_LENGTH = "length"
const val FUNCTION_ADDRESS = "__functionAddress"

internal const val JNIENV = "__env"
private val ORIGINAL = Regex.fromLiteral($$"$original")

/** Special parameter that generates an explicit function address parameter. */
val EXPLICIT_FUNCTION_ADDRESS = Parameter(opaque_p, FUNCTION_ADDRESS)
/** Special parameter that will accept the JNI function's JNIEnv* parameter. Hidden in Java code. */
val JNI_ENV = Parameter("JNIEnv".opaque.p, JNIENV)

// --- [ Native class functions ] ---

class Func(
    val returns: ReturnValue,
    val simpleName: String,
    val name: String,
    val nativeClass: NativeClass,
    vararg val parameters: Parameter
) : ModifierTarget<FunctionModifier>() {

    private val paramMap = HashMap<String, Parameter>()

    init {
        for (param in parameters)
            paramMap[param.name] = param

        validate()
    }

    private var ifDirective: String? = null
    internal var exportIf: (NativeBuild) -> Boolean = { true }
        private set

    /** Guards native code with a preprocessor directive. Linker export lists need the equivalent build predicate. */
    fun ifDirective(ifDirective: String?, exportIf: (NativeBuild) -> Boolean = { true }) {
        this.ifDirective = ifDirective
        this.exportIf = exportIf
    }

    fun nativePlatform(platform: String) = ifDirective("def LWJGL_${platform.uppercase()}") { it.platform == platform }

    private val hasNativeParams = getNativeParams().any()

    fun getParam(paramName: String) = paramMap[paramName] ?: throw IllegalArgumentException("Referenced parameter does not exist: $simpleName.$paramName")
    inline fun getParams(crossinline predicate: (Parameter) -> Boolean) = parameters.asSequence().filter {
        predicate(it)
    }

    private inline fun getParam(crossinline predicate: (Parameter) -> Boolean) = getParams(predicate).single()
    internal inline fun hasParam(crossinline predicate: (Parameter) -> Boolean) = getParams(predicate).any()

    internal fun getNativeParams(
        withExplicitFunctionAddress: Boolean = true,
        withJNIEnv: Boolean = false,
        withAutoSizeResultParams: Boolean = true,
        withCaptureCallState: Boolean = true
    ) = parameters.asSequence()
        .let { p -> if (withExplicitFunctionAddress) p else p.filter { it !== EXPLICIT_FUNCTION_ADDRESS } }
        .let { p -> if (withJNIEnv) p else p.filter { it !== JNI_ENV } }
        .let { p -> if (withAutoSizeResultParams)
            p.filter { !it.has<Virtual>() }
        else
            p.filter { !((it.has<Virtual>() && !it.has<AutoSizeResultParam>()) || (it.isAutoSizeResultOut && hideAutoSizeResultParam)) }
        }
        .let { p -> if (withCaptureCallState) p else p.filter { !(it === parameters[0] && CaptureCallState.matches(it)) } }

    /** Returns a parameter that has the specified ReferenceModifier with the specified reference. Returns null if no such parameter exists. */
    internal inline fun <reified T> getReferenceParam(reference: String)
        where T : ParameterModifier,
              T : ReferenceModifier = parameters.asSequence().firstOrNull {
        it.has<T>(reference)
    } // Assumes at most 1 parameter will be found that references the specified parameter

    override fun validate(modifier: FunctionModifier) = modifier.validate(this)

    internal fun copyModifiers(other: Func): Func {
        if (other.hasModifiers())
            this._modifiers = HashMap(other.modifiers)
        return this
    }

    val functionAddress get() = if (hasNativeShim) "\"$nativeSymbol\"" else if (has<NativeName>()) get<NativeName>().name else "\"${this.name}\""

    internal val hasNativeShim get() = nativeClass.binding is NativeBinding && !has<Reuse>() && !has<Macro> { expression != null }
    /** Native bindings export constant macros as constant data, which their FFM bindings read with FFMConstant. */
    internal val hasNativeConstant get() = hasNativeShim && has<Macro> { constant && !runtime }
    /** Other simple bindings read runtime constants from the data that the library exports, also with FFMConstant. */
    internal val hasLibraryConstant
        get() = nativeClass.binding is SimpleBinding && nativeClass.binding !is NativeBinding && has<Macro> { constant && runtime } && !has<Address>()
    internal val nativeSymbol get() = if (hasNativeShim) "${nativeClass.nativeShimPrefix}$ffmName" else nativeName

    val nativeName get() = if (has<NativeName> { !nativeName.contains(' ') }) get<NativeName>().nativeName else this.name

    private val accessModifier
        get() = (if (has<AccessModifier>()) get<AccessModifier>().access else nativeClass.access).modifier

    private fun stripPostfix(functionName: String = name): String {
        if (!hasNativeParams)
            return functionName

        val param = parameters[parameters.lastIndex]
        if (!param.isBufferPointer)
            return functionName

        var name = functionName
        var postfix = (if (has<DependsOn>()) get<DependsOn>().postfix else null) ?: nativeClass.postfix
        if (name.endsWith(postfix))
            name = name.substring(0, name.length - postfix.length)
        else
            postfix = ""

        return (if (name.endsWith("v"))
            name.substring(0, name.length - (if (name.endsWith("_v")) 2 else 1))
        else
            name) + postfix
    }

    private val hasFunctionAddressParam: Boolean by lazy(LazyThreadSafetyMode.NONE) {
        nativeClass.binding != null && nativeClass.binding !is NativeBinding && (nativeClass.binding.apiCapabilities !== APICapabilities.JNI_CAPABILITIES)
    }

    internal val hasExplicitFunctionAddress
        get() = this.parameters.isNotEmpty() && this.parameters.last() === EXPLICIT_FUNCTION_ADDRESS

    internal val captureCallState
        get() = parameters.firstOrNull()?.let { CaptureCallState[it] }

    private val hasNativeCode
        get() = (has<Code> { nativeBeforeCall != null || nativeCall != null || nativeAfterCall != null }) || this.parameters.contains(JNI_ENV)

    internal val hasCustomJNI: Boolean by lazy(LazyThreadSafetyMode.NONE) {
        !hasNativeShim && (
        !hasFunctionAddressParam ||
        hasNativeCode ||
        (nativeClass.module.library != null && nativeClass.binding !is SimpleBinding && (returns.isStructValue || hasParam { it.nativeType is StructType }))
        ) && !has<Macro> { expression != null }
    }

    private val isNativeOnly: Boolean by lazy(LazyThreadSafetyMode.NONE) {
        (nativeClass.binding == null || nativeClass.binding.apiCapabilities === APICapabilities.JNI_CAPABILITIES) &&
            !(
                modifiers.any { (_, value) -> value.isSpecial }
                    || this.returns.isSpecial
                    || hasParam { it.isSpecial }
                    || has<NativeName>()
                    || (has<Macro> { expression != null })
                )
    }

    private val hasUnsafeMethod: Boolean by lazy(LazyThreadSafetyMode.NONE) {
        if (has<Reuse>()) {
            get<Reuse>().source.functions.first { it.name == name }.hasUnsafeMethod
        } else if (hasNativeShim) {
            // Preserve the raw entry points of the former JNI methods, which were native-only unless the signature was special.
            !has<Address>() && (returns.isSpecial || hasParam { it.isSpecial } || modifiers.any { (_, value) -> value.isSpecial })
        } else {
            hasFunctionAddressParam
            && !(hasExplicitFunctionAddress && hasNativeCode)
            && (hasExplicitFunctionAddress || this.returns.hasUnsafe || hasParam { it.hasUnsafe || it has MapToInt })
            && !has<Address>()
            && (!has<Macro> { expression != null })
            // Keep a wrapper only when it does work beyond FFM's downcall conversions and checks.
            && (!hasFFM || hasFFMFunctionAddress || captureCallState != null || returns.isStructValue || hasParam { it.nativeType is StructType } ||
                (Module.CHECKS && getNativeParams().any { it.isInput && it.nativeType.hasStructValidation }))
        }
    }

    private val returnParam get() = parameters.singleOrNull { it has ReturnParam }
    private val needsStructResult get() = returns.isStructValue && returnParam == null
    private val structResult get() = returnParam?.ref ?: resultRef
    private val ffmInstance get() = ffmBinding?.instanceName ?: "$"
    private val callsRawMethod get() = hasCustomJNI || hasUnsafeMethod
    private val customCode get() = if (has<Code>()) get<Code>() else Code.NO_CODE

    private val ReturnValue.javaMethodType
        get() = this.nativeType.let {
            if (it is PointerType<*>) {
                if (it.elementType is StructType && hasParam { param -> param.has<AutoSizeResultParam>() })
                    "${it.javaMethodType}.Buffer"
                else if (it is FunctionType)
                    it.className
                else
                    it.javaMethodType
            } else
                it.javaMethodType
        }

    private val ReturnValue.rawType get() = if (isStructValue) "void" else nativeType.nativeMethodTypeData

    private val ReturnValue.jniFunctionType
        get() = if (this.isStructValue) "void" else this.nativeType.jniFunctionType

    internal val returnsNull
        get() = !(has(Nonnull) || has(Address) || has<Macro> { !function })

    private inline fun <reified T> hasReference(reference: Parameter): (Parameter) -> Boolean
        where T : ParameterModifier,
              T : ReferenceModifier = { it.has<T> { hasReference(reference.name) } }

    private inline fun <reified T> hasReferenceFor(reference: Parameter)
        where T : ParameterModifier,
              T : ReferenceModifier = hasParam(hasReference<T>(reference))

    internal fun hasAutoSizeFor(reference: Parameter) = hasReferenceFor<AutoSize>(reference)

    internal val hideAutoSizeResultParam = returns.nativeType is PointerType<*> && getParams { it.isAutoSizeResultOut }.count() == 1

    private fun Parameter.error(msg: String) {
        throw IllegalArgumentException("$msg [${nativeClass.className}.${this@Func.simpleName}, parameter: ${this.name}]")
    }

    private val Parameter.parameterType get() = when {
        nativeType is PointerType<*> && nativeType.elementType is StructType && (has<Check>() || has<Unsafe>() || getReferenceParam<AutoSize>(name) != null) ->
            "$javaMethodType.Buffer"
        has<MapToInt>() -> "int"
        else -> javaMethodType
    }

    private fun Parameter.nativeArgument(alternative: Boolean): JavaExpr = when {
        nativeType.dereference is StructType || nativeType is WrappedPointerType -> when {
            has(nullable) -> memAddress()
            nativeType is WrappedPointerType && hasUnsafeMethod && nativeClass.binding!!.apiCapabilities === APICapabilities.PARAM_CAPABILITIES -> ref
            else -> ref.call("address")
        }
        nativeType.isPointerData -> {
            val safe = !isAutoSizeResultOut && (has(nullable) || (has(optional) && !alternative))
            memAddress(safe)
        }
        nativeType.mapping.isPseudoBoolean() && (!hasFFM || hasUnsafeMethod) -> ref.asInteger(nativeType.mapping)
        has<MapToInt>() -> ref.cast(if (nativeType.mapping === PrimitiveMapping.BYTE) "byte" else "short")
        else -> ref
    }

    private fun JavaExpr.asInteger(mapping: TypeMapping) = if (mapping === PrimitiveMapping.BOOLEAN2)
        Conditional(this, one.cast("short"), zero.cast("short"))
    else
        Conditional(this, one, zero)

    private val Parameter.isFunctionProvider
        get() = nativeType is WrappedPointerType && nativeClass.binding != null && nativeClass.binding.apiCapabilities === APICapabilities.PARAM_CAPABILITIES && !has(nullable)

    /** Validates parameters with modifiers that reference other parameters. */
    private fun validate() {
        returns.nativeType.let {
            if (it is StructType)
                it.definition.setUsageOutput()
            else if (it is PointerType<*> && it.elementType is StructType)
                it.elementType.definition.setUsageResultPointer()
        }

        var returnCount = 0
        val autoSizeReferences = HashSet<String>()
        parameters.forEachIndexed { i, it ->
            it.nativeType.dereference.let { type ->
                if (type is StructType) {
                    if (it.isInput)
                        type.definition.setUsageInput()
                    else
                        type.definition.setUsageOutput()
                } else if (type is PointerType<*> && type.elementType is StructType) {
                    type.elementType.definition.setUsageResultPointer()
                }
            }

            if (it === EXPLICIT_FUNCTION_ADDRESS && i != parameters.lastIndex)
                it.error("The explicit function address parameter must be the last parameter.")

            if (it.has<Check>()) {
                val checkReference = paramMap[it.get<Check>().expression]
                if (checkReference != null) {
                    if (checkReference.nativeType !is IntegerType) {
                        it.error("The Check expression refers to an invalid parameter: ${checkReference.name}")
                    }
                }
            }

            if (it.has<AutoSize>()) {
                val autoSize = it.get<AutoSize>()
                val nullableReference = paramMap[autoSize.reference]?.has(nullable) == true
                (sequenceOf(autoSize.reference) + autoSize.dependent.asSequence()).forEach { reference ->
                    if (autoSizeReferences.contains(reference))
                        it.error("An AutoSize reference already exists for: $reference")

                    autoSizeReferences.add(reference)

                    val bufferParam = paramMap[reference]
                    if (bufferParam == null)
                        it.error("Buffer reference does not exist: AutoSize($reference)")
                    else {
                        when {
                            !bufferParam.nativeType.isPointerData -> it.error("Buffer reference must be a data pointer: AutoSize($reference)")
                            nullableReference && !bufferParam.has(nullable)
                                                                  -> it.error("If reference is nullable, dependent parameters must also be nullable: AutoSize($reference)")
                        }

                        if (bufferParam.nativeType is CharSequenceType && bufferParam.nativeType.charMapping == CharMapping.UTF16)
                            it.replaceModifier(nativeClass.AutoSize(2, autoSize.reference, *autoSize.dependent))
                    }
                }
            }

            if (it.has<AutoSizeResultParam>()) {
                if (!returns.nativeType.isPointerData)
                    it.error("Return type is not an array: AutoSizeResult")
                if (it.has(nullable) && (!it.isAutoSizeResultOut || getParams { param -> param.isAutoSizeResultOut }.count() != 1))
                    it.error("Multiple AutoSizeResult parameters must not be nullable.")
            }

            if (it.isBufferPointer
                && it.nativeType !is CharSequenceType
                && !it.has<Check>()
                && !it.has<Unsafe>()
                && !hasAutoSizeFor(it)
                && !it.has<AutoSizeResultParam>()
                && !it.has<Terminated>()
                ) {
                it.error("Data pointer not validated with Check/AutoSize/Terminated. If validation is not possible, use the Unsafe modifier.")
            }

            if (it.has<AutoType>()) {
                val bufferParamName = it.get<AutoType>().reference
                val bufferParam = paramMap[bufferParamName]
                if (bufferParam == null)
                    it.error("Buffer reference does not exist: AutoType($bufferParamName)")
                else when {
                    bufferParam.nativeType !is PointerType<*>       -> it.error("Buffer reference must be a pointer type: AutoType($bufferParamName)")
                    bufferParam.nativeType.elementType !is VoidType -> it.error("Pointer reference must point to a void type: AutoType($bufferParamName)")
                }
            }

            if (it.has<Return>()) {
                returnCount++
                if (1 < returnCount)
                    it.error("More than one return value found.")

                val returnMod = it.get<Return>()

                if (returnMod === ReturnParam) {
                    if (returns.isStructValue) {
                        if (returns.nativeType != it.nativeType)
                            it.error("The ReturnParam modifier can only be used on a struct value parameter if the function returns the same type.")
                    } else if (!returns.isVoid)
                        it.error("The ReturnParam modifier can only be used in functions with void return type.")
                } else {
                    if (returnMod.lengthParam.startsWith(RESULT)) {
                        if (!returns.nativeType.mapping.let { it === PrimitiveMapping.INT || it === PrimitiveMapping.POINTER })
                            it.error("The Return modifier was used in a function with an unsupported return type")

                        if (!it.has<Check>()) {
                            if (!hasAutoSizeFor(it))
                                it.error("A Check or AutoSize for ReturnParam parameter does not exist")
                            else if (it.nativeType !is CharSequenceType)
                                it.error("Return parameters with AutoSize must have a CharSequence type")
                        } else if (it.get<Check>().expression != "1" || it.nativeType is CharSequenceType)
                            it.error("Return parameters with Check must be pointers to a single primitive value")
                    } else {
                        if (!returns.isVoid)
                            it.error("The Return modifier was used in a function with an unsupported return type")

                        if (!hasAutoSizeFor(it))
                            it.error("An AutoSize for Return parameter does not exist")

                        val lengthParam = paramMap[returnMod.lengthParam]
                        if (lengthParam == null)
                            it.error("The length parameter does not exist: Return(${returnMod.lengthParam})")
                        else if (!lengthParam.nativeType.isPointerSize)
                            it.error("The length parameter must be an integer pointer type: Return(${returnMod.lengthParam})")
                    }
                }
            }

            if (it.has<PointerArray>()) {
                if (!hasAutoSizeFor(it))
                    it.error("An AutoSize for PointerArray parameter does not exist")

                val lengthsParamName = it.get<PointerArray>().lengthsParam
                val lengthsParam = paramMap[lengthsParamName]
                if (lengthsParam != null && !lengthsParam.nativeType.isPointerSize)
                    it.error("Lengths reference must be an integer pointer type: PointerArray($lengthsParamName)")
            }
        }
    }

    private fun JavaWriter.printDocumentation(variadic: Boolean = false) {
        println(parameters.filter { it !== JNI_ENV && !CaptureCallState.matches(it) && !it.has<Virtual>() }.let { params ->
            "{@code ${returns.nativeType.name} $name(${
                when {
                    params.isEmpty() -> if (variadic) "..." else "void"
                    else             -> params.joinToString(", ", postfix = if (variadic) ", ..." else "") { "${it.toNativeType(null)} ${it.name}" }
                }
            })}".toJavaDoc()
        })
        if (has<DeprecatedFunction>()) println("$t@Deprecated")
    }

    /** This is where we start generating java code. */
    internal fun generateMethods(writer: JavaWriter) {
        if (has<UnboundVariadic>()) {
            writer.generateUnboundVariadicMethod()
            return
        }

        val hasReuse = has<Reuse>()
        val nativeOnly = isNativeOnly

        val constantMacro = has<Macro> { constant }

        if (constantMacro && (hasNativeShim || hasLibraryConstant)) {
            writer.generateNativeConstant()
            return
        }

        if (hasCustomJNI && !(hasReuse && nativeOnly))
            writer.generateRawMethod(constantMacro, nativeOnly, unsafe = false)

        if (!nativeOnly || hasReuse) {
            if (hasUnsafeMethod)
                writer.generateRawMethod(constantMacro, nativeOnly = false, unsafe = true)

            if ((returns.nativeType !is CharSequenceType || has<Address>() || has<MustBeDisposed>()) && parameters.none { (it.has<AutoSize>() && it.isInput) || it.has<Expression> { skipNormal } })
                writer.generateJavaMethod(name)

            writer.generateAlternativeMethods()
        }

        if (constantMacro && !has(private)) {
            writer.println()
            writer.printDocumentation()
            writer.println("$t${accessModifier}static final ${if (returns.nativeType is CharSequenceType) "String" else returns.javaMethodType} $name = $name(${
                if (returns.nativeType !is StructType) "" else "${returns.nativeType.javaMethodType}.create()"
            });")
        }
    }

    /**
     * Native bindings initialize constants from their FFM binding, which reads the exported data or calls the adapter of a runtime macro. Other simple
     * bindings read the data exported by the library.
     */
    private fun JavaWriter.generateNativeConstant() {
        val type = returns.nativeType
        require(!has(private) && !has<Code>() && (type.mapping === PrimitiveMapping.INT || (type.mapping === PointerMapping.OPAQUE_POINTER && type !is WrappedPointerType))) {
            "Native constants must be non-private int or opaque pointer values without custom code: $name"
        }

        println()
        printDocumentation()
        println("$t${accessModifier}static final ${type.javaMethodType} $name = $ffmInstance.$ffmName();")
    }

    // --[ JAVA METHODS ]--

    private fun <T> PrintWriter.printList(items: Sequence<T>, itemPrint: (item: T) -> String?) = print(items.mapNotNull(itemPrint).joinToString(", "))

    private fun JavaWriter.generateUnboundVariadicMethod() {
        println()
        printDocumentation(variadic = true)
        println("$t@UnboundVariadic", SYSTEM)
        val method = javaSignature(name, null, false)
        render(method.copy(body = listOf(JavaStatement.Throw("UnsupportedOperationException"))))
    }

    private fun javaSignature(name: String, transforms: Transforms?, constantMacro: Boolean): JavaMethod {
        val result = transforms?.result
        val type = result?.type(returns.javaMethodType) ?: if (has<MapPointer>() && returns.nativeType.dereference is StructType)
            "${returns.javaMethodType}.Buffer"
        else
            returns.javaMethodType

        val resultType = JavaType(type, returns.nativeType.isReference && returnsNull || result?.forceNullable == true, returns.nativeType)
        val params = buildList {
            for (param in getNativeParams(withAutoSizeResultParams = false)) {
                val transform = transforms?.get(param)
                val nullable = param.nativeType.isReference && param.has(nullable) && transform?.nullableParameter != false
                if (transform == null) {
                    add(JavaParameter(JavaType(param.parameterType, nullable, param.nativeType), param.name))
                } else {
                    val declared = transform.declare(param)
                    declared.forEachIndexed { index, p ->
                        // A single native vector annotation precedes the expanded component list.
                        add(if (index == 0) p.copy(type = p.type.copy(nullable = nullable, nativeType = param.nativeType)) else p)
                    }
                }
            }
            if (result != null) addAll(result.parameters())
            if (needsStructResult) add(JavaParameter(resultType, RESULT))
        }
        return JavaMethod(name, resultType, params, "${if (constantMacro) "private " else accessModifier}static ")
    }

    private fun JavaWriter.generateJavaMethod(name: String, transforms: Transforms? = null): JavaMethod {
        val constantMacro = has<Macro> { constant }
        println()
        if (!constantMacro) printDocumentation()

        val method = javaSignature(name, transforms, constantMacro)
        val overload = when {
            has<Reuse>() -> method.delegate("${get<Reuse>().source.className}.$name")
            constantMacro && has<Address>() && nativeClass.binding is SimpleBinding && !hasNativeShim ->
                method.copy(body = constantAddress(nativeClass.binding.libraryExpression))
            else -> method.copy(body = wrapperBody(transforms))
        }
        render(overload)
        return overload
    }

    private fun constantAddress(library: String) = buildList {
        val address = Raw(library).call("getFunctionAddress", stringLiteral(nativeName))
        val type = Ref(returns.javaMethodType)
        when {
            returns.isStructValue -> {
                exec(MEMORY.call("memCopy", address, resultRef.call("address"), type.field("SIZEOF")))
                returns(resultRef)
            }
            !returns.nativeType.isPointerData -> returns(address)
            returns.nativeType.dereference is StructType -> returns(type.call("create", address))
            else -> returns(MEMORY.call("mem${(returns.nativeType.mapping as PointerMapping).javaMethodName}", address, one))
        }
    }

    private fun JavaBlock.addFunctionAddress() {
        val address = nativeClass.binding!!.functionAddress(this@Func) ?: return
        local(if (has<Address>()) RESULT else FUNCTION_ADDRESS, address)
    }

    private fun wrapperBody(transforms: Transforms?): List<JavaStatement> = buildList {
        val alternative = transforms != null
        val macro = has<Macro>()
        val code = customCode

        if (hasFunctionAddressParam && !hasUnsafeMethod && (alternative || !hasExplicitFunctionAddress) && !macro)
            addFunctionAddress()

        transforms?.parameters?.forEach { (param, transform) ->
            if (param.has<UseVariable>()) local(param.name, transform.argument(param), param.parameterType)
        }
        code.getStatements(code.javaInit, alternative).forEach { add(JavaStatement.Verbatim(it.code)) }
        if (Module.CHECKS && !macro) addChecks(transforms)

        val setup = CallSetup()
        code.getStatements(code.javaBeforeNative, alternative).forEach { setup.before.add(JavaStatement.Verbatim(it.code)) }
        val cleanup = code.getStatements(code.javaFinally, alternative)
        cleanup.forEach { setup.cleanup.add(JavaStatement.Verbatim(it.code)) }

        if (hideAutoSizeResultParam) {
            val param = getParam { it.has<AutoSizeResultParam>() }
            val buffer = stackRef.call("calloc${(param.nativeType.mapping as PointerMapping).mallocType}", one)
            (if (alternative) setup.stack else setup.before).local(param.name, buffer)
        }
        if (!macro) transforms?.parameters?.forEach { (param, transform) -> transform.setup(param, setup) }

        if (hideAutoSizeResultParam || setup.stack.isNotEmpty()) {
            local("stack", STACK.call("stackGet"))
            local("stackPointer", stackRef.call("getPointer"))
            setup.cleanup.exec(stackRef.call("setPointer", Ref("stackPointer")))
        }
        addAll(setup.before)
        val scopedResult = cleanup.any { it.usesResult }
        if (scopedResult) {
            if (returns.nativeType is WrappedPointerType) local(RESULT, nullRef, returns.javaMethodType)
            else local(RESULT, nullPointer)
        }

        val body = buildList {
            addAll(setup.stack)
            val after = code.getStatements(code.javaAfterNative, alternative)
            val transform = transforms?.result
            val deferred = after.isNotEmpty() || setup.after.isNotEmpty() || transform != null || scopedResult
            if (alternative || hasCustomJNI || hasNativeShim || !has<Address>()) {
                val call = nativeCall(transforms)
                when {
                    returns.isVoid || returns.isStructValue -> exec(call)
                    scopedResult -> add(JavaStatement.Assign(resultRef, call))
                    deferred || returns.nativeType.isPointerData -> local(RESULT, call)
                    else -> returns(call)
                }
            }

            after.forEach { add(JavaStatement.Verbatim(it.code)) }
            addAll(setup.after)
            when {
                transform != null -> transform.emit(this, if (returns.nativeType.isPointerData) resultLength(alternative) else null)
                returns.isStructValue -> returns(structResult)
                returns.nativeType.isPointerData -> returns(pointerResult(resultLength(alternative), alternative))
                deferred && !returns.isVoid -> returns(resultRef)
            }
        }
        if (setup.cleanup.isEmpty()) addAll(body) else add(JavaStatement.Try(body, setup.cleanup))
    }

    private fun nativeCall(transforms: Transforms?): JavaExpr {
        val macro = if (has<Macro>()) get<Macro>().expression else null
        val call = if (macro != null) Raw(macro) else {
            val args = buildList {
                if (!callsRawMethod && hasFFMFunctionAddress && !has<Macro>()) add(Ref(FUNCTION_ADDRESS))
                for (param in getNativeParams()) {
                    val transform = transforms?.get(param)
                    add(if (transform == null || param.has<UseVariable>()) param.nativeArgument(transforms != null) else transform.argument(param))
                }
                if (hasCustomJNI && !hasUnsafeMethod && hasFunctionAddressParam && !hasExplicitFunctionAddress && !has<Macro>()) add(Ref(FUNCTION_ADDRESS))
                if (needsStructResult) add(resultRef.call("address"))
            }
            when {
                hasUnsafeMethod || hasCustomJNI && !isNativeOnly -> Call("n$name", args)
                hasCustomJNI -> Call(name, args)
                else -> Call(ffmName, args, Ref(ffmInstance))
            }
        }
        return when {
            returns.nativeType is WrappedPointerType -> Call("createSafe", buildList {
                add(call)
                if (has<Construct>()) {
                    val construct = get<Construct>()
                    add(Raw(construct.firstArg))
                    construct.otherArgs.forEach { add(Raw(it)) }
                }
            }, Ref(returns.javaMethodType))
            returns.nativeType.mapping.isPseudoBoolean() && (!hasFFM || hasUnsafeMethod) -> call.binary("!=", zero)
            else -> call
        }
    }

    private fun resultLength(alternative: Boolean): JavaExpr? {
        if (has<MapPointer>()) {
            val size = get<MapPointer>().sizeExpression
            val param = paramMap[size]
            return if (!alternative && param != null && param.nativeType.mapping !== PrimitiveMapping.INT) param.ref.cast("int") else Raw(size)
        }
        val sizes = getParams { it.has<AutoSizeResultParam>() }.toList()
        if (sizes.isEmpty()) return null
        return sizes.map { param ->
            val value = when {
                param.isInput -> param.ref
                sizes.size == 1 -> param.ref.call("get", zero)
                else -> param.ref.call("get", param.ref.call("position"))
            }
            val custom = param.get<AutoSizeResultParam>().expression
            when {
                custom != null -> custom.substitute(ORIGINAL) { value }
                param.nativeType.mapping === (if (param.isInput) PrimitiveMapping.INT else PointerMapping.DATA_INT) -> value
                else -> value.cast("int")
            }
        }.reduce { left, right -> left.binary("*", right) }
    }

    private fun pointerResult(length: JavaExpr?, alternative: Boolean): JavaExpr {
        val type = returns.nativeType as PointerType<*>
        val struct = type.dereference is StructType
        val string = type is CharSequenceType
        val suffix = if (returnsNull && !(alternative && string)) "Safe" else ""
        val args = buildList {
            add(resultRef)
            if (length != null) add(length)
            else if (!string && !struct) {
                check(has<Address>()) { "No AutoSizeResult parameter could be found." }
                add(one)
            }
        }
        if (struct) return Call("create$suffix", args, Ref(type.javaMethodType))
        val buffer = when {
            type is CharSequenceType -> "ByteBufferNT${type.charMapping.bytes}"
            type.elementType is VoidType -> "ByteBuffer"
            else -> type.mapping.javaMethodName
        }
        return Call("mem$buffer$suffix", args, owner = MEMORY)
    }

    private fun JavaBlock.addChecks(transforms: Transforms?, unsafe: Boolean = false) {
        val checks = ArrayList<JavaStatement>()
        if ((unsafe || hasFunctionAddressParam && !hasUnsafeMethod) && !hasFFM &&
            (has<DependsOn>() || nativeClass.binding?.shouldCheckFunctionAddress(this@Func) == true))
            checks.exec(CHECKS.call("check", Ref(FUNCTION_ADDRESS)))

        for (param in getNativeParams()) {
            val transform = transforms?.get(param)
            if (param.nativeType.mapping === PointerMapping.OPAQUE_POINTER) {
                if (!hasFFM && (unsafe || !hasUnsafeMethod) && !param.has(nullable) && param.nativeType !is WrappedPointerType && transform?.skipChecks != true)
                    checks.exec(CHECKS.call("check", param.ref))
            } else if (!unsafe) {
                checks.parameterChecks(param, transforms)
            }
            if (unsafe && param.isInput && param.nativeType.hasStructValidation)
                checks.validateStruct(param, null, unsafe = true)
        }

        // Validate structures after their buffer sizes are checked.
        if (!unsafe && !hasUnsafeMethod) {
            for (param in getNativeParams()) {
                if (param.isInput && param.nativeType.hasStructValidation) checks.validateStruct(param, transforms, unsafe = false)
            }
        }
        if (checks.isNotEmpty()) add(checksGuard(checks))
    }

    private fun JavaBlock.parameterChecks(param: Parameter, transforms: Transforms?) {
        val transform = transforms?.get(param)
        val safe = if (param.has<Nullable>()) "Safe" else ""
        if (param.nativeType is CharSequenceType && !param.has<Check>() && !param.has<Unsafe>() && !hasAutoSizeFor(param) && transform == null)
            exec(CHECKS.call("checkNT${param.nativeType.charMapping.bytes}$safe", param.ref))

        if (param.has<Terminated>()) {
            val postfix = if ((param.nativeType.mapping as PointerMapping).isMultiByte) "" else "1"
            val check = "checkNT$postfix$safe"
            val end = param.get<Terminated>()
            exec(if (end === NullTerminated) CHECKS.call(check, param.ref) else CHECKS.call(check, param.ref, Raw(end.value)))
        }

        if (param.has<Check>() && (!param.has<AutoSizeResultParam>() || !hideAutoSizeResultParam) && transform?.skipChecks != true) {
            val check = param.get<Check>()
            val shift = when {
                param.has<MultiType>() -> ">>"
                param.nativeType is StructType -> "<<"
                else -> null
            }
            val mapping = transform?.mapping ?: param.nativeType.mapping
            val length = Raw(check.expression)
            val size = if (shift != null && mapping is PointerMapping && mapping.isMultiByte) length.binary(shift, mapping.javaByteShift) else length
            val validation = CHECKS.call(param.checkName, param.ref, size)
            if (check.debug) ifThen(CHECKS.symbol("DEBUG"), validation) else exec(validation)
        }

        if (!param.has<AutoSize>()) return
        val auto = param.get<AutoSize>()
        val reference = getParam(auto.reference)
        if (transforms == null || !param.isInput) {
            val size = if (param.isInput) auto.factor?.scaleInv(param.ref) ?: param.ref else param.ref.call("get", param.ref.call("position"))
            val validations = buildList {
                exec(CHECKS.call(reference.checkName, reference.ref, size))
                for (name in auto.dependent) exec(CHECKS.call(getParam(name).checkName, Ref(name), size))
            }
            if (param.has<Nullable>()) add(JavaStatement.If(param.ref.binary("!=", nullRef), validations))
            else addAll(validations)
        }
        if (transforms != null && auto.dependent.isNotEmpty()) {
            val size = transforms[reference]?.elementCount(reference) ?: reference.remaining()
            for (name in auto.dependent) {
                val dependent = getParam(name)
                val other = transforms[dependent]
                if (other?.skipChecks != true) exec(CHECKS.call(other?.checkName(dependent) ?: dependent.checkName, dependent.ref, size))
            }
        }
    }

    private fun JavaBlock.validateStruct(param: Parameter, transforms: Transforms?, unsafe: Boolean) {
        val size = if (param.has<Check>()) Raw(param.get<Check>().expression) else getReferenceParam<AutoSize>(param.name)?.let {
            val value = transforms?.get(it)?.argument(it) ?: it.ref
            if (it.nativeType.mapping === PrimitiveMapping.INT) value else value.cast("int")
        }
        val type = Ref(param.javaMethodType)
        val address = if (unsafe) param.ref else param.ref.call("address")
        val validate = if (size == null)
            type.call("validate", address)
        else
            SYSTEM_STRUCT.symbol("Struct").call("validate", address, size, type.field("SIZEOF"), type.methodRef("validate"))

        if (param.has<Nullable>()) {
            val condition = param.ref.binary("!=", if (unsafe) nullPointer else nullRef)
            ifThen(condition, validate)
        } else exec(validate)
    }

    /** JNI entry points and the unsafe wrappers have the same raw signature except for function providers. */
    private fun JavaWriter.generateRawMethod(constantMacro: Boolean, nativeOnly: Boolean, unsafe: Boolean) {
        println()
        if (!constantMacro) printDocumentation()

        val reuse = has<Reuse>()
        val type = JavaType(
            returns.rawType,
            returns.nativeType is JObjectType && returnsNull && !returns.nativeType.mapping.nativeMethodType.isPrimitive,
            if (nativeOnly) returns.nativeType else null
        )
        val params = buildList {
            for (param in getNativeParams()) {
                val paramType = if (unsafe && param.isFunctionProvider) param.parameterType else param.nativeType.nativeMethodType
                add(JavaParameter(JavaType(paramType, nativeType = if (nativeOnly) param.nativeType else null), param.name))
            }
            if (!unsafe && hasFunctionAddressParam && !hasExplicitFunctionAddress) add(JavaParameter("long", FUNCTION_ADDRESS))
            if (needsStructResult) add(JavaParameter("long", RESULT))
        }
        val modifiers = (if (constantMacro) "private " else accessModifier) + if (unsafe || reuse) "static " else "static native "
        val method = JavaMethod(if (nativeOnly) name else "n$name", type, params, modifiers)
        render(when {
            reuse -> method.delegate("${get<Reuse>().source.className}.n$name")
            unsafe -> method.copy(body = unsafeBody())
            else -> method
        })
    }

    private fun unsafeBody(): List<JavaStatement> = buildList {
        if (!hasExplicitFunctionAddress && !has<Macro> { constant }) addFunctionAddress()
        if (Module.CHECKS) addChecks(null, unsafe = true)

        val state = if (hasCustomJNI) null else captureCallState
        val segment = FOREIGN.symbol("MemorySegment")

        // Adapt raw addresses and pseudo-booleans only at the ABI boundary.
        val args = buildList {
            if (!hasCustomJNI) {
                if (hasFFMFunctionAddress) {
                    val address = Ref(FUNCTION_ADDRESS)
                    add(if (hasExplicitFunctionAddress) segment.call("ofAddress", address) else address)
                }
                if (returns.isStructValue) {
                    add(Lambda(listOf("__size", "_"), segment.call("ofAddress", structResult).call("reinterpret", Ref("__size"))))
                }
            }
            for (p in getNativeParams(withExplicitFunctionAddress = hasCustomJNI)) {
                val value = if (p.isFunctionProvider) p.ref.call("address") else p.ref
                add(when {
                    hasCustomJNI -> value
                    p === state?.param -> Ref("__state")
                    p.nativeType is StructType -> Ref(p.nativeType.ffmBinder(nativeClass.packageName)).call("ofAddress", value)
                    p.nativeType.mapping.isPseudoBoolean() -> value.binary("!=", zero)
                    else -> value
                })
            }
            if (hasCustomJNI) {
                if (!hasExplicitFunctionAddress) add(Ref(FUNCTION_ADDRESS))
                if (needsStructResult) add(resultRef)
            }
        }
        val call = if (hasCustomJNI) Call("n$name", args) else Call(ffmName, args, Ref(ffmInstance))
        val value = if (!hasCustomJNI && returns.nativeType.mapping.isPseudoBoolean()) call.asInteger(returns.nativeType.mapping) else call
        val hasResult = !(returns.isVoid || returns.isStructValue)
        if (state == null) {
            emitCall(value, hasResult)
        } else {
            val body = buildList {
                val size = API_UTIL.symbol("CAPTURE_STATE_LAYOUT_SIZE")
                val address = stackRef.call("nmalloc", API_UTIL.symbol("CAPTURE_STATE_LAYOUT_ALIGNMENT"), size)
                local("__state", segment.call("ofAddress", address).call("reinterpret", size))
                if (hasResult) local(RESULT, value, returns.rawType) else exec(value)
                val offset = Ref("__state").call("address").binary("+", API_UTIL.symbol("CAPTURE_STATE_OFFSET_${state.name}"))
                val store = MEMORY.call("memPutInt", state.param.ref, MEMORY.call("memGetInt", offset))
                ifThen(state.param.ref.binary("!=", nullPointer), store)
                if (hasResult) returns(resultRef)
            }
            add(JavaStatement.Try(body, emptyList(), JavaStatement.Local(JavaType("var"), "stack", STACK.call("stackPush"))))
        }
    }

    private fun JavaWriter.generateAlternativeMethods() {
        if (parameters.any { it.has<RawPointer>() }) {
            val raw = Transforms()
            for (param in parameters) if (param.has<RawPointer>()) raw[param] = RawPointerTransform
            generateJavaMethod(name, raw)
        }

        val base = basicTransforms()
        if (base.result != null || base.parameters.isNotEmpty())
            generateJavaMethod(name, base)

        if (has<MapPointer> { !paramMap.containsKey(sizeExpression) }) {
            base.result = MapPointerTransform(returns.nativeType, get<MapPointer>().oldBufferOverloads, "length", addParam = true)
            generateJavaMethod(name, base)
        }

        // String arguments are shared by the remaining overloads.
        if (base.encodeStrings()) generateJavaMethod(name, base)

        val arrays = parameters.filter { it.has<PointerArray>() }
        for (param in parameters) {
            if (param.has<Return>() && arrays.isEmpty())
                generateReturnOverload(param, base)
            else if (param.has<AutoType>())
                generateAutoTypes(param, base.copy())
        }

        val multi = parameters.filter { it.has<MultiType>() }
        if (multi.isNotEmpty()) generateMultiTypes(multi, base.copy())
        if (arrays.isNotEmpty()) generatePointerArrays(arrays, base.copy())

        val singles = parameters.filter { it.has<SingleValue>() && !it.has<MultiType>() }
        if (singles.isNotEmpty()) generateSingleValues(singles, base)
    }

    private fun basicTransforms(): Transforms {
        val transforms = Transforms()
        if (returns.nativeType is CharSequenceType && !has<Address>() && !has<MustBeDisposed>())
            transforms.result = StringReturnTransform(returns.nativeType.charMapping, returnsNull)
        else if (has<MapPointer> { oldBufferOverloads })
            transforms.result = MapPointerTransform(returns.nativeType, true, get<MapPointer>().sizeExpression.takeIf(paramMap::containsKey))

        for (param in parameters) {
            if (param.has<AutoSize>() && param.isInput) {
                val buffer = getParam(param.get<AutoSize>().reference)
                if (!(buffer has optional))
                    transforms[param] = AutoSizeTransform(buffer, callsRawMethod)
            } else if (param has optional) {
                transforms[param] = ExpressionTransform(nullPointer)
            } else if (param.has<Expression>()) {
                val expression = param.get<Expression>()
                val kept = if (expression.keepParam) JavaParameter(param.parameterType, param.name) else null
                transforms[param] = ExpressionTransform(expression.value, kept)
            }
        }
        return transforms
    }

    private fun Transforms.encodeStrings(): Boolean {
        var changed = false
        for (param in this@Func.parameters) {
            if (!param.isInput || param.nativeType !is CharSequenceType) continue
            val hasSize = hasAutoSizeFor(param)
            if (hasSize) getParams(hasReference<AutoSize>(param)).forEach { this[it] = AutoSizeCharSequenceTransform(param) }
            this[param] = CharSequenceTransform(!hasSize)
            changed = true
        }
        return changed
    }

    private fun Transforms.returnValue(param: Parameter) {
        result = PrimitiveValueReturnTransform(param.nativeType as PointerType<*>, param.name)
        getParams(hasReference<AutoSize>(param)).forEach {
            val factor = it.get<AutoSize>().factor
            this[it] = ExpressionTransform(factor?.scale(one) ?: one)
        }
        this[param] = PrimitiveValueTransform
    }

    private fun JavaWriter.generateReturnOverload(param: Parameter, transforms: Transforms) {
        val returnMod = param.get<Return>()
        val length = returnMod.lengthParam
        when {
            param.nativeType is CharSequenceType -> {
                // Expose the capacity, allocate the output buffer and decode it inside the wrapper.
                val capacity = getParam(hasReference<AutoSize>(param))
                transforms.remove(capacity)
                if (length.isNotEmpty() && length != RESULT) transforms[getParam(length)] = BufferLengthTransform
                transforms[param] = StringAutoSizeTransform(capacity, returnMod.heapAllocate)
                transforms.result = if (length.isNotEmpty())
                    BufferReturnTransform(param, length, param.nativeType.charMapping, returnMod.includesNT)
                else
                    BufferReturnNTTransform(param, capacity.bufferLength)

                val method = generateJavaMethod(name, transforms)
                if (returnMod.maxLengthExpression != null) {
                    println()
                    printDocumentation()
                    render(method.withDefault(capacity.name, Raw(returnMod.maxLengthExpression)))
                }
            }
            returnMod === ReturnParam && returns.isVoid -> {
                // Single-value overloads handle the return parameter together with their inputs.
                if (parameters.none { it.has<SingleValue>() }) {
                    transforms.returnValue(param)
                    generateJavaMethod(stripPostfix(), transforms)
                }
            }
            length.startsWith(RESULT) -> {
                transforms.result = BufferAutoSizeReturnTransform(param, length)
                transforms[param] = BufferReplaceReturnTransform
                generateJavaMethod(name, transforms)
            }
            else -> check(!returns.isVoid)
        }
    }

    private fun JavaWriter.generateAutoTypes(param: Parameter, transforms: Transforms) {
        val auto = param.get<AutoType>()
        val buffer = getParam(auto.reference)
        getReferenceParam<AutoSize>(buffer.name)?.let {
            transforms[it] = AutoSizeTransform(buffer, callsRawMethod, applyFactor = false)
        }
        for (type in auto.types) {
            transforms[param] = AutoTypeParamTransform("${type.className}.${type.name}")
            transforms[buffer] = AutoTypeTargetTransform(type.mapping)
            generateJavaMethod(name, transforms)
        }
    }

    private fun JavaWriter.generateMultiTypes(params: List<Parameter>, transforms: Transforms) {
        val types = params.first().get<MultiType>().types
        check(params.all { it.get<MultiType>().types.contentEquals(types) }) {
            "All MultiType modifiers in a function must have the same structure."
        }

        // Optional buffers, previously omitted, also get an overload with an explicit byte buffer.
        getParams { it.has<AutoSize>() }.forEach {
            transforms[it] = AutoSizeTransform(getParam(it.get<AutoSize>().reference), callsRawMethod)
        }
        val mappings = if (params.any { it has optional }) sequenceOf(PointerMapping.DATA_BYTE) + types.asSequence() else types.asSequence()
        for (mapping in mappings) {
            for (param in params) {
                getReferenceParam<AutoSize>(param.name)?.let {
                    transforms[it] = AutoSizeTransform(param, callsRawMethod, mapping)
                }
                transforms[param] = AutoTypeTargetTransform(mapping)
            }
            generateJavaMethod(name, transforms)
        }

        val vectors = params.filter { it.has<SingleValue>() }
        if (vectors.isEmpty()) return
        for (mapping in mappings) {
            val primitive = mapping.box.lowercase()
            for (size in intArrayOf(1, 2, 4)) {
                val bytes = one.binary("<<", mapping.javaByteShift).binary("*", intLiteral(size))
                for (param in vectors) {
                    transforms[getParam(hasReference<AutoSize>(param))] = ExpressionTransform(bytes)
                    transforms[param] = VectorValueTransform(mapping, primitive, param.get<SingleValue>().newName, size)
                }
                generateJavaMethod("$name$size${primitive[0]}", transforms)
            }
        }
    }

    private fun JavaWriter.generatePointerArrays(params: List<Parameter>, transforms: Transforms) {
        for (multi in booleanArrayOf(true, false)) {
            if (!multi) returnParam?.let { transforms.returnValue(it) }
            for (param in params) {
                val lengths = paramMap[param.get<PointerArray>().lengthsParam]
                val count = parameters.firstOrNull { it.has<AutoSize> { reference == param.name } }
                if (lengths != null) transforms[lengths] = PointerArrayLengthsTransform(param, multi)
                if (count != null) transforms[count] = ExpressionTransform(if (multi) param.ref.field("length") else one)

                transforms[param] = when {
                    !multi -> PointerArrayTransform.SINGLE
                    // Hidden length and count arguments do not prevent a varargs declaration.
                    param === parameters.last { it !== lengths && it !== count } -> PointerArrayTransform.VARARG
                    else -> PointerArrayTransform.ARRAY
                }
            }
            generateJavaMethod(name, transforms)
        }
    }

    private fun JavaWriter.generateSingleValues(params: List<Parameter>, transforms: Transforms) {
        returnParam?.let { transforms.returnValue(it) }
        for (param in params) {
            getParams(hasReference<AutoSize>(param)).forEach { transforms[it] = ExpressionTransform(one) }
            val value = param.get<SingleValue>().newName
            val pointer = param.nativeType as PointerType<*>
            val element = pointer.elementType
            transforms[param] = if (element is StructType) {
                SingleValueStructTransform(value)
            } else {
                val type = when (element) {
                    is CharSequenceType -> "CharSequence"
                    is WrappedPointerType -> element.className
                    is PointerType<*> -> "long"
                    else -> element.javaMethodType
                }
                SingleValueTransform(type, pointer.mapping.box.lowercase(), value)
            }
        }
        generateJavaMethod(stripPostfix(), transforms)
    }

    // --[ JNI FUNCTIONS ]--

    internal fun generateFunctionDefinition(writer: PrintWriter) = writer.generateFunctionDefinitionImpl()
    private fun PrintWriter.generateFunctionDefinitionImpl() {
        print("typedef ${returns.toNativeType(nativeClass.binding)} (")
        print("*${nativeName}PROC) (")
        val nativeParams = getNativeParams(withExplicitFunctionAddress = false, withJNIEnv = true, withCaptureCallState = false)
        if (nativeParams.any()) {
            printList(nativeParams) {
                it.toNativeType(nativeClass.binding)
            }
        } else
            print("void")
        println(");")
    }

    internal fun generateFunction(writer: PrintWriter) {
        if (hasNativeShim)
            writer.generateNativeShimImpl()
        else {
            writer.println()
            writer.generateFunctionImpl()
        }
    }

    /** Native adapters have internal linkage and are generated before the extern "C" block that declares the native exports. */
    internal fun generateNativeAdapter(writer: PrintWriter) {
        if (hasNativeAdapter) {
            writer.println()
            writer.generateNativeAdapterImpl()
        }
    }

    private inline fun PrintWriter.withGuard(body: PrintWriter.() -> Unit) {
        if (ifDirective != null) println("#if$ifDirective")
        body()
        if (ifDirective != null) println("#endif")
    }

    private fun PrintWriter.generateFunctionImpl() = withGuard {
        val params = ArrayList<String>(4 + parameters.size)
        params.add("JNIEnv *$JNIENV, jclass clazz")
        getNativeParams(withExplicitFunctionAddress = false).map {
            "${it.nativeType.jniFunctionType} ${it.name}${if (it.nativeType is PointerType<*> || it.nativeType is StructType) POINTER_POSTFIX else ""}"
        }.toCollection(params)
        if (hasFunctionAddressParam)
            params.add("jlong $FUNCTION_ADDRESS")
        if (needsStructResult)
            params.add("jlong $RESULT")

        // Function signature

        print("JNIEXPORT ${returns.jniFunctionType} JNICALL ${JNI_NAME()}")
        println("(${if (params.isEmpty()) "void" else params.joinToString(", ")}) {")

        // Cast function address to pointer

        if (nativeClass.binding != null) {
            if (hasFunctionAddressParam) {
                println("$t${nativeName}PROC $nativeName = (${nativeName}PROC)(uintptr_t)$FUNCTION_ADDRESS;")
            } else
                println("$t${nativeName}PROC $nativeName = (${nativeName}PROC)tlsGetFunction(${nativeClass.binding.getFunctionOrdinal(this@Func)});")
        }

        // Cast addresses to pointers

        getNativeParams(withExplicitFunctionAddress = false)
            .filter { it.nativeType.castAddressToPointer }
            .forEach {
                val variableType = it.toNativeType(if (nativeClass.binding == null || (it === parameters[0] && CaptureCallState.matches(it))) null else nativeClass.binding, pointerMode = true)

                print(t)
                if (it.nativeType is FunctionType && variableType.contains("(*)")) {
                    print(variableType.replace("(*)", "(*${it.name})"))
                } else {
                    print(variableType)
                    if (!variableType.endsWith('*')) {
                        print(' ')
                    }
                    print(it.name)
                }
                println(
                    " = (${variableType})${if (variableType != "uintptr_t") "(uintptr_t)" else ""}${it.name}$POINTER_POSTFIX;"
                )
            }

        // Custom code

        val code = captureCallState?.code?.appendNative(customCode) ?: customCode
        if (code.nativeAfterCall != null && !returns.isVoid && !returns.isStructValue)
            println("$t${returns.jniFunctionType} $RESULT;")

        code.nativeBeforeCall.let { if (it != null) println(it) }

        // Unused parameter macro

        printUnusedParameters()

        // Call native function

        code.nativeCall.let { call ->
            if (call != null)
                println(call)
            else {
                print(t)
                if (returns.isStructValue) {
                    val param = returnParam
                    print(if (param != null) "*${param.name} = " else "*((${returns.nativeType.name}*)(uintptr_t)$RESULT) = ")
                } else if (!returns.isVoid) {
                    print(if (code.nativeAfterCall != null) "$RESULT = " else "return ")
                    if (returns.jniFunctionType != returns.toNativeType(nativeClass.binding))
                        print("(${returns.jniFunctionType})")
                    if (returns.nativeType is PointerType<*> && nativeClass.binding == null)
                        print("(uintptr_t)")
                    if (has<Address>())
                        print('&')
                }
                if (parameters.isNotEmpty() && parameters[0] === JNI_ENV && nativeClass.className == "JNINativeInterface")
                    print("(*$JNIENV)->")
                print(nativeName)
                if (!has<Macro> { !function }) print('(')
                printList(getNativeParams(withExplicitFunctionAddress = false, withJNIEnv = true, withCaptureCallState = false)) { param ->
                    param.nativeType.let {
                        val name = param.name
                        if (it is StructType) {
                            "*${name}"
                        } else if (it.castAddressToPointer) {
                            name
                        } else {
                            val nativeType = param.toNativeType(nativeClass.binding)
                            if (nativeType != it.jniFunctionType && "j$nativeType" != it.jniFunctionType)
                                "($nativeType)${name}" // Avoid implicit cast warnings
                            else
                                name
                        }
                    }
                }
                if (!has<Macro> { !function }) print(')')
                println(';')
            }
        }

        code.nativeAfterCall.let {
            if (it == null) return@let

            println(it)
            if (!returns.isVoid && !returns.isStructValue)
                println("${t}return $RESULT;")
        }

        println("}")
    }

    /**
     * Native adapters are function pointers with the signature of the function they wrap, exported by the generated export lists. The pointer is the
     * address of the function itself, which the C compiler checks against that signature. FFM reads the pointer (FFMAddress) and calls the function
     * directly. Macros and symbol addresses go through an adapter function instead. Constant macros, including symbol addresses, are exported as constant
     * data.
     */
    private fun PrintWriter.generateNativeShimImpl() = withGuard {
        require(!returns.isStructValue && !hasParam { it.nativeType is StructType } && !parameters.contains(JNI_ENV)) {
            "Native adapters cannot pass structs by value or access JNIEnv: $name"
        }
        println(if (hasNativeConstant)
            "$nativeShimType const $nativeSymbol = ${if (has<Address>()) "(uintptr_t)&" else ""}$nativeName;"
        else
            "$nativeShimType (* const $nativeSymbol)($nativeShimSignature) = &${if (hasNativeAdapter) nativeAdapterName else nativeName};"
        )
    }

    private val hasNativeAdapter
        get() = hasNativeShim && !hasNativeConstant && (has<Macro>() || has<Address>() || hasNativeCode)

    private val nativeAdapterName get() = "${ffmName}_adapter"

    private val nativeShimParams get() = getNativeParams(withExplicitFunctionAddress = false, withCaptureCallState = false).toList()

    // ISO C allows converting function addresses to integers, but not to void *.
    private val nativeShimType get() = if (has<Address>()) "uintptr_t" else returns.nativeType.name

    private val nativeShimSignature
        get() = nativeShimParams.let { params ->
            params.take(if (has<Variadic>()) get<Variadic>().firstVariadicArg else params.size)
                .map { "${it.nativeType.name} ${it.name}" }
                .let { if (has<Variadic>()) it + "..." else it }
                .ifEmpty { listOf("void") }
                .joinToString(", ")
        }

    private fun PrintWriter.generateNativeAdapterImpl() = withGuard {
        require(!has<Variadic>()) {
            "Variadic native adapters must point to the function itself: $name"
        }
        val params = nativeShimParams
        val returnType = nativeShimType
        println("static $returnType $nativeAdapterName($nativeShimSignature) {")

        val code = customCode
        if (code.nativeAfterCall != null && !returns.isVoid)
            println("$t$returnType $RESULT;")

        code.nativeBeforeCall.let { if (it != null) println(it) }

        code.nativeCall.let { call ->
            if (call != null)
                println(call)
            else {
                print(t)
                if (!returns.isVoid) {
                    print(if (code.nativeAfterCall != null) "$RESULT = " else "return ")
                    if (has<Address>())
                        print("(uintptr_t)&")
                }
                print(nativeName)
                if (!has<Macro> { !function })
                    print(params.joinToString(", ", "(", ")") { it.name })
                println(';')
            }
        }

        code.nativeAfterCall.let {
            if (it == null) return@let

            println(it)
            if (!returns.isVoid)
                println("${t}return $RESULT;")
        }

        println("}")
    }

    private fun JNI_NAME(): String {
        return "Java_${nativeClass.nativeFileNameJNI}_${if (isNativeOnly) "" else "n"}${name.asJNIName}"
    }

    private fun PrintWriter.printUnusedParameters() {
        println(
            if (parameters.contains(JNI_ENV) || (nativeClass.binding != null && !hasFunctionAddressParam))
                "${t}UNUSED_PARAM(clazz)"
            else
                "${t}UNUSED_PARAMS($JNIENV, clazz)"
        )
    }

}